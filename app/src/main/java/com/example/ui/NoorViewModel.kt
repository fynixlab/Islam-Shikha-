package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.NoorRamadanApp
import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.HijriDate
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.audio.QuranAudioPlaybackBridge
import com.example.core.audio.QuranAudioService
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedText
import com.example.core.i18n.NoorStrings
import com.example.core.location.AutoLocationHelper
import com.example.core.notifications.NotificationScheduler
import com.example.core.notifications.PrayerNotificationHelper
import com.example.data.backup.BackupPreview
import com.example.data.local.CachedTafsirEntity
import com.example.data.local.ContentOverrideEntity
import com.example.data.local.ContentReportEntity
import com.example.data.local.ContentRevisionEntity
import com.example.data.local.ContentVerificationEntity
import com.example.data.local.DuaCollectionEntity
import com.example.data.local.DuaCollectionItemEntity
import com.example.data.local.MahfelEntryEntity
import com.example.data.local.QazaSalahEntity
import com.example.data.local.QuranBookmarkEntity
import com.example.data.local.QuranHistoryEntity
import com.example.data.local.TasbihProgressEntity
import com.example.data.local.UmrahProgressEntity
import com.example.data.local.WorshipDayEntity
import com.example.data.model.AsrMethod
import com.example.data.model.AyahItem
import com.example.data.model.CalculationMethod
import com.example.data.model.CityLocation
import com.example.data.model.DailyPrayerTimes
import com.example.data.model.NearbyMosque
import com.example.data.model.RamadanDaySchedule
import com.example.data.model.ThemeMode
import com.example.data.preferences.ReaderColorMode
import com.example.data.preferences.ReadingLayoutMode
import com.example.data.preferences.TextAlignmentMode
import com.example.data.preferences.UserSettings
import com.example.data.sync.CloudSyncStatus
import com.example.data.verified.ContentDomain
import com.example.data.verified.LocationCatalog
import com.example.data.verified.QuranCatalog
import com.example.data.verified.ReportIssueType
import com.example.data.verified.VerificationStatus
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.collectLatest
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import java.util.TimeZone

data class CountdownState(
    val sehriRemainingSec: Long = 0L,
    val iftarRemainingSec: Long = 0L,
    val nextPrayerName: LocalizedText = NoorStrings.fajr,
    val nextPrayerRemainingSec: Long = 0L,
    val nextPrayerTimeFormatted: String = "",
    val currentTimeFormatted: String = "",
    val currentDateFormatted: String = ""
)

data class AudioPlayerState(
    val surahNumber: Int = 1,
    val isPlaying: Boolean = false,
    val isPreparing: Boolean = false,
    val errorMessage: String? = null,
    val currentPositionMs: Int = 0,
    val durationMs: Int = 0
)

data class MosqueFinderUiState(
    val isLoading: Boolean = false,
    val mosques: List<NearbyMosque> = emptyList(),
    val errorMessage: String? = null,
    val hasSearched: Boolean = false
)

data class SurahReaderUiState(
    val surahNumber: Int = 1,
    val ayahs: List<AyahItem> = emptyList(),
    val isFullCached: Boolean = false,
    val isAudioDownloaded: Boolean = false,
    val isLoadingOnline: Boolean = false,
    val downloadProgressPercent: Int? = null,
    val loadError: String? = null
)

class NoorViewModel(application: Application) : AndroidViewModel(application) {
    private val container = (application as NoorRamadanApp).container
    private val prefsRepo = container.preferencesRepository
    private val repo = container.noorRepository

