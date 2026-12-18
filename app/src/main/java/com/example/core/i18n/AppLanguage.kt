package com.example.core.i18n

enum class AppLanguage(
    val code: String,
    val nativeLabel: String,
    val subtitleLabel: String,
    val isRtl: Boolean = false,
    val hasCompleteScripturalTranslation: Boolean = false,
    val shortBadge: String = "Aa"
) {
    BENGALI("bn", "বাংলা", "Bangla (Full Content)", isRtl = false, hasCompleteScripturalTranslation = true, shortBadge = "অ"),
    ENGLISH("en", "English", "English (Full Content)", isRtl = false, hasCompleteScripturalTranslation = true, shortBadge = "Aa"),
    ARABIC("ar", "العربية", "Arabic • RTL (Full Content)", isRtl = true, hasCompleteScripturalTranslation = true, shortBadge = "ع"),
    URDU("ur", "اردو", "Urdu • RTL (UI + Quran/Hadith EN/AR)", isRtl = true, hasCompleteScripturalTranslation = false, shortBadge = "اُ"),
    INDONESIAN("id", "Bahasa Indonesia", "Indonesian (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "ID"),
    HINDI("hi", "हिन्दी", "Hindi (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "अ"),
    TURKISH("tr", "Türkçe", "Turkish (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "TR"),
    PERSIAN("fa", "فارسی", "Persian • RTL (UI + Quran/Hadith EN/AR)", isRtl = true, hasCompleteScripturalTranslation = false, shortBadge = "ف"),
    MALAY("ms", "Bahasa Melayu", "Malay (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "MS"),
    FRENCH("fr", "Français", "French (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "FR"),
    GERMAN("de", "Deutsch", "German (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "DE"),
    RUSSIAN("ru", "Русский", "Russian (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "Я"),
    CHINESE("zh", "简体中文", "Chinese Simplified (UI + Quran/Hadith EN/AR)", isRtl = false, hasCompleteScripturalTranslation = false, shortBadge = "中");

    fun isPersoArabicScript(): Boolean = this == ARABIC || this == URDU || this == PERSIAN

    companion object {
        fun fromCode(code: String?): AppLanguage =
            entries.firstOrNull { it.code == code } ?: BENGALI
    }
}
