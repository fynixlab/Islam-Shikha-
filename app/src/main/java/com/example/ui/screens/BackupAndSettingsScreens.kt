package com.example.ui.screens

import android.Manifest
import android.content.pm.PackageManager
import android.os.Build
import androidx.activity.compose.BackHandler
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
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Backup
import androidx.compose.material.icons.filled.FileDownload
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Restore
import androidx.compose.material.icons.filled.Schedule
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.content.ContextCompat
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.backup.BackupPreview
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.CityLocation
import com.example.data.model.DailyPrayerTimes
import com.example.data.preferences.ReaderColorMode
import com.example.data.preferences.ReadingLayoutMode
import com.example.data.preferences.TextAlignmentMode
import com.example.data.preferences.UserSettings
import com.example.ui.components.CityPickerSheet
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.PlusJakartaFontFamily
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@Composable
fun AdvancedPrayerSettingsScreen(
    settings: UserSettings,
    selectedCity: CityLocation,
    todayTimes: DailyPrayerTimes,
    isDetectingGps: Boolean,
    onSelectCity: (CityLocation) -> Unit,
    onDetectGps: () -> Unit,
    onSetMethod: (CalculationMethod) -> Unit,
    onSetAsr: (AsrMethod) -> Unit,
    onSet24Hour: (Boolean) -> Unit,
    onSetAdjustment: (String, Int) -> Unit,
    onResetAdjustments: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var showCityPicker by remember { mutableStateOf(false) }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.advancedPrayerSettingsTitle.get(lang),
            subtitle = selectedCity.displayName(lang),
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.goldContainer) {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "আজকের সমন্বিত সময়সূচি (প্রিভিউ)"
                        else "Today's Adjusted Times Preview",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val rows = listOf(
                        NoorStrings.sehri.get(lang) to todayTimes.sehriEndMinutes,
                        NoorStrings.fajr.get(lang) to todayTimes.fajrMinutes,
                        NoorStrings.dhuhr.get(lang) to todayTimes.dhuhrMinutes,
                        NoorStrings.asr.get(lang) to todayTimes.asrMinutes,
                        NoorStrings.maghrib.get(lang) to todayTimes.maghribMinutes,
                        NoorStrings.isha.get(lang) to todayTimes.ishaMinutes
                    )
                    rows.chunked(2).forEach { pair ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 2.dp),
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            pair.forEach { (label, mins) ->
                                Text(
                                    text = "$label: ${PrayerTimeCalculator.formatMinutes(mins, settings.use24HourFormat)}",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.SemiBold,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "২৪-ঘণ্টা ফরম্যাট (24h)" else "24-Hour Time Format",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "বন্ধ থাকলে ১২-ঘণ্টা (AM/PM) দেখাবে" else "Displays 12-hour AM/PM when off",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Switch(
                            checked = settings.use24HourFormat,
                            onCheckedChange = onSet24Hour,
                            colors = SwitchDefaults.colors(checkedThumbColor = palette.background, checkedTrackColor = palette.gold)
                        )
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp), color = palette.border)

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { showCityPicker = true },
                            modifier = Modifier.weight(1f),
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                        ) {
                            Icon(Icons.Default.LocationOn, contentDescription = null, tint = palette.gold, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(NoorStrings.selectCity.get(lang), color = palette.goldBright, maxLines = 1)
                        }
                        Button(
                            onClick = onDetectGps,
                            enabled = !isDetectingGps,
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                        ) {
                            Icon(Icons.Default.MyLocation, contentDescription = null, modifier = Modifier.size(16.dp))
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(if (isDetectingGps) "..." else if (lang == AppLanguage.BENGALI) "অটো জিপিএস" else "Auto GPS")
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "হিসাব পদ্ধতি (Calculation Method)" else "Calculation Method",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    CalculationMethod.entries.forEach { method ->
                        val selected = method == settings.calculationMethod
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp)
                                .clickable { onSetMethod(method) },
                            shape = RoundedCornerShape(12.dp),
                            color = if (selected) palette.elevatedCard else palette.surface,
                            border = BorderStroke(1.dp, if (selected) palette.goldBright else palette.border)
                        ) {
                            Text(
                                text = method.title(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = if (selected) palette.goldBright else palette.textPrimary,
                                fontWeight = if (selected) FontWeight.Bold else FontWeight.Normal,
                                modifier = Modifier.padding(12.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "আসরের মাযহাব (Shadow Rule)" else "Asr Juristic Madhhab",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        AsrMethod.entries.forEach { asr ->
                            val selected = asr == settings.asrMethod
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .clickable { onSetAsr(asr) },
                                shape = RoundedCornerShape(12.dp),
                                color = if (selected) palette.goldContainer else palette.surface,
                                border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                            ) {
                                Text(
                                    text = asr.label(lang),
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.textPrimary,
                                    modifier = Modifier.padding(12.dp)
                                )
                            }
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "ম্যানুয়াল সময় সমন্বয় (মিনিট)" else "Manual Minute Offsets (-30..+30m)",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        TextButton(onClick = onResetAdjustments) {
                            Text(if (lang == AppLanguage.BENGALI) "রিসেট" else "Reset", color = palette.gold)
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    val offsetItems = listOf(
                        Triple("sehri", NoorStrings.sehri.get(lang), settings.adjSehriMin),
                        Triple("fajr", NoorStrings.fajr.get(lang), settings.adjFajrMin),
                        Triple("dhuhr", NoorStrings.dhuhr.get(lang), settings.adjDhuhrMin),
                        Triple("asr", NoorStrings.asr.get(lang), settings.adjAsrMin),
                        Triple("maghrib", NoorStrings.maghrib.get(lang), settings.adjMaghribMin),
                        Triple("isha", NoorStrings.isha.get(lang), settings.adjIshaMin)
                    )
                    offsetItems.forEach { (key, label, value) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textPrimary,
                                modifier = Modifier.weight(1f)
                            )
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                OutlinedButton(
                                    onClick = { onSetAdjustment(key, value - 1) },
                                    enabled = value > -30,
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text("-1m", color = palette.gold)
                                }
                                Text(
                                    text = if (value >= 0) "+${value}m" else "${value}m",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.goldBright,
                                    modifier = Modifier.width(50.dp),
                                    textAlign = TextAlign.Center
                                )
                                OutlinedButton(
                                    onClick = { onSetAdjustment(key, value + 1) },
                                    enabled = value < 30,
                                    contentPadding = PaddingValues(horizontal = 12.dp, vertical = 4.dp)
                                ) {
                                    Text("+1m", color = palette.gold)
                                }
                            }
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = settings.cityId,
            onSelectCity = {
                onSelectCity(it)
                showCityPicker = false
            },
            onDismiss = { showCityPicker = false },
            onRequestAutoGps = {
                onDetectGps()
                showCityPicker = false
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun AdvancedReadingSettingsScreen(
    settings: UserSettings,
    onSaveReadingSettings: (
        arabicSp: Float,
        bengaliSp: Float,
        englishSp: Float,
        lineSpacingMult: Float,
        alignmentMode: TextAlignmentMode,
        layoutMode: ReadingLayoutMode,
        colorMode: ReaderColorMode
    ) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val lang = settings.language

    var arabicSp by remember(settings.arabicFontSizeSp) { mutableStateOf(settings.arabicFontSizeSp) }
    var bengaliSp by remember(settings.bengaliFontSizeSp) { mutableStateOf(settings.bengaliFontSizeSp) }
    var englishSp by remember(settings.englishFontSizeSp) { mutableStateOf(settings.englishFontSizeSp) }
    var lineSpacing by remember(settings.lineSpacingMultiplier) { mutableStateOf(settings.lineSpacingMultiplier) }
    var alignment by remember(settings.textAlignmentMode) { mutableStateOf(settings.textAlignmentMode) }
    var layoutMode by remember(settings.readingLayoutMode) { mutableStateOf(settings.readingLayoutMode) }
    var colorMode by remember(settings.readerColorMode) { mutableStateOf(settings.readerColorMode) }

    fun pushUpdate() {
        onSaveReadingSettings(arabicSp, bengaliSp, englishSp, lineSpacing, alignment, layoutMode, colorMode)
    }

    val (previewBg, previewArColor, previewTrColor) = when (colorMode) {
        ReaderColorMode.DARK_GOLD -> Triple(palette.card, palette.goldBright, palette.textPrimary)
        ReaderColorMode.PARCHMENT -> Triple(palette.parchmentBg, Color(0xFF4A3409), palette.parchmentText)
        ReaderColorMode.HIGH_CONTRAST -> Triple(Color.Black, Color(0xFFFFE57F), Color.White)
    }

    val textAlignValue = when (alignment) {
        TextAlignmentMode.START -> TextAlign.Start
        TextAlignmentMode.CENTER -> TextAlign.Center
        TextAlignmentMode.JUSTIFY -> TextAlign.Justify
    }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.advancedReadingSettingsTitle.get(lang),
            subtitle = if (lang == AppLanguage.BENGALI) "ফন্ট, লাইন স্পেসিং ও পাঠের পরিবেশ" else "Fonts, spacing, alignment & reader themes",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Live Preview Card with explicit Arabic RTL + Harakat rendering
            item {
                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = previewBg,
                    border = BorderStroke(1.2.dp, palette.gold.copy(alpha = 0.6f))
                ) {
                    Column(
                        modifier = Modifier.padding(16.dp),
                        verticalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "সরাসরি প্রিভিউ (RTL ও হরকতসহ)" else "Live Reader Preview (RTL & Harakat)",
                            style = MaterialTheme.typography.labelMedium,
                            color = palette.gold
                        )
                        if (layoutMode != ReadingLayoutMode.TRANSLATION_ONLY) {
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ۝ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ",
                                    fontFamily = AmiriFontFamily,
                                    fontSize = arabicSp.sp,
                                    lineHeight = (arabicSp * lineSpacing).sp,
                                    color = previewArColor,
                                    textAlign = if (alignment == TextAlignmentMode.CENTER) TextAlign.Center else TextAlign.Start,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        if (layoutMode != ReadingLayoutMode.ARABIC_ONLY) {
                            if (lang == AppLanguage.BENGALI) {
                                Text(
                                    text = "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে শুরু করছি। সকল প্রশংসা জগতসমূহের প্রতিপালক আল্লাহর জন্য।",
                                    fontFamily = BengaliFontFamily,
                                    fontSize = bengaliSp.sp,
                                    lineHeight = (bengaliSp * lineSpacing).sp,
                                    color = previewTrColor,
                                    textAlign = textAlignValue,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            } else {
                                Text(
                                    text = "In the name of Allah, the Entirely Merciful, the Especially Merciful. All praise is due to Allah, Lord of the worlds.",
                                    fontFamily = PlusJakartaFontFamily,
                                    fontSize = englishSp.sp,
                                    lineHeight = (englishSp * lineSpacing).sp,
                                    color = previewTrColor,
                                    textAlign = textAlignValue,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = "${if (lang == AppLanguage.BENGALI) "আরবি ফন্টের আকার" else "Arabic Font Size"}: ${arabicSp.toInt()}sp",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright
                    )
                    Slider(
                        value = arabicSp,
                        onValueChange = { arabicSp = it },
                        onValueChangeFinished = { pushUpdate() },
                        valueRange = 18f..42f,
                        colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                    )

                    Text(
                        text = "${if (lang == AppLanguage.BENGALI) "বাংলা অনুবাদ ফন্ট" else "Bengali Font Size"}: ${bengaliSp.toInt()}sp",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright
                    )
                    Slider(
                        value = bengaliSp,
                        onValueChange = { bengaliSp = it },
                        onValueChangeFinished = { pushUpdate() },
                        valueRange = 12f..26f,
                        colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                    )

                    Text(
                        text = "${if (lang == AppLanguage.BENGALI) "ইংরেজি অনুবাদ ফন্ট" else "English Font Size"}: ${englishSp.toInt()}sp",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright
                    )
                    Slider(
                        value = englishSp,
                        onValueChange = { englishSp = it },
                        onValueChangeFinished = { pushUpdate() },
                        valueRange = 12f..26f,
                        colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                    )

                    Text(
                        text = "${if (lang == AppLanguage.BENGALI) "লাইন স্পেসিং" else "Line Spacing"}: ${String.format(Locale.US, "%.2fx", lineSpacing)}",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright
                    )
                    Slider(
                        value = lineSpacing,
                        onValueChange = { lineSpacing = it },
                        onValueChangeFinished = { pushUpdate() },
                        valueRange = 1.2f..2.0f,
                        colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                    )
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "পাঠের বিন্যাস (Reading Layout)" else "Reading Layout",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ReadingLayoutMode.entries.forEach { mode ->
                            val label = when (mode) {
                                ReadingLayoutMode.ARABIC_AND_TRANSLATION -> if (lang == AppLanguage.BENGALI) "আরবি + অনুবাদ" else "Arabic + Translation"
                                ReadingLayoutMode.ARABIC_ONLY -> if (lang == AppLanguage.BENGALI) "শুধু আরবি" else "Arabic Only"
                                ReadingLayoutMode.TRANSLATION_ONLY -> if (lang == AppLanguage.BENGALI) "শুধু অনুবাদ" else "Translation Only"
                            }
                            FilterChip(
                                selected = layoutMode == mode,
                                onClick = {
                                    layoutMode = mode
                                    pushUpdate()
                                },
                                label = { Text(label) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = palette.gold, selectedLabelColor = palette.background)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "লেখার অ্যালাইনমেন্ট" else "Text Alignment",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextAlignmentMode.entries.forEach { mode ->
                            FilterChip(
                                selected = alignment == mode,
                                onClick = {
                                    alignment = mode
                                    pushUpdate()
                                },
                                label = { Text(mode.name) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = palette.gold, selectedLabelColor = palette.background)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "রিডার কালার থিম" else "Reader Color Mode",
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        ReaderColorMode.entries.forEach { mode ->
                            val label = when (mode) {
                                ReaderColorMode.DARK_GOLD -> if (lang == AppLanguage.BENGALI) "ডার্ক গোল্ড" else "Dark Gold"
                                ReaderColorMode.PARCHMENT -> if (lang == AppLanguage.BENGALI) "পার্চমেন্ট কাগজ" else "Parchment"
                                ReaderColorMode.HIGH_CONTRAST -> if (lang == AppLanguage.BENGALI) "হাই-কনট্রাস্ট" else "High Contrast"
                            }
                            FilterChip(
                                selected = colorMode == mode,
                                onClick = {
                                    colorMode = mode
                                    pushUpdate()
                                },
                                label = { Text(label) },
                                colors = FilterChipDefaults.filterChipColors(selectedContainerColor = palette.gold, selectedLabelColor = palette.background)
                            )
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }
}

@Composable
fun SmartNotificationSettingsScreen(
    settings: UserSettings,
    onToggleNotification: (String, Boolean) -> Unit,
    onUpdateReminderSchedule: (typeKey: String, enabled: Boolean, hour: Int, minute: Int, customTitle: String?) -> Unit,
    onSendTestAlert: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val context = LocalContext.current
    val lang = settings.language

    var hasPermission by remember {
        mutableStateOf(
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                ContextCompat.checkSelfPermission(context, Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED
            } else true
        )
    }
    val permissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        hasPermission = granted
    }

    var timePickerTarget by remember { mutableStateOf<Triple<String, Int, Int>?>(null) }
    var customTitleDraft by remember(settings.customReminderTitle) { mutableStateOf(settings.customReminderTitle) }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.smartNotificationsTitle.get(lang),
            subtitle = if (lang == AppLanguage.BENGALI) "নামাজ, কুরআন, যিকির, জুমা ও ব্যক্তিগত রিমাইন্ডার"
            else "Prayers, Quran, Dhikr, Jummah & custom schedules",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!hasPermission && Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
                item {
                    NoorCard(containerColor = palette.goldContainer) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "নোটিফিকেশন অনুমতি প্রয়োজন" else "Notification Permission Required",
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Button(
                            onClick = { permissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS) },
                            colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                        ) {
                            Text(if (lang == AppLanguage.BENGALI) "অনুমতি দিন" else "Grant Permission")
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "দৈনিক নামাজ, সূর্যোদয়-সূর্যাস্ত ও সেহরি অ্যালার্ট" else "Daily Prayer, Sunrise/Sunset & Sehri Alerts",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI)
                            "পাঁচ ওয়াক্ত নামাজের ওয়াক্ত শুরু হওয়া মাত্রই আপনার অবস্থান অনুযায়ী স্বয়ংক্রিয় নোটিফিকেশন যাবে।"
                        else "Automatic alerts notify you right when each prayer waqt begins for your location.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    listOf(
                        Triple("sehri", NoorStrings.sehri.get(lang), settings.notifySehri),
                        Triple("fajr", NoorStrings.fajr.get(lang), settings.notifyFajr),
                        Triple("sunrise", NoorStrings.sunrise.get(lang), settings.notifySunrise),
                        Triple("dhuhr", NoorStrings.dhuhr.get(lang), settings.notifyDhuhr),
                        Triple("asr", NoorStrings.asr.get(lang), settings.notifyAsr),
                        Triple("sunset", NoorStrings.sunset.get(lang), settings.notifySunset),
                        Triple("maghrib", "${NoorStrings.maghrib.get(lang)} / ${NoorStrings.iftar.get(lang)}", settings.notifyMaghrib),
                        Triple("isha", NoorStrings.isha.get(lang), settings.notifyIsha)
                    ).forEach { (key, label, enabled) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 4.dp),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(label, style = MaterialTheme.typography.bodyLarge, color = palette.textPrimary)
                            Switch(
                                checked = enabled,
                                onCheckedChange = { onToggleNotification(key, it) },
                                colors = SwitchDefaults.colors(checkedThumbColor = palette.background, checkedTrackColor = palette.gold)
                            )
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "স্মার্ট ইবাদত রিমাইন্ডার" else "Smart Worship Reminders",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))

                    SmartScheduleRow(
                        label = if (lang == AppLanguage.BENGALI) "দৈনিক কুরআন তিলাওয়াত" else "Quran Reading Reminder",
                        hour = settings.quranReminderHour,
                        minute = settings.quranReminderMinute,
                        enabled = settings.notifyQuranReminder,
                        onToggle = { onUpdateReminderSchedule("quran", it, settings.quranReminderHour, settings.quranReminderMinute, null) },
                        onPickTime = { timePickerTarget = Triple("quran", settings.quranReminderHour, settings.quranReminderMinute) }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = palette.border)

                    SmartScheduleRow(
                        label = if (lang == AppLanguage.BENGALI) "সকাল-সন্ধ্যা যিকির ও তাসবিহ" else "Dhikr Reminder",
                        hour = settings.dhikrReminderHour,
                        minute = settings.dhikrReminderMinute,
                        enabled = settings.notifyDhikrReminder,
                        onToggle = { onUpdateReminderSchedule("dhikr", it, settings.dhikrReminderHour, settings.dhikrReminderMinute, null) },
                        onPickTime = { timePickerTarget = Triple("dhikr", settings.dhikrReminderHour, settings.dhikrReminderMinute) }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = palette.border)

                    SmartScheduleRow(
                        label = if (lang == AppLanguage.BENGALI) "জুমার দিন (শুক্রবার) প্রস্তুতি" else "Friday Jummah Reminder",
                        hour = settings.jummahReminderHour,
                        minute = settings.jummahReminderMinute,
                        enabled = settings.notifyJummahReminder,
                        onToggle = { onUpdateReminderSchedule("jummah", it, settings.jummahReminderHour, settings.jummahReminderMinute, null) },
                        onPickTime = { timePickerTarget = Triple("jummah", settings.jummahReminderHour, settings.jummahReminderMinute) }
                    )

                    HorizontalDivider(modifier = Modifier.padding(vertical = 6.dp), color = palette.border)

                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(vertical = 4.dp),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "হিজরি / ইসলামিক তারিখ রিমাইন্ডার" else "Islamic Hijri Date Reminder",
                                style = MaterialTheme.typography.bodyLarge,
                                color = palette.textPrimary
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI)
                                    "গাণিতিক হিসাব (চাঁদ দেখার ওপর নির্ভরশীল তথ্যমূলক রিমাইন্ডার)"
                                else "Informational astronomical estimate (follows local moon sighting)",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary
                            )
                        }
                        Switch(
                            checked = settings.notifyIslamicDates,
                            onCheckedChange = { onToggleNotification("islamic_dates", it) },
                            colors = SwitchDefaults.colors(checkedThumbColor = palette.background, checkedTrackColor = palette.gold)
                        )
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "কাস্টম ব্যক্তিগত রিমাইন্ডার" else "Custom Personal Reminder",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedTextField(
                        value = customTitleDraft,
                        onValueChange = { customTitleDraft = it },
                        modifier = Modifier.fillMaxWidth(),
                        label = {
                            Text(if (lang == AppLanguage.BENGALI) "রিমাইন্ডার শিরোনাম (যেমন: তাহাজ্জুদ / সূরা মুলক)" else "Reminder title (e.g. Tahajjud / Surah Mulk)")
                        },
                        singleLine = true,
                        colors = OutlinedTextFieldDefaults.colors(
                            focusedBorderColor = palette.gold,
                            unfocusedBorderColor = palette.border,
                            focusedTextColor = palette.textPrimary,
                            unfocusedTextColor = palette.textPrimary
                        )
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    SmartScheduleRow(
                        label = if (lang == AppLanguage.BENGALI) "সক্রিয় করুন" else "Enable Custom Reminder",
                        hour = settings.customReminderHour,
                        minute = settings.customReminderMinute,
                        enabled = settings.customReminderEnabled,
                        onToggle = {
                            onUpdateReminderSchedule(
                                "custom",
                                it,
                                settings.customReminderHour,
                                settings.customReminderMinute,
                                customTitleDraft
                            )
                        },
                        onPickTime = { timePickerTarget = Triple("custom", settings.customReminderHour, settings.customReminderMinute) }
                    )
                }
            }

            item {
                Button(
                    onClick = onSendTestAlert,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(50.dp)
                        .testTag("smart_test_notification_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                ) {
                    Icon(Icons.Default.NotificationsActive, contentDescription = null)
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(NoorStrings.sendTestNotification.get(lang), fontWeight = FontWeight.Bold)
                }
            }
            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }

    timePickerTarget?.let { (key, initH, initM) ->
        SimpleTimePickerDialog(
            language = lang,
            initialHour = initH,
            initialMinute = initM,
            onDismiss = { timePickerTarget = null },
            onConfirm = { h, m ->
                val wasEnabled = when (key) {
                    "quran" -> settings.notifyQuranReminder
                    "dhikr" -> settings.notifyDhikrReminder
                    "jummah" -> settings.notifyJummahReminder
                    else -> settings.customReminderEnabled
                }
                onUpdateReminderSchedule(key, true.takeIf { !wasEnabled } ?: true, h, m, if (key == "custom") customTitleDraft else null)
                timePickerTarget = null
            }
        )
    }
}

@Composable
private fun SmartScheduleRow(
    label: String,
    hour: Int,
    minute: Int,
    enabled: Boolean,
    onToggle: (Boolean) -> Unit,
    onPickTime: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val timeText = PrayerTimeCalculator.formatMinutes12h(hour * 60 + minute)
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(vertical = 4.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(label, style = MaterialTheme.typography.bodyLarge, color = palette.textPrimary)
            OutlinedButton(
                onClick = onPickTime,
                contentPadding = PaddingValues(horizontal = 10.dp, vertical = 4.dp),
                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
            ) {
                Icon(Icons.Default.Schedule, contentDescription = null, tint = palette.gold, modifier = Modifier.size(15.dp))
                Spacer(modifier = Modifier.width(6.dp))
                Text(timeText, color = palette.goldBright, style = MaterialTheme.typography.labelLarge)
            }
        }
        Switch(
            checked = enabled,
            onCheckedChange = onToggle,
            colors = SwitchDefaults.colors(checkedThumbColor = palette.background, checkedTrackColor = palette.gold)
        )
    }
}

@Composable
private fun SimpleTimePickerDialog(
    language: AppLanguage,
    initialHour: Int,
    initialMinute: Int,
    onDismiss: () -> Unit,
    onConfirm: (Int, Int) -> Unit
) {
    val palette = LocalNoorPalette.current
    var hour by remember { mutableIntStateOf(initialHour.coerceIn(0, 23)) }
    var minute by remember { mutableIntStateOf(initialMinute.coerceIn(0, 59)) }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
        title = { Text(if (language == AppLanguage.BENGALI) "সময় নির্ধারণ করুন" else "Set Reminder Time", color = palette.goldBright) },
        text = {
            Column(horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.spacedBy(12.dp)) {
                Text(
                    text = PrayerTimeCalculator.formatMinutes12h(hour * 60 + minute),
                    style = MaterialTheme.typography.headlineMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (language == AppLanguage.BENGALI) "ঘণ্টা" else "Hour", color = palette.textSecondary)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { hour = (hour + 23) % 24 }) { Text("-", color = palette.gold) }
                            OutlinedButton(onClick = { hour = (hour + 1) % 24 }) { Text("+", color = palette.gold) }
                        }
                    }
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(if (language == AppLanguage.BENGALI) "মিনিট" else "Minute", color = palette.textSecondary)
                        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                            OutlinedButton(onClick = { minute = (minute + 55) % 60 }) { Text("-5", color = palette.gold) }
                            OutlinedButton(onClick = { minute = (minute + 5) % 60 }) { Text("+5", color = palette.gold) }
                        }
                    }
                }
            }
        },
        confirmButton = {
            Button(
                onClick = { onConfirm(hour, minute) },
                colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
            ) {
                Text(if (language == AppLanguage.BENGALI) "নির্ধারণ" else "Set Time")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (language == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
            }
        }
    )
}