    val settings: StateFlow<UserSettings> = prefsRepo.settingsFlow
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UserSettings())

    val syncStatus: StateFlow<CloudSyncStatus> = repo.syncStatus

    val quranBookmarks: StateFlow<List<QuranBookmarkEntity>> = repo.observeQuranBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val quranHistory: StateFlow<List<QuranHistoryEntity>> = repo.observeQuranHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val duaBookmarks: StateFlow<Set<String>> = repo.observeDuaBookmarks()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptySet())

    val duaCollections: StateFlow<List<DuaCollectionEntity>> = repo.observeDuaCollections()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val duaCollectionItems: StateFlow<List<DuaCollectionItemEntity>> = repo.observeAllDuaCollectionItems()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val tasbihList: StateFlow<List<TasbihProgressEntity>> = repo.observeAllTasbih()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val allWorshipDays: StateFlow<List<WorshipDayEntity>> = repo.observeAllWorshipDays()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val qazaSalahList: StateFlow<List<QazaSalahEntity>> = repo.observeQazaSalah()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val mahfelEntries: StateFlow<List<MahfelEntryEntity>> = repo.observeMahfelEntries()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val umrahProgress: StateFlow<UmrahProgressEntity> = repo.observeUmrahProgress()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), UmrahProgressEntity())

    val verifications: StateFlow<List<ContentVerificationEntity>> = repo.observeAllVerifications()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contentReports: StateFlow<List<ContentReportEntity>> = repo.observeAllReports()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val revisionHistory: StateFlow<List<ContentRevisionEntity>> = repo.observeRevisionHistory()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val contentOverrides: StateFlow<Map<String, ContentOverrideEntity>> = repo.observeContentOverrides()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyMap())

    private val todayKey: String
        get() = SimpleDateFormat("yyyy-MM-dd", Locale.US).format(Calendar.getInstance().time)

    val todayWorship: StateFlow<WorshipDayEntity> = repo.observeWorshipDay(todayKey)
        .combine(MutableStateFlow(todayKey)) { entity, key ->
            entity ?: WorshipDayEntity(dateKey = key)
        }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), WorshipDayEntity(todayKey))

    private val _countdown = MutableStateFlow(CountdownState())
    val countdown: StateFlow<CountdownState> = _countdown.asStateFlow()

    private val _selectedSurahReader = MutableStateFlow(SurahReaderUiState())
    val selectedSurahReader: StateFlow<SurahReaderUiState> = _selectedSurahReader.asStateFlow()

    private val _tafsirMap = MutableStateFlow<Map<Int, CachedTafsirEntity>>(emptyMap())
    val tafsirMap: StateFlow<Map<Int, CachedTafsirEntity>> = _tafsirMap.asStateFlow()

    private val _isLoadingTafsir = MutableStateFlow(false)
    val isLoadingTafsir: StateFlow<Boolean> = _isLoadingTafsir.asStateFlow()

    private val _tafsirError = MutableStateFlow<String?>(null)
    val tafsirError: StateFlow<String?> = _tafsirError.asStateFlow()

    private val _ayahSearchResults = MutableStateFlow<List<AyahItem>>(emptyList())
    val ayahSearchResults: StateFlow<List<AyahItem>> = _ayahSearchResults.asStateFlow()

    private val _isSearchingAyahs = MutableStateFlow(false)
    val isSearchingAyahs: StateFlow<Boolean> = _isSearchingAyahs.asStateFlow()

    val audioState: StateFlow<AudioPlayerState> = QuranAudioPlaybackBridge.audioState

    private val _mosqueState = MutableStateFlow(MosqueFinderUiState())
    val mosqueState: StateFlow<MosqueFinderUiState> = _mosqueState.asStateFlow()

    private val _isDetectingGps = MutableStateFlow(false)
    val isDetectingGps: StateFlow<Boolean> = _isDetectingGps.asStateFlow()

    private var readerObserverJob: kotlinx.coroutines.Job? = null
    private var tafsirObserverJob: kotlinx.coroutines.Job? = null
    private var searchJob: kotlinx.coroutines.Job? = null

    init {
        viewModelScope.launch {
            repo.seedVerificationRegistryIfNeeded()
        }

        viewModelScope.launch {
            prefsRepo.settingsFlow
                .map { s ->
                    listOf(
                        s.language, s.cityId, s.gpsLat, s.gpsLon, s.calculationMethod, s.asrMethod,
                        s.use24HourFormat, s.prayerAdjustments(),
                        s.notifySehri, s.notifyFajr, s.notifySunrise, s.notifyDhuhr,
                        s.notifyAsr, s.notifySunset, s.notifyMaghrib, s.notifyIsha,
                        s.notifyQuranReminder, s.quranReminderHour, s.quranReminderMinute, s.quranDailyPageGoal,
                        s.notifyDhikrReminder, s.dhikrReminderHour, s.dhikrReminderMinute,
                        s.notifyJummahReminder, s.jummahReminderHour, s.jummahReminderMinute,
                        s.notifyIslamicDates,
                        s.customReminderEnabled, s.customReminderTitle, s.customReminderHour, s.customReminderMinute
                    ) to s
                }
                .distinctUntilChanged { a, b -> a.first == b.first }
                .collectLatest { (_, activeSettings) ->
                    NotificationScheduler.rescheduleAll(getApplication(), activeSettings)
                }
        }

        viewModelScope.launch {
            repo.observeAllTasbih().collectLatest { list ->
                if (list.isEmpty()) {
                    repo.seedDefaultTasbihIfEmpty(list)
                }
            }
        }

        viewModelScope.launch {
            repo.observeQazaSalah().collectLatest { list ->
                if (list.isEmpty()) {
                    repo.seedQazaSalahIfEmpty(list)
                }
            }
        }

        // Live 1-second ticker for Sehri, Iftar, and Next Prayer countdowns
        viewModelScope.launch {
            while (true) {
                val s = settings.value
                val loc = activeLocation(s)
                val cal = Calendar.getInstance()
                val times = PrayerTimeCalculator.calculateToday(
                    location = loc,
                    method = s.calculationMethod,
                    asrMethod = s.asrMethod,
                    adjustments = s.prayerAdjustments(),
                    calendar = cal
                )
                val nowSec = cal.get(Calendar.HOUR_OF_DAY) * 3600L +
                    cal.get(Calendar.MINUTE) * 60L +
                    cal.get(Calendar.SECOND)

                val sehriSec = PrayerTimeCalculator.secondsUntilMinuteOfDay(times.sehriEndMinutes, cal)
                val iftarSec = PrayerTimeCalculator.secondsUntilMinuteOfDay(times.iftarMinutes, cal)

                val slots = listOf(
                    NoorStrings.fajr to times.fajrMinutes,
                    NoorStrings.dhuhr to times.dhuhrMinutes,
                    NoorStrings.asr to times.asrMinutes,
                    NoorStrings.maghrib to times.maghribMinutes,
                    NoorStrings.isha to times.ishaMinutes
                )
                val nextSlot = slots.firstOrNull { (_, min) -> min * 60L > nowSec } ?: slots.first()
                val nextSec = PrayerTimeCalculator.secondsUntilMinuteOfDay(nextSlot.second, cal)

                val timePattern = if (s.use24HourFormat) "HH:mm:ss" else "hh:mm:ss a"
                val nowTimeStr = SimpleDateFormat(timePattern, Locale.ENGLISH).format(cal.time)
                val nowDateStr = SimpleDateFormat("EEE, d MMM yyyy", Locale.ENGLISH).format(cal.time)

                _countdown.value = CountdownState(
                    sehriRemainingSec = sehriSec,
                    iftarRemainingSec = iftarSec,
                    nextPrayerName = nextSlot.first,
                    nextPrayerRemainingSec = nextSec,
                    nextPrayerTimeFormatted = PrayerTimeCalculator.formatMinutes(nextSlot.second, s.use24HourFormat),
                    currentTimeFormatted = nowTimeStr,
                    currentDateFormatted = nowDateStr
                )
                QuranAudioPlaybackBridge.currentLanguage = s.language
                delay(1000L)
            }
        }
    }

    fun activeLocation(s: UserSettings = settings.value): CityLocation {
        val base = LocationCatalog.findById(s.cityId)
        return if (s.gpsLat != null && s.gpsLon != null) {
            val tzHours = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3_600_000.0
            val place = s.gpsPlaceName?.takeIf { it.isNotBlank() }
            val country = s.gpsCountryName?.takeIf { it.isNotBlank() }
            base.copy(
                nameEn = place ?: base.nameEn,
                nameBn = place ?: base.nameBn,
                nameAr = place ?: base.nameAr,
                countryEn = country ?: base.countryEn,
                countryBn = country ?: base.countryBn,
                countryAr = country ?: base.countryAr,
                latitude = s.gpsLat,
                longitude = s.gpsLon,
                timeZoneOffsetHours = tzHours
            )
        } else {
            base
        }
    }

    fun todayPrayerTimes(s: UserSettings = settings.value): DailyPrayerTimes {
        return PrayerTimeCalculator.calculateToday(
            location = activeLocation(s),
            method = s.calculationMethod,
            asrMethod = s.asrMethod,
            adjustments = s.prayerAdjustments()
        )
    }

    fun todayHijri(): HijriDate = HijriCalendarHelper.todayHijri()

    fun ramadanSchedule(s: UserSettings = settings.value): Pair<Int, List<RamadanDaySchedule>> {
        val hToday = todayHijri()
        val targetYear = if (hToday.month > 9) hToday.year + 1 else hToday.year
        return targetYear to HijriCalendarHelper.buildRamadan30DaySchedule(
            hijriYear = targetYear,
            location = activeLocation(s),
            method = s.calculationMethod,
            asrMethod = s.asrMethod,
            lang = s.language,
            adjustments = s.prayerAdjustments()
        )
    }

    // Settings Actions
    fun selectLanguage(language: AppLanguage, markOnboardingDone: Boolean = true) {
        viewModelScope.launch {
            prefsRepo.setLanguage(language, markOnboardingDone)
            val s = settings.value
            if (s.gpsLat != null && s.gpsLon != null) {
                val (place, country) = AutoLocationHelper.reverseGeocodeOnly(
                    context = getApplication(),
                    lat = s.gpsLat,
                    lon = s.gpsLon,
                    language = language
                )
                val nearest = LocationCatalog.findNearest(s.gpsLat, s.gpsLon)
                prefsRepo.setGpsCoordinates(
                    lat = s.gpsLat,
                    lon = s.gpsLon,
                    nearestCityId = nearest.id,
                    placeName = place,
                    countryName = country,
                    enableAutoGps = s.autoGpsEnabled
                )
            }
        }
    }

    fun setThemeMode(mode: ThemeMode) {
        viewModelScope.launch { prefsRepo.setThemeMode(mode) }
    }

    fun selectCity(cityId: String) {
        viewModelScope.launch { prefsRepo.setCity(cityId, clearGps = true) }
    }

    fun applyGpsLocation(lat: Double, lon: Double) {
        viewModelScope.launch {
            val nearest = LocationCatalog.findNearest(lat, lon)
            val (place, country) = AutoLocationHelper.reverseGeocodeOnly(
                context = getApplication(),
                lat = lat,
                lon = lon,
                language = settings.value.language
            )
            prefsRepo.setGpsCoordinates(
                lat = lat,
                lon = lon,
                nearestCityId = nearest.id,
                placeName = place,
                countryName = country,
                enableAutoGps = true
            )
        }
    }

    fun detectAndApplyGpsLocation(forceEnableAutoGps: Boolean = true) {
        if (_isDetectingGps.value) return
        viewModelScope.launch {
            _isDetectingGps.value = true
            try {
                if (forceEnableAutoGps) {
                    prefsRepo.setAutoGpsEnabled(true)
                }
                val detected = AutoLocationHelper.detectCurrentLocation(
                    context = getApplication(),
                    language = settings.value.language
                )
                if (detected != null) {
                    prefsRepo.setGpsCoordinates(
                        lat = detected.latitude,
                        lon = detected.longitude,
                        nearestCityId = detected.nearestCityId,
                        placeName = detected.placeName,
                        countryName = detected.countryName,
                        enableAutoGps = true
                    )
                }
            } finally {
                _isDetectingGps.value = false
            }
        }
    }

    fun setCalculationMethod(method: CalculationMethod) {
        viewModelScope.launch { prefsRepo.setCalculationMethod(method) }
    }

    fun setAsrMethod(method: AsrMethod) {
        viewModelScope.launch { prefsRepo.setAsrMethod(method) }
    }

    fun setUse24HourFormat(use24h: Boolean) {
        viewModelScope.launch { prefsRepo.setUse24HourFormat(use24h) }
    }

    fun setPrayerAdjustment(key: String, minutesOffset: Int) {
        viewModelScope.launch { prefsRepo.setPrayerAdjustment(key, minutesOffset) }
    }

    fun resetPrayerAdjustments() {
        viewModelScope.launch { prefsRepo.resetAllPrayerAdjustments() }
    }

    fun setFontSizes(arabicSp: Float, translationSp: Float) {
        viewModelScope.launch { prefsRepo.setFontSizes(arabicSp, translationSp) }
    }

    fun setAdvancedReadingSettings(
        arabicSp: Float,
        bengaliSp: Float,
        englishSp: Float,
        lineSpacingMult: Float,
        alignmentMode: TextAlignmentMode,
        layoutMode: ReadingLayoutMode,
        colorMode: ReaderColorMode
    ) {
        viewModelScope.launch {
            prefsRepo.setAdvancedReadingSettings(
                arabicSp = arabicSp,
                bengaliSp = bengaliSp,
                englishSp = englishSp,
                lineSpacingMult = lineSpacingMult,
                alignmentMode = alignmentMode,
                layoutMode = layoutMode,
                colorMode = colorMode
            )
        }
    }

    fun setQuranGoal(pages: Int) {
        viewModelScope.launch { prefsRepo.setQuranDailyGoal(pages) }
    }

    fun toggleNotification(key: String, enabled: Boolean) {
        viewModelScope.launch { prefsRepo.updateNotification(key, enabled) }
    }

    fun updateSmartReminderSchedule(
        typeKey: String,
        enabled: Boolean,
        hour: Int,
        minute: Int,
        customTitle: String? = null
    ) {
        viewModelScope.launch {
            prefsRepo.updateSmartReminderSchedule(typeKey, enabled, hour, minute, customTitle)
        }
    }

    fun rescheduleNotificationsNow() {
        viewModelScope.launch {
            val latest = prefsRepo.settingsFlow.first()
            NotificationScheduler.rescheduleAll(getApplication(), latest)
        }
    }

    fun sendTestNotification() {
        val s = settings.value
        val c = countdown.value
        PrayerNotificationHelper.showPrayerNotification(
            context = getApplication(),
            title = NoorStrings.appTitle.get(s.language),
            message = "${NoorStrings.nextPrayer.get(s.language)}: ${c.nextPrayerName.get(s.language)} (${c.nextPrayerTimeFormatted})"
        )
    }

    // Verification, Reports & Editorial Review Actions
    fun submitContentReport(
        contentId: String,
        domain: ContentDomain,
        contentTitle: String,
        issueType: ReportIssueType,
        userNote: String,
        suggestedCorrection: String
    ) {
        viewModelScope.launch {
            runCatching {
                repo.submitContentReport(
                    contentId = contentId,
                    domain = domain,
                    contentTitle = contentTitle,
                    issueType = issueType,
                    userNote = userNote,
                    suggestedCorrection = suggestedCorrection
                )
            }
        }
    }

    fun updateReportStatus(reportId: Long, status: String, resolutionNote: String) {
        viewModelScope.launch {
            repo.updateReportStatus(reportId, status, resolutionNote)
        }
    }

    fun applyEditorialReview(
        contentId: String,
        domain: ContentDomain,
        title: String,
        status: VerificationStatus,
        reviewerName: String,
        credentials: String,
        reviewNotes: String,
        reason: String,
        correctedRef: String,
        correctedBn: String,
        correctedEn: String,
        linkedReportId: Long?,
        resolutionStatus: String
    ) {
        viewModelScope.launch {
            runCatching {
                repo.applyEditorialReview(
                    contentId = contentId,
                    domain = domain,
                    contentTitle = title,
                    newStatus = status,
                    reviewerName = reviewerName,
                    reviewerCredentials = credentials,
                    reviewNotes = reviewNotes,
                    reason = reason,
                    correctedReference = correctedRef,
                    correctedTranslationBn = correctedBn,
                    correctedTranslationEn = correctedEn,
                    linkedReportId = linkedReportId,
                    reportResolutionStatus = resolutionStatus
                )
            }
        }
    }

    fun setEditorialPin(newPin: String) {
        viewModelScope.launch { prefsRepo.setEditorialPin(newPin) }
    }

    // Backup & Restore Actions
    suspend fun exportBackupJson(): String = container.backupManager.exportFullBackupJson()

    fun parseBackupPreview(rawJson: String): Result<BackupPreview> =
        container.backupManager.parseAndPreview(rawJson)

    suspend fun restoreBackup(preview: BackupPreview, replaceExisting: Boolean): Result<Unit> {
        val result = container.backupManager.restoreFromBackup(
            preview = preview,
            replaceExisting = replaceExisting,
            restorePreferences = true
        )
        if (result.isSuccess) {
            val latest = prefsRepo.settingsFlow.first()
            NotificationScheduler.rescheduleAll(getApplication(), latest)
        }
        return result
    }

    fun toggleWuduStep(stepNumber: Int) {
        viewModelScope.launch { prefsRepo.toggleWuduStep(stepNumber) }
    }

    fun markWuduGuideCompleted() {
        viewModelScope.launch { prefsRepo.markWuduGuideCompleted() }
    }

    fun resetWuduProgress() {
        viewModelScope.launch { prefsRepo.resetWuduProgress() }
    }

    fun toggleBookmarkedPrayer(prayerId: String) {
        viewModelScope.launch { prefsRepo.toggleBookmarkedPrayer(prayerId) }
    }

    fun toggleFavouritePrayerDua(duaId: String) {
        viewModelScope.launch { prefsRepo.toggleFavouritePrayerDua(duaId) }
    }

    fun togglePrayerStep(prayerId: String, stepNumber: Int) {
        viewModelScope.launch { prefsRepo.togglePrayerStep(prayerId, stepNumber) }
    }

    fun markPrayerAllStepsCompleted(prayerId: String, totalSteps: Int) {
        viewModelScope.launch { prefsRepo.markPrayerAllStepsCompleted(prayerId, totalSteps) }
    }

    fun toggleBookmarkedStory(storyId: String) {
        viewModelScope.launch { prefsRepo.toggleBookmarkedStory(storyId) }
    }

    fun markStoryRead(storyId: String) {
        viewModelScope.launch { prefsRepo.markStoryRead(storyId) }
    }

    fun toggleStoryDarkReadingMode() {
        viewModelScope.launch { prefsRepo.toggleStoryDarkReadingMode() }
    }

    fun markCloudNotificationsSeen(ids: Collection<String>) {
        viewModelScope.launch { prefsRepo.markCloudNotificationsSeen(ids) }
    }

    private fun localAudioFile(surahNumber: Int): java.io.File {
        val dir = java.io.File(getApplication<Application>().filesDir, "quran_audio")
        if (!dir.exists()) dir.mkdirs()
        return java.io.File(dir, "surah_$surahNumber.mp3")
    }

    // Quran Reader Actions
    fun openSurah(surahNumber: Int, initialAyah: Int = 1) {
        readerObserverJob?.cancel()
        tafsirObserverJob?.cancel()
        _tafsirMap.value = emptyMap()
        _tafsirError.value = null

        val hasAudio = localAudioFile(surahNumber).let { it.exists() && it.length() > 0L }
        _selectedSurahReader.value = SurahReaderUiState(
            surahNumber = surahNumber,
            ayahs = QuranCatalog.getOfflineVersesForSurah(surahNumber),
            isAudioDownloaded = hasAudio
        )
        viewModelScope.launch {
            repo.recordSurahRead(surahNumber, initialAyah)
        }
        readerObserverJob = viewModelScope.launch {
            repo.observeSurahAyahs(surahNumber).collectLatest { (ayahs, isFull) ->
                val audioReady = localAudioFile(surahNumber).let { it.exists() && it.length() > 0L }
                _selectedSurahReader.update {
                    it.copy(
                        surahNumber = surahNumber,
                        ayahs = ayahs,
                        isFullCached = isFull,
                        isAudioDownloaded = audioReady
                    )
                }
            }
        }
        tafsirObserverJob = viewModelScope.launch {
            repo.observeSurahTafsir(surahNumber, settings.value.language).collectLatest { map ->
                _tafsirMap.value = map
            }
        }
    }

    fun recordLastReadAyah(surahNumber: Int, ayahNumber: Int) {
        viewModelScope.launch {
            repo.recordSurahRead(surahNumber, ayahNumber)
        }
    }

    fun fetchSurahTafsirOnline(surahNumber: Int) {
        if (_isLoadingTafsir.value) return
        viewModelScope.launch {
            _isLoadingTafsir.value = true
            _tafsirError.value = null
            val res = repo.fetchAndCacheTafsirOnline(surahNumber, settings.value.language)
            if (res.isFailure) {
                _tafsirError.value = when (settings.value.language) {
                    AppLanguage.BENGALI -> "অনলাইন তাফসীর লোড করা যায়নি। ইন্টারনেট সংযোগ পরীক্ষা করুন।"
                    AppLanguage.ENGLISH -> "Could not load online Tafsir. Please check your internet connection."
                    AppLanguage.ARABIC -> "تعذر تحميل التفسير عبر الإنترنت."
                    else -> "Could not load online Tafsir. Please check your internet connection."
                }
            }
            _isLoadingTafsir.value = false
        }
    }

    fun searchAyahs(query: String) {
        searchJob?.cancel()
        val trimmed = query.trim()
        if (trimmed.length < 2) {
            _ayahSearchResults.value = emptyList()
            _isSearchingAyahs.value = false
            return
        }
        searchJob = viewModelScope.launch {
            _isSearchingAyahs.value = true
            delay(250L)
            _ayahSearchResults.value = repo.searchAvailableAyahs(trimmed)
            _isSearchingAyahs.value = false
        }
    }

    fun fetchFullSurahOnline(surahNumber: Int) {
        viewModelScope.launch {
            _selectedSurahReader.update {
                it.copy(isLoadingOnline = true, downloadProgressPercent = 0, loadError = null)
            }
            val needsText = !_selectedSurahReader.value.isFullCached
            val textResult = if (needsText) {
                var res = repo.fetchAndCacheSurahOnline(surahNumber)
                if (res.isFailure) {
                    delay(800L)
                    res = repo.fetchAndCacheSurahOnline(surahNumber)
                }
                res
            } else {
                Result.success(0)
            }

            val audioResult = downloadSurahAudioOffline(surahNumber) { pct ->
                _selectedSurahReader.update { it.copy(downloadProgressPercent = pct) }
            }

            val rawFailure = textResult.exceptionOrNull() ?: audioResult.exceptionOrNull()
            val errorMsg = if (rawFailure != null) {
                when (settings.value.language) {
                    AppLanguage.BENGALI -> "ডাউনলোড সম্পূর্ণ হয়নি। আপনার ইন্টারনেট সংযোগ পরীক্ষা করে আবার চেষ্টা করুন।"
                    AppLanguage.ENGLISH -> "Download interrupted. Please check your internet connection and tap again to resume."
                    AppLanguage.ARABIC -> "تعذر إكمال التحميل. يرجى التحقق من الاتصال بالإنترنت والمحاولة مرة أخرى."
                    else -> "Download interrupted. Please check your internet connection and tap again to resume."
                }
            } else null

            val audioReady = localAudioFile(surahNumber).let { it.exists() && it.length() > 0L }
            _selectedSurahReader.update {
                it.copy(
                    isLoadingOnline = false,
                    downloadProgressPercent = null,
                    isAudioDownloaded = audioReady,
                    loadError = errorMsg
                )
            }
        }
    }

    private suspend fun downloadSurahAudioOffline(
        surahNumber: Int,
        onProgress: (Int) -> Unit
    ): Result<Unit> {
        val destFile = localAudioFile(surahNumber)
        if (destFile.exists() && destFile.length() > 0L) {
            onProgress(100)
            return Result.success(Unit)
        }
        return kotlinx.coroutines.withContext(kotlinx.coroutines.Dispatchers.IO) {
            val padded = surahNumber.toString().padStart(3, '0')
            val urls = listOf(
                "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/$surahNumber.mp3",
                "https://server8.mp3quran.net/afs/$padded.mp3"
            )
            val tempFile = java.io.File(destFile.parentFile, "${destFile.name}.part")
            val client = com.example.data.remote.IslamicNetworkClient.downloadClient

            var lastError: Exception? = null
            for (url in urls) {
                for (attempt in 1..3) {
                    try {
                        val existingBytes = if (tempFile.exists()) tempFile.length() else 0L
                        val reqBuilder = okhttp3.Request.Builder()
                            .url(url)
                            .header("Connection", "close")
                        if (existingBytes > 0L) {
                            reqBuilder.header("Range", "bytes=$existingBytes-")
                        }

                        client.newCall(reqBuilder.build()).execute().use { response ->
                            if (response.code == 416) {
                                // Range not satisfiable: file already complete or reset needed
                                if (tempFile.exists() && tempFile.length() > 0L) {
                                    if (destFile.exists()) destFile.delete()
                                    tempFile.renameTo(destFile)
                                    onProgress(100)
                                    return@withContext Result.success(Unit)
                                }
                            }
                            if (!response.isSuccessful && response.code != 206) {
                                throw IllegalStateException("HTTP ${response.code}")
                            }
                            val body = response.body ?: throw IllegalStateException("Empty body")
                            val append = response.code == 206 && existingBytes > 0L
                            val contentLen = body.contentLength()
                            val totalBytes = if (contentLen > 0L) {
                                (if (append) existingBytes else 0L) + contentLen
                            } else -1L

                            if (!append && tempFile.exists()) {
                                tempFile.delete()
                            }

                            var downloaded = if (append) existingBytes else 0L
                            body.byteStream().use { input ->
                                java.io.FileOutputStream(tempFile, append).use { output ->
                                    val buffer = ByteArray(16 * 1024)
                                    while (true) {
                                        val read = input.read(buffer)
                                        if (read == -1) break
                                        output.write(buffer, 0, read)
                                        downloaded += read
                                        if (totalBytes > 0L) {
                                            val pct = ((downloaded * 100L) / totalBytes).toInt().coerceIn(0, 99)
                                            onProgress(pct)
                                        }
                                    }
                                    output.flush()
                                }
                            }
                        }

                        if (tempFile.exists() && tempFile.length() > 0L) {
                            if (destFile.exists()) destFile.delete()
                            tempFile.renameTo(destFile)
                            onProgress(100)
                            return@withContext Result.success(Unit)
                        }
                    } catch (e: Exception) {
                        lastError = e
                        if (attempt < 3) kotlinx.coroutines.delay(900L * attempt)
                    }
                }
                // If switching to another mirror, clear partial bytes from previous mirror
                if (tempFile.exists()) tempFile.delete()
            }
            Result.failure(lastError ?: IllegalStateException("Download failed"))
        }
    }

    fun toggleAyahBookmark(ayah: AyahItem, currentlyBookmarked: Boolean) {
        val surah = QuranCatalog.getSurah(ayah.surahNumber)
        viewModelScope.launch {
            repo.toggleQuranBookmark(
                surahNumber = ayah.surahNumber,
                ayahNumber = ayah.ayahNumber,
                surahName = surah.nameEnglish,
                previewText = ayah.arabicText,
                currentlyBookmarked = currentlyBookmarked
            )
        }
    }

    // Audio Recitation (Foreground service with media notification & lockscreen controls)
    fun toggleSurahAudio(surahNumber: Int) {
        QuranAudioPlaybackBridge.currentLanguage = settings.value.language
        QuranAudioService.toggleSurah(getApplication(), surahNumber)
    }

    fun seekAudio(fraction: Float) {
        QuranAudioService.seek(getApplication(), fraction)
    }

    // Dua & Collection Actions
    fun toggleDuaBookmark(duaId: String, currentlySaved: Boolean) {
        viewModelScope.launch { repo.toggleDuaBookmark(duaId, currentlySaved) }
    }

    fun createDuaCollection(name: String) {
        viewModelScope.launch { repo.createDuaCollection(name) }
    }

    fun renameDuaCollection(collectionId: Long, newName: String) {
        viewModelScope.launch { repo.renameDuaCollection(collectionId, newName) }
    }

    fun deleteDuaCollection(collectionId: Long) {
        viewModelScope.launch { repo.deleteDuaCollection(collectionId) }
    }

    fun toggleDuaInCollection(collectionId: Long, duaId: String, currentlyInCollection: Boolean) {
        viewModelScope.launch { repo.toggleDuaInCollection(collectionId, duaId, currentlyInCollection) }
    }

    // Qaza Salah Tracker Actions
    fun updateQazaSalah(entry: QazaSalahEntity) {
        viewModelScope.launch { repo.saveQazaSalah(entry) }
    }

    fun addQazaDays(days: Int) {
        viewModelScope.launch { repo.addQazaDaysForAll(days, qazaSalahList.value) }
    }

    // Mahfel Tracker Actions
    fun saveMahfelEntry(entry: MahfelEntryEntity) {
        viewModelScope.launch { repo.saveMahfelEntry(entry) }
    }

    fun deleteMahfelEntry(id: Long) {
        viewModelScope.launch { repo.deleteMahfelEntry(id) }
    }

    // Umrah Tracker Actions
    fun updateUmrahProgress(progress: UmrahProgressEntity) {
        viewModelScope.launch { repo.saveUmrahProgress(progress) }
    }

    fun completeAndResetUmrah() {
        val current = umrahProgress.value
        viewModelScope.launch {
            repo.saveUmrahProgress(
                UmrahProgressEntity(
                    id = current.id,
                    completedCount = current.completedCount + 1
                )
            )
        }
    }

    // Tasbih Actions
    fun incrementTasbih(item: TasbihProgressEntity) {
        val nextCount = if (item.currentCount + 1 > item.targetCount) 1 else item.currentCount + 1
        viewModelScope.launch {
            repo.saveTasbihProgress(
                item.copy(
                    currentCount = nextCount,
                    lifetimeCount = item.lifetimeCount + 1
                )
            )
        }
    }

    fun resetTasbih(item: TasbihProgressEntity) {
        viewModelScope.launch {
            repo.saveTasbihProgress(item.copy(currentCount = 0))
        }
    }

    fun updateTasbihTarget(item: TasbihProgressEntity, newTarget: Int) {
        viewModelScope.launch {
            repo.saveTasbihProgress(item.copy(targetCount = newTarget.coerceIn(1, 9999)))
        }
    }

    fun addCustomTasbih(titleAr: String, translit: String, target: Int) {
        val id = "custom_${System.currentTimeMillis()}"
        viewModelScope.launch {
            repo.saveTasbihProgress(
                TasbihProgressEntity(
                    presetId = id,
                    titleAr = titleAr.ifBlank { translit },
                    titleSub = translit.ifBlank { titleAr },
                    currentCount = 0,
                    targetCount = target.coerceIn(1, 9999),
                    lifetimeCount = 0L
                )
            )
        }
    }

    // Worship Tracker Actions
    fun updateTodayWorship(transform: (WorshipDayEntity) -> WorshipDayEntity) {
        val updated = transform(todayWorship.value)
        viewModelScope.launch { repo.saveWorshipDay(updated) }
    }

    fun toggleFastingForDate(dateKey: String) {
        val existing = allWorshipDays.value.firstOrNull { it.dateKey == dateKey }
            ?: WorshipDayEntity(dateKey = dateKey)
        viewModelScope.launch {
            repo.saveWorshipDay(existing.copy(fasted = !existing.fasted))
        }
    }

    // Mosque Finder
    fun searchNearbyMosques() {
        val loc = activeLocation()
        viewModelScope.launch {
            _mosqueState.value = MosqueFinderUiState(isLoading = true, hasSearched = true)
            val result = repo.fetchNearbyMosques(loc.latitude, loc.longitude)
            result.fold(
                onSuccess = { list ->
                    _mosqueState.value = MosqueFinderUiState(
                        isLoading = false,
                        mosques = list,
                        hasSearched = true
                    )
                },
                onFailure = { err ->
                    _mosqueState.value = MosqueFinderUiState(
                        isLoading = false,
                        errorMessage = err.localizedMessage ?: "Unable to fetch nearby mosques offline.",
                        hasSearched = true
                    )
                }
            )
        }
    }

    override fun onCleared() {
        super.onCleared()
    }
}
