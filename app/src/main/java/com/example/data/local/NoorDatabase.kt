package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.room.migration.Migration
import androidx.sqlite.db.SupportSQLiteDatabase

@Database(
    entities = [
        QuranBookmarkEntity::class,
        QuranHistoryEntity::class,
        CachedAyahEntity::class,
        CachedTafsirEntity::class,
        WorshipDayEntity::class,
        TasbihProgressEntity::class,
        DuaBookmarkEntity::class,
        DuaCollectionEntity::class,
        DuaCollectionItemEntity::class,
        QazaSalahEntity::class,
        MahfelEntryEntity::class,
        UmrahProgressEntity::class,
        ContentVerificationEntity::class,
        ContentReportEntity::class,
        ContentRevisionEntity::class,
        ContentOverrideEntity::class
    ],
    version = 3,
    exportSchema = false
)
abstract class NoorDatabase : RoomDatabase() {
    abstract fun noorDao(): NoorDao

    companion object {
        @Volatile
        private var INSTANCE: NoorDatabase? = null

        private val MIGRATION_1_2 = object : Migration(1, 2) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL("ALTER TABLE worship_days ADD COLUMN istighfarCount INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE worship_days ADD COLUMN duroodCount INTEGER NOT NULL DEFAULT 0")
                db.execSQL("ALTER TABLE worship_days ADD COLUMN naflSalahDone INTEGER NOT NULL DEFAULT 0")

                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS cached_tafsir (
                        id TEXT NOT NULL PRIMARY KEY,
                        surahNumber INTEGER NOT NULL,
                        ayahNumber INTEGER NOT NULL,
                        langCode TEXT NOT NULL,
                        text TEXT NOT NULL,
                        sourceName TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS dua_collections (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        name TEXT NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS dua_collection_items (
                        id TEXT NOT NULL PRIMARY KEY,
                        collectionId INTEGER NOT NULL,
                        duaId TEXT NOT NULL,
                        addedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS qaza_salah (
                        prayerKey TEXT NOT NULL PRIMARY KEY,
                        pendingCount INTEGER NOT NULL,
                        completedCount INTEGER NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS mahfel_entries (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        title TEXT NOT NULL,
                        speaker TEXT NOT NULL,
                        location TEXT NOT NULL,
                        dateText TEXT NOT NULL,
                        notes TEXT NOT NULL,
                        attended INTEGER NOT NULL,
                        createdAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS umrah_progress (
                        id TEXT NOT NULL PRIMARY KEY,
                        ihramStepDone INTEGER NOT NULL,
                        tawafRounds INTEGER NOT NULL,
                        maqamIbrahimDone INTEGER NOT NULL,
                        zamzamDone INTEGER NOT NULL,
                        saiRounds INTEGER NOT NULL,
                        halqTaqsirDone INTEGER NOT NULL,
                        completedCount INTEGER NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        private val MIGRATION_2_3 = object : Migration(2, 3) {
            override fun migrate(db: SupportSQLiteDatabase) {
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS content_verifications (
                        contentId TEXT NOT NULL PRIMARY KEY,
                        contentDomain TEXT NOT NULL,
                        titleLabel TEXT NOT NULL,
                        verificationStatus TEXT NOT NULL,
                        reviewerName TEXT NOT NULL,
                        reviewerCredentials TEXT NOT NULL,
                        reviewNotes TEXT NOT NULL,
                        reviewedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS content_reports (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        contentId TEXT NOT NULL,
                        contentDomain TEXT NOT NULL,
                        contentTitle TEXT NOT NULL,
                        issueType TEXT NOT NULL,
                        userNote TEXT NOT NULL,
                        suggestedCorrection TEXT NOT NULL,
                        reportStatus TEXT NOT NULL,
                        createdAt INTEGER NOT NULL,
                        resolvedAt INTEGER,
                        resolutionNote TEXT NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS content_revision_history (
                        id INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL,
                        contentId TEXT NOT NULL,
                        contentTitle TEXT NOT NULL,
                        previousStatus TEXT NOT NULL,
                        newStatus TEXT NOT NULL,
                        correctedReference TEXT NOT NULL,
                        correctedTranslationBn TEXT NOT NULL,
                        correctedTranslationEn TEXT NOT NULL,
                        editorName TEXT NOT NULL,
                        reason TEXT NOT NULL,
                        editedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
                db.execSQL(
                    """
                    CREATE TABLE IF NOT EXISTS content_overrides (
                        contentId TEXT NOT NULL PRIMARY KEY,
                        correctedReference TEXT NOT NULL,
                        correctedTranslationBn TEXT NOT NULL,
                        correctedTranslationEn TEXT NOT NULL,
                        updatedAt INTEGER NOT NULL
                    )
                    """.trimIndent()
                )
            }
        }

        fun getInstance(context: Context): NoorDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    NoorDatabase::class.java,
                    "noor_ramadan.db"
                )
                    .addMigrations(MIGRATION_1_2, MIGRATION_2_3)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
