package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import kotlinx.coroutines.flow.Flow

@Dao
interface NoorDao {
    // Quran Bookmarks
    @Query("SELECT * FROM quran_bookmarks ORDER BY createdAt DESC")
    fun observeQuranBookmarks(): Flow<List<QuranBookmarkEntity>>

    @Query("SELECT * FROM quran_bookmarks")
    suspend fun getQuranBookmarksSnapshot(): List<QuranBookmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuranBookmark(bookmark: QuranBookmarkEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuranBookmarks(bookmarks: List<QuranBookmarkEntity>)

    @Query("DELETE FROM quran_bookmarks WHERE id = :id")
    suspend fun deleteQuranBookmark(id: String)

    @Query("DELETE FROM quran_bookmarks")
    suspend fun clearQuranBookmarks()

    // Quran History
    @Query("SELECT * FROM quran_history ORDER BY lastReadAt DESC LIMIT 20")
    fun observeQuranHistory(): Flow<List<QuranHistoryEntity>>

    @Query("SELECT * FROM quran_history")
    suspend fun getQuranHistorySnapshot(): List<QuranHistoryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuranHistory(history: QuranHistoryEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQuranHistoryAll(items: List<QuranHistoryEntity>)

    @Query("DELETE FROM quran_history")
    suspend fun clearQuranHistory()

    // Cached Ayahs
    @Query("SELECT * FROM cached_ayahs WHERE surahNumber = :surahNumber ORDER BY ayahNumber ASC")
    fun observeCachedAyahs(surahNumber: Int): Flow<List<CachedAyahEntity>>

    @Query("SELECT * FROM cached_ayahs")
    suspend fun getAllCachedAyahsSnapshot(): List<CachedAyahEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedAyahs(ayahs: List<CachedAyahEntity>)

    // Cached Tafsir
    @Query("SELECT * FROM cached_tafsir WHERE surahNumber = :surahNumber AND langCode = :langCode ORDER BY ayahNumber ASC")
    fun observeCachedTafsir(surahNumber: Int, langCode: String): Flow<List<CachedTafsirEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCachedTafsir(entries: List<CachedTafsirEntity>)

    // Worship Tracker
    @Query("SELECT * FROM worship_days WHERE dateKey = :dateKey")
    fun observeWorshipDay(dateKey: String): Flow<WorshipDayEntity?>

    @Query("SELECT * FROM worship_days ORDER BY dateKey DESC LIMIT 90")
    fun observeAllWorshipDays(): Flow<List<WorshipDayEntity>>

    @Query("SELECT * FROM worship_days")
    suspend fun getWorshipDaysSnapshot(): List<WorshipDayEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWorshipDay(day: WorshipDayEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertWorshipDays(days: List<WorshipDayEntity>)

    @Query("DELETE FROM worship_days")
    suspend fun clearWorshipDays()

    // Tasbih
    @Query("SELECT * FROM tasbih_progress")
    fun observeAllTasbih(): Flow<List<TasbihProgressEntity>>

    @Query("SELECT * FROM tasbih_progress")
    suspend fun getTasbihSnapshot(): List<TasbihProgressEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTasbih(progress: TasbihProgressEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertTasbihAll(items: List<TasbihProgressEntity>)

    @Query("DELETE FROM tasbih_progress")
    suspend fun clearTasbih()

    // Dua Bookmarks
    @Query("SELECT * FROM dua_bookmarks")
    fun observeDuaBookmarks(): Flow<List<DuaBookmarkEntity>>

    @Query("SELECT * FROM dua_bookmarks")
    suspend fun getDuaBookmarksSnapshot(): List<DuaBookmarkEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDuaBookmark(bookmark: DuaBookmarkEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDuaBookmarks(items: List<DuaBookmarkEntity>)

    @Query("DELETE FROM dua_bookmarks WHERE duaId = :duaId")
    suspend fun deleteDuaBookmark(duaId: String)

    @Query("DELETE FROM dua_bookmarks")
    suspend fun clearDuaBookmarks()

    // Custom Dua Collections (max 20)
    @Query("SELECT * FROM dua_collections ORDER BY createdAt DESC")
    fun observeDuaCollections(): Flow<List<DuaCollectionEntity>>

    @Query("SELECT * FROM dua_collections")
    suspend fun getDuaCollectionsSnapshot(): List<DuaCollectionEntity>

    @Query("SELECT COUNT(*) FROM dua_collections")
    suspend fun getDuaCollectionCount(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDuaCollection(collection: DuaCollectionEntity): Long

    @Query("UPDATE dua_collections SET name = :newName WHERE id = :collectionId")
    suspend fun renameDuaCollection(collectionId: Long, newName: String)

    @Query("DELETE FROM dua_collections WHERE id = :collectionId")
    suspend fun deleteDuaCollection(collectionId: Long)

    @Query("DELETE FROM dua_collections")
    suspend fun clearDuaCollections()

    @Query("DELETE FROM dua_collection_items WHERE collectionId = :collectionId")
    suspend fun deleteItemsByCollection(collectionId: Long)

    @Query("DELETE FROM dua_collection_items")
    suspend fun clearDuaCollectionItems()

    @Query("SELECT * FROM dua_collection_items ORDER BY addedAt DESC")
    fun observeAllDuaCollectionItems(): Flow<List<DuaCollectionItemEntity>>

    @Query("SELECT * FROM dua_collection_items")
    suspend fun getDuaCollectionItemsSnapshot(): List<DuaCollectionItemEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDuaCollectionItem(item: DuaCollectionItemEntity)

    @Query("DELETE FROM dua_collection_items WHERE collectionId = :collectionId AND duaId = :duaId")
    suspend fun deleteDuaCollectionItem(collectionId: Long, duaId: String)

    // Qaza Salah Tracker
    @Query("SELECT * FROM qaza_salah")
    fun observeQazaSalah(): Flow<List<QazaSalahEntity>>

    @Query("SELECT * FROM qaza_salah")
    suspend fun getQazaSalahSnapshot(): List<QazaSalahEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQazaSalah(entry: QazaSalahEntity)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertQazaSalahAll(entries: List<QazaSalahEntity>)

    @Query("DELETE FROM qaza_salah")
    suspend fun clearQazaSalah()

    // Mahfel Tracker
    @Query("SELECT * FROM mahfel_entries ORDER BY attended ASC, createdAt DESC")
    fun observeMahfelEntries(): Flow<List<MahfelEntryEntity>>

    @Query("SELECT * FROM mahfel_entries")
    suspend fun getMahfelEntriesSnapshot(): List<MahfelEntryEntity>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMahfelEntry(entry: MahfelEntryEntity): Long

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertMahfelEntries(entries: List<MahfelEntryEntity>)

    @Query("DELETE FROM mahfel_entries WHERE id = :id")
    suspend fun deleteMahfelEntry(id: Long)

    @Query("DELETE FROM mahfel_entries")
    suspend fun clearMahfelEntries()

    // Umrah Tracker
    @Query("SELECT * FROM umrah_progress WHERE id = 'default'")
    fun observeUmrahProgress(): Flow<UmrahProgressEntity?>

    @Query("SELECT * FROM umrah_progress WHERE id = 'default'")
    suspend fun getUmrahProgressSnapshot(): UmrahProgressEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertUmrahProgress(progress: UmrahProgressEntity)

    @Query("DELETE FROM umrah_progress")
    suspend fun clearUmrahProgress()

    // Content Verifications
    @Query("SELECT * FROM content_verifications ORDER BY reviewedAt DESC, titleLabel ASC")
    fun observeAllVerifications(): Flow<List<ContentVerificationEntity>>

    @Query("SELECT contentId FROM content_verifications")
    suspend fun getVerificationIdsSnapshot(): List<String>

    @Query("SELECT * FROM content_verifications WHERE contentId = :contentId")
    suspend fun getVerificationById(contentId: String): ContentVerificationEntity?

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertVerificationsIgnore(items: List<ContentVerificationEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertVerification(entity: ContentVerificationEntity)

    // Content Reports
    @Query("SELECT * FROM content_reports ORDER BY createdAt DESC")
    fun observeAllReports(): Flow<List<ContentReportEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertReport(report: ContentReportEntity): Long

    @Query("UPDATE content_reports SET reportStatus = :status, resolvedAt = :resolvedAt, resolutionNote = :note WHERE id = :reportId")
    suspend fun updateReportStatus(reportId: Long, status: String, resolvedAt: Long?, note: String)

    // Content Revision History & Overrides
    @Query("SELECT * FROM content_revision_history ORDER BY editedAt DESC")
    fun observeRevisionHistory(): Flow<List<ContentRevisionEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRevision(revision: ContentRevisionEntity): Long

    @Query("SELECT * FROM content_overrides")
    fun observeContentOverrides(): Flow<List<ContentOverrideEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertContentOverride(overrideEntity: ContentOverrideEntity)

    @Transaction
    suspend fun applyEditorialReviewTransaction(
        verification: ContentVerificationEntity,
        revision: ContentRevisionEntity,
        overrideEntity: ContentOverrideEntity?,
        linkedReportId: Long?,
        reportResolutionStatus: String,
        resolutionNote: String
    ) {
        upsertVerification(verification)
        insertRevision(revision)
        if (overrideEntity != null) {
            upsertContentOverride(overrideEntity)
        }
        if (linkedReportId != null) {
            updateReportStatus(
                reportId = linkedReportId,
                status = reportResolutionStatus,
                resolvedAt = System.currentTimeMillis(),
                note = resolutionNote
            )
        }
    }

    @Transaction
    suspend fun restoreBackupTransaction(
        replaceExisting: Boolean,
        quranBookmarks: List<QuranBookmarkEntity>,
        quranHistory: List<QuranHistoryEntity>,
        worshipDays: List<WorshipDayEntity>,
        tasbihList: List<TasbihProgressEntity>,
        duaBookmarks: List<DuaBookmarkEntity>,
        duaCollectionsWithItems: List<Pair<DuaCollectionEntity, List<String>>>,
        qazaList: List<QazaSalahEntity>,
        mahfelList: List<MahfelEntryEntity>,
        umrah: UmrahProgressEntity?
    ) {
        if (replaceExisting) {
            clearQuranBookmarks()
            clearQuranHistory()
            clearWorshipDays()
            clearTasbih()
            clearDuaBookmarks()
            clearDuaCollectionItems()
            clearDuaCollections()
            clearQazaSalah()
            clearMahfelEntries()
            clearUmrahProgress()
        }

        if (quranBookmarks.isNotEmpty()) upsertQuranBookmarks(quranBookmarks)
        if (quranHistory.isNotEmpty()) upsertQuranHistoryAll(quranHistory)
        if (worshipDays.isNotEmpty()) upsertWorshipDays(worshipDays)
        if (tasbihList.isNotEmpty()) upsertTasbihAll(tasbihList)
        if (duaBookmarks.isNotEmpty()) upsertDuaBookmarks(duaBookmarks)
        if (qazaList.isNotEmpty()) upsertQazaSalahAll(qazaList)

        // Duplicate-safe custom Dua collection import
        val existingCollections = getDuaCollectionsSnapshot()
        val existingByName = existingCollections.associateBy { it.name.trim().lowercase() }.toMutableMap()
        var currentCount = existingCollections.size
        for ((col, duaIds) in duaCollectionsWithItems) {
            val cleanName = col.name.trim()
            if (cleanName.isEmpty()) continue
            val key = cleanName.lowercase()
            val targetCollectionId = existingByName[key]?.id ?: run {
                if (currentCount >= 20) return@run null
                currentCount++
                val newId = insertDuaCollection(DuaCollectionEntity(name = cleanName, createdAt = col.createdAt))
                existingByName[key] = DuaCollectionEntity(id = newId, name = cleanName, createdAt = col.createdAt)
                newId
            }
            if (targetCollectionId != null) {
                for (duaId in duaIds.distinct()) {
                    upsertDuaCollectionItem(
                        DuaCollectionItemEntity(
                            id = "${targetCollectionId}_$duaId",
                            collectionId = targetCollectionId,
                            duaId = duaId
                        )
                    )
                }
            }
        }

        // Duplicate-safe Mahfel import
        val existingMahfel = getMahfelEntriesSnapshot().map {
            "${it.title.trim().lowercase()}|${it.dateText.trim().lowercase()}"
        }.toMutableSet()
        for (entry in mahfelList) {
            val sig = "${entry.title.trim().lowercase()}|${entry.dateText.trim().lowercase()}"
            if (existingMahfel.add(sig)) {
                upsertMahfelEntry(entry.copy(id = 0L))
            }
        }

        if (umrah != null) {
            upsertUmrahProgress(umrah.copy(id = "default"))
        }
    }
}
