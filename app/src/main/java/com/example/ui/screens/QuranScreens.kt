package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.horizontalScroll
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Description
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.QuranHistoryEntity
import com.example.data.model.AyahItem
import com.example.data.model.RevelationType
import com.example.data.preferences.UserSettings
import com.example.data.verified.QuranCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette

private data class QuranQuickLink(
    val titleBn: String,
    val titleEn: String,
    val titleAr: String,
    val surahNumber: Int,
    val ayahNumber: Int = 1,
    val openTafsir: Boolean = false
)

@Composable
fun QuranListScreen(
    settings: UserSettings,
    bookmarks: List<QuranBookmarkEntity>,
    history: List<QuranHistoryEntity>,
    ayahSearchResults: List<AyahItem>,
    isSearchingAyahs: Boolean,
    onSearchAyahs: (String) -> Unit,
    onOpenSurah: (surahNumber: Int, initialAyah: Int, openTafsir: Boolean) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var query by remember { mutableStateOf("") }
    var selectedTab by remember { mutableIntStateOf(0) } // 0=Surah, 1=Para/Juz, 2=Bookmarks, 3=History
    val searchFocusRequester = remember { FocusRequester() }

    LaunchedEffect(query) {
        onSearchAyahs(query)
    }

    val filteredSurahs = remember(query) {
        if (query.isBlank()) QuranCatalog.allSurahs
        else QuranCatalog.allSurahs.filter { s ->
            s.nameEnglish.contains(query, ignoreCase = true) ||
                s.nameBengali.contains(query, ignoreCase = true) ||
                s.nameArabic.contains(query) ||
                s.meaningEnglish.contains(query, ignoreCase = true) ||
                s.meaningBengali.contains(query, ignoreCase = true) ||
                s.number.toString() == query.trim()
        }
    }

    val filteredJuz = remember(query) {
        if (query.isBlank()) QuranCatalog.allJuz
        else QuranCatalog.allJuz.filter { j ->
            j.nameBengali.contains(query, ignoreCase = true) ||
                j.nameEnglish.contains(query, ignoreCase = true) ||
                j.nameArabic.contains(query) ||
                j.number.toString() == query.trim()
        }
    }

    val quickLinks = remember {
        listOf(
            QuranQuickLink("আয়াতুল কুরসী", "Ayatul Kursi", "آية الكرسي", 2, 255, true),
            QuranQuickLink("সূরা ইয়াসীন", "Surah Yasin", "سورة يس", 36, 1, false),
            QuranQuickLink("সূরা আল-কাহফ", "Surah Al-Kahf", "سورة الكهف", 18, 1, false),
            QuranQuickLink("সূরা আল-মুলক", "Surah Al-Mulk", "سورة الملك", 67, 1, false),
            QuranQuickLink("সূরা আর-রহমান", "Surah Ar-Rahman", "سورة الرحمن", 55, 1, false)
        )
    }

    val lastHistory = history.firstOrNull()

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.alQuran.get(lang),
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "১১৪ সূরা • ৩০ পারা • তাফসীর ও তিলাওয়াত"
                AppLanguage.ENGLISH -> "114 Surahs • 30 Juz • Tafsir & Recitation"
                AppLanguage.ARABIC -> "١١٤ سورة • ٣٠ جزءاً • التفسير والتلاوة"
                else -> "114 Surahs • 30 Juz • Tafsir & Recitation"
            }
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // 4 Quick Action Cards (inspired by clean 4-tile grid in Dark Gold palette)
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    QuranTopActionTile(
                        title = when (lang) {
                            AppLanguage.BENGALI -> "তিলাওয়াত"
                            AppLanguage.ENGLISH -> "Recite"
                            AppLanguage.ARABIC -> "تلاوة"
                            else -> "Recite"
                        },
                        icon = Icons.AutoMirrored.Filled.MenuBook,
                        modifier = Modifier.weight(1f).testTag("quran_action_recite"),
                        onClick = {
                            if (lastHistory != null) {
                                onOpenSurah(lastHistory.surahNumber, lastHistory.lastAyah.coerceAtLeast(1), false)
                            } else {
                                onOpenSurah(1, 1, false)
                            }
                        }
                    )
                    QuranTopActionTile(
                        title = when (lang) {
                            AppLanguage.BENGALI -> "তাফসীর"
                            AppLanguage.ENGLISH -> "Tafsir"
                            AppLanguage.ARABIC -> "تفسير"
                            else -> "Tafsir"
                        },
                        icon = Icons.Default.Description,
                        modifier = Modifier.weight(1f).testTag("quran_action_tafsir"),
                        onClick = {
                            val targetSurah = lastHistory?.surahNumber ?: 1
                            val targetAyah = lastHistory?.lastAyah?.coerceAtLeast(1) ?: 1
                            onOpenSurah(targetSurah, targetAyah, true)
                        }
                    )
                    QuranTopActionTile(
                        title = when (lang) {
                            AppLanguage.BENGALI -> "অনুসন্ধান"
                            AppLanguage.ENGLISH -> "Search"
                            AppLanguage.ARABIC -> "بحث"
                            else -> "Search"
                        },
                        icon = Icons.Default.Search,
                        modifier = Modifier.weight(1f).testTag("quran_action_search"),
                        onClick = {
                            runCatching { searchFocusRequester.requestFocus() }
                        }
                    )
                    QuranTopActionTile(
                        title = when (lang) {
                            AppLanguage.BENGALI -> "বুকমার্কস"
                            AppLanguage.ENGLISH -> "Bookmarks"
                            AppLanguage.ARABIC -> "المفضلة"
                            else -> "Bookmarks"
                        },
                        icon = Icons.Default.Bookmark,
                        modifier = Modifier.weight(1f).testTag("quran_action_bookmarks"),
                        onClick = { selectedTab = 2 }
                    )
                }
            }

            // Search Box (supports Surah name/number, Juz, Ayah text, or direct 2:255)
            item {
                OutlinedTextField(
                    value = query,
                    onValueChange = { query = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .focusRequester(searchFocusRequester)
                        .testTag("quran_search_input"),
                    singleLine = true,
                    placeholder = {
                        Text(
                            when (lang) {
                                AppLanguage.BENGALI -> "সূরা, পারা বা আয়াত (যেমন 2:255) খুঁজুন..."
                                AppLanguage.ENGLISH -> "Search Surah, Juz, text, or 2:255..."
                                AppLanguage.ARABIC -> "ابحث عن سورة أو جزء أو آية..."
                                else -> "Search Surah, Juz, text, or 2:255..."
                            },
                            maxLines = 1,
                            overflow = TextOverflow.Ellipsis
                        )
                    },
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = palette.gold) },
                    shape = RoundedCornerShape(16.dp),
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.gold,
                        unfocusedBorderColor = palette.border,
                        focusedContainerColor = palette.card,
                        unfocusedContainerColor = palette.card,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary
                    )
                )
            }

            // Quick Links
            if (query.isBlank()) {
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "কুইক লিংক"
                                AppLanguage.ENGLISH -> "Quick Links"
                                AppLanguage.ARABIC -> "روابط سريعة"
                                else -> "Quick Links"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.gold,
                            fontWeight = FontWeight.Bold
                        )
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .horizontalScroll(rememberScrollState()),
                            horizontalArrangement = Arrangement.spacedBy(8.dp)
                        ) {
                            quickLinks.forEach { link ->
                                val label = when (lang) {
                                    AppLanguage.BENGALI -> link.titleBn
                                    AppLanguage.ENGLISH -> link.titleEn
                                    AppLanguage.ARABIC -> link.titleAr
                                    else -> link.titleEn
                                }
                                Surface(
                                    modifier = Modifier
                                        .defaultMinSize(minHeight = 48.dp)
                                        .clip(RoundedCornerShape(14.dp))
                                        .clickable {
                                            onOpenSurah(link.surahNumber, link.ayahNumber, link.openTafsir)
                                        },
                                    shape = RoundedCornerShape(14.dp),
                                    color = palette.elevatedCard,
                                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                                ) {
                                    Box(
                                        modifier = Modifier.padding(horizontal = 14.dp, vertical = 12.dp),
                                        contentAlignment = Alignment.Center
                                    ) {
                                        Text(
                                            text = label,
                                            style = MaterialTheme.typography.labelLarge,
                                            color = palette.goldBright,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // Resume Last Read Card
            if (lastHistory != null && query.isBlank()) {
                item {
                    val surah = QuranCatalog.getSurah(lastHistory.surahNumber)
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.55f),
                        onClick = {
                            onOpenSurah(surah.number, lastHistory.lastAyah.coerceAtLeast(1), false)
                        }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(
                                imageVector = Icons.Default.History,
                                contentDescription = null,
                                tint = palette.gold
                            )
                            Spacer(modifier = Modifier.width(10.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = NoorStrings.recentlyRead.get(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.gold
                                )
                                Text(
                                    text = "${surah.number}. ${surah.displayTitle(lang)} • ${NoorStrings.ayahsLabel.get(lang)} ${lastHistory.lastAyah}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Text(
                                text = NoorStrings.continueBtn.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Ayah search results (when user searches words or Surah:Ayah like 2:255)
            if (query.trim().length >= 2 && (isSearchingAyahs || ayahSearchResults.isNotEmpty())) {
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "আয়াত অনুসন্ধানের ফলাফল (${ayahSearchResults.size})"
                                AppLanguage.ENGLISH -> "Matching Ayahs (${ayahSearchResults.size})"
                                AppLanguage.ARABIC -> "نتائج الآيات (${ayahSearchResults.size})"
                                else -> "Matching Ayahs (${ayahSearchResults.size})"
                            },
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        if (isSearchingAyahs) {
                            CircularProgressIndicator(modifier = Modifier.size(16.dp), strokeWidth = 2.dp, color = palette.gold)
                        }
                    }
                }
                items(ayahSearchResults, key = { "ayah_hit_${it.surahNumber}_${it.ayahNumber}" }) { hit ->
                    val sInfo = QuranCatalog.getSurah(hit.surahNumber)
                    NoorCard(
                        onClick = { onOpenSurah(hit.surahNumber, hit.ayahNumber, false) }
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Text(
                                text = "${sInfo.displayTitle(lang)} (${hit.surahNumber}:${hit.ayahNumber})",
                                style = MaterialTheme.typography.labelLarge,
                                color = palette.gold,
                                fontWeight = FontWeight.Bold
                            )
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                contentDescription = null,
                                tint = palette.gold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = hit.arabicText,
                            fontFamily = AmiriFontFamily,
                            fontSize = 18.sp,
                            color = palette.textPrimary,
                            textAlign = TextAlign.End,
                            maxLines = 2,
                            overflow = TextOverflow.Ellipsis,
                            modifier = Modifier.fillMaxWidth()
                        )
                        val meaning = if (lang == AppLanguage.ENGLISH) hit.englishTranslation else hit.bengaliTranslation
                        if (meaning.isNotBlank()) {
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = meaning,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary,
                                maxLines = 2,
                                overflow = TextOverflow.Ellipsis
                            )
                        }
                    }
                }
            }

            // 4 Tabs: Surahs | Para (Juz) | Bookmarks | History
            item {
                val tabs = listOf(
                    0 to when (lang) {
                        AppLanguage.BENGALI -> "সূরাসমূহ"
                        AppLanguage.ENGLISH -> "Surahs"
                        AppLanguage.ARABIC -> "السور"
                        else -> "Surahs"
                    },
                    1 to when (lang) {
                        AppLanguage.BENGALI -> "পারা (৩০)"
                        AppLanguage.ENGLISH -> "Juz (30)"
                        AppLanguage.ARABIC -> "الأجزاء"
                        else -> "Juz (30)"
                    },
                    2 to "${NoorStrings.bookmarksTab.get(lang)} (${bookmarks.size})",
                    3 to NoorStrings.historyTab.get(lang)
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    tabs.forEach { (idx, label) ->
                        val active = selectedTab == idx
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .defaultMinSize(minHeight = 48.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .clickable { selectedTab = idx }
                                .testTag("quran_tab_$idx"),
                            shape = RoundedCornerShape(14.dp),
                            color = if (active) palette.gold else palette.card,
                            border = BorderStroke(1.dp, if (active) palette.gold else palette.border)
                        ) {
                            Box(
                                contentAlignment = Alignment.Center,
                                modifier = Modifier.padding(horizontal = 4.dp, vertical = 10.dp)
                            ) {
                                Text(
                                    text = label,
                                    style = MaterialTheme.typography.labelMedium,
                                    color = if (active) Color(0xFF1A1205) else palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    textAlign = TextAlign.Center,
                                    maxLines = 1,
                                    overflow = TextOverflow.Ellipsis
                                )
                            }
                        }
                    }
                }
            }

            when (selectedTab) {
                0 -> {
                    items(filteredSurahs, key = { it.number }) { surah ->
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onOpenSurah(surah.number, 1, false) }
                                .testTag("surah_item_${surah.number}"),
                            shape = RoundedCornerShape(16.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.border)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(palette.goldContainer)
                                        .border(1.dp, palette.gold.copy(alpha = 0.6f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${surah.number}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = palette.gold,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = surah.displayTitle(lang),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    val revLabel = if (surah.revelationType == RevelationType.MAKKI) {
                                        NoorStrings.makki.get(lang)
                                    } else {
                                        NoorStrings.madani.get(lang)
                                    }
                                    Text(
                                        text = "${surah.displayMeaning(lang)} • $revLabel • ${surah.ayahCount} ${NoorStrings.ayahsLabel.get(lang)}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = surah.nameArabic,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 20.sp,
                                    color = palette.goldBright
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = palette.textSecondary
                                )
                            }
                        }
                    }
                }

                1 -> {
                    items(filteredJuz, key = { it.number }) { juz ->
                        val startSurah = QuranCatalog.getSurah(juz.startSurah)
                        val endSurah = QuranCatalog.getSurah(juz.endSurah)
                        Surface(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { onOpenSurah(juz.startSurah, juz.startAyah, false) }
                                .testTag("juz_item_${juz.number}"),
                            shape = RoundedCornerShape(16.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.border)
                        ) {
                            Row(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(horizontal = 14.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Box(
                                    modifier = Modifier
                                        .size(40.dp)
                                        .clip(CircleShape)
                                        .background(palette.goldContainer)
                                        .border(1.dp, palette.gold.copy(alpha = 0.6f), CircleShape),
                                    contentAlignment = Alignment.Center
                                ) {
                                    Text(
                                        text = "${juz.number}",
                                        style = MaterialTheme.typography.labelLarge,
                                        color = palette.gold,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                                Spacer(modifier = Modifier.width(12.dp))
                                Column(modifier = Modifier.weight(1f)) {
                                    val title = when (lang) {
                                        AppLanguage.BENGALI -> "পারা ${juz.number} • ${juz.nameBengali}"
                                        AppLanguage.ENGLISH -> "Juz ${juz.number} • ${juz.nameEnglish}"
                                        AppLanguage.ARABIC -> "الجزء ${juz.number} • ${juz.nameArabic}"
                                        else -> "Juz ${juz.number} • ${juz.nameEnglish}"
                                    }
                                    Text(
                                        text = title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        text = "${startSurah.displayTitle(lang)} ${juz.startSurah}:${juz.startAyah} – ${endSurah.displayTitle(lang)} ${juz.endSurah}:${juz.endAyah}",
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis
                                    )
                                }
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = juz.nameArabic,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 18.sp,
                                    color = palette.goldBright
                                )
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                                    contentDescription = null,
                                    tint = palette.textSecondary
                                )
                            }
                        }
                    }
                }

                2 -> {
                    if (bookmarks.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                    Icon(
                                        imageVector = Icons.Default.BookmarkBorder,
                                        contentDescription = null,
                                        tint = palette.gold,
                                        modifier = Modifier.size(48.dp)
                                    )
                                    Spacer(modifier = Modifier.height(12.dp))
                                    Text(
                                        text = when (lang) {
                                            AppLanguage.BENGALI -> "এখনো কোনো আয়াত বুকমার্ক করা হয়নি।"
                                            AppLanguage.ENGLISH -> "No Quran bookmarks saved yet."
                                            AppLanguage.ARABIC -> "لا توجد آيات محفوظة في المفضلة بعد."
                                            else -> "No Quran bookmarks saved yet."
                                        },
                                        style = MaterialTheme.typography.bodyMedium,
                                        color = palette.textSecondary,
                                        textAlign = TextAlign.Center
                                    )
                                }
                            }
                        }
                    } else {
                        items(bookmarks, key = { it.id }) { bm ->
                            NoorCard(onClick = { onOpenSurah(bm.surahNumber, bm.ayahNumber, false) }) {
                                Text(
                                    text = "${bm.surahName} (${bm.surahNumber}:${bm.ayahNumber})",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = bm.previewText,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 20.sp,
                                    color = palette.textPrimary,
                                    maxLines = 2,
                                    overflow = TextOverflow.Ellipsis,
                                    textAlign = TextAlign.End,
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                }

                else -> {
                    if (history.isEmpty()) {
                        item {
                            Box(
                                modifier = Modifier.fillMaxWidth().padding(24.dp),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "পঠিত সূরার ইতিহাস এখানে দেখা যাবে।"
                                        AppLanguage.ENGLISH -> "Your recently read Surahs will appear here."
                                        AppLanguage.ARABIC -> "سيظهر سجل السور المقروءة هنا."
                                        else -> "Your recently read Surahs will appear here."
                                    },
                                    color = palette.textSecondary
                                )
                            }
                        }
                    } else {
                        items(history, key = { it.surahNumber }) { h ->
                            val surah = QuranCatalog.getSurah(h.surahNumber)
                            NoorCard(onClick = { onOpenSurah(surah.number, h.lastAyah.coerceAtLeast(1), false) }) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column {
                                        Text(
                                            text = "${surah.number}. ${surah.displayTitle(lang)}",
                                            style = MaterialTheme.typography.titleMedium,
                                            color = palette.textPrimary,
                                            fontWeight = FontWeight.Bold
                                        )
                                        Text(
                                            text = "${NoorStrings.ayahsLabel.get(lang)} ${h.lastAyah} / ${surah.ayahCount}",
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.textSecondary
                                        )
                                    }
                                    Text(
                                        text = surah.nameArabic,
                                        fontFamily = AmiriFontFamily,
                                        fontSize = 22.sp,
                                        color = palette.goldBright
                                    )
                                }
                            }
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
private fun QuranTopActionTile(
    title: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = modifier
            .defaultMinSize(minHeight = 76.dp)
            .clip(RoundedCornerShape(16.dp))
            .clickable(onClick = onClick),
        shape = RoundedCornerShape(16.dp),
        color = palette.card,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Box(
                modifier = Modifier
                    .size(36.dp)
                    .clip(RoundedCornerShape(10.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = icon,
                    contentDescription = title,
                    tint = palette.goldBright,
                    modifier = Modifier.size(20.dp)
                )
            }
            Spacer(modifier = Modifier.height(6.dp))
            Text(
                text = title,
                style = MaterialTheme.typography.labelSmall,
                color = palette.textPrimary,
                fontWeight = FontWeight.SemiBold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis,
                textAlign = TextAlign.Center
            )
        }
    }
}
