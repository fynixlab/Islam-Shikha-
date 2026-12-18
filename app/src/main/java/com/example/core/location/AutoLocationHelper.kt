package com.example.core.location

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.Address
import android.location.Geocoder
import android.location.Location
import android.location.LocationListener
import android.location.LocationManager
import android.os.Build
import android.os.Bundle
import android.os.CancellationSignal
import android.os.Looper
import androidx.core.content.ContextCompat
import com.example.core.i18n.AppLanguage
import com.example.data.verified.LocationCatalog
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlinx.coroutines.withContext
import kotlinx.coroutines.withTimeoutOrNull
import java.util.Locale
import java.util.TimeZone
import kotlin.coroutines.resume

data class DetectedGpsLocation(
    val latitude: Double,
    val longitude: Double,
    val nearestCityId: String,
    val placeName: String,
    val countryName: String,
    val timeZoneOffsetHours: Double
)

object AutoLocationHelper {

    val REQUIRED_PERMISSIONS = arrayOf(
        Manifest.permission.ACCESS_FINE_LOCATION,
        Manifest.permission.ACCESS_COARSE_LOCATION
    )

    fun hasLocationPermission(context: Context): Boolean {
        val fine = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_FINE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        val coarse = ContextCompat.checkSelfPermission(
            context,
            Manifest.permission.ACCESS_COARSE_LOCATION
        ) == PackageManager.PERMISSION_GRANTED
        return fine || coarse
    }

    suspend fun detectCurrentLocation(
        context: Context,
        language: AppLanguage
    ): DetectedGpsLocation? {
        if (!hasLocationPermission(context)) return null

        val location = fetchBestLocation(context) ?: return null
        val nearest = LocationCatalog.findNearest(location.latitude, location.longitude)
        val tzHours = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3_600_000.0

        val (place, country) = reverseGeocodePlaceAndCountry(
            context = context,
            lat = location.latitude,
            lon = location.longitude,
            language = language,
            fallbackPlace = nearest.shortName(language),
            fallbackCountry = when (language) {
                AppLanguage.BENGALI -> nearest.countryBn
                AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> nearest.countryAr
                else -> nearest.countryEn
            }
        )

        return DetectedGpsLocation(
            latitude = location.latitude,
            longitude = location.longitude,
            nearestCityId = nearest.id,
            placeName = place,
            countryName = country,
            timeZoneOffsetHours = tzHours
        )
    }

    suspend fun reverseGeocodeOnly(
        context: Context,
        lat: Double,
        lon: Double,
        language: AppLanguage
    ): Pair<String, String> {
        val nearest = LocationCatalog.findNearest(lat, lon)
        return reverseGeocodePlaceAndCountry(
            context = context,
            lat = lat,
            lon = lon,
            language = language,
            fallbackPlace = nearest.shortName(language),
            fallbackCountry = when (language) {
                AppLanguage.BENGALI -> nearest.countryBn
                AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> nearest.countryAr
                else -> nearest.countryEn
            }
        )
    }

    @SuppressLint("MissingPermission")
    private suspend fun fetchBestLocation(context: Context): Location? {
        val lm = context.getSystemService(Context.LOCATION_SERVICE) as? LocationManager ?: return null

        val candidates = listOf(
            LocationManager.GPS_PROVIDER,
            LocationManager.NETWORK_PROVIDER,
            LocationManager.PASSIVE_PROVIDER
        ).mapNotNull { provider ->
            runCatching {
                if (lm.allProviders.contains(provider)) lm.getLastKnownLocation(provider) else null
            }.getOrNull()
        }
        val latestCached = candidates.maxByOrNull { it.time }

        // If cached fix is very recent (< 2 minutes), return immediately
        val twoMinutesAgo = System.currentTimeMillis() - 120_000L
        if (latestCached != null && latestCached.time >= twoMinutesAgo) {
            return latestCached
        }

        // Otherwise try a fresh location fix (with 6s timeout), falling back to latestCached
        val fresh = withTimeoutOrNull(6000L) {
            requestFreshFix(context, lm)
        }
        return fresh ?: latestCached
    }

