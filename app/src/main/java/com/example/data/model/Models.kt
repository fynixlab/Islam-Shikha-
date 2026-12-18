package com.example.data.model

import com.example.core.i18n.AppLanguage

enum class ThemeMode(val key: String) {
    DARK("dark"),
    LIGHT("light"),
    SYSTEM("system"),
    MADINAH_GREEN("madinah_green"),
    MAKKAH_ROYAL("makkah_royal"),
    ANDALUS_SAPPHIRE("andalus_sapphire");

    companion object {
        fun fromKey(key: String?): ThemeMode =
            entries.firstOrNull { it.key == key } ?: MAKKAH_ROYAL
    }
}

enum class CalculationMethod(
    val key: String,
    val titleEn: String,
    val titleBn: String,
    val titleAr: String,
    val fajrAngle: Double,
    val ishaAngle: Double,
    val ishaMinutesAfterMaghrib: Int? = null
) {
    KARACHI_BD(
        key = "karachi_bd",
        titleEn = "Islamic Foundation BD / Karachi (18° / 18°)",
        titleBn = "ইসলামিক ফাউন্ডেশন বাংলাদেশ / করাচি (১৮°)",
        titleAr = "جامعة العلوم الإسلامية كراتشي / بنغلاديش",
        fajrAngle = 18.0,
        ishaAngle = 18.0
    ),
    MWL(
        key = "mwl",
        titleEn = "Muslim World League (18° / 17°)",
        titleBn = "মুসলিম ওয়ার্ল্ড লিগ (১৮° / ১৭°)",
        titleAr = "رابطة العالم الإسلامي",
        fajrAngle = 18.0,
        ishaAngle = 17.0
    ),
    UMM_AL_QURA(
        key = "umm_al_qura",
        titleEn = "Umm al-Qura, Makkah (18.5° / 90m)",
        titleBn = "উম্মুল কুরা, মক্কা (১৮.৫° / ৯০ মি.)",
        titleAr = "أم القرى - مكة المكرمة",
        fajrAngle = 18.5,
        ishaAngle = 0.0,
        ishaMinutesAfterMaghrib = 90
    ),
    ISNA(
        key = "isna",
        titleEn = "ISNA North America (15° / 15°)",
        titleBn = "ইসনা উত্তর আমেরিকা (১৫° / ১৫°)",
        titleAr = "الجمعية الإسلامية لأمريكا الشمالية",
        fajrAngle = 15.0,
        ishaAngle = 15.0
    ),
    EGYPT(
        key = "egypt",
        titleEn = "Egyptian General Authority (19.5° / 17.5°)",
        titleBn = "মিশরীয় সাধারণ কর্তৃপক্ষ (১৯.৫° / ১৭.৫°)",
        titleAr = "الهيئة المصرية العامة للمساحة",
        fajrAngle = 19.5,
        ishaAngle = 17.5
    );

    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> titleBn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> titleAr
        else -> titleEn
    }

    companion object {
        fun fromKey(key: String?): CalculationMethod =
            entries.firstOrNull { it.key == key } ?: KARACHI_BD
    }
}

enum class AsrMethod(val key: String, val factor: Int, val labelEn: String, val labelBn: String, val labelAr: String) {
    HANAFI("hanafi", 2, "Hanafi (Shadow 2x)", "হানাফি (ছায়া ২ গুণ)", "الحنفي"),
    SHAFI("shafi", 1, "Shafi / Standard (Shadow 1x)", "শাফেয়ী / সাধারণ (ছায়া ১ গুণ)", "الشافعي / الجمهور");

    fun label(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> labelBn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> labelAr
        else -> labelEn
    }

    companion object {
        fun fromKey(key: String?): AsrMethod =
            entries.firstOrNull { it.key == key } ?: HANAFI
    }
}

data class CityLocation(
    val id: String,
    val nameEn: String,
    val nameBn: String,
    val nameAr: String,
    val countryEn: String,
    val countryBn: String,
    val countryAr: String,
    val latitude: Double,
    val longitude: Double,
    val timeZoneOffsetHours: Double,
    val isBangladesh: Boolean
) {
    fun displayName(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> "$nameBn, $countryBn"
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> "$nameAr، $countryAr"
        else -> "$nameEn, $countryEn"
    }

    fun shortName(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> nameBn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> nameAr
        else -> nameEn
    }
}

data class DailyPrayerTimes(
    val dateLabel: String,
    val sehriEndMinutes: Int,
    val fajrMinutes: Int,
    val sunriseMinutes: Int,
    val dhuhrMinutes: Int,
    val asrMinutes: Int,
    val maghribMinutes: Int,
    val iftarMinutes: Int,
    val ishaMinutes: Int,
    val sunsetMinutes: Int = maghribMinutes
)

data class RamadanDaySchedule(
    val ramadanDay: Int,
    val gregorianDateLabel: String,
    val hijriLabel: String,
    val times: DailyPrayerTimes,
    val isToday: Boolean = false
)

enum class RevelationType {
    MAKKI, MADANI
}

