package com.example.data.verified

import com.example.core.i18n.AppLanguage

enum class StoryCategoryId(
    val code: String,
    val order: Int,
    val titleBn: String,
    val titleEn: String,
    val titleAr: String,
    val subtitleBn: String,
    val subtitleEn: String,
    val subtitleAr: String
) {
    PROPHETS(
        code = "prophets",
        order = 1,
        titleBn = "নবী ও রাসূলদের ঘটনা",
        titleEn = "Stories of Prophets",
        titleAr = "قصص الأنبياء والرسل",
        subtitleBn = "আল-কুরআনে বর্ণিত নবী-রাসূলদের শিক্ষণীয় জীবন",
        subtitleEn = "Authentic Quranic accounts of the Prophets",
        subtitleAr = "قصص الأنبياء الموثقة في القرآن الكريم"
    ),
    SEERAH(
        code = "seerah",
        order = 2,
        titleBn = "রাসূলুল্লাহ ﷺ-এর জীবনের ঘটনা",
        titleEn = "Prophet Muhammad's Seerah",
        titleAr = "السيرة النبوية الشريفة",
        subtitleBn = "সহিহ হাদিস ও প্রামাণ্য সিরাতের আলোকে মহানবী ﷺ",
        subtitleEn = "Authentic events from the Noble Seerah",
        subtitleAr = "أحداث موثقة من سيرة النبي ﷺ"
    ),
    SAHABA(
        code = "sahaba",
        order = 3,
        titleBn = "সাহাবীদের ঘটনা",
        titleEn = "Stories of Sahaba",
        titleAr = "قصص الصحابة الكرام",
        subtitleBn = "সত্যের পথিক মহান সাহাবীদের ঈমানদীপ্ত জীবন",
        subtitleEn = "Inspiring verified accounts of the Companions",
        subtitleAr = "مواقف صادقة من حياة الصحابة رضي الله عنهم"
    ),
    SAHABIYAT(
        code = "sahabiyat",
        order = 4,
        titleBn = "সাহাবিয়াদের ঘটনা",
        titleEn = "Women Companions",
        titleAr = "قصص الصحابيات",
        subtitleBn = "মুমিন জননী ও মহীয়সী সাহাবিয়াদের ত্যাগ ও আদর্শ",
        subtitleEn = "Verified stories of noble Muslim women",
        subtitleAr = "سير الصحابيات رضي الله عنهن من المصادر الصحيحة"
    ),
    HADITH_STORIES(
        code = "hadith_stories",
        order = 5,
        titleBn = "শিক্ষণীয় হাদিস",
        titleEn = "Hadith Stories",
        titleAr = "أحاديث وقصص نبوية",
        subtitleBn = "সহিহ বুখারি ও মুসলিমের শিক্ষণীয় ঘটনা ও উপদেশ",
        subtitleEn = "Lessons from Sahih al-Bukhari & Sahih Muslim",
        subtitleAr = "دروس وعبر من الصحيحين"
    ),
    ISLAMIC_HISTORY(
        code = "islamic_history",
        order = 6,
        titleBn = "ইসলামের ইতিহাস",
        titleEn = "Islamic History",
        titleAr = "التاريخ الإسلامي",
        subtitleBn = "মদিনা সনদ, বদর, কুরআন সংকলন ও ঐতিহাসিক সত্য",
        subtitleEn = "Milestone verified events of early Islam",
        subtitleAr = "محطات موثقة من التاريخ الإسلامي"
    ),
    PARADISE_HELL(
        code = "paradise_hell",
        order = 7,
        titleBn = "জান্নাত ও জাহান্নাম",
        titleEn = "Paradise & Hell",
        titleAr = "الجنة والنار",
        subtitleBn = "কুরআন ও সহিহ হাদিসে আখিরাতের চিরন্তন বাস্তবতা",
        subtitleEn = "Quranic & Sahih Hadith descriptions of Hereafter",
        subtitleAr = "وصف الجنة والنار في الكتاب والسنة الصحيحة"
    ),
    ISLAMIC_LESSONS(
        code = "islamic_lessons",
        order = 8,
        titleBn = "ইসলামিক শিক্ষা ও আদর্শ",
        titleEn = "Islamic Lessons",
        titleAr = "الآداب والأخلاق الإسلامية",
        subtitleBn = "আখলাক, তাকওয়া, ভালোবাসা ও মানবিক মূল্যবোধ",
        subtitleEn = "Authentic guidance on character & manners",
        subtitleAr = "الأخلاق والآداب النبوية الصحيحة"
    );

    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> titleBn
        AppLanguage.ARABIC -> titleAr
        else -> titleEn
    }

    fun subtitle(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> subtitleBn
        AppLanguage.ARABIC -> subtitleAr
        else -> subtitleEn
    }

    companion object {
        fun fromCode(code: String?): StoryCategoryId =
            entries.firstOrNull { it.code == code } ?: PROPHETS
    }
}

