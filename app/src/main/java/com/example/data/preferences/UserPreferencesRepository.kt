package com.example.data.preferences

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.doublePreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.core.astro.PrayerTimeAdjustments
import com.example.core.i18n.AppLanguage
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.ThemeMode
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "noor_ramadan_prefs")

enum class TextAlignmentMode(val key: String) {
    START("start"),
    CENTER("center"),
    JUSTIFY("justify");

    companion object {
        fun fromKey(key: String?): TextAlignmentMode = entries.firstOrNull { it.key == key } ?: START
    }
}

enum class ReadingLayoutMode(val key: String) {
    ARABIC_AND_TRANSLATION("arabic_and_translation"),
    ARABIC_ONLY("arabic_only"),
    TRANSLATION_ONLY("translation_only");

    companion object {
        fun fromKey(key: String?): ReadingLayoutMode = entries.firstOrNull { it.key == key } ?: ARABIC_AND_TRANSLATION
    }
}

enum class ReaderColorMode(val key: String) {
    DARK_GOLD("dark_gold"),
    PARCHMENT("parchment"),
    HIGH_CONTRAST("high_contrast");

    companion object {
        fun fromKey(key: String?): ReaderColorMode = entries.firstOrNull { it.key == key } ?: DARK_GOLD
    }
}

