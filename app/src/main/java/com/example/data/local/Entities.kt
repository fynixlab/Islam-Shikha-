package com.example.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "quran_bookmarks")
data class QuranBookmarkEntity(
    @PrimaryKey val id: String,
    val surahNumber: Int,
    val ayahNumber: Int,
    val surahName: String,
    val previewText: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "quran_history")
data class QuranHistoryEntity(
    @PrimaryKey val surahNumber: Int,
    val lastAyah: Int,
    val lastReadAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "cached_ayahs")
data class CachedAyahEntity(
    @PrimaryKey val id: String, // "surah:ayah"
    val surahNumber: Int,
    val ayahNumber: Int,
    val arabicText: String,
    val transliteration: String,
    val bengaliTranslation: String,
    val englishTranslation: String
)

@Entity(tableName = "cached_tafsir")
data class CachedTafsirEntity(
    @PrimaryKey val id: String, // "surah:ayah:lang"
    val surahNumber: Int,
    val ayahNumber: Int,
    val langCode: String,
    val text: String,
    val sourceName: String
)

@Entity(tableName = "worship_days")
data class WorshipDayEntity(
    @PrimaryKey val dateKey: String, // yyyy-MM-dd
    val fajrDone: Boolean = false,
    val dhuhrDone: Boolean = false,
    val asrDone: Boolean = false,
    val maghribDone: Boolean = false,
    val ishaDone: Boolean = false,
    val taraweehDone: Boolean = false,
    val fasted: Boolean = false,
    val quranPagesRead: Int = 0,
    val morningAzkarDone: Boolean = false,
    val eveningAzkarDone: Boolean = false,
    val charityDone: Boolean = false,
    val duaDone: Boolean = false,
    val istighfarCount: Int = 0,
    val duroodCount: Int = 0,
    val naflSalahDone: Boolean = false
) {
    fun completionPercent(): Int {
        val checks = listOf(
            fajrDone, dhuhrDone, asrDone, maghribDone, ishaDone,
            quranPagesRead > 0, morningAzkarDone, eveningAzkarDone,
            istighfarCount >= 100, duroodCount >= 100, naflSalahDone,
            fasted, charityDone
        )
        val completed = checks.count { it }
        return ((completed * 100f) / checks.size).toInt().coerceIn(0, 100)
    }

    fun salahCount(): Int =
        listOf(fajrDone, dhuhrDone, asrDone, maghribDone, ishaDone).count { it }
}

@Entity(tableName = "tasbih_progress")
data class TasbihProgressEntity(
    @PrimaryKey val presetId: String,
    val titleAr: String,
    val titleSub: String,
    val currentCount: Int,
    val targetCount: Int,
    val lifetimeCount: Long
)

@Entity(tableName = "dua_bookmarks")
data class DuaBookmarkEntity(
    @PrimaryKey val duaId: String,
    val savedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "dua_collections")
data class DuaCollectionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val name: String,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "dua_collection_items")
data class DuaCollectionItemEntity(
    @PrimaryKey val id: String, // "${collectionId}_${duaId}"
    val collectionId: Long,
    val duaId: String,
    val addedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "qaza_salah")
data class QazaSalahEntity(
    @PrimaryKey val prayerKey: String, // fajr, dhuhr, asr, maghrib, isha, witr
    val pendingCount: Int = 0,
    val completedCount: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "mahfel_entries")
data class MahfelEntryEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val title: String,
    val speaker: String,
    val location: String,
    val dateText: String,
    val notes: String = "",
    val attended: Boolean = false,
    val createdAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "umrah_progress")
data class UmrahProgressEntity(
    @PrimaryKey val id: String = "default",
    val ihramStepDone: Boolean = false,
    val tawafRounds: Int = 0,
    val maqamIbrahimDone: Boolean = false,
    val zamzamDone: Boolean = false,
    val saiRounds: Int = 0,
    val halqTaqsirDone: Boolean = false,
    val completedCount: Int = 0,
    val updatedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "content_verifications")
data class ContentVerificationEntity(
    @PrimaryKey val contentId: String,
    val contentDomain: String,
    val titleLabel: String,
    val verificationStatus: String,
    val reviewerName: String = "",
    val reviewerCredentials: String = "",
    val reviewNotes: String = "",
    val reviewedAt: Long = 0L
)

@Entity(tableName = "content_reports")
data class ContentReportEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val contentId: String,
    val contentDomain: String,
    val contentTitle: String,
    val issueType: String,
    val userNote: String,
    val suggestedCorrection: String = "",
    val reportStatus: String = "PENDING", // PENDING, UNDER_REVIEW, RESOLVED, REJECTED
    val createdAt: Long = System.currentTimeMillis(),
    val resolvedAt: Long? = null,
    val resolutionNote: String = ""
)

@Entity(tableName = "content_revision_history")
data class ContentRevisionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val contentId: String,
    val contentTitle: String,
    val previousStatus: String,
    val newStatus: String,
    val correctedReference: String = "",
    val correctedTranslationBn: String = "",
    val correctedTranslationEn: String = "",
    val editorName: String,
    val reason: String,
    val editedAt: Long = System.currentTimeMillis()
)

@Entity(tableName = "content_overrides")
data class ContentOverrideEntity(
    @PrimaryKey val contentId: String,
    val correctedReference: String = "",
    val correctedTranslationBn: String = "",
    val correctedTranslationEn: String = "",
    val updatedAt: Long = System.currentTimeMillis()
)