@Composable
fun BackupRestoreScreen(
    language: AppLanguage,
    onExportBackupJson: suspend () -> String,
    onParseBackupPreview: (String) -> Result<BackupPreview>,
    onRestoreBackup: suspend (BackupPreview, Boolean) -> Result<Unit>,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()

    var statusMessage by remember { mutableStateOf<String?>(null) }
    var isError by remember { mutableStateOf(false) }
    var pendingPreview by remember { mutableStateOf<BackupPreview?>(null) }
    var replaceExisting by remember { mutableStateOf(false) }

    val exportLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.CreateDocument("application/json")
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val json = onExportBackupJson()
                    context.contentResolver.openOutputStream(uri)?.use { os ->
                        os.write(json.toByteArray(Charsets.UTF_8))
                    } ?: error("Cannot open output file")
                }.onSuccess {
                    isError = false
                    statusMessage = if (language == AppLanguage.BENGALI)
                        "ব্যাকআপ ফাইল সফলভাবে সংরক্ষিত হয়েছে।"
                    else "Backup exported successfully."
                }.onFailure { err ->
                    isError = true
                    statusMessage = err.localizedMessage ?: "Export failed"
                }
            }
        }
    }

    val importLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.OpenDocument()
    ) { uri ->
        if (uri != null) {
            scope.launch {
                runCatching {
                    val raw = context.contentResolver.openInputStream(uri)?.bufferedReader()?.use { it.readText() }
                        ?: error("Cannot read selected file")
                    onParseBackupPreview(raw).getOrThrow()
                }.onSuccess { preview ->
                    pendingPreview = preview
                    isError = false
                }.onFailure { err ->
                    isError = true
                    statusMessage = if (language == AppLanguage.BENGALI)
                        "ব্যাকআপ ফাইলটি সঠিক নয় বা ক্ষতিগ্রস্ত: ${err.localizedMessage}"
                    else "Invalid or corrupted backup file: ${err.localizedMessage}"
                }
            }
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.backupRestoreTitle.get(language),
            subtitle = if (language == AppLanguage.BENGALI)
                "অফলাইন JSON ব্যাকআপ এক্সপোর্ট ও রিস্টোর"
            else "Local encrypted-free user-controlled JSON backup & restore",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.goldContainer) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Backup, contentDescription = null, tint = palette.goldBright)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.BENGALI) "গোপনীয়তা ও লোকাল স্টোরেজ" else "Privacy & Local Data Control",
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "আপনার কুরআন বুকমার্ক, তিলাওয়াত ইতিহাস, দোয়া কালেকশন, তাসবিহ, কাযা, মাহফিল, উমরাহ, ইবাদত ট্র্যাকার এবং সেটিংস সরাসরি আপনার ডিভাইস বা নির্বাচিত স্টোরেজে JSON ফাইল হিসেবে সেভ হবে। কোনো সার্ভারে স্বয়ংক্রিয়ভাবে আপলোড হয় না।"
                        else
                            "Exports your Quran bookmarks, reading history, Dua bookmarks & custom collections, Tasbih, Qaza, Mahfel, Umrah, Worship Tracker days, and app preferences directly to a JSON file you choose. Nothing is ever uploaded automatically.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textPrimary
                    )
                }
            }

            if (statusMessage != null) {
                item {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = if (isError) Color(0xFF42221D) else Color(0xFF1A3A2A),
                        border = BorderStroke(1.dp, if (isError) Color(0xFFFF9E8A) else Color(0xFF7BE0A2)),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Text(
                            text = statusMessage.orEmpty(),
                            style = MaterialTheme.typography.bodySmall,
                            color = if (isError) Color(0xFFFF9E8A) else Color(0xFF7BE0A2),
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (language == AppLanguage.BENGALI) "১. ব্যাকআপ এক্সপোর্ট করুন" else "1. Export Personal Backup",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Button(
                        onClick = {
                            val stamp = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Date())
                            exportLauncher.launch("islam-shikkha-backup-$stamp.json")
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("export_backup_btn"),
                        colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                    ) {
                        Icon(Icons.Default.FileDownload, contentDescription = null)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (language == AppLanguage.BENGALI) "JSON ফাইল হিসেবে সেভ করুন" else "Export Backup File (.json)")
                    }
                }
            }

            item {
                NoorCard {
                    Text(
                        text = if (language == AppLanguage.BENGALI) "২. ব্যাকআপ রিস্টোর করুন" else "2. Restore From Backup File",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "ফাইল নির্বাচনের পর রিস্টোর করার আগে আপনি ডেটার সংখ্যা প্রিভিউ দেখতে পারবেন এবং ডুপ্লিকেট ছাড়াই মার্জ অথবা প্রতিস্থাপন বেছে নিতে পারবেন।"
                        else
                            "You will see a verified summary preview before any restore happens, with duplicate-safe Merge or full Replace options.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    OutlinedButton(
                        onClick = { importLauncher.launch(arrayOf("application/json", "*/*")) },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(50.dp)
                            .testTag("import_backup_btn"),
                        border = BorderStroke(1.2.dp, palette.gold)
                    ) {
                        Icon(Icons.Default.Restore, contentDescription = null, tint = palette.goldBright)
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(if (language == AppLanguage.BENGALI) "ব্যাকআপ ফাইল নির্বাচন করুন" else "Choose Backup File to Preview", color = palette.goldBright)
                    }
                }
            }
        }
    }

    pendingPreview?.let { preview ->
        AlertDialog(
            onDismissRequest = { pendingPreview = null },
            containerColor = palette.surface,
            title = {
                Text(
                    text = if (language == AppLanguage.BENGALI) "ব্যাকআপ প্রিভিউ ও নিশ্চিতকরণ" else "Backup Preview & Confirm",
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                    Text(
                        text = "${if (language == AppLanguage.BENGALI) "তৈরির সময়" else "Exported"}: ${preview.exportedAt}",
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.gold
                    )
                    Text("• Quran Bookmarks: ${preview.quranBookmarkCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Text("• Reading History: ${preview.quranHistoryCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Text("• Worship Tracker Days: ${preview.worshipDayCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Text("• Tasbih Presets: ${preview.tasbihCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Text("• Dua Bookmarks: ${preview.duaBookmarkCount} | Collections: ${preview.duaCollectionCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Text("• Qaza Records: ${preview.qazaCount} | Mahfel: ${preview.mahfelCount}", color = palette.textPrimary, style = MaterialTheme.typography.bodySmall)
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = if (language == AppLanguage.BENGALI) "আগের সব ডেটা মুছে প্রতিস্থাপন করুন" else "Replace all existing local data",
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textPrimary,
                            modifier = Modifier.weight(1f)
                        )
                        Switch(checked = replaceExisting, onCheckedChange = { replaceExisting = it })
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val snapshot = preview
                        val modeReplace = replaceExisting
                        pendingPreview = null
                        scope.launch {
                            onRestoreBackup(snapshot, modeReplace)
                                .onSuccess {
                                    isError = false
                                    statusMessage = if (language == AppLanguage.BENGALI) "ব্যাকআপ সফলভাবে রিস্টোর সম্পন্ন হয়েছে।"
                                    else "Backup restored successfully."
                                }
                                .onFailure { err ->
                                    isError = true
                                    statusMessage = err.localizedMessage ?: "Restore failed"
                                }
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                ) {
                    Text(if (language == AppLanguage.BENGALI) "রিস্টোর করুন" else "Restore Now")
                }
            },
            dismissButton = {
                TextButton(onClick = { pendingPreview = null }) {
                    Text(if (language == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }
}
