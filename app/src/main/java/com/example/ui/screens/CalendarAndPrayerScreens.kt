package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.os.Build
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Notifications
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.NotificationsOff
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.Verified
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.core.notifications.PrayerNotificationHelper
import com.example.data.model.CityLocation
import com.example.data.model.DailyPrayerTimes
import com.example.data.model.RamadanDaySchedule
import com.example.data.preferences.UserSettings
import com.example.ui.CountdownState
import com.example.ui.components.CityPickerSheet
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalNoorPalette

@Composable
fun RamadanCalendarScreen(
    settings: UserSettings,
    location: CityLocation,
    countdown: CountdownState,
    ramadanYear: Int,
    schedule: List<RamadanDaySchedule>,
    onSelectCity: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    var showCityPicker by remember { mutableStateOf(false) }
    val hijriToday = remember { HijriCalendarHelper.todayHijri() }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.ramadanCalendar.get(lang),
            subtitle = "${location.displayName(lang)} • $ramadanYear AH",
            trailingAction = {
                IconButton(
                    onClick = { showCityPicker = true },
                    modifier = Modifier.testTag("calendar_city_picker")
                ) {
                    Icon(Icons.Default.LocationOn, contentDescription = "City", tint = palette.gold)
                }
            }
        )

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = palette.heroTop,
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.5f))
                ) {
                    Column(
                        modifier = Modifier
                            .background(Brush.horizontalGradient(listOf(palette.heroTop, palette.heroBottom)))
                            .padding(16.dp)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column {
                                Text(
                                    text = if (hijriToday.month == 9) "${NoorStrings.ramadanDay.get(lang)} ${hijriToday.day}" else "$ramadanYear AH Timetable",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = GoldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Verified,
                                        contentDescription = null,
                                        tint = GoldPrimary,
                                        modifier = Modifier.size(14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = "${NoorStrings.astronomicalSource.get(lang)} • ${settings.calculationMethod.title(lang)}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFFDCE8DF)
                                    )
                                }
                            }
                            Column(horizontalAlignment = Alignment.End) {
                                Text(
                                    text = NoorStrings.iftarTime.get(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = Color(0xFFBBD0C7)
                                )
                                Text(
                                    text = PrayerTimeCalculator.formatCountdownSeconds(countdown.iftarRemainingSec),
                                    style = MaterialTheme.typography.titleMedium,
                                    color = GoldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            // Table Header
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = palette.elevatedCard
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 10.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text("#", Modifier.weight(0.6f), style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold)
                        Text("Date", Modifier.weight(1.2f), style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold)
                        Text(NoorStrings.sehri.get(lang), Modifier.weight(1.1f), style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Text(NoorStrings.fajr.get(lang), Modifier.weight(1.1f), style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold, textAlign = TextAlign.Center)
                        Text(NoorStrings.iftar.get(lang), Modifier.weight(1.1f), style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold, textAlign = TextAlign.End)
                    }
                }
            }

            items(schedule, key = { it.ramadanDay }) { row ->
                val highlight = row.isToday || (hijriToday.month != 9 && row.ramadanDay == 1)
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(12.dp),
                    color = if (highlight) palette.goldContainer else palette.card,
                    border = BorderStroke(1.dp, if (highlight) palette.gold else palette.border)
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(horizontal = 12.dp, vertical = 11.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = "${row.ramadanDay}",
                            modifier = Modifier.weight(0.6f),
                            style = MaterialTheme.typography.labelLarge,
                            color = if (highlight) palette.gold else palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = row.gregorianDateLabel,
                            modifier = Modifier.weight(1.2f),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                        Text(
                            text = PrayerTimeCalculator.formatMinutes(row.times.sehriEndMinutes, settings.use24HourFormat).replace(" AM", ""),
                            modifier = Modifier.weight(1.1f),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textPrimary,
                            textAlign = TextAlign.Center,
                            fontWeight = FontWeight.Medium
                        )
                        Text(
                            text = PrayerTimeCalculator.formatMinutes(row.times.fajrMinutes, settings.use24HourFormat).replace(" AM", ""),
                            modifier = Modifier.weight(1.1f),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center
                        )
                        Text(
                            text = PrayerTimeCalculator.formatMinutes(row.times.iftarMinutes, settings.use24HourFormat).replace(" PM", ""),
                            modifier = Modifier.weight(1.1f),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.gold,
                            textAlign = TextAlign.End,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }

            item {
                OutlinedButton(
                    onClick = {
                        val summary = buildString {
                            appendLine("Islam Shikkha $ramadanYear AH Timetable - ${location.displayName(lang)}")
                            schedule.take(10).forEach {
                                appendLine("Day ${it.ramadanDay} (${it.gregorianDateLabel}): Sehri ${PrayerTimeCalculator.formatMinutes(it.times.sehriEndMinutes, settings.use24HourFormat)} | Iftar ${PrayerTimeCalculator.formatMinutes(it.times.iftarMinutes, settings.use24HourFormat)}")
                            }
                        }
                        val intent = Intent(Intent.ACTION_SEND).apply {
                            type = "text/plain"
                            putExtra(Intent.EXTRA_TEXT, summary)
                        }
                        context.startActivity(Intent.createChooser(intent, "Share Ramadan Timetable"))
                    },
                    modifier = Modifier.fillMaxWidth().padding(vertical = 8.dp)
                ) {
                    Icon(Icons.Default.Share, contentDescription = null, tint = palette.gold)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "সময়সূচি শেয়ার করুন"
                            AppLanguage.ENGLISH -> "Share Timetable"
                            AppLanguage.ARABIC -> "مشاركة الجدول"
                            else -> "Share Timetable"
                        },
                        color = palette.gold
                    )
                }
            }
        }
    }
}

