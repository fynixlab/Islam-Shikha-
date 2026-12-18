package com.example.ui.screens

import android.Manifest
import android.content.Intent
import android.os.Build
import android.widget.Toast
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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CloudDownload
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.SkipNext
import androidx.compose.material.icons.filled.SkipPrevious
import androidx.compose.material.icons.filled.Tune
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Slider
import androidx.compose.material3.SliderDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.snapshotFlow
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.audio.QuranAudioService
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.core.notifications.PrayerNotificationHelper
import com.example.data.local.CachedTafsirEntity
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.model.AyahItem
import com.example.data.preferences.ReaderColorMode
import com.example.data.preferences.ReadingLayoutMode
import com.example.data.preferences.TextAlignmentMode
import com.example.data.preferences.UserSettings
import com.example.data.verified.ContentDomain
import com.example.data.verified.ContentSourceMeta
import com.example.data.verified.QuranCatalog
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import com.example.data.verified.VerifiedSourceRegistry
import com.example.ui.AudioPlayerState
import com.example.ui.SurahReaderUiState
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.SourceAndReportSheet
import com.example.ui.components.VerificationBadgeChip
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.BengaliFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.PlusJakartaFontFamily
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.mapNotNull
import java.util.Locale

@OptIn(ExperimentalMaterial3Api::class, FlowPreview::class)
@Composable
fun QuranReaderScreen(
    surahNumber: Int,
    initialAyah: Int = 1,
    initialShowTafsir: Boolean = false,
    readerState: SurahReaderUiState,
    tafsirMap: Map<Int, CachedTafsirEntity>,
    isLoadingTafsir: Boolean,
    tafsirError: String?,
    settings: UserSettings,
    bookmarks: List<QuranBookmarkEntity>,
    audioState: AudioPlayerState,
    onBack: () -> Unit,
    onSwitchSurah: (Int) -> Unit,
    onFetchFullSurah: (Int) -> Unit,
    onFetchTafsir: (Int) -> Unit,
    onRecordLastReadAyah: (Int, Int) -> Unit,
    onToggleBookmark: (AyahItem, Boolean) -> Unit,
    onToggleAudio: (Int) -> Unit,
    onSeekAudio: (Float) -> Unit,
    onUpdateFontSizes: (Float, Float) -> Unit,
    verifications: List<ContentVerificationEntity> = emptyList(),
    overrides: Map<String, ContentOverrideEntity> = emptyMap(),
    onOpenAdvancedReadingSettings: () -> Unit = {},
    onSubmitReport: (String, ContentDomain, String, ReportIssueType, String, String) -> Unit = { _, _, _, _, _, _ -> }
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val surah = remember(surahNumber) { QuranCatalog.getSurah(surahNumber) }
    val bookmarkedIds = remember(bookmarks) { bookmarks.map { it.id }.toSet() }
    val verificationMap = remember(verifications) { verifications.associateBy { it.contentId } }
    var showFontSheet by remember { mutableStateOf(false) }
    var showTransliteration by remember { mutableStateOf(true) }
    var showTafsirMode by remember(surahNumber, initialShowTafsir) { mutableStateOf(initialShowTafsir) }
    var expandedTafsirAyah by remember(surahNumber, initialShowTafsir, initialAyah) {
        mutableStateOf(if (initialShowTafsir) initialAyah else null)
    }
    var activeSourceMeta by remember { mutableStateOf<ContentSourceMeta?>(null) }

    val (cardBg, arabicColor, transColor, iconTint, subTextColor) = when (settings.readerColorMode) {
        ReaderColorMode.DARK_GOLD -> arrayOf(
            palette.card, palette.goldBright, palette.textPrimary, palette.gold, palette.textSecondary
        )
        ReaderColorMode.PARCHMENT -> arrayOf(
            palette.parchmentBg, palette.parchmentText, palette.parchmentText, Color(0xFF281D0F), Color(0xFF6B5A32)
        )
        ReaderColorMode.HIGH_CONTRAST -> arrayOf(
            Color.Black, Color(0xFFFFE57F), Color.White, Color(0xFFFFE57F), Color(0xFFD0D0D0)
        )
    }.let {
        @Suppress("UNCHECKED_CAST")
        it as Array<Color>
    }
    val readerTextAlign = when (settings.textAlignmentMode) {
        TextAlignmentMode.START -> TextAlign.Start
        TextAlignmentMode.CENTER -> TextAlign.Center
        TextAlignmentMode.JUSTIFY -> TextAlign.Justify
    }

    val listState = rememberLazyListState()
    var hasScrolledToInitial by remember(surahNumber, initialAyah) { mutableStateOf(initialAyah <= 1) }

    val notificationPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            QuranAudioService.refreshNotification(context)
        }
    }

    // Auto-scroll to target Ayah (resume last read or jump from bookmark / search / quick link)
    LaunchedEffect(readerState.ayahs, initialAyah, hasScrolledToInitial) {
        if (!hasScrolledToInitial && readerState.ayahs.isNotEmpty()) {
            val ayahIdx = readerState.ayahs.indexOfFirst { it.ayahNumber >= initialAyah }
            if (ayahIdx >= 0) {
                val headerItemsCount = (if (surahNumber != 9) 1 else 0) + 1
                listState.scrollToItem(headerItemsCount + ayahIdx)
                hasScrolledToInitial = true
            }
        }
    }

    // Track currently read Ayah and persist progress
    LaunchedEffect(listState, readerState.ayahs, surahNumber) {
        snapshotFlow { listState.firstVisibleItemIndex }
            .mapNotNull { firstIdx ->
                val headerItemsCount = (if (surahNumber != 9) 1 else 0) + 1
                val ayahIdx = firstIdx - headerItemsCount
                readerState.ayahs.getOrNull(ayahIdx)?.ayahNumber
            }
            .distinctUntilChanged()
            .debounce(600L)
            .collect { currentAyah ->
                onRecordLastReadAyah(surahNumber, currentAyah)
            }
    }

    LaunchedEffect(showTafsirMode, surahNumber) {
        if (showTafsirMode && tafsirMap.isEmpty() && !isLoadingTafsir) {
            onFetchTafsir(surahNumber)
        }
    }

    if (showFontSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFontSheet = false },
            containerColor = palette.surface,
            contentColor = palette.textPrimary
        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Text(
                    text = NoorStrings.fontSizeSettings.get(lang),
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))
                Text(
                    text = "Arabic: ${settings.arabicFontSizeSp.toInt()} sp",
                    style = MaterialTheme.typography.labelLarge
                )
                Slider(
                    value = settings.arabicFontSizeSp,
                    onValueChange = { onUpdateFontSizes(it, settings.translationFontSizeSp) },
                    valueRange = 18f..40f,
                    colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = "Translation: ${settings.translationFontSizeSp.toInt()} sp",
                    style = MaterialTheme.typography.labelLarge
                )
                Slider(
                    value = settings.translationFontSizeSp,
                    onValueChange = { onUpdateFontSizes(settings.arabicFontSizeSp, it) },
                    valueRange = 12f..24f,
                    colors = SliderDefaults.colors(thumbColor = palette.gold, activeTrackColor = palette.gold)
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text("Transliteration", style = MaterialTheme.typography.bodyLarge)
                    Switch(checked = showTransliteration, onCheckedChange = { showTransliteration = it })
                }
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = {
                        showFontSheet = false
                        onOpenAdvancedReadingSettings()
                    },
                    modifier = Modifier.fillMaxWidth(),
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.65f))
                ) {
                    Icon(Icons.Default.Tune, contentDescription = null, tint = palette.goldBright, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "উন্নত পাঠ সেটিংস (থিম, স্পেসিং ও ফন্ট)" else "Advanced Reading Settings",
                        color = palette.goldBright
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = "${surah.number}. ${surah.displayTitle(lang)}",
            subtitle = "${surah.nameArabic} • ${surah.ayahCount} ${NoorStrings.ayahsLabel.get(lang)}",
            onBack = onBack,
            trailingAction = {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { showTafsirMode = !showTafsirMode },
                        modifier = Modifier.testTag("quran_tafsir_toggle")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Description,
                            contentDescription = "Tafsir",
                            tint = if (showTafsirMode) palette.goldBright else palette.textSecondary
                        )
                    }
                    IconButton(
                        onClick = { showFontSheet = true },
                        modifier = Modifier.testTag("quran_font_settings_button")
                    ) {
                        Icon(
                            imageVector = Icons.Default.FormatSize,
                            contentDescription = NoorStrings.fontSizeSettings.get(lang),
                            tint = palette.gold
                        )
                    }
                }
            }
        )

        LazyColumn(
            state = listState,
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (surahNumber != 9) {
                item {
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(18.dp),
                        color = palette.parchmentBg,
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                    ) {
                        Column(
                            modifier = Modifier.padding(16.dp),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Text(
                                text = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ",
                                fontFamily = AmiriFontFamily,
                                fontSize = 26.sp,
                                color = palette.parchmentText,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = if (readerState.isFullCached) {
                                    when (lang) {
                                        AppLanguage.BENGALI -> "অফলাইনে সংরক্ষিত • বিশুদ্ধ উসমানি লিপি"
                                        AppLanguage.ENGLISH -> "Saved Offline • Verified Uthmani"
                                        AppLanguage.ARABIC -> "محفوظ دون إنترنت • الرسم العثماني"
                                        else -> "Saved Offline • Verified Uthmani"
                                    }
                                } else {
                                    NoorStrings.offlineBundleNote.get(lang)
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = Color(0xFF6B5A32)
                            )
                        }
                    }
                }
            }

            if (readerState.ayahs.isEmpty() || !readerState.isFullCached || !readerState.isAudioDownloaded || readerState.ayahs.size < surah.ayahCount) {
                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "ইন্টারনেট ছাড়াই সম্পূর্ণ ${surah.ayahCount}টি আয়াত পড়তে এবং তিলাওয়াত শুনতে ডাউনলোড করুন।"
                                AppLanguage.ENGLISH -> "Download this Surah (${surah.ayahCount} ayahs & audio recitation) to read and listen offline anytime."
                                AppLanguage.ARABIC -> "قم بتحميل هذه السورة (${surah.ayahCount} آية مع التلاوة) للقراءة والاستماع دون إنترنت."
                                else -> "Download this Surah (${surah.ayahCount} ayahs & audio recitation) to read and listen offline anytime."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Button(
                            onClick = { onFetchFullSurah(surahNumber) },
                            enabled = !readerState.isLoadingOnline,
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.gold,
                                contentColor = Color(0xFF1A1205)
                            ),
                            modifier = Modifier.fillMaxWidth().testTag("fetch_full_surah_btn")
                        ) {
                            if (readerState.isLoadingOnline) {
                                CircularProgressIndicator(
                                    modifier = Modifier.size(18.dp),
                                    strokeWidth = 2.dp,
                                    color = Color(0xFF1A1205)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                            } else {
                                Icon(Icons.Default.CloudDownload, contentDescription = null)
                                Spacer(modifier = Modifier.width(8.dp))
                            }
                            val btnText = if (readerState.isLoadingOnline && readerState.downloadProgressPercent != null) {
                                "${NoorStrings.loadFullSurahOnline.get(lang)} (${readerState.downloadProgressPercent}%)"
                            } else {
                                NoorStrings.loadFullSurahOnline.get(lang)
                            }
                            Text(text = btnText, fontWeight = FontWeight.Bold)
                        }
                        if (!readerState.loadError.isNullOrBlank()) {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = readerState.loadError,
                                style = MaterialTheme.typography.labelSmall,
                                color = MaterialTheme.colorScheme.error
                            )
                        }
                    }
                }
            } else {
                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = NoorStrings.downloadedOfflineReady.get(lang),
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.goldBright,
                            fontWeight = FontWeight.SemiBold,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                }
            }

            itemsIndexed(readerState.ayahs, key = { _, a -> "${a.surahNumber}:${a.ayahNumber}" }) { _, ayah ->
                val bmId = "${ayah.surahNumber}:${ayah.ayahNumber}"
                val isBookmarked = bmId in bookmarkedIds
                val contentId = "ayah_${ayah.surahNumber}_${ayah.ayahNumber}"
                val ayahMeta = remember(contentId, surah.nameBengali, surah.nameEnglish) {
                    VerifiedSourceRegistry.resolveForItem(
                        contentId = contentId,
                        domain = ContentDomain.QURAN,
                        titleBn = "সূরা ${surah.nameBengali} (${ayah.surahNumber}:${ayah.ayahNumber})",
                        titleEn = "Surah ${surah.nameEnglish} (${ayah.surahNumber}:${ayah.ayahNumber})",
                        rawReference = "Al-Quran ${ayah.surahNumber}:${ayah.ayahNumber}"
                    )
                }
                val ayahVerification = verificationMap[contentId] ?: verificationMap["surah_${ayah.surahNumber}"]
                val ayahOverride = overrides[contentId]
                val effectiveBn = ayahOverride?.correctedTranslationBn?.takeIf { it.isNotBlank() } ?: ayah.bengaliTranslation
                val effectiveEn = ayahOverride?.correctedTranslationEn?.takeIf { it.isNotBlank() } ?: ayah.englishTranslation
                val cachedTafsir = tafsirMap[ayah.ayahNumber]
                val offlineTafsir = remember(ayah.surahNumber, ayah.ayahNumber, lang) {
                    QuranCatalog.getOfflineTafsir(ayah.surahNumber, ayah.ayahNumber, lang == AppLanguage.ENGLISH)
                }
                val isTafsirVisible = showTafsirMode || expandedTafsirAyah == ayah.ayahNumber

                Surface(
                    modifier = Modifier.fillMaxWidth(),
                    shape = RoundedCornerShape(20.dp),
                    color = cardBg,
                    border = BorderStroke(
                        width = if (ayah.ayahNumber == initialAyah && initialAyah > 1) 2.dp else 1.dp,
                        color = if (ayah.ayahNumber == initialAyah && initialAyah > 1) palette.goldBright else palette.gold.copy(alpha = 0.45f)
                    )
                ) {
                    Column(modifier = Modifier.padding(16.dp)) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Surface(
                                    shape = CircleShape,
                                    color = Color(0xFF281D0F)
                                ) {
                                    Text(
                                        text = "${ayah.surahNumber}:${ayah.ayahNumber}",
                                        style = MaterialTheme.typography.labelMedium,
                                        color = Color(0xFFEBD08C),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                    )
                                }
                                if (ayahVerification != null) {
                                    VerificationBadgeChip(
                                        status = VerificationStatus.fromCode(ayahVerification.verificationStatus),
                                        language = lang
                                    )
                                }
                            }
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                IconButton(
                                    onClick = { activeSourceMeta = ayahMeta },
                                    modifier = Modifier.testTag("source_report_ayah_${ayah.ayahNumber}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Flag,
                                        contentDescription = "Source & Report",
                                        tint = iconTint
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        expandedTafsirAyah = if (isTafsirVisible && !showTafsirMode) null else ayah.ayahNumber
                                        if (!isTafsirVisible && cachedTafsir == null && !isLoadingTafsir) {
                                            onFetchTafsir(surahNumber)
                                        }
                                    },
                                    modifier = Modifier.testTag("tafsir_ayah_${ayah.ayahNumber}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Description,
                                        contentDescription = "Tafsir",
                                        tint = if (isTafsirVisible) palette.goldBright else iconTint
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val copyText = buildString {
                                            append("${surah.displayTitle(lang)} (${ayah.surahNumber}:${ayah.ayahNumber})\n\n")
                                            append("${ayah.arabicText}\n\n")
                                            if (effectiveBn.isNotBlank()) append("$effectiveBn\n")
                                            if (effectiveEn.isNotBlank()) append(effectiveEn)
                                        }
                                        clipboard.setText(AnnotatedString(copyText))
                                        Toast.makeText(
                                            context,
                                            if (lang == AppLanguage.BENGALI) "আয়াত কপি হয়েছে" else "Ayah copied",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    },
                                    modifier = Modifier.testTag("copy_ayah_${ayah.ayahNumber}")
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.ContentCopy,
                                        contentDescription = "Copy Ayah",
                                        tint = iconTint
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleBookmark(ayah, isBookmarked) },
                                    modifier = Modifier.testTag("bookmark_ayah_${ayah.ayahNumber}")
                                ) {
                                    Icon(
                                        imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = "Bookmark",
                                        tint = iconTint
                                    )
                                }
                                IconButton(
                                    onClick = {
                                        val shareText = "${surah.nameEnglish} (${ayah.surahNumber}:${ayah.ayahNumber})\n\n${ayah.arabicText}\n\n$effectiveBn\n\n$effectiveEn"
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, "Share Ayah"))
                                    }
                                ) {
                                    Icon(
                                        imageVector = Icons.Default.Share,
                                        contentDescription = "Share",
                                        tint = iconTint
                                    )
                                }
                            }
                        }

                        if (settings.readingLayoutMode != ReadingLayoutMode.TRANSLATION_ONLY) {
                            Spacer(modifier = Modifier.height(10.dp))
                            CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                Text(
                                    text = ayah.arabicText,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = settings.arabicFontSizeSp.sp,
                                    lineHeight = (settings.arabicFontSizeSp * settings.lineSpacingMultiplier).sp,
                                    color = arabicColor,
                                    textAlign = if (settings.textAlignmentMode == TextAlignmentMode.CENTER) TextAlign.Center else TextAlign.Start,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                        if (showTransliteration && ayah.transliteration.isNotBlank() && settings.readingLayoutMode != ReadingLayoutMode.ARABIC_ONLY) {
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = ayah.transliteration,
                                style = MaterialTheme.typography.bodySmall,
                                fontStyle = FontStyle.Italic,
                                color = subTextColor,
                                textAlign = readerTextAlign,
                                modifier = Modifier.fillMaxWidth()
                            )
                        }
                        if (settings.readingLayoutMode != ReadingLayoutMode.ARABIC_ONLY) {
                            Spacer(modifier = Modifier.height(8.dp))
                            if (effectiveBn.isNotBlank()) {
                                Text(
                                    text = effectiveBn,
                                    fontFamily = BengaliFontFamily,
                                    fontSize = settings.bengaliFontSizeSp.sp,
                                    lineHeight = (settings.bengaliFontSizeSp * settings.lineSpacingMultiplier).sp,
                                    color = transColor,
                                    textAlign = readerTextAlign,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            if (effectiveEn.isNotBlank()) {
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = effectiveEn,
                                    fontFamily = PlusJakartaFontFamily,
                                    fontSize = settings.englishFontSizeSp.sp,
                                    lineHeight = (settings.englishFontSizeSp * settings.lineSpacingMultiplier).sp,
                                    color = transColor.copy(alpha = 0.82f),
                                    textAlign = readerTextAlign,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }

                        // Expandable / Active Tafsir Card
                        if (isTafsirVisible) {
                            Spacer(modifier = Modifier.height(10.dp))
                            Surface(
                                shape = RoundedCornerShape(14.dp),
                                color = Color(0xFF241A0E),
                                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.4f))
                            ) {
                                Column(modifier = Modifier.fillMaxWidth().padding(12.dp)) {
                                    val tafsirTitle = cachedTafsir?.sourceName ?: when (lang) {
                                        AppLanguage.BENGALI -> "সংক্ষিপ্ত তাফসীর"
                                        AppLanguage.ENGLISH -> "Tafsir Explanation"
                                        AppLanguage.ARABIC -> "التفسير الميسر"
                                        else -> "Tafsir Explanation"
                                    }
                                    Text(
                                        text = tafsirTitle,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = palette.goldBright,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.height(4.dp))
                                    val tafsirBody = cachedTafsir?.text ?: offlineTafsir
                                    if (!tafsirBody.isNullOrBlank()) {
                                        Text(
                                            text = tafsirBody,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFF3EAD6),
                                            lineHeight = 20.sp
                                        )
                                    } else if (isLoadingTafsir) {
                                        Row(verticalAlignment = Alignment.CenterVertically) {
                                            CircularProgressIndicator(
                                                modifier = Modifier.size(16.dp),
                                                strokeWidth = 2.dp,
                                                color = palette.gold
                                            )
                                            Spacer(modifier = Modifier.width(8.dp))
                                            Text(
                                                text = if (lang == AppLanguage.BENGALI) "তাফসীর লোড হচ্ছে..." else "Loading Tafsir...",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = Color(0xFFD2C5AA)
                                            )
                                        }
                                    } else {
                                        Text(
                                            text = tafsirError ?: when (lang) {
                                                AppLanguage.BENGALI -> "সম্পূর্ণ তাফসীর লোড করতে ইন্টারনেট সংযোগসহ নিচের বাটনে চাপ দিন।"
                                                AppLanguage.ENGLISH -> "Tap below with internet to load full Tafsir for this Surah."
                                                AppLanguage.ARABIC -> "اضغط لتحميل التفسير الكامل عند توفر الإنترنت."
                                                else -> "Tap below with internet to load full Tafsir for this Surah."
                                            },
                                            style = MaterialTheme.typography.bodySmall,
                                            color = Color(0xFFD2C5AA)
                                        )
                                        Spacer(modifier = Modifier.height(6.dp))
                                        OutlinedButton(
                                            onClick = { onFetchTafsir(surahNumber) },
                                            border = BorderStroke(1.dp, palette.gold)
                                        ) {
                                            Text(
                                                text = if (lang == AppLanguage.BENGALI) "অনলাইন তাফসীর লোড করুন" else "Load Full Tafsir",
                                                color = palette.goldBright,
                                                style = MaterialTheme.typography.labelMedium
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (surahNumber > 1) {
                        OutlinedButton(
                            onClick = { onSwitchSurah(surahNumber - 1) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("← Surah ${surahNumber - 1}")
                        }
                    }
                    if (surahNumber < 114) {
                        OutlinedButton(
                            onClick = { onSwitchSurah(surahNumber + 1) },
                            modifier = Modifier.weight(1f)
                        ) {
                            Text("Surah ${surahNumber + 1} →")
                        }
                    }
                }
            }
        }

        // Audio Recitation Bar (Mishary Rashid Alafasy)
        Surface(
            modifier = Modifier.fillMaxWidth(),
            color = palette.surface,
            border = BorderStroke(1.dp, palette.border)
        ) {
            Column(modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) {
                val isCurrentSurah = audioState.surahNumber == surahNumber
                val progress = if (isCurrentSurah && audioState.durationMs > 0) {
                    audioState.currentPositionMs.toFloat() / audioState.durationMs.toFloat()
                } else 0f

                Slider(
                    value = progress.coerceIn(0f, 1f),
                    onValueChange = { if (isCurrentSurah) onSeekAudio(it) },
                    modifier = Modifier.height(24.dp),
                    colors = SliderDefaults.colors(
                        thumbColor = palette.gold,
                        activeTrackColor = palette.gold
                    )
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.SpaceBetween
                ) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(
                            text = "${NoorStrings.audioRecitation.get(lang)} • Alafasy",
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.textPrimary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        val timeText = if (isCurrentSurah && audioState.durationMs > 0) {
                            "${formatMs(audioState.currentPositionMs)} / ${formatMs(audioState.durationMs)}"
                        } else if (audioState.errorMessage != null) {
                            audioState.errorMessage
                        } else {
                            surah.nameEnglish
                        }
                        Text(
                            text = timeText,
                            style = MaterialTheme.typography.labelSmall,
                            color = if (audioState.errorMessage != null) MaterialTheme.colorScheme.error else palette.textSecondary
                        )
                    }
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = { if (surahNumber > 1) onSwitchSurah(surahNumber - 1) }
                        ) {
                            Icon(Icons.Default.SkipPrevious, contentDescription = "Previous Surah", tint = palette.gold)
                        }
                        Surface(
                            modifier = Modifier
                                .size(48.dp)
                                .clip(CircleShape)
                                .clickable {
                                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                                        !PrayerNotificationHelper.hasNotificationPermission(context)
                                    ) {
                                        notificationPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                                    }
                                    onToggleAudio(surahNumber)
                                }
                                .testTag("quran_audio_play_pause"),
                            shape = CircleShape,
                            color = palette.gold
                        ) {
                            Box(contentAlignment = Alignment.Center) {
                                if (isCurrentSurah && audioState.isPreparing) {
                                    CircularProgressIndicator(
                                        modifier = Modifier.size(20.dp),
                                        strokeWidth = 2.dp,
                                        color = Color(0xFF1A1205)
                                    )
                                } else {
                                    Icon(
                                        imageVector = if (isCurrentSurah && audioState.isPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                                        contentDescription = "Play/Pause Recitation",
                                        tint = Color(0xFF1A1205)
                                    )
                                }
                            }
                        }
                        IconButton(
                            onClick = { if (surahNumber < 114) onSwitchSurah(surahNumber + 1) }
                        ) {
                            Icon(Icons.Default.SkipNext, contentDescription = "Next Surah", tint = palette.gold)
                        }
                    }
                }
            }
        }
    }

    activeSourceMeta?.let { meta ->
        SourceAndReportSheet(
            meta = meta,
            verification = verificationMap[meta.contentId] ?: verificationMap["surah_$surahNumber"],
            overrideEntity = overrides[meta.contentId],
            language = lang,
            onSubmitReport = { issueType, note, fix ->
                onSubmitReport(
                    meta.contentId,
                    meta.domain,
                    meta.title(lang),
                    issueType,
                    note,
                    fix
                )
            },
            onDismiss = { activeSourceMeta = null }
        )
    }
}

private fun formatMs(ms: Int): String {
    val totalSec = (ms / 1000).coerceAtLeast(0)
    val mins = totalSec / 60
    val secs = totalSec % 60
    return String.format(Locale.US, "%02d:%02d", mins, secs)
}
