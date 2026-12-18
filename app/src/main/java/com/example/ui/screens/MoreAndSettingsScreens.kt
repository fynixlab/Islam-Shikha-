package com.example.ui.screens

import android.Manifest
import android.annotation.SuppressLint
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.material.icons.automirrored.filled.Article
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.AccountCircle
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.PlaylistAddCheck
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.Translate
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.core.content.ContextCompat
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.core.location.AutoLocationHelper
import com.example.data.local.WorshipDayEntity
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.CityLocation
import com.example.data.model.ThemeMode
import com.example.data.preferences.UserSettings
import com.example.data.sync.CloudSyncStatus
import com.example.ui.components.CityPickerSheet
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AndalusSapphireNoorPalette
import com.example.ui.theme.DarkNoorPalette
import com.example.ui.theme.LightNoorPalette
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.MadinahGreenNoorPalette
import com.example.ui.theme.MakkahRoyalNoorPalette
import com.example.ui.theme.StatusSuccess

private data class FeatureTileSpec(
    val title: String,
    val icon: ImageVector,
    val tag: String,
    val onClick: () -> Unit
)

@Composable
fun MoreMenuScreen(
    settings: UserSettings,
    todayWorship: WorshipDayEntity,
    onOpenIslamicStatus: () -> Unit = {},
    onOpenQuran: () -> Unit,
    onOpenDua: () -> Unit,
    onOpenAsmaulHusna: () -> Unit,
    onOpenHadith: () -> Unit,
    onOpenRuqyah: () -> Unit,
    onOpenArticles: () -> Unit,
    onOpenPrayerTimes: () -> Unit,
    onOpenTasbih: () -> Unit,
    onOpenTracker: () -> Unit,
    onOpenQazaTracker: () -> Unit,
    onOpenMahfelTracker: () -> Unit,
    onOpenUmrahTracker: () -> Unit,
    onOpenTools: () -> Unit,
    onOpenQibla: () -> Unit,
    onOpenZakat: () -> Unit,
    onOpenHijriCalendar: () -> Unit,
    onOpenMosqueFinder: () -> Unit,
    onOpenSettings: () -> Unit,
    onOpenAbout: () -> Unit,
    onOpenSourceCenter: () -> Unit = {},
    onOpenVerificationCenter: () -> Unit = {},
    onOpenAdvancedPrayerSettings: () -> Unit = {},
    onOpenAdvancedReadingSettings: () -> Unit = {},
    onOpenSmartNotifications: () -> Unit = {},
    onOpenBackupRestore: () -> Unit = {}
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val percent = todayWorship.completionPercent()

    val knowledgeItems = listOf(
        FeatureTileSpec(NoorStrings.alQuran.get(lang), Icons.AutoMirrored.Filled.MenuBook, "feat_quran", onOpenQuran),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "আসমাউল হুসনা" else "99 Names",
            Icons.Default.AutoAwesome,
            "feat_asmaul_husna",
            onOpenAsmaulHusna
        ),
        FeatureTileSpec(NoorStrings.hadithCollection.get(lang), Icons.Default.Favorite, "feat_hadith", onOpenHadith),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "ইসলামিক স্ট্যাটাস" else "Islamic Status",
            Icons.Default.CloudDone,
            "feat_islamic_status",
            onOpenIslamicStatus
        ),
        FeatureTileSpec(NoorStrings.duaAndAzkar.get(lang), Icons.Default.VolunteerActivism, "feat_dua", onOpenDua),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "রুকইয়াহ" else "Ruqyah",
            Icons.Default.Shield,
            "feat_ruqyah",
            onOpenRuqyah
        ),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "নির্বাচিত প্রবন্ধ" else "Articles",
            Icons.AutoMirrored.Filled.Article,
            "feat_articles",
            onOpenArticles
        )
    )

    val toolItems = listOf(
        FeatureTileSpec(NoorStrings.qiblaCompass.get(lang), Icons.Default.Explore, "feat_qibla", onOpenQibla),
        FeatureTileSpec(NoorStrings.digitalTasbih.get(lang), Icons.Default.RadioButtonChecked, "feat_tasbih", onOpenTasbih),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "কাজা ট্র্যাকার" else "Qaza Tracker",
            Icons.Default.PlaylistAddCheck,
            "feat_qaza",
            onOpenQazaTracker
        ),
        FeatureTileSpec(NoorStrings.mosqueFinder.get(lang), Icons.Default.Mosque, "feat_mosques", onOpenMosqueFinder),
        FeatureTileSpec(NoorStrings.islamicCalendar.get(lang), Icons.Default.CalendarMonth, "feat_hijri", onOpenHijriCalendar),
        FeatureTileSpec(NoorStrings.zakatCalculator.get(lang), Icons.Default.AccountBalanceWallet, "feat_zakat", onOpenZakat),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "মাহফিল ট্র্যাকার" else "Mahfel Log",
            Icons.Default.EventNote,
            "feat_mahfel",
            onOpenMahfelTracker
        ),
        FeatureTileSpec(
            if (lang == AppLanguage.BENGALI) "উমরাহ ট্র্যাকার" else "Umrah Guide",
            Icons.Default.CheckCircle,
            "feat_umrah",
            onOpenUmrahTracker
        )
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.moreFeatures.get(lang),
            subtitle = NoorStrings.appTitle.get(lang)
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Top Daily Amal Progress Banner (matching Reference Screenshot 4 top banner in Dark Gold)
            item {
                NoorCard(
                    containerColor = palette.elevatedCard,
                    borderColor = palette.gold.copy(alpha = 0.65f),
                    onClick = onOpenTracker,
                    modifier = Modifier.testTag("more_amal_banner")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "আজকের আমল ট্র্যাক করুন"
                                    AppLanguage.ENGLISH -> "Track Today's Amal"
                                    AppLanguage.ARABIC -> "تابع أعمالك اليومية"
                                    else -> "Track Today's Amal"
                                },
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "নামাজ ${todayWorship.salahCount()}/৫ • ইস্তিগফার ${todayWorship.istighfarCount} • দরুদ ${todayWorship.duroodCount}"
                                    AppLanguage.ENGLISH -> "Salah ${todayWorship.salahCount()}/5 • Istighfar ${todayWorship.istighfarCount} • Durood ${todayWorship.duroodCount}"
                                    AppLanguage.ARABIC -> "الصلوات ${todayWorship.salahCount()}/٥ • الاستغفار ${todayWorship.istighfarCount}"
                                    else -> "Salah ${todayWorship.salahCount()}/5 • Istighfar ${todayWorship.istighfarCount} • Durood ${todayWorship.duroodCount}"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Surface(
                            shape = CircleShape,
                            color = palette.goldContainer,
                            border = BorderStroke(1.5.dp, palette.gold)
                        ) {
                            Text(
                                text = "$percent%",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp)
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    LinearProgressIndicator(
                        progress = { percent / 100f },
                        modifier = Modifier.fillMaxWidth().height(6.dp).clip(RoundedCornerShape(3.dp)),
                        color = palette.goldBright,
                        trackColor = palette.surface
                    )
                }
            }

            // Section 1: Essential Islamic Knowledge (প্রয়োজনীয় ইসলামিক জ্ঞান)
            item {
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "প্রয়োজনীয় ইসলামিক জ্ঞান"
                        AppLanguage.ENGLISH -> "Essential Islamic Knowledge"
                        AppLanguage.ARABIC -> "العلوم الإسلامية الأساسية"
                        else -> "Essential Islamic Knowledge"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                FeatureGridRows(items = knowledgeItems, columns = 3)
            }

            // Section 2: Islamic Tools (ইসলামিক টুলস)
            item {
                Text(
                    text = NoorStrings.islamicTools.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            }

            item {
                FeatureGridRows(items = toolItems, columns = 3)
            }

            // Section 3: App Utilities (Prayer Times, All Tools, Settings, About)
            item {
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "সেবা ও সেটিংস"
                        AppLanguage.ENGLISH -> "Utilities & Settings"
                        AppLanguage.ARABIC -> "الإعدادات والخدمات"
                        else -> "Utilities & Settings"
                    },
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            }

            item { MoreNavCard(NoorStrings.prayerTimes.get(lang), Icons.Default.AccessTime, onOpenPrayerTimes, "more_prayer_times") }
            item { MoreNavCard(NoorStrings.islamicTools.get(lang), Icons.Default.Explore, onOpenTools, "more_tools") }
            item { MoreNavCard(NoorStrings.sourceCenterTitle.get(lang), Icons.Default.MenuBook, onOpenSourceCenter, "more_source_center") }
            item { MoreNavCard(NoorStrings.verificationAndReportsTitle.get(lang), Icons.Default.Flag, onOpenVerificationCenter, "more_verification_reports") }
            item { MoreNavCard(NoorStrings.advancedPrayerSettingsTitle.get(lang), Icons.Default.Tune, onOpenAdvancedPrayerSettings, "more_advanced_prayer") }
            item { MoreNavCard(NoorStrings.advancedReadingSettingsTitle.get(lang), Icons.Default.FormatSize, onOpenAdvancedReadingSettings, "more_advanced_reading") }
            item { MoreNavCard(NoorStrings.smartNotificationsTitle.get(lang), Icons.Default.NotificationsActive, onOpenSmartNotifications, "more_smart_notifications") }
            item { MoreNavCard(NoorStrings.backupRestoreTitle.get(lang), Icons.Default.Backup, onOpenBackupRestore, "more_backup_restore") }
            item { MoreNavCard(NoorStrings.settings.get(lang), Icons.Default.Settings, onOpenSettings, "more_settings") }
            item { MoreNavCard(NoorStrings.aboutOptionTitle.get(lang), Icons.Default.Info, onOpenAbout, "more_about") }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun FeatureGridRows(items: List<FeatureTileSpec>, columns: Int) {
    val palette = LocalNoorPalette.current
    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
        items.chunked(columns).forEach { rowItems ->
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(IntrinsicSize.Max),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                rowItems.forEach { spec ->
                    Surface(
                        modifier = Modifier
                            .weight(1f)
                            .fillMaxHeight()
                            .defaultMinSize(minHeight = 92.dp)
                            .clip(RoundedCornerShape(16.dp))
                            .clickable(onClick = spec.onClick)
                            .testTag(spec.tag),
                        shape = RoundedCornerShape(16.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Column(
                            modifier = Modifier
                                .fillMaxSize()
                                .padding(horizontal = 8.dp, vertical = 12.dp),
                            horizontalAlignment = Alignment.CenterHorizontally,
                            verticalArrangement = Arrangement.Center
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(40.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .background(palette.goldContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = spec.icon,
                                    contentDescription = spec.title,
                                    tint = palette.goldBright,
                                    modifier = Modifier.size(22.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = spec.title,
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.SemiBold,
                                textAlign = TextAlign.Center,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
                repeat(columns - rowItems.size) {
                    Spacer(modifier = Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun MoreNavCard(
    title: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    val palette = LocalNoorPalette.current
    NoorCard(onClick = onClick, modifier = Modifier.testTag(tag)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = palette.gold)
            }
            Spacer(modifier = Modifier.width(14.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                color = palette.textPrimary,
                fontWeight = FontWeight.SemiBold,
                modifier = Modifier.weight(1f)
            )
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = palette.gold)
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SettingsScreen(
    settings: UserSettings,
    location: CityLocation,
    syncStatus: CloudSyncStatus,
    currentUserName: String? = null,
    currentUserEmail: String? = null,
    onOpenMyProfile: () -> Unit = {},
    onBack: () -> Unit,
    onSelectLanguage: (AppLanguage) -> Unit,
    onSelectTheme: (ThemeMode) -> Unit,
    onSelectCity: (String) -> Unit,
    onApplyGps: (Double, Double) -> Unit,
    onDetectAutoGps: () -> Unit = {},
    onSelectCalcMethod: (CalculationMethod) -> Unit,
    onSelectAsrMethod: (AsrMethod) -> Unit,
    onToggleNotification: (String, Boolean) -> Unit,
    onOpenAdvancedPrayerSettings: () -> Unit = {},
    onOpenAdvancedReadingSettings: () -> Unit = {},
    onOpenSmartNotifications: () -> Unit = {},
    onOpenBackupRestore: () -> Unit = {},
    onOpenSourceCenter: () -> Unit = {},
    onOpenVerificationCenter: () -> Unit = {}
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    var showCityPicker by remember { mutableStateOf(false) }
    var gpsStatus by remember { mutableStateOf<String?>(null) }

    fun triggerAutoGps() {
        onDetectAutoGps()
        gpsStatus = when (lang) {
            AppLanguage.BENGALI -> "অটো জিপিএস লোকেশন আপডেট হচ্ছে..."
            AppLanguage.ENGLISH -> "Detecting current GPS location..."
            AppLanguage.ARABIC -> "جاري تحديد الموقع عبر GPS..."
            else -> "Detecting current GPS location..."
        }
    }

    val locationPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) {
            triggerAutoGps()
        } else {
            gpsStatus = when (lang) {
                AppLanguage.BENGALI -> "লোকেশন পারমিশন দেওয়া হয়নি; নির্বাচিত শহর ব্যবহার হচ্ছে।"
                AppLanguage.ENGLISH -> "Location permission denied; using selected city."
                AppLanguage.ARABIC -> "تم رفض إذن الموقع؛ يتم استخدام المدينة المحددة."
                else -> "Location permission denied; using selected city."
            }
        }
    }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false },
            onRequestAutoGps = {
                if (AutoLocationHelper.hasLocationPermission(context)) {
                    triggerAutoGps()
                } else {
                    locationPermLauncher.launch(AutoLocationHelper.REQUIRED_PERMISSIONS)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.settings.get(lang),
            subtitle = NoorStrings.appTitle.get(lang),
            onBack = onBack,
            trailingAction = {
                val isSignedIn = currentUserName != null || !currentUserEmail.isNullOrBlank()
                Surface(
                    shape = CircleShape,
                    color = palette.surface,
                    border = BorderStroke(1.dp, if (isSignedIn) StatusSuccess.copy(alpha = 0.7f) else palette.border)
                ) {
                    androidx.compose.material3.IconButton(
                        onClick = onOpenMyProfile,
                        modifier = Modifier.testTag("settings_profile_icon_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.AccountCircle,
                            contentDescription = if (lang == AppLanguage.BENGALI) "মাই প্রোফাইল" else "My Profile",
                            tint = if (isSignedIn) StatusSuccess else palette.gold,
                            modifier = Modifier.size(22.dp)
                        )
                    }
                }
            }
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Account & Google Sign-In Profile Card
            item {
                val isSignedIn = currentUserName != null || !currentUserEmail.isNullOrBlank()
                NoorCard(
                    containerColor = palette.goldContainer,
                    borderColor = palette.gold.copy(alpha = 0.65f),
                    onClick = onOpenMyProfile,
                    modifier = Modifier.testTag("settings_my_profile_card")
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
                                    .size(44.dp)
                                    .clip(CircleShape)
                                    .background(palette.surface),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AccountCircle,
                                    contentDescription = null,
                                    tint = if (isSignedIn) StatusSuccess else palette.goldBright,
                                    modifier = Modifier.size(28.dp)
                                )
                            }
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) "মাই প্রোফাইল" else "My Profile",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (isSignedIn) {
                                        listOfNotNull(currentUserName, currentUserEmail).joinToString(" • ")
                                    } else {
                                        if (lang == AppLanguage.BENGALI)
                                            "Google দিয়ে সাইন ইন করুন"
                                        else "Sign in with Google"
                                    },
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textPrimary,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = palette.goldBright
                        )
                    }
                }
            }

            // Language Setting
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Translate, contentDescription = null, tint = palette.gold)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = NoorStrings.selectLanguageTitle.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI)
                            "বাংলা, ইংরেজি ও আরবিতে সম্পূর্ণ ইসলামিক অনুবাদ এবং আরও ১০টি ভাষায় অ্যাপ ইন্টারফেস।"
                        else
                            "Full scriptural translations in Bengali, English & Arabic; UI localization across all 13 languages.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    FlowRow(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        AppLanguage.entries.forEach { option ->
                            val selected = option == lang
                            Surface(
                                modifier = Modifier
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { onSelectLanguage(option) }
                                    .testTag("settings_lang_${option.code}"),
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) palette.gold else palette.surface,
                                border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                            ) {
                                Row(
                                    modifier = Modifier.padding(vertical = 10.dp, horizontal = 12.dp),
                                    verticalAlignment = Alignment.CenterVertically,
                                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                                ) {
                                    Text(
                                        text = option.nativeLabel,
                                        style = MaterialTheme.typography.labelLarge,
                                        color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    if (option.isRtl) {
                                        Text(
                                            text = "RTL",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (selected) Color(0xFF0A211C) else palette.gold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Theme Mode
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.themeModeLabel.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val themeOptions = listOf(
                        Triple(ThemeMode.DARK, NoorStrings.darkMode.get(lang), DarkNoorPalette.surface to DarkNoorPalette.gold),
                        Triple(ThemeMode.LIGHT, NoorStrings.lightMode.get(lang), LightNoorPalette.background to LightNoorPalette.gold),
                        Triple(ThemeMode.SYSTEM, NoorStrings.systemMode.get(lang), palette.elevatedCard to palette.gold),
                        Triple(ThemeMode.MADINAH_GREEN, NoorStrings.themeMadinahGreen.get(lang), MadinahGreenNoorPalette.surface to MadinahGreenNoorPalette.gold),
                        Triple(ThemeMode.MAKKAH_ROYAL, NoorStrings.themeMakkahRoyal.get(lang), MakkahRoyalNoorPalette.surface to MakkahRoyalNoorPalette.gold),
                        Triple(ThemeMode.ANDALUS_SAPPHIRE, NoorStrings.themeAndalusSapphire.get(lang), AndalusSapphireNoorPalette.surface to AndalusSapphireNoorPalette.gold)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        themeOptions.chunked(3).forEach { rowItems ->
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .height(IntrinsicSize.Max),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                rowItems.forEach { (mode, label, swatchColors) ->
                                    val selected = settings.themeMode == mode
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .fillMaxHeight()
                                            .defaultMinSize(minHeight = 48.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .clickable { onSelectTheme(mode) }
                                            .testTag("settings_theme_${mode.key}"),
                                        shape = RoundedCornerShape(12.dp),
                                        color = if (selected) palette.gold else palette.surface,
                                        border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                                    ) {
                                        Row(
                                            modifier = Modifier
                                                .fillMaxSize()
                                                .padding(vertical = 10.dp, horizontal = 6.dp),
                                            verticalAlignment = Alignment.CenterVertically,
                                            horizontalArrangement = Arrangement.Center
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(11.dp)
                                                    .clip(CircleShape)
                                                    .background(swatchColors.first)
                                                    .border(
                                                        width = 1.5.dp,
                                                        color = if (selected) Color(0xFF0A211C) else swatchColors.second,
                                                        shape = CircleShape
                                                    )
                                            )
                                            Spacer(modifier = Modifier.width(6.dp))
                                            Text(
                                                text = label,
                                                style = MaterialTheme.typography.labelMedium,
                                                color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                                                fontWeight = FontWeight.Bold,
                                                textAlign = TextAlign.Center,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Location & Prayer Calculation
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.selectCity.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showCityPicker = true },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = palette.gold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(location.shortName(lang), color = palette.gold)
                        }
                        OutlinedButton(
                            onClick = {
                                if (AutoLocationHelper.hasLocationPermission(context)) {
                                    triggerAutoGps()
                                } else {
                                    locationPermLauncher.launch(AutoLocationHelper.REQUIRED_PERMISSIONS)
                                }
                            },
                            modifier = Modifier.weight(1f).height(48.dp)
                        ) {
                            Icon(Icons.Default.MyLocation, contentDescription = null, tint = palette.gold)
                            Spacer(modifier = Modifier.width(6.dp))
                            Text("GPS Detect", color = palette.gold)
                        }
                    }
                    if (gpsStatus != null) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(gpsStatus!!, style = MaterialTheme.typography.labelSmall, color = palette.gold)
                    }

                    Spacer(modifier = Modifier.height(14.dp))
                    Text(
                        text = "Calculation Method",
                        style = MaterialTheme.typography.labelLarge,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        CalculationMethod.entries.forEach { method ->
                            val active = settings.calculationMethod == method
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(10.dp))
                                    .background(if (active) palette.goldContainer else palette.surface)
                                    .clickable { onSelectCalcMethod(method) }
                                    .padding(horizontal = 12.dp, vertical = 10.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = method.title(lang),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = if (active) palette.goldBright else palette.textPrimary,
                                    fontWeight = if (active) FontWeight.Bold else FontWeight.Normal
                                )
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(12.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "মাজহাব ও আসর পদ্ধতি (Madhhab)"
                            AppLanguage.ENGLISH -> "Madhhab & Asr Juristic Method"
                            AppLanguage.ARABIC -> "المذهب الفقهي (وقت العصر والوتر)"
                            else -> "Madhhab & Asr Juristic Method"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AsrMethod.entries.forEach { m ->
                            val active = settings.asrMethod == m
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clip(RoundedCornerShape(10.dp))
                                    .clickable { onSelectAsrMethod(m) },
                                shape = RoundedCornerShape(10.dp),
                                color = if (active) palette.gold else palette.surface
                            ) {
                                Text(
                                    text = m.label(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = if (active) Color(0xFF0A211C) else palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = androidx.compose.ui.text.style.TextAlign.Center,
                                    modifier = Modifier.padding(10.dp)
                                )
                            }
                        }
                    }
                }
            }

            // Notification Preferences
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.prayerNotifications.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    listOf(
                        Triple("sehri", NoorStrings.sehriEnds.get(lang), settings.notifySehri),
                        Triple("fajr", NoorStrings.fajr.get(lang), settings.notifyFajr),
                        Triple("sunrise", NoorStrings.sunrise.get(lang), settings.notifySunrise),
                        Triple("dhuhr", NoorStrings.dhuhr.get(lang), settings.notifyDhuhr),
                        Triple("asr", NoorStrings.asr.get(lang), settings.notifyAsr),
                        Triple("sunset", NoorStrings.sunset.get(lang), settings.notifySunset),
                        Triple("maghrib", NoorStrings.maghrib.get(lang), settings.notifyMaghrib),
                        Triple("isha", NoorStrings.isha.get(lang), settings.notifyIsha)
                    ).forEach { (key, label, enabled) ->
                        Row(
                            modifier = Modifier.fillMaxWidth().padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(label, style = MaterialTheme.typography.bodyLarge, color = palette.textPrimary)
                            Switch(checked = enabled, onCheckedChange = { onToggleNotification(key, it) })
                        }
                    }
                }
            }

            // Pro Controls & Backup Quick Access
            item { MoreNavCard(NoorStrings.advancedPrayerSettingsTitle.get(lang), Icons.Default.Tune, onOpenAdvancedPrayerSettings, "settings_advanced_prayer") }
            item { MoreNavCard(NoorStrings.advancedReadingSettingsTitle.get(lang), Icons.Default.FormatSize, onOpenAdvancedReadingSettings, "settings_advanced_reading") }
            item { MoreNavCard(NoorStrings.smartNotificationsTitle.get(lang), Icons.Default.NotificationsActive, onOpenSmartNotifications, "settings_smart_notifications") }
            item { MoreNavCard(NoorStrings.backupRestoreTitle.get(lang), Icons.Default.Backup, onOpenBackupRestore, "settings_backup_restore") }
            item { MoreNavCard(NoorStrings.sourceCenterTitle.get(lang), Icons.Default.MenuBook, onOpenSourceCenter, "settings_source_center") }
            item { MoreNavCard(NoorStrings.verificationAndReportsTitle.get(lang), Icons.Default.Flag, onOpenVerificationCenter, "settings_verification_reports") }

            // Offline Storage & Firebase-Ready Sync Card
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.CloudDone, contentDescription = null, tint = palette.gold)
                        Spacer(modifier = Modifier.width(10.dp))
                        Column {
                            Text(
                                text = "Offline-First Storage & Cloud Sync",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "Local Room DB active (${syncStatus.name}). CloudSyncGateway ready for Firebase Firestore.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }
        }
    }
}
