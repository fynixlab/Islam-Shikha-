package com.example.core.astro

import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.CityLocation
import com.example.data.model.DailyPrayerTimes
import java.util.Calendar
import java.util.Locale
import kotlin.math.acos
import kotlin.math.asin
import kotlin.math.atan
import kotlin.math.atan2
import kotlin.math.cos
import kotlin.math.floor
import kotlin.math.roundToInt
import kotlin.math.sin
import kotlin.math.tan

data class PrayerTimeAdjustments(
    val sehriMin: Int = 0,
    val fajrMin: Int = 0,
    val dhuhrMin: Int = 0,
    val asrMin: Int = 0,
    val maghribMin: Int = 0,
    val ishaMin: Int = 0
)

object PrayerTimeCalculator {
    private const val KAABA_LAT = 21.4225
    private const val KAABA_LON = 39.8262

    fun calculateForDate(
        year: Int,
        month: Int, // 1..12
        day: Int,   // 1..31
        location: CityLocation,
        method: CalculationMethod,
        asrMethod: AsrMethod,
        adjustments: PrayerTimeAdjustments = PrayerTimeAdjustments()
    ): DailyPrayerTimes {
        val jd = julianDate(year, month, day) - location.longitude / (15.0 * 24.0)
        val (decl, eqTime) = sunPosition(jd + 0.5)

        val dhuhrHours = fixHour(12.0 + location.timeZoneOffsetHours - location.longitude / 15.0 - eqTime)
        val sunriseHours = dhuhrHours - sunAngleTime(0.833, location.latitude, decl)
        val sunsetHours = dhuhrHours + sunAngleTime(0.833, location.latitude, decl)

        val fajrHours = dhuhrHours - sunAngleTime(method.fajrAngle, location.latitude, decl)
        val asrHours = dhuhrHours + asrTime(asrMethod.factor.toDouble(), location.latitude, decl)
        val maghribHours = sunsetHours + (2.0 / 60.0) // 2-minute safety precaution after sunset

        val ishaHours = if (method.ishaMinutesAfterMaghrib != null) {
            maghribHours + method.ishaMinutesAfterMaghrib / 60.0
        } else {
            dhuhrHours + sunAngleTime(method.ishaAngle, location.latitude, decl)
        }

        val fajrMin = wrapDayMinutes(hoursToMinutes(fajrHours) + adjustments.fajrMin)
        val sehriEndMin = wrapDayMinutes((hoursToMinutes(fajrHours) - 3) + adjustments.sehriMin)
        val sunriseMin = hoursToMinutes(sunriseHours)
        val sunsetMin = hoursToMinutes(sunsetHours)
        val dhuhrMin = wrapDayMinutes(hoursToMinutes(dhuhrHours) + 1 + adjustments.dhuhrMin)
        val asrMin = wrapDayMinutes(hoursToMinutes(asrHours) + adjustments.asrMin)
        val maghribMin = wrapDayMinutes(hoursToMinutes(maghribHours) + adjustments.maghribMin)
        val ishaMin = wrapDayMinutes(hoursToMinutes(ishaHours) + adjustments.ishaMin)

        val label = String.format(Locale.US, "%04d-%02d-%02d", year, month, day)
        return DailyPrayerTimes(
            dateLabel = label,
            sehriEndMinutes = sehriEndMin,
            fajrMinutes = fajrMin,
            sunriseMinutes = sunriseMin,
            dhuhrMinutes = dhuhrMin,
            asrMinutes = asrMin,
            maghribMinutes = maghribMin,
            iftarMinutes = maghribMin,
            ishaMinutes = ishaMin,
            sunsetMinutes = sunsetMin
        )
    }

    fun calculateToday(
        location: CityLocation,
        method: CalculationMethod,
        asrMethod: AsrMethod,
        adjustments: PrayerTimeAdjustments = PrayerTimeAdjustments(),
        calendar: Calendar = Calendar.getInstance()
    ): DailyPrayerTimes {
        return calculateForDate(
            year = calendar.get(Calendar.YEAR),
            month = calendar.get(Calendar.MONTH) + 1,
            day = calendar.get(Calendar.DAY_OF_MONTH),
            location = location,
            method = method,
            asrMethod = asrMethod,
            adjustments = adjustments
        )
    }

    fun calculateQiblaBearing(latitude: Double, longitude: Double): Double {
        val lat1 = Math.toRadians(latitude)
        val lon1 = Math.toRadians(longitude)
        val lat2 = Math.toRadians(KAABA_LAT)
        val lon2 = Math.toRadians(KAABA_LON)
        val dLon = lon2 - lon1
        val y = sin(dLon) * cos(lat2)
        val x = cos(lat1) * sin(lat2) - sin(lat1) * cos(lat2) * cos(dLon)
        val bearing = Math.toDegrees(atan2(y, x))
        return (bearing + 360.0) % 360.0
    }

    fun distanceToKaabaKm(latitude: Double, longitude: Double): Int {
        return haversineKm(latitude, longitude, KAABA_LAT, KAABA_LON).roundToInt()
    }

