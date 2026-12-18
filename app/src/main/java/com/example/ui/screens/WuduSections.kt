package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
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
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.Gavel
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Stop
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.data.verified.ReligiousMeta
import com.example.data.verified.WuduCatalog
import com.example.ui.components.NoorCard
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusSuccess
import com.example.ui.theme.StatusWarning

@Composable
fun ReligiousMetaFooter(
    meta: ReligiousMeta,
    lang: AppLanguage
) {
    val palette = LocalNoorPalette.current
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(palette.surface)
            .padding(10.dp),
        verticalArrangement = Arrangement.spacedBy(4.dp)
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.MenuBook,
                contentDescription = null,
                tint = palette.gold,
                modifier = Modifier.size(14.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = meta.sourceReference.get(lang),
                style = MaterialTheme.typography.labelSmall,
                color = palette.goldBright,
                fontWeight = FontWeight.SemiBold
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.VerifiedUser,
                contentDescription = null,
                tint = StatusSuccess,
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = meta.verificationStatus.label.get(lang),
                style = MaterialTheme.typography.labelSmall,
                color = palette.textSecondary
            )
        }
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = Icons.Default.Gavel,
                contentDescription = null,
                tint = StatusWarning,
                modifier = Modifier.size(13.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(
                text = meta.reviewStatus.label.get(lang),
                style = MaterialTheme.typography.labelSmall,
                color = palette.textSecondary
            )
        }
    }
}

@Composable
fun WuduPrepSection(lang: AppLanguage) {
    val palette = LocalNoorPalette.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            NoorCard(
                containerColor = palette.goldContainer,
                borderColor = palette.gold.copy(alpha = 0.65f)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.Info,
                        contentDescription = null,
                        tint = palette.goldBright,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = WuduCatalog.scholarAccuracyBanner.get(lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textPrimary
                    )
                }
            }
        }

        items(WuduCatalog.prepTopics, key = { it.id }) { topic ->
            NoorCard {
                Text(
                    text = topic.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = topic.body.get(lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textPrimary
                )
                if (topic.highlightedNote != null) {
                    Spacer(modifier = Modifier.height(10.dp))
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = palette.parchmentBg,
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                    ) {
                        Text(
                            text = topic.highlightedNote.get(lang),
                            style = MaterialTheme.typography.labelLarge,
                            color = palette.parchmentText,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(12.dp)
                        )
                    }
                }
                Spacer(modifier = Modifier.height(12.dp))
                ReligiousMetaFooter(meta = topic.meta, lang = lang)
            }
        }
    }
}

@Composable
fun WuduDuasSection(
    lang: AppLanguage,
    activeAudioId: String?,
    audioStatusMsg: String?,
    onPlayDuaAudio: (id: String, arabicText: String) -> Unit
) {
    val palette = LocalNoorPalette.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            NoorCard(
                containerColor = StatusWarning.copy(alpha = 0.14f),
                borderColor = StatusWarning.copy(alpha = 0.6f)
            ) {
                Row(verticalAlignment = Alignment.Top) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = StatusWarning,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = WuduCatalog.noLimbDuasWarning.get(lang),
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Medium
                    )
                }
            }
        }

        if (audioStatusMsg != null) {
            item {
                Text(
                    text = audioStatusMsg,
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.gold,
                    modifier = Modifier.padding(horizontal = 4.dp)
                )
            }
        }

        items(WuduCatalog.wuduDuas, key = { it.id }) { dua ->
            val isSpeaking = activeAudioId == dua.id
            NoorCard(
                containerColor = palette.parchmentBg,
                borderColor = palette.gold.copy(alpha = 0.65f)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = Color(0xFF133A31)
                ) {
                    Text(
                        text = dua.timingLabel.get(lang),
                        style = MaterialTheme.typography.labelSmall,
                        color = Color(0xFFEBD08C),
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = dua.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.parchmentText,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(10.dp))
                Text(
                    text = dua.arabic,
                    fontFamily = AmiriFontFamily,
                    fontSize = 24.sp,
                    lineHeight = 40.sp,
                    color = Color(0xFF0E2922),
                    textAlign = TextAlign.End,
                    modifier = Modifier.fillMaxWidth()
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "উচ্চারণ: ${dua.pronunciationBn}"
                        AppLanguage.ENGLISH -> "Pronunciation: ${dua.pronunciationEn}"
                        AppLanguage.ARABIC -> dua.arabic
                        else -> "Pronunciation: ${dua.pronunciationEn}"
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = Color(0xFF8C6B23),
                    fontStyle = FontStyle.Italic,
                    fontWeight = FontWeight.Medium
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = dua.meaning.get(lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.parchmentText
                )
                Spacer(modifier = Modifier.height(8.dp))
                Text(
                    text = dua.gradingNote.get(lang),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFF3E5951)
                )
                Spacer(modifier = Modifier.height(10.dp))
                Button(
                    onClick = { onPlayDuaAudio(dua.id, dua.arabic) },
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(48.dp)
                        .testTag("wudu_dua_audio_${dua.id}"),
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
                                AppLanguage.BENGALI -> "আরবি দোয়া শুনুন"
                                AppLanguage.ENGLISH -> "Listen Arabic Dua"
                                AppLanguage.ARABIC -> "استمع إلى الدعاء"
                                else -> "Listen Arabic Dua"
                            }
                        },
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(10.dp))
                ReligiousMetaFooter(meta = dua.meta, lang = lang)
            }
        }
    }
}