    @SuppressLint("MissingPermission")
    private suspend fun requestFreshFix(
        context: Context,
        lm: LocationManager
    ): Location? = suspendCancellableCoroutine { cont ->
        val provider = when {
            Build.VERSION.SDK_INT >= Build.VERSION_CODES.S &&
                runCatching { lm.allProviders.contains(LocationManager.FUSED_PROVIDER) }.getOrDefault(false) ->
                LocationManager.FUSED_PROVIDER
            runCatching { lm.isProviderEnabled(LocationManager.NETWORK_PROVIDER) }.getOrDefault(false) ->
                LocationManager.NETWORK_PROVIDER
            runCatching { lm.isProviderEnabled(LocationManager.GPS_PROVIDER) }.getOrDefault(false) ->
                LocationManager.GPS_PROVIDER
            else -> null
        }

        if (provider == null) {
            if (cont.isActive) cont.resume(null)
            return@suspendCancellableCoroutine
        }

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
            val signal = CancellationSignal()
            cont.invokeOnCancellation { signal.cancel() }
            runCatching {
                lm.getCurrentLocation(
                    provider,
                    signal,
                    ContextCompat.getMainExecutor(context)
                ) { loc ->
                    if (cont.isActive) cont.resume(loc)
                }
            }.onFailure {
                if (cont.isActive) cont.resume(null)
            }
        } else {
            val listener = object : LocationListener {
                override fun onLocationChanged(location: Location) {
                    runCatching { lm.removeUpdates(this) }
                    if (cont.isActive) cont.resume(location)
                }

                @Deprecated("Deprecated in Java")
                override fun onStatusChanged(provider: String?, status: Int, extras: Bundle?) {}
                override fun onProviderEnabled(provider: String) {}
                override fun onProviderDisabled(provider: String) {}
            }
            cont.invokeOnCancellation {
                runCatching { lm.removeUpdates(listener) }
            }
            runCatching {
                @Suppress("DEPRECATION")
                lm.requestSingleUpdate(provider, listener, Looper.getMainLooper())
            }.onFailure {
                if (cont.isActive) cont.resume(null)
            }
        }
    }

    private suspend fun reverseGeocodePlaceAndCountry(
        context: Context,
        lat: Double,
        lon: Double,
        language: AppLanguage,
        fallbackPlace: String,
        fallbackCountry: String
    ): Pair<String, String> {
        if (!Geocoder.isPresent()) return fallbackPlace to fallbackCountry

        val primaryLocale = when (language) {
            AppLanguage.BENGALI -> Locale.forLanguageTag("bn-BD")
            else -> Locale.forLanguageTag(language.code)
        }

        val addr = geocodeAddress(context, lat, lon, primaryLocale)
            ?: geocodeAddress(context, lat, lon, Locale.ENGLISH)
            ?: return fallbackPlace to fallbackCountry

        val rawParts = listOfNotNull(
            addr.subLocality?.trim()?.takeIf { it.isNotEmpty() },
            addr.locality?.trim()?.takeIf { it.isNotEmpty() },
            addr.subAdminArea?.trim()?.takeIf { it.isNotEmpty() },
            addr.adminArea?.trim()?.takeIf {
                it.isNotEmpty() && addr.locality.isNullOrBlank() && addr.subAdminArea.isNullOrBlank()
            }
        )

        val deduped = mutableListOf<String>()
        for (part in rawParts) {
            val lower = part.lowercase(Locale.ROOT)
            val covered = deduped.any { existing ->
                val existingLower = existing.lowercase(Locale.ROOT)
                existingLower == lower || existingLower.contains(lower) || lower.contains(existingLower)
            }
            if (!covered) {
                deduped.add(part)
            }
            if (deduped.size >= 2) break
        }

        val place = deduped.joinToString(", ").ifBlank { fallbackPlace }
        val country = addr.countryName?.trim()?.takeIf { it.isNotEmpty() } ?: fallbackCountry
        return place to country
    }

    private suspend fun geocodeAddress(
        context: Context,
        lat: Double,
        lon: Double,
        locale: Locale
    ): Address? = withContext(Dispatchers.IO) {
        runCatching {
            val geocoder = Geocoder(context, locale)
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                withTimeoutOrNull(3500L) {
                    suspendCancellableCoroutine { cont ->
                        geocoder.getFromLocation(
                            lat,
                            lon,
                            1,
                            object : Geocoder.GeocodeListener {
                                override fun onGeocode(addresses: MutableList<Address>) {
                                    if (cont.isActive) cont.resume(addresses.firstOrNull())
                                }

                                override fun onError(errorMessage: String?) {
                                    if (cont.isActive) cont.resume(null)
                                }
                            }
                        )
                    }
                }
            } else {
                @Suppress("DEPRECATION")
                geocoder.getFromLocation(lat, lon, 1)?.firstOrNull()
            }
        }.getOrNull()
    }
}
