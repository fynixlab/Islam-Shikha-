package com.example.ui.screens

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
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
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowForward
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccountBalance
import androidx.compose.material.icons.filled.AutoStories
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Diversity1
import androidx.compose.material.icons.filled.Groups
import androidx.compose.material.icons.filled.Lightbulb
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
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
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.preferences.UserSettings
import com.example.data.verified.IslamicStory
import com.example.data.verified.StoryCategoryId
import com.example.data.verified.StoryLengthType
import com.example.data.verified.StoryLibraryCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

internal fun categoryIconFor(cat: StoryCategoryId): ImageVector = when (cat) {
    StoryCategoryId.PROPHETS -> Icons.Default.AutoStories
    StoryCategoryId.SEERAH -> Icons.Default.Mosque
    StoryCategoryId.SAHABA -> Icons.Default.Groups
    StoryCategoryId.SAHABIYAT -> Icons.Default.Diversity1
    StoryCategoryId.HADITH_STORIES -> Icons.AutoMirrored.Filled.MenuBook
    StoryCategoryId.ISLAMIC_HISTORY -> Icons.Default.AccountBalance
    StoryCategoryId.PARADISE_HELL -> Icons.Default.NightsStay
    StoryCategoryId.ISLAMIC_LESSONS -> Icons.Default.Lightbulb
}

internal fun toBanglaDigits(n: Int): String {
    val map = charArrayOf('০', '১', '২', '৩', '৪', '৫', '৬', '৭', '৮', '৯')
    return n.toString().map { ch ->
        if (ch in '0'..'9') map[ch - '0'] else ch
    }.joinToString("")
}

