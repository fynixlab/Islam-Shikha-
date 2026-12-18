package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.AutoAwesome
import androidx.compose.material.icons.filled.Favorite
import androidx.compose.material.icons.filled.NotificationsActive
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.VolunteerActivism
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.R
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedText
import com.example.data.preferences.UserSettings
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalNoorPalette

private object AboutStrings {
    val headerTitle = LocalizedText("সম্পর্কে", "About", "حول التطبيق")
    val headerSubtitle = LocalizedText("অ্যাপ সম্পর্কে জানুন", "Learn about the app", "تعرّف على التطبيق")

    val appName = LocalizedText("ইসলাম শিক্ষা", "Islam Shikkha", "تعليم الإسلام")
    val appTagline = LocalizedText(
        "সহিহ দ্বীনি শিক্ষা ও ইবাদতের সঙ্গী",
        "Your Companion for Islamic Learning & Worship",
        "رفيقك لتعلّم الإسلام والعبادة"
    )
    val versionLabel = LocalizedText(
        "সংস্করণ ${BuildConfig.VERSION_NAME}",
        "Version ${BuildConfig.VERSION_NAME}",
        "الإصدار ${BuildConfig.VERSION_NAME}"
    )
    val appIntroShort = LocalizedText(
        "আপনার দৈনন্দিন কুরআন, নামাজ, ওজু, হাদিস ও ইসলামিক শিক্ষার বিশ্বস্ত ডিজিটাল সঙ্গী।",
        "Your trusted digital companion for daily Quran, Salah, Wudu, Hadith, and Islamic learning.",
        "رفيقك الرقمي الموثوق للقرآن والصلاة والوضوء والحديث والتعلّم الإسلامي."
    )

    val aboutSectionTitle = LocalizedText("অ্যাপ সম্পর্কে", "About the App", "عن التطبيق")
    val aboutSectionBody = LocalizedText(
        "ইসলাম শিক্ষা একটি সম্পূর্ণ ইসলামিক শিক্ষামূলক অ্যাপ, যেখানে আল-কুরআন, নামাজ ও ওজুর বিস্তারিত নিয়ম, সময়সূচি, সহিহ হাদিস, নবী-সাহাবীদের শিক্ষণীয় ঘটনা, দোয়া এবং ইবাদতের প্রয়োজনীয় দিকনির্দেশনা একসাথে রয়েছে।",
        "Islam Shikkha is a complete Islamic learning app bringing together Al-Quran, detailed Salah and Wudu guides, prayer timings, authentic Hadith, educational stories of the Prophets and Companions, Duas, and essential worship tools.",
        "تعليم الإسلام هو تطبيق إسلامي تعليمي شامل يجمع القرآن الكريم، وأدلة الصلاة والوضوء، ومواقيت الصلاة، والأحاديث الصحيحة، والقصص التربوية للأنبياء والصحابة، والأدعية والأذكار."
    )

    val devSectionTitle = LocalizedText("ডেভেলপার সম্পর্কে", "About Developer", "عن المطوّر")
    val devName = LocalizedText("ফয়সাল ব্রো", "Foysal Bro", "فيصل برو")
    val devRole = LocalizedText("ডেভেলপার", "Developer", "مطوّر التطبيق")
    val devCountry = LocalizedText("বাংলাদেশ", "Bangladesh", "بنغلاديش")

    val featuresTitle = LocalizedText("অ্যাপের বিশেষত্ব", "App Features", "مميزات التطبيق")
    val feature1 = LocalizedText("সম্পূর্ণ আল-কুরআন ও তাফসীর", "Complete Al-Quran & Translation", "القرآن الكريم كاملاً والترجمة")
    val feature2 = LocalizedText("নামাজ, ওজু ও ইফতার-সেহরি সময়সূচি", "Salah, Wudu & Sehri-Iftar Timings", "أدلة الصلاة والوضوء والمواقيت")
    val feature3 = LocalizedText("সহিহ দোয়া ও আমল", "Authentic Dua & Daily Worship", "الأدعية الصحيحة والأعمال")
    val feature4 = LocalizedText("ইসলামিক গল্প ও হাদিস ভাণ্ডার", "Islamic Stories & Hadith Library", "مكتبة القصص الإسلامية والحديث")
    val feature5 = LocalizedText("নামাজের নোটিফিকেশন সুবিধা", "Prayer & Sehri Notifications", "ميزة تنبيهات الصلاة والسحور")

