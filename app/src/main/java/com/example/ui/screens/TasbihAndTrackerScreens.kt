package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.RadioButtonUnchecked
import androidx.compose.material.icons.filled.Refresh
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.hapticfeedback.HapticFeedbackType
import androidx.compose.ui.platform.LocalHapticFeedback
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.TasbihProgressEntity
import com.example.data.local.WorshipDayEntity
import com.example.data.preferences.UserSettings
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

@Composable
fun DigitalTasbihScreen(
    settings: UserSettings,
    tasbihList: List<TasbihProgressEntity>,
    onBack: () -> Unit,
    onIncrement: (TasbihProgressEntity) -> Unit,
    onReset: (TasbihProgressEntity) -> Unit,
    onUpdateTarget: (TasbihProgressEntity, Int) -> Unit,
    onAddCustom: (String, String, Int) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val haptic = LocalHapticFeedback.current

    var selectedPresetId by remember { mutableStateOf("subhanallah") }
    val activeItem = remember(tasbihList, selectedPresetId) {
        tasbihList.firstOrNull { it.presetId == selectedPresetId } ?: tasbihList.firstOrNull()
    }
    var showAddDialog by remember { mutableStateOf(false) }

    if (showAddDialog) {
        var customAr by remember { mutableStateOf("") }
        var customName by remember { mutableStateOf("") }
        var customTarget by remember { mutableStateOf("33") }
        AlertDialog(
            onDismissRequest = { showAddDialog = false },
            title = { Text("Add Custom Dhikr") },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = customName,
                        onValueChange = { customName = it },
                        label = { Text("Title / Transliteration") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = customAr,
                        onValueChange = { customAr = it },
                        label = { Text("Arabic (optional)") },
                        singleLine = true
                    )
                    OutlinedTextField(
                        value = customTarget,
                        onValueChange = { customTarget = it.filter { ch -> ch.isDigit() } },
                        label = { Text("Daily Target") },
                        singleLine = true
                    )
                }
            },
            confirmButton = {
                Button(onClick = {
                    if (customName.isNotBlank() || customAr.isNotBlank()) {
                        onAddCustom(customAr, customName, customTarget.toIntOrNull() ?: 33)
                        showAddDialog = false
                    }
                }) {
                    Text("Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.digitalTasbih.get(lang),
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "স্পর্শ করে যিকির গণনা করুন"
                AppLanguage.ENGLISH -> "Tap counter with haptic feedback & saved progress"
                AppLanguage.ARABIC -> "اضغط للعد مع حفظ التقدم"
                else -> "Tap counter with haptic feedback & saved progress"
            },
            onBack = onBack,
            trailingAction = {
                IconButton(
                    onClick = { showAddDialog = true },
                    modifier = Modifier.testTag("tasbih_add_custom")
                ) {
                    Icon(Icons.Default.Add, contentDescription = "Add Custom Dhikr", tint = palette.gold)
                }
            }
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(tasbihList, key = { it.presetId }) { item ->
                val selected = item.presetId == activeItem?.presetId
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(16.dp))
                        .clickable { selectedPresetId = item.presetId },
                    shape = RoundedCornerShape(16.dp),
                    color = if (selected) palette.gold else palette.card,
                    border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                ) {
                    Column(modifier = Modifier.padding(horizontal = 14.dp, vertical = 10.dp)) {
                        Text(
                            text = item.titleSub,
                            style = MaterialTheme.typography.labelLarge,
                            color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "${item.currentCount}/${item.targetCount}",
                            style = MaterialTheme.typography.labelSmall,
                            color = if (selected) Color(0xFF133A31) else palette.textSecondary
                        )
                    }
                }
            }
        }

        if (activeItem != null) {
            Column(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .padding(20.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.SpaceBetween
            ) {
                NoorCard {
                    Text(
                        text = activeItem.titleAr,
                        fontFamily = AmiriFontFamily,
                        fontSize = 30.sp,
                        color = palette.goldBright,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = activeItem.titleSub,
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Lifetime: ${activeItem.lifetimeCount}",
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.textSecondary,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.fillMaxWidth()
                    )
                }

                val progress = (activeItem.currentCount.toFloat() / activeItem.targetCount.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
                Box(
                    modifier = Modifier
                        .size(230.dp)
                        .clip(CircleShape)
                        .background(palette.card)
                        .border(2.dp, palette.gold.copy(alpha = 0.45f), CircleShape)
                        .clickable {
                            haptic.performHapticFeedback(HapticFeedbackType.LongPress)
                            onIncrement(activeItem)
                        }
                        .testTag("tasbih_tap_button"),
                    contentAlignment = Alignment.Center
                ) {
                    CircularProgressIndicator(
                        progress = { progress },
                        modifier = Modifier.size(204.dp),
                        color = palette.gold,
                        trackColor = palette.border,
                        strokeWidth = 10.dp
                    )
                    Column(horizontalAlignment = Alignment.CenterHorizontally) {
                        Text(
                            text = "${activeItem.currentCount}",
                            style = MaterialTheme.typography.displayLarge,
                            fontSize = 54.sp,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        Text(
                            text = "/ ${activeItem.targetCount}",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.textSecondary
                        )
                    }
                }

                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    OutlinedButton(
                        onClick = { onReset(activeItem) },
                        modifier = Modifier.weight(1f).height(48.dp).testTag("tasbih_reset_btn"),
                        shape = RoundedCornerShape(14.dp)
                    ) {
                        Icon(Icons.Default.Refresh, contentDescription = null, tint = palette.gold)
                        Spacer(modifier = Modifier.width(6.dp))
                        Text("Reset", color = palette.gold)
                    }
                    Surface(
                        modifier = Modifier.weight(1.4f),
                        shape = RoundedCornerShape(14.dp),
                        color = palette.card,
                        border = BorderStroke(1.dp, palette.border)
                    ) {
                        Row(
                            modifier = Modifier.padding(horizontal = 8.dp),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            IconButton(
                                onClick = { onUpdateTarget(activeItem, (activeItem.targetCount - 10).coerceAtLeast(10)) }
                            ) {
                                Icon(Icons.Default.Remove, contentDescription = "Decrease Target", tint = palette.gold)
                            }
                            Text(
                                text = "Target: ${activeItem.targetCount}",
                                style = MaterialTheme.typography.labelLarge,
                                color = palette.textPrimary
                            )
                            IconButton(
                                onClick = { onUpdateTarget(activeItem, activeItem.targetCount + 10) }
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Increase Target", tint = palette.gold)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun RamadanTrackerScreen(
    settings: UserSettings,
    todayWorship: WorshipDayEntity,
    allWorshipDays: List<WorshipDayEntity>,
    onBack: () -> Unit,
    onUpdateToday: ((WorshipDayEntity) -> WorshipDayEntity) -> Unit,
    onToggleFastingForDate: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val percent = todayWorship.completionPercent()

    val worshipMap = remember(allWorshipDays) { allWorshipDays.associateBy { it.dateKey } }

    val last7Days = remember(worshipMap) {
        val keyFmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val dayFmt = SimpleDateFormat("EEE", Locale.ENGLISH)
        val cal = Calendar.getInstance()
        (6 downTo 0).map { daysAgo ->
            val c = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, -daysAgo) }
            val key = keyFmt.format(c.time)
            val entity = worshipMap[key] ?: WorshipDayEntity(dateKey = key)
            Triple(dayFmt.format(c.time), entity, key)
        }
    }

    val weeklySalah = remember(last7Days) { last7Days.sumOf { it.second.salahCount() } }
    val weeklyPages = remember(last7Days) { last7Days.sumOf { it.second.quranPagesRead } }
    val weeklyIstighfar = remember(last7Days) { last7Days.sumOf { it.second.istighfarCount } }
    val weeklyDurood = remember(last7Days) { last7Days.sumOf { it.second.duroodCount } }

    val recent30Dates = remember {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        (0 until 30).map { offset ->
            val c = (cal.clone() as Calendar).apply { add(Calendar.DAY_OF_MONTH, -offset) }
            (offset + 1) to fmt.format(c.time)
        }.reversed()
    }
    val fastedDateSet = remember(allWorshipDays) {
        allWorshipDays.filter { it.fasted }.map { it.dateKey }.toSet()
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = if (lang == AppLanguage.BENGALI) "দৈনিক আমল ট্র্যাকার" else NoorStrings.worshipTracker.get(lang),
            subtitle = NoorStrings.dailyWorshipProgress.get(lang),
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Overall Gauge Card
            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold.copy(alpha = 0.55f)) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(contentAlignment = Alignment.Center) {
                            CircularProgressIndicator(
                                progress = { percent / 100f },
                                modifier = Modifier.size(92.dp),
                                color = palette.gold,
                                trackColor = palette.border,
                                strokeWidth = 9.dp
                            )
                            Column(horizontalAlignment = Alignment.CenterHorizontally) {
                                Text(
                                    text = "$percent%",
                                    style = MaterialTheme.typography.titleLarge,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) "আজকের আমল" else "Today",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary
                                )
                            }
                        }
                        Spacer(modifier = Modifier.width(18.dp))
                        Column(modifier = Modifier.weight(1f), verticalArrangement = Arrangement.spacedBy(4.dp)) {
                            TrackerSummaryLine(NoorStrings.dailySalah.get(lang), "${todayWorship.salahCount()} / 5", todayWorship.salahCount() == 5)
                            TrackerSummaryLine(NoorStrings.quranGoal.get(lang), "${todayWorship.quranPagesRead} / ${settings.quranDailyPageGoal}", todayWorship.quranPagesRead >= settings.quranDailyPageGoal)
                            TrackerSummaryLine(if (lang == AppLanguage.BENGALI) "ইস্তিগফার" else "Istighfar", "${todayWorship.istighfarCount} / 100", todayWorship.istighfarCount >= 100)
                            TrackerSummaryLine(if (lang == AppLanguage.BENGALI) "দরুদ পাঠ" else "Durood", "${todayWorship.duroodCount} / 100", todayWorship.duroodCount >= 100)
                        }
                    }
                }
            }

            // Weekly Amal Statistics Card
            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "সাপ্তাহিক আমলের পরিসংখ্যান (৭ দিন)" else "Weekly Amal Statistics (7 Days)",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(104.dp),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.Bottom
                    ) {
                        last7Days.forEach { (dayLabel, entity, _) ->
                            val pct = entity.completionPercent()
                            Column(
                                modifier = Modifier.weight(1f),
                                horizontalAlignment = Alignment.CenterHorizontally,
                                verticalArrangement = Arrangement.Bottom
                            ) {
                                Text(
                                    text = "$pct%",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.gold,
                                    fontSize = 10.sp
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Box(
                                    modifier = Modifier
                                        .width(18.dp)
                                        .height(58.dp)
                                        .clip(RoundedCornerShape(6.dp))
                                        .background(palette.surface)
                                        .border(1.dp, palette.border, RoundedCornerShape(6.dp)),
                                    contentAlignment = Alignment.BottomCenter
                                ) {
                                    Box(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .height((58f * (pct.coerceAtLeast(4) / 100f)).dp)
                                            .background(palette.gold)
                                    )
                                }
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = dayLabel,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary,
                                    fontSize = 10.sp
                                )
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        WeeklyStatPill(Modifier.weight(1f), if (lang == AppLanguage.BENGALI) "নামাজ" else "Salah", "$weeklySalah/35")
                        WeeklyStatPill(Modifier.weight(1f), if (lang == AppLanguage.BENGALI) "কুরআন" else "Pages", "$weeklyPages")
                        WeeklyStatPill(Modifier.weight(1f), if (lang == AppLanguage.BENGALI) "ইস্তিগফার" else "Istighfar", "$weeklyIstighfar")
                        WeeklyStatPill(Modifier.weight(1f), if (lang == AppLanguage.BENGALI) "দরুদ" else "Durood", "$weeklyDurood")
                    }
                }
            }

            // Daily Prayers Tracker + Nafl
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.dailySalah.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val prayers = listOf(
                        Triple(NoorStrings.fajr.get(lang), todayWorship.fajrDone) { w: WorshipDayEntity -> w.copy(fajrDone = !w.fajrDone) },
                        Triple(NoorStrings.dhuhr.get(lang), todayWorship.dhuhrDone) { w: WorshipDayEntity -> w.copy(dhuhrDone = !w.dhuhrDone) },
                        Triple(NoorStrings.asr.get(lang), todayWorship.asrDone) { w: WorshipDayEntity -> w.copy(asrDone = !w.asrDone) },
                        Triple(NoorStrings.maghrib.get(lang), todayWorship.maghribDone) { w: WorshipDayEntity -> w.copy(maghribDone = !w.maghribDone) },
                        Triple(NoorStrings.isha.get(lang), todayWorship.ishaDone) { w: WorshipDayEntity -> w.copy(ishaDone = !w.ishaDone) },
                        Triple(if (lang == AppLanguage.BENGALI) "নফল নামাজ (তাহাজ্জুদ / চাশত / আওয়াবীন)" else "Nafl Salah (Tahajjud / Duha)", todayWorship.naflSalahDone) { w: WorshipDayEntity -> w.copy(naflSalahDone = !w.naflSalahDone) },
                        Triple(if (lang == AppLanguage.BENGALI) "তারাবীহ / কিয়ামুল লাইল" else "Taraweeh / Qiyam", todayWorship.taraweehDone) { w: WorshipDayEntity -> w.copy(taraweehDone = !w.taraweehDone) }
                    )
                    prayers.forEach { (label, checked, updater) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onUpdateToday(updater) }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { onUpdateToday(updater) },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = palette.gold,
                                    checkmarkColor = Color(0xFF0A211C)
                                )
                            )
                            Text(
                                text = label,
                                style = MaterialTheme.typography.bodyLarge,
                                color = palette.textPrimary
                            )
                        }
                    }
                }
            }

            // Istighfar & Durood Counters
            item {
                AmalDhikrCounterCard(
                    title = if (lang == AppLanguage.BENGALI) "দৈনিক ইস্তিগফার (আস্তাগফিরুল্লাহ)" else "Daily Istighfar",
                    subtitle = if (lang == AppLanguage.BENGALI) "দৈনিক লক্ষ্য: ১০০ বার" else "Daily Goal: 100x",
                    count = todayWorship.istighfarCount,
                    target = 100,
                    onAdd = { delta ->
                        onUpdateToday { it.copy(istighfarCount = (it.istighfarCount + delta).coerceAtLeast(0)) }
                    },
                    onReset = {
                        onUpdateToday { it.copy(istighfarCount = 0) }
                    }
                )
            }

            item {
                AmalDhikrCounterCard(
                    title = if (lang == AppLanguage.BENGALI) "দৈনিক দরুদ পাঠ (সাল্লাল্লাহু আলাইহি ওয়া সাল্লাম)" else "Daily Durood / Salawat",
                    subtitle = if (lang == AppLanguage.BENGALI) "দৈনিক লক্ষ্য: ১০০ বার" else "Daily Goal: 100x",
                    count = todayWorship.duroodCount,
                    target = 100,
                    onAdd = { delta ->
                        onUpdateToday { it.copy(duroodCount = (it.duroodCount + delta).coerceAtLeast(0)) }
                    },
                    onReset = {
                        onUpdateToday { it.copy(duroodCount = 0) }
                    }
                )
            }

            // Quran Reading Progress
            item {
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = NoorStrings.quranGoal.get(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${todayWorship.quranPagesRead} / ${settings.quranDailyPageGoal} ${if (lang == AppLanguage.BENGALI) "পৃষ্ঠা আজ" else "pages today"}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    onUpdateToday { it.copy(quranPagesRead = (it.quranPagesRead - 1).coerceAtLeast(0)) }
                                }
                            ) {
                                Icon(Icons.Default.Remove, contentDescription = "Decrease Pages", tint = palette.gold)
                            }
                            Text(
                                text = "${todayWorship.quranPagesRead}",
                                style = MaterialTheme.typography.titleLarge,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 6.dp)
                            )
                            IconButton(
                                onClick = {
                                    onUpdateToday { it.copy(quranPagesRead = it.quranPagesRead + 1) }
                                },
                                modifier = Modifier.testTag("tracker_add_quran_page")
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Increase Pages", tint = palette.gold)
                            }
                        }
                    }
                }
            }

            // Daily Worship Checklist
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.worshipChecklist.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    val itemsList = listOf(
                        Triple(if (lang == AppLanguage.BENGALI) "আজকের রোজা (সিয়াম)" else "Today's Fast (Roza)", todayWorship.fasted) { w: WorshipDayEntity -> w.copy(fasted = !w.fasted) },
                        Triple(if (lang == AppLanguage.BENGALI) "সকালের মাসনুন যিকির" else "Morning Azkar", todayWorship.morningAzkarDone) { w: WorshipDayEntity -> w.copy(morningAzkarDone = !w.morningAzkarDone) },
                        Triple(if (lang == AppLanguage.BENGALI) "সন্ধ্যার মাসনুন যিকির" else "Evening Azkar", todayWorship.eveningAzkarDone) { w: WorshipDayEntity -> w.copy(eveningAzkarDone = !w.eveningAzkarDone) },
                        Triple(if (lang == AppLanguage.BENGALI) "দান-সদকা" else "Sadaqah / Charity", todayWorship.charityDone) { w: WorshipDayEntity -> w.copy(charityDone = !w.charityDone) },
                        Triple(if (lang == AppLanguage.BENGALI) "ব্যক্তিগত দোয়া ও মুনাজাত" else "Personal Dua", todayWorship.duaDone) { w: WorshipDayEntity -> w.copy(duaDone = !w.duaDone) }
                    )
                    itemsList.forEach { (label, checked, updater) ->
                        Row(
                            modifier = Modifier
                                .fillMaxWidth()
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { onUpdateToday(updater) }
                                .padding(vertical = 4.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Checkbox(
                                checked = checked,
                                onCheckedChange = { onUpdateToday(updater) },
                                colors = CheckboxDefaults.colors(
                                    checkedColor = palette.gold,
                                    checkmarkColor = Color(0xFF0A211C)
                                )
                            )
                            Text(text = label, style = MaterialTheme.typography.bodyLarge, color = palette.textPrimary)
                        }
                    }
                }
            }

            // Recent History List
            if (allWorshipDays.isNotEmpty()) {
                item {
                    NoorCard {
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "সাম্প্রতিক আমলের ইতিহাস" else "Daily Amal History",
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                        Spacer(modifier = Modifier.height(10.dp))
                        Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                            allWorshipDays.take(10).forEach { day ->
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = palette.surface,
                                    border = BorderStroke(1.dp, palette.border)
                                ) {
                                    Row(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .padding(horizontal = 12.dp, vertical = 8.dp),
                                        horizontalArrangement = Arrangement.SpaceBetween,
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Column {
                                            Text(
                                                text = day.dateKey,
                                                style = MaterialTheme.typography.labelLarge,
                                                color = palette.textPrimary,
                                                fontWeight = FontWeight.SemiBold
                                            )
                                            Text(
                                                text = if (lang == AppLanguage.BENGALI)
                                                    "নামাজ ${day.salahCount()}/৫ • কুরআন ${day.quranPagesRead} পৃ. • ইস্তিগফার ${day.istighfarCount} • দরুদ ${day.duroodCount}"
                                                else
                                                    "Salah ${day.salahCount()}/5 • Quran ${day.quranPagesRead}p • Istighfar ${day.istighfarCount} • Durood ${day.duroodCount}",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.textSecondary
                                            )
                                        }
                                        Text(
                                            text = "${day.completionPercent()}%",
                                            style = MaterialTheme.typography.titleSmall,
                                            color = palette.goldBright,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            // 30-Day Fasting Grid
            item {
                NoorCard {
                    Text(
                        text = NoorStrings.fastingTracker.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                        recent30Dates.chunked(6).forEach { week ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                week.forEach { (dayIdx, dateKey) ->
                                    val done = dateKey in fastedDateSet
                                    Box(
                                        modifier = Modifier
                                            .weight(1f)
                                            .height(48.dp)
                                            .clip(RoundedCornerShape(12.dp))
                                            .background(if (done) palette.gold else palette.surface)
                                            .border(1.dp, if (done) palette.gold else palette.border, RoundedCornerShape(12.dp))
                                            .clickable { onToggleFastingForDate(dateKey) },
                                        contentAlignment = Alignment.Center
                                    ) {
                                        if (done) {
                                            Icon(Icons.Default.Check, contentDescription = "Fasted", tint = Color(0xFF0A211C), modifier = Modifier.size(18.dp))
                                        } else {
                                            Text(
                                                text = "$dayIdx",
                                                style = MaterialTheme.typography.labelMedium,
                                                color = palette.textSecondary
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun WeeklyStatPill(modifier: Modifier, label: String, value: String) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(12.dp),
        color = palette.surface,
        border = BorderStroke(1.dp, palette.border)
    ) {
        Column(
            modifier = Modifier.padding(vertical = 8.dp, horizontal = 4.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = value,
                style = MaterialTheme.typography.titleSmall,
                color = palette.goldBright,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = label,
                style = MaterialTheme.typography.labelSmall,
                color = palette.textSecondary,
                maxLines = 1
            )
        }
    }
}

@Composable
private fun AmalDhikrCounterCard(
    title: String,
    subtitle: String,
    count: Int,
    target: Int,
    onAdd: (Int) -> Unit,
    onReset: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val progress = (count.toFloat() / target.coerceAtLeast(1).toFloat()).coerceIn(0f, 1f)
    NoorCard {
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceBetween,
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.labelSmall,
                    color = palette.textSecondary
                )
            }
            Text(
                text = "$count / $target",
                style = MaterialTheme.typography.titleMedium,
                color = palette.goldBright,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(8.dp))
        LinearProgressIndicator(
            progress = { progress },
            modifier = Modifier
                .fillMaxWidth()
                .height(6.dp)
                .clip(RoundedCornerShape(4.dp)),
            color = palette.gold,
            trackColor = palette.border
        )
        Spacer(modifier = Modifier.height(10.dp))
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            listOf(1, 10, 33).forEach { step ->
                Surface(
                    modifier = Modifier
                        .weight(1f)
                        .clip(RoundedCornerShape(10.dp))
                        .clickable { onAdd(step) },
                    shape = RoundedCornerShape(10.dp),
                    color = palette.goldContainer,
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.5f))
                ) {
                    Text(
                        text = "+$step",
                        style = MaterialTheme.typography.labelLarge,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold,
                        textAlign = TextAlign.Center,
                        modifier = Modifier.padding(vertical = 10.dp)
                    )
                }
            }
            Surface(
                modifier = Modifier
                    .weight(0.9f)
                    .clip(RoundedCornerShape(10.dp))
                    .clickable(onClick = onReset),
                shape = RoundedCornerShape(10.dp),
                color = palette.surface,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Text(
                    text = "Reset",
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.textSecondary,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(vertical = 10.dp)
                )
            }
        }
    }
}

@Composable
private fun TrackerSummaryLine(label: String, value: String, done: Boolean) {
    val palette = LocalNoorPalette.current
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween
    ) {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Icon(
                imageVector = if (done) Icons.Default.CheckCircle else Icons.Default.RadioButtonUnchecked,
                contentDescription = null,
                tint = if (done) StatusSuccess else palette.textSecondary,
                modifier = Modifier.size(16.dp)
            )
            Spacer(modifier = Modifier.width(6.dp))
            Text(text = label, style = MaterialTheme.typography.bodySmall, color = palette.textPrimary)
        }
        Text(text = value, style = MaterialTheme.typography.labelMedium, color = palette.gold, fontWeight = FontWeight.Bold)
    }
}
