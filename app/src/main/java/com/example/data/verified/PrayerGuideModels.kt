package com.example.data.verified

import com.example.core.i18n.LocalizedText

enum class PrayerPoseType {
    STANDING,
    TAKBIR,
    HANDS_FOLDED,
    RUKU,
    QAWMAH,
    SUJUD,
    JALSA,
    TASHAHHUD,
    SALAM,
    EID_EXTRA_TAKBIR,
    JANAZAH_STANDING
}

enum class PrayerCategoryId(val code: String) {
    FIVE_DAILY("five_daily"),
    EID("eid"),
    TAHAJJUD("tahajjud"),
    JANAZAH("janazah"),
    TARAWIH("tarawih"),
    ISTIKHARA("istikhara"),
    WITR("witr")
}

data class PrayerCategorySummary(
    val serial: String,
    val id: PrayerCategoryId,
    val title: LocalizedText,
    val subtitle: LocalizedText,
    val badge: LocalizedText
)

data class PrayerDuaItem(
    val id: String,
    val title: LocalizedText,
    val arabic: String,
    val pronunciationBn: String,
    val pronunciationEn: String,
    val meaning: LocalizedText,
    val sourceReference: LocalizedText,
    val hadithGrade: LocalizedText
)

data class PrayerStepItem(
    val stepNumber: Int,
    val title: LocalizedText,
    val pose: PrayerPoseType,
    val explanation: LocalizedText,
    val duas: List<PrayerDuaItem> = emptyList(),
    val madhabNote: LocalizedText? = null,
    val meta: ReligiousMeta
)

data class PrayerComparisonRow(
    val label: LocalizedText,
    val detail: LocalizedText,
    val arabic: String? = null,
    val pronunciationBn: String? = null,
    val meaningBn: String? = null,
    val sourceNote: LocalizedText? = null
)

data class PrayerSpecialSection(
    val title: LocalizedText,
    val highlightNotice: LocalizedText? = null,
    val rows: List<PrayerComparisonRow>
)

data class PrayerGuideDetail(
    val id: String,
    val title: LocalizedText,
    val shortIntro: LocalizedText,
    val totalRakatsAndType: LocalizedText,
    val timeWindow: LocalizedText,
    val preparation: LocalizedText,
    val niyyahGuidance: LocalizedText,
    val madhabOverview: LocalizedText,
    val specialSection: PrayerSpecialSection? = null,
    val steps: List<PrayerStepItem>,
    val tipsAndWarnings: List<LocalizedText>,
    val meta: ReligiousMeta
)
