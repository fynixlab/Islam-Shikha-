package com.example.data.repository

import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.data.local.CachedAyahEntity
import com.example.data.local.CachedTafsirEntity
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentReportEntity
import com.example.data.local.ContentRevisionEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.local.DuaBookmarkEntity
import com.example.data.local.DuaCollectionEntity
import com.example.data.local.DuaCollectionItemEntity
import com.example.data.local.MahfelEntryEntity
import com.example.data.local.NoorDao
import com.example.data.local.QazaSalahEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.QuranHistoryEntity
import com.example.data.local.TasbihProgressEntity
import com.example.data.local.UmrahProgressEntity
import com.example.data.local.WorshipDayEntity
import com.example.data.model.AyahItem
import com.example.data.model.NearbyMosque
import com.example.data.remote.IslamicNetworkClient
import com.example.data.sync.CloudSyncGateway
import com.example.data.sync.CloudSyncStatus
import com.example.data.verified.ContentDomain
import com.example.data.verified.DuaCatalog
import com.example.data.verified.QuranCatalog
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import com.example.data.verified.VerifiedSourceRegistry
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map

class NoorRepository(
    private val dao: NoorDao,
    private val cloudSyncGateway: CloudSyncGateway
) {
    val syncStatus: StateFlow<CloudSyncStatus> = cloudSyncGateway.status

    fun observeQuranBookmarks(): Flow<List<QuranBookmarkEntity>> = dao.observeQuranBookmarks()

    suspend fun toggleQuranBookmark(
        surahNumber: Int,
        ayahNumber: Int,
        surahName: String,
        previewText: String,
        currentlyBookmarked: Boolean
    ) {
        val id = "$surahNumber:$ayahNumber"
        if (currentlyBookmarked) {
            dao.deleteQuranBookmark(id)
        } else {
            dao.upsertQuranBookmark(
                QuranBookmarkEntity(
                    id = id,
                    surahNumber = surahNumber,
                    ayahNumber = ayahNumber,
                    surahName = surahName,
                    previewText = previewText
                )
            )
        }
    }

    fun observeQuranHistory(): Flow<List<QuranHistoryEntity>> = dao.observeQuranHistory()

    suspend fun recordSurahRead(surahNumber: Int, ayahNumber: Int = 1) {
        dao.upsertQuranHistory(
            QuranHistoryEntity(
                surahNumber = surahNumber,
                lastAyah = ayahNumber.coerceAtLeast(1),
                lastReadAt = System.currentTimeMillis()
            )
        )
    }

    fun observeSurahAyahs(surahNumber: Int): Flow<Pair<List<AyahItem>, Boolean>> {
        return dao.observeCachedAyahs(surahNumber).map { cached ->
            if (cached.isNotEmpty()) {
                cached.map {
                    AyahItem(
                        surahNumber = it.surahNumber,
                        ayahNumber = it.ayahNumber,
                        arabicText = it.arabicText,
                        transliteration = it.transliteration,
                        bengaliTranslation = it.bengaliTranslation,
                        englishTranslation = it.englishTranslation
                    )
                } to true
            } else {
                QuranCatalog.getOfflineVersesForSurah(surahNumber) to false
            }
        }
    }

    suspend fun searchAvailableAyahs(query: String): List<AyahItem> {
        val q = query.trim()
        if (q.length < 2) return emptyList()

        // Direct "surah:ayah" jump support
        val colonMatch = Regex("^(\\d{1,3}):(\\d{1,3})$").matchEntire(q)
        val cachedMap = dao.getAllCachedAyahsSnapshot().associateBy { "${it.surahNumber}:${it.ayahNumber}" }
        val offlineList = QuranCatalog.getAllOfflineVerses()

        val mergedMap = LinkedHashMap<String, AyahItem>()
        offlineList.forEach { mergedMap["${it.surahNumber}:${it.ayahNumber}"] = it }
        cachedMap.forEach { (key, entity) ->
            mergedMap[key] = AyahItem(
                surahNumber = entity.surahNumber,
                ayahNumber = entity.ayahNumber,
                arabicText = entity.arabicText,
                transliteration = entity.transliteration,
                bengaliTranslation = entity.bengaliTranslation,
                englishTranslation = entity.englishTranslation
            )
        }

        if (colonMatch != null) {
            val sNum = colonMatch.groupValues[1].toIntOrNull() ?: 1
            val aNum = colonMatch.groupValues[2].toIntOrNull() ?: 1
            val hit = mergedMap["$sNum:$aNum"]
            if (hit != null) return listOf(hit)
        }

        return mergedMap.values.filter { item ->
            item.bengaliTranslation.contains(q, ignoreCase = true) ||
                item.englishTranslation.contains(q, ignoreCase = true) ||
                item.transliteration.contains(q, ignoreCase = true) ||
                item.arabicText.contains(q)
        }.take(60)
    }

    fun observeSurahTafsir(surahNumber: Int, lang: AppLanguage): Flow<Map<Int, CachedTafsirEntity>> {
        val langCode = if (lang == AppLanguage.ENGLISH) "en" else "bn"
        return dao.observeCachedTafsir(surahNumber, langCode).map { list ->
            list.associateBy { it.ayahNumber }
        }
    }

    suspend fun fetchAndCacheTafsirOnline(surahNumber: Int, lang: AppLanguage): Result<Int> {
        val langCode = if (lang == AppLanguage.ENGLISH) "en" else "bn"
        val edition = if (langCode == "en") "en-tafisr-ibn-kathir" else "bn-tafsir-ahsanul-bayaan"
        val sourceName = if (langCode == "en") "Tafsir Ibn Kathir" else "তাফসীর আহসানুল বায়ান"
        return try {
            val response = IslamicNetworkClient.tafsirApi.getSurahTafsir(edition, surahNumber)
            val ayahs = response.ayahs.orEmpty()
            if (ayahs.isNotEmpty()) {
                val entities = ayahs.map { dto ->
                    val cleaned = dto.text
                        .replace(Regex("<[^>]*>"), " ")
                        .replace(Regex("\\s+"), " ")
                        .trim()
                    CachedTafsirEntity(
                        id = "$surahNumber:${dto.ayah}:$langCode",
                        surahNumber = surahNumber,
                        ayahNumber = dto.ayah,
                        langCode = langCode,
                        text = cleaned,
                        sourceName = sourceName
                    )
                }
                dao.insertCachedTafsir(entities)
                Result.success(entities.size)
            } else {
                Result.failure(IllegalStateException("Tafsir unavailable"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    suspend fun fetchAndCacheSurahOnline(surahNumber: Int): Result<Int> {
        return try {
            val response = IslamicNetworkClient.quranApi.getSurahEditions(surahNumber)
            val editions = response.data
            if (editions != null && editions.size >= 3) {
                val arAyahs = editions[0].ayahs
                val bnAyahs = editions[1].ayahs
                val enAyahs = editions[2].ayahs
                val trAyahs = editions.getOrNull(3)?.ayahs.orEmpty()
                val entities = arAyahs.mapIndexed { index, ar ->
                    CachedAyahEntity(
                        id = "$surahNumber:${ar.numberInSurah}",
                        surahNumber = surahNumber,
                        ayahNumber = ar.numberInSurah,
                        arabicText = ar.text,
                        transliteration = trAyahs.getOrNull(index)?.text ?: "",
                        bengaliTranslation = bnAyahs.getOrNull(index)?.text ?: "",
                        englishTranslation = enAyahs.getOrNull(index)?.text ?: ""
                    )
                }
                dao.insertCachedAyahs(entities)
                Result.success(entities.size)
            } else {
                Result.failure(IllegalStateException("Incomplete Surah response"))
            }
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    fun observeWorshipDay(dateKey: String): Flow<WorshipDayEntity?> = dao.observeWorshipDay(dateKey)

    fun observeAllWorshipDays(): Flow<List<WorshipDayEntity>> = dao.observeAllWorshipDays()

    suspend fun saveWorshipDay(day: WorshipDayEntity) {
        dao.upsertWorshipDay(day)
        cloudSyncGateway.pushLocalSnapshot()
    }

    fun observeAllTasbih(): Flow<List<TasbihProgressEntity>> = dao.observeAllTasbih()

    suspend fun seedDefaultTasbihIfEmpty(existing: List<TasbihProgressEntity>) {
        if (existing.isEmpty()) {
            DuaCatalog.tasbihPresets.forEach { preset ->
                dao.upsertTasbih(
                    TasbihProgressEntity(
                        presetId = preset.id,
                        titleAr = preset.titleAr,
                        titleSub = preset.transliteration,
                        currentCount = 0,
                        targetCount = preset.defaultTarget,
                        lifetimeCount = 0L
                    )
                )
            }
        }
    }

    suspend fun saveTasbihProgress(progress: TasbihProgressEntity) {
        dao.upsertTasbih(progress)
    }

    fun observeDuaBookmarks(): Flow<Set<String>> =
        dao.observeDuaBookmarks().map { list -> list.map { it.duaId }.toSet() }

    suspend fun toggleDuaBookmark(duaId: String, currentlySaved: Boolean) {
        if (currentlySaved) {
            dao.deleteDuaBookmark(duaId)
        } else {
            dao.upsertDuaBookmark(DuaBookmarkEntity(duaId = duaId))
        }
    }

    // Custom Dua Collections (max 20)
    fun observeDuaCollections(): Flow<List<DuaCollectionEntity>> = dao.observeDuaCollections()

    fun observeAllDuaCollectionItems(): Flow<List<DuaCollectionItemEntity>> = dao.observeAllDuaCollectionItems()

    suspend fun createDuaCollection(name: String): Result<Long> {
        val clean = name.trim()
        if (clean.isEmpty()) return Result.failure(IllegalArgumentException("Empty name"))
        val count = dao.getDuaCollectionCount()
        if (count >= MAX_DUA_COLLECTIONS) {
            return Result.failure(IllegalStateException("Maximum 20 collections allowed"))
        }
        val id = dao.insertDuaCollection(DuaCollectionEntity(name = clean))
        return Result.success(id)
    }

    suspend fun renameDuaCollection(collectionId: Long, newName: String) {
        val clean = newName.trim()
        if (clean.isNotEmpty()) {
            dao.renameDuaCollection(collectionId, clean)
        }
    }

    suspend fun deleteDuaCollection(collectionId: Long) {
        dao.deleteItemsByCollection(collectionId)
        dao.deleteDuaCollection(collectionId)
    }

    suspend fun toggleDuaInCollection(collectionId: Long, duaId: String, currentlyInCollection: Boolean) {
        if (currentlyInCollection) {
            dao.deleteDuaCollectionItem(collectionId, duaId)
        } else {
            dao.upsertDuaCollectionItem(
                DuaCollectionItemEntity(
                    id = "${collectionId}_$duaId",
                    collectionId = collectionId,
                    duaId = duaId
                )
            )
        }
    }

    // Qaza Salah Tracker
    fun observeQazaSalah(): Flow<List<QazaSalahEntity>> = dao.observeQazaSalah()

    suspend fun seedQazaSalahIfEmpty(existing: List<QazaSalahEntity>) {
        if (existing.isEmpty()) {
            val keys = listOf("fajr", "dhuhr", "asr", "maghrib", "isha", "witr")
            dao.upsertQazaSalahAll(keys.map { QazaSalahEntity(prayerKey = it) })
        }
    }

    suspend fun saveQazaSalah(entry: QazaSalahEntity) {
        dao.upsertQazaSalah(entry.copy(updatedAt = System.currentTimeMillis()))
    }

    suspend fun addQazaDaysForAll(days: Int, currentList: List<QazaSalahEntity>) {
        if (days <= 0) return
        val map = currentList.associateBy { it.prayerKey }
        val keys = listOf("fajr", "dhuhr", "asr", "maghrib", "isha", "witr")
        val updated = keys.map { k ->
            val old = map[k] ?: QazaSalahEntity(prayerKey = k)
            old.copy(
                pendingCount = (old.pendingCount + days).coerceAtLeast(0),
                updatedAt = System.currentTimeMillis()
            )
        }
        dao.upsertQazaSalahAll(updated)
    }

    // Mahfel Tracker
    fun observeMahfelEntries(): Flow<List<MahfelEntryEntity>> = dao.observeMahfelEntries()

    suspend fun saveMahfelEntry(entry: MahfelEntryEntity) {
        dao.upsertMahfelEntry(entry)
    }

    suspend fun deleteMahfelEntry(id: Long) {
        dao.deleteMahfelEntry(id)
    }

    // Umrah Tracker
    fun observeUmrahProgress(): Flow<UmrahProgressEntity> =
        dao.observeUmrahProgress().map { it ?: UmrahProgressEntity() }

    suspend fun saveUmrahProgress(progress: UmrahProgressEntity) {
        dao.upsertUmrahProgress(progress.copy(updatedAt = System.currentTimeMillis()))
    }

    // Source Registry, Content Verification, Reports & Editorial Review
    fun observeAllVerifications(): Flow<List<ContentVerificationEntity>> = dao.observeAllVerifications()

    fun observeAllReports(): Flow<List<ContentReportEntity>> = dao.observeAllReports()

    fun observeRevisionHistory(): Flow<List<ContentRevisionEntity>> = dao.observeRevisionHistory()

    fun observeContentOverrides(): Flow<Map<String, ContentOverrideEntity>> =
        dao.observeContentOverrides().map { list -> list.associateBy { it.contentId } }

    suspend fun seedVerificationRegistryIfNeeded() {
        val seeds = VerifiedSourceRegistry.registryEntries.map { meta ->
            ContentVerificationEntity(
                contentId = meta.contentId,
                contentDomain = meta.domain.code,
                titleLabel = "${meta.titleBn} / ${meta.titleEn}",
                verificationStatus = meta.defaultStatus.code,
                reviewerName = "",
                reviewerCredentials = "",
                reviewNotes = "",
                reviewedAt = 0L
            )
        }
        dao.insertVerificationsIgnore(seeds)
    }

    /**
     * Stores a user report in Room WITHOUT altering live Islamic text or auto-marking anything verified.
     */
    suspend fun submitContentReport(
        contentId: String,
        domain: ContentDomain,
        contentTitle: String,
        issueType: ReportIssueType,
        userNote: String,
        suggestedCorrection: String
    ): Long {
        val cleanNote = userNote.trim()
        if (cleanNote.isEmpty()) throw IllegalArgumentException("Report description required")
        return dao.insertReport(
            ContentReportEntity(
                contentId = contentId,
                contentDomain = domain.code,
                contentTitle = contentTitle,
                issueType = issueType.code,
                userNote = cleanNote,
                suggestedCorrection = suggestedCorrection.trim(),
                reportStatus = "PENDING",
                createdAt = System.currentTimeMillis()
            )
        )
    }

    suspend fun updateReportStatus(reportId: Long, status: String, resolutionNote: String) {
        dao.updateReportStatus(
            reportId = reportId,
            status = status,
            resolvedAt = if (status == "RESOLVED" || status == "REJECTED") System.currentTimeMillis() else null,
            note = resolutionNote.trim()
        )
    }

    /**
     * Applies an explicit local editorial review, creating an immutable revision log entry,
     * updating the verification badge, and optionally storing a content override.
     */
    suspend fun applyEditorialReview(
        contentId: String,
        domain: ContentDomain,
        contentTitle: String,
        newStatus: VerificationStatus,
        reviewerName: String,
        reviewerCredentials: String,
        reviewNotes: String,
        reason: String,
        correctedReference: String = "",
        correctedTranslationBn: String = "",
        correctedTranslationEn: String = "",
        linkedReportId: Long? = null,
        reportResolutionStatus: String = "RESOLVED"
    ) {
        val cleanReviewer = reviewerName.trim()
        require(cleanReviewer.isNotEmpty()) { "Reviewer name is required" }

        val existing = dao.getVerificationById(contentId)
        val previousStatus = existing?.verificationStatus ?: VerificationStatus.PENDING_REVIEW.code
        val now = System.currentTimeMillis()

        val verification = ContentVerificationEntity(
            contentId = contentId,
            contentDomain = domain.code,
            titleLabel = existing?.titleLabel?.ifBlank { contentTitle } ?: contentTitle,
            verificationStatus = newStatus.code,
            reviewerName = cleanReviewer,
            reviewerCredentials = reviewerCredentials.trim(),
            reviewNotes = reviewNotes.trim(),
            reviewedAt = now
        )
        val revision = ContentRevisionEntity(
            contentId = contentId,
            contentTitle = contentTitle,
            previousStatus = previousStatus,
            newStatus = newStatus.code,
            correctedReference = correctedReference.trim(),
            correctedTranslationBn = correctedTranslationBn.trim(),
            correctedTranslationEn = correctedTranslationEn.trim(),
            editorName = cleanReviewer,
            reason = reason.trim().ifBlank { "Editorial status updated to ${newStatus.code}" },
            editedAt = now
        )
        val hasOverride = correctedReference.isNotBlank() ||
            correctedTranslationBn.isNotBlank() ||
            correctedTranslationEn.isNotBlank()
        val overrideEntity = if (hasOverride) {
            ContentOverrideEntity(
                contentId = contentId,
                correctedReference = correctedReference.trim(),
                correctedTranslationBn = correctedTranslationBn.trim(),
                correctedTranslationEn = correctedTranslationEn.trim(),
                updatedAt = now
            )
        } else {
            null
        }

        dao.applyEditorialReviewTransaction(
            verification = verification,
            revision = revision,
            overrideEntity = overrideEntity,
            linkedReportId = linkedReportId,
            reportResolutionStatus = reportResolutionStatus,
            resolutionNote = reviewNotes.trim().ifBlank { reason.trim() }
        )
    }

    suspend fun fetchNearbyMosques(lat: Double, lon: Double): Result<List<NearbyMosque>> {
        return try {
            val query = "[out:json][timeout:12];" +
                "(node[\"amenity\"=\"place_of_worship\"][\"religion\"=\"muslim\"](around:6000,$lat,$lon);" +
                "way[\"amenity\"=\"place_of_worship\"][\"religion\"=\"muslim\"](around:6000,$lat,$lon););" +
                "out center 25;"
            val response = IslamicNetworkClient.overpassApi.queryNearbyMosques(query)
            val mosques = response.elements.orEmpty()
                .mapNotNull { el ->
                    val elLat = el.lat ?: return@mapNotNull null
                    val elLon = el.lon ?: return@mapNotNull null
                    val name = el.tags?.get("name")
                        ?: el.tags?.get("name:en")
                        ?: el.tags?.get("name:bn")
                        ?: return@mapNotNull null
                    NearbyMosque(
                        id = el.id.toString(),
                        name = name,
                        latitude = elLat,
                        longitude = elLon,
                        distanceKm = PrayerTimeCalculator.haversineKm(lat, lon, elLat, elLon),
                        sourceLabel = "OpenStreetMap"
                    )
                }
                .sortedBy { it.distanceKm }
            Result.success(mosques)
        } catch (e: Exception) {
            Result.failure(e)
        }
    }

    companion object {
        const val MAX_DUA_COLLECTIONS = 20
    }
}
