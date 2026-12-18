package com.example.ui.screens

import android.content.Intent
import android.widget.Toast
import androidx.activity.compose.BackHandler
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
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.ContentCopy
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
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
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.i18n.AppLanguage
import com.example.data.model.CloudAppConfig
import com.example.data.model.CloudStatus
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess

private val defaultOfflineStatuses: List<CloudStatus> = listOf(
    CloudStatus(
        id = "offline_1",
        titleBn = "সবরের পুরস্কার",
        titleEn = "Reward of Patience",
        bodyBn = "নিশ্চয়ই আল্লাহ ধৈর্যশীলদের সাথে আছেন। জীবনের প্রতিটি কঠিন মুহূর্তে আল্লাহর ওপর ভরসা রাখুন।",
        bodyEn = "Indeed, Allah is with the patient. Place your trust in Allah in every hardship.",
        arabicText = "إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
        category = "quran",
        reference = "Surah Al-Baqarah 2:153",
        active = true
    ),
    CloudStatus(
        id = "offline_2",
        titleBn = "জুম্মার দিনের বিশেষ আমল",
        titleEn = "Blessed Friday Reminder",
        bodyBn = "আজ পবিত্র জুম্মার দিন। সূরা কাহফ তিলাওয়াত করুন এবং প্রিয় নবীজির (সা.) ওপর বেশি বেশি দরুদ পাঠ করুন।",
        bodyEn = "Today is blessed Friday. Recite Surah Al-Kahf and send abundant Salawat upon the Prophet (SAW).",
        arabicText = "اللَّهُمَّ صَلِّ عَلَى مُحَمَّدٍ وَعَلَى آلِ مُحَمَّدٍ",
        category = "jummah",
        reference = "Sunan Abi Dawud 1047",
        active = true
    ),
    CloudStatus(
        id = "offline_3",
        titleBn = "হৃদয়ের প্রশান্তি",
        titleEn = "Peace of the Heart",
        bodyBn = "জেনে রাখো, আল্লাহর জিকিরের মাধ্যমেই অন্তরসমূহ প্রকৃত প্রশান্তি লাভ করে।",
        bodyEn = "Verily, in the remembrance of Allah do hearts find rest.",
        arabicText = "أَلَا بِذِكْرِ اللَّهِ تَطْمَئِنُّ الْقُلُوبُ",
        category = "daily",
        reference = "Surah Ar-Ra'd 13:28",
        active = true
    ),
    CloudStatus(
        id = "offline_4",
        titleBn = "দোয়ার শক্তি",
        titleEn = "Power of Dua",
        bodyBn = "দোয়া হলো ইবাদতের মূল। প্রতিটি ফরজ নামাজের পর মন খুলে আল্লাহর কাছে ক্ষমা ও কল্যাণ প্রার্থনা করুন।",
        bodyEn = "Supplication is the essence of worship. Ask Allah sincerely after every obligatory prayer.",
        arabicText = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً",
        category = "dua",
        reference = "Surah Al-Baqarah 2:201",
        active = true
    )
)

private val statusCategories = listOf(
    "all" to ("সব" to "All"),
    "daily" to ("দৈনিক" to "Daily"),
    "jummah" to ("জুম্মাহ" to "Jummah"),
    "quran" to ("কুরআন" to "Quran"),
    "hadith" to ("হাদিস" to "Hadith"),
    "dua" to ("দোয়া" to "Dua"),
    "reminder" to ("নসিহত" to "Reminder")
)