    fun haversineKm(lat1: Double, lon1: Double, lat2: Double, lon2: Double): Double {
        val r = 6371.0
        val dLat = Math.toRadians(lat2 - lat1)
        val dLon = Math.toRadians(lon2 - lon1)
        val a = sin(dLat / 2) * sin(dLat / 2) +
            cos(Math.toRadians(lat1)) * cos(Math.toRadians(lat2)) *
            sin(dLon / 2) * sin(dLon / 2)
        val c = 2 * atan2(kotlin.math.sqrt(a), kotlin.math.sqrt(1 - a))
        return r * c
    }

    fun formatMinutes12h(totalMinutes: Int): String {
        val normalized = ((totalMinutes % 1440) + 1440) % 1440
        val h24 = normalized / 60
        val m = normalized % 60
        val amPm = if (h24 < 12) "AM" else "PM"
        val h12 = when {
            h24 == 0 -> 12
            h24 > 12 -> h24 - 12
            else -> h24
        }
        return String.format(Locale.US, "%d:%02d %s", h12, m, amPm)
    }

    fun formatMinutes24h(totalMinutes: Int): String {
        val normalized = ((totalMinutes % 1440) + 1440) % 1440
        val h24 = normalized / 60
        val m = normalized % 60
        return String.format(Locale.US, "%02d:%02d", h24, m)
    }

    fun formatMinutes(totalMinutes: Int, use24Hour: Boolean = false): String =
        if (use24Hour) formatMinutes24h(totalMinutes) else formatMinutes12h(totalMinutes)

    private fun wrapDayMinutes(minutes: Int): Int = ((minutes % 1440) + 1440) % 1440

    fun formatCountdownSeconds(secondsRemaining: Long): String {
        val clamped = secondsRemaining.coerceAtLeast(0L)
        val hours = clamped / 3600
        val mins = (clamped % 3600) / 60
        val secs = clamped % 60
        return String.format(Locale.US, "%02d:%02d:%02d", hours, mins, secs)
    }

    fun secondsUntilMinuteOfDay(targetMinuteOfDay: Int, nowCal: Calendar = Calendar.getInstance()): Long {
        val nowSeconds = nowCal.get(Calendar.HOUR_OF_DAY) * 3600L +
            nowCal.get(Calendar.MINUTE) * 60L +
            nowCal.get(Calendar.SECOND)
        val targetSeconds = targetMinuteOfDay * 60L
        return if (targetSeconds >= nowSeconds) {
            targetSeconds - nowSeconds
        } else {
            86400L - nowSeconds + targetSeconds
        }
    }

    private fun julianDate(year: Int, month: Int, day: Int): Double {
        var y = year
        var m = month
        if (m <= 2) {
            y -= 1
            m += 12
        }
        val a = floor(y / 100.0)
        val b = 2 - a + floor(a / 4.0)
        return floor(365.25 * (y + 4716)) + floor(30.6001 * (m + 1)) + day + b - 1524.5
    }

    private fun sunPosition(jd: Double): Pair<Double, Double> {
        val d = jd - 2451545.0
        val g = fixAngle(357.529 + 0.98560028 * d)
        val q = fixAngle(280.459 + 0.98564736 * d)
        val l = fixAngle(q + 1.915 * sinDeg(g) + 0.020 * sinDeg(2 * g))
        val e = 23.439 - 0.00000036 * d
        val ra = atan2Deg(cosDeg(e) * sinDeg(l), cosDeg(l)) / 15.0
        val eqTime = q / 15.0 - fixHour(ra)
        val decl = asinDeg(sinDeg(e) * sinDeg(l))
        return decl to eqTime
    }

    private fun sunAngleTime(angle: Double, latitude: Double, decl: Double): Double {
        val num = -sinDeg(angle) - sinDeg(decl) * sinDeg(latitude)
        val den = cosDeg(decl) * cosDeg(latitude)
        val cosVal = (num / den).coerceIn(-0.999, 0.999)
        return acosDeg(cosVal) / 15.0
    }

    private fun asrTime(shadowFactor: Double, latitude: Double, decl: Double): Double {
        val angle = -atanDeg(1.0 / (shadowFactor + tanDeg(kotlin.math.abs(latitude - decl))))
        return sunAngleTime(angle, latitude, decl)
    }

    private fun hoursToMinutes(hours: Double): Int {
        val norm = fixHour(hours)
        return (norm * 60.0).roundToInt() % 1440
    }

    private fun fixAngle(a: Double): Double = a - 360.0 * floor(a / 360.0)
    private fun fixHour(h: Double): Double = h - 24.0 * floor(h / 24.0)
    private fun sinDeg(d: Double): Double = sin(Math.toRadians(d))
    private fun cosDeg(d: Double): Double = cos(Math.toRadians(d))
    private fun tanDeg(d: Double): Double = tan(Math.toRadians(d))
    private fun asinDeg(x: Double): Double = Math.toDegrees(asin(x.coerceIn(-1.0, 1.0)))
    private fun acosDeg(x: Double): Double = Math.toDegrees(acos(x.coerceIn(-1.0, 1.0)))
    private fun atanDeg(x: Double): Double = Math.toDegrees(atan(x))
    private fun atan2Deg(y: Double, x: Double): Double = Math.toDegrees(atan2(y, x))
}
