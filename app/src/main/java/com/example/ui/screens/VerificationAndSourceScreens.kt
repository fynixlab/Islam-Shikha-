package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.History
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.LockOpen
import androidx.compose.material.icons.filled.MenuBook
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.TabRow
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
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentReportEntity
import com.example.data.local.ContentRevisionEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.verified.ContentDomain
import com.example.data.verified.ContentSourceMeta
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import com.example.data.verified.VerifiedSourceRegistry
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.SourceAndReportSheet
import com.example.ui.components.VerificationBadgeChip
import com.example.ui.theme.LocalNoorPalette
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun SourceAndReferenceCenterScreen(
    language: AppLanguage,
    verifications: List<ContentVerificationEntity>,
    overrides: Map<String, ContentOverrideEntity>,
    onSubmitReport: (String, ContentDomain, String, ReportIssueType, String, String) -> Unit,
    onOpenVerificationCenter: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val uriHandler = LocalUriHandler.current

    var searchQuery by remember { mutableStateOf("") }
    var selectedDomain by remember { mutableStateOf<ContentDomain?>(null) }
    var selectedStatus by remember { mutableStateOf<VerificationStatus?>(null) }
    var activeSheetMeta by remember { mutableStateOf<ContentSourceMeta?>(null) }

    val verificationMap = remember(verifications) {
        verifications.associateBy { it.contentId }
    }

    val entries = remember(searchQuery, selectedDomain, selectedStatus, verificationMap) {
        VerifiedSourceRegistry.registryEntries.filter { meta ->
            val v = verificationMap[meta.contentId]
            val effectiveStatus = VerificationStatus.fromCode(v?.verificationStatus ?: meta.defaultStatus.code)
            val matchesDomain = selectedDomain == null || meta.domain == selectedDomain
            val matchesStatus = selectedStatus == null || effectiveStatus == selectedStatus
            val q = searchQuery.trim()
            val matchesSearch = q.isEmpty() ||
                meta.titleBn.contains(q, true) ||
                meta.titleEn.contains(q, true) ||
                meta.primaryReference.contains(q, true) ||
                meta.collectionBook.contains(q, true)
            matchesDomain && matchesStatus && matchesSearch
        }
    }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.sourceCenterTitle.get(language),
            subtitle = if (language == AppLanguage.BENGALI)
                "কুরআন, হাদিস, দোয়া ও ফিকহের নির্ভরযোগ্য সূত্র ও যাচাই অবস্থা"
            else "Authentic citations, external references & verification states",
            onBack = onBack,
            trailingAction = {
                TextButton(
                    onClick = onOpenVerificationCenter,
                    modifier = Modifier.testTag("source_to_reports_btn")
                ) {
                    Text(
                        text = if (language == AppLanguage.BENGALI) "রিপোর্ট" else "Reports",
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.goldContainer) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.MenuBook,
                            contentDescription = null,
                            tint = palette.goldBright
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.BENGALI) "সূত্র ও যাচাই নীতিমালা"
                            else "Source & Editorial Transparency",
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "অ্যাপের প্রতিটি ইসলামিক কনটেন্টের সাথে মূল সূত্র যুক্ত করা হয়েছে এবং অ-পর্যালোচিত বিষয়গুলো 'পর্যালোচনা অপেক্ষমাণ' অবস্থায় রাখা হয়েছে। কোনো বানানো আলেম বা অনুমোদন ছাড়া কোনো তথ্যকে Verified দেখানো হয় না।"
                        else
                            "Each item cites primary Quran, Hadith, or classical Fiqh references. Unreviewed items remain honestly marked as Pending Review until reviewed locally; external publisher links open Quran.com or Sunnah.com directly.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textPrimary
                    )
                }
            }

            item {
                OutlinedTextField(
                    value = searchQuery,
                    onValueChange = { searchQuery = it },
                    modifier = Modifier.fillMaxWidth(),
                    leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = palette.gold) },
                    placeholder = {
                        Text(if (language == AppLanguage.BENGALI) "সূরা, হাদিস নম্বর বা গ্রন্থ খুঁজুন..." else "Search reference, surah, or book...")
                    },
                    singleLine = true,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.gold,
                        unfocusedBorderColor = palette.border,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary
                    )
                )
            }

            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    FilterChip(
                        selected = selectedDomain == null,
                        onClick = { selectedDomain = null },
                        label = { Text(if (language == AppLanguage.BENGALI) "সব বিভাগ" else "All Domains") },
                        colors = FilterChipDefaults.filterChipColors(
                            selectedContainerColor = palette.gold,
                            selectedLabelColor = palette.background
                        )
                    )
                    listOf(
                        ContentDomain.QURAN,
                        ContentDomain.HADITH,
                        ContentDomain.DUA,
                        ContentDomain.FIQH,
                        ContentDomain.ARTICLE
                    ).forEach { domain ->
                        FilterChip(
                            selected = selectedDomain == domain,
                            onClick = { selectedDomain = if (selectedDomain == domain) null else domain },
                            label = { Text(domain.label(language)) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.gold,
                                selectedLabelColor = palette.background
                            )
                        )
                    }
                }
            }

            item {
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    VerificationStatus.entries.forEach { st ->
                        FilterChip(
                            selected = selectedStatus == st,
                            onClick = { selectedStatus = if (selectedStatus == st) null else st },
                            label = { Text(st.label(language), style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.goldContainer,
                                selectedLabelColor = palette.goldBright
                            )
                        )
                    }
                }
            }

            items(entries, key = { it.contentId }) { meta ->
                val v = verificationMap[meta.contentId]
                val override = overrides[meta.contentId]
                val effectiveStatus = VerificationStatus.fromCode(v?.verificationStatus ?: meta.defaultStatus.code)
                val effectiveRef = override?.correctedReference?.takeIf { it.isNotBlank() } ?: meta.primaryReference

                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(8.dp),
                            color = palette.surface
                        ) {
                            Text(
                                text = meta.domain.label(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.gold,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                            )
                        }
                        VerificationBadgeChip(status = effectiveStatus, language = language)
                    }

                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = meta.title(language),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = effectiveRef,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.goldBright
                    )
                    Text(
                        text = "${meta.collectionBook} • ${meta.gradingOrTafsir}",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )

                    if (meta.madhhabNote(language).isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.surface,
                            border = BorderStroke(1.dp, palette.border)
                        ) {
                            Text(
                                text = meta.madhhabNote(language),
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary,
                                modifier = Modifier.padding(10.dp)
                            )
                        }
                    }

                    if (v != null && v.reviewerName.isNotBlank()) {
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = if (language == AppLanguage.BENGALI)
                                "পর্যালোচক: ${v.reviewerName} ${if (v.reviewerCredentials.isNotBlank()) "(${v.reviewerCredentials})" else ""}"
                            else
                                "Reviewed by: ${v.reviewerName} ${if (v.reviewerCredentials.isNotBlank()) "(${v.reviewerCredentials})" else ""}",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary
                        )
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.spacedBy(8.dp)
                    ) {
                        OutlinedButton(
                            onClick = { runCatching { uriHandler.openUri(meta.sourceUrl) } },
                            modifier = Modifier.weight(1f),
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
                        ) {
                            Text(
                                text = meta.publisherName,
                                color = palette.goldBright,
                                style = MaterialTheme.typography.labelMedium
                            )
                            Spacer(modifier = Modifier.width(4.dp))
                            Icon(
                                imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                                contentDescription = null,
                                tint = palette.goldBright,
                                modifier = Modifier.size(14.dp)
                            )
                        }
                        Button(
                            onClick = { activeSheetMeta = meta },
                            modifier = Modifier.weight(1f),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.goldContainer,
                                contentColor = palette.goldBright
                            )
                        ) {
                            Icon(imageVector = Icons.Default.Flag, contentDescription = null, modifier = Modifier.size(14.dp))
                            Spacer(modifier = Modifier.width(4.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI) "রিপোর্ট / বিবরণ" else "Details / Report",
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    }
                }
            }

            item { Spacer(modifier = Modifier.height(20.dp)) }
        }
    }

    activeSheetMeta?.let { meta ->
        SourceAndReportSheet(
            meta = meta,
            verification = verificationMap[meta.contentId],
            overrideEntity = overrides[meta.contentId],
            language = language,
            onSubmitReport = { issueType, note, fix ->
                onSubmitReport(
                    meta.contentId,
                    meta.domain,
                    meta.title(language),
                    issueType,
                    note,
                    fix
                )
            },
            onDismiss = { activeSheetMeta = null }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ReportAndReviewCenterScreen(
    language: AppLanguage,
    editorialPinCode: String,
    reports: List<ContentReportEntity>,
    verifications: List<ContentVerificationEntity>,
    revisions: List<ContentRevisionEntity>,
    onUpdateReportStatus: (Long, String, String) -> Unit,
    onApplyEditorialReview: (
        contentId: String,
        domain: ContentDomain,
        title: String,
        status: VerificationStatus,
        reviewerName: String,
        credentials: String,
        reviewNotes: String,
        reason: String,
        correctedRef: String,
        correctedBn: String,
        correctedEn: String,
        linkedReportId: Long?,
        resolutionStatus: String
    ) -> Unit,
    onUpdateEditorialPin: (String) -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    var selectedTab by remember { mutableIntStateOf(0) }
    var isEditorUnlocked by remember { mutableStateOf(false) }
    var pinInput by remember { mutableStateOf("") }
    var pinError by remember { mutableStateOf(false) }

    // Active editorial dialog state
    var editingReport by remember { mutableStateOf<ContentReportEntity?>(null) }
    var editingVerification by remember { mutableStateOf<ContentVerificationEntity?>(null) }
    var showChangePinDialog by remember { mutableStateOf(false) }

    val dateFormatter = remember { SimpleDateFormat("dd MMM yyyy, HH:mm", Locale.US) }

    Column(modifier = Modifier.fillMaxSize()) {
        NoorSubScreenHeader(
            title = NoorStrings.verificationAndReportsTitle.get(language),
            subtitle = if (language == AppLanguage.BENGALI)
                "ব্যবহারকারীর রিপোর্ট, স্থানীয় সম্পাদকীয় পর্যালোচনা ও সংশোধন ইতিহাস"
            else "User reports, local editorial review & audit history",
            onBack = onBack
        )

        TabRow(
            selectedTabIndex = selectedTab,
            containerColor = palette.surface,
            contentColor = palette.goldBright
        ) {
            Tab(
                selected = selectedTab == 0,
                onClick = { selectedTab = 0 },
                text = { Text("${if (language == AppLanguage.BENGALI) "রিপোর্টসমূহ" else "Reports"} (${reports.size})") }
            )
            Tab(
                selected = selectedTab == 1,
                onClick = { selectedTab = 1 },
                text = { Text(if (language == AppLanguage.BENGALI) "পর্যালোচনা প্যানেল" else "Review Panel") }
            )
            Tab(
                selected = selectedTab == 2,
                onClick = { selectedTab = 2 },
                text = { Text("${if (language == AppLanguage.BENGALI) "ইতিহাস" else "History"} (${revisions.size})") }
            )
        }

        when (selectedTab) {
            0 -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp)
                ) {
                    if (reports.isEmpty()) {
                        item {
                            NoorCard {
                                Text(
                                    text = if (language == AppLanguage.BENGALI)
                                        "এখনো কোনো কনটেন্ট রিপোর্ট জমা দেওয়া হয়নি। কুরআন, হাদিস, দোয়া বা উৎস কেন্দ্র থেকে যেকোনো বিষয়ে 'তথ্য যাচাই / রিপোর্ট' বাটনে ট্যাপ করে রিপোর্ট করতে পারবেন।"
                                    else
                                        "No content reports submitted yet. Tap 'Source & Report' on any Quran ayah, Hadith, Dua, Article, or in Source Center.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }
                    items(reports, key = { it.id }) { report ->
                        NoorCard {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = report.contentTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.weight(1f)
                                )
                                Surface(
                                    shape = RoundedCornerShape(8.dp),
                                    color = palette.goldContainer
                                ) {
                                    Text(
                                        text = report.reportStatus,
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.goldBright,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = ReportIssueType.fromCode(report.issueType).label(language),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.gold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = report.userNote,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary
                            )
                            if (report.suggestedCorrection.isNotBlank()) {
                                Text(
                                    text = "${if (language == AppLanguage.BENGALI) "প্রস্তাবনা" else "Suggested"}: ${report.suggestedCorrection}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary
                                )
                            }
                            if (report.resolutionNote.isNotBlank()) {
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = "${if (language == AppLanguage.BENGALI) "পর্যালোচনা নোট" else "Resolution"}: ${report.resolutionNote}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.goldBright
                                )
                            }
                            Text(
                                text = dateFormatter.format(Date(report.createdAt)),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }

            1 -> {
                if (!isEditorUnlocked) {
                    Column(
                        modifier = Modifier
                            .fillMaxSize()
                            .padding(20.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        NoorCard(containerColor = palette.goldContainer) {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lock, contentDescription = null, tint = palette.goldBright)
                                Spacer(modifier = Modifier.width(8.dp))
                                Text(
                                    text = if (language == AppLanguage.BENGALI)
                                        "স্থানীয় সম্পাদকীয় পর্যালোচনা প্যানেল"
                                    else "Local Editorial Review Panel",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI)
                                    "সতর্কতা ও স্বচ্ছতা: এটি ডিভাইস-ভিত্তিক স্থানীয় পর্যালোচনা টুল (ডিফল্ট পিন: $editorialPinCode)। বিশ্বব্যাপী একাধিক ব্যবহারকারীর জন্য কেন্দ্রীয় সংশোধন ও অনুমোদিত আলেম বোর্ড পরিচালনা করতে রিমোট ব্যাকএন্ড প্রয়োজন।"
                                else
                                    "Transparency Notice: This is an on-device local editorial tool (default PIN: $editorialPinCode). Centralized multi-user moderation and certified scholar board approval require a remote backend.",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textPrimary
                            )
                        }

                        OutlinedTextField(
                            value = pinInput,
                            onValueChange = {
                                pinInput = it
                                pinError = false
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("editorial_pin_input"),
                            label = {
                                Text(if (language == AppLanguage.BENGALI) "সম্পাদকীয় পিন লিখুন" else "Enter Editorial PIN")
                            },
                            isError = pinError,
                            singleLine = true,
                            colors = OutlinedTextFieldDefaults.colors(
                                focusedBorderColor = palette.gold,
                                unfocusedBorderColor = palette.border,
                                focusedTextColor = palette.textPrimary,
                                unfocusedTextColor = palette.textPrimary
                            )
                        )
                        if (pinError) {
                            Text(
                                text = if (language == AppLanguage.BENGALI) "পিন সঠিক নয় (ডিফল্ট: $editorialPinCode)" else "Incorrect PIN",
                                color = MaterialTheme.colorScheme.error,
                                style = MaterialTheme.typography.bodySmall
                            )
                        }
                        Button(
                            onClick = {
                                if (pinInput.trim() == editorialPinCode) {
                                    isEditorUnlocked = true
                                } else {
                                    pinError = true
                                }
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .height(48.dp)
                                .testTag("unlock_editorial_btn"),
                            colors = ButtonDefaults.buttonColors(
                                containerColor = palette.gold,
                                contentColor = palette.background
                            )
                        ) {
                            Icon(Icons.Default.LockOpen, contentDescription = null, modifier = Modifier.size(18.dp))
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(if (language == AppLanguage.BENGALI) "প্যানেল আনলক করুন" else "Unlock Review Panel")
                        }
                    }
                } else {
                    LazyColumn(
                        modifier = Modifier.fillMaxSize(),
                        contentPadding = PaddingValues(16.dp),
                        verticalArrangement = Arrangement.spacedBy(12.dp)
                    ) {
                        item {
                            Row(
                                modifier = Modifier.fillMaxWidth(),
                                horizontalArrangement = Arrangement.SpaceBetween,
                                verticalAlignment = Alignment.CenterVertically
                            ) {
                                Text(
                                    text = if (language == AppLanguage.BENGALI) "অপেক্ষমাণ রিপোর্টসমূহ" else "Open Reports Queue",
                                    style = MaterialTheme.typography.titleMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                TextButton(onClick = { showChangePinDialog = true }) {
                                    Text(if (language == AppLanguage.BENGALI) "পিন পরিবর্তন" else "Change PIN", color = palette.gold)
                                }
                            }
                        }
                        items(reports, key = { "rev_rep_${it.id}" }) { report ->
                            NoorCard {
                                Text(
                                    text = "${report.contentTitle} (${report.reportStatus})",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = report.userNote,
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary
                                )
                                Spacer(modifier = Modifier.height(8.dp))
                                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                                    OutlinedButton(
                                        onClick = { onUpdateReportStatus(report.id, "UNDER_REVIEW", "Marked under editorial review") }
                                    ) {
                                        Text(if (language == AppLanguage.BENGALI) "পর্যালোচনাধীন" else "Under Review", color = palette.gold)
                                    }
                                    Button(
                                        onClick = { editingReport = report },
                                        colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                                    ) {
                                        Icon(Icons.Default.Edit, contentDescription = null, modifier = Modifier.size(16.dp))
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(if (language == AppLanguage.BENGALI) "সংশোধন ও যাচাই" else "Review & Fix")
                                    }
                                }
                            }
                        }

                        item {
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI) "কনটেন্ট যাচাই তালিকা" else "Content Verification Registry",
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        items(verifications.take(40), key = { "ver_${it.contentId}" }) { item ->
                            NoorCard {
                                Row(
                                    modifier = Modifier.fillMaxWidth(),
                                    horizontalArrangement = Arrangement.SpaceBetween,
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Text(
                                        text = item.titleLabel,
                                        style = MaterialTheme.typography.titleSmall,
                                        color = palette.textPrimary,
                                        modifier = Modifier.weight(1f)
                                    )
                                    VerificationBadgeChip(
                                        status = VerificationStatus.fromCode(item.verificationStatus),
                                        language = language
                                    )
                                }
                                if (item.reviewerName.isNotBlank()) {
                                    Text(
                                        text = "${item.reviewerName} • ${item.reviewerCredentials}",
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.textSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.height(8.dp))
                                OutlinedButton(
                                    onClick = { editingVerification = item },
                                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.6f))
                                ) {
                                    Text(if (language == AppLanguage.BENGALI) "স্ট্যাটাস / সংশোধন আপডেট" else "Update Status / Correction", color = palette.goldBright)
                                }
                            }
                        }
                    }
                }
            }

            else -> {
                LazyColumn(
                    modifier = Modifier.fillMaxSize(),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    if (revisions.isEmpty()) {
                        item {
                            NoorCard {
                                Text(
                                    text = if (language == AppLanguage.BENGALI) "এখনো কোনো সংশোধন ইতিহাস নেই।" else "No editorial revisions recorded yet.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = palette.textSecondary
                                )
                            }
                        }
                    }
                    items(revisions, key = { it.id }) { rev ->
                        NoorCard {
                            Row(verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.History, contentDescription = null, tint = palette.gold, modifier = Modifier.size(18.dp))
                                Spacer(modifier = Modifier.width(6.dp))
                                Text(
                                    text = rev.contentTitle,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.height(4.dp))
                            Text(
                                text = "${rev.previousStatus} → ${rev.newStatus}",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.goldBright
                            )
                            Text(
                                text = "${if (language == AppLanguage.BENGALI) "সম্পাদক" else "Editor"}: ${rev.editorName} • ${rev.reason}",
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                            if (rev.correctedReference.isNotBlank()) {
                                Text(
                                    text = "Ref: ${rev.correctedReference}",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textPrimary
                                )
                            }
                            Text(
                                text = dateFormatter.format(Date(rev.editedAt)),
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary
                            )
                        }
                    }
                }
            }
        }
    }

    val targetContent = editingReport?.let {
        Triple(it.contentId, ContentDomain.fromCode(it.contentDomain), it.contentTitle)
    } ?: editingVerification?.let {
        Triple(it.contentId, ContentDomain.fromCode(it.contentDomain), it.titleLabel)
    }

    if (targetContent != null) {
        EditorialReviewDialog(
            language = language,
            contentTitle = targetContent.third,
            onDismiss = {
                editingReport = null
                editingVerification = null
            },
            onSave = { status, reviewer, creds, notes, reason, ref, bn, en ->
                onApplyEditorialReview(
                    targetContent.first,
                    targetContent.second,
                    targetContent.third,
                    status,
                    reviewer,
                    creds,
                    notes,
                    reason,
                    ref,
                    bn,
                    en,
                    editingReport?.id,
                    if (status == VerificationStatus.NEEDS_CORRECTION) "UNDER_REVIEW" else "RESOLVED"
                )
                editingReport = null
                editingVerification = null
            }
        )
    }

    if (showChangePinDialog) {
        var newPin by remember { mutableStateOf(editorialPinCode) }
        AlertDialog(
            onDismissRequest = { showChangePinDialog = false },
            containerColor = palette.surface,
            title = { Text(if (language == AppLanguage.BENGALI) "সম্পাদকীয় পিন পরিবর্তন" else "Update Editorial PIN", color = palette.goldBright) },
            text = {
                OutlinedTextField(
                    value = newPin,
                    onValueChange = { newPin = it },
                    label = { Text(if (language == AppLanguage.BENGALI) "কমপক্ষে ৪ সংখ্যার পিন" else "At least 4 characters") },
                    singleLine = true
                )
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (newPin.trim().length >= 4) {
                            onUpdateEditorialPin(newPin.trim())
                            showChangePinDialog = false
                        }
                    },
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
                ) {
                    Text(if (language == AppLanguage.BENGALI) "সংরক্ষণ" else "Save")
                }
            },
            dismissButton = {
                TextButton(onClick = { showChangePinDialog = false }) {
                    Text(if (language == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                }
            }
        )
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun EditorialReviewDialog(
    language: AppLanguage,
    contentTitle: String,
    onDismiss: () -> Unit,
    onSave: (
        status: VerificationStatus,
        reviewerName: String,
        credentials: String,
        notes: String,
        reason: String,
        correctedRef: String,
        correctedBn: String,
        correctedEn: String
    ) -> Unit
) {
    val palette = LocalNoorPalette.current
    var status by remember { mutableStateOf(VerificationStatus.VERIFIED) }
    var reviewerName by remember { mutableStateOf("") }
    var credentials by remember { mutableStateOf("") }
    var notes by remember { mutableStateOf("") }
    var reason by remember { mutableStateOf("") }
    var correctedRef by remember { mutableStateOf("") }
    var correctedBn by remember { mutableStateOf("") }
    var correctedEn by remember { mutableStateOf("") }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
        title = {
            Text(
                text = contentTitle,
                style = MaterialTheme.typography.titleMedium,
                color = palette.goldBright,
                fontWeight = FontWeight.Bold
            )
        },
        text = {
            LazyColumn(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                item {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(6.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
                        VerificationStatus.entries.forEach { st ->
                            FilterChip(
                                selected = status == st,
                                onClick = { status = st },
                                label = { Text(st.label(language), style = MaterialTheme.typography.labelSmall) }
                            )
                        }
                    }
                }
                item {
                    OutlinedTextField(
                        value = reviewerName,
                        onValueChange = { reviewerName = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "পর্যালোচকের নাম (আবশ্যক)" else "Reviewer Name (Required)") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = credentials,
                        onValueChange = { credentials = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "যোগ্যতা / পরিচয় (যেমন: স্থানীয় সম্পাদক)" else "Role / Credentials") },
                        singleLine = true,
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = reason,
                        onValueChange = { reason = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "সংশোধন বা যাচাইয়ের কারণ" else "Review / Revision Reason") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = notes,
                        onValueChange = { notes = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "পর্যালোচনা নোট" else "Review Notes") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = correctedRef,
                        onValueChange = { correctedRef = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "সংশোধিত সূত্র (ঐচ্ছিক)" else "Updated Reference (Optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = correctedBn,
                        onValueChange = { correctedBn = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "সংশোধিত বাংলা অনুবাদ (ঐচ্ছিক)" else "Updated Bengali Text (Optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
                item {
                    OutlinedTextField(
                        value = correctedEn,
                        onValueChange = { correctedEn = it },
                        label = { Text(if (language == AppLanguage.BENGALI) "সংশোধিত ইংরেজি অনুবাদ (ঐচ্ছিক)" else "Updated English Text (Optional)") },
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
        },
        confirmButton = {
            Button(
                onClick = {
                    if (reviewerName.trim().isNotEmpty()) {
                        onSave(status, reviewerName, credentials, notes, reason, correctedRef, correctedBn, correctedEn)
                    }
                },
                enabled = reviewerName.trim().isNotEmpty(),
                colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = palette.background)
            ) {
                Text(if (language == AppLanguage.BENGALI) "সংরক্ষণ করুন" else "Apply Review")
            }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) {
                Text(if (language == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
            }
        }
    )
}