enum class StoryLengthType(
    val code: String,
    val labelBn: String,
    val labelEn: String,
    val labelAr: String
) {
    SHORT("short", "সংক্ষিপ্ত", "Short", "قصيرة"),
    MEDIUM("medium", "মাঝারি", "Medium", "متوسطة"),
    LONG("long", "বড় ও বিস্তারিত", "Long & Detailed", "طويلة مفصلة");

    fun label(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> labelBn
        AppLanguage.ARABIC -> labelAr
        else -> labelEn
    }
}

data class StoryPage(
    val pageTitleBn: String,
    val pageTitleEn: String,
    val contentBn: String,
    val contentEn: String,
    val continuityBn: String? = null,
    val continuityEn: String? = null
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> pageTitleBn
        else -> pageTitleEn
    }

    fun content(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> contentBn
        else -> contentEn
    }

    fun continuity(lang: AppLanguage): String? = when (lang) {
        AppLanguage.BENGALI -> continuityBn
        else -> continuityEn
    }
}

enum class StoryVerificationStatus(
    val labelBn: String,
    val labelEn: String,
    val labelAr: String
) {
    VERIFIED(
        "Verified – নির্ভরযোগ্য উৎসে যাচাইকৃত",
        "Verified – Confirmed from Authentic Sources",
        "موثق – تم التحقق من المصادر المعتمدة"
    ),
    PENDING_VERIFICATION(
        "Pending Verification – যাচাই সম্পন্ন হয়নি",
        "Pending Verification – Awaiting Review",
        "بانتظار التحقق"
    ),
    WEAK_NARRATION(
        "Weak Narration – দুর্বল বর্ণনা",
        "Weak Narration",
        "رواية ضعيفة"
    ),
    FABRICATED(
        "Fabricated – জাল বা ভিত্তিহীন",
        "Fabricated – Unauthentic",
        "موضوع / مكذوب"
    ),
    REJECTED(
        "Rejected – প্রকাশের অনুপযুক্ত",
        "Rejected – Not Fit for Publication",
        "مرفوض"
    );

    fun label(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> labelBn
        AppLanguage.ARABIC -> labelAr
        else -> labelEn
    }
}

data class IslamicStory(
    val storyId: String,
    val categoryId: StoryCategoryId,
    val storyNumber: Int,
    val titleBn: String,
    val titleEn: String,
    val descriptionBn: String,
    val descriptionEn: String,
    val introBn: String,
    val introEn: String,
    val fullStoryBn: String,
    val fullStoryEn: String,
    val lengthType: StoryLengthType = StoryLengthType.SHORT,
    val pages: List<StoryPage> = emptyList(),
    val narrativeLabelBn: String = "উৎস-ভিত্তিক সারসংক্ষেপ ও ব্যাখ্যা (হুবহু হাদিস বা কুরআনের বাণী শেষ পাতায় আলাদা বক্সে দেওয়া হয়েছে)",
    val narrativeLabelEn: String = "Source-Based Narrative Summary (Exact Quran/Hadith text is shown on the Reference page)",
    val arabicOriginalText: String? = null,
    val translationBn: String? = null,
    val translationEn: String? = null,
    val narratorName: String? = null,
    val referenceBook: String,
    val hadithNumber: String? = null,
    val hadithAuthenticity: String,
    val quranSurah: String? = null,
    val quranAyahReference: String? = null,
    val lessonsBn: List<String>,
    val lessonsEn: List<String>,
    val verificationStatus: StoryVerificationStatus,
    val sourceReference: String
) {
    fun title(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> titleBn
        else -> titleEn
    }

    fun description(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> descriptionBn
        else -> descriptionEn
    }

    fun resolvedChapterPages(): List<StoryPage> {
        if (pages.isNotEmpty()) return pages
        return listOf(
            StoryPage(
                pageTitleBn = "মূল ঘটনা ও বিবরণ",
                pageTitleEn = "Verified Account",
                contentBn = fullStoryBn,
                contentEn = fullStoryEn
            )
        )
    }

    /** Total reader pages = story chapter pages + 1 final Reference, Arabic Text & Lessons page */
    val totalReaderPages: Int
        get() = resolvedChapterPages().size + 1
}
