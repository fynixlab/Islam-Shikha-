package com.example.data.verified

import com.example.core.i18n.AppLanguage

enum class VerificationStatus(val code: String) {
    VERIFIED("verified"),
    PENDING_REVIEW("pending_review"),
    NEEDS_CORRECTION("needs_correction"),
    UNVERIFIED("unverified");

    fun label(lang: AppLanguage): String = when (this) {
        VERIFIED -> when (lang) {
            AppLanguage.BENGALI -> "যাচাইকৃত (স্থানীয় পর্যালোচনা)"
            AppLanguage.ARABIC -> "مُراجع محلياً"
            AppLanguage.URDU -> "تصدیق شدہ (مقامی نظرثانی)"
            AppLanguage.INDONESIAN -> "Terverifikasi (Tinjauan Lokal)"
            AppLanguage.HINDI -> "सत्यापित (स्थानीय समीक्षा)"
            AppLanguage.TURKISH -> "Doğrulandı (Yerel İnceleme)"
            AppLanguage.PERSIAN -> "تاییدشده (بررسی محلی)"
            AppLanguage.MALAY -> "Disahkan (Semakan Tempatan)"
            AppLanguage.FRENCH -> "Vérifié (Revue locale)"
            AppLanguage.GERMAN -> "Geprüft (Lokale Prüfung)"
            AppLanguage.RUSSIAN -> "Проверено (локально)"
            AppLanguage.CHINESE -> "已审核（本地复核）"
            else -> "Verified (Local Review)"
        }
        PENDING_REVIEW -> when (lang) {
            AppLanguage.BENGALI -> "পর্যালোচনা অপেক্ষমাণ"
            AppLanguage.ARABIC -> "قيد المراجعة"
            AppLanguage.URDU -> "نظرثانی کا منتظر"
            AppLanguage.INDONESIAN -> "Menunggu Tinjauan"
            AppLanguage.HINDI -> "समीक्षा लंबित"
            AppLanguage.TURKISH -> "İnceleme Bekliyor"
            AppLanguage.PERSIAN -> "در انتظار بررسی"
            AppLanguage.MALAY -> "Menunggu Semakan"
            AppLanguage.FRENCH -> "En attente de révision"
            AppLanguage.GERMAN -> "Prüfung ausstehend"
            AppLanguage.RUSSIAN -> "Ожидает проверки"
            AppLanguage.CHINESE -> "待审核"
            else -> "Pending Review"
        }
        NEEDS_CORRECTION -> when (lang) {
            AppLanguage.BENGALI -> "সংশোধন প্রয়োজন"
            AppLanguage.ARABIC -> "يحتاج إلى تصحيح"
            AppLanguage.URDU -> "تصحیح درکار ہے"
            AppLanguage.INDONESIAN -> "Perlu Perbaikan"
            AppLanguage.HINDI -> "सुधार आवश्यक"
            AppLanguage.TURKISH -> "Düzeltme Gerekli"
            AppLanguage.PERSIAN -> "نیازمند اصلاح"
            AppLanguage.MALAY -> "Perlu Pembetulan"
            AppLanguage.FRENCH -> "Correction requise"
            AppLanguage.GERMAN -> "Korrektur erforderlich"
            AppLanguage.RUSSIAN -> "Требует исправления"
            AppLanguage.CHINESE -> "需要纠正"
            else -> "Needs Correction"
        }
        UNVERIFIED -> when (lang) {
            AppLanguage.BENGALI -> "অযাচাইকৃত"
            AppLanguage.ARABIC -> "غير موثق"
            AppLanguage.URDU -> "غیر تصدیق شدہ"
            AppLanguage.INDONESIAN -> "Belum Diverifikasi"
            AppLanguage.HINDI -> "असत्यापित"
            AppLanguage.TURKISH -> "Doğrulanmamış"
            AppLanguage.PERSIAN -> "تاییدنشده"
            AppLanguage.MALAY -> "Belum Disahkan"
            AppLanguage.FRENCH -> "Non vérifié"
            AppLanguage.GERMAN -> "Ungeprüft"
            AppLanguage.RUSSIAN -> "Не проверено"
            AppLanguage.CHINESE -> "未验证"
            else -> "Unverified"
        }
    }

    companion object {
        fun fromCode(code: String?): VerificationStatus =
            entries.firstOrNull { it.code == code } ?: PENDING_REVIEW
    }
}

enum class ContentDomain(val code: String) {
    QURAN("quran"),
    HADITH("hadith"),
    DUA("dua"),
    FIQH("fiqh"),
    ARTICLE("article"),
    STORY("story");

