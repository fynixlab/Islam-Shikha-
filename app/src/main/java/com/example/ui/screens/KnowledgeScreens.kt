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
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Flag
import androidx.compose.material.icons.filled.Search
import androidx.compose.material.icons.filled.Share
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VolumeUp
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.model.IslamicArticleItem
import com.example.data.preferences.UserSettings
import com.example.data.verified.AsmaulHusnaCatalog
import com.example.data.verified.ContentDomain
import com.example.data.verified.ContentSourceMeta
import com.example.data.verified.ReportIssueType
import com.example.data.verified.RuqyahAndArticlesCatalog
import com.example.data.verified.VerificationStatus
import com.example.data.verified.VerifiedSourceRegistry
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.components.SourceAndReportSheet
import com.example.ui.components.VerificationBadgeChip
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import java.util.Locale

@Composable
fun AsmaulHusnaScreen(
    settings: UserSettings,
    onBack: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var query by remember { mutableStateOf("") }
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                instance?.language = Locale.forLanguageTag("ar")
                ttsReady = true
            }
        }
        instance
    }
    DisposableEffect(tts) {
        onDispose { tts.stop(); tts.shutdown() }
    }

    val items = remember(query) {
        if (query.isBlank()) AsmaulHusnaCatalog.names
        else AsmaulHusnaCatalog.names.filter { n ->
            n.arabic.contains(query) ||
                n.transliterationBn.contains(query, ignoreCase = true) ||
                n.transliterationEn.contains(query, ignoreCase = true) ||
                n.meaningBn.contains(query, ignoreCase = true) ||
                n.meaningEn.contains(query, ignoreCase = true) ||
                n.number.toString() == query.trim()
        }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "আসমাউল হুসনা (৯৯ নাম)"
                AppLanguage.ENGLISH -> "Asmaul Husna (99 Names)"
                AppLanguage.ARABIC -> "أسماء الله الحسنى (٩٩)"
                else -> "Asmaul Husna (99 Names)"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "আল্লাহ তাআলার ৯৯টি সুন্দরতম নাম ও অর্থ"
                AppLanguage.ENGLISH -> "The 99 Beautiful Names of Allah"
                AppLanguage.ARABIC -> "ولله الأسماء الحسنى فادعوه بها"
                else -> "The 99 Beautiful Names of Allah"
            },
            onBack = onBack
        )

        OutlinedTextField(
            value = query,
            onValueChange = { query = it },
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 16.dp)
                .testTag("asmaul_husna_search"),
            singleLine = true,
            placeholder = {
                Text(
                    when (lang) {
                        AppLanguage.BENGALI -> "নাম, অর্থ বা নম্বর খুঁজুন..."
                        AppLanguage.ENGLISH -> "Search name, meaning, or number..."
                        AppLanguage.ARABIC -> "ابحث عن اسم أو رقم..."
                        else -> "Search name, meaning, or number..."
                    }
                )
            },
            leadingIcon = { Icon(Icons.Default.Search, contentDescription = null, tint = palette.gold) },
            shape = RoundedCornerShape(16.dp),
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = palette.gold,
                unfocusedBorderColor = palette.border,
                focusedContainerColor = palette.card,
                unfocusedContainerColor = palette.card
            )
        )

        Spacer(modifier = Modifier.height(10.dp))

        LazyColumn(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            items(items, key = { it.number }) { name ->
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(42.dp)
                                .clip(CircleShape)
                                .background(palette.goldContainer)
                                .border(1.dp, palette.gold.copy(alpha = 0.6f), CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${name.number}",
                                style = MaterialTheme.typography.labelLarge,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = if (lang == AppLanguage.ENGLISH) name.transliterationEn else name.transliterationBn,
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = if (lang == AppLanguage.ENGLISH) name.meaningEn else name.meaningBn,
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Text(
                            text = name.arabic,
                            fontFamily = AmiriFontFamily,
                            fontSize = 24.sp,
                            color = palette.goldBright
                        )
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.End
                    ) {
                        IconButton(
                            onClick = {
                                if (ttsReady) {
                                    tts.speak(name.arabic, TextToSpeech.QUEUE_FLUSH, null, "asma_${name.number}")
                                }
                            }
                        ) {
                            Icon(Icons.Default.VolumeUp, contentDescription = "Pronounce Arabic", tint = palette.gold)
                        }
                        IconButton(
                            onClick = {
                                val text = "${name.number}. ${name.arabic} (${name.transliterationBn} / ${name.transliterationEn}) - ${name.meaningBn}"
                                clipboard.setText(AnnotatedString(text))
                                Toast.makeText(
                                    context,
                                    if (lang == AppLanguage.BENGALI) "কপি করা হয়েছে" else "Copied",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy Name", tint = palette.textSecondary)
                        }
                        IconButton(
                            onClick = {
                                val shareText = "${name.number}. ${name.arabic}\n${name.transliterationBn} (${name.transliterationEn})\n${name.meaningBn} • ${name.meaningEn}"
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, shareText)
                                }
                                context.startActivity(Intent.createChooser(intent, "Share"))
                            }
                        ) {
                            Icon(Icons.Default.Share, contentDescription = "Share Name", tint = palette.textSecondary)
                        }
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}

@Composable
fun RuqyahScreen(
    settings: UserSettings,
    onBack: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var ttsReady by remember { mutableStateOf(false) }
    val tts = remember(context) {
        var instance: TextToSpeech? = null
        instance = TextToSpeech(context) { status ->
            if (status == TextToSpeech.SUCCESS) {
                instance?.language = Locale.forLanguageTag("ar")
                ttsReady = true
            }
        }
        instance
    }
    DisposableEffect(tts) {
        onDispose { tts.stop(); tts.shutdown() }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "রুকইয়াহ শারইয়াহ"
                AppLanguage.ENGLISH -> "Ruqyah Shariah"
                AppLanguage.ARABIC -> "الرقية الشرعية"
                else -> "Ruqyah Shariah"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "কুরআন ও সহীহ সুন্নাহ ভিত্তিক মাসনুন রুকইয়াহ"
                AppLanguage.ENGLISH -> "Authentic Healing & Protection from Quran & Sunnah"
                AppLanguage.ARABIC -> "الرقية الشرعية من القرآن والسنة الصحيحة"
                else -> "Authentic Healing & Protection from Quran & Sunnah"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold.copy(alpha = 0.5f)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Shield, contentDescription = null, tint = palette.goldBright)
                        Spacer(modifier = Modifier.width(10.dp))
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> "শির্ক ও তাবিজ-কবজমুক্ত বিশুদ্ধ রুকইয়াহ। আল্লাহর ওপর পূর্ণ ভরসা রেখে নিজের বা পরিবারের ওপর পড়ে ফুঁ দিন।"
                                AppLanguage.ENGLISH -> "Pure Quranic & Prophetic Ruqyah free from superstition. Recite with sincere reliance on Allah."
                                AppLanguage.ARABIC -> "رقية شرعية خالصة من القرآن والسنة مع التوكل على الله."
                                else -> "Pure Quranic & Prophetic Ruqyah free from superstition. Recite with sincere reliance on Allah."
                            },
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary
                        )
                    }
                }
            }

            items(RuqyahAndArticlesCatalog.ruqyahItems, key = { it.id }) { item ->
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = when (lang) {
                                AppLanguage.BENGALI -> item.titleBn
                                AppLanguage.ENGLISH -> item.titleEn
                                AppLanguage.ARABIC -> item.titleAr
                                else -> item.titleEn
                            },
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold,
                            modifier = Modifier.weight(1f)
                        )
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.goldContainer
                        ) {
                            Text(
                                text = item.repeatHintBn,
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.goldBright,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                    }

                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = item.arabic,
                        fontFamily = AmiriFontFamily,
                        fontSize = 23.sp,
                        lineHeight = 38.sp,
                        color = palette.textPrimary,
                        textAlign = TextAlign.End,
                        modifier = Modifier.fillMaxWidth()
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (lang == AppLanguage.ENGLISH) item.transliterationEn else item.transliterationBn,
                        style = MaterialTheme.typography.bodySmall,
                        fontStyle = FontStyle.Italic,
                        color = palette.gold
                    )
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = if (lang == AppLanguage.ENGLISH) item.translationEn else item.translationBn,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textPrimary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = item.reference,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary,
                            modifier = Modifier.weight(1f)
                        )
                        Row {
                            IconButton(
                                onClick = {
                                    if (ttsReady) {
                                        tts.speak(item.arabic, TextToSpeech.QUEUE_FLUSH, null, item.id)
                                    }
                                }
                            ) {
                                Icon(Icons.Default.VolumeUp, contentDescription = "Listen Arabic", tint = palette.gold)
                            }
                            IconButton(
                                onClick = {
                                    val txt = "${item.titleBn}\n\n${item.arabic}\n\n${item.transliterationBn}\n\n${item.translationBn}\n[${item.reference}]"
                                    clipboard.setText(AnnotatedString(txt))
                                    Toast.makeText(
                                        context,
                                        if (lang == AppLanguage.BENGALI) "রুকইয়াহ কপি হয়েছে" else "Copied",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy", tint = palette.textSecondary)
                            }
                            IconButton(
                                onClick = {
                                    val txt = "${item.titleBn}\n\n${item.arabic}\n\n${item.translationBn}\n[${item.reference}]"
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, txt)
                                    }
                                    context.startActivity(Intent.createChooser(intent, "Share Ruqyah"))
                                }
                            ) {
                                Icon(Icons.Default.Share, contentDescription = "Share", tint = palette.textSecondary)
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
fun IslamicArticlesScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    verifications: List<ContentVerificationEntity> = emptyList(),
    overrides: Map<String, ContentOverrideEntity> = emptyMap(),
    onSubmitReport: (String, ContentDomain, String, ReportIssueType, String, String) -> Unit = { _, _, _, _, _, _ -> }
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    val verificationMap = remember(verifications) { verifications.associateBy { it.contentId } }
    var selectedArticle by remember { mutableStateOf<IslamicArticleItem?>(null) }
    var activeSourceMeta by remember { mutableStateOf<ContentSourceMeta?>(null) }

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

    if (selectedArticle != null) {
        BackHandler { selectedArticle = null }
        val art = selectedArticle!!
        val artMeta = remember(art.id) {
            VerifiedSourceRegistry.resolveForItem(
                contentId = art.id,
                domain = ContentDomain.ARTICLE,
                titleBn = art.titleBn,
                titleEn = art.titleEn,
                rawReference = art.references
            )
        }
        val artVer = verificationMap[art.id]
        val artOverride = overrides[art.id]
        val effectiveRef = artOverride?.correctedReference?.takeIf { it.isNotBlank() } ?: art.references
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(palette.background)
        ) {
            NoorSubScreenHeader(
                title = if (lang == AppLanguage.ENGLISH) art.titleEn else art.titleBn,
                subtitle = "${if (lang == AppLanguage.ENGLISH) art.categoryEn else art.categoryBn} • ${art.readMinutes} min",
                onBack = { selectedArticle = null },
                trailingAction = {
                    Row {
                        IconButton(onClick = { activeSourceMeta = artMeta }) {
                            Icon(Icons.Default.Flag, contentDescription = "Source & Report", tint = palette.gold)
                        }
                        IconButton(
                            onClick = {
                                val text = "${art.titleBn}\n\n${art.bodyBn}\n\nসূত্র: $effectiveRef"
                                clipboard.setText(AnnotatedString(text))
                                Toast.makeText(
                                    context,
                                    if (lang == AppLanguage.BENGALI) "প্রবন্ধ কপি হয়েছে" else "Article copied",
                                    Toast.LENGTH_SHORT
                                ).show()
                            }
                        ) {
                            Icon(Icons.Default.ContentCopy, contentDescription = "Copy Article", tint = palette.gold)
                        }
                        IconButton(
                            onClick = {
                                val text = "${art.titleBn}\n\n${art.bodyBn}\n\nসূত্র: $effectiveRef"
                                val intent = Intent(Intent.ACTION_SEND).apply {
                                    type = "text/plain"
                                    putExtra(Intent.EXTRA_TEXT, text)
                                }
                                context.startActivity(Intent.createChooser(intent, "Share Article"))
                            }
                        ) {
                            Icon(Icons.Default.Share, contentDescription = "Share Article", tint = palette.gold)
                        }
                    }
                }
            )
            LazyColumn(
                contentPadding = PaddingValues(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                item {
                    VerificationBadgeChip(
                        status = VerificationStatus.fromCode(artVer?.verificationStatus ?: artMeta.defaultStatus.code),
                        language = lang
                    )
                }
                item {
                    NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold.copy(alpha = 0.45f)) {
                        Text(
                            text = if (lang == AppLanguage.ENGLISH) art.summaryEn else art.summaryBn,
                            style = MaterialTheme.typography.titleSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.SemiBold
                        )
                    }
                }
                item {
                    NoorCard {
                        Text(
                            text = if (lang == AppLanguage.ENGLISH) art.bodyEn else art.bodyBn,
                            style = MaterialTheme.typography.bodyLarge,
                            color = palette.textPrimary,
                            lineHeight = 26.sp
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.goldContainer
                        ) {
                            Text(
                                text = "তথ্যসূত্র: $effectiveRef",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.goldBright,
                                modifier = Modifier.fillMaxWidth().padding(10.dp)
                            )
                        }
                    }
                }
            }
        }
        return
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = when (lang) {
                AppLanguage.BENGALI -> "নির্বাচিত ইসলামিক প্রবন্ধ"
                AppLanguage.ENGLISH -> "Selected Islamic Articles"
                AppLanguage.ARABIC -> "مقالات إسلامية مختارة"
                else -> "Selected Islamic Articles"
            },
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "কুরআন ও সহীহ হাদিসের আলোকে শিক্ষণীয় প্রবন্ধ"
                AppLanguage.ENGLISH -> "Authentic Islamic Knowledge & Reflections"
                AppLanguage.ARABIC -> "مقالات نافعة في ضوء الكتاب والسنة"
                else -> "Authentic Islamic Knowledge & Reflections"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            items(RuqyahAndArticlesCatalog.articles, key = { it.id }) { art ->
                NoorCard(
                    onClick = { selectedArticle = art },
                    modifier = Modifier.testTag("article_${art.id}")
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = palette.goldContainer
                        ) {
                            Text(
                                text = if (lang == AppLanguage.ENGLISH) art.categoryEn else art.categoryBn,
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.goldBright,
                                modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                            )
                        }
                        Text(
                            text = "${art.readMinutes} min",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.textSecondary
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = if (lang == AppLanguage.ENGLISH) art.titleEn else art.titleBn,
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = if (lang == AppLanguage.ENGLISH) art.summaryEn else art.summaryBn,
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Text(
                            text = art.references,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold,
                            modifier = Modifier.weight(1f)
                        )
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
                            contentDescription = "Read Article",
                            tint = palette.gold
                        )
                    }
                }
            }
            item { Spacer(modifier = Modifier.height(16.dp)) }
        }
    }
}