    val thankYouTitle = LocalizedText("ধন্যবাদ", "Thank You", "شكراً لك")
    val thankYouBody = LocalizedText(
        "ইসলাম শিক্ষা অ্যাপ ব্যবহার করার জন্য ধন্যবাদ। আল্লাহ আমাদের সকলকে সহিহ দ্বীনি ইলম অর্জন ও আমল করার তাওফিক দান করুন।",
        "Thank you for using Islam Shikkha. May Allah grant us all beneficial Islamic knowledge and sincere worship.",
        "شكراً لاستخدامك تطبيق تعليم الإسلام. نسأل الله أن يرزقنا العلم النافع والعمل الصالح."
    )

    val developedBy = LocalizedText("Developed By", "Developed By", "تطوير")
}

@Composable
fun AboutScreen(
    settings: UserSettings,
    onBack: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
            .testTag("about_screen")
    ) {
        // Section 1: Header
        NoorSubScreenHeader(
            title = AboutStrings.headerTitle.get(lang),
            subtitle = AboutStrings.headerSubtitle.get(lang),
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            // Section 2: App Information Card
            item {
                NoorCard(
                    containerColor = palette.elevatedCard,
                    borderColor = palette.gold.copy(alpha = 0.55f)
                ) {
                    Column(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalAlignment = Alignment.CenterHorizontally
                    ) {
                        Image(
                            painter = painterResource(id = R.drawable.islam_shikkha_logo_1797499625009),
                            contentDescription = AboutStrings.appName.get(lang),
                            modifier = Modifier
                                .size(86.dp)
                                .clip(RoundedCornerShape(22.dp))
                                .border(1.5.dp, palette.gold.copy(alpha = 0.7f), RoundedCornerShape(22.dp))
                        )
                        Spacer(modifier = Modifier.height(14.dp))
                        Text(
                            text = AboutStrings.appName.get(lang),
                            style = MaterialTheme.typography.headlineSmall,
                            color = palette.goldBright,
                            fontWeight = FontWeight.Bold,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(4.dp))
                        Text(
                            text = AboutStrings.appTagline.get(lang),
                            style = MaterialTheme.typography.bodyMedium,
                            color = palette.textPrimary,
                            textAlign = TextAlign.Center
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                        Surface(
                            shape = RoundedCornerShape(20.dp),
                            color = palette.goldContainer,
                            border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.5f))
                        ) {
                            Text(
                                text = AboutStrings.versionLabel.get(lang),
                                style = MaterialTheme.typography.labelMedium,
                                color = palette.gold,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.padding(horizontal = 14.dp, vertical = 5.dp)
                            )
                        }
                        Spacer(modifier = Modifier.height(10.dp))
                        Text(
                            text = AboutStrings.appIntroShort.get(lang),
                            style = MaterialTheme.typography.bodySmall,
                            color = palette.textSecondary,
                            textAlign = TextAlign.Center
                        )
                    }
                }
            }

            // Section 3: About the App
            item {
                NoorCard {
                    Text(
                        text = AboutStrings.aboutSectionTitle.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.gold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = AboutStrings.aboutSectionBody.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textPrimary
                    )
                }
            }

            // Section 4: Developer Information
            item {
                NoorCard {
                    Text(
                        text = AboutStrings.devSectionTitle.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.gold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(12.dp))
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        // Developer Profile Image Placeholder
                        Box(
                            modifier = Modifier
                                .size(64.dp)
                                .clip(CircleShape)
                                .background(palette.goldContainer)
                                .border(1.5.dp, palette.gold, CircleShape),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.Person,
                                contentDescription = AboutStrings.devName.get(lang),
                                tint = palette.goldBright,
                                modifier = Modifier.size(34.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = AboutStrings.devName.get(lang),
                                style = MaterialTheme.typography.titleLarge,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Spacer(modifier = Modifier.height(4.dp))
                            Row(
                                verticalAlignment = Alignment.CenterVertically,
                                horizontalArrangement = Arrangement.spacedBy(8.dp)
                            ) {
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = palette.goldContainer
                                ) {
                                    Text(
                                        text = AboutStrings.devRole.get(lang),
                                        style = MaterialTheme.typography.labelSmall,
                                        color = palette.gold,
                                        fontWeight = FontWeight.SemiBold,
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 3.dp)
                                    )
                                }
                                Row(verticalAlignment = Alignment.CenterVertically) {
                                    BangladeshFlagIcon(
                                        modifier = Modifier.size(width = 22.dp, height = 14.dp)
                                    )
                                    Spacer(modifier = Modifier.width(6.dp))
                                    Text(
                                        text = AboutStrings.devCountry.get(lang),
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary,
                                        fontWeight = FontWeight.Medium
                                    )
                                }
                            }
                        }
                    }
                }
            }

            // Section 5: App Features (5 items with icons)
            item {
                NoorCard {
                    Text(
                        text = AboutStrings.featuresTitle.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.gold,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    val features = listOf(
                        Icons.AutoMirrored.Filled.MenuBook to AboutStrings.feature1.get(lang),
                        Icons.Default.AccessTime to AboutStrings.feature2.get(lang),
                        Icons.Default.VolunteerActivism to AboutStrings.feature3.get(lang),
                        Icons.Default.AutoAwesome to AboutStrings.feature4.get(lang),
                        Icons.Default.NotificationsActive to AboutStrings.feature5.get(lang)
                    )
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        features.forEach { (icon, title) ->
                            AboutFeatureRow(icon = icon, title = title)
                        }
                    }
                }
            }

            // Section 6: Thank You
            item {
                NoorCard(
                    containerColor = palette.parchmentBg,
                    borderColor = palette.gold.copy(alpha = 0.6f)
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(
                            imageVector = Icons.Default.Favorite,
                            contentDescription = null,
                            tint = Color(0xFF133A31),
                            modifier = Modifier.size(20.dp)
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = AboutStrings.thankYouTitle.get(lang),
                            style = MaterialTheme.typography.titleMedium,
                            color = palette.parchmentText,
                            fontWeight = FontWeight.Bold
                        )
                    }
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = AboutStrings.thankYouBody.get(lang),
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.parchmentText
                    )
                }
            }

            // Section 7: Developer Credit
            item {
                Column(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 8.dp),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = AboutStrings.developedBy.get(lang),
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(2.dp))
                    Text(
                        text = AboutStrings.devName.get(lang),
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun AboutFeatureRow(
    icon: ImageVector,
    title: String
) {
    val palette = LocalNoorPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .background(palette.surface)
            .padding(horizontal = 12.dp, vertical = 10.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        Box(
            modifier = Modifier
                .size(34.dp)
                .clip(RoundedCornerShape(10.dp))
                .background(palette.goldContainer),
            contentAlignment = Alignment.Center
        ) {
            Icon(
                imageVector = icon,
                contentDescription = null,
                tint = palette.gold,
                modifier = Modifier.size(18.dp)
            )
        }
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = title,
            style = MaterialTheme.typography.bodyMedium,
            color = palette.textPrimary,
            fontWeight = FontWeight.Medium
        )
    }
}

@Composable
private fun BangladeshFlagIcon(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.clip(RoundedCornerShape(3.dp))) {
        drawRect(color = Color(0xFF006A4E))
        drawCircle(
            color = Color(0xFFF42A41),
            radius = size.minDimension * 0.32f,
            center = Offset(size.width * 0.45f, size.height * 0.5f)
        )
    }
}