@Composable
fun IslamicStatusScreen(
    language: AppLanguage,
    isSignedIn: Boolean,
    cloudStatuses: List<CloudStatus>,
    appConfig: CloudAppConfig?,
    onOpenMyProfile: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current
    var selectedCategory by remember { mutableStateOf("all") }

    val mergedStatuses = remember(cloudStatuses, selectedCategory) {
        val all = cloudStatuses + defaultOfflineStatuses
        if (selectedCategory == "all") all
        else all.filter { it.category.equals(selectedCategory, ignoreCase = true) }
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = if (language == AppLanguage.BENGALI) "ইসলামিক স্ট্যাটাস" else "Islamic Status",
            subtitle = if (language == AppLanguage.BENGALI)
                "দৈনিক ইসলামিক স্ট্যাটাস, কুরআন ও হাদিসের বাণী"
            else "Daily Islamic status posts, Quran & Hadith reminders",
            onBack = onBack
        )

        LazyRow(
            contentPadding = PaddingValues(horizontal = 16.dp, vertical = 6.dp),
            horizontalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            items(statusCategories) { (key, labels) ->
                val selected = selectedCategory == key
                Surface(
                    modifier = Modifier
                        .clip(RoundedCornerShape(20.dp))
                        .clickable { selectedCategory = key }
                        .testTag("status_cat_$key"),
                    shape = RoundedCornerShape(20.dp),
                    color = if (selected) palette.gold else palette.card,
                    border = BorderStroke(1.dp, if (selected) palette.gold else palette.border)
                ) {
                    Text(
                        text = if (language == AppLanguage.BENGALI) labels.first else labels.second,
                        style = MaterialTheme.typography.labelLarge,
                        color = if (selected) Color(0xFF0A211C) else palette.textPrimary,
                        fontWeight = FontWeight.SemiBold,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 10.dp)
                    )
                }
            }
        }

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            if (!isSignedIn) {
                item {
                    NoorCard(
                        containerColor = palette.goldContainer,
                        borderColor = palette.gold.copy(alpha = 0.6f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.SpaceBetween
                        ) {
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = if (language == AppLanguage.BENGALI)
                                        "অনলাইন স্ট্যাটাস আপডেট চালু করুন"
                                    else "Enable Live Online Statuses",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = if (language == AppLanguage.BENGALI)
                                        "সেটিংস → মাই প্রোফাইল থেকে Google সাইন ইন করলে অ্যাডমিন থেকে প্রকাশিত নতুন স্ট্যাটাস সরাসরি এখানে পাবেন।"
                                    else "Sign in with Google via Settings → My Profile to receive new published statuses here.",
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textPrimary
                                )
                            }
                            Spacer(modifier = Modifier.width(8.dp))
                            Button(
                                onClick = onOpenMyProfile,
                                colors = ButtonDefaults.buttonColors(
                                    containerColor = palette.gold,
                                    contentColor = Color(0xFF0A211C)
                                )
                            ) {
                                Icon(Icons.Default.Person, contentDescription = null, modifier = Modifier.size(16.dp))
                                Spacer(modifier = Modifier.width(4.dp))
                                Text(
                                    text = if (language == AppLanguage.BENGALI) "প্রোফাইল" else "Profile",
                                    fontWeight = FontWeight.Bold
                                )
                            }
                        }
                    }
                }
            }

            val featured = appConfig?.featuredStatus(language)?.takeIf { it.isNotBlank() }
            if (featured != null) {
                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold
                    ) {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Icon(Icons.Default.AutoAwesome, contentDescription = null, tint = palette.goldBright)
                            Spacer(modifier = Modifier.width(8.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI) "বিশেষ স্ট্যাটাস" else "Featured Status",
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.height(6.dp))
                        Text(
                            text = featured,
                            style = MaterialTheme.typography.bodyLarge,
                            color = palette.textPrimary,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }

            items(mergedStatuses, key = { it.id }) { status ->
                val isCloud = !status.id.startsWith("offline_")
                val title = status.title(language)
                val body = status.body(language)
                NoorCard(modifier = Modifier.testTag("status_card_${status.id}")) {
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
                                    text = status.category.uppercase(),
                                    style = MaterialTheme.typography.labelSmall,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                            if (isCloud) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = StatusSuccess.copy(alpha = 0.16f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.CloudDone,
                                            contentDescription = null,
                                            tint = StatusSuccess,
                                            modifier = Modifier.size(12.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = if (language == AppLanguage.BENGALI) "অনলাইন" else "Live",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = StatusSuccess,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                        Row {
                            IconButton(
                                onClick = {
                                    val shareText = buildString {
                                        append(title).append("\n\n")
                                        if (status.arabicText.isNotBlank()) append(status.arabicText).append("\n\n")
                                        append(body)
                                        if (status.reference.isNotBlank()) append("\n— ").append(status.reference)
                                    }
                                    clipboard.setText(AnnotatedString(shareText))
                                    Toast.makeText(
                                        context,
                                        if (language == AppLanguage.BENGALI) "স্ট্যাটাস কপি হয়েছে" else "Status copied",
                                        Toast.LENGTH_SHORT
                                    ).show()
                                }
                            ) {
                                Icon(Icons.Default.ContentCopy, contentDescription = "Copy Status", tint = palette.gold)
                            }
                            IconButton(
                                onClick = {
                                    val shareText = buildString {
                                        append(title).append("\n\n")
                                        if (status.arabicText.isNotBlank()) append(status.arabicText).append("\n\n")
                                        append(body)
                                        if (status.reference.isNotBlank()) append("\n— ").append(status.reference)
                                    }
                                    val intent = Intent(Intent.ACTION_SEND).apply {
                                        type = "text/plain"
                                        putExtra(Intent.EXTRA_TEXT, shareText)
                                    }
                                    context.startActivity(Intent.createChooser(intent, "Share Islamic Status"))
                                }
                            ) {
                                Icon(Icons.Default.Share, contentDescription = "Share Status", tint = palette.gold)
                            }
                        }
                    }
                    Spacer(modifier = Modifier.height(6.dp))
                    Text(
                        text = title,
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    if (status.arabicText.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = status.arabicText,
                            fontFamily = AmiriFontFamily,
                            fontSize = 20.sp,
                            lineHeight = 32.sp,
                            color = palette.goldBright,
                            textAlign = TextAlign.End,
                            modifier = Modifier.fillMaxWidth()
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = body,
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textPrimary
                    )
                    if (status.reference.isNotBlank()) {
                        Spacer(modifier = Modifier.height(8.dp))
                        Text(
                            text = "— ${status.reference}",
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold
                        )
                    }
                }
            }
        }
    }
}
