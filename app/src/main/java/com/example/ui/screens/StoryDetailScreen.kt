package com.example.ui.screens

import android.content.Intent
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.filled.ArrowDownward
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Brightness4
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.FormatSize
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.derivedStateOf
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.preferences.UserSettings
import com.example.data.verified.StoryLibraryCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import kotlinx.coroutines.launch

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StoryDetailScreen(
    storyId: String,
    settings: UserSettings,
    onBack: () -> Unit,
    onNavigateStory: (String) -> Unit,
    onToggleBookmark: (String) -> Unit,
    onMarkRead: (String) -> Unit,
    onToggleDarkReadingMode: () -> Unit,
    onUpdateFontSizes: (Float, Float) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val coroutineScope = rememberCoroutineScope()
    @Suppress("DEPRECATION")
    val clipboard = LocalClipboardManager.current

    val story = remember(storyId) {
        StoryLibraryCatalog.findVerifiedById(storyId)
            ?: StoryLibraryCatalog.verifiedStories.first()
    }
    val (prevStory, nextStory) = remember(story) {
        StoryLibraryCatalog.adjacentStories(story)
    }
    val chapters = remember(story) { story.resolvedChapterPages() }
    val totalPages = chapters.size + 1

    val listState = rememberLazyListState()
    val pageStripListState = rememberLazyListState()
    var showFontSheet by remember { mutableStateOf(false) }
    var copiedNotice by remember { mutableStateOf(false) }

    val currentPage by remember(totalPages) {
        derivedStateOf {
            val layoutInfo = listState.layoutInfo
            val visible = layoutInfo.visibleItemsInfo
            if (visible.isEmpty()) {
                0
            } else {
                val lastVisible = visible.lastOrNull()
                if (!listState.canScrollForward && lastVisible?.index == totalPages - 1) {
                    totalPages - 1
                } else {
                    listState.firstVisibleItemIndex.coerceIn(0, totalPages - 1)
                }
            }
        }
    }

    LaunchedEffect(story.storyId) {
        listState.scrollToItem(0)
        copiedNotice = false
    }

    LaunchedEffect(currentPage, story.storyId) {
        pageStripListState.animateScrollToItem(currentPage.coerceIn(0, (totalPages - 1).coerceAtLeast(0)))
        if (currentPage == totalPages - 1 && story.storyId !in settings.readStories) {
            onMarkRead(story.storyId)
        }
    }

    val readingProgress = ((currentPage + 1).toFloat() / totalPages.toFloat()).coerceIn(0.05f, 1f)

    val darkReading = settings.storyDarkReadingMode
    val readerBg = if (darkReading) Color(0xFF071713) else palette.background
    val cardBg = if (darkReading) Color(0xFF0E2922) else palette.card
    val readingTextColor = if (darkReading) Color(0xFFF3EFE2) else palette.textPrimary
    val readingSubTextColor = if (darkReading) Color(0xFFBBD0C7) else palette.textSecondary
    val parchmentCardBg = if (darkReading) Color(0xFF13332B) else palette.parchmentBg
    val parchmentTextColor = if (darkReading) Color(0xFFF6F2E4) else palette.parchmentText

    val isBookmarked = story.storyId in settings.bookmarkedStories
    val isRead = story.storyId in settings.readStories

    if (showFontSheet) {
        ModalBottomSheet(
            onDismissRequest = { showFontSheet = false },
            containerColor = palette.surface
        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 14.dp)) {
                Text(
                    text = NoorStrings.fontSizeSettings.get(lang),
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(14.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "গল্পের লেখার আকার (${settings.translationFontSizeSp.toInt()}sp)"
                            AppLanguage.ENGLISH -> "Story Text Size (${settings.translationFontSizeSp.toInt()}sp)"
                            AppLanguage.ARABIC -> "حجم نص القصة (${settings.translationFontSizeSp.toInt()}sp)"
                            else -> "Story Text Size (${settings.translationFontSizeSp.toInt()}sp)"
                        },
                        color = palette.textSecondary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                onUpdateFontSizes(
                                    settings.arabicFontSizeSp,
                                    (settings.translationFontSizeSp - 1f).coerceAtLeast(12f)
                                )
                            },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) { Text("A-", color = palette.gold) }
                        OutlinedButton(
                            onClick = {
                                onUpdateFontSizes(
                                    settings.arabicFontSizeSp,
                                    (settings.translationFontSizeSp + 1f).coerceAtMost(24f)
                                )
                            },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) { Text("A+", color = palette.gold) }
                    }
                }
                Slider(
                    value = settings.translationFontSizeSp,
                    onValueChange = { onUpdateFontSizes(settings.arabicFontSizeSp, it) },
                    valueRange = 12f..24f
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "আরবি আয়াত/হাদিসের আকার (${settings.arabicFontSizeSp.toInt()}sp)"
                        AppLanguage.ENGLISH -> "Arabic Text Size (${settings.arabicFontSizeSp.toInt()}sp)"
                        AppLanguage.ARABIC -> "حجم النص العربي (${settings.arabicFontSizeSp.toInt()}sp)"
                        else -> "Arabic Text Size (${settings.arabicFontSizeSp.toInt()}sp)"
                    },
                    color = palette.textSecondary
                )
                Slider(
                    value = settings.arabicFontSizeSp,
                    onValueChange = { onUpdateFontSizes(it, settings.translationFontSizeSp) },
                    valueRange = 18f..38f
                )
                Spacer(modifier = Modifier.height(24.dp))
            }
        }
    }

    Scaffold(
        modifier = Modifier
            .fillMaxSize()
            .testTag("story_detail_screen"),
        containerColor = readerBg,
        contentWindowInsets = WindowInsets(0, 0, 0, 0),
        bottomBar = {
            Surface(
                color = palette.navBarBg,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(horizontal = 12.dp, vertical = 10.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    val canGoPrevPage = currentPage > 0
                    val prevEnabled = canGoPrevPage || prevStory != null
                    OutlinedButton(
                        onClick = {
                            if (canGoPrevPage) {
                                coroutineScope.launch { listState.animateScrollToItem(currentPage - 1) }
                            } else {
                                prevStory?.let { onNavigateStory(it.storyId) }
                            }
                        },
                        enabled = prevEnabled,
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("story_prev_page_button"),
                        shape = RoundedCornerShape(14.dp),
                        border = BorderStroke(1.dp, if (prevEnabled) GoldPrimary else palette.border)
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                            contentDescription = null,
                            tint = if (prevEnabled) GoldBright else palette.textSecondary,
                            modifier = Modifier.size(16.dp)
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = when {
                                canGoPrevPage -> when (lang) {
                                    AppLanguage.BENGALI -> "আগের পাতা"
                                    AppLanguage.ENGLISH -> "Prev Page"
                                    AppLanguage.ARABIC -> "الصفحة السابقة"
                                    else -> "Prev Page"
                                }
                                prevStory != null -> when (lang) {
                                    AppLanguage.BENGALI -> "আগের গল্প"
                                    AppLanguage.ENGLISH -> "Prev Story"
                                    AppLanguage.ARABIC -> "القصة السابقة"
                                    else -> "Prev Story"
                                }
                                else -> when (lang) {
                                    AppLanguage.BENGALI -> "আগের পাতা"
                                    AppLanguage.ENGLISH -> "Prev Page"
                                    AppLanguage.ARABIC -> "السابقة"
                                    else -> "Prev Page"
                                }
                            },
                            color = if (prevEnabled) GoldBright else palette.textSecondary,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    }

                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.4f)),
                        modifier = Modifier.testTag("story_page_counter_pill")
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) {
                                "${toBanglaDigits(currentPage + 1)} / ${toBanglaDigits(totalPages)}"
                            } else {
                                "${currentPage + 1} / $totalPages"
                            },
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp)
                        )
                    }

                    val canGoNextPage = currentPage < totalPages - 1
                    Button(
                        onClick = {
                            if (canGoNextPage) {
                                coroutineScope.launch { listState.animateScrollToItem(currentPage + 1) }
                            } else if (nextStory != null) {
                                onNavigateStory(nextStory.storyId)
                            } else {
                                onBack()
                            }
                        },
                        modifier = Modifier
                            .weight(1f)
                            .height(48.dp)
                            .testTag("story_next_page_button"),
                        shape = RoundedCornerShape(14.dp),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = GoldPrimary,
                            contentColor = Color(0xFF0A211C)
                        )
                    ) {
                        Text(
                            text = when {
                                canGoNextPage -> when (lang) {
                                    AppLanguage.BENGALI -> "পরের পাতা"
                                    AppLanguage.ENGLISH -> "Next Page"
                                    AppLanguage.ARABIC -> "الصفحة التالية"
                                    else -> "Next Page"
                                }
                                nextStory != null -> when (lang) {
                                    AppLanguage.BENGALI -> "পরের গল্প"
                                    AppLanguage.ENGLISH -> "Next Story"
                                    AppLanguage.ARABIC -> "القصة التالية"
                                    else -> "Next Story"
                                }
                                else -> when (lang) {
                                    AppLanguage.BENGALI -> "সম্পন্ন ✓"
                                    AppLanguage.ENGLISH -> "Done ✓"
                                    AppLanguage.ARABIC -> "تم ✓"
                                    else -> "Done ✓"
                                }
                            },
                            fontWeight = FontWeight.Bold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                            contentDescription = null,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
        ) {
            NoorSubScreenHeader(
                title = story.categoryId.title(lang),
                subtitle = if (lang == AppLanguage.BENGALI) {
                    "গল্প নং ${toBanglaDigits(story.storyNumber)} • ${story.lengthType.label(lang)} (${toBanglaDigits(totalPages)} পাতা)"
                } else {
                    "Story #${story.storyNumber} • ${story.lengthType.label(lang)} ($totalPages pages)"
                },
                onBack = onBack,
                trailingAction = {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        IconButton(
                            onClick = onToggleDarkReadingMode,
                            modifier = Modifier.testTag("story_dark_reading_btn")
                        ) {
                            Icon(
                                imageVector = if (darkReading) Icons.Default.WbSunny else Icons.Default.Brightness4,
                                contentDescription = "Toggle Dark Reading Mode",
                                tint = palette.gold
                            )
                        }
                        IconButton(
                            onClick = { showFontSheet = true },
                            modifier = Modifier.testTag("story_font_size_btn")
                        ) {
                            Icon(Icons.Default.FormatSize, contentDescription = "Font Size", tint = palette.gold)
                        }
                        IconButton(
                            onClick = { onToggleBookmark(story.storyId) },
                            modifier = Modifier.testTag("story_bookmark_btn")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark Story",
                                tint = palette.gold
                            )
                        }
                    }
                }
            )

            // Reading Progress Bar + Utility Strip
            Column(modifier = Modifier.padding(horizontal = 16.dp)) {
                LinearProgressIndicator(
                    progress = { readingProgress },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(5.dp)
                        .testTag("story_reading_progress"),
                    color = GoldPrimary,
                    trackColor = palette.border
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "পৃষ্ঠা ${toBanglaDigits(currentPage + 1)} / ${toBanglaDigits(totalPages)} (${toBanglaDigits((readingProgress * 100).toInt())}%)"
                            AppLanguage.ENGLISH -> "Page ${currentPage + 1} of $totalPages (${(readingProgress * 100).toInt()}%)"
                            AppLanguage.ARABIC -> "صفحة ${currentPage + 1} / $totalPages"
                            else -> "Page ${currentPage + 1} of $totalPages (${(readingProgress * 100).toInt()}%)"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = if (isRead) StatusSuccess else readingSubTextColor,
                        fontWeight = FontWeight.SemiBold
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        OutlinedButton(
                            onClick = {
                                clipboard.setText(AnnotatedString(StoryLibraryCatalog.formatShareText(story, lang)))
                                copiedNotice = true
                            },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("story_copy_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.5f))
                        ) {
                            Icon(
                                imageVector = if (copiedNotice) Icons.Default.Check else Icons.Default.ContentCopy,
                                contentDescription = "Copy Story",
                                tint = palette.gold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> if (copiedNotice) "কপি হয়েছে" else "কপি"
                                    AppLanguage.ENGLISH -> if (copiedNotice) "Copied" else "Copy"
                                    AppLanguage.ARABIC -> if (copiedNotice) "تم النسخ" else "نسخ"
                                    else -> if (copiedNotice) "Copied" else "Copy"
                                },
                                color = palette.gold,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                        OutlinedButton(
                            onClick = {
                                val text = StoryLibraryCatalog.formatShareText(story, lang)
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                context.startActivity(Intent.createChooser(intent, "Share Story"))
                            },
                            modifier = Modifier
                                .height(48.dp)
                                .testTag("story_share_btn"),
                            shape = RoundedCornerShape(12.dp),
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.5f))
                        ) {
                            Icon(
                                imageVector = Icons.Default.Share,
                                contentDescription = "Share Story",
                                tint = palette.gold,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "শেয়ার"
                                    AppLanguage.ENGLISH -> "Share"
                                    AppLanguage.ARABIC -> "مشاركة"
                                    else -> "Share"
                                },
                                color = palette.gold,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            // Numbered Book Page Selector Strip
            LazyRow(
                state = pageStripListState,
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(totalPages) { pageIdx ->
                    val isSelected = pageIdx == currentPage
                    val isRefPage = pageIdx == totalPages - 1
                    val label = when {
                        isRefPage -> when (lang) {
                            AppLanguage.BENGALI -> "${toBanglaDigits(pageIdx + 1)} • সূত্র ও শিক্ষা"
                            AppLanguage.ENGLISH -> "${pageIdx + 1} • Sources & Lessons"
                            AppLanguage.ARABIC -> "${pageIdx + 1} • المصادر"
                            else -> "${pageIdx + 1} • Sources & Lessons"
                        }
                        else -> when (lang) {
                            AppLanguage.BENGALI -> "পাতা ${toBanglaDigits(pageIdx + 1)}"
                            AppLanguage.ENGLISH -> "Page ${pageIdx + 1}"
                            AppLanguage.ARABIC -> "صفحة ${pageIdx + 1}"
                            else -> "Page ${pageIdx + 1}"
                        }
                    }
                    Surface(
                        modifier = Modifier
                            .clip(RoundedCornerShape(14.dp))
                            .clickable {
                                coroutineScope.launch { listState.animateScrollToItem(pageIdx) }
                            }
                            .testTag("story_page_tab_${pageIdx + 1}"),
                        shape = RoundedCornerShape(14.dp),
                        color = if (isSelected) GoldPrimary else cardBg,
                        border = BorderStroke(1.dp, if (isSelected) GoldPrimary else palette.border)
                    ) {
                        Box(
                            modifier = Modifier
                                .defaultMinSize(minHeight = 48.dp)
                                .padding(horizontal = 14.dp, vertical = 8.dp),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (isSelected) Color(0xFF0A211C) else readingTextColor,
                                fontWeight = if (isSelected) FontWeight.Bold else FontWeight.SemiBold
                            )
                        }
                    }
                }
            }

            // Continuous Vertical Book Reader (Scroll downward naturally; page chips/buttons also jump directly)
            LazyColumn(
                state = listState,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .testTag("story_vertical_reader"),
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
                verticalArrangement = Arrangement.spacedBy(14.dp)
            ) {
                items(chapters.size, key = { "chapter_${story.storyId}_$it" }) { pageIndex ->
                    val chapter = chapters[pageIndex]
                    val continuityText = chapter.continuity(lang)
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {

                        // Page 1 displays Title & Short Intro Card at the top
                        if (pageIndex == 0) {
                            NoorCard(
                                containerColor = cardBg,
                                borderColor = palette.gold.copy(alpha = 0.45f)
                            ) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Surface(
                                        shape = RoundedCornerShape(8.dp),
                                        color = palette.goldContainer
                                    ) {
                                        Text(
                                            text = when (lang) {
                                                AppLanguage.BENGALI -> "${story.lengthType.label(lang)} • মোট ${toBanglaDigits(totalPages)} পাতা"
                                                else -> "${story.lengthType.label(lang)} • $totalPages Pages"
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.goldBright,
                                            fontWeight = FontWeight.Bold,
                                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                        )
                                    }
                                    Text(
                                        text = if (lang == AppLanguage.BENGALI) "পৃষ্ঠা ১ / ${toBanglaDigits(totalPages)}" else "Page 1 / $totalPages",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.gold,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = story.title(lang),
                                    style = MaterialTheme.typography.titleLarge,
                                    color = readingTextColor,
                                    fontWeight = FontWeight.Bold
                                )
                                if (lang == AppLanguage.BENGALI) {
                                    Spacer(modifier = Modifier.height(4.dp))
                                    Text(
                                        text = story.titleEn,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = palette.gold
                                    )
                                }
                                Spacer(modifier = Modifier.height(10.dp))
                                HorizontalDivider(color = palette.border)
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "ঘটনার সংক্ষিপ্ত পরিচিতি"
                                        AppLanguage.ENGLISH -> "Introduction"
                                        AppLanguage.ARABIC -> "مقدمة"
                                        else -> "Introduction"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) story.introBn else story.introEn,
                                    fontSize = settings.translationFontSizeSp.sp,
                                    lineHeight = (settings.translationFontSizeSp * 1.6f).sp,
                                    color = readingSubTextColor
                                )
                            }
                        }
                        // Book Page Narrative Card
                        NoorCard(
                            containerColor = cardBg,
                            borderColor = palette.border,
                            modifier = Modifier.testTag("story_page_card_${pageIndex + 1}")
                        ) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = palette.goldContainer
                                ) {
                                    Text(
                                        text = if (lang == AppLanguage.BENGALI) {
                                            "পৃষ্ঠা ${toBanglaDigits(pageIndex + 1)} / ${toBanglaDigits(totalPages)}"
                                        } else {
                                            "Page ${pageIndex + 1} / $totalPages"
                                        },
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.goldBright,
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = chapter.title(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.gold,
                                fontWeight = FontWeight.Bold
                            )
                            if (!continuityText.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.gold.copy(alpha = 0.10f),
                                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.25f))
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 10.dp, vertical = 7.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.ArrowDownward,
                                            contentDescription = null,
                                            tint = palette.gold,
                                            modifier = Modifier.size(15.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = continuityText,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = readingSubTextColor,
                                            fontWeight = FontWeight.Medium
                                        )
                                    }
                                }
                            }
                            if (pageIndex == 0) {
                                Spacer(modifier = Modifier.height(8.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.goldContainer
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.Info,
                                            contentDescription = null,
                                            tint = palette.gold,
                                            modifier = Modifier.size(16.dp)
                                        )
                                        Spacer(modifier = Modifier.width(6.dp))
                                        Text(
                                            text = if (lang == AppLanguage.BENGALI) story.narrativeLabelBn else story.narrativeLabelEn,
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.goldBright
                                        )
                                    }
                                }
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = chapter.content(lang),
                                fontSize = settings.translationFontSizeSp.sp,
                                lineHeight = (settings.translationFontSizeSp * 1.72f).sp,
                                color = readingTextColor
                            )
                            Spacer(modifier = Modifier.height(14.dp))
                            HorizontalDivider(color = palette.border)
                            Spacer(modifier = Modifier.height(10.dp))
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.ArrowDownward,
                                    contentDescription = null,
                                    tint = palette.gold,
                                    modifier = Modifier.size(15.dp)
                                )
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (pageIndex < chapters.lastIndex) {
                                        when (lang) {
                                            AppLanguage.BENGALI -> "নিচে স্ক্রল করে পরবর্তী পাতা পড়ুন ↓"
                                            AppLanguage.ENGLISH -> "Scroll down to continue to the next page ↓"
                                            AppLanguage.ARABIC -> "مرر للأسفل لمتابعة الصفحة التالية ↓"
                                            else -> "Scroll down to continue to the next page ↓"
                                        }
                                    } else {
                                        when (lang) {
                                            AppLanguage.BENGALI -> "নিচে স্ক্রল করে মূল বাণী, তথ্যসূত্র ও শিক্ষা দেখুন ↓"
                                            AppLanguage.ENGLISH -> "Scroll down for Original Text, Sources & Lessons ↓"
                                            AppLanguage.ARABIC -> "مرر للأسفل لعرض النص الأصلي والمصادر والدروس ↓"
                                            else -> "Scroll down for Original Text, Sources & Lessons ↓"
                                        }
                                    },
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Medium
                                )
                            }
                        }
                    }
                }

                // FINAL SECTION: Original Arabic Text, Full Source Verification, Lessons & Story Navigation
                item(key = "story_references_${story.storyId}") {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        verticalArrangement = Arrangement.spacedBy(14.dp)
                    ) {
                        Surface(
                            shape = RoundedCornerShape(14.dp),
                            color = cardBg,
                            border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.4f))
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 10.dp),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "মূল বাণী, তথ্যসূত্র ও শিক্ষণীয় বিষয়"
                                        AppLanguage.ENGLISH -> "Original Text, Sources & Lessons"
                                        AppLanguage.ARABIC -> "النص الأصلي والمصادر والدروس"
                                        else -> "Original Text, Sources & Lessons"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = StatusSuccess,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) {
                                        "পৃষ্ঠা ${toBanglaDigits(totalPages)} / ${toBanglaDigits(totalPages)}"
                                    } else {
                                        "Page $totalPages / $totalPages"
                                    },
                                    style = MaterialTheme.typography.labelMedium,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }

                        if (!story.arabicOriginalText.isNullOrBlank()) {
                            NoorCard(
                                containerColor = parchmentCardBg,
                                borderColor = palette.gold.copy(alpha = 0.65f),
                                modifier = Modifier.testTag("story_arabic_card")
                            ) {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> if (!story.quranSurah.isNullOrBlank()) "মূল আরবি কুরআনের আয়াত ও অনুবাদ" else "মূল আরবি হাদিস ও অনুবাদ"
                                        AppLanguage.ENGLISH -> if (!story.quranSurah.isNullOrBlank()) "Original Quranic Verse & Translation" else "Original Arabic Hadith & Translation"
                                        AppLanguage.ARABIC -> "النص الأصلي من الكتاب أو السنة"
                                        else -> if (!story.quranSurah.isNullOrBlank()) "Original Quranic Verse & Translation" else "Original Arabic Hadith & Translation"
                                    },
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(12.dp))
                                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                                    Text(
                                        text = story.arabicOriginalText,
                                        fontFamily = AmiriFontFamily,
                                        fontSize = settings.arabicFontSizeSp.sp,
                                        lineHeight = (settings.arabicFontSizeSp * 1.65f).sp,
                                        color = parchmentTextColor,
                                        textAlign = TextAlign.Start,
                                        modifier = Modifier.fillMaxWidth()
                                    )
                                }
                                val trans = if (lang == AppLanguage.BENGALI) story.translationBn else story.translationEn
                                if (!trans.isNullOrBlank()) {
                                    Spacer(modifier = Modifier.height(12.dp))
                                    HorizontalDivider(color = palette.gold.copy(alpha = 0.3f))
                                    Spacer(modifier = Modifier.height(10.dp))
                                    Text(
                                        text = trans,
                                        fontSize = settings.translationFontSizeSp.sp,
                                        lineHeight = (settings.translationFontSizeSp * 1.6f).sp,
                                        color = parchmentTextColor
                                    )
                                }
                            }
                        }

                        NoorCard(
                            containerColor = cardBg,
                            borderColor = StatusSuccess.copy(alpha = 0.45f),
                            modifier = Modifier.testTag("story_verification_card")
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.VerifiedUser,
                                    contentDescription = null,
                                    tint = StatusSuccess,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "উৎস ও প্রামাণ্যতা যাচাইকরণ (Source Verification)"
                                        AppLanguage.ENGLISH -> "Source & Authenticity Details"
                                        AppLanguage.ARABIC -> "التوثيق والمصادر"
                                        else -> "Source & Authenticity Details"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = StatusSuccess,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))

                            SourceMetaRow(
                                label = when (lang) {
                                    AppLanguage.BENGALI -> "যাচাইকরণ স্ট্যাটাস"
                                    AppLanguage.ENGLISH -> "Verification Status"
                                    AppLanguage.ARABIC -> "الحالة"
                                    else -> "Verification Status"
                                },
                                value = story.verificationStatus.label(lang),
                                valueColor = StatusSuccess,
                                subTextColor = readingSubTextColor
                            )
                            SourceMetaRow(
                                label = when (lang) {
                                    AppLanguage.BENGALI -> "গ্রন্থের নাম"
                                    AppLanguage.ENGLISH -> "Reference Book"
                                    AppLanguage.ARABIC -> "الكتاب"
                                    else -> "Reference Book"
                                },
                                value = story.referenceBook,
                                valueColor = readingTextColor,
                                subTextColor = readingSubTextColor
                            )
                            if (!story.narratorName.isNullOrBlank()) {
                                SourceMetaRow(
                                    label = when (lang) {
                                        AppLanguage.BENGALI -> "হাদিসের বর্ণনাকারী"
                                        AppLanguage.ENGLISH -> "Narrator"
                                        AppLanguage.ARABIC -> "الراوي"
                                        else -> "Narrator"
                                    },
                                    value = story.narratorName,
                                    valueColor = readingTextColor,
                                    subTextColor = readingSubTextColor
                                )
                            }
                            if (!story.hadithNumber.isNullOrBlank()) {
                                SourceMetaRow(
                                    label = when (lang) {
                                        AppLanguage.BENGALI -> "হাদিস নম্বর"
                                        AppLanguage.ENGLISH -> "Hadith Number"
                                        AppLanguage.ARABIC -> "رقم الحديث"
                                        else -> "Hadith Number"
                                    },
                                    value = story.hadithNumber,
                                    valueColor = palette.goldBright,
                                    subTextColor = readingSubTextColor
                                )
                            }
                            SourceMetaRow(
                                label = when (lang) {
                                    AppLanguage.BENGALI -> "উৎস ও হাদিসের মান"
                                    AppLanguage.ENGLISH -> "Authenticity Grade"
                                    AppLanguage.ARABIC -> "الدرجة"
                                    else -> "Authenticity Grade"
                                },
                                value = story.hadithAuthenticity,
                                valueColor = StatusSuccess,
                                subTextColor = readingSubTextColor
                            )
                            if (!story.quranSurah.isNullOrBlank()) {
                                val ayahRef = story.quranAyahReference
                                val surahText = if (!ayahRef.isNullOrBlank() && !story.quranSurah.contains(ayahRef)) {
                                    "${story.quranSurah} ($ayahRef)"
                                } else {
                                    story.quranSurah
                                }
                                SourceMetaRow(
                                    label = when (lang) {
                                        AppLanguage.BENGALI -> "কুরআনের সূরা ও আয়াত"
                                        AppLanguage.ENGLISH -> "Quran Surah & Ayah"
                                        AppLanguage.ARABIC -> "السورة والآية"
                                        else -> "Quran Surah & Ayah"
                                    },
                                    value = surahText,
                                    valueColor = palette.goldBright,
                                    subTextColor = readingSubTextColor
                                )
                            }
                            SourceMetaRow(
                                label = when (lang) {
                                    AppLanguage.BENGALI -> "মূল রেফারেন্স"
                                    AppLanguage.ENGLISH -> "Primary Reference"
                                    AppLanguage.ARABIC -> "المرجع"
                                    else -> "Primary Reference"
                                },
                                value = story.sourceReference,
                                valueColor = readingTextColor,
                                subTextColor = readingSubTextColor
                            )
                        }

                        val lessons = if (lang == AppLanguage.BENGALI) story.lessonsBn else story.lessonsEn
                        NoorCard(
                            containerColor = cardBg,
                            borderColor = palette.gold.copy(alpha = 0.45f)
                        ) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(
                                    imageVector = Icons.Default.Lightbulb,
                                    contentDescription = null,
                                    tint = palette.gold,
                                    modifier = Modifier.size(20.dp)
                                )
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "ঘটনার শিক্ষণীয় বিষয় (Lessons)"
                                        AppLanguage.ENGLISH -> "Key Islamic Lessons"
                                        AppLanguage.ARABIC -> "الدروس والعبر المستفادة"
                                        else -> "Key Islamic Lessons"
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(10.dp))
                            lessons.forEachIndexed { idx, lesson ->
                                Row(
                                    modifier = Modifier.padding(vertical = 4.dp),
                                    verticalAlignment = Alignment.Top
                                ) {
                                    Text(
                                        text = if (lang == AppLanguage.BENGALI) "${toBanglaDigits(idx + 1)}।" else "${idx + 1}.",
                                        fontSize = settings.translationFontSizeSp.sp,
                                        color = palette.gold,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = lesson,
                                        fontSize = settings.translationFontSizeSp.sp,
                                        lineHeight = (settings.translationFontSizeSp * 1.55f).sp,
                                        color = readingTextColor
                                    )
                                }
                            }
                        }

                        OutlinedButton(
                            onClick = { onMarkRead(story.storyId) },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("story_mark_read_btn"),
                            shape = RoundedCornerShape(14.dp),
                            border = BorderStroke(1.dp, if (isRead) StatusSuccess else palette.gold)
                        ) {
                            Icon(
                                imageVector = Icons.Default.CheckCircle,
                                contentDescription = null,
                                tint = if (isRead) StatusSuccess else palette.gold,
                                modifier = Modifier.size(18.dp)
                            )
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> if (isRead) "পড়া সম্পন্ন হয়েছে ✓" else "পড়া সম্পন্ন হিসেবে চিহ্নিত করুন"
                                    AppLanguage.ENGLISH -> if (isRead) "Completed Reading ✓" else "Mark Story as Read"
                                    AppLanguage.ARABIC -> if (isRead) "مكتمل القراءة ✓" else "تحديد كمقروء"
                                    else -> if (isRead) "Completed Reading ✓" else "Mark Story as Read"
                                },
                                color = if (isRead) StatusSuccess else palette.gold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(12.dp))
                    }
                }
            }
        }
    }
}

@Composable
private fun SourceMetaRow(
    label: String,
    value: String,
    valueColor: Color,
    subTextColor: Color
) {
    Column(modifier = Modifier.padding(vertical = 4.dp)) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelSmall,
            color = subTextColor
        )
        Text(
            text = value,
            style = MaterialTheme.typography.bodyMedium,
            color = valueColor,
            fontWeight = FontWeight.SemiBold
        )
    }
}
