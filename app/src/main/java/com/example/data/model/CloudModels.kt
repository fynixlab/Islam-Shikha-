package com.example.data.model

import androidx.annotation.Keep
import com.example.core.i18n.AppLanguage
import com.google.firebase.Timestamp
import com.google.firebase.firestore.DocumentId
import com.google.firebase.firestore.IgnoreExtraProperties
import com.google.firebase.firestore.ServerTimestamp

@Keep
@IgnoreExtraProperties
data class CloudUserProfile(
    @DocumentId val id: String = "",
    val userId: String = "",
    val displayName: String = "",
    val email: String? = null,
    val appLanguage: String = "bn",
    @ServerTimestamp val lastActiveAt: Timestamp? = null,
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
)

@Keep
@IgnoreExtraProperties
data class CloudHadith(
    @DocumentId val id: String = "",
    val categoryKey: String = HadithCategory.CHARACTER.key,
    val arabic: String = "",
    val translationBn: String = "",
    val translationEn: String = "",
    val narratorBn: String = "",
    val narratorEn: String = "",
    val reference: String = "",
    val verificationCode: String = "verified",
    val active: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun toHadithItem(): HadithItem {
        val cat = HadithCategory.entries.firstOrNull { it.key == categoryKey } ?: HadithCategory.CHARACTER
        return HadithItem(
            id = "cloud_$id",
            category = cat,
            arabic = arabic,
            translationBn = translationBn,
            translationEn = translationEn,
            narratorEn = narratorEn,
            narratorBn = narratorBn,
            reference = reference
        )
    }
}

@Keep
@IgnoreExtraProperties
data class CloudStatus(
    @DocumentId val id: String = "",
    val titleBn: String = "",
    val titleEn: String = "",
    val bodyBn: String = "",
    val bodyEn: String = "",
    val arabicText: String = "",
    val category: String = "daily",
    val reference: String = "",
    val active: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun title(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) titleBn else titleEn.ifBlank { titleBn }

    fun body(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) bodyBn else bodyEn.ifBlank { bodyBn }
}

@Keep
@IgnoreExtraProperties
data class CloudSponsor(
    @DocumentId val id: String = "",
    val sponsorName: String = "",
    val titleBn: String = "",
    val titleEn: String = "",
    val descriptionBn: String = "",
    val descriptionEn: String = "",
    val ctaLabelBn: String = "",
    val ctaLabelEn: String = "",
    val targetUrl: String = "",
    val placement: String = "home",
    val active: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun title(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) titleBn else titleEn.ifBlank { titleBn }

    fun description(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) descriptionBn else descriptionEn.ifBlank { descriptionBn }

    fun ctaLabel(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) ctaLabelBn.ifBlank { "দেখুন" }
        else ctaLabelEn.ifBlank { ctaLabelBn.ifBlank { "Learn More" } }

    fun safeHttpsUrl(): String? = targetUrl.trim().takeIf { it.startsWith("https://") }
}

@Keep
@IgnoreExtraProperties
data class CloudNotification(
    @DocumentId val id: String = "",
    val titleBn: String = "",
    val titleEn: String = "",
    val bodyBn: String = "",
    val bodyEn: String = "",
    val category: String = "general",
    val active: Boolean = true,
    val createdBy: String = "",
    @ServerTimestamp val createdAt: Timestamp? = null,
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun title(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) titleBn else titleEn.ifBlank { titleBn }

    fun body(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) bodyBn else bodyEn.ifBlank { bodyBn }
}

@Keep
@IgnoreExtraProperties
data class CloudAppConfig(
    @DocumentId val id: String = "",
    val announcementBn: String = "",
    val announcementEn: String = "",
    val announcementEnabled: Boolean = false,
    val sponsorBannerEnabled: Boolean = true,
    val featuredStatusBn: String = "",
    val featuredStatusEn: String = "",
    val supportEmail: String = "",
    val updatedBy: String = "",
    @ServerTimestamp val updatedAt: Timestamp? = null
) {
    fun announcement(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) announcementBn else announcementEn.ifBlank { announcementBn }

    fun featuredStatus(lang: AppLanguage): String =
        if (lang == AppLanguage.BENGALI) featuredStatusBn else featuredStatusEn.ifBlank { featuredStatusBn }
}