@Composable
fun PrayerTimesScreen(
    settings: UserSettings,
    location: CityLocation,
    prayerTimes: DailyPrayerTimes,
    countdown: CountdownState,
    onBack: () -> Unit,
    onSelectCity: (String) -> Unit,
    onToggleNotification: (String, Boolean) -> Unit,
    onOpenAdvancedPrayerSettings: () -> Unit = {},
    onOpenSmartNotifications: () -> Unit = {}
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    var showCityPicker by remember { mutableStateOf(false) }
    var notifStatusMsg by remember { mutableStateOf<String?>(null) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            PrayerNotificationHelper.showPrayerNotification(
                context = context,
                title = NoorStrings.appTitle.get(lang),
                message = "${NoorStrings.nextPrayer.get(lang)}: ${countdown.nextPrayerName.get(lang)} at ${countdown.nextPrayerTimeFormatted}"
            )
            notifStatusMsg = "Alert sent!"
        } else {
            notifStatusMsg = "Notification permission denied."
        }
    }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.prayerTimes.get(lang),
            subtitle = location.displayName(lang),
            onBack = onBack,
            trailingAction = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(onClick = onOpenAdvancedPrayerSettings) {
                        Icon(Icons.Default.Tune, contentDescription = "Prayer Offsets & Methods", tint = palette.gold)
                    }
                    IconButton(onClick = { showCityPicker = true }) {
                        Icon(Icons.Default.LocationOn, contentDescription = "City", tint = palette.gold)
                    }
                }
            }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(22.dp),
                    color = palette.heroTop,
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier
                            .background(Brush.verticalGradient(listOf(palette.heroTop, palette.heroBottom)))
                            .padding(20.dp),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Text(
                            text = NoorStrings.nextPrayer.get(lang),
                            style = MaterialTheme.typography.labelLarge,
                            color = Color(0xFFDCE8DF)
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = countdown.nextPrayerName.get(lang),
                            style = MaterialTheme.typography.headlineMedium,
                            color = GoldBright,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = PrayerTimeCalculator.formatCountdownSeconds(countdown.nextPrayerRemainingSec),
                            style = MaterialTheme.typography.displaySmall,
                            color = Color.White,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = countdown.nextPrayerTimeFormatted,
                            style = MaterialTheme.typography.bodySmall,
                            color = GoldPrimary
                        )
                    }
                }
            }

            val rows = listOf(
                Triple("sehri", NoorStrings.sehriEnds.get(lang), prayerTimes.sehriEndMinutes to settings.notifySehri),
                Triple("fajr", NoorStrings.fajr.get(lang), prayerTimes.fajrMinutes to settings.notifyFajr),
                Triple("sunrise", NoorStrings.sunrise.get(lang), prayerTimes.sunriseMinutes to settings.notifySunrise),
                Triple("dhuhr", NoorStrings.dhuhr.get(lang), prayerTimes.dhuhrMinutes to settings.notifyDhuhr),
                Triple("asr", NoorStrings.asr.get(lang), prayerTimes.asrMinutes to settings.notifyAsr),
                Triple("sunset", NoorStrings.sunset.get(lang), prayerTimes.sunsetMinutes to settings.notifySunset),
                Triple("maghrib", "${NoorStrings.maghrib.get(lang)} (${NoorStrings.iftar.get(lang)})", prayerTimes.maghribMinutes to settings.notifyMaghrib),
                Triple("isha", NoorStrings.isha.get(lang), prayerTimes.ishaMinutes to settings.notifyIsha)
            )

            items(rows, key = { it.first }) { (key, title, pair) ->
                val (minutes, enabled) = pair
                val isPrayerWaqt = key in setOf("fajr", "dhuhr", "asr", "maghrib", "isha")
                val isNext = isPrayerWaqt && title.startsWith(countdown.nextPrayerName.get(lang))
                NoorCard(
                    containerColor = if (isNext) palette.goldContainer else palette.card,
                    borderColor = if (isNext) palette.gold else palette.border
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = title,
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = if (isNext) FontWeight.Bold else FontWeight.SemiBold
                            )
                            Text(
                                text = PrayerTimeCalculator.formatMinutes(minutes, settings.use24HourFormat),
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.gold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        IconButton(
                            onClick = { onToggleNotification(key, !enabled) },
                            modifier = Modifier.testTag("notify_toggle_$key")
                        ) {
                            Icon(
                                imageVector = if (enabled) Icons.Default.NotificationsActive else Icons.Default.NotificationsOff,
                                contentDescription = "Toggle alert for $title",
                                tint = if (enabled) palette.gold else palette.textSecondary
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = {
                        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                            !PrayerNotificationHelper.hasNotificationPermission(context)
                        ) {
                            notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                        } else {
                            PrayerNotificationHelper.showPrayerNotification(
                                context = context,
                                title = NoorStrings.appTitle.get(lang),
                                message = "${NoorStrings.nextPrayer.get(lang)}: ${countdown.nextPrayerName.get(lang)} (${countdown.nextPrayerTimeFormatted})"
                            )
                            notifStatusMsg = "Alert sent!"
                        }
                    },
                    modifier = Modifier.fillMaxWidth().height(50.dp).testTag("send_test_notification_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.gold,
                        contentColor = Color(0xFF0A211C)
                    ),
                    shape = RoundedCornerShape(16.dp)
                ) {
                    Icon(Icons.Default.Notifications, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(NoorStrings.sendTestNotification.get(lang), fontWeight = FontWeight.Bold)
                }
                if (notifStatusMsg != null) {
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = notifStatusMsg!!,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.gold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    OutlinedButton(
                        onClick = onOpenAdvancedPrayerSettings,
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "সময় সমন্বয় ও ১২/২৪ঘ" else "Prayer Offsets",
                            color = palette.goldBright,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                    OutlinedButton(
                        onClick = onOpenSmartNotifications,
                        modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "স্মার্ট রিমাইন্ডার" else "Smart Alerts",
                            color = palette.goldBright,
                            style = MaterialTheme.typography.labelMedium
                        )
                    }
                }
            }
        }
    }
}
