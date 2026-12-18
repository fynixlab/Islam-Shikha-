package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.FavoriteBorder
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.model.AsrMethod
import com.example.data.preferences.UserSettings
import com.example.data.verified.PrayerGuideCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.PrayerDuaAudioBar
import com.example.ui.components.PrayerPoseIllustration
import com.example.ui.components.PrayerTtsController
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusWarning

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PrayerDetailScreen(
    prayerId: String,
    settings: UserSettings,
    onBack: () -> Unit,
    onTogglePrayerBookmark: (String) -> Unit,
    onToggleFavDua: (String) -> Unit,
    onToggleStepCompleted: (String, Int) -> Unit,
    onMarkAllStepsCompleted: (String, Int) -> Unit,
    onUpdateFontSizes: (Float, Float) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current

    val prayer = remember(prayerId) {
        PrayerGuideCatalog.findById(prayerId) ?: PrayerGuideCatalog.fiveDailyPrayers.first()
    }

    var currentStepIndex by remember(prayer.id) { mutableIntStateOf(0) }
    var showFontSheet by remember { mutableStateOf(false) }

    val audioController = remember { PrayerTtsController(context) }
    DisposableEffect(Unit) {
        onDispose { audioController.shutdown() }
    }

    val completedSteps = settings.prayerCompletedSteps[prayer.id] ?: emptySet()
    val totalSteps = prayer.steps.size.coerceAtLeast(1)
    val currentStep = prayer.steps[currentStepIndex.coerceIn(0, totalSteps - 1)]
    val isCurrentDone = currentStep.stepNumber in completedSteps
    val isAllDone = completedSteps.size >= totalSteps
    val isBookmarked = prayer.id in settings.bookmarkedPrayers

    if (showFontSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFontSheet = false },
            containerColor = palette.surface,
            contentColor = palette.textPrimary
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 20.dp, vertical = 12.dp)
            ) {
                Text(
                    text = NoorStrings.fontSizeSettings.get(lang),
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(12.dp))
                Text(
                    text = "Arabic: ${settings.arabicFontSizeSp.toInt()}sp",
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.textPrimary
                )
                Slider(
                    value = settings.arabicFontSizeSp,
                    onValueChange = { onUpdateFontSizes(it, settings.translationFontSizeSp) },
                    valueRange = 18f..38f
                )
                Text(
                    text = "Translation / Pronunciation: ${settings.translationFontSizeSp.toInt()}sp",
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.textPrimary
                )
                Slider(
                    value = settings.translationFontSizeSp,
                    onValueChange = { onUpdateFontSizes(settings.arabicFontSizeSp, it) },
                    valueRange = 12f..22f
                )
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("prayer_detail_screen_${prayer.id}")
    ) {
        NoorSubScreenHeader(
            title = prayer.title.get(lang),
            subtitle = prayer.totalRakatsAndType.get(lang),
            onBack = onBack,
            trailingAction = {
                Row {
                    IconButton(
                        onClick = { showFontSheet = true },
                        modifier = Modifier.testTag("prayer_font_size_btn")
                    ) {
                        Icon(Icons.Default.FormatSize, contentDescription = "Font Size", tint = palette.gold)
                    }
                    IconButton(
                        onClick = { onTogglePrayerBookmark(prayer.id) },
                        modifier = Modifier.testTag("prayer_bookmark_btn")
                    ) {
                        Icon(
                            imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                            contentDescription = "Bookmark Prayer",
                            tint = palette.gold
                        )
                    }
                    IconButton(
                        onClick = {
                            val shareBody = buildString {
                                appendLine(prayer.title.get(lang))
                                appendLine(prayer.totalRakatsAndType.get(lang))
                                appendLine()
                                appendLine(prayer.shortIntro.get(lang))
                                appendLine()
                                prayer.steps.forEach { st ->
                                    appendLine("${st.title.get(lang)}: ${st.explanation.get(lang)}")
                                }
                            }
                            val intent = Intent(Intent.ACTION_SEND).apply {
                                type = "text/plain"
                                putExtra(Intent.EXTRA_TEXT, shareBody)
                            }
                            runCatching { context.startActivity(Intent.createChooser(intent, prayer.title.get(lang))) }
                        },
                        modifier = Modifier.testTag("prayer_share_btn")
                    ) {
                        Icon(Icons.Default.Share, contentDescription = "Share Guide", tint = palette.gold)
                    }
                }
            }
        )

        // Progress Bar + Horizontal Step Selector
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 4.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "ধাপ ${currentStep.stepNumber} / $totalSteps"
                        AppLanguage.ENGLISH -> "Step ${currentStep.stepNumber} of $totalSteps"
                        AppLanguage.ARABIC -> "الخطوة ${currentStep.stepNumber} من $totalSteps"
                        else -> "Step ${currentStep.stepNumber} of $totalSteps"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = if (isAllDone) {
                        when (lang) {
                            AppLanguage.BENGALI -> "শেখা সম্পন্ন ✓"
                            AppLanguage.ENGLISH -> "Completed ✓"
                            AppLanguage.ARABIC -> "مكتمل ✓"
                            else -> "Completed ✓"
                        }
                    } else {
                        "${completedSteps.size}/$totalSteps"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = StatusSuccess,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.height(5.dp))
            LinearProgressIndicator(
                progress = { (currentStepIndex + 1) / totalSteps.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(6.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = palette.gold,
                trackColor = palette.border
            )
            Spacer(modifier = Modifier.height(8.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(totalSteps) { idx ->
                    val num = idx + 1
                    val isSelected = idx == currentStepIndex
                    val isDone = num in completedSteps
                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable { currentStepIndex = idx }
                            .testTag("prayer_step_pill_$num"),
                        shape = CircleShape,
                        color = when {
                            isSelected -> palette.gold
                            isDone -> StatusSuccess.copy(alpha = 0.22f)
                            else -> palette.card
                        },
                        border = BorderStroke(
                            1.dp,
                            when {
                                isSelected -> palette.gold
                                isDone -> StatusSuccess
                                else -> palette.border
                            }
                        )
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            if (isDone && !isSelected) {
                                Icon(Icons.Default.Check, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(18.dp))
                            } else {
                                Text(
                                    text = "$num",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = if (isSelected) Color(0xFF0A211C) else palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }
        }

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Current Step Pose Illustration
            item {
                PrayerPoseIllustration(pose = currentStep.pose, language = lang)
            }

            // Current Step Title, Explanation & Madhhab note
            item {
                NoorCard {
                    Text(
                        text = currentStep.title.get(lang),
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = currentStep.explanation.get(lang),
                        style = MaterialTheme.typography.bodyLarge,
                        fontSize = settings.translationFontSizeSp.sp,
                        lineHeight = (settings.translationFontSizeSp + 7f).sp,
                        color = palette.textSecondary
                    )
                    if (currentStep.madhabNote != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = palette.goldContainer,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = currentStep.madhabNote.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.textPrimary,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }

            // Arabic (RTL), Bangla Pronunciation, Meaning, Favourite & Audio for Step Duas
            items(currentStep.duas, key = { "${currentStep.stepNumber}_${it.id}" }) { dua ->
                val isFav = dua.id in settings.favouritePrayerDuas
                NoorCard(
                    containerColor = palette.parchmentBg,
                    borderColor = palette.gold.copy(alpha = 0.65f)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = dua.title.get(lang),
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.parchmentText,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        IconButton(
                            onClick = { onToggleFavDua(dua.id) },
                            modifier = Modifier.testTag("fav_dua_${dua.id}")
                        ) {
                            Icon(
                                imageVector = if (isFav) Icons.Default.Favorite else Icons.Default.FavoriteBorder,
                                contentDescription = "Favourite Dua",
                                tint = if (isFav) Color(0xFFC94A4A) else Color(0xFF47635B)
                            )
                        }
                    }

                    // Strict RTL container for Arabic script
                    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                        Text(
                            text = dua.arabic,
                            fontFamily = AmiriFontFamily,
                            fontSize = settings.arabicFontSizeSp.sp,
                            lineHeight = (settings.arabicFontSizeSp + 14f).sp,
                            color = Color(0xFF0E2922),
                            textAlign = TextAlign.Start,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "উচ্চারণ: ${dua.pronunciationBn}"
                            AppLanguage.ENGLISH -> "Pronunciation: ${dua.pronunciationEn}"
                            AppLanguage.ARABIC -> dua.arabic
                            else -> "Pronunciation: ${dua.pronunciationEn}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        fontSize = settings.translationFontSizeSp.sp,
                        lineHeight = (settings.translationFontSizeSp + 6f).sp,
                        color = Color(0xFF8C6B23),
                        fontStyle = FontStyle.Italic,
                        fontWeight = FontWeight.Medium
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = dua.meaning.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        fontSize = settings.translationFontSizeSp.sp,
                        lineHeight = (settings.translationFontSizeSp + 6f).sp,
                        color = palette.parchmentText
                    )

                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = "${dua.sourceReference.get(lang)} • ${dua.hadithGrade.get(lang)}",
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFF3E5951)
                    )

                    Spacer(modifier = Modifier.height(10.dp))
                    PrayerDuaAudioBar(
                        duaId = "${prayer.id}_${dua.id}",
                        arabicText = dua.arabic,
                        lang = lang,
                        controller = audioController
                    )
                }
            }

            // Mark Step Complete Button
            item {
                OutlinedButton(
                    onClick = { onToggleStepCompleted(prayer.id, currentStep.stepNumber) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("prayer_mark_step_btn"),
                    shape = RoundedCornerShape(14.dp),
                    border = BorderStroke(1.dp, if (isCurrentDone) StatusSuccess else palette.gold)
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = if (isCurrentDone) StatusSuccess else palette.gold
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (isCurrentDone) {
                            when (lang) {
                                AppLanguage.BENGALI -> "ধাপ সম্পন্ন হিসেবে চিহ্নিত ✓"
                                AppLanguage.ENGLISH -> "Step Completed ✓"
                                AppLanguage.ARABIC -> "الخطوة مكتملة ✓"
                                else -> "Step Completed ✓"
                            }
                        } else {
                            when (lang) {
                                AppLanguage.BENGALI -> "এই ধাপ সম্পন্ন হিসেবে চিহ্নিত করুন"
                                AppLanguage.ENGLISH -> "Mark This Step Complete"
                                AppLanguage.ARABIC -> "تحديد الخطوة كمكتملة"
                                else -> "Mark This Step Complete"
                            }
                        },
                        color = if (isCurrentDone) StatusSuccess else palette.gold,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            // Special Comparison Section (if applicable: Eid Fitr/Adha, Janazah Male/Female/Child, Tarawih, Istikhara)
            if (prayer.specialSection != null) {
                item {
                    NoorCard(borderColor = palette.gold.copy(alpha = 0.6f)) {
                        Text(
                            text = prayer.specialSection.title.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        if (prayer.specialSection.highlightNotice != null) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = StatusWarning.copy(alpha = 0.16f),
                                border = BorderStroke(1.dp, StatusWarning.copy(alpha = 0.55f))
                            ) {
                                Row(modifier = Modifier.padding(10.dp), verticalAlignment = Alignment.Top) {
                                    Icon(Icons.Default.Warning, contentDescription = null, tint = StatusWarning, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = prayer.specialSection.highlightNotice.get(lang),
                                        style = MaterialTheme.typography.labelMedium,
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                }
                            }
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                            prayer.specialSection.rows.forEach { row ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = palette.surface
                                ) {
                                    Column(modifier = Modifier.padding(12.dp)) {
                                        Text(row.label.get(lang), style = MaterialTheme.typography.titleSmall, color = palette.gold, fontWeight = FontWeight.Bold)
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(row.detail.get(lang), style = MaterialTheme.typography.bodySmall, color = palette.textPrimary)
                                        if (row.arabic != null) {
                                            Spacer(modifier = Modifier.height(8.dp))
                                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                                Text(
                                                    text = row.arabic,
                                                    fontFamily = AmiriFontFamily,
                                                    fontSize = (settings.arabicFontSizeSp - 2f).coerceAtLeast(18f).sp,
                                                    lineHeight = (settings.arabicFontSizeSp + 10f).sp,
                                                    color = palette.goldBright,
                                                    modifier = Modifier.fillMaxWidth()
                                                )
                                            }
                                            if (row.pronunciationBn != null) {
                                                Spacer(modifier = Modifier.height(4.dp))
                                                Text(row.pronunciationBn, style = MaterialTheme.typography.bodySmall, color = palette.gold)
                                            }
                                            if (row.meaningBn != null) {
                                                Spacer(modifier = Modifier.height(2.dp))
                                                Text(row.meaningBn, style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                                            }
                                        }
                                        if (row.sourceNote != null) {
                                            Spacer(modifier = Modifier.height(4.dp))
                                            Text(row.sourceNote.get(lang), style = MaterialTheme.typography.labelSmall, color = palette.goldBright)
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Overview: Intro, Time, Preparation, Niyyah & Madhhab Difference
            item {
                NoorCard {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "নামাজের পরিচিতি, প্রস্তুতি ও নিয়ম"
                            AppLanguage.ENGLISH -> "Overview, Preparation & Madhhab Notes"
                            AppLanguage.ARABIC -> "مقدمة وشروط الصلاة والفروق الفقهية"
                            else -> "Overview, Preparation & Madhhab Notes"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(prayer.shortIntro.get(lang), style = MaterialTheme.typography.bodyMedium, color = palette.textPrimary)
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "সময়: ${prayer.timeWindow.get(lang)}"
                            AppLanguage.ENGLISH -> "Time: ${prayer.timeWindow.get(lang)}"
                            AppLanguage.ARABIC -> "الوقت: ${prayer.timeWindow.get(lang)}"
                            else -> "Time: ${prayer.timeWindow.get(lang)}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.gold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "প্রস্তুতি: ${prayer.preparation.get(lang)}"
                            AppLanguage.ENGLISH -> "Preparation: ${prayer.preparation.get(lang)}"
                            AppLanguage.ARABIC -> "الاستعداد: ${prayer.preparation.get(lang)}"
                            else -> "Preparation: ${prayer.preparation.get(lang)}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "নিয়ত: ${prayer.niyyahGuidance.get(lang)}"
                            AppLanguage.ENGLISH -> "Intention: ${prayer.niyyahGuidance.get(lang)}"
                            AppLanguage.ARABIC -> "النية: ${prayer.niyyahGuidance.get(lang)}"
                            else -> "Intention: ${prayer.niyyahGuidance.get(lang)}"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = palette.surface
                    ) {
                        Column(modifier = Modifier.padding(10.dp)) {
                            val activeSchool = if (settings.asrMethod == AsrMethod.HANAFI) "Hanafi" else "Shafi'i"
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "সক্রিয় মাজহাব ($activeSchool): ${prayer.madhabOverview.get(lang)}"
                                    AppLanguage.ENGLISH -> "Active Madhhab ($activeSchool): ${prayer.madhabOverview.get(lang)}"
                                    AppLanguage.ARABIC -> prayer.madhabOverview.get(lang)
                                    else -> "Active Madhhab ($activeSchool): ${prayer.madhabOverview.get(lang)}"
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary
                            )
                        }
                    }
                }
            }

            // Important Tips & Warnings
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Info, contentDescription = null, tint = palette.gold, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "গুরুত্বপূর্ণ সতর্কতা ও টিপস"
                                AppLanguage.ENGLISH -> "Important Tips & Warnings"
                                AppLanguage.ARABIC -> "تنبيهات ونصائح مهمة"
                                else -> "Important Tips & Warnings"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        prayer.tipsAndWarnings.forEach { tip ->
                            Text("• ${tip.get(lang)}", style = MaterialTheme.typography.bodySmall, color = palette.textSecondary)
                        }
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    ReligiousMetaFooter(meta = prayer.meta, lang = lang)
                }
            }
        }

        // Bottom Previous / Next Step Navigation
        Surface(
            color = palette.surface,
            border = BorderStroke(1.dp, palette.border)
        ) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 10.dp),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                OutlinedButton(
                    onClick = { if (currentStepIndex > 0) currentStepIndex -= 1 },
                    enabled = currentStepIndex > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("prayer_prev_step_btn"),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "পূর্ববর্তী"
                            AppLanguage.ENGLISH -> "Previous"
                            AppLanguage.ARABIC -> "السابق"
                            else -> "Previous"
                        },
                        fontWeight = FontWeight.Bold
                    )
                }

                Button(
                    onClick = {
                        if (!isCurrentDone) onToggleStepCompleted(prayer.id, currentStep.stepNumber)
                        if (currentStepIndex < totalSteps - 1) {
                            currentStepIndex += 1
                        } else {
                            onMarkAllStepsCompleted(prayer.id, totalSteps)
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("prayer_next_step_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.gold,
                        contentColor = Color(0xFF0A211C)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (currentStepIndex < totalSteps - 1) {
                            when (lang) {
                                AppLanguage.BENGALI -> "পরবর্তী"
                                AppLanguage.ENGLISH -> "Next"
                                AppLanguage.ARABIC -> "التالي"
                                else -> "Next"
                            }
                        } else {
                            when (lang) {
                                AppLanguage.BENGALI -> "সম্পন্ন করুন"
                                AppLanguage.ENGLISH -> "Complete"
                                AppLanguage.ARABIC -> "إنهاء"
                                else -> "Complete"
                            }
                        },
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = if (currentStepIndex < totalSteps - 1) Icons.AutoMirrored.Filled.ArrowForward else Icons.Default.Check,
                        contentDescription = null
                    )
                }
            }
        }
    }
}
