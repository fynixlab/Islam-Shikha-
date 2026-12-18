package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Verified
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
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.data.preferences.UserSettings
import com.example.data.verified.StoryCategoryId
import com.example.data.verified.StoryLengthType
import com.example.data.verified.StoryLibraryCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

@Composable
fun StoryCategoryScreen(
    categoryCode: String,
    settings: UserSettings,
    onBack: () -> Unit,
    onOpenStory: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val category = remember(categoryCode) { StoryCategoryId.fromCode(categoryCode) }
    var searchQuery by remember { mutableStateOf("") }
    var selectedLengthFilter by remember { mutableStateOf<StoryLengthType?>(null) }

    val allVerifiedInCategory = remember(category) {
        StoryLibraryCatalog.verifiedStoriesForCategory(category)
    }

    val displayedStories = remember(allVerifiedInCategory, searchQuery, selectedLengthFilter) {
        val q = searchQuery.trim()
        allVerifiedInCategory.filter { story ->
            val matchesLength = selectedLengthFilter == null || story.lengthType == selectedLengthFilter
            val matchesQuery = q.isEmpty() ||
                story.titleBn.contains(q, ignoreCase = true) ||
                story.titleEn.contains(q, ignoreCase = true) ||
                story.descriptionBn.contains(q, ignoreCase = true) ||
                story.descriptionEn.contains(q, ignoreCase = true)
            matchesLength && matchesQuery
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("story_category_screen")
    ) {
        NoorSubScreenHeader(
            title = category.title(lang),
            subtitle = if (lang == AppLanguage.BENGALI) category.titleEn else category.titleBn,
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Category Overview & Authenticity Policy Note
            item {
                NoorCard(
                    containerColor = palette.elevatedCard,
                    borderColor = palette.gold.copy(alpha = 0.4f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = categoryIconFor(category),
                            contentDescription = null,
                            tint = palette.gold,
                            modifier = Modifier.size(24.dp)
                        )
                        Spacer(modifier = Modifier.width(10.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = category.subtitle(lang),
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.SemiBold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = StatusSuccess.copy(alpha = 0.14f),
                        border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.3f))
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.Verified,
                                contentDescription = null,
                                tint = StatusSuccess,
                                modifier = Modifier.size(16.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "মোট ${toBanglaDigits(allVerifiedInCategory.size)}টি যাচাইকৃত ঘটনা — অযাচাইকৃত কোনো গল্প যোগ করা হয়নি।"
                                    AppLanguage.ENGLISH -> "${allVerifiedInCategory.size} Verified Accounts — Unverified stories are strictly omitted."
                                    AppLanguage.ARABIC -> "${allVerifiedInCategory.size} قصص موثقة من المصادر الصحيحة"
                                    else -> "${allVerifiedInCategory.size} Verified Accounts — Unverified stories are strictly omitted."
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusSuccess,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Category Search Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("category_story_search"),
                    singleLine = true,
                    placeholder = {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "এই ক্যাটাগরিতে খুঁজুন..."
                                AppLanguage.ENGLISH -> "Search in this category..."
                                AppLanguage.ARABIC -> "ابحث في هذا القسم..."
                                else -> "Search in this category..."
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = palette.gold) },
                    trailingIcon = {
                        if (searchQuery.isNotEmpty()) {
                            IconButton(onClick = { searchQuery = "" }) {
                                Icon(Icons.Default.Close, contentDescription = "Clear", tint = palette.textSecondary)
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

            // Story Length Filter Pills (All / Short / Medium / Long & Detailed)
            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    item {
                        StoryFilterChip(
                            label = when (lang) {
                                AppLanguage.BENGALI -> "সব (${toBanglaDigits(allVerifiedInCategory.size)})"
                                AppLanguage.ENGLISH -> "All (${allVerifiedInCategory.size})"
                                AppLanguage.ARABIC -> "الكل (${allVerifiedInCategory.size})"
                                else -> "All (${allVerifiedInCategory.size})"
                            },
                            selected = selectedLengthFilter == null,
                            onClick = { selectedLengthFilter = null },
                            tag = "category_length_all"
                        )
                    }
                    items(StoryLengthType.entries) { lengthType ->
                        val count = allVerifiedInCategory.count { it.lengthType == lengthType }
                        if (count > 0) {
                            StoryFilterChip(
                                label = when (lang) {
                                    AppLanguage.BENGALI -> "${lengthType.label(lang)} (${toBanglaDigits(count)})"
                                    else -> "${lengthType.label(lang)} ($count)"
                                },
                                selected = selectedLengthFilter == lengthType,
                                onClick = {
                                    selectedLengthFilter = if (selectedLengthFilter == lengthType) null else lengthType
                                },
                                tag = "category_length_${lengthType.code}"
                            )
                        }
                    }
                }
            }

            if (displayedStories.isEmpty()) {
                item {
                    NoorCard(modifier = Modifier.testTag("category_empty_state")) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "কোনো যাচাইকৃত গল্প পাওয়া যায়নি।"
                                AppLanguage.ENGLISH -> "No verified stories found."
                                AppLanguage.ARABIC -> "لا توجد قصص موثقة مطابقة."
                                else -> "No verified stories found."
                            },
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textSecondary,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
            } else {
                items(displayedStories, key = { it.storyId }) { story ->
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