@Composable
fun StoriesHubScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    onOpenCategory: (StoryCategoryId) -> Unit,
    onOpenStory: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var searchQuery by remember { mutableStateOf("") }
    var showBookmarksOnly by remember { mutableStateOf(false) }
    var selectedCategoryFilter by remember { mutableStateOf<StoryCategoryId?>(null) }
    var selectedLengthFilter by remember { mutableStateOf<StoryLengthType?>(null) }

    val searchResults = remember(searchQuery, showBookmarksOnly, selectedCategoryFilter, selectedLengthFilter, settings.bookmarkedStories) {
        if (searchQuery.isBlank() && !showBookmarksOnly && selectedCategoryFilter == null && selectedLengthFilter == null) {
            emptyList()
        } else {
            StoryLibraryCatalog.searchVerifiedStories(
                query = searchQuery,
                categoryFilter = selectedCategoryFilter,
                lengthFilter = selectedLengthFilter,
                bookmarkedIds = if (showBookmarksOnly) settings.bookmarkedStories else null
            )
        }
    }

    val isFiltering = searchQuery.isNotBlank() || showBookmarksOnly || selectedCategoryFilter != null || selectedLengthFilter != null

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("stories_hub_screen")
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.storiesAndHadithTitle.get(lang),
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "ছোট ও বড় বিস্তারিত গল্প • ধারাবাহিক উল্লম্ব পাঠক"
                AppLanguage.ENGLISH -> "Short & Detailed Stories • Continuous Vertical Reader"
                AppLanguage.ARABIC -> "مكتبة القصص الإسلامية والأحاديث الصحيحة"
                else -> "Short & Detailed Stories • Continuous Vertical Reader"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Authenticity Guarantee Banner
            item {
                Surface(
                    shape = RoundedCornerShape(18.dp),
                    color = Color.Transparent,
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                ) {
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .background(
                                Brush.horizontalGradient(
                                    listOf(palette.heroTop, palette.heroBottom)
                                )
                            )
                            .padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(40.dp)
                                .clip(RoundedCornerShape(12.dp))
                                .background(palette.gold.copy(alpha = 0.2f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.VerifiedUser,
                                contentDescription = null,
                                tint = GoldBright,
                                modifier = Modifier.size(22.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "১০০% যাচাইকৃত ইসলামিক কনটেন্ট"
                                    AppLanguage.ENGLISH -> "Verified Authentic Sources Only"
                                    AppLanguage.ARABIC -> "محتوى موثق من القرآن والصحيحين فقط"
                                    else -> "Verified Authentic Sources Only"
                                },
                                style = MaterialTheme.typography.titleSmall,
                                color = GoldBright,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "আল-কুরআন, সহিহ বুখারি ও সহিহ মুসলিম থেকে যাচাইকৃত ছোট, মাঝারি ও বিস্তারিত বড় গল্প।"
                                    AppLanguage.ENGLISH -> "Short, medium, and multi-page detailed accounts sourced from Al-Quran & Sahihain."
                                    AppLanguage.ARABIC -> "من القرآن الكريم والصحيحين دون أي روايات موضوعة."
                                    else -> "Short, medium, and multi-page detailed accounts sourced from Al-Quran & Sahihain."
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = Color(0xFFDCE8DF)
                            )
                        }
                    }
                }
            }

            // Search Input
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("story_search_input"),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "বাংলা বা ইংরেজি নামে গল্প খুঁজুন..."
                                AppLanguage.ENGLISH -> "Search stories in Bengali or English..."
                                AppLanguage.ARABIC -> "ابحث بالعربية أو الإنجليزية..."
                                else -> "Search stories in Bengali or English..."
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = palette.gold) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear search", tint = palette.textSecondary)
                            }
                        }
                    },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.gold,
                        unfocusedBorderColor = palette.border,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary,
                        focusedContainerColor = palette.card,
                        unfocusedContainerColor = palette.card
                    )
                )
            }

            // Filter Pills: All / Length Filters / Bookmarks / Category Quick Filters
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        StoryFilterChip(
                            label = when (lang) {
                                AppLanguage.BENGALI -> "৮টি ক্যাটাগরি"
                                AppLanguage.ENGLISH -> "8 Categories"
                                AppLanguage.ARABIC -> "٨ تصنيفات"
                                else -> "8 Categories"
                            },
                            selected = !showBookmarksOnly && selectedCategoryFilter == null && selectedLengthFilter == null,
                            onClick = {
                                showBookmarksOnly = false
                                selectedCategoryFilter = null
                                selectedLengthFilter = null
                            },
                            tag = "story_filter_all"
                        )
                    }
                    items(StoryLengthType.entries) { lengthType ->
                        StoryFilterChip(
                            label = lengthType.label(lang),
                            selected = selectedLengthFilter == lengthType,
                            onClick = {
                                selectedLengthFilter = if (selectedLengthFilter == lengthType) null else lengthType
                            },
                            tag = "story_length_filter_${lengthType.code}"
                        )
                    }
                    item {
                        StoryFilterChip(
                            label = when (lang) {
                                AppLanguage.BENGALI -> "বুকমার্ক (${toBanglaDigits(settings.bookmarkedStories.size)})"
                                AppLanguage.ENGLISH -> "Bookmarks (${settings.bookmarkedStories.size})"
                                AppLanguage.ARABIC -> "المحفوظات (${settings.bookmarkedStories.size})"
                                else -> "Bookmarks (${settings.bookmarkedStories.size})"
                            },
                            selected = showBookmarksOnly,
                            onClick = {
                                showBookmarksOnly = !showBookmarksOnly
                            },
                            tag = "story_filter_bookmarks"
                        )
                    }
                    items(StoryLibraryCatalog.categories) { cat ->
                        StoryFilterChip(
                            label = if (lang == AppLanguage.BENGALI) cat.titleBn else cat.titleEn,
                            selected = selectedCategoryFilter == cat,
                            onClick = {
                                selectedCategoryFilter = if (selectedCategoryFilter == cat) null else cat
                            },
                            tag = "story_cat_filter_${cat.code}"
                        )
                    }
                }
            }

            if (!isFiltering) {
                // 2-Column Grid Layout of 8 Main Categories
                val rows = StoryLibraryCatalog.categories.chunked(2)
                items(rows) { rowCats ->
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        rowCats.forEach { cat ->
                            val count = StoryLibraryCatalog.verifiedCountForCategory(cat)
                            StoryCategoryGridCard(
                                category = cat,
                                verifiedCount = count,
                                lang = lang,
                                onClick = { onOpenCategory(cat) },
                                modifier = Modifier.weight(1f)
                            )
                        }
                        if (rowCats.size == 1) {
                            Spacer(modifier = Modifier.weight(1f))
                        }
                    }
                }
            } else {
                // Search / Filter Results
                if (searchResults.isEmpty()) {
                    item {
                        NoorCard(modifier = Modifier.testTag("story_empty_state")) {
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 20.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(
                                    imageVector = Icons.Default.AutoStories,
                                    contentDescription = null,
                                    tint = palette.gold,
                                    modifier = Modifier.size(40.dp)
                                )
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> if (showBookmarksOnly) "এখনো কোনো গল্প বুকমার্ক করা হয়নি।" else "আপনার খোঁজা নামের কোনো যাচাইকৃত গল্প পাওয়া যায়নি।"
                                        AppLanguage.ENGLISH -> if (showBookmarksOnly) "No bookmarked stories yet." else "No verified stories match your search."
                                        AppLanguage.ARABIC -> "لم يتم العثور على قصص مطابقة."
                                        else -> if (showBookmarksOnly) "No bookmarked stories yet." else "No verified stories match your search."
                                    },
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                } else {
                    items(searchResults, key = { it.storyId }) { story ->
                        StorySummaryListCard(
                            story = story,
                            lang = lang,
                            isBookmarked = story.storyId in settings.bookmarkedStories,
                            isRead = story.storyId in settings.readStories,
                            onClick = { onOpenStory(story.storyId) }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun StoryCategoryGridCard(
    category: StoryCategoryId,
    verifiedCount: Int,
    lang: AppLanguage,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
) {
    val palette = LocalNoorPalette.current
    val interactionSource = remember { MutableInteractionSource() }
    val pressed by interactionSource.collectIsPressedAsState()
    val scale by animateFloatAsState(
        targetValue = if (pressed) 0.97f else 1f,
        animationSpec = spring(stiffness = 500f),
        label = "category_card_scale"
    )

    Surface(
        modifier = modifier
            .scale(scale)
            .clip(RoundedCornerShape(20.dp))
            .clickable(
                interactionSource = interactionSource,
                indication = androidx.compose.material3.ripple(),
                onClick = onClick
            )
            .testTag("story_category_${category.code}"),
        shape = RoundedCornerShape(20.dp),
        color = palette.card,
        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.35f)),
        tonalElevation = 2.dp
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(14.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Box(
                    modifier = Modifier
                        .size(42.dp)
                        .clip(RoundedCornerShape(12.dp))
                        .background(palette.goldContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = categoryIconFor(category),
                        contentDescription = null,
                        tint = palette.gold,
                        modifier = Modifier.size(22.dp)
                    )
                }
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = StatusSuccess.copy(alpha = 0.16f)
                ) {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "${toBanglaDigits(verifiedCount)}টি গল্প"
                            AppLanguage.ENGLISH -> "$verifiedCount Verified"
                            AppLanguage.ARABIC -> "$verifiedCount قصة"
                            else -> "$verifiedCount Verified"
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = StatusSuccess,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            Text(
                text = if (lang == AppLanguage.ENGLISH) category.titleEn else category.titleBn,
                style = MaterialTheme.typography.titleSmall,
                color = palette.textPrimary,
                fontWeight = FontWeight.Bold,
                minLines = 2,
                maxLines = 2,
                overflow = TextOverflow.Ellipsis
            )
            Spacer(modifier = Modifier.height(4.dp))
            Text(
                text = if (lang == AppLanguage.ENGLISH) category.titleBn else category.titleEn,
                style = MaterialTheme.typography.labelSmall,
                color = palette.gold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
        }
    }
}

@Composable
internal fun StorySummaryListCard(
    story: IslamicStory,
    lang: AppLanguage,
    isBookmarked: Boolean,
    isRead: Boolean,
    onClick: () -> Unit
) {
    val palette = LocalNoorPalette.current
    NoorCard(
        onClick = onClick,
        borderColor = palette.gold.copy(alpha = 0.35f),
        modifier = Modifier.testTag("story_card_${story.storyId}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.Top
        ) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                    Icon(
                        imageVector = categoryIconFor(story.categoryId),
                        contentDescription = null,
                        tint = palette.gold,
                        modifier = Modifier.size(16.dp)
                    )
                    Text(
                        text = if (lang == AppLanguage.BENGALI) {
                            toBanglaDigits(story.storyNumber).padStart(2, '০')
                        } else {
                            story.storyNumber.toString().padStart(2, '0')
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = story.title(lang),
                    style = MaterialTheme.typography.titleSmall,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = story.description(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                    maxLines = 2,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(8.dp))
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    val pageCountText = when (lang) {
                        AppLanguage.BENGALI -> "${story.lengthType.label(lang)} • ${toBanglaDigits(story.totalReaderPages)} পাতা"
                        AppLanguage.ENGLISH -> "${story.lengthType.label(lang)} • ${story.totalReaderPages} pages"
                        AppLanguage.ARABIC -> "${story.lengthType.label(lang)} • ${story.totalReaderPages} صفحات"
                        else -> "${story.lengthType.label(lang)} • ${story.totalReaderPages} pages"
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = palette.goldContainer
                    ) {
                        Text(
                            text = pageCountText,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.SemiBold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = palette.surface,
                        modifier = Modifier.weight(1f, fill = false)
                    ) {
                        Text(
                            text = story.referenceBook,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold,
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (isRead) {
                        Icon(
                            imageVector = Icons.Default.CheckCircle,
                            contentDescription = "Read",
                            tint = StatusSuccess,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                    if (isBookmarked) {
                        Icon(
                            imageVector = Icons.Default.Bookmark,
                            contentDescription = "Bookmarked",
                            tint = palette.gold,
                            modifier = Modifier.size(16.dp)
                        )
                    }
                }
            }
            Spacer(modifier = Modifier.width(6.dp))
            Icon(
                imageVector = Icons.AutoMirrored.Filled.ArrowForward,
                contentDescription = "Read More",
                tint = palette.gold,
                modifier = Modifier
                    .align(Alignment.CenterVertically)
                    .size(20.dp)
            )
        }
    }
}

@Composable
internal fun StoryFilterChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(18.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(18.dp),
        color = if (selected) palette.gold else palette.card,
        border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
    ) {
        Box(
            modifier = Modifier
                .defaultMinSize(minHeight = 48.dp)
                .padding(horizontal = 14.dp, vertical = 10.dp),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = label,
                style = MaterialTheme.typography.labelMedium,
                color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}
