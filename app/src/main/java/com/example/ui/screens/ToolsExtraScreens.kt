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
import androidx.compose.foundation.layout.defaultMinSize
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.Remove
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.MahfelEntryEntity
import com.example.data.local.QazaSalahEntity
import com.example.data.local.UmrahProgressEntity
import com.example.data.preferences.UserSettings
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

@Composable
fun QazaSalahTrackerScreen(
    settings: UserSettings,
    qazaList: List<QazaSalahEntity>,
    onBack: () -> Unit,
    onUpdateQaza: (QazaSalahEntity) -> Unit,
    onAddQazaDays: (Int) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var showBulkDialog by remember { mutableStateOf(false) }
    var customDaysInput by remember { mutableStateOf("7") }

    val orderedKeys = listOf("fajr", "dhuhr", "asr", "maghrib", "isha", "witr")
    val qazaMap = remember(qazaList) { qazaList.associateBy { it.prayerKey } }
    val items = orderedKeys.map { k -> qazaMap[k] ?: QazaSalahEntity(prayerKey = k) }
    val totalPending = items.sumOf { it.pendingCount }
    val totalCompleted = items.sumOf { it.completedCount }

    if (showBulkDialog) {
        AlertDialog(
            onDismissRequest = { showBulkDialog = false },
            containerColor = palette.surface,
            title = {
                Text(
                    text = when (lang) {
                        AppLanguage.BENGALI -> "কাজা দিন যোগ করুন"
                        AppLanguage.ENGLISH -> "Add Qaza Days"
                        AppLanguage.ARABIC -> "إضافة أيام قضاء"
                        else -> "Add Qaza Days"
                    },
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "নির্বাচিত দিনের সংখ্যা ৬টি ওয়াক্তে (ফজর-এশা ও বিতর) যোগ হবে:"
                            AppLanguage.ENGLISH -> "Number of days to add across all 6 Qaza slots (Fajr-Isha & Witr):"
                            AppLanguage.ARABIC -> "عدد الأيام المراد إضافتها لجميع الصلوات:"
                            else -> "Number of days to add across all 6 Qaza slots (Fajr-Isha & Witr):"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        listOf(1, 7, 30).forEach { preset ->
                            OutlinedButton(
                                onClick = { customDaysInput = preset.toString() },
                                modifier = Modifier.weight(1f),
                                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                            ) {
                                Text("+$preset", color = palette.goldBright)
                            }
                        }
                    }
                    OutlinedTextField(
                        value = customDaysInput,
                        onValueChange = { input -> customDaysInput = input.filter { it.isDigit() } },
                        label = { Text(if (lang == AppLanguage.BENGALI) "মোট দিন" else "Total Days") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        val days = customDaysInput.toIntOrNull() ?: 0
                        if (days > 0) onAddQazaDays(days)
                        showBulkDialog = false
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF1A1205))
                ) {
                    Text(if (lang == AppLanguage.BENGALI) "যোগ করুন" else "Add")
                }
            },
            dismissButton = {
                TextButton(onClick = { showBulkDialog = false }) {
                    Text(if (lang == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "কাজা নামাজ ট্র্যাকার"
                AppLanguage.ENGLISH -> "Qaza Salah Tracker"
                AppLanguage.ARABIC -> "متتبع صلوات القضاء"
                else -> "Qaza Salah Tracker"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "বাকি ও আদায়কৃত কাজা সালাতের হিসাব"
                AppLanguage.ENGLISH -> "Track Pending & Completed Qaza Prayers"
                AppLanguage.ARABIC -> "حساب الصلوات الفائتة والمقضية"
                else -> "Track Pending & Completed Qaza Prayers"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "মোট বাকি কাজা"
                                    AppLanguage.ENGLISH -> "Total Pending Qaza"
                                    AppLanguage.ARABIC -> "إجمالي القضاء المتبقي"
                                    else -> "Total Pending Qaza"
                                },
                                style = MaterialTheme.typography.labelLarge,
                                color = palette.gold
                            )
                            Text(
                                text = "$totalPending ${if (lang == AppLanguage.BENGALI) "ওয়াক্ত" else "prayers"}",
                                style = MaterialTheme.typography.headlineMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${if (lang == AppLanguage.BENGALI) "আদায় সম্পন্ন:" else "Completed:"} $totalCompleted",
                                style = MaterialTheme.typography.labelMedium,
                                color = StatusSuccess
                            )
                        }
                        Button(
                            onClick = { showBulkDialog = true },
                            colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF1A1205)),
                            shape = RoundedCornerShape(12.dp)
                        ) {
                            Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "দিন যোগ" else "Add Days",
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "নোট: হানাফি ফিকহ অনুযায়ী ওয়াজিব বিতর নামাজেরও কাজা আদায় করতে হয়; অন্যান্য মাজহাবে ৫ ওয়াক্ত ফরজ।"
                            AppLanguage.ENGLISH -> "Note: Witr Qaza is obligatory in the Hanafi school; other schools track the 5 daily Fard prayers."
                            AppLanguage.ARABIC -> "ملاحظة: قضاء الوتر واجب عند الحنفية، والخمس مفروضة باتفاق."
                            else -> "Note: Witr Qaza is obligatory in the Hanafi school; other schools track the 5 daily Fard prayers."
                        },
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.textSecondary
                    )
                }
            }

            items(items, key = { it.prayerKey }) { item ->
                val label = when (item.prayerKey) {
                    "fajr" -> NoorStrings.fajr.get(lang)
                    "dhuhr" -> NoorStrings.dhuhr.get(lang)
                    "asr" -> NoorStrings.asr.get(lang)
                    "maghrib" -> NoorStrings.maghrib.get(lang)
                    "isha" -> NoorStrings.isha.get(lang)
                    else -> if (lang == AppLanguage.BENGALI) "বিতর (ওয়াজিব)" else "Witr"
                }

                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${if (lang == AppLanguage.BENGALI) "বাকি:" else "Pending:"} ${item.pendingCount}  •  ${if (lang == AppLanguage.BENGALI) "আদায়:" else "Done:"} ${item.completedCount}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.gold
                            )
                        }
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            IconButton(
                                onClick = {
                                    if (item.pendingCount > 0) {
                                        onUpdateQaza(item.copy(pendingCount = item.pendingCount - 1))
                                    }
                                }
                            ) {
                                Icon(Icons.Default.Remove, contentDescription = "Decrease Pending", tint = palette.textSecondary)
                            }
                            Text(
                                text = "${item.pendingCount}",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 4.dp)
                            )
                            IconButton(
                                onClick = {
                                    onUpdateQaza(item.copy(pendingCount = item.pendingCount + 1))
                                }
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Increase Pending", tint = palette.gold)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    OutlinedButton(
                        onClick = {
                            onUpdateQaza(
                                item.copy(
                                    pendingCount = (item.pendingCount - 1).coerceAtLeast(0),
                                    completedCount = item.completedCount + 1
                                )
                            )
                        },
                        modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
                        border = BorderStroke(1.dp, StatusSuccess.copy(alpha = 0.7f)),
                        shape = RoundedCornerShape(12.dp)
                    ) {
                        Icon(Icons.Default.CheckCircle, contentDescription = null, tint = StatusSuccess, modifier = Modifier.size(18.dp))
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(
                            text = if (lang == AppLanguage.BENGALI) "১ ওয়াক্ত কাজা আদায় করেছি" else "Mark 1 Qaza Prayed",
                            color = StatusSuccess,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun MahfelTrackerScreen(
    settings: UserSettings,
    entries: List<MahfelEntryEntity>,
    onBack: () -> Unit,
    onSaveEntry: (MahfelEntryEntity) -> Unit,
    onDeleteEntry: (Long) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    var filterMode by remember { mutableIntStateOf(0) } // 0=All, 1=Upcoming, 2=Attended
    var editingEntry by remember { mutableStateOf<MahfelEntryEntity?>(null) }
    var showForm by remember { mutableStateOf(false) }

    var titleInput by remember { mutableStateOf("") }
    var speakerInput by remember { mutableStateOf("") }
    var locationInput by remember { mutableStateOf("") }
    var dateInput by remember { mutableStateOf("") }
    var notesInput by remember { mutableStateOf("") }

    fun openEditor(entry: MahfelEntryEntity?) {
        editingEntry = entry
        titleInput = entry?.title ?: ""
        speakerInput = entry?.speaker ?: ""
        locationInput = entry?.location ?: ""
        dateInput = entry?.dateText ?: ""
        notesInput = entry?.notes ?: ""
        showForm = true
    }

    if (showForm) {
        AlertDialog(
            onDismissRequest = { showForm = false },
            containerColor = palette.surface,
            title = {
                Text(
                    text = if (editingEntry != null) {
                        if (lang == AppLanguage.BENGALI) "মাহফিল সম্পাদনা" else "Edit Gathering"
                    } else {
                        if (lang == AppLanguage.BENGALI) "নতুন ওয়াজ / তাফসীর মাহফিল" else "Add Islamic Gathering"
                    },
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    OutlinedTextField(
                        value = titleInput,
                        onValueChange = { titleInput = it },
                        label = { Text(if (lang == AppLanguage.BENGALI) "মাহফিল / আলোচনার বিষয়" else "Event Title") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = speakerInput,
                        onValueChange = { speakerInput = it },
                        label = { Text(if (lang == AppLanguage.BENGALI) "আলোচক / ওয়ায়েজ" else "Speaker / Scholar") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = locationInput,
                        onValueChange = { locationInput = it },
                        label = { Text(if (lang == AppLanguage.BENGALI) "স্থান / মসজিদ" else "Venue / Mosque") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = dateInput,
                        onValueChange = { dateInput = it },
                        label = { Text(if (lang == AppLanguage.BENGALI) "তারিখ ও সময়" else "Date & Time") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                    OutlinedTextField(
                        value = notesInput,
                        onValueChange = { notesInput = it },
                        label = { Text(if (lang == AppLanguage.BENGALI) "মূল শিক্ষা / নোট" else "Key Takeaways / Notes") },
                        maxLines = 3,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (titleInput.isNotBlank()) {
                            onSaveEntry(
                                (editingEntry ?: MahfelEntryEntity(title = "", speaker = "", location = "", dateText = "")).copy(
                                    title = titleInput.trim(),
                                    speaker = speakerInput.trim(),
                                    location = locationInput.trim(),
                                    dateText = dateInput.trim(),
                                    notes = notesInput.trim()
                                )
                            )
                            showForm = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF1A1205))
                ) {
                    Text(if (lang == AppLanguage.BENGALI) "সংরক্ষণ" else "Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showForm = false }) {
                    Text(if (lang == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }

    val filtered = remember(entries, filterMode) {
        when (filterMode) {
            1 -> entries.filter { !it.attended }
            2 -> entries.filter { it.attended }
            else -> entries
        }
    }

    Scaffold(
        containerColor = palette.background,
        floatingActionButton = {
            FloatingActionButton(
                onClick = { openEditor(null) },
                containerColor = palette.gold,
                contentColor = Color(0xFF1A1205),
                modifier = Modifier.testTag("add_mahfel_fab")
            ) {
                Icon(Icons.Default.Add, contentDescription = "Add Mahfel")
            }
        }
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .background(palette.background)
        ) {
            NoorSubScreenHeader(
                title = when (lang) {
                    AppLanguage.BENGALI -> "মাহফিল ও তালিম ট্র্যাকার"
                    AppLanguage.ENGLISH -> "Mahfel & Knowledge Tracker"
                    AppLanguage.ARABIC -> "متتبع مجالس العلم"
                    else -> "Mahfel & Knowledge Tracker"
                },
                subtitle = when (lang) {
                    AppLanguage.BENGALI -> "ইসলামিক মাহফিলের সময়সূচি ও শিক্ষণীয় নোট সংরক্ষণ"
                    AppLanguage.ENGLISH -> "Track Islamic Gatherings, Lectures & Study Notes"
                    AppLanguage.ARABIC -> "حفظ مواعيد وفوائد مجالس الذكر والعلم"
                    else -> "Track Islamic Gatherings, Lectures & Study Notes"
                },
                onBack = onBack
            )

            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold.copy(alpha = 0.5f)) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "মজলিসে ইলমের ফজিলত: “যখনই কোনো দল আল্লাহর ঘরে একত্র হয়ে কুরআন পাঠ করে ও আলোচনা করে, তাদের ওপর প্রশান্তি নাজিল হয় এবং রহমত তাদের ঢেকে রাখে।” (সহীহ মুসলিম ২৬৯৯)"
                                AppLanguage.ENGLISH -> "Virtue of Knowledge Gatherings: 'Whenever people gather to recite Allah's Book and study it together, tranquility descends upon them and mercy covers them.' (Sahih Muslim 2699)"
                                AppLanguage.ARABIC -> "ما اجتمع قوم في بيت من بيوت الله يتلون كتاب الله... إلا نزلت عليهم السكينة (صحيح مسلم ٢٦٩٩)"
                                else -> "Virtue of Knowledge Gatherings: 'Whenever people gather to recite Allah's Book and study it together, tranquility descends upon them and mercy covers them.' (Sahih Muslim 2699)"
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                    }
                }

                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        val tabs = listOf(
                            0 to if (lang == AppLanguage.BENGALI) "সব (${entries.size})" else "All (${entries.size})",
                            1 to if (lang == AppLanguage.BENGALI) "আসন্ন" else "Upcoming",
                            2 to if (lang == AppLanguage.BENGALI) "সম্পন্ন" else "Attended"
                        )
                        tabs.forEach { (idx, label) ->
                            val active = filterMode == idx
                            Surface(
                                modifier = Modifier
                                    .weight(1f)
                                    .defaultMinSize(minHeight = 48.dp)
                                    .clip(RoundedCornerShape(12.dp))
                                    .clickable { filterMode = idx },
                                shape = RoundedCornerShape(12.dp),
                                color = if (active) palette.gold else palette.card,
                                border = BorderStroke(1.dp, if (active) palette.gold else palette.border)
                            ) {
                                Box(contentAlignment = Alignment.Center, modifier = Modifier.padding(8.dp)) {
                                    Text(
                                        text = label,
                                        style = MaterialTheme.typography.labelMedium,
                                        color = if (active) Color(0xFF1A1205) else palette.textPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                }
                            }
                        }
                    }
                }

                if (filtered.isEmpty()) {
                    item {
                        NoorCard {
                            Column(
                                modifier = Modifier.fillMaxWidth().padding(vertical = 12.dp),
                                horizontalAlignment = Alignment.CenterHorizontally
                            ) {
                                Icon(Icons.Default.EventNote, contentDescription = null, tint = palette.gold, modifier = Modifier.size(38.dp))
                                Spacer(modifier = Modifier.height(8.dp))
                                Text(
                                    text = when (lang) {
                                        AppLanguage.BENGALI -> "নিচের '+' বাটনে চাপ দিয়ে আসন্ন ওয়াজ, তাফসীর মাহফিল বা সাপ্তাহিক তালিমের সময় ও নোট সংরক্ষণ করুন।"
                                        AppLanguage.ENGLISH -> "Tap '+' below to save upcoming Islamic lectures, study circles, and takeaways."
                                        AppLanguage.ARABIC -> "اضغط على (+) لإضافة موعد أو ملاحظات مجلس علم."
                                        else -> "Tap '+' below to save upcoming Islamic lectures, study circles, and takeaways."
                                    },
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textSecondary,
                                    textAlign = TextAlign.Center
                                )
                            }
                        }
                    }
                } else {
                    items(filtered, key = { it.id }) { entry ->
                        NoorCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Checkbox(
                                    checked = entry.attended,
                                    onCheckedChange = { checked -> onSaveEntry(entry.copy(attended = checked)) },
                                    colors = CheckboxDefaults.colors(checkedColor = palette.gold)
                                )
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = entry.title,
                                        style = MaterialTheme.typography.titleMedium,
                                        color = palette.textPrimary,
                                        fontWeight = FontWeight.Bold
                                    )
                                    val meta = listOf(entry.speaker, entry.location, entry.dateText)
                                        .filter { it.isNotBlank() }
                                        .joinToString(" • ")
                                    if (meta.isNotBlank()) {
                                        Text(
                                            text = meta,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.gold
                                        )
                                    }
                                    if (entry.notes.isNotBlank()) {
                                        Spacer(modifier = Modifier.height(4.dp))
                                        Text(
                                            text = entry.notes,
                                            style = MaterialTheme.typography.bodySmall,
                                            color = palette.textSecondary
                                        )
                                    }
                                }
                                IconButton(onClick = { openEditor(entry) }) {
                                    Icon(Icons.Default.Edit, contentDescription = "Edit", tint = palette.gold)
                                }
                                IconButton(onClick = { onDeleteEntry(entry.id) }) {
                                    Icon(Icons.Default.Delete, contentDescription = "Delete", tint = palette.textSecondary)
                                }
                            }
                        }
                    }
                }
                item { Spacer(modifier = Modifier.height(64.dp)) }
            }
        }
    }
}

@Composable
fun UmrahTrackerScreen(
    settings: UserSettings,
    progress: UmrahProgressEntity,
    onBack: () -> Unit,
    onUpdateProgress: (UmrahProgressEntity) -> Unit,
    onCompleteUmrah: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language

    val stepsDone = listOf(
        progress.ihramStepDone,
        progress.tawafRounds >= 7,
        progress.maqamIbrahimDone,
        progress.zamzamDone,
        progress.saiRounds >= 7,
        progress.halqTaqsirDone
    ).count { it }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "উমরাহ গাইড ও ট্র্যাকার"
                AppLanguage.ENGLISH -> "Umrah Guide & Tracker"
                AppLanguage.ARABIC -> "دليل ومتتبع العمرة"
                else -> "Umrah Guide & Tracker"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "সহিহ সুন্নাহ অনুযায়ী ধাপে ধাপে উমরাহ পালন ও লাইভ কাউন্টার"
                AppLanguage.ENGLISH -> "Step-by-Step Umrah Checklist with Tawaf & Sa'i Counters"
                AppLanguage.ARABIC -> "خطوات العمرة مع عداد الطواف والسعي"
                else -> "Step-by-Step Umrah Checklist with Tawaf & Sa'i Counters"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "উমরাহ অগ্রগতি ($stepsDone/৬ ধাপ)" else "Umrah Progress ($stepsDone/6 Steps)",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = "${if (lang == AppLanguage.BENGALI) "সম্পন্নকৃত উমরাহ:" else "Completed Umrahs:"} ${progress.completedCount}",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.textSecondary
                            )
                        }
                        Icon(Icons.Default.Mosque, contentDescription = null, tint = palette.goldBright, modifier = Modifier.size(32.dp))
                    }
                    Spacer(modifier = Modifier.height(10.dp))
                    LinearProgressIndicator(
                        progress = { stepsDone / 6f },
                        modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
                        color = palette.goldBright,
                        trackColor = palette.surface
                    )
                }
            }

            // Step 1: Ihram & Talbiyah
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = progress.ihramStepDone,
                            onCheckedChange = { onUpdateProgress(progress.copy(ihramStepDone = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = palette.gold)
                        )
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "১. মীকাত থেকে ইহরাম ও নিয়ত" else "1. Ihram at Miqat & Talbiyah",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI)
                                    "গোসল ও পরিচ্ছন্নতা সেরে ইহরামের কাপড় পরিধান করে 'লাব্বাইক আল্লাহুম্মা উমরাহ' নিয়ত করুন এবং তালবিয়াহ পড়ুন:"
                                else "Bathe, wear Ihram garments, make Niyyah ('Labbayk Allahumma Umrah') and recite Talbiyah:",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "لَبَّيْكَ اللَّهُمَّ لَبَّيْكَ، لَبَّيْكَ لَا شَرِيكَ لَكَ لَبَّيْكَ، إِنَّ الْحَمْدَ وَالنِّعْمَةَ لَكَ وَالْمُلْكَ، لَا شَرِيكَ لَكَ",
                        fontFamily = AmiriFontFamily,
                        fontSize = 20.sp,
                        color = palette.goldBright,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }

            // Step 2: Tawaf 7 Rounds Counter
            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "২. কাবা শরীফের তাওয়াফ (${progress.tawafRounds}/৭ চক্কর)" else "2. Tawaf Around Kaaba (${progress.tawafRounds}/7 Rounds)",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI)
                            "হাজরে আসওয়াদ থেকে শুরু করে বাম দিকে কাবা রেখে ৭ বার প্রদক্ষিণ করুন। রুকনে ইয়ামানী ও হাজরে আসওয়াদের মাঝে পড়ুন: 'রাব্বানা আতিনা ফিদ-দুনিয়া হাসানাহ...' (বাকারা ২:২০১)।"
                        else "Start at Hajar al-Aswad with Kaaba on your left for 7 circuits. Between Rukn al-Yamani and Black Stone recite Quran 2:201.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                onUpdateProgress(progress.copy(tawafRounds = (progress.tawafRounds - 1).coerceAtLeast(0)))
                            },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "Decrease Tawaf", tint = palette.gold)
                        }
                        Button(
                            onClick = {
                                if (progress.tawafRounds < 7) {
                                    onUpdateProgress(progress.copy(tawafRounds = progress.tawafRounds + 1))
                                }
                            },
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF1A1205))
                        ) {
                            Text(
                                text = if (progress.tawafRounds >= 7) {
                                    if (lang == AppLanguage.BENGALI) "তাওয়াফ ৭/৭ সম্পন্ন ✓" else "Tawaf Complete 7/7 ✓"
                                } else {
                                    if (lang == AppLanguage.BENGALI) "চক্কর +১ (${progress.tawafRounds}/7)" else "Tap +1 Round (${progress.tawafRounds}/7)"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Step 3 & 4: Maqam Ibrahim & Zamzam
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = progress.maqamIbrahimDone,
                            onCheckedChange = { onUpdateProgress(progress.copy(maqamIbrahimDone = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = palette.gold)
                        )
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "৩. মাকামে ইব্রাহিমে ২ রাকাত সালাত" else "3. Two Raka'at at Maqam Ibrahim",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "১ম রাকাতে সূরা কাফিরুন ও ২য় রাকাতে সূরা ইখলাস পাঠ সুন্নাহ।" else "Sunnah: Recite Surah Al-Kafirun in 1st & Al-Ikhlas in 2nd.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = progress.zamzamDone,
                            onCheckedChange = { onUpdateProgress(progress.copy(zamzamDone = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = palette.gold)
                        )
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "৪. জমজম পানি পান ও দোয়া" else "4. Drink Zamzam Water & Make Dua",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "জমজম যে নিয়তে পান করা হয় তা কবুল হয়—ইবনে মাজাহ।" else "Zamzam is for whatever purpose it is drunk — Ibn Majah.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }

            // Step 5: Sa'i 7 Rounds Counter
            item {
                NoorCard {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "৫. সাফা-মারওয়া সাঈ (${progress.saiRounds}/৭ বার)" else "5. Sa'i: Safa to Marwa (${progress.saiRounds}/7 Laps)",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == AppLanguage.BENGALI)
                            "সাফা থেকে মারওয়া ১, মারওয়া থেকে সাফা ২—এভাবে মারওয়াতে ৭ম চক্কর শেষ হবে।"
                        else "Safa to Marwa counts as 1, Marwa to Safa as 2, finishing lap 7 at Marwa.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        OutlinedButton(
                            onClick = {
                                onUpdateProgress(progress.copy(saiRounds = (progress.saiRounds - 1).coerceAtLeast(0)))
                            },
                            modifier = Modifier.defaultMinSize(minHeight = 48.dp)
                        ) {
                            Icon(Icons.Default.Remove, contentDescription = "Decrease Sa'i", tint = palette.gold)
                        }
                        Button(
                            onClick = {
                                if (progress.saiRounds < 7) {
                                    onUpdateProgress(progress.copy(saiRounds = progress.saiRounds + 1))
                                }
                            },
                            modifier = Modifier.weight(1f).defaultMinSize(minHeight = 48.dp),
                            colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF1A1205))
                        ) {
                            Text(
                                text = if (progress.saiRounds >= 7) {
                                    if (lang == AppLanguage.BENGALI) "সাঈ ৭/৭ সম্পন্ন ✓" else "Sa'i Complete 7/7 ✓"
                                } else {
                                    if (lang == AppLanguage.BENGALI) "চক্কর +১ (${progress.saiRounds}/7)" else "Tap +1 Lap (${progress.saiRounds}/7)"
                                },
                                fontWeight = FontWeight.Bold
                            )
                        }
                    }
                }
            }

            // Step 6: Halq or Taqsir
            item {
                NoorCard {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Checkbox(
                            checked = progress.halqTaqsirDone,
                            onCheckedChange = { onUpdateProgress(progress.copy(halqTaqsirDone = it)) },
                            colors = CheckboxDefaults.colors(checkedColor = palette.gold)
                        )
                        Column {
                            Text(
                                text = if (lang == AppLanguage.BENGALI) "৬. হলক বা কসর (চুল মুণ্ডন/ছাঁটা)" else "6. Halq or Taqsir (Haircut / Shave)",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.BENGALI)
                                    "পুরুষরা পুরো মাথা মুণ্ডন (হলক—উত্তম) অথবা সব দিক থেকে চুল ছোট করবেন। নারীরা কেবল আঙুলের এক পোর পরিমাণ চুলের অগ্রভাগ কাটবেন।"
                                else "Men shave the head (Halq, preferred) or trim hair evenly; women trim a fingertip's length from the ends.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }

            item {
                Button(
                    onClick = onCompleteUmrah,
                    modifier = Modifier.fillMaxWidth().defaultMinSize(minHeight = 48.dp),
                    colors = ButtonDefaults.buttonColors(containerColor = StatusSuccess, contentColor = Color.White),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "উমরাহ সম্পন্ন — নতুন চক্র শুরু করুন" else "Complete Umrah & Start Fresh",
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