    fun label(lang: AppLanguage): String = when (this) {
        QURAN -> when (lang) {
            AppLanguage.BENGALI -> "কুরআন"
            AppLanguage.ARABIC -> "القرآن"
            else -> "Quran"
        }
        HADITH -> when (lang) {
            AppLanguage.BENGALI -> "হাদিস"
            AppLanguage.ARABIC -> "الحديث"
            else -> "Hadith"
        }
        DUA -> when (lang) {
            AppLanguage.BENGALI -> "দোয়া"
            AppLanguage.ARABIC -> "الدعاء"
            else -> "Dua"
        }
        FIQH -> when (lang) {
            AppLanguage.BENGALI -> "ফিকহ"
            AppLanguage.ARABIC -> "الفقه"
            else -> "Fiqh"
        }
        ARTICLE -> when (lang) {
            AppLanguage.BENGALI -> "প্রবন্ধ"
            AppLanguage.ARABIC -> "مقال"
            else -> "Article"
        }
        STORY -> when (lang) {
            AppLanguage.BENGALI -> "ইসলামিক গল্প"
            AppLanguage.ARABIC -> "قصص"
            else -> "Story"
        }
    }

    companion object {
        fun fromCode(code: String?): ContentDomain =
            entries.firstOrNull { it.code == code } ?: QURAN
    }
}

enum class ReportIssueType(val code: String) {
    WRONG_AYAH_OR_TRANSLATION("wrong_ayah_or_translation"),
    WRONG_HADITH_OR_REFERENCE("wrong_hadith_or_reference"),
    WRONG_ISLAMIC_INFO("wrong_islamic_info"),
    TYPO_OR_FORMATTING("typo_or_formatting");

    fun label(lang: AppLanguage): String = when (this) {
        WRONG_AYAH_OR_TRANSLATION -> when (lang) {
            AppLanguage.BENGALI -> "ভুল আয়াত বা অনুবাদ"
            AppLanguage.ARABIC -> "خطأ في الآية أو الترجمة"
            AppLanguage.URDU -> "غلط آیت یا ترجمہ"
            AppLanguage.INDONESIAN -> "Kesalahan Ayat atau Terjemahan"
            AppLanguage.HINDI -> "गलत आयत या अनुवाद"
            AppLanguage.TURKISH -> "Yanlış Ayet veya Çeviri"
            AppLanguage.PERSIAN -> "خطا در آیه یا ترجمه"
            else -> "Wrong Ayah or Translation"
        }
        WRONG_HADITH_OR_REFERENCE -> when (lang) {
            AppLanguage.BENGALI -> "ভুল হাদিস বা রেফারেন্স"
            AppLanguage.ARABIC -> "خطأ في الحديث أو المرجع"
            AppLanguage.URDU -> "غلط حدیث یا حوالہ"
            AppLanguage.INDONESIAN -> "Kesalahan Hadis atau Referensi"
            AppLanguage.HINDI -> "गलत हदीस या संदर्भ"
            AppLanguage.TURKISH -> "Yanlış Hadis veya Kaynak"
            AppLanguage.PERSIAN -> "خطا در حدیث یا منبع"
            else -> "Wrong Hadith or Reference"
        }
        WRONG_ISLAMIC_INFO -> when (lang) {
            AppLanguage.BENGALI -> "ভুল ইসলামিক তথ্য / মাসআলা"
            AppLanguage.ARABIC -> "معلومة شرعية غير دقيقة"
            AppLanguage.URDU -> "غلط اسلامی معلومات"
            AppLanguage.INDONESIAN -> "Informasi Islam Keliru"
            AppLanguage.HINDI -> "गलत इस्लामी जानकारी"
            AppLanguage.TURKISH -> "Yanlış İslami Bilgi"
            AppLanguage.PERSIAN -> "اطلاعات اسلامی نادرست"
            else -> "Wrong Islamic Information"
        }
        TYPO_OR_FORMATTING -> when (lang) {
            AppLanguage.BENGALI -> "বানান বা বিন্যাসগত ত্রুটি"
            AppLanguage.ARABIC -> "خطأ مطبعي أو تنسيقي"
            AppLanguage.URDU -> "املا یا فارمیٹ کی غلطی"
            AppLanguage.INDONESIAN -> "Salah Ketik / Format"
            AppLanguage.HINDI -> "टाइपिंग या फ़ॉर्मेट त्रुटि"
            AppLanguage.TURKISH -> "Yazım veya Biçim Hatası"
            AppLanguage.PERSIAN -> "خطای نگارشی"
            else -> "Typo or Formatting Issue"
        }
    }

    companion object {
        fun fromCode(code: String?): ReportIssueType =
            entries.firstOrNull { it.code == code } ?: WRONG_ISLAMIC_INFO
    }
}

data class ContentSourceMeta(
    val contentId: String,
    val domain: ContentDomain,
    val titleBn: String,
    val titleEn: String,
    val primaryReference: String,
    val collectionBook: String,
    val gradingOrTafsir: String,
    val publisherName: String,
    val sourceUrl: String,
    val madhhabNoteBn: String = "",
    val madhhabNoteEn: String = "",
    val defaultStatus: VerificationStatus = VerificationStatus.PENDING_REVIEW
) {
    fun title(lang: AppLanguage): String = if (lang == AppLanguage.BENGALI) titleBn else titleEn
    fun madhhabNote(lang: AppLanguage): String = if (lang == AppLanguage.BENGALI) madhhabNoteBn else madhhabNoteEn
}
