package com.example.ui.screens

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.OfflinePin
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.WaterDrop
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.model.AsrMethod
import com.example.data.preferences.UserSettings
import com.example.data.verified.PrayerCategoryId
import com.example.data.verified.PrayerCategorySummary
import com.example.data.verified.PrayerCommonDuas
import com.example.data.verified.PrayerGuideCatalog
import com.example.data.verified.WuduCatalog
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

private enum class PrayerHomeFilter { ALL, BOOKMARKS, FAV_DUAS }

@Composable
fun PrayerGuideScreen(
    settings: UserSettings,
    onOpenWuduGuide: () -> Unit,
    onOpenFiveDaily: () -> Unit,
    onOpenPrayerDetail: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var searchQuery by remember { mutableStateOf("") }
    var activeFilter by remember { mutableStateOf(PrayerHomeFilter.ALL) }

    val wuduCompletedCount = settings.wuduCompletedSteps.size
    val isWuduComplete = settings.wuduGuideCompleted || wuduCompletedCount >= WuduCatalog.steps.size
    val madhabLabel = if (settings.asrMethod == AsrMethod.HANAFI) {
        when (lang) {
            AppLanguage.BENGALI -> "হানাফি মাজহাব (ডিফল্ট)"
            AppLanguage.ENGLISH -> "Hanafi Madhhab (Default)"
            AppLanguage.ARABIC -> "المذهب الحنفي"
            else -> "Hanafi Madhhab (Default)"
        }
    } else {
        when (lang) {
            AppLanguage.BENGALI -> "শাফেয়ি মাজহাব"
            AppLanguage.ENGLISH -> "Shafi'i Madhhab"
            AppLanguage.ARABIC -> "المذهب الشافعي"
            else -> "Shafi'i Madhhab"
        }
    }

    val filteredCategories = remember(searchQuery) {
        if (searchQuery.isBlank()) {
            PrayerGuideCatalog.categories
        } else {
            PrayerGuideCatalog.categories.filter { cat ->
                cat.title.bn.contains(searchQuery, ignoreCase = true) ||
                    cat.title.en.contains(searchQuery, ignoreCase = true) ||
                    cat.title.ar.contains(searchQuery, ignoreCase = true) ||
                    cat.subtitle.bn.contains(searchQuery, ignoreCase = true) ||
                    cat.subtitle.en.contains(searchQuery, ignoreCase = true)
            }
        }
    }

    val searchMatchingFiveDaily = remember(searchQuery) {
        if (searchQuery.isBlank()) emptyList()
        else PrayerGuideCatalog.fiveDailyPrayers.filter { p ->
            p.title.bn.contains(searchQuery, ignoreCase = true) ||
                p.title.en.contains(searchQuery, ignoreCase = true) ||
                p.title.ar.contains(searchQuery, ignoreCase = true)
        }
    }

    val showWuduInSearch = remember(searchQuery) {
        searchQuery.isBlank() ||
            "অজু".contains(searchQuery, ignoreCase = true) ||
            "wudu".contains(searchQuery, ignoreCase = true) ||
            "وضوء".contains(searchQuery, ignoreCase = true)
    }

    val bookmarkedPrayers = remember(settings.bookmarkedPrayers, searchQuery) {
        PrayerGuideCatalog.allPrayers().filter { p ->
            p.id in settings.bookmarkedPrayers &&
                (searchQuery.isBlank() || p.title.get(lang).contains(searchQuery, ignoreCase = true))
        }
    }

    val allDuasPool = remember {
        val fromSteps = PrayerGuideCatalog.allPrayers().flatMap { it.steps }.flatMap { it.duas }
        val common = listOf(
            PrayerCommonDuas.takbir,
            PrayerCommonDuas.sana,
            PrayerCommonDuas.fatihah,
            PrayerCommonDuas.rukuTasbih,
            PrayerCommonDuas.sujudTasbih,
            PrayerCommonDuas.tashahhud,
            PrayerCommonDuas.duroodIbrahim,
            PrayerCommonDuas.duaMasurah
        )
        (common + fromSteps).distinctBy { it.id }
    }
    val favouriteDuas = remember(settings.favouritePrayerDuas, allDuasPool) {
        allDuasPool.filter { it.id in settings.favouritePrayerDuas }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("all_prayer_guide_home")
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.allPrayerGuide.get(lang),
            subtitle = NoorStrings.allPrayerGuideSubtitle.get(lang)
        )

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            // Search Prayer Bar
            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("prayer_guide_search_input"),
                    singleLine = true,
                    placeholder = {
                        Text(
                            when (lang) {
                                AppLanguage.BENGALI -> "নামাজ বা অজু খুঁজুন (যেমন: ফজর, ঈদ, বিতর)..."
                                AppLanguage.ENGLISH -> "Search prayers or Wudu (e.g. Fajr, Eid, Witr)..."
                                AppLanguage.ARABIC -> "ابحث عن الصلاة أو الوضوء..."
                                else -> "Search prayers or Wudu (e.g. Fajr, Eid, Witr)..."
                            }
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

            // Madhhab & Offline Status Chips + Filter Row
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = palette.goldContainer,
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                    ) {
                        Text(
                            text = madhabLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp)
                        )
                    }
                    Surface(
                        shape = RoundedCornerShape(12.dp),
                        color = StatusSuccess.copy(alpha = 0.16f)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 10.dp, vertical = 6.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.OfflinePin, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "অফলাইন উপলব্ধ"
                                    AppLanguage.ENGLISH -> "Offline Ready"
                                    AppLanguage.ARABIC -> "متاح بدون إنترنت"
                                    else -> "Offline Ready"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusSuccess,
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            item {
                LazyRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    val chips = listOf(
                        PrayerHomeFilter.ALL to when (lang) {
                            AppLanguage.BENGALI -> "সকল ক্যাটাগরি"
                            AppLanguage.ENGLISH -> "All Guides"
                            AppLanguage.ARABIC -> "جميع الأدلة"
                            else -> "All Guides"
                        },
                        PrayerHomeFilter.BOOKMARKS to when (lang) {
                            AppLanguage.BENGALI -> "বুকমার্ক (${settings.bookmarkedPrayers.size})"
                            AppLanguage.ENGLISH -> "Bookmarks (${settings.bookmarkedPrayers.size})"
                            AppLanguage.ARABIC -> "المحفوظات (${settings.bookmarkedPrayers.size})"
                            else -> "Bookmarks (${settings.bookmarkedPrayers.size})"
                        },
                        PrayerHomeFilter.FAV_DUAS to when (lang) {
                            AppLanguage.BENGALI -> "প্রিয় দোয়া (${settings.favouritePrayerDuas.size})"
                            AppLanguage.ENGLISH -> "Favourite Duas (${settings.favouritePrayerDuas.size})"
                            AppLanguage.ARABIC -> "الأدعية المفضلة (${settings.favouritePrayerDuas.size})"
                            else -> "Favourite Duas (${settings.favouritePrayerDuas.size})"
                        }
                    )
                    items(chips) { (mode, label) ->
                        val selected = activeFilter == mode
                        Surface(
                            modifier = Modifier
                                .clip(RoundedCornerShape(18.dp))
                                .clickable { activeFilter = mode }
                                .testTag("prayer_filter_${mode.name.lowercase()}"),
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
            }

            when (activeFilter) {
                PrayerHomeFilter.BOOKMARKS -> {
                    if (bookmarkedPrayers.isEmpty()) {
                        item {
                            NoorCard {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "এখনো কোনো নামাজ বুকমার্ক করা হয়নি। যেকোনো নামাজের পেজ থেকে বুকমার্ক আইকনে চাপ দিন।"
                                        AppLanguage.ENGLISH -> "No prayers bookmarked yet. Tap the bookmark button inside any prayer guide."
                                        AppLanguage.ARABIC -> "لا توجد صلوات محفوظة بعد."
                                        else -> "No prayers bookmarked yet. Tap the bookmark button inside any prayer guide."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textSecondary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                                )
                            }
                        }
                    } else {
                        items(bookmarkedPrayers, key = { it.id }) { prayer ->
                            NoorCard(onClick = { onOpenPrayerDetail(prayer.id) }) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Icon(Icons.Default.Bookmark, contentDescription = null, tint = palette.gold)
                                    Spacer(modifier = Modifier.width(12.dp))
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(prayer.title.get(lang), style = MaterialTheme.typography.titleMedium, color = palette.textPrimary, fontWeight = FontWeight.Bold)
                                        Text(prayer.totalRakatsAndType.get(lang), style = MaterialTheme.typography.bodySmall, color = palette.gold)
                                    }
                                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = palette.gold)
                                }
                            }
                        }
                    }
                }

                PrayerHomeFilter.FAV_DUAS -> {
                    if (favouriteDuas.isEmpty()) {
                        item {
                            NoorCard {
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "এখনো কোনো দোয়া প্রিয় তালিকায় যুক্ত করা হয়নি। নামাজের ভেতরের দোয়ার হার্ট আইকনে চাপ দিন।"
                                        AppLanguage.ENGLISH -> "No favourite duas saved yet. Tap the heart icon on any prayer dua."
                                        AppLanguage.ARABIC -> "لا توجد أدعية مفضلة بعد."
                                        else -> "No favourite duas saved yet. Tap the heart icon on any prayer dua."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textSecondary,
                                    textAlign = TextAlign.Center,
                                    modifier = Modifier.fillMaxWidth().padding(12.dp)
                                )
                            }
                        }
                    } else {
                        items(favouriteDuas, key = { it.id }) { dua ->
                            NoorCard(containerColor = palette.parchmentBg, borderColor = palette.gold.copy(alpha = 0.6f)) {
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    Icon(Icons.Default.Favorite, contentDescription = null, tint = Color(0xFFC94A4A), modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(dua.title.get(lang), style = MaterialTheme.typography.titleSmall, color = palette.parchmentText, fontWeight = FontWeight.Bold)
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = dua.arabic,
                                    fontFamily = AmiriFontFamily,
                                    fontSize = 21.sp,
                                    lineHeight = 34.sp,
                                    color = Color(0xFF0E2922),
                                    textAlign = TextAlign.End,
                                    modifier = Modifier.fillMaxWidth()
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) dua.pronunciationBn else dua.pronunciationEn,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF8C6B23)
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(dua.meaning.get(lang), style = MaterialTheme.typography.bodySmall, color = palette.parchmentText)
                            }
                        }
                    }
                }

                PrayerHomeFilter.ALL -> {
                    // Featured Wudu Guide (পবিত্রতা ও অজুর নিয়ম — combined cleanly with Prayer Guide)
                    if (showWuduInSearch) {
                        item {
                            Surface(
                                onClick = onOpenWuduGuide,
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .testTag("prayer_guide_wudu_card"),
                                shape = RoundedCornerShape(22.dp),
                                color = palette.heroTop,
                                border = BorderStroke(1.2.dp, palette.gold.copy(alpha = 0.7f))
                            ) {
                                Column(
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .background(Brush.verticalGradient(listOf(palette.heroTop, palette.heroBottom)))
                                        .padding(16.dp)
                                ) {
                                    Row(
                                        modifier = Modifier.fillMaxWidth(),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            modifier = Modifier
                                                .size(48.dp)
                                                .clip(RoundedCornerShape(14.dp))
                                                .background(Color(0x33D6B66D)),
                                            contentAlignment = Alignment.Center
                                        ) {
                                            Icon(Icons.Default.WaterDrop, contentDescription = null, tint = GoldBright, modifier = Modifier.size(26.dp))
                                        }
                                        Spacer(modifier = Modifier.width(12.dp))
                                        Column(modifier = Modifier.weight(1f)) {
                                            Text(
                                                text = NoorStrings.wuduGuideTitle.get(lang),
                                                style = MaterialTheme.typography.titleMedium,
                                                color = GoldBright,
                                                fontWeight = FontWeight.Bold
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = NoorStrings.wuduGuideSubtitle.get(lang),
                                                style = MaterialTheme.typography.bodySmall,
                                                color = Color(0xFFE6EFE9)
                                            )
                                        }
                                        if (isWuduComplete || wuduCompletedCount > 0) {
                                            Surface(
                                                shape = RoundedCornerShape(10.dp),
                                                color = StatusSuccess.copy(alpha = 0.25f)
                                            ) {
                                                Row(
                                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                                    verticalAlignment = Alignment.CenterVertically
                                                ) {
                                                    Icon(Icons.Default.CheckCircle, contentDescription = null, tint = Color(0xFF9DF0BE), modifier = Modifier.size(13.dp))
                                                    Spacer(modifier = Modifier.width(4.dp))
                                                    Text(
                                                        text = if (isWuduComplete) "✓" else "$wuduCompletedCount/9",
                                                        style = MaterialTheme.typography.labelSmall,
                                                        color = Color(0xFF9DF0BE),
                                                        fontWeight = FontWeight.Bold
                                                    )
                                                }
                                            }
                                            Spacer(modifier = Modifier.width(6.dp))
                                        }
                                        Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = GoldBright)
                                    }
                                }
                            }
                        }
                    }

                    // Direct matches from 5 daily prayers when searching
                    if (searchMatchingFiveDaily.isNotEmpty()) {
                        items(searchMatchingFiveDaily, key = { "search_${it.id}" }) { prayer ->
                            NoorCard(onClick = { onOpenPrayerDetail(prayer.id) }) {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(prayer.title.get(lang), style = MaterialTheme.typography.titleMedium, color = palette.textPrimary, fontWeight = FontWeight.Bold)
                                        Text(prayer.totalRakatsAndType.get(lang), style = MaterialTheme.typography.bodySmall, color = palette.gold)
                                    }
                                    Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = palette.gold)
                                }
                            }
                        }
                    }

                    // 7 Serialized Prayer Categories (01 .. 07)
                    items(filteredCategories, key = { it.id.code }) { category ->
                        PrayerCategoryRowCard(
                            category = category,
                            lang = lang,
                            completedStepCount = if (category.id != PrayerCategoryId.FIVE_DAILY) {
                                settings.prayerCompletedSteps[category.id.code]?.size ?: 0
                            } else 0,
                            totalStepCount = if (category.id != PrayerCategoryId.FIVE_DAILY) {
                                PrayerGuideCatalog.findById(category.id.code)?.steps?.size ?: 0
                            } else 0,
                            onClick = {
                                if (category.id == PrayerCategoryId.FIVE_DAILY) {
                                    onOpenFiveDaily()
                                } else {
                                    onOpenPrayerDetail(category.id.code)
                                }
                            }
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun PrayerCategoryRowCard(
    category: PrayerCategorySummary,
    lang: AppLanguage,
    completedStepCount: Int,
    totalStepCount: Int,
    onClick: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val isCompleted = totalStepCount > 0 && completedStepCount >= totalStepCount

    NoorCard(
        onClick = onClick,
        modifier = Modifier.testTag("prayer_category_${category.id.code}")
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = category.serial,
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = category.title.get(lang),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(2.dp))
                Text(
                    text = category.subtitle.get(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary
                )
                Spacer(modifier = Modifier.height(6.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Surface(
                        shape = RoundedCornerShape(8.dp),
                        color = palette.surface
                    ) {
                        Text(
                            text = category.badge.get(lang),
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold,
                            fontWeight = FontWeight.SemiBold,
                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                        )
                    }
                    if (isCompleted) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = StatusSuccess.copy(alpha = 0.16f)
                        ) {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "সম্পন্ন ✓"
                                    AppLanguage.ENGLISH -> "Completed ✓"
                                    AppLanguage.ARABIC -> "مكتمل ✓"
                                    else -> "Completed ✓"
                                },
                                style = MaterialTheme.typography.labelSmall,
                                color = StatusSuccess,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                    } else if (completedStepCount > 0 && totalStepCount > 0) {
                        Text(
                            text = "$completedStepCount/$totalStepCount",
                            style = MaterialTheme.typography.labelSmall,
                            color = StatusSuccess,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
            }
            Icon(
                imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                contentDescription = null,
                tint = palette.gold
            )
        }
    }
}
