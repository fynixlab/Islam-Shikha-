package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.OpenInNew
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material.icons.filled.Warning
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedButton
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
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalUriHandler
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.verified.ContentSourceMeta
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import com.example.ui.theme.LocalNoorPalette

@Composable
fun VerificationBadgeChip(
    status: VerificationStatus,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val palette = LocalNoorPalette.current
    val (bg, fg, icon) = when (status) {
        VerificationStatus.VERIFIED -> Triple(
            Color(0xFF1A3A2A),
            Color(0xFF7BE0A2),
            Icons.Default.VerifiedUser
        )
        VerificationStatus.PENDING_REVIEW -> Triple(
            palette.goldContainer,
            palette.goldBright,
            Icons.Default.Info
        )
        VerificationStatus.NEEDS_CORRECTION -> Triple(
            Color(0xFF42221D),
            Color(0xFFFF9E8A),
            Icons.Default.Warning
        )
        VerificationStatus.UNVERIFIED -> Triple(
            palette.surface,
            palette.textSecondary,
            Icons.Default.Info
        )
    }

    Surface(
        modifier = modifier,
        shape = RoundedCornerShape(10.dp),
        color = bg,
        border = BorderStroke(1.dp, fg.copy(alpha = 0.45f))
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 9.dp, vertical = 4.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(5.dp)
        ) {
            Icon(imageVector = icon, contentDescription = null, tint = fg, modifier = Modifier.size(14.dp))
            Text(
                text = status.label(language),
                style = MaterialTheme.typography.labelSmall,
                color = fg,
                fontWeight = FontWeight.SemiBold
            )
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
fun SourceAndReportSheet(
    meta: ContentSourceMeta,
    verification: ContentVerificationEntity?,
    overrideEntity: ContentOverrideEntity?,
    language: AppLanguage,
    onSubmitReport: (ReportIssueType, String, String) -> Unit,
    onDismiss: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val uriHandler = LocalUriHandler.current
    val activeStatus = VerificationStatus.fromCode(verification?.verificationStatus ?: meta.defaultStatus.code)
    val effectiveRef = overrideEntity?.correctedReference?.takeIf { it.isNotBlank() } ?: meta.primaryReference

    var showReportForm by remember { mutableStateOf(false) }
    var issueType by remember { mutableStateOf(ReportIssueType.WRONG_AYAH_OR_TRANSLATION) }
    var userNote by remember { mutableStateOf("") }
    var suggestedFix by remember { mutableStateOf("") }
    var submittedConfirmation by remember { mutableStateOf(false) }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
        contentColor = palette.textPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 8.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Text(
                    text = if (language == AppLanguage.BENGALI) "উৎস, যাচাই ও সংশোধন" else "Source, Verification & Report",
                    style = MaterialTheme.typography.titleLarge,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                VerificationBadgeChip(status = activeStatus, language = language)
            }

            NoorCard(containerColor = palette.card) {
                Text(
                    text = meta.title(language),
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = if (language == AppLanguage.BENGALI) "মূল সূত্র (Primary Reference): $effectiveRef"
                    else "Primary Reference: $effectiveRef",
                    style = MaterialTheme.typography.bodyMedium,
                    color = palette.gold
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = if (language == AppLanguage.BENGALI) "গ্রন্থ / সংকলন: ${meta.collectionBook}"
                    else "Collection: ${meta.collectionBook}",
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary
                )
                Text(
                    text = if (language == AppLanguage.BENGALI) "মান / তাফসীর: ${meta.gradingOrTafsir}"
                    else "Grade / Notes: ${meta.gradingOrTafsir}",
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
                Spacer(modifier = Modifier.height(10.dp))
                OutlinedButton(
                    onClick = { runCatching { uriHandler.openUri(meta.sourceUrl) } },
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.65f)),
                    modifier = Modifier.testTag("open_external_source_btn")
                ) {
                    Text(
                        text = if (language == AppLanguage.BENGALI) "${meta.publisherName}-এ দেখুন"
                        else "View on ${meta.publisherName}",
                        color = palette.goldBright
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Icon(
                        imageVector = Icons.AutoMirrored.Filled.OpenInNew,
                        contentDescription = null,
                        tint = palette.goldBright,
                        modifier = Modifier.size(16.dp)
                    )
                }
            }

            // Verification Transparency Notice
            NoorCard(containerColor = palette.card) {
                Text(
                    text = if (language == AppLanguage.BENGALI) "যাচাই অবস্থা ও স্বচ্ছতা" else "Verification Record & Transparency",
                    style = MaterialTheme.typography.titleSmall,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                Spacer(modifier = Modifier.height(4.dp))
                if (verification != null && verification.reviewerName.isNotBlank()) {
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "পর্যালোচক: ${verification.reviewerName}" +
                                if (verification.reviewerCredentials.isNotBlank()) " (${verification.reviewerCredentials})" else ""
                        else
                            "Reviewer: ${verification.reviewerName}" +
                                if (verification.reviewerCredentials.isNotBlank()) " (${verification.reviewerCredentials})" else "",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textPrimary
                    )
                    if (verification.reviewNotes.isNotBlank()) {
                        Text(
                            text = verification.reviewNotes,
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                    }
                } else {
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "এই বিষয়টি এখনো কোনো স্থানীয় সম্পাদক বা অনুমোদিত আলেম বোর্ড দ্বারা চূড়ান্তভাবে 'যাচাইকৃত' চিহ্নিত করা হয়নি। প্রাথমিক সূত্র যুক্ত আছে।"
                        else
                            "This item has not yet been marked Verified by a local editor or external scholar board. Primary citation metadata is shown above.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                }
            }

            HorizontalDivider(color = palette.border)

            if (submittedConfirmation) {
                Surface(
                    shape = RoundedCornerShape(12.dp),
                    color = Color(0xFF1A3A2A),
                    border = BorderStroke(1.dp, Color(0xFF7BE0A2))
                ) {
                    Text(
                        text = if (language == AppLanguage.BENGALI)
                            "আপনার রিপোর্ট সংরক্ষিত হয়েছে (Pending Review)। মূল পাঠ স্বয়ংক্রিয়ভাবে পরিবর্তন করা হয়নি; পর্যালোচনার পর সংশোধন করা হবে।"
                        else
                            "Report submitted (Pending Review). Live Islamic text is never modified automatically until editorial review.",
                        style = MaterialTheme.typography.bodySmall,
                        color = Color(0xFF7BE0A2),
                        modifier = Modifier.padding(12.dp)
                    )
                }
            } else if (!showReportForm) {
                Button(
                    onClick = { showReportForm = true },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("toggle_report_form_btn"),
                    colors = ButtonDefaults.buttonColors(
                        containerColor = palette.goldContainer,
                        contentColor = palette.goldBright
                    )
                ) {
                    Icon(imageVector = Icons.Default.Flag, contentDescription = null, modifier = Modifier.size(18.dp))
                    Spacer(modifier = Modifier.width(8.dp))
                    Text(
                        text = if (language == AppLanguage.BENGALI) "তথ্যে ভুল পেলে রিপোর্ট করুন"
                        else "Report Inaccuracy / Request Verification"
                    )
                }
            } else {
                Text(
                    text = if (language == AppLanguage.BENGALI) "সমস্যার ধরন নির্বাচন করুন" else "Select Issue Type",
                    style = MaterialTheme.typography.titleSmall,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold
                )
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(8.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    ReportIssueType.entries.forEach { type ->
                        val selected = issueType == type
                        FilterChip(
                            selected = selected,
                            onClick = { issueType = type },
                            label = { Text(type.label(language), style = MaterialTheme.typography.labelSmall) },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = palette.gold,
                                selectedLabelColor = palette.background
                            )
                        )
                    }
                }
                OutlinedTextField(
                    value = userNote,
                    onValueChange = { userNote = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(if (language == AppLanguage.BENGALI) "কী ভুল বা সংশোধন প্রয়োজন?" else "Describe the issue")
                    },
                    minLines = 2,
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.gold,
                        unfocusedBorderColor = palette.border,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary
                    )
                )
                OutlinedTextField(
                    value = suggestedFix,
                    onValueChange = { suggestedFix = it },
                    modifier = Modifier.fillMaxWidth(),
                    label = {
                        Text(if (language == AppLanguage.BENGALI) "সঠিক সূত্র বা প্রস্তাবনা (ঐচ্ছিক)" else "Suggested reference / fix (optional)")
                    },
                    colors = OutlinedTextFieldDefaults.colors(
                        focusedBorderColor = palette.gold,
                        unfocusedBorderColor = palette.border,
                        focusedTextColor = palette.textPrimary,
                        unfocusedTextColor = palette.textPrimary
                    )
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    OutlinedButton(
                        onClick = { showReportForm = false },
                        modifier = Modifier.weight(1f)
                    ) {
                        Text(if (language == AppLanguage.BENGALI) "বাতিল" else "Cancel", color = palette.textSecondary)
                    }
                    Button(
                        onClick = {
                            if (userNote.trim().isNotEmpty()) {
                                onSubmitReport(issueType, userNote.trim(), suggestedFix.trim())
                                submittedConfirmation = true
                            }
                        },
                        enabled = userNote.trim().isNotEmpty(),
                        modifier = Modifier
                            .weight(1f)
                            .testTag("submit_content_report_btn"),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = palette.gold,
                            contentColor = palette.background
                        )
                    ) {
                        Text(if (language == AppLanguage.BENGALI) "রিপোর্ট জমা দিন" else "Submit Report")
                    }
                }
            }
            Spacer(modifier = Modifier.height(16.dp))
        }
    }
}
