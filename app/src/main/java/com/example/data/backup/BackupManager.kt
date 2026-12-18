package com.example.data.backup

import com.example.core.i18n.AppLanguage
import com.example.data.local.DuaBookmarkEntity
import com.example.data.local.DuaCollectionEntity
import com.example.data.local.MahfelEntryEntity
import com.example.data.local.NoorDao
import com.example.data.local.QazaSalahEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.QuranHistoryEntity
import com.example.data.local.TasbihProgressEntity
import com.example.data.local.UmrahProgressEntity
import com.example.data.local.WorshipDayEntity
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.ThemeMode
import com.example.data.preferences.ReaderColorMode
import com.example.data.preferences.ReadingLayoutMode
import com.example.data.preferences.TextAlignmentMode
import com.example.data.preferences.UserPreferencesRepository
import com.example.data.preferences.UserSettings
import kotlinx.coroutines.flow.first
import org.json.JSONArray
import org.json.JSONObject
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

data class BackupPreview(
    val schemaVersion: Int,
    val exportedAt: String,
    val quranBookmarkCount: Int,
    val quranHistoryCount: Int,
    val worshipDayCount: Int,
    val tasbihCount: Int,
    val duaBookmarkCount: Int,
    val duaCollectionCount: Int,
    val qazaCount: Int,
    val mahfelCount: Int,
    val hasUmrahProgress: Boolean,
    val rawJson: String
)

