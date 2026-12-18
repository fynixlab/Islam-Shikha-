package com.example.ui.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Brightness4
import androidx.compose.material.icons.filled.Campaign
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.FormatQuote
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.OpenInNew
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material.icons.filled.WbTwilight
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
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
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.R
import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.WorshipDayEntity
import com.example.data.model.CityLocation
import com.example.data.model.CloudAppConfig
import com.example.data.model.CloudHadith
import com.example.data.model.CloudNotification
import com.example.data.model.CloudSponsor
import com.example.data.model.DailyPrayerTimes
import com.example.data.preferences.UserSettings
import com.example.data.verified.HadithCatalog
import com.example.data.verified.QuranCatalog
import com.example.data.verified.StoryLibraryCatalog
import com.example.ui.CountdownState
import com.example.ui.components.CityPickerSheet
import com.example.ui.components.NoorCard
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import com.google.firebase.auth.FirebaseUser
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun HomeDashboardScreen(
    settings: UserSettings,
    location: CityLocation,
    prayerTimes: DailyPrayerTimes,
    countdown: CountdownState,
    todayWorship: WorshipDayEntity,
    currentUser: FirebaseUser? = null,
    cloudHadiths: List<CloudHadith> = emptyList(),
    cloudSponsors: List<CloudSponsor> = emptyList(),
    cloudNotifications: List<CloudNotification> = emptyList(),
    appConfig: CloudAppConfig? = null,
    onSelectCity: (String) -> Unit,
    onRequestAutoGps: () -> Unit = {},
    onToggleTheme: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenMyProfile: () -> Unit = {},
    onOpenIslamicStatus: () -> Unit = {},
    onOpenPrayerTimes: () -> Unit,
    onOpenSurah: (Int) -> Unit,
    onOpenHadith: () -> Unit,
    onOpenTracker: () -> Unit,
    onOpenTasbih: () -> Unit,
    onOpenQibla: () -> Unit,
    onOpenZakat: () -> Unit,
    onOpenStories: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val context = LocalContext.current
    val lang = settings.language
    var showCityPicker by remember { mutableStateOf(false) }

    val hijriToday = remember { HijriCalendarHelper.todayHijri() }
    val daysToRamadan = remember { HijriCalendarHelper.daysUntilNextRamadan() }
    val liveDate = countdown.currentDateFormatted.ifEmpty {
        SimpleDateFormat("EEE, d MMM yyyy", Locale.ENGLISH).format(Calendar.getInstance().time)
    }
    val liveClock = countdown.currentTimeFormatted.ifEmpty {
        SimpleDateFormat("hh:mm:ss a", Locale.ENGLISH).format(Calendar.getInstance().time)
    }

    val dayOfYear = remember { Calendar.getInstance().get(Calendar.DAY_OF_YEAR) }
    val dailyVerse = remember(dayOfYear) {
        QuranCatalog.featuredDailyVerses[dayOfYear % QuranCatalog.featuredDailyVerses.size]
    }
    val combinedHadiths = remember(cloudHadiths) {
        cloudHadiths.map { it.toHadithItem() } + HadithCatalog.allHadiths
    }
    val dailyHadith = remember(dayOfYear, combinedHadiths) {
        combinedHadiths[dayOfYear % combinedHadiths.size]
    }
    val dailyVerseSurah = remember(dailyVerse) { QuranCatalog.getSurah(dailyVerse.surahNumber) }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false },
            onRequestAutoGps = onRequestAutoGps
        )
    }

    LazyColumn(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 10.dp, bottom = 28.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        // 1. Editorial Top Masthead with App Emblem & Location Chip
        item {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically
            ) {
                Image(
                    painter = painterResource(id = R.drawable.islam_shikkha_logo_1797499625009),
                    contentDescription = NoorStrings.appTitle.get(lang),
                    contentScale = ContentScale.Crop,
                    modifier = Modifier
                        .size(46.dp)
                        .clip(RoundedCornerShape(14.dp))
                        .border(1.dp, palette.gold.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
                )
                Spacer(modifier = Modifier.width(12.dp))
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = NoorStrings.appTitle.get(lang),
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(20.dp))
                            .clickable { showCityPicker = true }
                            .testTag("home_city_selector"),
                        shape = RoundedCornerShape(20.dp),
                        color = palette.surface,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = palette.gold,
                                modifier = Modifier.size(13.dp)
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = location.displayName(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.width(4.dp))
                Surface(
                    shape = CircleShape,
                    color = palette.surface,
                    border = BorderStroke(1.dp, palette.border)
                ) {
                    IconButton(
                        onClick = onToggleTheme,
                        modifier = Modifier.testTag("home_theme_toggle")
                    ) {
                        Icon(
                            imageVector = if (palette.isDark) Icons.Default.WbSunny else Icons.Default.Brightness4,
                            contentDescription = "Toggle Theme",
                            tint = palette.gold,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(4.dp))
                Surface(
                    shape = CircleShape,
                    color = palette.surface,
                    border = BorderStroke(1.dp, palette.border)
                ) {
                    IconButton(
                        onClick = onOpenSettings,
                        modifier = Modifier.testTag("home_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Settings,
                            contentDescription = NoorStrings.settings.get(lang),
                            tint = palette.gold,
                            modifier = Modifier.size(19.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.width(6.dp))
                Surface(
                    shape = CircleShape,
                    color = palette.goldContainer,
                    border = BorderStroke(
                        width = 1.5.dp,
                        color = if (currentUser != null) StatusSuccess else palette.gold
                    )
                ) {
                    IconButton(
                        onClick = onOpenMyProfile,
                        modifier = Modifier.testTag("home_my_profile_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = if (lang == AppLanguage.BENGALI) "মাই প্রোফাইল" else "My Profile",
                            tint = if (currentUser != null) StatusSuccess else palette.goldBright,
                            modifier = Modifier.size(30.dp)
                        )
                    }
                }
            }
        }

        if (appConfig?.announcementEnabled == true && appConfig.announcement(lang).isNotBlank()) {
            item {
                NoorCard(
                    containerColor = palette.goldContainer,
                    borderColor = palette.gold,
                    modifier = Modifier.testTag("home_admin_announcement")
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Campaign, contentDescription = null, tint = palette.goldBright)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = appConfig.announcement(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        val latestBroadcast = cloudNotifications.firstOrNull()
        if (latestBroadcast != null) {
            item {
                NoorCard(
                    containerColor = palette.elevatedCard,
                    borderColor = palette.gold.copy(alpha = 0.7f),
                    modifier = Modifier.testTag("home_cloud_notification_banner")
                ) {
                    Row(verticalAlignment = Alignment.Top) {
                        Icon(
                            imageVector = Icons.Default.NotificationsActive,
                            contentDescription = null,
                            tint = palette.goldBright,
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = latestBroadcast.title(lang),
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = latestBroadcast.body(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary
                            )
                        }
                    }
                }
            }
        }

        // 2. Clean Date, Live Clock & Daily Prayer Timepiece Board
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(24.dp))
                    .clickable(onClick = onOpenPrayerTimes)
                    .testTag("home_prayer_card"),
                shape = RoundedCornerShape(24.dp),
                color = palette.card,
                border = BorderStroke(1.2.dp, palette.gold.copy(alpha = 0.48f))
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.verticalGradient(
                                listOf(palette.elevatedCard, palette.card)
                            )
                        )
                        .padding(18.dp)
                ) {
                    // Top Row: Date + Live Time on Left, Next Prayer Countdown on Right
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.Top
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Surface(
                                shape = RoundedCornerShape(50),
                                color = palette.goldContainer,
                                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = hijriToday.formatted(lang),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.padding(horizontal = 11.dp, vertical = 4.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = liveDate,
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(3.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Box(
                                    modifier = Modifier
                                        .size(7.dp)
                                        .clip(CircleShape)
                                        .background(StatusSuccess)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = liveClock,
                                    style = MaterialTheme.typography.titleLarge,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        Spacer(modifier = Modifier.width(12.dp))

                        Surface(
                            shape = RoundedCornerShape(18.dp),
                            color = palette.surface,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
                        ) {
                            Column(
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalAlignment = Alignment.End
                            ) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(
                                        imageVector = Icons.Default.Schedule,
                                        contentDescription = null,
                                        tint = palette.gold,
                                        modifier = Modifier.size(13.dp)
                                    )
                                    Spacer(modifier = Modifier.width(4.dp))
                                    Text(
                                        text = NoorStrings.nextPrayer.get(lang),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.textSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.height(2.dp))
                                Text(
                                    text = "${countdown.nextPrayerName.get(lang)} • ${countdown.nextPrayerTimeFormatted}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = PrayerTimeCalculator.formatCountdownSeconds(countdown.nextPrayerRemainingSec),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(16.dp))
                    HorizontalDivider(color = palette.border)
                    Spacer(modifier = Modifier.height(14.dp))

                    // Clean 5-Prayer Strip
                    val prayers = listOf(
                        NoorStrings.fajr.get(lang) to prayerTimes.fajrMinutes,
                        NoorStrings.dhuhr.get(lang) to prayerTimes.dhuhrMinutes,
                        NoorStrings.asr.get(lang) to prayerTimes.asrMinutes,
                        NoorStrings.maghrib.get(lang) to prayerTimes.maghribMinutes,
                        NoorStrings.isha.get(lang) to prayerTimes.ishaMinutes
                    )
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(6.dp)
                    ) {
                        prayers.forEach { (label, mins) ->
                            val isNext = label == countdown.nextPrayerName.get(lang)
                            Column(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(14.dp))
                                    .background(
                                        if (isNext) palette.gold
                                        else palette.surface
                                    )
                                    .border(
                                        width = 1.dp,
                                        color = if (isNext) palette.goldBright else palette.border,
                                        shape = RoundedCornerShape(14.dp)
                                    )
                                    .padding(vertical = 9.dp, horizontal = 4.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (isNext) palette.background else palette.textSecondary,
                                    fontWeight = if (isNext) FontWeight.Bold else FontWeight.Medium,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Spacer(modifier = Modifier.height(3.dp))
                                Text(
                                    text = PrayerTimeCalculator.formatMinutes12h(mins)
                                        .replace(" AM", "")
                                        .replace(" PM", ""),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (isNext) palette.background else palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(14.dp))

                    // Sehri & Iftar Dual Dock
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        SehriIftarDockTile(
                            modifier = Modifier.weight(1f),
                            label = NoorStrings.sehriEnds.get(lang),
                            countdown = PrayerTimeCalculator.formatCountdownSeconds(countdown.sehriRemainingSec),
                            exactTime = PrayerTimeCalculator.formatMinutes(prayerTimes.sehriEndMinutes, settings.use24HourFormat),
                            icon = Icons.Default.NightsStay
                        )
                        SehriIftarDockTile(
                            modifier = Modifier.weight(1f),
                            label = NoorStrings.iftarTime.get(lang),
                            countdown = PrayerTimeCalculator.formatCountdownSeconds(countdown.iftarRemainingSec),
                            exactTime = PrayerTimeCalculator.formatMinutes(prayerTimes.iftarMinutes, settings.use24HourFormat),
                            icon = Icons.Default.WbTwilight
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))

                    // Location-based Sunrise & Sunset Strip
                    Surface(
                        modifier = Modifier
                            .fillMaxWidth()
                            .testTag("home_sunrise_sunset_strip"),
                        shape = RoundedCornerShape(14.dp),
                        color = palette.surface.copy(alpha = 0.72f),
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(horizontal = 12.dp, vertical = 9.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                modifier = Modifier.weight(1f),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WbSunny,
                                    contentDescription = NoorStrings.sunrise.get(lang),
                                    tint = palette.goldBright,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${NoorStrings.sunrise.get(lang)}: ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = PrayerTimeCalculator.formatMinutes(prayerTimes.sunriseMinutes, settings.use24HourFormat),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                            Row(
                                modifier = Modifier.weight(1f),
                                horizontalArrangement = Arrangement.End,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Icon(
                                    imageVector = Icons.Default.WbTwilight,
                                    contentDescription = NoorStrings.sunset.get(lang),
                                    tint = palette.gold,
                                    modifier = Modifier.size(16.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${NoorStrings.sunset.get(lang)}: ",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                                Text(
                                    text = PrayerTimeCalculator.formatMinutes(prayerTimes.sunsetMinutes, settings.use24HourFormat),
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    maxLines = 1
                                )
                            }
                        }
                    }
                }
            }
        }

        // 2B. Separate Large Prominent Ramadan Countdown Card
        item {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("home_ramadan_countdown_card"),
                shape = RoundedCornerShape(22.dp),
                color = palette.surface,
                border = BorderStroke(1.2.dp, palette.gold.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(palette.heroTop, palette.goldContainer)
                            )
                        )
                        .padding(horizontal = 18.dp, vertical = 16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = if (hijriToday.month == 9) {
                                NoorStrings.ramadanDay.get(lang)
                            } else {
                                when (lang) {
                                    AppLanguage.BENGALI -> "পবিত্র রমজানের বাকি"
                                    AppLanguage.ENGLISH -> "Countdown to Holy Ramadan"
                                    AppLanguage.ARABIC -> "المتبقي على شهر رمضان"
                                    else -> "Countdown to Holy Ramadan"
                                }
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.textSecondary,
                            fontWeight = FontWeight.SemiBold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.Bottom) {
                            Text(
                                text = if (hijriToday.month == 9) {
                                    when (lang) {
                                        AppLanguage.BENGALI -> "${hijriToday.day} তম দিন"
                                        AppLanguage.ENGLISH -> "Day ${hijriToday.day}"
                                        AppLanguage.ARABIC -> "اليوم ${hijriToday.day}"
                                        else -> "Day ${hijriToday.day}"
                                    }
                                } else {
                                    when (lang) {
                                        AppLanguage.BENGALI -> "${daysToRamadan.first} দিন"
                                        AppLanguage.ENGLISH -> "${daysToRamadan.first} Days"
                                        AppLanguage.ARABIC -> "${daysToRamadan.first} يوم"
                                        else -> "${daysToRamadan.first} Days"
                                    }
                                },
                                fontSize = 32.sp,
                                lineHeight = 36.sp,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Surface(
                                modifier = Modifier.padding(bottom = 4.dp),
                                shape = RoundedCornerShape(10.dp),
                                color = palette.surface.copy(alpha = 0.85f),
                                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                            ) {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "${daysToRamadan.second} হিজরি"
                                        AppLanguage.ENGLISH -> "${daysToRamadan.second} AH"
                                        AppLanguage.ARABIC -> "${daysToRamadan.second} هـ"
                                        else -> "${daysToRamadan.second} AH"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.width(12.dp))

                    Box(
                        modifier = Modifier
                            .size(56.dp)
                            .clip(CircleShape)
                            .background(palette.gold.copy(alpha = 0.16f))
                            .border(1.2.dp, palette.gold.copy(alpha = 0.65f), CircleShape),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.NightsStay,
                            contentDescription = null,
                            tint = palette.goldBright,
                            modifier = Modifier.size(28.dp)
                        )
                    }
                }
            }
        }

        // 2b. Islamic Status & My Profile Quick Strip
        item {
            NoorCard(
                onClick = onOpenIslamicStatus,
                containerColor = palette.card,
                borderColor = palette.gold.copy(alpha = 0.5f),
                modifier = Modifier.testTag("home_islamic_status_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Row(
                        verticalAlignment = Alignment.CenterVertically,
                        modifier = Modifier.weight(1f)
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(palette.goldContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.AutoAwesome,
                                contentDescription = null,
                                tint = palette.goldBright
                            )
                        }
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "ইসলামিক স্ট্যাটাস" else "Islamic Status",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = appConfig?.featuredStatus(lang)?.takeIf { it.isNotBlank() }
                                    ?: if (lang == AppLanguage.BENGALI)
                                        "দৈনিক ইসলামিক বাণী ও স্ট্যাটাস পড়ুন ও শেয়ার করুন"
                                    else "Read & share daily verified Islamic Statuses",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                                maxLines = 1,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = palette.goldBright
                    )
                }
            }
        }

        val activeSponsor = if (appConfig?.sponsorBannerEnabled != false) {
            cloudSponsors.firstOrNull { it.placement == "home" } ?: cloudSponsors.firstOrNull()
        } else {
            null
        }
        if (activeSponsor != null) {
            item {
                val safeUrl = activeSponsor.safeHttpsUrl()
                NoorCard(
                    containerColor = palette.elevatedCard,
                    borderColor = palette.gold.copy(alpha = 0.65f),
                    modifier = Modifier.testTag("home_sponsor_card")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = activeSponsor.sponsorName,
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = palette.goldContainer,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "বিজ্ঞাপন • Sponsored" else "Sponsored",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.goldBright,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeSponsor.title(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    if (activeSponsor.description(lang).isNotBlank()) {
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = activeSponsor.description(lang),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                    }
                    if (safeUrl != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = {
                                runCatching {
                                    context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(safeUrl)))
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .defaultMinSize(minHeight = 48.dp)
                                .testTag("home_sponsor_cta_button"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.gold,
                                contentColor = Color(0xFF0A211C)
                            )
                        ) {
                            Text(
                                text = activeSponsor.ctaLabel(lang),
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Icon(
                                imageVector = Icons.Default.OpenInNew,
                                contentDescription = null,
                                modifier = Modifier.size(16.dp)
                            )
                        }
                    }
                }
            }
        }

        // 3. Featured Learning Banner: Islamic Stories & Hadith Library
        item {
            val verifiedCount = remember { StoryLibraryCatalog.verifiedStories.size }
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .clip(RoundedCornerShape(20.dp))
                    .clickable(onClick = onOpenStories)
                    .testTag("home_stories_hadith_btn"),
                shape = RoundedCornerShape(20.dp),
                color = palette.card,
                border = BorderStroke(1.2.dp, palette.gold.copy(alpha = 0.65f)),
                tonalElevation = 3.dp
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(
                            Brush.horizontalGradient(
                                listOf(
                                    palette.goldContainer,
                                    palette.card
                                )
                            )
                        )
                        .padding(horizontal = 16.dp, vertical = 14.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(
                        modifier = Modifier
                            .size(46.dp)
                            .clip(RoundedCornerShape(14.dp))
                            .background(palette.gold.copy(alpha = 0.2f))
                            .border(1.dp, palette.gold.copy(alpha = 0.55f), RoundedCornerShape(14.dp)),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = Icons.Default.AutoStories,
                            contentDescription = null,
                            tint = palette.goldBright,
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(12.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = NoorStrings.storiesAndHadithTitle.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.height(2.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "নবী-রাসূল, সাহাবী ও সহিহ হাদিস • $verifiedCount+ যাচাইকৃত"
                                AppLanguage.ENGLISH -> "Prophets, Seerah & Sahih Hadith • $verifiedCount Verified"
                                AppLanguage.ARABIC -> "قصص الأنبياء والسيرة والأحاديث • $verifiedCount موثق"
                                else -> "Prophets, Seerah & Sahih Hadith • $verifiedCount Verified"
                            },
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }
                    Spacer(modifier = Modifier.width(8.dp))
                    Surface(
                        shape = RoundedCornerShape(14.dp),
                        color = palette.gold
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 7.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "পড়ুন"
                                    AppLanguage.ENGLISH -> "Read"
                                    AppLanguage.ARABIC -> "اقرأ"
                                    else -> "Read"
                                },
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.background,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.width(3.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                                contentDescription = NoorStrings.storiesAndHadithTitle.get(lang),
                                tint = palette.background,
                                modifier = Modifier.size(15.dp)
                            )
                        }
                    }
                }
            }
        }

        // 4. 2x2 Quick Tools Bento Grid (Clean, Balanced, Zero Horizontal Clipping)
        item {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    text = NoorStrings.quickActions.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoToolTile(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        title = NoorStrings.digitalTasbih.get(lang),
                        icon = Icons.Default.RadioButtonChecked,
                        onClick = onOpenTasbih,
                        tag = "quick_tasbih"
                    )
                    BentoToolTile(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        title = NoorStrings.qiblaCompass.get(lang),
                        icon = Icons.Default.Explore,
                        onClick = onOpenQibla,
                        tag = "quick_qibla"
                    )
                }
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(IntrinsicSize.Max),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    BentoToolTile(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        title = NoorStrings.zakatCalculator.get(lang),
                        icon = Icons.Default.AccountBalanceWallet,
                        onClick = onOpenZakat,
                        tag = "quick_zakat"
                    )
                    BentoToolTile(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight(),
                        title = NoorStrings.hadithCollection.get(lang),
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        onClick = onOpenHadith,
                        tag = "quick_hadith"
                    )
                }
            }
        }

        // 5. Daily Worship Progress Card
        item {
            val percent = todayWorship.completionPercent()
            NoorCard(
                onClick = onOpenTracker,
                modifier = Modifier.testTag("home_worship_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        CircularProgressIndicator(
                            progress = { percent / 100f },
                            modifier = Modifier.size(68.dp),
                            color = palette.gold,
                            trackColor = palette.border,
                            strokeWidth = 6.dp
                        )
                        Text(
                            text = "$percent%",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.width(16.dp))
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = NoorStrings.dailyWorshipProgress.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = StatusSuccess,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = "${NoorStrings.dailySalah.get(lang)}: ${todayWorship.salahCount()}/5 • ${NoorStrings.quranGoal.get(lang)}: ${todayWorship.quranPagesRead}/${settings.quranDailyPageGoal}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = NoorStrings.worshipTracker.get(lang) + " →",
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.gold,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
        }

        // 6. Today's Quran Verse Card (Editorial Parchment Highlight)
        item {
            NoorCard(
                containerColor = palette.parchmentBg,
                borderColor = palette.gold.copy(alpha = 0.65f),
                onClick = { onOpenSurah(dailyVerse.surahNumber) },
                modifier = Modifier.testTag("home_daily_verse_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = "${NoorStrings.todaysVerse.get(lang)} (${dailyVerse.surahNumber}:${dailyVerse.ayahNumber})",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.parchmentText,
                        fontWeight = FontWeight.Bold
                    )
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = Color(0x26B58E3D)
                    ) {
                        Text(
                            text = dailyVerseSurah.displayTitle(lang),
                            style = MaterialTheme.typography.labelMedium,
                            color = Color(0xFF7D5C1A),
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = dailyVerse.arabicText,
                    fontFamily = AmiriFontFamily,
                    fontSize = 22.sp,
                    lineHeight = 36.sp,
                    color = palette.parchmentText,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> dailyVerse.bengaliTranslation
                        AppLanguage.ENGLISH -> dailyVerse.englishTranslation
                        AppLanguage.ARABIC -> dailyVerse.transliteration
                        else -> dailyVerse.englishTranslation
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.parchmentText.copy(alpha = 0.88f)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.End,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = NoorStrings.readMore.get(lang),
                        style = MaterialTheme.typography.labelLarge,
                        color = Color(0xFF7D5C1A),
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(4.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                        contentDescription = null,
                        tint = Color(0xFF7D5C1A),
                        modifier = Modifier.size(16.dp)
                    )
                }
            }
        }

        // 7. Daily Hadith Card
        item {
            NoorCard(
                onClick = onOpenHadith,
                modifier = Modifier.testTag("home_daily_hadith_card")
            ) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.FormatQuote,
                            contentDescription = null,
                            tint = palette.gold
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = NoorStrings.dailyHadith.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Text(
                        text = NoorStrings.viewAll.get(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.gold,
                        fontWeight = FontWeight.SemiBold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = dailyHadith.arabic,
                    fontFamily = AmiriFontFamily,
                    fontSize = 19.sp,
                    lineHeight = 32.sp,
                    color = palette.goldBright,
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> dailyHadith.translationBn
                        AppLanguage.ENGLISH -> dailyHadith.translationEn
                        AppLanguage.ARABIC -> dailyHadith.arabic
                        else -> dailyHadith.translationEn
                    },
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textPrimary
                )
                Spacer(modifier = Modifier.height(8.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = palette.surface
                ) {
                    Text(
                        text = dailyHadith.reference,
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.gold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

@Composable
private fun SehriIftarDockTile(
    modifier: Modifier = Modifier,
    label: String,
    countdown: String,
    exactTime: String,
    icon: ImageVector
) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(16.dp),
        color = palette.surface.copy(alpha = 0.85f),
        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.35f))
    ) {
        Column(modifier = Modifier.padding(12.dp)) {
            Row(verticalAlignment = Alignment.CenterVertically) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = palette.goldBright,
                    modifier = Modifier.size(14.dp)
                )
                Spacer(modifier = Modifier.width(5.dp))
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.Bottom
            ) {
                Text(
                    text = countdown,
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = exactTime,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.SemiBold
                )
            }
        }
    }
}

@Composable
private fun BentoToolTile(
    modifier: Modifier = Modifier,
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 64.dp)
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(18.dp),
        color = palette.card,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(horizontal = 12.dp, vertical = 12.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(38.dp)
                    .clip(RoundedCornerShape(11.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = null,
                    tint = palette.gold,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.width(10.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelLarge,
                color = palette.textPrimary,
                fontWeight = FontWeight.SemiBold,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis,
                modifier = Modifier.weight(1f)
            )
        }
    }
}
