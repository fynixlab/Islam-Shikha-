package com.example.ui.screens

import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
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
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.preferences.UserSettings
import com.example.data.verified.WuduCatalog
import com.example.data.verified.WuduRulingType
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.WuduStepIllustration
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import java.util.Locale

private enum class WuduTab { PREP, STEPS, DUAS, RULINGS, MISTAKES }

@Composable
fun WuduGuideScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    onToggleStepComplete: (Int) -> Unit,
    onMarkGuideCompleted: () -> Unit,
    onResetProgress: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current

    var activeTab by remember { mutableStateOf(WuduTab.STEPS) }
    var currentStepIndex by remember { mutableIntStateOf(0) }
    var activeAudioId by remember { mutableStateOf<String?>(null) }
    var audioStatusMsg by remember { mutableStateOf<String?>(null) }
    var ttsReady by remember { mutableStateOf(false) }

    val tts = remember {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val langRes = engine?.setLanguage(Locale("ar"))
                ttsReady = langRes != TextToSpeech.LANG_MISSING_DATA && langRes != TextToSpeech.LANG_NOT_SUPPORTED
                engine?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {}
                    override fun onDone(utteranceId: String?) {
                        activeAudioId = null
                    }
                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        activeAudioId = null
                    }
                })
            }
        }
        engine
    }

    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    fun playArabicAudio(id: String, arabicText: String) {
        if (activeAudioId == id) {
            tts.stop()
            activeAudioId = null
            return
        }
        if (!ttsReady) {
            // Fallback try default locale if Arabic pack missing, or show informative notice
            val res = tts.setLanguage(Locale("ar"))
            if (res == TextToSpeech.LANG_MISSING_DATA || res == TextToSpeech.LANG_NOT_SUPPORTED) {
                audioStatusMsg = when (lang) {
                    AppLanguage.BENGALI -> "আপনার ডিভাইসে আরবি ভয়েস ডেটা ইনস্টল করা নেই; উপরে উচ্চারণ দেওয়া আছে।"
                    AppLanguage.ENGLISH -> "Arabic voice pack is unavailable on this device; transliteration is shown above."
                    AppLanguage.ARABIC -> "حزمة الصوت العربية غير مثبتة على هذا الجهاز."
                    else -> "Arabic voice pack is unavailable on this device; transliteration is shown above."
                }
                return
            }
        }
        audioStatusMsg = null
        activeAudioId = id
        tts.speak(arabicText, TextToSpeech.QUEUE_FLUSH, null, id)
    }

    val completedSteps = settings.wuduCompletedSteps
    val isGuideDone = settings.wuduGuideCompleted || completedSteps.size >= WuduCatalog.steps.size

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("wudu_guide_screen")
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.wuduGuideTitle.get(lang),
            subtitle = NoorStrings.wuduGuideSubtitle.get(lang),
            onBack = onBack,
            trailingAction = {
                if (completedSteps.isNotEmpty() || isGuideDone) {
                    IconButton(
                        onClick = onResetProgress,
                        modifier = Modifier.testTag("wudu_reset_progress")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Refresh,
                            contentDescription = "Reset Progress",
                            tint = palette.gold
                        )
                    }
                }
            }
        )

        // Overall Completion Banner when completed
        if (isGuideDone) {
            Surface(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .testTag("wudu_completed_banner"),
                shape = RoundedCornerShape(14.dp),
                color = StatusSuccess.copy(alpha = 0.16f),
                border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.6f))
            ) {
                Row(
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.CheckCircle,
                        contentDescription = null,
                        tint = StatusSuccess,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "অজু শেখা সম্পন্ন হয়েছে ✓ (৯/৯ ধাপ)"
                            AppLanguage.ENGLISH -> "Wudu Learning Completed ✓ (9/9 Steps)"
                            AppLanguage.ARABIC -> "تم إكمال تعلم الوضوء ✓ (٩/٩ خطوات)"
                            else -> "Wudu Learning Completed ✓ (9/9 Steps)"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = StatusSuccess,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }

        // Section Tabs (A: Prep, B: 9 Steps, C: Duas, D: Fard & Sunnah, E+F: Mistakes & Breakers)
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val tabs = listOf(
                WuduTab.PREP to when (lang) {
                    AppLanguage.BENGALI -> "প্রস্তুতি ও নিয়ত"
                    AppLanguage.ENGLISH -> "Preparation"
                    AppLanguage.ARABIC -> "التمهيد والنية"
                    else -> "Preparation"
                },
                WuduTab.STEPS to when (lang) {
                    AppLanguage.BENGALI -> "৯ ধাপে অজু"
                    AppLanguage.ENGLISH -> "9 Steps"
                    AppLanguage.ARABIC -> "الخطوات (٩)"
                    else -> "9 Steps"
                },
                WuduTab.DUAS to when (lang) {
                    AppLanguage.BENGALI -> "অজুর দোয়া"
                    AppLanguage.ENGLISH -> "Wudu Duas"
                    AppLanguage.ARABIC -> "أدعية الوضوء"
                    else -> "Wudu Duas"
                },
                WuduTab.RULINGS to when (lang) {
                    AppLanguage.BENGALI -> "ফরজ ও সুন্নত"
                    AppLanguage.ENGLISH -> "Fard & Sunnah"
                    AppLanguage.ARABIC -> "الفروض والسنن"
                    else -> "Fard & Sunnah"
                },
                WuduTab.MISTAKES to when (lang) {
                    AppLanguage.BENGALI -> "ভুল ও অজু ভঙ্গ"
                    AppLanguage.ENGLISH -> "Mistakes & Breakers"
                    AppLanguage.ARABIC -> "الأخطاء والنواقض"
                    else -> "Mistakes & Breakers"
                }
            )
            items(tabs) { (tab, label) ->
                val selected = activeTab == tab
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { activeTab = tab }
                        .testTag("wudu_tab_${tab.name.lowercase()}"),
                    shape = RoundedCornerShape(18.dp),
                    color = if (selected) palette.gold else palette.card,
                    border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                ) {
                    Text(
                        text = label,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp)
                    )
                }
            }
        }

        Box(modifier = Modifier.weight(1f)) {
            when (activeTab) {
                WuduTab.PREP -> WuduPrepSection(lang = lang)
                WuduTab.STEPS -> WuduInteractiveStepsSection(
                    lang = lang,
                    currentStepIndex = currentStepIndex,
                    completedSteps = completedSteps,
                    activeAudioId = activeAudioId,
                    audioStatusMsg = audioStatusMsg,
                    onSelectStep = { currentStepIndex = it },
                    onToggleStepComplete = onToggleStepComplete,
                    onMarkGuideCompleted = onMarkGuideCompleted,
                    onPlayDuaAudio = ::playArabicAudio
                )
                WuduTab.DUAS -> WuduDuasSection(
                    lang = lang,
                    activeAudioId = activeAudioId,
                    audioStatusMsg = audioStatusMsg,
                    onPlayDuaAudio = ::playArabicAudio
                )
                WuduTab.RULINGS -> WuduRulingsSection(lang = lang)
                WuduTab.MISTAKES -> WuduMistakesAndBreakersSection(lang = lang)
            }
        }
    }
}