class BackupManager(
    private val dao: NoorDao,
    private val prefsRepo: UserPreferencesRepository
) {
    suspend fun exportFullBackupJson(): String {
        val settings = prefsRepo.settingsFlow.first()
        val quranBookmarks = dao.getQuranBookmarksSnapshot()
        val quranHistory = dao.getQuranHistorySnapshot()
        val worshipDays = dao.getWorshipDaysSnapshot()
        val tasbihList = dao.getTasbihSnapshot()
        val duaBookmarks = dao.getDuaBookmarksSnapshot()
        val duaCollections = dao.getDuaCollectionsSnapshot()
        val duaCollectionItems = dao.getDuaCollectionItemsSnapshot().groupBy { it.collectionId }
        val qazaList = dao.getQazaSalahSnapshot()
        val mahfelList = dao.getMahfelEntriesSnapshot()
        val umrah = dao.getUmrahProgressSnapshot()

        val root = JSONObject().apply {
            put("schemaVersion", 1)
            put("appName", "Islam Shikkha")
            put("exportedAt", SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.US).format(Date()))
            put("settings", encodeSettings(settings))

            put("quranBookmarks", JSONArray().apply {
                quranBookmarks.forEach { b ->
                    put(JSONObject().apply {
                        put("id", b.id)
                        put("surahNumber", b.surahNumber)
                        put("ayahNumber", b.ayahNumber)
                        put("surahName", b.surahName)
                        put("previewText", b.previewText)
                        put("createdAt", b.createdAt)
                    })
                }
            })

            put("quranHistory", JSONArray().apply {
                quranHistory.forEach { h ->
                    put(JSONObject().apply {
                        put("surahNumber", h.surahNumber)
                        put("lastAyah", h.lastAyah)
                        put("lastReadAt", h.lastReadAt)
                    })
                }
            })

            put("worshipDays", JSONArray().apply {
                worshipDays.forEach { d ->
                    put(JSONObject().apply {
                        put("dateKey", d.dateKey)
                        put("fajrDone", d.fajrDone)
                        put("dhuhrDone", d.dhuhrDone)
                        put("asrDone", d.asrDone)
                        put("maghribDone", d.maghribDone)
                        put("ishaDone", d.ishaDone)
                        put("taraweehDone", d.taraweehDone)
                        put("fasted", d.fasted)
                        put("quranPagesRead", d.quranPagesRead)
                        put("morningAzkarDone", d.morningAzkarDone)
                        put("eveningAzkarDone", d.eveningAzkarDone)
                        put("charityDone", d.charityDone)
                        put("duaDone", d.duaDone)
                        put("istighfarCount", d.istighfarCount)
                        put("duroodCount", d.duroodCount)
                        put("naflSalahDone", d.naflSalahDone)
                    })
                }
            })

            put("tasbihProgress", JSONArray().apply {
                tasbihList.forEach { t ->
                    put(JSONObject().apply {
                        put("presetId", t.presetId)
                        put("titleAr", t.titleAr)
                        put("titleSub", t.titleSub)
                        put("currentCount", t.currentCount)
                        put("targetCount", t.targetCount)
                        put("lifetimeCount", t.lifetimeCount)
                    })
                }
            })

            put("duaBookmarks", JSONArray().apply {
                duaBookmarks.forEach { db ->
                    put(JSONObject().apply {
                        put("duaId", db.duaId)
                        put("savedAt", db.savedAt)
                    })
                }
            })

            put("duaCollections", JSONArray().apply {
                duaCollections.forEach { c ->
                    put(JSONObject().apply {
                        put("name", c.name)
                        put("createdAt", c.createdAt)
                        put("duaIds", JSONArray().apply {
                            duaCollectionItems[c.id].orEmpty().forEach { item -> put(item.duaId) }
                        })
                    })
                }
            })

            put("qazaSalah", JSONArray().apply {
                qazaList.forEach { q ->
                    put(JSONObject().apply {
                        put("prayerKey", q.prayerKey)
                        put("pendingCount", q.pendingCount)
                        put("completedCount", q.completedCount)
                        put("updatedAt", q.updatedAt)
                    })
                }
            })

            put("mahfelEntries", JSONArray().apply {
                mahfelList.forEach { m ->
                    put(JSONObject().apply {
                        put("title", m.title)
                        put("speaker", m.speaker)
                        put("location", m.location)
                        put("dateText", m.dateText)
                        put("notes", m.notes)
                        put("attended", m.attended)
                        put("createdAt", m.createdAt)
                    })
                }
            })

            if (umrah != null) {
                put("umrahProgress", JSONObject().apply {
                    put("ihramStepDone", umrah.ihramStepDone)
                    put("tawafRounds", umrah.tawafRounds)
                    put("maqamIbrahimDone", umrah.maqamIbrahimDone)
                    put("zamzamDone", umrah.zamzamDone)
                    put("saiRounds", umrah.saiRounds)
                    put("halqTaqsirDone", umrah.halqTaqsirDone)
                    put("completedCount", umrah.completedCount)
                    put("updatedAt", umrah.updatedAt)
                })
            }
        }
        return root.toString(2)
    }

    fun parseAndPreview(jsonRaw: String): Result<BackupPreview> = runCatching {
        val root = JSONObject(jsonRaw)
        val schemaVersion = root.optInt("schemaVersion", -1)
        require(schemaVersion in 1..2) { "Unsupported or invalid Islam Shikkha backup file" }
        val exportedAt = root.optString("exportedAt", "Unknown")

        val qb = root.optJSONArray("quranBookmarks")?.length() ?: 0
        val qh = root.optJSONArray("quranHistory")?.length() ?: 0
        val wd = root.optJSONArray("worshipDays")?.length() ?: 0
        val tp = root.optJSONArray("tasbihProgress")?.length() ?: 0
        val db = root.optJSONArray("duaBookmarks")?.length() ?: 0
        val dc = root.optJSONArray("duaCollections")?.length() ?: 0
        val qz = root.optJSONArray("qazaSalah")?.length() ?: 0
        val mh = root.optJSONArray("mahfelEntries")?.length() ?: 0
        val um = root.has("umrahProgress") && !root.isNull("umrahProgress")

        BackupPreview(
            schemaVersion = schemaVersion,
            exportedAt = exportedAt,
            quranBookmarkCount = qb,
            quranHistoryCount = qh,
            worshipDayCount = wd,
            tasbihCount = tp,
            duaBookmarkCount = db,
            duaCollectionCount = dc,
            qazaCount = qz,
            mahfelCount = mh,
            hasUmrahProgress = um,
            rawJson = jsonRaw
        )
    }

    suspend fun restoreFromBackup(
        preview: BackupPreview,
        replaceExisting: Boolean,
        restorePreferences: Boolean = true
    ): Result<Unit> = runCatching {
        val root = JSONObject(preview.rawJson)
        require(root.optInt("schemaVersion", -1) in 1..2) { "Invalid backup schema" }

        val quranBookmarks = mutableListOf<QuranBookmarkEntity>()
        root.optJSONArray("quranBookmarks")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val s = o.optInt("surahNumber", 0)
                val a = o.optInt("ayahNumber", 0)
                if (s in 1..114 && a >= 1) {
                    quranBookmarks.add(
                        QuranBookmarkEntity(
                            id = o.optString("id", "$s:$a"),
                            surahNumber = s,
                            ayahNumber = a,
                            surahName = o.optString("surahName", ""),
                            previewText = o.optString("previewText", ""),
                            createdAt = o.optLong("createdAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }

        val quranHistory = mutableListOf<QuranHistoryEntity>()
        root.optJSONArray("quranHistory")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val s = o.optInt("surahNumber", 0)
                if (s in 1..114) {
                    quranHistory.add(
                        QuranHistoryEntity(
                            surahNumber = s,
                            lastAyah = o.optInt("lastAyah", 1).coerceAtLeast(1),
                            lastReadAt = o.optLong("lastReadAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }

        val worshipDays = mutableListOf<WorshipDayEntity>()
        root.optJSONArray("worshipDays")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val key = o.optString("dateKey", "").trim()
                if (key.isNotEmpty()) {
                    worshipDays.add(
                        WorshipDayEntity(
                            dateKey = key,
                            fajrDone = o.optBoolean("fajrDone", false),
                            dhuhrDone = o.optBoolean("dhuhrDone", false),
                            asrDone = o.optBoolean("asrDone", false),
                            maghribDone = o.optBoolean("maghribDone", false),
                            ishaDone = o.optBoolean("ishaDone", false),
                            taraweehDone = o.optBoolean("taraweehDone", false),
                            fasted = o.optBoolean("fasted", false),
                            quranPagesRead = o.optInt("quranPagesRead", 0).coerceAtLeast(0),
                            morningAzkarDone = o.optBoolean("morningAzkarDone", false),
                            eveningAzkarDone = o.optBoolean("eveningAzkarDone", false),
                            charityDone = o.optBoolean("charityDone", false),
                            duaDone = o.optBoolean("duaDone", false),
                            istighfarCount = o.optInt("istighfarCount", 0).coerceAtLeast(0),
                            duroodCount = o.optInt("duroodCount", 0).coerceAtLeast(0),
                            naflSalahDone = o.optBoolean("naflSalahDone", false)
                        )
                    )
                }
            }
        }

        val tasbihList = mutableListOf<TasbihProgressEntity>()
        root.optJSONArray("tasbihProgress")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val pid = o.optString("presetId", "").trim()
                if (pid.isNotEmpty()) {
                    tasbihList.add(
                        TasbihProgressEntity(
                            presetId = pid,
                            titleAr = o.optString("titleAr", ""),
                            titleSub = o.optString("titleSub", ""),
                            currentCount = o.optInt("currentCount", 0).coerceAtLeast(0),
                            targetCount = o.optInt("targetCount", 33).coerceAtLeast(1),
                            lifetimeCount = o.optLong("lifetimeCount", 0L).coerceAtLeast(0L)
                        )
                    )
                }
            }
        }

        val duaBookmarks = mutableListOf<DuaBookmarkEntity>()
        root.optJSONArray("duaBookmarks")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val duaId = o.optString("duaId", "").trim()
                if (duaId.isNotEmpty()) {
                    duaBookmarks.add(
                        DuaBookmarkEntity(
                            duaId = duaId,
                            savedAt = o.optLong("savedAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }

        val duaCollectionsWithItems = mutableListOf<Pair<DuaCollectionEntity, List<String>>>()
        root.optJSONArray("duaCollections")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val name = o.optString("name", "").trim()
                if (name.isNotEmpty()) {
                    val duaIds = mutableListOf<String>()
                    o.optJSONArray("duaIds")?.let { idsArr ->
                        for (j in 0 until idsArr.length()) {
                            val id = idsArr.optString(j, "").trim()
                            if (id.isNotEmpty()) duaIds.add(id)
                        }
                    }
                    duaCollectionsWithItems.add(
                        DuaCollectionEntity(
                            name = name,
                            createdAt = o.optLong("createdAt", System.currentTimeMillis())
                        ) to duaIds
                    )
                }
            }
        }

        val qazaList = mutableListOf<QazaSalahEntity>()
        root.optJSONArray("qazaSalah")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val pKey = o.optString("prayerKey", "").trim()
                if (pKey.isNotEmpty()) {
                    qazaList.add(
                        QazaSalahEntity(
                            prayerKey = pKey,
                            pendingCount = o.optInt("pendingCount", 0).coerceAtLeast(0),
                            completedCount = o.optInt("completedCount", 0).coerceAtLeast(0),
                            updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }

        val mahfelList = mutableListOf<MahfelEntryEntity>()
        root.optJSONArray("mahfelEntries")?.let { arr ->
            for (i in 0 until arr.length()) {
                val o = arr.getJSONObject(i)
                val title = o.optString("title", "").trim()
                if (title.isNotEmpty()) {
                    mahfelList.add(
                        MahfelEntryEntity(
                            title = title,
                            speaker = o.optString("speaker", ""),
                            location = o.optString("location", ""),
                            dateText = o.optString("dateText", ""),
                            notes = o.optString("notes", ""),
                            attended = o.optBoolean("attended", false),
                            createdAt = o.optLong("createdAt", System.currentTimeMillis())
                        )
                    )
                }
            }
        }

        val umrah = root.optJSONObject("umrahProgress")?.let { o ->
            UmrahProgressEntity(
                id = "default",
                ihramStepDone = o.optBoolean("ihramStepDone", false),
                tawafRounds = o.optInt("tawafRounds", 0).coerceIn(0, 7),
                maqamIbrahimDone = o.optBoolean("maqamIbrahimDone", false),
                zamzamDone = o.optBoolean("zamzamDone", false),
                saiRounds = o.optInt("saiRounds", 0).coerceIn(0, 7),
                halqTaqsirDone = o.optBoolean("halqTaqsirDone", false),
                completedCount = o.optInt("completedCount", 0).coerceAtLeast(0),
                updatedAt = o.optLong("updatedAt", System.currentTimeMillis())
            )
        }

        dao.restoreBackupTransaction(
            replaceExisting = replaceExisting,
            quranBookmarks = quranBookmarks,
            quranHistory = quranHistory,
            worshipDays = worshipDays,
            tasbihList = tasbihList,
            duaBookmarks = duaBookmarks,
            duaCollectionsWithItems = duaCollectionsWithItems,
            qazaList = qazaList,
            mahfelList = mahfelList,
            umrah = umrah
        )

        if (restorePreferences && root.has("settings") && !root.isNull("settings")) {
            val sObj = root.getJSONObject("settings")
            val current = prefsRepo.settingsFlow.first()
            prefsRepo.applyRestoredSettings(decodeSettings(sObj, current))
        }
    }

    private fun encodeSettings(s: UserSettings): JSONObject = JSONObject().apply {
        put("language", s.language.code)
        put("themeMode", s.themeMode.key)
        put("cityId", s.cityId)
        put("autoGpsEnabled", s.autoGpsEnabled)
        put("calculationMethod", s.calculationMethod.key)
        put("asrMethod", s.asrMethod.key)
        put("use24HourFormat", s.use24HourFormat)
        put("adjSehriMin", s.adjSehriMin)
        put("adjFajrMin", s.adjFajrMin)
        put("adjDhuhrMin", s.adjDhuhrMin)
        put("adjAsrMin", s.adjAsrMin)
        put("adjMaghribMin", s.adjMaghribMin)
        put("adjIshaMin", s.adjIshaMin)
        put("arabicFontSizeSp", s.arabicFontSizeSp.toDouble())
        put("bengaliFontSizeSp", s.bengaliFontSizeSp.toDouble())
        put("englishFontSizeSp", s.englishFontSizeSp.toDouble())
        put("lineSpacingMultiplier", s.lineSpacingMultiplier.toDouble())
        put("textAlignmentMode", s.textAlignmentMode.key)
        put("readingLayoutMode", s.readingLayoutMode.key)
        put("readerColorMode", s.readerColorMode.key)
        put("quranDailyPageGoal", s.quranDailyPageGoal)
        put("notifySehri", s.notifySehri)
        put("notifyFajr", s.notifyFajr)
        put("notifySunrise", s.notifySunrise)
        put("notifyDhuhr", s.notifyDhuhr)
        put("notifyAsr", s.notifyAsr)
        put("notifySunset", s.notifySunset)
        put("notifyMaghrib", s.notifyMaghrib)
        put("notifyIsha", s.notifyIsha)
        put("notifyQuranReminder", s.notifyQuranReminder)
        put("quranReminderHour", s.quranReminderHour)
        put("quranReminderMinute", s.quranReminderMinute)
        put("notifyDhikrReminder", s.notifyDhikrReminder)
        put("dhikrReminderHour", s.dhikrReminderHour)
        put("dhikrReminderMinute", s.dhikrReminderMinute)
        put("notifyJummahReminder", s.notifyJummahReminder)
        put("jummahReminderHour", s.jummahReminderHour)
        put("jummahReminderMinute", s.jummahReminderMinute)
        put("notifyIslamicDates", s.notifyIslamicDates)
        put("customReminderEnabled", s.customReminderEnabled)
        put("customReminderTitle", s.customReminderTitle)
        put("customReminderHour", s.customReminderHour)
        put("customReminderMinute", s.customReminderMinute)
        put("wuduCompletedSteps", JSONArray(s.wuduCompletedSteps.toList()))
        put("wuduGuideCompleted", s.wuduGuideCompleted)
        put("bookmarkedPrayers", JSONArray(s.bookmarkedPrayers.toList()))
        put("favouritePrayerDuas", JSONArray(s.favouritePrayerDuas.toList()))
        put("bookmarkedStories", JSONArray(s.bookmarkedStories.toList()))
        put("readStories", JSONArray(s.readStories.toList()))
    }

    private fun decodeSettings(o: JSONObject, fallback: UserSettings): UserSettings {
        fun jsonSet(key: String, def: Set<String>): Set<String> {
            val arr = o.optJSONArray(key) ?: return def
            return buildSet {
                for (i in 0 until arr.length()) {
                    val v = arr.optString(i, "").trim()
                    if (v.isNotEmpty()) add(v)
                }
            }
        }

        val wuduSteps = o.optJSONArray("wuduCompletedSteps")?.let { arr ->
            buildSet {
                for (i in 0 until arr.length()) add(arr.optInt(i))
            }
        } ?: fallback.wuduCompletedSteps

        return fallback.copy(
            language = AppLanguage.fromCode(o.optString("language", fallback.language.code)),
            themeMode = ThemeMode.fromKey(o.optString("themeMode", fallback.themeMode.key)),
            cityId = o.optString("cityId", fallback.cityId),
            autoGpsEnabled = o.optBoolean("autoGpsEnabled", fallback.autoGpsEnabled),
            calculationMethod = CalculationMethod.fromKey(o.optString("calculationMethod", fallback.calculationMethod.key)),
            asrMethod = AsrMethod.fromKey(o.optString("asrMethod", fallback.asrMethod.key)),
            use24HourFormat = o.optBoolean("use24HourFormat", fallback.use24HourFormat),
            adjSehriMin = o.optInt("adjSehriMin", fallback.adjSehriMin),
            adjFajrMin = o.optInt("adjFajrMin", fallback.adjFajrMin),
            adjDhuhrMin = o.optInt("adjDhuhrMin", fallback.adjDhuhrMin),
            adjAsrMin = o.optInt("adjAsrMin", fallback.adjAsrMin),
            adjMaghribMin = o.optInt("adjMaghribMin", fallback.adjMaghribMin),
            adjIshaMin = o.optInt("adjIshaMin", fallback.adjIshaMin),
            arabicFontSizeSp = o.optDouble("arabicFontSizeSp", fallback.arabicFontSizeSp.toDouble()).toFloat(),
            bengaliFontSizeSp = o.optDouble("bengaliFontSizeSp", fallback.bengaliFontSizeSp.toDouble()).toFloat(),
            englishFontSizeSp = o.optDouble("englishFontSizeSp", fallback.englishFontSizeSp.toDouble()).toFloat(),
            lineSpacingMultiplier = o.optDouble("lineSpacingMultiplier", fallback.lineSpacingMultiplier.toDouble()).toFloat(),
            textAlignmentMode = TextAlignmentMode.fromKey(o.optString("textAlignmentMode", fallback.textAlignmentMode.key)),
            readingLayoutMode = ReadingLayoutMode.fromKey(o.optString("readingLayoutMode", fallback.readingLayoutMode.key)),
            readerColorMode = ReaderColorMode.fromKey(o.optString("readerColorMode", fallback.readerColorMode.key)),
            quranDailyPageGoal = o.optInt("quranDailyPageGoal", fallback.quranDailyPageGoal),
            notifySehri = o.optBoolean("notifySehri", fallback.notifySehri),
            notifyFajr = o.optBoolean("notifyFajr", fallback.notifyFajr),
            notifySunrise = o.optBoolean("notifySunrise", fallback.notifySunrise),
            notifyDhuhr = o.optBoolean("notifyDhuhr", fallback.notifyDhuhr),
            notifyAsr = o.optBoolean("notifyAsr", fallback.notifyAsr),
            notifySunset = o.optBoolean("notifySunset", fallback.notifySunset),
            notifyMaghrib = o.optBoolean("notifyMaghrib", fallback.notifyMaghrib),
            notifyIsha = o.optBoolean("notifyIsha", fallback.notifyIsha),
            notifyQuranReminder = o.optBoolean("notifyQuranReminder", fallback.notifyQuranReminder),
            quranReminderHour = o.optInt("quranReminderHour", fallback.quranReminderHour),
            quranReminderMinute = o.optInt("quranReminderMinute", fallback.quranReminderMinute),
            notifyDhikrReminder = o.optBoolean("notifyDhikrReminder", fallback.notifyDhikrReminder),
            dhikrReminderHour = o.optInt("dhikrReminderHour", fallback.dhikrReminderHour),
            dhikrReminderMinute = o.optInt("dhikrReminderMinute", fallback.dhikrReminderMinute),
            notifyJummahReminder = o.optBoolean("notifyJummahReminder", fallback.notifyJummahReminder),
            jummahReminderHour = o.optInt("jummahReminderHour", fallback.jummahReminderHour),
            jummahReminderMinute = o.optInt("jummahReminderMinute", fallback.jummahReminderMinute),
            notifyIslamicDates = o.optBoolean("notifyIslamicDates", fallback.notifyIslamicDates),
            customReminderEnabled = o.optBoolean("customReminderEnabled", fallback.customReminderEnabled),
            customReminderTitle = o.optString("customReminderTitle", fallback.customReminderTitle),
            customReminderHour = o.optInt("customReminderHour", fallback.customReminderHour),
            customReminderMinute = o.optInt("customReminderMinute", fallback.customReminderMinute),
            wuduCompletedSteps = wuduSteps,
            wuduGuideCompleted = o.optBoolean("wuduGuideCompleted", fallback.wuduGuideCompleted),
            bookmarkedPrayers = jsonSet("bookmarkedPrayers", fallback.bookmarkedPrayers),
            favouritePrayerDuas = jsonSet("favouritePrayerDuas", fallback.favouritePrayerDuas),
            bookmarkedStories = jsonSet("bookmarkedStories", fallback.bookmarkedStories),
            readStories = jsonSet("readStories", fallback.readStories)
        )
    }
}