private enum class WuduRulingFilter { ALL, FARD, SUNNAH, MADHAB }

@Composable
fun WuduRulingsSection(lang: AppLanguage) {
    val palette = LocalNoorPalette.current
    var filter by remember { mutableStateOf(WuduRulingFilter.ALL) }

    Column(modifier = Modifier.fillMaxSize()) {
        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 10.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            val chips = listOf(
                WuduRulingFilter.ALL to when (lang) {
                    AppLanguage.BENGALI -> "সকল নিয়ম"
                    AppLanguage.ENGLISH -> "All Rules"
                    AppLanguage.ARABIC -> "الكل"
                    else -> "All Rules"
                },
                WuduRulingFilter.FARD to when (lang) {
                    AppLanguage.BENGALI -> "ফরজ (৪টি)"
                    AppLanguage.ENGLISH -> "Fard (4)"
                    AppLanguage.ARABIC -> "الفروض (٤)"
                    else -> "Fard (4)"
                },
                WuduRulingFilter.SUNNAH to when (lang) {
                    AppLanguage.BENGALI -> "সুন্নত ও আদব"
                    AppLanguage.ENGLISH -> "Sunnah & Adab"
                    AppLanguage.ARABIC -> "السنن والآداب"
                    else -> "Sunnah & Adab"
                },
                WuduRulingFilter.MADHAB to when (lang) {
                    AppLanguage.BENGALI -> "হানাফি বনাম শাফেয়ি"
                    AppLanguage.ENGLISH -> "Hanafi vs Shafi'i"
                    AppLanguage.ARABIC -> "الحنفية والشافعية"
                    else -> "Hanafi vs Shafi'i"
                }
            )
            items(chips) { (mode, label) ->
                val selected = filter == mode
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(18.dp))
                        .clickable { filter = mode }
                        .testTag("wudu_ruling_filter_${mode.name.lowercase()}"),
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

        LazyColumn(
            modifier = Modifier.weight(1f),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (filter != WuduRulingFilter.MADHAB) {
                val filteredRulings = WuduCatalog.rulings.filter {
                    when (filter) {
                        WuduRulingFilter.ALL -> true
                        WuduRulingFilter.FARD -> it.isFard
                        WuduRulingFilter.SUNNAH -> !it.isFard
                        WuduRulingFilter.MADHAB -> false
                    }
                }
                items(filteredRulings, key = { it.id }) { item ->
                    NoorCard(
                        borderColor = if (item.isFard) palette.gold else palette.border
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = if (item.isFard) palette.goldContainer else palette.surface
                        ) {
                            Text(
                                text = item.categoryLabel.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = if (item.isFard) palette.goldBright else StatusSuccess,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = item.title.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = item.detail.get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textSecondary
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        ReligiousMetaFooter(meta = item.meta, lang = lang)
                    }
                }
            }

            if (filter == WuduRulingFilter.ALL || filter == WuduRulingFilter.MADHAB) {
                item {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "মাজহাবগত পার্থক্য (হানাফি ও শাফেয়ি)"
                            AppLanguage.ENGLISH -> "Madhab Differences (Hanafi & Shafi'i)"
                            AppLanguage.ARABIC -> "الفروق الفقهية بين الحنفية والشافعية"
                            else -> "Madhab Differences (Hanafi & Shafi'i)"
                        },
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(top = 4.dp)
                    )
                }
                items(WuduCatalog.madhabDifferences) { diff ->
                    NoorCard {
                        Text(
                            text = diff.topic.get(lang),
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.gold,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "হানাফি মাজহাব: ${diff.hanafiView.get(lang)}"
                                AppLanguage.ENGLISH -> "Hanafi: ${diff.hanafiView.get(lang)}"
                                AppLanguage.ARABIC -> "الحنفية: ${diff.hanafiView.get(lang)}"
                                else -> "Hanafi: ${diff.hanafiView.get(lang)}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textPrimary
                        )
                        Spacer(modifier = Modifier.height(6.dp))
                        HorizontalDivider(color = palette.border)
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "শাফেয়ি মাজহাব: ${diff.shafiiView.get(lang)}"
                                AppLanguage.ENGLISH -> "Shafi'i: ${diff.shafiiView.get(lang)}"
                                AppLanguage.ARABIC -> "الشافعية: ${diff.shafiiView.get(lang)}"
                                else -> "Shafi'i: ${diff.shafiiView.get(lang)}"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = diff.sourceNote.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.goldBright
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun WuduMistakesAndBreakersSection(lang: AppLanguage) {
    val palette = LocalNoorPalette.current
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Text(
                text = when (lang) {
                    AppLanguage.BENGALI -> "অজুর সাধারণ ভুল ও সতর্কতা"
                    AppLanguage.ENGLISH -> "Common Wudu Mistakes & Warnings"
                    AppLanguage.ARABIC -> "الأخطاء الشائعة والتنبيهات في الوضوء"
                    else -> "Common Wudu Mistakes & Warnings"
                },
                style = MaterialTheme.typography.titleMedium,
                color = palette.goldBright,
                fontWeight = FontWeight.Bold
            )
        }

        items(WuduCatalog.commonMistakes, key = { it.id }) { mistake ->
            NoorCard(borderColor = StatusWarning.copy(alpha = 0.55f)) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        imageVector = Icons.Default.Warning,
                        contentDescription = null,
                        tint = StatusWarning,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = mistake.title.get(lang),
                        style = MaterialTheme.typography.titleSmall,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                }
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = mistake.detail.get(lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textSecondary
                )
                Spacer(modifier = Modifier.height(10.dp))
                ReligiousMetaFooter(meta = mistake.meta, lang = lang)
            }
        }

        item {
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = when (lang) {
                    AppLanguage.BENGALI -> "অজু ভঙ্গের কারণ (হানাফি ফিকহ অনুযায়ী)"
                    AppLanguage.ENGLISH -> "Nullifiers of Wudu (Hanafi Fiqh)"
                    AppLanguage.ARABIC -> "نواقض الوضوء (وفق الفقه الحنفي)"
                    else -> "Nullifiers of Wudu (Hanafi Fiqh)"
                },
                style = MaterialTheme.typography.titleMedium,
                color = StatusError,
                fontWeight = FontWeight.Bold
            )
        }

        items(WuduCatalog.wuduBreakers, key = { it.id }) { breaker ->
            NoorCard(borderColor = StatusError.copy(alpha = 0.45f)) {
                Text(
                    text = breaker.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = breaker.detail.get(lang),
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.textSecondary
                )
                if (breaker.madhabComparison != null) {
                    Spacer(modifier = Modifier.height(8.dp))
                    Surface(
                        shape = RoundedCornerShape(10.dp),
                        color = palette.goldContainer
                    ) {
                        Row(
                            modifier = Modifier.padding(10.dp),
                            verticalAlignment = Alignment.Top
                        ) {
                            Icon(
                                imageVector = Icons.Default.Bookmark,
                                contentDescription = null,
                                tint = palette.gold,
                                modifier = Modifier.size(15.dp)
                            )
                            Spacer(modifier = Modifier.width(6.dp))
                            Text(
                                text = breaker.madhabComparison.get(lang),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textPrimary
                            )
                        }
                    }
                }
                Spacer(modifier = Modifier.height(10.dp))
                ReligiousMetaFooter(meta = breaker.meta, lang = lang)
            }
        }
    }
}