data class UserSettings(
    val language: AppLanguage = AppLanguage.BENGALI,
    val hasSelectedLanguage: Boolean = false,
    val themeMode: ThemeMode = ThemeMode.MAKKAH_ROYAL,
    val cityId: String = "dhaka",
    val gpsLat: Double? = null,
    val gpsLon: Double? = null,
    val gpsPlaceName: String? = null,
    val gpsCountryName: String? = null,
    val autoGpsEnabled: Boolean = true,
    val calculationMethod: CalculationMethod = CalculationMethod.KARACHI_BD,
    val asrMethod: AsrMethod = AsrMethod.HANAFI,
    // Prayer Time Format & Per-Prayer Minute Offsets
    val use24HourFormat: Boolean = false,
    val adjSehriMin: Int = 0,
    val adjFajrMin: Int = 0,
    val adjDhuhrMin: Int = 0,
    val adjAsrMin: Int = 0,
    val adjMaghribMin: Int = 0,
    val adjIshaMin: Int = 0,
    // Advanced Reading Preferences
    val arabicFontSizeSp: Float = 26f,
    val translationFontSizeSp: Float = 15f,
    val bengaliFontSizeSp: Float = 16f,
    val englishFontSizeSp: Float = 15f,
    val lineSpacingMultiplier: Float = 1.45f,
    val textAlignmentMode: TextAlignmentMode = TextAlignmentMode.START,
    val readingLayoutMode: ReadingLayoutMode = ReadingLayoutMode.ARABIC_AND_TRANSLATION,
    val readerColorMode: ReaderColorMode = ReaderColorMode.DARK_GOLD,
    val quranDailyPageGoal: Int = 4,
    // Smart Notifications
    val notifySehri: Boolean = true,
    val notifyFajr: Boolean = true,
    val notifySunrise: Boolean = false,
    val notifyDhuhr: Boolean = true,
    val notifyAsr: Boolean = true,
    val notifySunset: Boolean = false,
    val notifyMaghrib: Boolean = true,
    val notifyIsha: Boolean = true,
    val notifyQuranReminder: Boolean = false,
    val quranReminderHour: Int = 20,
    val quranReminderMinute: Int = 0,
    val notifyDhikrReminder: Boolean = false,
    val dhikrReminderHour: Int = 7,
    val dhikrReminderMinute: Int = 30,
    val notifyJummahReminder: Boolean = true,
    val jummahReminderHour: Int = 11,
    val jummahReminderMinute: Int = 30,
    val notifyIslamicDates: Boolean = false,
    val customReminderEnabled: Boolean = false,
    val customReminderTitle: String = "",
    val customReminderHour: Int = 21,
    val customReminderMinute: Int = 0,
    // Local Editorial Review Access
    val editorialPinCode: String = "1447",
    // Guides & Bookmarks Progress
    val wuduCompletedSteps: Set<Int> = emptySet(),
    val wuduGuideCompleted: Boolean = false,
    val bookmarkedPrayers: Set<String> = emptySet(),
    val favouritePrayerDuas: Set<String> = emptySet(),
    val prayerCompletedSteps: Map<String, Set<Int>> = emptyMap(),
    val bookmarkedStories: Set<String> = emptySet(),
    val readStories: Set<String> = emptySet(),
    val storyDarkReadingMode: Boolean = false,
    val seenCloudNotifIds: Set<String> = emptySet()
) {
    fun prayerAdjustments(): PrayerTimeAdjustments = PrayerTimeAdjustments(
        sehriMin = adjSehriMin,
        fajrMin = adjFajrMin,
        dhuhrMin = adjDhuhrMin,
        asrMin = adjAsrMin,
        maghribMin = adjMaghribMin,
        ishaMin = adjIshaMin
    )

    fun effectiveTranslationSizeSp(lang: AppLanguage): Float = when (lang) {
        AppLanguage.BENGALI -> bengaliFontSizeSp
        AppLanguage.ENGLISH -> englishFontSizeSp
        else -> translationFontSizeSp
    }
}

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val LANGUAGE = stringPreferencesKey("language")
        val HAS_SELECTED_LANGUAGE = booleanPreferencesKey("has_selected_language")
        val THEME_MODE = stringPreferencesKey("theme_mode")
        val CITY_ID = stringPreferencesKey("city_id")
        val GPS_LAT = doublePreferencesKey("gps_lat")
        val GPS_LON = doublePreferencesKey("gps_lon")
        val GPS_PLACE_NAME = stringPreferencesKey("gps_place_name")
        val GPS_COUNTRY_NAME = stringPreferencesKey("gps_country_name")
        val AUTO_GPS_ENABLED = booleanPreferencesKey("auto_gps_enabled")
        val CALC_METHOD = stringPreferencesKey("calc_method")
        val ASR_METHOD = stringPreferencesKey("asr_method")
        val USE_24H_FORMAT = booleanPreferencesKey("use_24h_format")
        val ADJ_SEHRI = intPreferencesKey("adj_sehri_min")
        val ADJ_FAJR = intPreferencesKey("adj_fajr_min")
        val ADJ_DHUHR = intPreferencesKey("adj_dhuhr_min")
        val ADJ_ASR = intPreferencesKey("adj_asr_min")
        val ADJ_MAGHRIB = intPreferencesKey("adj_maghrib_min")
        val ADJ_ISHA = intPreferencesKey("adj_isha_min")
        val ARABIC_FONT = floatPreferencesKey("arabic_font_sp")
        val TRANS_FONT = floatPreferencesKey("trans_font_sp")
        val BENGALI_FONT = floatPreferencesKey("bengali_font_sp")
        val ENGLISH_FONT = floatPreferencesKey("english_font_sp")
        val LINE_SPACING = floatPreferencesKey("line_spacing_mult")
        val TEXT_ALIGNMENT = stringPreferencesKey("text_alignment_mode")
        val READING_LAYOUT = stringPreferencesKey("reading_layout_mode")
        val READER_COLOR_MODE = stringPreferencesKey("reader_color_mode")
        val QURAN_GOAL = intPreferencesKey("quran_page_goal")
        val NOTIFY_SEHRI = booleanPreferencesKey("notify_sehri")
        val NOTIFY_FAJR = booleanPreferencesKey("notify_fajr")
        val NOTIFY_SUNRISE = booleanPreferencesKey("notify_sunrise")
        val NOTIFY_DHUHR = booleanPreferencesKey("notify_dhuhr")
        val NOTIFY_ASR = booleanPreferencesKey("notify_asr")
        val NOTIFY_SUNSET = booleanPreferencesKey("notify_sunset")
        val NOTIFY_MAGHRIB = booleanPreferencesKey("notify_maghrib")
        val NOTIFY_ISHA = booleanPreferencesKey("notify_isha")
        val NOTIFY_QURAN = booleanPreferencesKey("notify_quran_reminder")
        val QURAN_REMINDER_HOUR = intPreferencesKey("quran_reminder_hour")
        val QURAN_REMINDER_MIN = intPreferencesKey("quran_reminder_min")
        val NOTIFY_DHIKR = booleanPreferencesKey("notify_dhikr_reminder")
        val DHIKR_REMINDER_HOUR = intPreferencesKey("dhikr_reminder_hour")
        val DHIKR_REMINDER_MIN = intPreferencesKey("dhikr_reminder_min")
        val NOTIFY_JUMMAH = booleanPreferencesKey("notify_jummah_reminder")
        val JUMMAH_REMINDER_HOUR = intPreferencesKey("jummah_reminder_hour")
        val JUMMAH_REMINDER_MIN = intPreferencesKey("jummah_reminder_min")
        val NOTIFY_ISLAMIC_DATES = booleanPreferencesKey("notify_islamic_dates")
        val CUSTOM_REMINDER_ENABLED = booleanPreferencesKey("custom_reminder_enabled")
        val CUSTOM_REMINDER_TITLE = stringPreferencesKey("custom_reminder_title")
        val CUSTOM_REMINDER_HOUR = intPreferencesKey("custom_reminder_hour")
        val CUSTOM_REMINDER_MIN = intPreferencesKey("custom_reminder_min")
        val EDITORIAL_PIN = stringPreferencesKey("editorial_pin_code")
        val WUDU_COMPLETED_STEPS = stringPreferencesKey("wudu_completed_steps")
        val WUDU_GUIDE_COMPLETED = booleanPreferencesKey("wudu_guide_completed")
        val BOOKMARKED_PRAYERS = stringPreferencesKey("bookmarked_prayers")
        val FAVOURITE_PRAYER_DUAS = stringPreferencesKey("favourite_prayer_duas")
        val PRAYER_COMPLETED_STEPS = stringPreferencesKey("prayer_completed_steps")
        val BOOKMARKED_STORIES = stringPreferencesKey("bookmarked_stories")
        val READ_STORIES = stringPreferencesKey("read_stories")
        val STORY_DARK_READING_MODE = booleanPreferencesKey("story_dark_reading_mode")
        val SEEN_CLOUD_NOTIF_IDS = stringPreferencesKey("seen_cloud_notif_ids")
    }

    val settingsFlow: Flow<UserSettings> = context.dataStore.data.map { prefs ->
        val legacyTrans = prefs[Keys.TRANS_FONT] ?: 15f
        UserSettings(
            language = AppLanguage.fromCode(prefs[Keys.LANGUAGE]),
            hasSelectedLanguage = prefs[Keys.HAS_SELECTED_LANGUAGE] ?: false,
            themeMode = ThemeMode.fromKey(prefs[Keys.THEME_MODE]),
            cityId = prefs[Keys.CITY_ID] ?: "dhaka",
            gpsLat = prefs[Keys.GPS_LAT],
            gpsLon = prefs[Keys.GPS_LON],
            gpsPlaceName = prefs[Keys.GPS_PLACE_NAME],
            gpsCountryName = prefs[Keys.GPS_COUNTRY_NAME],
            autoGpsEnabled = prefs[Keys.AUTO_GPS_ENABLED] ?: true,
            calculationMethod = CalculationMethod.fromKey(prefs[Keys.CALC_METHOD]),
            asrMethod = AsrMethod.fromKey(prefs[Keys.ASR_METHOD]),
            use24HourFormat = prefs[Keys.USE_24H_FORMAT] ?: false,
            adjSehriMin = prefs[Keys.ADJ_SEHRI] ?: 0,
            adjFajrMin = prefs[Keys.ADJ_FAJR] ?: 0,
            adjDhuhrMin = prefs[Keys.ADJ_DHUHR] ?: 0,
            adjAsrMin = prefs[Keys.ADJ_ASR] ?: 0,
            adjMaghribMin = prefs[Keys.ADJ_MAGHRIB] ?: 0,
            adjIshaMin = prefs[Keys.ADJ_ISHA] ?: 0,
            arabicFontSizeSp = prefs[Keys.ARABIC_FONT] ?: 26f,
            translationFontSizeSp = legacyTrans,
            bengaliFontSizeSp = prefs[Keys.BENGALI_FONT] ?: (legacyTrans + 1f).coerceAtMost(26f),
            englishFontSizeSp = prefs[Keys.ENGLISH_FONT] ?: legacyTrans,
            lineSpacingMultiplier = prefs[Keys.LINE_SPACING] ?: 1.45f,
            textAlignmentMode = TextAlignmentMode.fromKey(prefs[Keys.TEXT_ALIGNMENT]),
            readingLayoutMode = ReadingLayoutMode.fromKey(prefs[Keys.READING_LAYOUT]),
            readerColorMode = ReaderColorMode.fromKey(prefs[Keys.READER_COLOR_MODE]),
            quranDailyPageGoal = prefs[Keys.QURAN_GOAL] ?: 4,
            notifySehri = prefs[Keys.NOTIFY_SEHRI] ?: true,
            notifyFajr = prefs[Keys.NOTIFY_FAJR] ?: true,
            notifySunrise = prefs[Keys.NOTIFY_SUNRISE] ?: false,
            notifyDhuhr = prefs[Keys.NOTIFY_DHUHR] ?: true,
            notifyAsr = prefs[Keys.NOTIFY_ASR] ?: true,
            notifySunset = prefs[Keys.NOTIFY_SUNSET] ?: false,
            notifyMaghrib = prefs[Keys.NOTIFY_MAGHRIB] ?: true,
            notifyIsha = prefs[Keys.NOTIFY_ISHA] ?: true,
            notifyQuranReminder = prefs[Keys.NOTIFY_QURAN] ?: false,
            quranReminderHour = prefs[Keys.QURAN_REMINDER_HOUR] ?: 20,
            quranReminderMinute = prefs[Keys.QURAN_REMINDER_MIN] ?: 0,
            notifyDhikrReminder = prefs[Keys.NOTIFY_DHIKR] ?: false,
            dhikrReminderHour = prefs[Keys.DHIKR_REMINDER_HOUR] ?: 7,
            dhikrReminderMinute = prefs[Keys.DHIKR_REMINDER_MIN] ?: 30,
            notifyJummahReminder = prefs[Keys.NOTIFY_JUMMAH] ?: true,
            jummahReminderHour = prefs[Keys.JUMMAH_REMINDER_HOUR] ?: 11,
            jummahReminderMinute = prefs[Keys.JUMMAH_REMINDER_MIN] ?: 30,
            notifyIslamicDates = prefs[Keys.NOTIFY_ISLAMIC_DATES] ?: false,
            customReminderEnabled = prefs[Keys.CUSTOM_REMINDER_ENABLED] ?: false,
            customReminderTitle = prefs[Keys.CUSTOM_REMINDER_TITLE] ?: "",
            customReminderHour = prefs[Keys.CUSTOM_REMINDER_HOUR] ?: 21,
            customReminderMinute = prefs[Keys.CUSTOM_REMINDER_MIN] ?: 0,
            editorialPinCode = prefs[Keys.EDITORIAL_PIN] ?: "1447",
            wuduCompletedSteps = prefs[Keys.WUDU_COMPLETED_STEPS]
                ?.split(",")
                ?.mapNotNull { it.toIntOrNull() }
                ?.toSet()
                ?: emptySet(),
            wuduGuideCompleted = prefs[Keys.WUDU_GUIDE_COMPLETED] ?: false,
            bookmarkedPrayers = prefs[Keys.BOOKMARKED_PRAYERS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toSet()
                ?: emptySet(),
            favouritePrayerDuas = prefs[Keys.FAVOURITE_PRAYER_DUAS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toSet()
                ?: emptySet(),
            prayerCompletedSteps = decodeCompletedStepsMap(prefs[Keys.PRAYER_COMPLETED_STEPS]),
            bookmarkedStories = prefs[Keys.BOOKMARKED_STORIES]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toSet()
                ?: emptySet(),
            readStories = prefs[Keys.READ_STORIES]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toSet()
                ?: emptySet(),
            storyDarkReadingMode = prefs[Keys.STORY_DARK_READING_MODE] ?: false,
            seenCloudNotifIds = prefs[Keys.SEEN_CLOUD_NOTIF_IDS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toSet()
                ?: emptySet()
        )
    }

    private fun decodeCompletedStepsMap(raw: String?): Map<String, Set<Int>> {
        if (raw.isNullOrBlank()) return emptyMap()
        return raw.split(";")
            .mapNotNull { entry ->
                val parts = entry.split(":", limit = 2)
                if (parts.size != 2 || parts[0].isBlank()) return@mapNotNull null
                val steps = parts[1].split(",").mapNotNull { it.toIntOrNull() }.toSet()
                if (steps.isEmpty()) null else parts[0] to steps
            }
            .toMap()
    }

    private fun encodeCompletedStepsMap(map: Map<String, Set<Int>>): String {
        return map.entries
            .filter { it.key.isNotBlank() && it.value.isNotEmpty() }
            .joinToString(";") { (id, steps) -> "$id:${steps.sorted().joinToString(",")}" }
    }

    suspend fun setLanguage(language: AppLanguage, markSelected: Boolean = true) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = language.code
            if (markSelected) prefs[Keys.HAS_SELECTED_LANGUAGE] = true
        }
    }

    suspend fun setThemeMode(mode: ThemeMode) {
        context.dataStore.edit { it[Keys.THEME_MODE] = mode.key }
    }

    suspend fun setCity(cityId: String, clearGps: Boolean = true) {
        context.dataStore.edit { prefs ->
            prefs[Keys.CITY_ID] = cityId
            if (clearGps) {
                prefs.remove(Keys.GPS_LAT)
                prefs.remove(Keys.GPS_LON)
                prefs.remove(Keys.GPS_PLACE_NAME)
                prefs.remove(Keys.GPS_COUNTRY_NAME)
                prefs[Keys.AUTO_GPS_ENABLED] = false
            }
        }
    }

    suspend fun setGpsCoordinates(
        lat: Double,
        lon: Double,
        nearestCityId: String,
        placeName: String? = null,
        countryName: String? = null,
        enableAutoGps: Boolean = true
    ) {
        context.dataStore.edit { prefs ->
            prefs[Keys.GPS_LAT] = lat
            prefs[Keys.GPS_LON] = lon
            prefs[Keys.CITY_ID] = nearestCityId
            prefs[Keys.AUTO_GPS_ENABLED] = enableAutoGps
            if (!placeName.isNullOrBlank()) prefs[Keys.GPS_PLACE_NAME] = placeName
            else prefs.remove(Keys.GPS_PLACE_NAME)
            if (!countryName.isNullOrBlank()) prefs[Keys.GPS_COUNTRY_NAME] = countryName
            else prefs.remove(Keys.GPS_COUNTRY_NAME)
        }
    }

    suspend fun setAutoGpsEnabled(enabled: Boolean) {
        context.dataStore.edit { it[Keys.AUTO_GPS_ENABLED] = enabled }
    }

    suspend fun setCalculationMethod(method: CalculationMethod) {
        context.dataStore.edit { it[Keys.CALC_METHOD] = method.key }
    }

    suspend fun setAsrMethod(method: AsrMethod) {
        context.dataStore.edit { it[Keys.ASR_METHOD] = method.key }
    }

    suspend fun setUse24HourFormat(use24h: Boolean) {
        context.dataStore.edit { it[Keys.USE_24H_FORMAT] = use24h }
    }

    suspend fun setPrayerAdjustment(key: String, minutesOffset: Int) {
        val clamped = minutesOffset.coerceIn(-30, 30)
        context.dataStore.edit { prefs ->
            when (key) {
                "sehri" -> prefs[Keys.ADJ_SEHRI] = clamped
                "fajr" -> prefs[Keys.ADJ_FAJR] = clamped
                "dhuhr" -> prefs[Keys.ADJ_DHUHR] = clamped
                "asr" -> prefs[Keys.ADJ_ASR] = clamped
                "maghrib" -> prefs[Keys.ADJ_MAGHRIB] = clamped
                "isha" -> prefs[Keys.ADJ_ISHA] = clamped
            }
        }
    }

    suspend fun resetAllPrayerAdjustments() {
        context.dataStore.edit { prefs ->
            prefs[Keys.ADJ_SEHRI] = 0
            prefs[Keys.ADJ_FAJR] = 0
            prefs[Keys.ADJ_DHUHR] = 0
            prefs[Keys.ADJ_ASR] = 0
            prefs[Keys.ADJ_MAGHRIB] = 0
            prefs[Keys.ADJ_ISHA] = 0
        }
    }

    suspend fun setFontSizes(arabicSp: Float, translationSp: Float) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ARABIC_FONT] = arabicSp.coerceIn(18f, 44f)
            prefs[Keys.TRANS_FONT] = translationSp.coerceIn(12f, 26f)
        }
    }

    suspend fun setAdvancedReadingSettings(
        arabicSp: Float,
        bengaliSp: Float,
        englishSp: Float,
        lineSpacingMult: Float,
        alignmentMode: TextAlignmentMode,
        layoutMode: ReadingLayoutMode,
        colorMode: ReaderColorMode
    ) {
        context.dataStore.edit { prefs ->
            prefs[Keys.ARABIC_FONT] = arabicSp.coerceIn(18f, 44f)
            prefs[Keys.BENGALI_FONT] = bengaliSp.coerceIn(12f, 28f)
            prefs[Keys.ENGLISH_FONT] = englishSp.coerceIn(12f, 28f)
            prefs[Keys.TRANS_FONT] = englishSp.coerceIn(12f, 28f)
            prefs[Keys.LINE_SPACING] = lineSpacingMult.coerceIn(1.15f, 2.1f)
            prefs[Keys.TEXT_ALIGNMENT] = alignmentMode.key
            prefs[Keys.READING_LAYOUT] = layoutMode.key
            prefs[Keys.READER_COLOR_MODE] = colorMode.key
        }
    }

    suspend fun setQuranDailyGoal(pages: Int) {
        context.dataStore.edit { it[Keys.QURAN_GOAL] = pages.coerceIn(1, 40) }
    }

    suspend fun updateNotification(key: String, enabled: Boolean) {
        context.dataStore.edit { prefs ->
            when (key) {
                "sehri" -> prefs[Keys.NOTIFY_SEHRI] = enabled
                "fajr" -> prefs[Keys.NOTIFY_FAJR] = enabled
                "sunrise" -> prefs[Keys.NOTIFY_SUNRISE] = enabled
                "dhuhr" -> prefs[Keys.NOTIFY_DHUHR] = enabled
                "asr" -> prefs[Keys.NOTIFY_ASR] = enabled
                "sunset" -> prefs[Keys.NOTIFY_SUNSET] = enabled
                "maghrib" -> prefs[Keys.NOTIFY_MAGHRIB] = enabled
                "isha" -> prefs[Keys.NOTIFY_ISHA] = enabled
                "quran" -> prefs[Keys.NOTIFY_QURAN] = enabled
                "dhikr" -> prefs[Keys.NOTIFY_DHIKR] = enabled
                "jummah" -> prefs[Keys.NOTIFY_JUMMAH] = enabled
                "islamic_dates" -> prefs[Keys.NOTIFY_ISLAMIC_DATES] = enabled
                "custom" -> prefs[Keys.CUSTOM_REMINDER_ENABLED] = enabled
            }
        }
    }

    suspend fun updateSmartReminderSchedule(
        typeKey: String,
        enabled: Boolean,
        hour: Int,
        minute: Int,
        customTitle: String? = null
    ) {
        val h = hour.coerceIn(0, 23)
        val m = minute.coerceIn(0, 59)
        context.dataStore.edit { prefs ->
            when (typeKey) {
                "quran" -> {
                    prefs[Keys.NOTIFY_QURAN] = enabled
                    prefs[Keys.QURAN_REMINDER_HOUR] = h
                    prefs[Keys.QURAN_REMINDER_MIN] = m
                }
                "dhikr" -> {
                    prefs[Keys.NOTIFY_DHIKR] = enabled
                    prefs[Keys.DHIKR_REMINDER_HOUR] = h
                    prefs[Keys.DHIKR_REMINDER_MIN] = m
                }
                "jummah" -> {
                    prefs[Keys.NOTIFY_JUMMAH] = enabled
                    prefs[Keys.JUMMAH_REMINDER_HOUR] = h
                    prefs[Keys.JUMMAH_REMINDER_MIN] = m
                }
                "custom" -> {
                    prefs[Keys.CUSTOM_REMINDER_ENABLED] = enabled
                    prefs[Keys.CUSTOM_REMINDER_HOUR] = h
                    prefs[Keys.CUSTOM_REMINDER_MIN] = m
                    if (customTitle != null) {
                        prefs[Keys.CUSTOM_REMINDER_TITLE] = customTitle.trim()
                    }
                }
            }
        }
    }

    suspend fun setEditorialPin(newPin: String) {
        val clean = newPin.trim()
        if (clean.length >= 4) {
            context.dataStore.edit { it[Keys.EDITORIAL_PIN] = clean }
        }
    }

    suspend fun applyRestoredSettings(restored: UserSettings) {
        context.dataStore.edit { prefs ->
            prefs[Keys.LANGUAGE] = restored.language.code
            prefs[Keys.THEME_MODE] = restored.themeMode.key
            prefs[Keys.CITY_ID] = restored.cityId
            prefs[Keys.AUTO_GPS_ENABLED] = restored.autoGpsEnabled
            prefs[Keys.CALC_METHOD] = restored.calculationMethod.key
            prefs[Keys.ASR_METHOD] = restored.asrMethod.key
            prefs[Keys.USE_24H_FORMAT] = restored.use24HourFormat
            prefs[Keys.ADJ_SEHRI] = restored.adjSehriMin.coerceIn(-30, 30)
            prefs[Keys.ADJ_FAJR] = restored.adjFajrMin.coerceIn(-30, 30)
            prefs[Keys.ADJ_DHUHR] = restored.adjDhuhrMin.coerceIn(-30, 30)
            prefs[Keys.ADJ_ASR] = restored.adjAsrMin.coerceIn(-30, 30)
            prefs[Keys.ADJ_MAGHRIB] = restored.adjMaghribMin.coerceIn(-30, 30)
            prefs[Keys.ADJ_ISHA] = restored.adjIshaMin.coerceIn(-30, 30)
            prefs[Keys.ARABIC_FONT] = restored.arabicFontSizeSp.coerceIn(18f, 44f)
            prefs[Keys.BENGALI_FONT] = restored.bengaliFontSizeSp.coerceIn(12f, 28f)
            prefs[Keys.ENGLISH_FONT] = restored.englishFontSizeSp.coerceIn(12f, 28f)
            prefs[Keys.TRANS_FONT] = restored.translationFontSizeSp.coerceIn(12f, 28f)
            prefs[Keys.LINE_SPACING] = restored.lineSpacingMultiplier.coerceIn(1.15f, 2.1f)
            prefs[Keys.TEXT_ALIGNMENT] = restored.textAlignmentMode.key
            prefs[Keys.READING_LAYOUT] = restored.readingLayoutMode.key
            prefs[Keys.READER_COLOR_MODE] = restored.readerColorMode.key
            prefs[Keys.QURAN_GOAL] = restored.quranDailyPageGoal.coerceIn(1, 40)
            prefs[Keys.NOTIFY_SEHRI] = restored.notifySehri
            prefs[Keys.NOTIFY_FAJR] = restored.notifyFajr
            prefs[Keys.NOTIFY_SUNRISE] = restored.notifySunrise
            prefs[Keys.NOTIFY_DHUHR] = restored.notifyDhuhr
            prefs[Keys.NOTIFY_ASR] = restored.notifyAsr
            prefs[Keys.NOTIFY_SUNSET] = restored.notifySunset
            prefs[Keys.NOTIFY_MAGHRIB] = restored.notifyMaghrib
            prefs[Keys.NOTIFY_ISHA] = restored.notifyIsha
            prefs[Keys.NOTIFY_QURAN] = restored.notifyQuranReminder
            prefs[Keys.QURAN_REMINDER_HOUR] = restored.quranReminderHour.coerceIn(0, 23)
            prefs[Keys.QURAN_REMINDER_MIN] = restored.quranReminderMinute.coerceIn(0, 59)
            prefs[Keys.NOTIFY_DHIKR] = restored.notifyDhikrReminder
            prefs[Keys.DHIKR_REMINDER_HOUR] = restored.dhikrReminderHour.coerceIn(0, 23)
            prefs[Keys.DHIKR_REMINDER_MIN] = restored.dhikrReminderMinute.coerceIn(0, 59)
            prefs[Keys.NOTIFY_JUMMAH] = restored.notifyJummahReminder
            prefs[Keys.JUMMAH_REMINDER_HOUR] = restored.jummahReminderHour.coerceIn(0, 23)
            prefs[Keys.JUMMAH_REMINDER_MIN] = restored.jummahReminderMinute.coerceIn(0, 59)
            prefs[Keys.NOTIFY_ISLAMIC_DATES] = restored.notifyIslamicDates
            prefs[Keys.CUSTOM_REMINDER_ENABLED] = restored.customReminderEnabled
            prefs[Keys.CUSTOM_REMINDER_TITLE] = restored.customReminderTitle
            prefs[Keys.CUSTOM_REMINDER_HOUR] = restored.customReminderHour.coerceIn(0, 23)
            prefs[Keys.CUSTOM_REMINDER_MIN] = restored.customReminderMinute.coerceIn(0, 59)
            prefs[Keys.WUDU_COMPLETED_STEPS] = restored.wuduCompletedSteps.sorted().joinToString(",")
            prefs[Keys.WUDU_GUIDE_COMPLETED] = restored.wuduGuideCompleted
            prefs[Keys.BOOKMARKED_PRAYERS] = restored.bookmarkedPrayers.sorted().joinToString(",")
            prefs[Keys.FAVOURITE_PRAYER_DUAS] = restored.favouritePrayerDuas.sorted().joinToString(",")
            prefs[Keys.PRAYER_COMPLETED_STEPS] = encodeCompletedStepsMap(restored.prayerCompletedSteps)
            prefs[Keys.BOOKMARKED_STORIES] = restored.bookmarkedStories.sorted().joinToString(",")
            prefs[Keys.READ_STORIES] = restored.readStories.sorted().joinToString(",")
        }
    }

    suspend fun toggleWuduStep(stepNumber: Int) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.WUDU_COMPLETED_STEPS]
                ?.split(",")
                ?.mapNotNull { it.toIntOrNull() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (stepNumber in current) current.remove(stepNumber) else current.add(stepNumber)
            prefs[Keys.WUDU_COMPLETED_STEPS] = current.sorted().joinToString(",")
            if (current.size >= 9) {
                prefs[Keys.WUDU_GUIDE_COMPLETED] = true
            }
        }
    }

    suspend fun markWuduGuideCompleted() {
        context.dataStore.edit { prefs ->
            prefs[Keys.WUDU_COMPLETED_STEPS] = (1..9).joinToString(",")
            prefs[Keys.WUDU_GUIDE_COMPLETED] = true
        }
    }

    suspend fun resetWuduProgress() {
        context.dataStore.edit { prefs ->
            prefs.remove(Keys.WUDU_COMPLETED_STEPS)
            prefs[Keys.WUDU_GUIDE_COMPLETED] = false
        }
    }

    suspend fun toggleBookmarkedPrayer(prayerId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_PRAYERS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (prayerId in current) current.remove(prayerId) else current.add(prayerId)
            prefs[Keys.BOOKMARKED_PRAYERS] = current.sorted().joinToString(",")
        }
    }

    suspend fun toggleFavouritePrayerDua(duaId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.FAVOURITE_PRAYER_DUAS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (duaId in current) current.remove(duaId) else current.add(duaId)
            prefs[Keys.FAVOURITE_PRAYER_DUAS] = current.sorted().joinToString(",")
        }
    }

    suspend fun togglePrayerStep(prayerId: String, stepNumber: Int) {
        context.dataStore.edit { prefs ->
            val map = decodeCompletedStepsMap(prefs[Keys.PRAYER_COMPLETED_STEPS]).toMutableMap()
            val set = (map[prayerId] ?: emptySet()).toMutableSet()
            if (stepNumber in set) set.remove(stepNumber) else set.add(stepNumber)
            if (set.isEmpty()) map.remove(prayerId) else map[prayerId] = set
            prefs[Keys.PRAYER_COMPLETED_STEPS] = encodeCompletedStepsMap(map)
        }
    }

    suspend fun markPrayerAllStepsCompleted(prayerId: String, totalSteps: Int) {
        context.dataStore.edit { prefs ->
            val map = decodeCompletedStepsMap(prefs[Keys.PRAYER_COMPLETED_STEPS]).toMutableMap()
            map[prayerId] = (1..totalSteps.coerceAtLeast(1)).toSet()
            prefs[Keys.PRAYER_COMPLETED_STEPS] = encodeCompletedStepsMap(map)
        }
    }

    suspend fun toggleBookmarkedStory(storyId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.BOOKMARKED_STORIES]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (storyId in current) current.remove(storyId) else current.add(storyId)
            prefs[Keys.BOOKMARKED_STORIES] = current.sorted().joinToString(",")
        }
    }

    suspend fun markStoryRead(storyId: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.READ_STORIES]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (current.add(storyId)) {
                prefs[Keys.READ_STORIES] = current.sorted().joinToString(",")
            }
        }
    }

    suspend fun toggleStoryDarkReadingMode() {
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.STORY_DARK_READING_MODE] ?: false
            prefs[Keys.STORY_DARK_READING_MODE] = !current
        }
    }

    suspend fun markCloudNotificationsSeen(ids: Collection<String>) {
        if (ids.isEmpty()) return
        context.dataStore.edit { prefs ->
            val current = prefs[Keys.SEEN_CLOUD_NOTIF_IDS]
                ?.split(",")
                ?.map { it.trim() }
                ?.filter { it.isNotEmpty() }
                ?.toMutableSet()
                ?: mutableSetOf()
            if (current.addAll(ids.map { it.trim() }.filter { it.isNotEmpty() })) {
                val trimmed = current.toList().takeLast(200)
                prefs[Keys.SEEN_CLOUD_NOTIF_IDS] = trimmed.joinToString(",")
            }
        }
    }
}
