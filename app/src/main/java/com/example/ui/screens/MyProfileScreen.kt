package com.example.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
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
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Logout
import androidx.compose.material.icons.filled.CloudDone
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Shield
import androidx.compose.material.icons.filled.VerifiedUser
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.credentials.CredentialManager
import com.example.core.auth.GoogleSignInButton
import com.example.core.auth.signOutWithCredentialClear
import com.example.core.i18n.AppLanguage
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusError
import com.example.ui.theme.StatusSuccess
import com.google.firebase.auth.FirebaseUser

@Composable
fun MyProfileScreen(
    language: AppLanguage,
    currentUser: FirebaseUser?,
    onAuthSuccess: () -> Unit,
    onBack: () -> Unit
) {
    BackHandler(onBack = onBack)
    val palette = LocalNoorPalette.current
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val credentialManager = remember(context) { CredentialManager.create(context) }
    var authError by remember { mutableStateOf<String?>(null) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = if (language == AppLanguage.BENGALI) "মাই প্রোফাইল" else "My Profile",
            subtitle = if (language == AppLanguage.BENGALI)
                "গুগল অ্যাকাউন্ট, ক্লাউড সিঙ্ক ও অনলাইন আপডেট"
            else "Google Account, Cloud Sync & Live Updates",
            onBack = onBack
        )

        LazyColumn(
            modifier = Modifier.fillMaxSize(),
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            if (currentUser == null) {
                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.65f)
                    ) {
                        Column(
                            modifier = Modifier.fillMaxWidth(),
                            horizontalAlignment = Alignment.CenterHorizontally
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(72.dp)
                                    .clip(CircleShape)
                                    .background(palette.goldContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Icon(
                                    imageVector = Icons.Default.Person,
                                    contentDescription = null,
                                    tint = palette.goldBright,
                                    modifier = Modifier.size(38.dp)
                                )
                            }
                            Spacer(modifier = Modifier.height(12.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI)
                                    "Google দিয়ে সাইন ইন করুন"
                                else "Sign in with Google",
                                style = MaterialTheme.typography.titleLarge,
                                color = palette.goldBright,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(6.dp))
                            Text(
                                text = if (language == AppLanguage.BENGALI)
                                    "একবার Google অ্যাকাউন্ট দিয়ে সাইন ইন করলে আপনার প্রোফাইল সংরক্ষিত থাকবে এবং অ্যাপের নতুন হাদিস, ইসলামিক স্ট্যাটাস ও অনলাইন আপডেট স্বয়ংক্রিয়ভাবে আপনার ফোনে চলে আসবে।"
                                else "Sign in with Google to save your profile and automatically receive new online Hadiths, Islamic Statuses, and live updates without updating the app.",
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textSecondary,
                                textAlign = TextAlign.Center
                            )
                            Spacer(modifier = Modifier.height(16.dp))
                            GoogleSignInButton(
                                label = if (language == AppLanguage.BENGALI)
                                    "Google দিয়ে সাইন ইন করুন"
                                else "Sign in with Google",
                                onAuthSuccess = {
                                    authError = null
                                    onAuthSuccess()
                                },
                                onAuthError = { msg -> authError = msg }
                            )
                            if (!authError.isNullOrBlank()) {
                                Spacer(modifier = Modifier.height(10.dp))
                                Surface(
                                    shape = RoundedCornerShape(12.dp),
                                    color = StatusError.copy(alpha = 0.14f),
                                    border = BorderStroke(1.dp, StatusError.copy(alpha = 0.5f)),
                                    modifier = Modifier.fillMaxWidth()
                                ) {
                                    Text(
                                        text = authError!!,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = StatusError,
                                        modifier = Modifier.padding(12.dp)
                                    )
                                }
                            }
                        }
                    }
                }

                item {
                    ProfileBenefitCard(
                        icon = Icons.Default.CloudDone,
                        title = if (language == AppLanguage.BENGALI) "অটো অনলাইন হাদিস ও স্ট্যাটাস" else "Automatic Online Hadiths & Status",
                        description = if (language == AppLanguage.BENGALI)
                            "প্লে স্টোর আপডেট ছাড়াই নতুন হাদিস ও ইসলামিক স্ট্যাটাস সরাসরি অ্যাপে পাবেন।"
                        else "Receive new Hadiths and Islamic Statuses inside the app without Play Store updates."
                    )
                }
                item {
                    ProfileBenefitCard(
                        icon = Icons.Default.Shield,
                        title = if (language == AppLanguage.BENGALI) "সুরক্ষিত প্রোফাইল" else "Secure Google Account",
                        description = if (language == AppLanguage.BENGALI)
                            "আপনার নাম ও ইমেইল সম্পূর্ণ নিরাপদে সংরক্ষিত থাকে এবং যেকোনো সময় সাইন আউট করা যায়।"
                        else "Your profile stays private and protected; you can sign out anytime."
                    )
                }
            } else {
                val displayName = currentUser.displayName?.takeIf { it.isNotBlank() }
                    ?: currentUser.email?.substringBefore("@")
                    ?: "User"
                val initial = displayName.firstOrNull()?.uppercaseChar()?.toString() ?: "U"

                item {
                    NoorCard(
                        containerColor = palette.elevatedCard,
                        borderColor = palette.gold.copy(alpha = 0.65f)
                    ) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(62.dp)
                                    .clip(CircleShape)
                                    .background(palette.goldContainer),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = initial,
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = palette.goldBright,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Spacer(modifier = Modifier.width(14.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = displayName,
                                    style = MaterialTheme.typography.titleMedium,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                if (!currentUser.email.isNullOrBlank()) {
                                    Text(
                                        text = currentUser.email!!,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = palette.textSecondary
                                    )
                                }
                                Spacer(modifier = Modifier.height(6.dp))
                                Surface(
                                    shape = RoundedCornerShape(10.dp),
                                    color = StatusSuccess.copy(alpha = 0.16f)
                                ) {
                                    Row(
                                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Icon(
                                            imageVector = Icons.Default.VerifiedUser,
                                            contentDescription = null,
                                            tint = StatusSuccess,
                                            modifier = Modifier.size(14.dp)
                                        )
                                        Spacer(modifier = Modifier.width(4.dp))
                                        Text(
                                            text = if (language == AppLanguage.BENGALI) "ক্লাউড সিঙ্ক সক্রিয়" else "Cloud Sync Active",
                                            style = MaterialTheme.typography.labelSmall,
                                            color = StatusSuccess,
                                            fontWeight = FontWeight.Bold
                                        )
                                    }
                                }
                            }
                        }
                    }
                }

                item {
                    ProfileBenefitCard(
                        icon = Icons.Default.CloudDone,
                        title = if (language == AppLanguage.BENGALI) "ক্লাউড সিঙ্ক সক্রিয় আছে" else "Cloud Sync Enabled",
                        description = if (language == AppLanguage.BENGALI)
                            "নতুন অনলাইন হাদিস ও ইসলামিক স্ট্যাটাস স্বয়ংক্রিয়ভাবে অ্যাপের হাদিস ও ইসলামিক স্ট্যাটাস সেকশনে যুক্ত হবে।"
                        else "New online Hadiths and Islamic Statuses automatically appear in the Hadith and Islamic Status sections."
                    )
                }

                item {
                    OutlinedButton(
                        onClick = {
                            signOutWithCredentialClear(
                                credentialManager = credentialManager,
                                scope = scope
                            )
                        },
                        modifier = Modifier
                            .fillMaxWidth()
                            .defaultMinSize(minHeight = 48.dp)
                            .testTag("profile_sign_out_btn"),
                        border = BorderStroke(1.dp, StatusError.copy(alpha = 0.6f))
                    ) {
                        Icon(
                            imageVector = Icons.AutoMirrored.Filled.Logout,
                            contentDescription = null,
                            tint = StatusError
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        Text(
                            text = if (language == AppLanguage.BENGALI) "সাইন আউট করুন" else "Sign Out",
                            color = StatusError,
                            fontWeight = FontWeight.Bold
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ProfileBenefitCard(
    icon: ImageVector,
    title: String,
    description: String
) {
    val palette = LocalNoorPalette.current
    NoorCard {
        Row(verticalAlignment = Alignment.CenterVertically) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(RoundedCornerShape(12.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = palette.goldBright)
            }
            Spacer(modifier = Modifier.width(12.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleSmall,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = description,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary
                )
            }
        }
    }
}