@Composable
private fun WuduInteractiveStepsSection(
    lang: AppLanguage,
    currentStepIndex: Int,
    completedSteps: Set<Int>,
    activeAudioId: String?,
    audioStatusMsg: String?,
    onSelectStep: (Int) -> Unit,
    onToggleStepComplete: (Int) -> Unit,
    onMarkGuideCompleted: () -> Unit,
    onPlayDuaAudio: (String, String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val total = WuduCatalog.steps.size
    val step = WuduCatalog.steps[currentStepIndex.coerceIn(0, total - 1)]
    val isCurrentDone = step.stepNumber in completedSteps

    Column(modifier = Modifier.fillMaxSize()) {
        // Step Progress Indicator & Horizontal Step Selector Pills
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp, vertical = 6.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "ধাপ ${step.stepNumber} / $total"
                        AppLanguage.ENGLISH -> "Step ${step.stepNumber} of $total"
                        AppLanguage.ARABIC -> "الخطوة ${step.stepNumber} من $total"
                        else -> "Step ${step.stepNumber} of $total"
                    },
                    style = MaterialTheme.typography.labelLarge,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = "${completedSteps.size}/$total " + when (lang) {
                        AppLanguage.BENGALI -> "সম্পন্ন"
                        AppLanguage.ENGLISH -> "Completed"
                        AppLanguage.ARABIC -> "مكتمل"
                        else -> "Completed"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = StatusSuccess,
                    fontWeight = FontWeight.SemiBold
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            LinearProgressIndicator(
                progress = { (currentStepIndex + 1) / total.toFloat() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(7.dp)
                    .clip(RoundedCornerShape(6.dp)),
                color = palette.gold,
                trackColor = palette.border
            )
            Spacer(modifier = Modifier.height(10.dp))
            LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                items(total) { idx ->
                    val num = idx + 1
                    val isSelected = idx == currentStepIndex
                    val isDone = num in completedSteps
                    Surface(
                        modifier = Modifier
                            .size(48.dp)
                            .clip(CircleShape)
                            .clickable { onSelectStep(idx) }
                            .testTag("wudu_step_pill_$num"),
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
                                Icon(
                                    imageVector = Icons.Default.Check,
                                    contentDescription = "Step $num completed",
                                    tint = StatusSuccess,
                                    modifier = Modifier.size(18.dp)
                                )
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

        // Scrollable Step Content
        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                WuduStepIllustration(
                    stepNumber = step.stepNumber,
                    language = lang
                )
            }

            item {
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (step.rulingType == WuduRulingType.SUNNAH) palette.surface else palette.goldContainer
                        ) {
                            Text(
                                text = step.rulingType.label.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (step.rulingType == WuduRulingType.SUNNAH) StatusSuccess else palette.goldBright,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.surface
                        ) {
                            Text(
                                text = step.shortBadge.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.gold,
                                fontWeight = FontWeight.SemiBold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = step.title.get(lang),
                        style = MaterialTheme.typography.titleLarge,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = step.explanation.get(lang),
                        style = MaterialTheme.typography.bodyLarge,
                        color = palette.textSecondary
                    )

                    if (step.madhabNote != null) {
                        Spacer(modifier = Modifier.height(10.dp))
                        Surface(
                            shape = RoundedCornerShape(12.dp),
                            color = palette.goldContainer,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                        ) {
                            Text(
                                text = step.madhabNote.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.textPrimary,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }
                }
            }

            // Proven Dua Card (Step 1) OR Explicit No-Limb-Dua Authenticity Note (Steps 2-9)
            item {
                if (step.arabicDua != null) {
                    val audioId = "step_${step.stepNumber}_dua"
                    val isSpeaking = activeAudioId == audioId
                    NoorCard(
                        containerColor = palette.parchmentBg,
                        borderColor = palette.gold.copy(alpha = 0.65f)
                    ) {
                        Text(
                            text = step.arabicDua,
                            fontFamily = AmiriFontFamily,
                            fontSize = 26.sp,
                            color = Color(0xFF0E2922),
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "উচ্চারণ: ${step.duaPronunciationBn}"
                                AppLanguage.ENGLISH -> "Pronunciation: ${step.duaPronunciationEn}"
                                AppLanguage.ARABIC -> step.arabicDua
                                else -> "Pronunciation: ${step.duaPronunciationEn}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = Color(0xFF8C6B23),
                            fontStyle = FontStyle.Italic,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                        if (step.duaMeaning != null) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = step.duaMeaning.get(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.parchmentText,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        if (audioStatusMsg != null) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = audioStatusMsg,
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF8C3B2B),
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { onPlayDuaAudio(audioId, step.arabicDua) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("wudu_step1_audio_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = Color(0xFF133A31),
                                contentColor = Color(0xFFEBD08C)
                            ),
                            shape = RoundedCornerShape(14.dp)
                        ) {
                            Icon(
                                imageVector = if (isSpeaking) Icons.Default.Stop else Icons.Default.VolumeUp,
                                contentDescription = null
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (isSpeaking) {
                                    when (lang) {
                                        AppLanguage.BENGALI -> "অডিও থামান"
                                        AppLanguage.ENGLISH -> "Stop Audio"
                                        AppLanguage.ARABIC -> "إيقاف الصوت"
                                        else -> "Stop Audio"
                                    }
                                } else {
                                    when (lang) {
                                        AppLanguage.BENGALI -> "দোয়ার অডিও শুনুন"
                                        AppLanguage.ENGLISH -> "Listen Audio"
                                        AppLanguage.ARABIC -> "استمع إلى الدعاء"
                                        else -> "Listen Audio"
                                    }
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                        if (step.hadithReliabilityNote != null) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Text(
                                text = step.hadithReliabilityNote.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF3E5951)
                            )
                        }
                    }
                } else if (step.noSeparateDuaNote != null) {
                    NoorCard(containerColor = palette.surface) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(
                                imageVector = Icons.Default.Info,
                                contentDescription = null,
                                tint = palette.gold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = step.noSeparateDuaNote.get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }

            item {
                ReligiousMetaFooter(meta = step.meta, lang = lang)
            }

            item {
                OutlinedButton(
                    onClick = { onToggleStepComplete(step.stepNumber) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("wudu_mark_step_btn"),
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
                                AppLanguage.ENGLISH -> "Marked as Completed ✓"
                                AppLanguage.ARABIC -> "تم إكمال هذه الخطوة ✓"
                                else -> "Marked as Completed ✓"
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
        }

        // Bottom Previous / Next Navigation Bar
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
                    onClick = { if (currentStepIndex > 0) onSelectStep(currentStepIndex - 1) },
                    enabled = currentStepIndex > 0,
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("wudu_prev_btn"),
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
                        if (!isCurrentDone) onToggleStepComplete(step.stepNumber)
                        if (currentStepIndex < total - 1) {
                            onSelectStep(currentStepIndex + 1)
                        } else {
                            onMarkGuideCompleted()
                        }
                    },
                    modifier = Modifier
                        .weight(1f)
                        .height(48.dp)
                        .testTag("wudu_next_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.gold,
                        contentColor = Color(0xFF0A211C)
                    ),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (currentStepIndex < total - 1) {
                            when (lang) {
                                AppLanguage.BENGALI -> "পরবর্তী"
                                AppLanguage.ENGLISH -> "Next"
                                AppLanguage.ARABIC -> "التالي"
                                else -> "Next"
                            }
                        } else {
                            when (lang) {
                                AppLanguage.BENGALI -> "সম্পন্ন করুন"
                                AppLanguage.ENGLISH -> "Finish Wudu"
                                AppLanguage.ARABIC -> "إنهاء الوضوء"
                                else -> "Finish Wudu"
                            }
                        },
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = if (currentStepIndex < total - 1) Icons.AutoMirrored.Filled.ArrowForward else Icons.Default.Check,
                        contentDescription = null
                    )
                }
            }
        }
    }
}