data class SurahInfo(
    val number: Int,
    val nameArabic: String,
    val nameEnglish: String,
    val nameBengali: String,
    val meaningEnglish: String,
    val meaningBengali: String,
    val ayahCount: Int,
    val revelationType: RevelationType,
    val startJuz: Int
) {
    fun displayTitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> nameBengali
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> nameArabic
        else -> nameEnglish
    }

    fun displayMeaning(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> meaningBengali
        AppLanguage.ARABIC -> if (revelationType == RevelationType.MAKKI) "مكية" else "مدنية"
        else -> meaningEnglish
    }
}

data class AyahItem(
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabicText: String,
    val transliteration: String,
    val bengaliTranslation: String,
    val englishTranslation: String
)

enum class DuaCategory(val key: String, val bn: String, val en: String, val ar: String) {
    SALAH("salah", "সালাত ও নামাজের দোয়া", "Salah & Prayer", "أدعية الصلاة"),
    DAILY("daily", "দৈনন্দিন জীবনের দোয়া", "Daily Life", "أدعية يومية"),
    MORNING_EVENING("morning_evening", "সকাল-সন্ধ্যার যিকির", "Morning & Evening", "أذكار الصباح والمساء"),
    SLEEP("sleep", "ঘুম ও জাগার দোয়া", "Sleep & Waking", "أذكار النوم والاستيقاظ"),
    FOOD("food", "খাবার ও পানীয়ের দোয়া", "Food & Drink", "أدعية الطعام والشراب"),
    TRAVEL("travel", "সফরের দোয়া", "Travel", "دعاء السفر"),
    ILLNESS("illness", "অসুস্থতা ও বিপদের দোয়া", "Illness & Distress", "المرض والكرب"),
    RAMADAN("ramadan", "রমজান ও রোজার দোয়া", "Ramadan & Fasting", "رمضان والصيام"),
    OTHER("other", "অন্যান্য প্রয়োজনীয় দোয়া", "Other Essentials", "أدعية متفرقة");

    fun label(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> bn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> ar
        else -> en
    }
}

data class DuaItem(
    val id: String,
    val category: DuaCategory,
    val titleBn: String,
    val titleEn: String,
    val titleAr: String,
    val arabic: String,
    val transliteration: String,
    val transliterationBn: String = "",
    val translationBn: String,
    val translationEn: String,
    val reference: String,
    val repeatCount: Int = 1
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> titleBn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> titleAr
        else -> titleEn
    }
}

enum class HadithCategory(val key: String, val bn: String, val en: String, val ar: String) {
    FASTING("fasting", "রোজা ও রমজান", "Fasting", "الصيام"),
    PRAYER("prayer", "নামাজ", "Prayer", "الصلاة"),
    QURAN("quran", "আল-কুরআন", "Quran", "القرآن"),
    CHARITY("charity", "দান-সদকা", "Charity", "الصدقة"),
    CHARACTER("character", "উত্তম চরিত্র", "Character", "الأخلاق");

    fun label(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> bn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> ar
        else -> en
    }
}

data class HadithItem(
    val id: String,
    val category: HadithCategory,
    val arabic: String,
    val translationBn: String,
    val translationEn: String,
    val narratorEn: String,
    val narratorBn: String,
    val reference: String
)

data class TasbihPreset(
    val id: String,
    val titleAr: String,
    val transliteration: String,
    val meaningBn: String,
    val meaningEn: String,
    val defaultTarget: Int
)

data class IslamicEvent(
    val hijriDay: Int,
    val hijriMonth: Int,
    val titleBn: String,
    val titleEn: String,
    val titleAr: String,
    val descriptionBn: String,
    val descriptionEn: String,
    val descriptionAr: String
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> titleBn
        AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> titleAr
        else -> titleEn
    }
}

data class NearbyMosque(
    val id: String,
    val name: String,
    val latitude: Double,
    val longitude: Double,
    val distanceKm: Double,
    val sourceLabel: String
)

data class JuzInfo(
    val number: Int,
    val nameArabic: String,
    val nameBengali: String,
    val nameEnglish: String,
    val startSurah: Int,
    val startAyah: Int,
    val endSurah: Int,
    val endAyah: Int
)

data class AsmaulHusnaItem(
    val number: Int,
    val arabic: String,
    val transliterationBn: String,
    val transliterationEn: String,
    val meaningBn: String,
    val meaningEn: String
)

data class RuqyahItem(
    val id: String,
    val titleBn: String,
    val titleEn: String,
    val titleAr: String,
    val arabic: String,
    val transliterationBn: String,
    val transliterationEn: String,
    val translationBn: String,
    val translationEn: String,
    val reference: String,
    val repeatHintBn: String
)

data class IslamicArticleItem(
    val id: String,
    val categoryBn: String,
    val categoryEn: String,
    val titleBn: String,
    val titleEn: String,
    val summaryBn: String,
    val summaryEn: String,
    val bodyBn: String,
    val bodyEn: String,
    val references: String,
    val readMinutes: Int
)
