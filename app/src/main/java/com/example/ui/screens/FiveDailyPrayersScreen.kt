package com.example.ui.screens

import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.data.preferences.UserSettings
import com.example.data.verified.PrayerGuideCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

@Composable
fun FiveDailyPrayersScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    onOpenPrayerDetail: (String) -> Unit,
    onToggleBookmark: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("five_daily_prayers_screen")
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "পাঁচ ওয়াক্ত নামাজ"
                AppLanguage.ENGLISH -> "Five Daily Prayers"
                AppLanguage.ARABIC -> "الصلوات الخمس المفروضة"
                else -> "Five Daily Prayers"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "প্রতিদিনের পাঁচ ওয়াক্ত নামাজের সম্পূর্ণ নিয়ম।"
                AppLanguage.ENGLISH -> "Select any of the five daily prayers to learn step by step."
                AppLanguage.ARABIC -> "اختر الصلاة لتعلم أحكامها وخطواتها."
                else -> "Select any of the five daily prayers to learn step by step."
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            itemsIndexed(PrayerGuideCatalog.fiveDailyPrayers, key = { _, p -> p.id }) { index, prayer ->
                val doneCount = settings.prayerCompletedSteps[prayer.id]?.size ?: 0
                val totalSteps = prayer.steps.size
                val isComplete = totalSteps > 0 && doneCount >= totalSteps
                val isBookmarked = prayer.id in settings.bookmarkedPrayers

                NoorCard(
                    onClick = { onOpenPrayerDetail(prayer.id) },
                    modifier = Modifier.testTag("five_daily_item_${prayer.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(46.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(palette.goldContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${index + 1}",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = prayer.title.get(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(2.dp))
                            Text(
                                text = prayer.totalRakatsAndType.get(lang),
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.gold,
                                fontWeight = FontWeight.SemiBold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = if (isComplete) StatusSuccess.copy(alpha = 0.16f) else palette.surface
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        if (isComplete) {
                                            Icon(Icons.Default.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(12.dp))
                                            Spacer(modifier = Modifier.width(4.dp))
                                        }
                                        Text(
                                            text = if (isComplete) {
                                                when (lang) {
                                                    AppLanguage.BENGALI -> "সম্পন্ন ✓"
                                                    AppLanguage.ENGLISH -> "Completed ✓"
                                                    AppLanguage.ARABIC -> "مكتمل ✓"
                                                    else -> "Completed ✓"
                                                }
                                            } else {
                                                "$doneCount/$totalSteps " + when (lang) {
                                                    AppLanguage.BENGALI -> "ধাপ"
                                                    AppLanguage.ENGLISH -> "Steps"
                                                    AppLanguage.ARABIC -> "خطوات"
                                                    else -> "Steps"
                                                }
                                            },
                                            style = MaterialTheme.typography.labelSmall,
                                            color = if (isComplete) StatusSuccess else palette.textSecondary
                                        )
                                    }
                                }
                            }
                        }
                        IconButton(
                            onClick = { onToggleBookmark(prayer.id) },
                            modifier = Modifier.testTag("bookmark_prayer_${prayer.id}")
                        ) {
                            Icon(
                                imageVector = if (isBookmarked) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                contentDescription = "Bookmark",
                                tint = palette.gold
                            )
                        }
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = null,
                            tint = palette.gold
                        )
                    }
                }
            }
        }
    }
}
