package com.example.ui.screens

import android.content.Intent
import android.speech.tts.TextToSpeech
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.automirrored.filled.PlaylistAdd
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Bedtime
import androidx.compose.material.icons.filled.Bookmark
import androidx.compose.material.icons.filled.BookmarkBorder
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.FlightTakeoff
import androidx.compose.material.icons.filled.FolderSpecial
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Healing
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.NightsStay
import androidx.compose.material.icons.filled.Restaurant
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Today
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material.icons.filled.WbSunny
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.CheckboxDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.local.DuaCollectionEntity
import com.example.data.local.DuaCollectionItemEntity
import com.example.data.model.CloudHadith
import com.example.data.model.DuaCategory
import com.example.data.model.DuaItem
import com.example.data.model.HadithCategory
import com.example.data.preferences.UserSettings
import com.example.data.repository.NoorRepository
import com.example.data.verified.ContentDomain
import com.example.data.verified.ContentSourceMeta
import com.example.data.verified.DuaCatalog
import com.example.data.verified.HadithCatalog
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import com.example.data.verified.VerifiedSourceRegistry
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.SourceAndReportSheet
import com.example.ui.components.VerificationBadgeChip
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import java.util.Locale

private enum class DuaBrowseMode {
    HUB, CATEGORY, BOOKMARKS, COLLECTION, ALL
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DuaAzkarScreen(
    settings: UserSettings,
    savedDuaIds: Set<String>,
    collections: List<DuaCollectionEntity>,
    collectionItems: List<DuaCollectionItemEntity>,
    onToggleSave: (String, Boolean) -> Unit,
    onCreateCollection: (String) -> Unit,
    onRenameCollection: (Long, String) -> Unit,
    onDeleteCollection: (Long) -> Unit,
    onToggleDuaInCollection: (Long, String, Boolean) -> Unit,
    verifications: List<ContentVerificationEntity> = emptyList(),
    overrides: Map<String, ContentOverrideEntity> = emptyMap(),
    onSubmitReport: (String, ContentDomain, String, ReportIssueType, String, String) -> Unit = { _, _, _, _, _, _ -> }
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val verificationMap = remember(verifications) { verifications.associateBy { it.contentId } }
    var activeSourceMeta by remember { mutableStateOf<ContentSourceMeta?>(null) }

    var browseMode by remember { mutableStateOf(DuaBrowseMode.HUB) }
    var selectedCategory by remember { mutableStateOf<DuaCategory?>(null) }
    var activeCollectionId by remember { mutableStateOf<Long?>(null) }
    var searchQuery by remember { mutableStateOf("") }
    var showSearchBar by remember { mutableStateOf(false) }

    var showCreateDialog by remember { mutableStateOf(false) }
    var renameTarget by remember { mutableStateOf<DuaCollectionEntity?>(null) }
    var deleteTarget by remember { mutableStateOf<DuaCollectionEntity?>(null) }
    var pickerDuaTarget by remember { mutableStateOf<DuaItem?>(null) }

    if (browseMode != DuaBrowseMode.HUB) {
        BackHandler {
            browseMode = DuaBrowseMode.HUB
            selectedCategory = null
            activeCollectionId = null
        }
    }

    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember {
        var engine: TextToSpeech? = null
        engine = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                engine?.language = Locale("ar")
                ttsReady = true
            }
        }
        engine
    }
    DisposableEffect(Unit) {
        onDispose {
            tts.stop()
            tts.shutdown()
        }
    }

    val collectionCountMap = remember(collectionItems) {
        collectionItems.groupingBy { it.collectionId }.eachCount()
    }
    val activeCollection = remember(collections, activeCollectionId) {
        collections.firstOrNull { it.id == activeCollectionId }
    }
    val activeCollectionDuaIds = remember(collectionItems, activeCollectionId) {
        if (activeCollectionId == null) emptySet()
        else collectionItems.filter { it.collectionId == activeCollectionId }.map { it.duaId }.toSet()
    }

    val filteredDuas = remember(
        browseMode,
        selectedCategory,
        activeCollectionDuaIds,
        savedDuaIds,
        searchQuery
    ) {
        val base = when {
            searchQuery.isNotBlank() -> DuaCatalog.allDuas
            browseMode == DuaBrowseMode.BOOKMARKS -> DuaCatalog.allDuas.filter { it.id in savedDuaIds }
            browseMode == DuaBrowseMode.COLLECTION -> DuaCatalog.allDuas.filter { it.id in activeCollectionDuaIds }
            browseMode == DuaBrowseMode.CATEGORY && selectedCategory != null ->
                DuaCatalog.allDuas.filter { it.category == selectedCategory }
            else -> DuaCatalog.allDuas
        }
        if (searchQuery.isBlank()) base
        else {
            val q = searchQuery.trim()
            base.filter { d ->
                d.titleBn.contains(q, ignoreCase = true) ||
                    d.titleEn.contains(q, ignoreCase = true) ||
                    d.translationBn.contains(q, ignoreCase = true) ||
                    d.translationEn.contains(q, ignoreCase = true) ||
                    d.transliterationBn.contains(q, ignoreCase = true) ||
                    d.transliteration.contains(q, ignoreCase = true) ||
                    d.arabic.contains(q) ||
                    d.reference.contains(q, ignoreCase = true)
            }
        }
    }

    // Create collection dialog
    if (showCreateDialog) {
        var newName by remember { mutableStateOf("") }
        AlertDialog(
            onDismissRequest = { showCreateDialog = false },
            containerColor = palette.surface,
            title = {
                Text(
                    text = if (lang == AppLanguage.BENGALI) "নতুন দোয়া কালেকশন" else "New Dua Collection",
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(
                        text = if (lang == AppLanguage.BENGALI)
                            "পছন্দের দোয়াগুলো গুছিয়ে রাখতে একটি নাম দিন (সর্বোচ্চ ২০টি)।"
                        else "Name your custom Dua list (max 20 lists).",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    OutlinedTextField(
                        value = newName,
                        onValueChange = { if (it.length <= 40) newName = it },
                        singleLine = true,
                        placeholder = { Text(if (lang == AppLanguage.BENGALI) "যেমন: সকালের বিশেষ দোয়া" else "e.g., Morning Favorites") }
                    )
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newName.isNotBlank()) {
                            onCreateCollection(newName)
                            showCreateDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF0A211C))
                ) {
                    Text(if (lang == AppLanguage.BENGALI) "তৈরি করুন" else "Create", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { showCreateDialog = false }) {
                    Text(if (lang == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }

    // Rename collection dialog
    renameTarget?.let { target ->
        var editedName by remember(target.id) { mutableStateOf(target.name) }
        AlertDialog(
            onDismissRequest = { renameTarget = null },
            containerColor = palette.surface,
            title = {
                Text(
                    text = if (lang == AppLanguage.BENGALI) "নাম পরিবর্তন করুন" else "Rename Collection",
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                OutlinedTextField(
                    value = editedName,
                    onValueChange = { if (it.length <= 40) editedName = it },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (editedName.isNotBlank()) {
                            onRenameCollection(target.id, editedName)
                            renameTarget = null
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF0A211C))
                ) {
                    Text(if (lang == AppLanguage.BENGALI) "সংরক্ষণ" else "Save", fontWeight = FontWeight.Bold)
                }
            },
            dismissButton = {
                TextButton(onClick = { renameTarget = null }) {
                    Text(if (lang == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }

    // Delete confirmation dialog
    deleteTarget?.let { target ->
        AlertDialog(
            onDismissRequest = { deleteTarget = null },
            containerColor = palette.surface,
            title = {
                Text(
                    text = if (lang == AppLanguage.BENGALI) "কালেকশন মুছে ফেলবেন?" else "Delete Collection?",
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
            },
            text = {
                Text(
                    text = if (lang == AppLanguage.BENGALI)
                        "\"${target.name}\" তালিকাটি স্থায়ীভাবে মুছে যাবে।"
                    else "Collection \"${target.name}\" will be permanently deleted.",
                    color = palette.textSecondary
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        onDeleteCollection(target.id)
                        if (activeCollectionId == target.id) {
                            activeCollectionId = null
                            browseMode = DuaBrowseMode.HUB
                        }
                        deleteTarget = null
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = MaterialTheme.colorScheme.error)
                ) {
                    Text(if (lang == AppLanguage.BENGALI) "মুছুন" else "Delete")
                }
            },
            dismissButton = {
                TextButton(onClick = { deleteTarget = null }) {
                    Text(if (lang == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }

    // Add Dua to Custom Collections Sheet
    pickerDuaTarget?.let { dua ->
        ModalBottomSheet(
            onDismissRequest = { pickerDuaTarget = null },
            containerColor = palette.surface,
            contentColor = palette.textPrimary
        ) {
            Column(modifier = Modifier.padding(horizontal = 20.dp, vertical = 12.dp)) {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Text(
                        text = if (lang == AppLanguage.BENGALI) "আমার কালেকশনে যোগ করুন" else "Add to My Collection",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    if (collections.size < NoorRepository.MAX_DUA_COLLECTIONS) {
                        TextButton(onClick = { showCreateDialog = true }) {
                            Icon(Icons.Default.Add, contentDescription = null, tint = palette.gold, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(if (lang == AppLanguage.BENGALI) "নতুন" else "New", color = palette.gold)
                        }
                    }
                }
                Text(
                    text = dua.title(lang),
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
                Spacer(modifier = Modifier.height(12.dp))

                if (collections.isEmpty()) {
                    NoorCard(
                        onClick = { showCreateDialog = true },
                        borderColor = palette.gold.copy(alpha = 0.5f)
                    ) {
                        Text(
                            text = if (lang == AppLanguage.BENGALI)
                                "এখনো কোনো কালেকশন নেই। এখানে ট্যাপ করে প্রথম তালিকা তৈরি করুন।"
                            else "No collections yet. Tap here to create your first list.",
                            color = palette.textPrimary,
                            textAlign = TextAlign.Center,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                } else {
                    LazyColumn(
                        verticalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.height(260.dp)
                    ) {
                        items(collections, key = { it.id }) { col ->
                            val inCol = collectionItems.any { it.collectionId == col.id && it.duaId == dua.id }
                            Surface(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .clip(RoundedCornerShape(14.dp))
                                    .clickable { onToggleDuaInCollection(col.id, dua.id, inCol) },
                                shape = RoundedCornerShape(14.dp),
                                color = palette.card,
                                border = BorderStroke(1.dp, if (inCol) palette.gold else palette.border)
                            ) {
                                Row(
                                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Checkbox(
                                        checked = inCol,
                                        onCheckedChange = { onToggleDuaInCollection(col.id, dua.id, inCol) },
                                        colors = CheckboxDefaults.colors(
                                            checkedColor = palette.gold,
                                            checkmarkColor = Color(0xFF0A211C)
                                        )
                                    )
                                    Column(modifier = Modifier.weight(1f)) {
                                        Text(
                                            text = col.name,
                                            style = MaterialTheme.typography.titleSmall,
                                            color = palette.textPrimary,
                                            fontWeight = FontWeight.SemiBold
                                        )
                                        Text(
                                            text = "${collectionCountMap[col.id] ?: 0} ${if (lang == AppLanguage.BENGALI) "টি দোয়া" else "Duas"}",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = palette.textSecondary
                                        )
                                    }
                                }
                            }
                        }
                    }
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
            title = when (browseMode) {
                DuaBrowseMode.CATEGORY -> selectedCategory?.label(lang) ?: NoorStrings.duaAndAzkar.get(lang)
                DuaBrowseMode.COLLECTION -> activeCollection?.name ?: NoorStrings.duaAndAzkar.get(lang)
                DuaBrowseMode.BOOKMARKS -> NoorStrings.bookmarksTab.get(lang)
                else -> NoorStrings.duaAndAzkar.get(lang)
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "বিশুদ্ধ কুরআন ও সহীহ হাদিসের দোয়া ও যিকির"
                AppLanguage.ENGLISH -> "Authentic Quranic & Prophetic Supplications"
                AppLanguage.ARABIC -> "أدعية وأذكار صحيحة من الكتاب والسنة"
                else -> "Authentic Quranic & Prophetic Supplications"
            },
            onBack = if (browseMode != DuaBrowseMode.HUB) {
                {
                    browseMode = DuaBrowseMode.HUB
                    selectedCategory = null
                    activeCollectionId = null
                }
            } else null,
            trailingAction = {
                IconButton(
                    onClick = { showSearchBar = !showSearchBar; if (!showSearchBar) searchQuery = "" },
                    modifier = Modifier.testTag("dua_search_toggle")
                ) {
                    Icon(
                        imageVector = if (showSearchBar) Icons.Default.Close else Icons.Default.Search,
                        contentDescription = "Search Dua",
                        tint = palette.gold
                    )
                }
            }
        )

        if (showSearchBar) {
            OutlinedTextField(
                value = searchQuery,
                onValueChange = { searchQuery = it },
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 16.dp, vertical = 4.dp)
                    .testTag("dua_search_input"),
                singleLine = true,
                placeholder = {
                    Text(if (lang == AppLanguage.BENGALI) "দোয়া, অর্থ বা রেফারেন্স খুঁজুন..." else "Search Dua, meaning, or reference...")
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
            Spacer(modifier = Modifier.height(6.dp))
        }

        if (browseMode == DuaBrowseMode.HUB && searchQuery.isBlank()) {
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                // Quick Actions: All Duas & Bookmarks
                item {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(10.dp)
                    ) {
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { browseMode = DuaBrowseMode.ALL },
                            shape = RoundedCornerShape(16.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.GridView, contentDescription = null, tint = palette.gold, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) "সব দোয়া (${DuaCatalog.allDuas.size})" else "All Duas (${DuaCatalog.allDuas.size})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(16.dp))
                                .clickable { browseMode = DuaBrowseMode.BOOKMARKS }
                                .testTag("dua_cat_saved"),
                            shape = RoundedCornerShape(16.dp),
                            color = palette.card,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
                        ) {
                            Row(
                                modifier = Modifier.padding(horizontal = 12.dp, vertical = 12.dp),
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.Center
                            ) {
                                Icon(Icons.Default.Bookmark, contentDescription = null, tint = palette.gold, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = "${NoorStrings.bookmarksTab.get(lang)} (${savedDuaIds.size})",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }

                // 9 Categories Grid (3x3 styled in Dark Gold)
                item {
                    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                        DuaCategory.entries.chunked(3).forEach { rowCats ->
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(10.dp)
                            ) {
                                rowCats.forEach { cat ->
                                    val count = remember(cat) { DuaCatalog.allDuas.count { it.category == cat } }
                                    Surface(
                                        modifier = Modifier
                                            .weight(1f)
                                            .clip(RoundedCornerShape(18.dp))
                                            .clickable {
                                                selectedCategory = cat
                                                browseMode = DuaBrowseMode.CATEGORY
                                            }
                                            .testTag("dua_cat_${cat.key}"),
                                        shape = RoundedCornerShape(18.dp),
                                        color = palette.card,
                                        border = BorderStroke(1.dp, palette.border)
                                    ) {
                                        Column(
                                            modifier = Modifier.padding(horizontal = 8.dp, vertical = 14.dp),
                                            horizontalAlignment = Alignment.CenterHorizontally
                                        ) {
                                            Box(
                                                modifier = Modifier
                                                    .size(50.dp)
                                                    .clip(CircleShape)
                                                    .background(palette.goldContainer)
                                                    .border(1.dp, palette.gold.copy(alpha = 0.55f), CircleShape),
                                                contentAlignment = Alignment.Center
                                            ) {
                                                Icon(
                                                    imageVector = duaCategoryIcon(cat),
                                                    contentDescription = null,
                                                    tint = palette.gold,
                                                    modifier = Modifier.size(24.dp)
                                                )
                                            }
                                            Spacer(modifier = Modifier.height(8.dp))
                                            Text(
                                                text = cat.label(lang),
                                                style = MaterialTheme.typography.labelMedium,
                                                color = palette.textPrimary,
                                                fontWeight = FontWeight.SemiBold,
                                                textAlign = TextAlign.Center,
                                                maxLines = 2,
                                                overflow = TextOverflow.Ellipsis
                                            )
                                            Spacer(modifier = Modifier.height(2.dp))
                                            Text(
                                                text = "$count",
                                                style = MaterialTheme.typography.labelSmall,
                                                color = palette.gold
                                            )
                                        }
                                    }
                                }
                            }
                        }
                    }
                }

                // My Dua Collections Section (Up to 20 custom collections)
                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.55f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalArrangement = Arrangement.SpaceBetween,
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (lang == AppLanguage.BENGALI) "আমার দোয়া কালেকশন" else "My Dua Collections",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (lang == AppLanguage.BENGALI)
                                        "${collections.size} / ${NoorRepository.MAX_DUA_COLLECTIONS}টি কাস্টম তালিকা"
                                    else "${collections.size} / ${NoorRepository.MAX_DUA_COLLECTIONS} custom lists",
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.textSecondary
                                )
                            }
                            Button(
                                onClick = { showCreateDialog = true },
                                enabled = collections.size < NoorRepository.MAX_DUA_COLLECTIONS,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = palette.gold,
                                    contentColor = Color(0xFF0A211C)
                                ),
                                shape = RoundedCornerShape(12.dp),
                                modifier = Modifier.testTag("dua_create_collection_btn")
                            ) {
                                Icon(Icons.Default.Add, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(if (lang == AppLanguage.BENGALI) "নতুন তালিকা" else "New List", fontWeight = FontWeight.Bold)
                            }
                        }

                        Spacer(modifier = Modifier.height(12.dp))

                        if (collections.isEmpty()) {
                            Text(
                                text = if (lang == AppLanguage.BENGALI)
                                    "পছন্দের দোয়াগুলো আলাদা তালিকায় সাজিয়ে রাখতে 'নতুন তালিকা' বাটনে চাপ দিন।"
                                else "Tap 'New List' to organize your favorite Duas into custom collections.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        } else {
                            Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
                                collections.forEach { col ->
                                    val count = collectionCountMap[col.id] ?: 0
                                    Surface(
                                        modifier = Modifier
                                            .fillMaxWidth()
                                            .clip(RoundedCornerShape(14.dp))
                                            .clickable {
                                                activeCollectionId = col.id
                                                browseMode = DuaBrowseMode.COLLECTION
                                            },
                                        shape = RoundedCornerShape(14.dp),
                                        color = palette.surface,
                                        border = BorderStroke(1.dp, palette.border)
                                    ) {
                                        Row(
                                            modifier = Modifier.padding(horizontal = 12.dp, vertical = 8.dp),
                                            verticalAlignment = Alignment.CenterVertically
                                        ) {
                                            Icon(
                                                Icons.Default.FolderSpecial,
                                                contentDescription = null,
                                                tint = palette.gold,
                                                modifier = Modifier.size(22.dp)
                                            )
                                            Spacer(modifier = Modifier.width(10.dp))
                                            Column(modifier = Modifier.weight(1f)) {
                                                Text(
                                                    text = col.name,
                                                    style = MaterialTheme.typography.titleSmall,
                                                    color = palette.textPrimary,
                                                    fontWeight = FontWeight.SemiBold
                                                )
                                                Text(
                                                    text = "$count ${if (lang == AppLanguage.BENGALI) "টি দোয়া" else "Duas"}",
                                                    style = MaterialTheme.typography.labelSmall,
                                                    color = palette.textSecondary
                                                )
                                            }
                                            IconButton(onClick = { renameTarget = col }) {
                                                Icon(Icons.Default.Edit, contentDescription = "Rename", tint = palette.gold)
                                            }
                                            IconButton(onClick = { deleteTarget = col }) {
                                                Icon(Icons.Default.Delete, contentDescription = "Delete", tint = palette.textSecondary)
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } else {
            // Category / Collection / Bookmarks / Search List View
            if (searchQuery.isBlank() && browseMode == DuaBrowseMode.CATEGORY) {
                LazyRow(
                    contentPadding = PaddingValues(horizontal = 16.dp, vertical = 4.dp),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    items(DuaCategory.entries) { cat ->
                        CategoryChip(
                            label = cat.label(lang),
                            selected = selectedCategory == cat,
                            onClick = { selectedCategory = cat },
                            tag = "dua_chip_${cat.key}"
                        )
                    }
                }
                Spacer(modifier = Modifier.height(6.dp))
            }

            LazyColumn(
                contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (filteredDuas.isEmpty()) {
                    item {
                        NoorCard {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "এখানে এখনো কোনো দোয়া পাওয়া যায়নি।"
                                    AppLanguage.ENGLISH -> "No Duas found here yet."
                                    AppLanguage.ARABIC -> "لا توجد أدعية هنا بعد."
                                    else -> "No Duas found here yet."
                                },
                                color = palette.textSecondary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.fillMaxWidth().padding(16.dp)
                            )
                        }
                    }
                }

                items(filteredDuas, key = { it.id }) { dua ->
                    val isSaved = dua.id in savedDuaIds
                    val duaMeta = remember(dua.id) {
                        VerifiedSourceRegistry.resolveForItem(
                            contentId = dua.id,
                            domain = ContentDomain.DUA,
                            titleBn = dua.titleBn,
                            titleEn = dua.titleEn,
                            rawReference = dua.reference
                        )
                    }
                    val duaVer = verificationMap[dua.id]
                    val duaOverride = overrides[dua.id]
                    val effectiveRef = duaOverride?.correctedReference?.takeIf { it.isNotBlank() } ?: dua.reference
                    val effectiveBn = duaOverride?.correctedTranslationBn?.takeIf { it.isNotBlank() } ?: dua.translationBn
                    val effectiveEn = duaOverride?.correctedTranslationEn?.takeIf { it.isNotBlank() } ?: dua.translationEn
                    Surface(
                        modifier = Modifier.fillMaxWidth(),
                        shape = RoundedCornerShape(22.dp),
                        color = palette.parchmentBg,
                        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
                    ) {
                        Column(modifier = Modifier.padding(16.dp)) {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Column(modifier = Modifier.weight(1f)) {
                                    Text(
                                        text = dua.title(lang),
                                        style = MaterialTheme.typography.titleMedium,
                                        color = palette.parchmentText,
                                        fontWeight = FontWeight.Bold
                                    )
                                    Text(
                                        text = effectiveRef + if (dua.repeatCount > 1) " • ${dua.repeatCount}x" else "",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF6B5A32)
                                    )
                                }
                                IconButton(onClick = { activeSourceMeta = duaMeta }) {
                                    Icon(
                                        imageVector = Icons.Default.Flag,
                                        contentDescription = "Source & Report",
                                        tint = Color(0xFF133A31)
                                    )
                                }
                                IconButton(onClick = { pickerDuaTarget = dua }) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Filled.PlaylistAdd,
                                        contentDescription = "Add to Collection",
                                        tint = Color(0xFF133A31)
                                    )
                                }
                                IconButton(
                                    onClick = { onToggleSave(dua.id, isSaved) },
                                    modifier = Modifier.testTag("dua_bookmark_${dua.id}")
                                ) {
                                    Icon(
                                        imageVector = if (isSaved) Icons.Default.Bookmark else Icons.Default.BookmarkBorder,
                                        contentDescription = "Save Dua",
                                        tint = Color(0xFF133A31)
                                    )
                                }
                            }

                            Spacer(modifier = Modifier.height(6.dp))
                            VerificationBadgeChip(
                                status = VerificationStatus.fromCode(duaVer?.verificationStatus ?: duaMeta.defaultStatus.code),
                                language = lang
                            )
                            Spacer(modifier = Modifier.height(10.dp))

                            Text(
                                text = dua.arabic,
                                fontFamily = AmiriFontFamily,
                                fontSize = settings.arabicFontSizeSp.coerceAtLeast(21f).sp,
                                lineHeight = (settings.arabicFontSizeSp.coerceAtLeast(21f) * settings.lineSpacingMultiplier).sp,
                                color = palette.parchmentText,
                                textAlign = TextAlign.End,
                                modifier = Modifier.fillMaxWidth()
                            )

                            if (lang == AppLanguage.BENGALI && dua.transliterationBn.isNotBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = "উচ্চারণ: ${dua.transliterationBn}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = Color(0xFF4A3D21),
                                    fontWeight = FontWeight.Medium
                                )
                            } else {
                                Spacer(modifier = Modifier.height(10.dp))
                                Text(
                                    text = dua.transliteration,
                                    style = MaterialTheme.typography.bodySmall,
                                    fontStyle = FontStyle.Italic,
                                    color = Color(0xFF5A4C2C)
                                )
                            }

                            Spacer(modifier = Modifier.height(8.dp))
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> effectiveBn
                                    AppLanguage.ENGLISH -> effectiveEn
                                    AppLanguage.ARABIC -> effectiveEn
                                    else -> effectiveEn
                                },
                                fontSize = settings.effectiveTranslationSizeSp(lang).sp,
                                lineHeight = (settings.effectiveTranslationSizeSp(lang) * settings.lineSpacingMultiplier).sp,
                                color = palette.parchmentText
                            )

                            Spacer(modifier = Modifier.height(14.dp))
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Button(
                                    onClick = {
                                        if (ttsReady) {
                                            tts.speak(dua.arabic, TextToSpeech.QUEUE_FLUSH, null, dua.id)
                                        }
                                    },
                                    modifier = Modifier.weight(1f),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = Color(0xFF133A31),
                                        contentColor = Color.White
                                    ),
                                    shape = RoundedCornerShape(14.dp)
                                ) {
                                    Icon(Icons.Default.VolumeUp, contentDescription = null, modifier = Modifier.size(18.dp))
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(if (lang == AppLanguage.BENGALI) "শুনুন" else "Listen")
                                }
                                IconButton(
                                    onClick = {
                                        val copyText = "${dua.title(lang)}\n\n${dua.arabic}\n\n${dua.transliterationBn.ifBlank { dua.transliteration }}\n\n$effectiveBn\n($effectiveRef)"
                                        clipboard.setText(AnnotatedString(copyText))
                                        Toast.makeText(
                                            context,
                                            if (lang == AppLanguage.BENGALI) "দোয়া কপি করা হয়েছে" else "Dua copied",
                                            Toast.LENGTH_SHORT
                                        ).show()
                                    }
                                ) {
                                    Icon(Icons.Default.ContentCopy, contentDescription = "Copy Dua", tint = Color(0xFF133A31))
                                }
                                IconButton(
                                    onClick = {
                                        val shareText = "${dua.title(lang)}\n\n${dua.arabic}\n\n${dua.transliterationBn.ifBlank { dua.transliteration }}\n\n$effectiveBn\n\n$effectiveEn\n($effectiveRef)"
                                        val intent = Intent(Intent.ACTION_SEND).apply {
                                            type = "text/plain"
                                            putExtra(Intent.EXTRA_TEXT, shareText)
                                        }
                                        context.startActivity(Intent.createChooser(intent, "Share Dua"))
                                    }
                                ) {
                                    Icon(Icons.Default.Share, contentDescription = "Share Dua", tint = Color(0xFF133A31))
                                }
                            }
                        }
                    }
                }
            }
        }
    }

    activeSourceMeta?.let { meta ->
        SourceAndReportSheet(
            meta = meta,
            verification = verificationMap[meta.contentId],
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

private fun duaCategoryIcon(category: DuaCategory): ImageVector = when (category) {
    DuaCategory.SALAH -> Icons.Default.Mosque
    DuaCategory.DAILY -> Icons.Default.Today
    DuaCategory.MORNING_EVENING -> Icons.Default.WbSunny
    DuaCategory.SLEEP -> Icons.Default.Bedtime
    DuaCategory.FOOD -> Icons.Default.Restaurant
    DuaCategory.TRAVEL -> Icons.Default.FlightTakeoff
    DuaCategory.ILLNESS -> Icons.Default.Healing
    DuaCategory.RAMADAN -> Icons.Default.NightsStay
    DuaCategory.OTHER -> Icons.Default.GridView
}

@Composable
fun HadithCollectionScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    cloudHadiths: List<CloudHadith> = emptyList(),
    verifications: List<ContentVerificationEntity> = emptyList(),
    overrides: Map<String, ContentOverrideEntity> = emptyMap(),
    onSubmitReport: (String, ContentDomain, String, ReportIssueType, String, String) -> Unit = { _, _, _, _, _, _ -> }
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val verificationMap = remember(verifications) { verifications.associateBy { it.contentId } }
    var activeSourceMeta by remember { mutableStateOf<ContentSourceMeta?>(null) }
    var selectedCat by remember { mutableStateOf<HadithCategory?>(null) }
    var searchQuery by remember { mutableStateOf("") }

    val allCombinedHadiths = remember(cloudHadiths) {
        cloudHadiths.map { it.toHadithItem() } + HadithCatalog.allHadiths
    }
    val cloudVerificationCodeMap = remember(cloudHadiths) {
        cloudHadiths.associate { "cloud_${it.id}" to it.verificationCode }
    }

    val filtered = remember(selectedCat, searchQuery, allCombinedHadiths) {
        val byCat = if (selectedCat == null) allCombinedHadiths
        else allCombinedHadiths.filter { it.category == selectedCat }
        if (searchQuery.isBlank()) byCat
        else {
            val q = searchQuery.trim()
            byCat.filter { h ->
                h.translationBn.contains(q, ignoreCase = true) ||
                    h.translationEn.contains(q, ignoreCase = true) ||
                    h.reference.contains(q, ignoreCase = true) ||
                    h.narratorBn.contains(q, ignoreCase = true)
            }
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.hadithCollection.get(lang),
            subtitle = "Sahih al-Bukhari • Sahih Muslim • Tirmidhi",
            onBack = onBack
        )

        OutlinedTextField(
            value = searchQuery,
            onValueChange = { searchQuery = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp),
            singleLine = true,
            placeholder = { Text(if (lang == AppLanguage.BENGALI) "হাদিস বা রেফারেন্স খুঁজুন..." else "Search Hadith or reference...") },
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

        Spacer(modifier = Modifier.height(10.dp))

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            item {
                CategoryChip(
                    label = when (lang) {
                        AppLanguage.BENGALI -> "সব"
                        AppLanguage.ENGLISH -> "All"
                        AppLanguage.ARABIC -> "الكل"
                        else -> "All"
                    },
                    selected = selectedCat == null,
                    onClick = { selectedCat = null },
                    tag = "hadith_cat_all"
                )
            }
            items(HadithCategory.entries) { cat ->
                CategoryChip(
                    label = cat.label(lang),
                    selected = selectedCat == cat,
                    onClick = { selectedCat = cat },
                    tag = "hadith_cat_${cat.key}"
                )
            }
        }

        Spacer(modifier = Modifier.height(12.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(filtered, key = { it.id }) { hadith ->
                val hMeta = remember(hadith.id) {
                    VerifiedSourceRegistry.resolveForItem(
                        contentId = hadith.id,
                        domain = ContentDomain.HADITH,
                        titleBn = "হাদিস: ${hadith.narratorBn}",
                        titleEn = "Hadith: ${hadith.narratorEn}",
                        rawReference = hadith.reference
                    )
                }
                val hVer = verificationMap[hadith.id]
                val hOverride = overrides[hadith.id]
                val effectiveRef = hOverride?.correctedReference?.takeIf { it.isNotBlank() } ?: hadith.reference
                val effectiveBn = hOverride?.correctedTranslationBn?.takeIf { it.isNotBlank() } ?: hadith.translationBn
                val effectiveEn = hOverride?.correctedTranslationEn?.takeIf { it.isNotBlank() } ?: hadith.translationEn
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(6.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Surface(
                                shape = RoundedCornerShape(10.dp),
                                color = palette.goldContainer
                            ) {
                                Text(
                                    text = hadith.category.label(lang),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.gold,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                                )
                            }
                            VerificationBadgeChip(
                                status = VerificationStatus.fromCode(
                                    hVer?.verificationStatus
                                        ?: cloudVerificationCodeMap[hadith.id]
                                        ?: hMeta.defaultStatus.code
                                ),
                                language = lang
                            )
                            if (hadith.id.startsWith("cloud_")) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.gold
                                ) {
                                    Text(
                                        text = if (lang == AppLanguage.BENGALI) "অনলাইন" else "Live",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = Color(0xFF0A211C),
                                        fontWeight = FontWeight.Bold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                    )
                                }
                            }
                        }
                        Row {
                            IconButton(onClick = { activeSourceMeta = hMeta }) {
                                Icon(Icons.Default.Flag, contentDescription = "Source & Report", tint = palette.gold)
                            }
                            IconButton(
                                onClick = {
                                    val text = "${hadith.arabic}\n\n$effectiveBn\n— $effectiveRef"
                                    clipboard.setText(AnnotatedString(text))
                                    Toast.makeText(
                                        context,
                                        if (lang == AppLanguage.BENGALI) "হাদিস কপি করা হয়েছে" else "Hadith copied",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy Hadith", tint = palette.gold)
                            }
                            IconButton(
                                onClick = {
                                    val text = "${hadith.arabic}\n\n$effectiveBn\n\n$effectiveEn\n— $effectiveRef"
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, text)
                                    }
                                    context.startActivity(Intent.createChooser(intent, "Share Hadith"))
                                }
                            ) {
                                Icon(Icons.Default.Share, contentDescription = "Share Hadith", tint = palette.gold)
                            }
                        }
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = hadith.arabic,
                        fontFamily = AmiriFontFamily,
                        fontSize = settings.arabicFontSizeSp.coerceAtLeast(20f).sp,
                        lineHeight = (settings.arabicFontSizeSp.coerceAtLeast(20f) * settings.lineSpacingMultiplier).sp,
                        color = palette.goldBright,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = effectiveBn,
                        fontSize = settings.bengaliFontSizeSp.sp,
                        lineHeight = (settings.bengaliFontSizeSp * settings.lineSpacingMultiplier).sp,
                        color = palette.textPrimary
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = effectiveEn,
                        fontSize = settings.englishFontSizeSp.sp,
                        lineHeight = (settings.englishFontSizeSp * settings.lineSpacingMultiplier).sp,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = "${if (lang == AppLanguage.BENGALI) hadith.narratorBn else hadith.narratorEn} • $effectiveRef",
                        style = MaterialTheme.typography.labelSmall,
                        color = palette.gold
                    )
                }
            }
        }
    }

    activeSourceMeta?.let { meta ->
        SourceAndReportSheet(
            meta = meta,
            verification = verificationMap[meta.contentId],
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

@Composable
private fun CategoryChip(
    label: String,
    selected: Boolean,
    onClick: () -> Unit,
    tag: String
) {
    val palette = LocalNoorPalette.current
    Surface(
        modifier = Modifier
            .clip(RoundedCornerShape(20.dp))
            .clickable(onClick = onClick)
            .testTag(tag),
        shape = RoundedCornerShape(20.dp),
        color = if (selected) palette.gold else palette.card,
        border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
    ) {
        Text(
            text = label,
            style = MaterialTheme.typography.labelLarge,
            color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
            fontWeight = FontWeight.SemiBold,
            modifier = Modifier.padding(horizontal = 16.dp, vertical = 12.dp)
        )
    }
}
