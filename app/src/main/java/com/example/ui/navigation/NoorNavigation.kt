package com.example.ui.navigation

import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.MenuBook
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.GridView
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.NavigationBarItemDefaults
import androidx.compose.material3.NavigationRail
import androidx.compose.material3.NavigationRailItem
import androidx.compose.material3.NavigationRailItemDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import android.Manifest
import android.os.Build
import com.example.core.i18n.NoorStrings
import com.example.core.location.AutoLocationHelper
import com.example.core.notifications.PrayerNotificationHelper
import com.example.data.model.ThemeMode
import com.example.ui.NoorViewModel
import com.example.ui.screens.DigitalTasbihScreen
import com.example.ui.screens.DuaAzkarScreen
import com.example.ui.screens.HadithCollectionScreen
import com.example.ui.screens.HomeDashboardScreen
import com.example.ui.screens.IslamicCalendarScreen
import com.example.ui.screens.IslamicToolsHubScreen
import com.example.ui.screens.LanguageSelectionScreen
import com.example.ui.screens.MoreMenuScreen
import com.example.ui.screens.MosqueFinderScreen
import com.example.ui.screens.PrayerTimesScreen
import com.example.ui.screens.QiblaCompassScreen
import com.example.ui.screens.QuranListScreen
import com.example.ui.screens.QuranReaderScreen
import com.example.ui.screens.RamadanCalendarScreen
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import com.example.ui.screens.AboutScreen
import com.example.ui.screens.AdvancedPrayerSettingsScreen
import com.example.ui.screens.AdvancedReadingSettingsScreen
import com.example.ui.screens.AsmaulHusnaScreen
import com.example.ui.screens.BackupRestoreScreen
import com.example.ui.screens.FiveDailyPrayersScreen
import com.example.ui.screens.IslamicArticlesScreen
import com.example.ui.screens.MahfelTrackerScreen
import com.example.ui.screens.PrayerDetailScreen
import com.example.ui.screens.PrayerGuideScreen
import com.example.ui.screens.QazaSalahTrackerScreen
import com.example.ui.screens.RamadanTrackerScreen
import com.example.ui.screens.ReportAndReviewCenterScreen
import com.example.ui.screens.RuqyahScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.screens.SmartNotificationSettingsScreen
import com.example.ui.screens.SourceAndReferenceCenterScreen
import com.example.ui.screens.SplashScreen
import com.example.ui.screens.StoriesHubScreen
import com.example.ui.screens.StoryCategoryScreen
import com.example.ui.screens.StoryDetailScreen
import com.example.ui.screens.UmrahTrackerScreen
import com.example.ui.screens.WuduGuideScreen
import com.example.ui.screens.ZakatCalculatorScreen
import com.example.ui.screens.IslamicStatusScreen
import com.example.ui.screens.MyProfileScreen
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalNoorPalette
import androidx.compose.runtime.key
import androidx.lifecycle.ViewModelProvider.AndroidViewModelFactory.Companion.APPLICATION_KEY
import com.example.R
import com.example.core.auth.authStateFlow
import com.example.data.model.CloudAppConfig
import com.example.data.model.CloudHadith
import com.example.data.model.CloudNotification
import com.example.data.model.CloudSponsor
import com.example.data.model.CloudStatus
import com.example.data.remote.CloudContentRepository
import com.example.ui.CloudUiState
import com.example.ui.UserCloudViewModel
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseUser
import com.google.firebase.auth.auth
import com.google.firebase.firestore.FirebaseFirestore
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.lifecycle.viewmodel.initializer
import androidx.lifecycle.viewmodel.viewModelFactory
import androidx.navigation.NavHostController

object NoorRoutes {
    const val SPLASH = "splash"
    const val LANGUAGE = "language"
    const val HOME = "home"
    const val QURAN = "quran"
    const val QURAN_READER = "quran_reader/{surahNumber}?ayah={ayah}&tafsir={tafsir}"
    const val CALENDAR = "calendar"
    const val DUA = "dua"
    const val MORE = "more"
    const val PRAYER_TIMES = "prayer_times"
    const val HADITH = "hadith"
    const val TASBIH = "tasbih"
    const val TRACKER = "tracker"
    const val TOOLS = "tools"
    const val QIBLA = "qibla"
    const val ZAKAT = "zakat"
    const val ISLAMIC_CALENDAR = "islamic_calendar"
    const val MOSQUES = "mosques"
    const val SETTINGS = "settings"
    const val ABOUT = "about"
    const val PRAYER_GUIDE = "prayer_guide"
    const val WUDU_GUIDE = "wudu_guide"
    const val FIVE_DAILY_PRAYERS = "five_daily_prayers"
    const val PRAYER_DETAIL = "prayer_detail/{prayerId}"
    const val STORIES_HUB = "stories_hub"
    const val STORY_CATEGORY = "story_category/{categoryCode}"
    const val STORY_DETAIL = "story_detail/{storyId}"
    const val ASMAUL_HUSNA = "asmaul_husna"
    const val RUQYAH = "ruqyah"
    const val ARTICLES = "articles"
    const val QAZA_TRACKER = "qaza_tracker"
    const val MAHFEL_TRACKER = "mahfel_tracker"
    const val UMRAH_TRACKER = "umrah_tracker"
    const val SOURCE_CENTER = "source_center"
    const val VERIFICATION_REPORTS = "verification_reports"
    const val ADVANCED_PRAYER_SETTINGS = "advanced_prayer_settings"
    const val ADVANCED_READING_SETTINGS = "advanced_reading_settings"
    const val SMART_NOTIFICATIONS = "smart_notifications"
    const val BACKUP_RESTORE = "backup_restore"
    const val MY_PROFILE = "my_profile"
    const val ISLAMIC_STATUS = "islamic_status"

    fun quranReaderRoute(surahNumber: Int, ayah: Int = 1, openTafsir: Boolean = false): String =
        "quran_reader/$surahNumber?ayah=$ayah&tafsir=$openTafsir"
    fun prayerDetailRoute(prayerId: String): String = "prayer_detail/$prayerId"
    fun storyCategoryRoute(categoryCode: String): String = "story_category/$categoryCode"
    fun storyDetailRoute(storyId: String): String = "story_detail/$storyId"
}

private data class BottomNavItem(
    val route: String,
    val label: String,
    val icon: ImageVector,
    val tag: String
)

@Composable
fun NoorAppRoot(viewModel: NoorViewModel) {
    val navController = rememberNavController()
    val context = LocalContext.current
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val currentUser by remember { Firebase.auth.authStateFlow() }
        .collectAsStateWithLifecycle(initialValue = Firebase.auth.currentUser)

    val user = currentUser
    if (user != null) {
        key(user.uid) {
            val cloudVm: UserCloudViewModel = viewModel(
                key = user.uid,
                factory = viewModelFactory {
                    initializer {
                        val app = checkNotNull(this[APPLICATION_KEY])
                        val db = FirebaseFirestore.getInstance(app.getString(R.string.firestore_database_id))
                        val repo = CloudContentRepository(db)
                        UserCloudViewModel(
                            repository = repo,
                            initialLanguageCode = settings.language.code
                        )
                    }
                }
            )
            LaunchedEffect(settings.language.code) {
                cloudVm.syncUserProfile(settings.language.code)
            }
            val activeHadithsState by cloudVm.activeCloudHadiths.collectAsStateWithLifecycle()
            val activeStatusesState by cloudVm.activeCloudStatuses.collectAsStateWithLifecycle()
            val activeSponsorsState by cloudVm.activeCloudSponsors.collectAsStateWithLifecycle()
            val activeNotificationsState by cloudVm.activeCloudNotifications.collectAsStateWithLifecycle()
            val appConfig by cloudVm.appConfig.collectAsStateWithLifecycle()

            NoorScaffoldContent(
                navController = navController,
                viewModel = viewModel,
                currentUser = user,
                activeCloudHadiths = (activeHadithsState as? CloudUiState.Success)?.data ?: emptyList(),
                activeCloudStatuses = (activeStatusesState as? CloudUiState.Success)?.data ?: emptyList(),
                activeCloudSponsors = (activeSponsorsState as? CloudUiState.Success)?.data ?: emptyList(),
                activeCloudNotifications = (activeNotificationsState as? CloudUiState.Success)?.data ?: emptyList(),
                appConfig = appConfig
            )
        }
    } else {
        NoorScaffoldContent(
            navController = navController,
            viewModel = viewModel,
            currentUser = null,
            activeCloudHadiths = emptyList(),
            activeCloudStatuses = emptyList(),
            activeCloudSponsors = emptyList(),
            activeCloudNotifications = emptyList(),
            appConfig = null
        )
    }
}

@Composable
private fun NoorScaffoldContent(
    navController: NavHostController,
    viewModel: NoorViewModel,
    currentUser: FirebaseUser?,
    activeCloudHadiths: List<CloudHadith>,
    activeCloudStatuses: List<CloudStatus>,
    activeCloudSponsors: List<CloudSponsor>,
    activeCloudNotifications: List<CloudNotification>,
    appConfig: CloudAppConfig?
) {
    val settings by viewModel.settings.collectAsStateWithLifecycle()
    val countdown by viewModel.countdown.collectAsStateWithLifecycle()
    val bookmarks by viewModel.quranBookmarks.collectAsStateWithLifecycle()
    val history by viewModel.quranHistory.collectAsStateWithLifecycle()
    val duaBookmarks by viewModel.duaBookmarks.collectAsStateWithLifecycle()
    val duaCollections by viewModel.duaCollections.collectAsStateWithLifecycle()
    val duaCollectionItems by viewModel.duaCollectionItems.collectAsStateWithLifecycle()
    val tasbihList by viewModel.tasbihList.collectAsStateWithLifecycle()
    val todayWorship by viewModel.todayWorship.collectAsStateWithLifecycle()
    val allWorshipDays by viewModel.allWorshipDays.collectAsStateWithLifecycle()
    val qazaSalahList by viewModel.qazaSalahList.collectAsStateWithLifecycle()
    val mahfelEntries by viewModel.mahfelEntries.collectAsStateWithLifecycle()
    val umrahProgress by viewModel.umrahProgress.collectAsStateWithLifecycle()
    val readerState by viewModel.selectedSurahReader.collectAsStateWithLifecycle()
    val tafsirMap by viewModel.tafsirMap.collectAsStateWithLifecycle()
    val isLoadingTafsir by viewModel.isLoadingTafsir.collectAsStateWithLifecycle()
    val tafsirError by viewModel.tafsirError.collectAsStateWithLifecycle()
    val ayahSearchResults by viewModel.ayahSearchResults.collectAsStateWithLifecycle()
    val isSearchingAyahs by viewModel.isSearchingAyahs.collectAsStateWithLifecycle()
    val audioState by viewModel.audioState.collectAsStateWithLifecycle()
    val mosqueState by viewModel.mosqueState.collectAsStateWithLifecycle()
    val syncStatus by viewModel.syncStatus.collectAsStateWithLifecycle()
    val verifications by viewModel.verifications.collectAsStateWithLifecycle()
    val contentReports by viewModel.contentReports.collectAsStateWithLifecycle()
    val revisionHistory by viewModel.revisionHistory.collectAsStateWithLifecycle()
    val contentOverrides by viewModel.contentOverrides.collectAsStateWithLifecycle()
    val isDetectingGps by viewModel.isDetectingGps.collectAsStateWithLifecycle()

    val context = LocalContext.current
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val adjustments = settings.prayerAdjustments()
    val location = remember(
        settings.cityId,
        settings.gpsLat,
        settings.gpsLon,
        settings.gpsPlaceName,
        settings.gpsCountryName
    ) {
        viewModel.activeLocation(settings)
    }
    val prayerTimes = remember(location, settings.calculationMethod, settings.asrMethod, adjustments) {
        viewModel.todayPrayerTimes(settings)
    }
    val (ramadanYear, ramadanSchedule) = remember(location, settings.calculationMethod, settings.asrMethod, lang, adjustments) {
        viewModel.ramadanSchedule(settings)
    }

    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    var hasHandledStartupLocation by rememberSaveable { mutableStateOf(false) }
    var hasHandledStartupNotification by rememberSaveable { mutableStateOf(false) }

    val startupNotificationPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { granted ->
        if (granted) {
            viewModel.rescheduleNotificationsNow()
        }
    }

    val startupLocationPermLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestMultiplePermissions()
    ) { results ->
        if (results.values.any { it }) {
            viewModel.detectAndApplyGpsLocation(forceEnableAutoGps = true)
        }
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
            !PrayerNotificationHelper.hasNotificationPermission(context) &&
            !hasHandledStartupNotification
        ) {
            hasHandledStartupNotification = true
            startupNotificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
        }
    }

    LaunchedEffect(activeCloudNotifications, settings.seenCloudNotifIds) {
        if (activeCloudNotifications.isNotEmpty() &&
            PrayerNotificationHelper.hasNotificationPermission(context)
        ) {
            val unseen = activeCloudNotifications.filter { it.id.isNotBlank() && it.id !in settings.seenCloudNotifIds }
            if (unseen.isNotEmpty()) {
                unseen.take(3).forEach { item ->
                    PrayerNotificationHelper.showBroadcastNotification(
                        context = context,
                        notifId = item.id,
                        title = item.title(lang),
                        body = item.body(lang)
                    )
                }
                viewModel.markCloudNotificationsSeen(unseen.map { it.id })
            }
        }
    }

    LaunchedEffect(currentRoute, settings.autoGpsEnabled) {
        if (currentRoute == NoorRoutes.HOME) {
            if (settings.autoGpsEnabled && !hasHandledStartupLocation) {
                hasHandledStartupLocation = true
                if (AutoLocationHelper.hasLocationPermission(context)) {
                    viewModel.detectAndApplyGpsLocation(forceEnableAutoGps = false)
                    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                        !PrayerNotificationHelper.hasNotificationPermission(context) &&
                        !hasHandledStartupNotification
                    ) {
                        hasHandledStartupNotification = true
                        startupNotificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
                    }
                } else {
                    startupLocationPermLauncher.launch(AutoLocationHelper.REQUIRED_PERMISSIONS)
                }
            } else if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU &&
                !PrayerNotificationHelper.hasNotificationPermission(context) &&
                !hasHandledStartupNotification
            ) {
                hasHandledStartupNotification = true
                startupNotificationPermLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
            }
        }
    }

    val bottomItems = listOf(
        BottomNavItem(NoorRoutes.HOME, NoorStrings.navHome.get(lang), Icons.Default.Home, "nav_home"),
        BottomNavItem(NoorRoutes.QURAN, NoorStrings.navQuran.get(lang), Icons.AutoMirrored.Filled.MenuBook, "nav_quran"),
        BottomNavItem(NoorRoutes.CALENDAR, NoorStrings.navCalendar.get(lang), Icons.Default.CalendarMonth, "nav_calendar"),
        BottomNavItem(NoorRoutes.PRAYER_GUIDE, NoorStrings.navPrayerGuide.get(lang), Icons.Default.Mosque, "nav_prayer_guide"),
        BottomNavItem(NoorRoutes.MORE, NoorStrings.navMore.get(lang), Icons.Default.GridView, "nav_more")
    )
    val showMainNav = currentRoute in bottomItems.map { it.route }

    fun navigateTopLevel(route: String) {
        navController.navigate(route) {
            popUpTo(NoorRoutes.HOME) { saveState = true }
            launchSingleTop = true
            restoreState = true
        }
    }

    BoxWithConstraints(modifier = Modifier.fillMaxSize()) {
        val useRail = maxWidth >= 720.dp && showMainNav

        Scaffold(
            modifier = Modifier.fillMaxSize(),
            containerColor = palette.background,
            contentWindowInsets = WindowInsets.safeDrawing,
            bottomBar = {
                if (showMainNav && !useRail) {
                    NavigationBar(
                        containerColor = palette.navBarBg,
                        contentColor = GoldBright
                    ) {
                        bottomItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationBarItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = { Icon(item.icon, contentDescription = item.label) },
                                label = {
                                    Text(
                                        text = item.label,
                                        maxLines = 1,
                                        overflow = TextOverflow.Ellipsis,
                                        style = MaterialTheme.typography.labelSmall
                                    )
                                },
                                modifier = Modifier.testTag(item.tag),
                                colors = NavigationBarItemDefaults.colors(
                                    selectedIconColor = palette.background,
                                    selectedTextColor = palette.goldBright,
                                    indicatorColor = palette.gold,
                                    unselectedIconColor = Color(0xFFD2C5AA),
                                    unselectedTextColor = Color(0xFFD2C5AA)
                                )
                            )
                        }
                    }
                }
            }
        ) { innerPadding ->
            Row(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
            ) {
                if (useRail) {
                    NavigationRail(
                        containerColor = palette.navBarBg,
                        contentColor = palette.goldBright
                    ) {
                        bottomItems.forEach { item ->
                            val selected = currentRoute == item.route
                            NavigationRailItem(
                                selected = selected,
                                onClick = { navigateTopLevel(item.route) },
                                icon = { Icon(item.icon, contentDescription = item.label) },
                                label = { Text(item.label, maxLines = 1) },
                                colors = NavigationRailItemDefaults.colors(
                                    selectedIconColor = palette.background,
                                    selectedTextColor = palette.goldBright,
                                    indicatorColor = palette.gold,
                                    unselectedIconColor = Color(0xFFD2C5AA),
                                    unselectedTextColor = Color(0xFFD2C5AA)
                                )
                            )
                        }
                    }
                }

                NavHost(
                    navController = navController,
                    startDestination = NoorRoutes.SPLASH,
                    modifier = Modifier.weight(1f)
                ) {
                    composable(NoorRoutes.SPLASH) {
                        SplashScreen(
                            language = lang,
                            onSplashComplete = {
                                val target = if (settings.hasSelectedLanguage) NoorRoutes.HOME else NoorRoutes.LANGUAGE
                                navController.navigate(target) {
                                    popUpTo(NoorRoutes.SPLASH) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(NoorRoutes.LANGUAGE) {
                        LanguageSelectionScreen(
                            selectedLanguage = lang,
                            onLanguageSelected = { viewModel.selectLanguage(it, markOnboardingDone = false) },
                            onContinue = {
                                viewModel.selectLanguage(lang, markOnboardingDone = true)
                                navController.navigate(NoorRoutes.HOME) {
                                    popUpTo(NoorRoutes.LANGUAGE) { inclusive = true }
                                }
                            }
                        )
                    }

                    composable(NoorRoutes.HOME) {
                        HomeDashboardScreen(
                            settings = settings,
                            location = location,
                            prayerTimes = prayerTimes,
                            countdown = countdown,
                            todayWorship = todayWorship,
                            currentUser = currentUser,
                            cloudHadiths = activeCloudHadiths,
                            cloudSponsors = activeCloudSponsors,
                            cloudNotifications = activeCloudNotifications,
                            appConfig = appConfig,
                            onSelectCity = viewModel::selectCity,
                            onRequestAutoGps = {
                                if (AutoLocationHelper.hasLocationPermission(context)) {
                                    viewModel.detectAndApplyGpsLocation(forceEnableAutoGps = true)
                                } else {
                                    startupLocationPermLauncher.launch(AutoLocationHelper.REQUIRED_PERMISSIONS)
                                }
                            },
                            onToggleTheme = {
                                val next = if (palette.isDark) ThemeMode.LIGHT else ThemeMode.MAKKAH_ROYAL
                                viewModel.setThemeMode(next)
                            },
                            onOpenSettings = { navController.navigate(NoorRoutes.SETTINGS) },
                            onOpenMyProfile = { navController.navigate(NoorRoutes.MY_PROFILE) },
                            onOpenIslamicStatus = { navController.navigate(NoorRoutes.ISLAMIC_STATUS) },
                            onOpenPrayerTimes = { navController.navigate(NoorRoutes.PRAYER_TIMES) },
                            onOpenSurah = { surah -> navController.navigate(NoorRoutes.quranReaderRoute(surah)) },
                            onOpenHadith = { navController.navigate(NoorRoutes.HADITH) },
                            onOpenTracker = { navController.navigate(NoorRoutes.TRACKER) },
                            onOpenTasbih = { navController.navigate(NoorRoutes.TASBIH) },
                            onOpenQibla = { navController.navigate(NoorRoutes.QIBLA) },
                            onOpenZakat = { navController.navigate(NoorRoutes.ZAKAT) },
                            onOpenStories = { navController.navigate(NoorRoutes.STORIES_HUB) }
                        )
                    }

                    composable(NoorRoutes.QURAN) {
                        QuranListScreen(
                            settings = settings,
                            bookmarks = bookmarks,
                            history = history,
                            ayahSearchResults = ayahSearchResults,
                            isSearchingAyahs = isSearchingAyahs,
                            onSearchAyahs = viewModel::searchAyahs,
                            onOpenSurah = { surah, ayah, openTafsir ->
                                navController.navigate(NoorRoutes.quranReaderRoute(surah, ayah, openTafsir))
                            }
                        )
                    }

                    composable(
                        route = NoorRoutes.QURAN_READER,
                        arguments = listOf(
                            navArgument("surahNumber") { type = NavType.IntType },
                            navArgument("ayah") { type = NavType.IntType; defaultValue = 1 },
                            navArgument("tafsir") { type = NavType.BoolType; defaultValue = false }
                        )
                    ) { entry ->
                        val surahNum = entry.arguments?.getInt("surahNumber") ?: 1
                        val initAyah = entry.arguments?.getInt("ayah") ?: 1
                        val initTafsir = entry.arguments?.getBoolean("tafsir") ?: false
                        LaunchedEffect(surahNum, initAyah) {
                            viewModel.openSurah(surahNum, initAyah)
                        }
                        QuranReaderScreen(
                            surahNumber = surahNum,
                            initialAyah = initAyah,
                            initialShowTafsir = initTafsir,
                            readerState = readerState,
                            tafsirMap = tafsirMap,
                            isLoadingTafsir = isLoadingTafsir,
                            tafsirError = tafsirError,
                            settings = settings,
                            bookmarks = bookmarks,
                            audioState = audioState,
                            onBack = { navController.popBackStack() },
                            onSwitchSurah = { nextNum ->
                                navController.navigate(NoorRoutes.quranReaderRoute(nextNum)) {
                                    popUpTo(NoorRoutes.QURAN_READER) { inclusive = true }
                                }
                            },
                            onFetchFullSurah = viewModel::fetchFullSurahOnline,
                            onFetchTafsir = viewModel::fetchSurahTafsirOnline,
                            onRecordLastReadAyah = viewModel::recordLastReadAyah,
                            onToggleBookmark = viewModel::toggleAyahBookmark,
                            onToggleAudio = viewModel::toggleSurahAudio,
                            onSeekAudio = viewModel::seekAudio,
                            onUpdateFontSizes = viewModel::setFontSizes,
                            verifications = verifications,
                            overrides = contentOverrides,
                            onOpenAdvancedReadingSettings = { navController.navigate(NoorRoutes.ADVANCED_READING_SETTINGS) },
                            onSubmitReport = viewModel::submitContentReport
                        )
                    }

                    composable(NoorRoutes.CALENDAR) {
                        RamadanCalendarScreen(
                            settings = settings,
                            location = location,
                            countdown = countdown,
                            ramadanYear = ramadanYear,
                            schedule = ramadanSchedule,
                            onSelectCity = viewModel::selectCity
                        )
                    }

                    composable(NoorRoutes.DUA) {
                        DuaAzkarScreen(
                            settings = settings,
                            savedDuaIds = duaBookmarks,
                            collections = duaCollections,
                            collectionItems = duaCollectionItems,
                            onToggleSave = viewModel::toggleDuaBookmark,
                            onCreateCollection = viewModel::createDuaCollection,
                            onRenameCollection = viewModel::renameDuaCollection,
                            onDeleteCollection = viewModel::deleteDuaCollection,
                            onToggleDuaInCollection = viewModel::toggleDuaInCollection,
                            verifications = verifications,
                            overrides = contentOverrides,
                            onSubmitReport = viewModel::submitContentReport
                        )
                    }

                    composable(NoorRoutes.MORE) {
                        MoreMenuScreen(
                            settings = settings,
                            todayWorship = todayWorship,
                            onOpenIslamicStatus = { navController.navigate(NoorRoutes.ISLAMIC_STATUS) },
                            onOpenQuran = { navigateTopLevel(NoorRoutes.QURAN) },
                            onOpenDua = { navController.navigate(NoorRoutes.DUA) },
                            onOpenAsmaulHusna = { navController.navigate(NoorRoutes.ASMAUL_HUSNA) },
                            onOpenHadith = { navController.navigate(NoorRoutes.HADITH) },
                            onOpenRuqyah = { navController.navigate(NoorRoutes.RUQYAH) },
                            onOpenArticles = { navController.navigate(NoorRoutes.ARTICLES) },
                            onOpenPrayerTimes = { navController.navigate(NoorRoutes.PRAYER_TIMES) },
                            onOpenTasbih = { navController.navigate(NoorRoutes.TASBIH) },
                            onOpenTracker = { navController.navigate(NoorRoutes.TRACKER) },
                            onOpenQazaTracker = { navController.navigate(NoorRoutes.QAZA_TRACKER) },
                            onOpenMahfelTracker = { navController.navigate(NoorRoutes.MAHFEL_TRACKER) },
                            onOpenUmrahTracker = { navController.navigate(NoorRoutes.UMRAH_TRACKER) },
                            onOpenTools = { navController.navigate(NoorRoutes.TOOLS) },
                            onOpenQibla = { navController.navigate(NoorRoutes.QIBLA) },
                            onOpenZakat = { navController.navigate(NoorRoutes.ZAKAT) },
                            onOpenHijriCalendar = { navController.navigate(NoorRoutes.ISLAMIC_CALENDAR) },
                            onOpenMosqueFinder = { navController.navigate(NoorRoutes.MOSQUES) },
                            onOpenSettings = { navController.navigate(NoorRoutes.SETTINGS) },
                            onOpenAbout = { navController.navigate(NoorRoutes.ABOUT) },
                            onOpenSourceCenter = { navController.navigate(NoorRoutes.SOURCE_CENTER) },
                            onOpenVerificationCenter = { navController.navigate(NoorRoutes.VERIFICATION_REPORTS) },
                            onOpenAdvancedPrayerSettings = { navController.navigate(NoorRoutes.ADVANCED_PRAYER_SETTINGS) },
                            onOpenAdvancedReadingSettings = { navController.navigate(NoorRoutes.ADVANCED_READING_SETTINGS) },
                            onOpenSmartNotifications = { navController.navigate(NoorRoutes.SMART_NOTIFICATIONS) },
                            onOpenBackupRestore = { navController.navigate(NoorRoutes.BACKUP_RESTORE) }
                        )
                    }

                    composable(NoorRoutes.ASMAUL_HUSNA) {
                        AsmaulHusnaScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.RUQYAH) {
                        RuqyahScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.ARTICLES) {
                        IslamicArticlesScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            verifications = verifications,
                            overrides = contentOverrides,
                            onSubmitReport = viewModel::submitContentReport
                        )
                    }

                    composable(NoorRoutes.QAZA_TRACKER) {
                        QazaSalahTrackerScreen(
                            settings = settings,
                            qazaList = qazaSalahList,
                            onBack = { navController.popBackStack() },
                            onUpdateQaza = viewModel::updateQazaSalah,
                            onAddQazaDays = viewModel::addQazaDays
                        )
                    }

                    composable(NoorRoutes.MAHFEL_TRACKER) {
                        MahfelTrackerScreen(
                            settings = settings,
                            entries = mahfelEntries,
                            onBack = { navController.popBackStack() },
                            onSaveEntry = viewModel::saveMahfelEntry,
                            onDeleteEntry = viewModel::deleteMahfelEntry
                        )
                    }

                    composable(NoorRoutes.UMRAH_TRACKER) {
                        UmrahTrackerScreen(
                            settings = settings,
                            progress = umrahProgress,
                            onBack = { navController.popBackStack() },
                            onUpdateProgress = viewModel::updateUmrahProgress,
                            onCompleteUmrah = viewModel::completeAndResetUmrah
                        )
                    }

                    composable(NoorRoutes.PRAYER_TIMES) {
                        PrayerTimesScreen(
                            settings = settings,
                            location = location,
                            prayerTimes = prayerTimes,
                            countdown = countdown,
                            onBack = { navController.popBackStack() },
                            onSelectCity = viewModel::selectCity,
                            onToggleNotification = viewModel::toggleNotification,
                            onOpenAdvancedPrayerSettings = { navController.navigate(NoorRoutes.ADVANCED_PRAYER_SETTINGS) },
                            onOpenSmartNotifications = { navController.navigate(NoorRoutes.SMART_NOTIFICATIONS) }
                        )
                    }

                    composable(NoorRoutes.HADITH) {
                        HadithCollectionScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            cloudHadiths = activeCloudHadiths,
                            verifications = verifications,
                            overrides = contentOverrides,
                            onSubmitReport = viewModel::submitContentReport
                        )
                    }

                    composable(NoorRoutes.TASBIH) {
                        DigitalTasbihScreen(
                            settings = settings,
                            tasbihList = tasbihList,
                            onBack = { navController.popBackStack() },
                            onIncrement = viewModel::incrementTasbih,
                            onReset = viewModel::resetTasbih,
                            onUpdateTarget = viewModel::updateTasbihTarget,
                            onAddCustom = viewModel::addCustomTasbih
                        )
                    }

                    composable(NoorRoutes.TRACKER) {
                        RamadanTrackerScreen(
                            settings = settings,
                            todayWorship = todayWorship,
                            allWorshipDays = allWorshipDays,
                            onBack = { navController.popBackStack() },
                            onUpdateToday = viewModel::updateTodayWorship,
                            onToggleFastingForDate = viewModel::toggleFastingForDate
                        )
                    }

                    composable(NoorRoutes.TOOLS) {
                        IslamicToolsHubScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onOpenQibla = { navController.navigate(NoorRoutes.QIBLA) },
                            onOpenTasbih = { navController.navigate(NoorRoutes.TASBIH) },
                            onOpenQazaTracker = { navController.navigate(NoorRoutes.QAZA_TRACKER) },
                            onOpenZakat = { navController.navigate(NoorRoutes.ZAKAT) },
                            onOpenHijriCalendar = { navController.navigate(NoorRoutes.ISLAMIC_CALENDAR) },
                            onOpenMosqueFinder = { navController.navigate(NoorRoutes.MOSQUES) },
                            onOpenMahfelTracker = { navController.navigate(NoorRoutes.MAHFEL_TRACKER) },
                            onOpenUmrahTracker = { navController.navigate(NoorRoutes.UMRAH_TRACKER) }
                        )
                    }

                    composable(NoorRoutes.QIBLA) {
                        QiblaCompassScreen(
                            settings = settings,
                            location = location,
                            onBack = { navController.popBackStack() },
                            onSelectCity = viewModel::selectCity
                        )
                    }

                    composable(NoorRoutes.ZAKAT) {
                        ZakatCalculatorScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.ISLAMIC_CALENDAR) {
                        IslamicCalendarScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.MOSQUES) {
                        MosqueFinderScreen(
                            settings = settings,
                            location = location,
                            mosqueState = mosqueState,
                            onBack = { navController.popBackStack() },
                            onSearchMosques = viewModel::searchNearbyMosques,
                            onSelectCity = viewModel::selectCity
                        )
                    }

                    composable(NoorRoutes.SETTINGS) {
                        SettingsScreen(
                            settings = settings,
                            location = location,
                            syncStatus = syncStatus,
                            currentUserName = currentUser?.displayName?.takeIf { it.isNotBlank() }
                                ?: currentUser?.email?.substringBefore("@"),
                            currentUserEmail = currentUser?.email,
                            onOpenMyProfile = { navController.navigate(NoorRoutes.MY_PROFILE) },
                            onBack = { navController.popBackStack() },
                            onSelectLanguage = { viewModel.selectLanguage(it, markOnboardingDone = true) },
                            onSelectTheme = viewModel::setThemeMode,
                            onSelectCity = viewModel::selectCity,
                            onApplyGps = viewModel::applyGpsLocation,
                            onDetectAutoGps = { viewModel.detectAndApplyGpsLocation(forceEnableAutoGps = true) },
                            onSelectCalcMethod = viewModel::setCalculationMethod,
                            onSelectAsrMethod = viewModel::setAsrMethod,
                            onToggleNotification = viewModel::toggleNotification,
                            onOpenAdvancedPrayerSettings = { navController.navigate(NoorRoutes.ADVANCED_PRAYER_SETTINGS) },
                            onOpenAdvancedReadingSettings = { navController.navigate(NoorRoutes.ADVANCED_READING_SETTINGS) },
                            onOpenSmartNotifications = { navController.navigate(NoorRoutes.SMART_NOTIFICATIONS) },
                            onOpenBackupRestore = { navController.navigate(NoorRoutes.BACKUP_RESTORE) },
                            onOpenSourceCenter = { navController.navigate(NoorRoutes.SOURCE_CENTER) },
                            onOpenVerificationCenter = { navController.navigate(NoorRoutes.VERIFICATION_REPORTS) }
                        )
                    }

                    composable(NoorRoutes.SOURCE_CENTER) {
                        SourceAndReferenceCenterScreen(
                            language = lang,
                            verifications = verifications,
                            overrides = contentOverrides,
                            onSubmitReport = viewModel::submitContentReport,
                            onOpenVerificationCenter = { navController.navigate(NoorRoutes.VERIFICATION_REPORTS) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.VERIFICATION_REPORTS) {
                        ReportAndReviewCenterScreen(
                            language = lang,
                            editorialPinCode = settings.editorialPinCode,
                            reports = contentReports,
                            verifications = verifications,
                            revisions = revisionHistory,
                            onUpdateReportStatus = viewModel::updateReportStatus,
                            onApplyEditorialReview = viewModel::applyEditorialReview,
                            onUpdateEditorialPin = viewModel::setEditorialPin,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.ADVANCED_PRAYER_SETTINGS) {
                        AdvancedPrayerSettingsScreen(
                            settings = settings,
                            selectedCity = location,
                            todayTimes = prayerTimes,
                            isDetectingGps = isDetectingGps,
                            onSelectCity = { viewModel.selectCity(it.id) },
                            onDetectGps = {
                                if (AutoLocationHelper.hasLocationPermission(context)) {
                                    viewModel.detectAndApplyGpsLocation(forceEnableAutoGps = true)
                                } else {
                                    startupLocationPermLauncher.launch(AutoLocationHelper.REQUIRED_PERMISSIONS)
                                }
                            },
                            onSetMethod = viewModel::setCalculationMethod,
                            onSetAsr = viewModel::setAsrMethod,
                            onSet24Hour = viewModel::setUse24HourFormat,
                            onSetAdjustment = viewModel::setPrayerAdjustment,
                            onResetAdjustments = viewModel::resetPrayerAdjustments,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.ADVANCED_READING_SETTINGS) {
                        AdvancedReadingSettingsScreen(
                            settings = settings,
                            onSaveReadingSettings = viewModel::setAdvancedReadingSettings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.SMART_NOTIFICATIONS) {
                        SmartNotificationSettingsScreen(
                            settings = settings,
                            onToggleNotification = viewModel::toggleNotification,
                            onUpdateReminderSchedule = viewModel::updateSmartReminderSchedule,
                            onSendTestAlert = viewModel::sendTestNotification,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.BACKUP_RESTORE) {
                        BackupRestoreScreen(
                            language = lang,
                            onExportBackupJson = viewModel::exportBackupJson,
                            onParseBackupPreview = viewModel::parseBackupPreview,
                            onRestoreBackup = viewModel::restoreBackup,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.MY_PROFILE) {
                        MyProfileScreen(
                            language = lang,
                            currentUser = currentUser,
                            onAuthSuccess = {},
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(NoorRoutes.ISLAMIC_STATUS) {
                        IslamicStatusScreen(
                            language = lang,
                            isSignedIn = currentUser != null,
                            cloudStatuses = activeCloudStatuses,
                            appConfig = appConfig,
                            onOpenMyProfile = { navController.navigate(NoorRoutes.MY_PROFILE) },
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(
                        route = NoorRoutes.ABOUT,
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) {
                        AboutScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() }
                        )
                    }

                    composable(route = NoorRoutes.PRAYER_GUIDE) {
                        PrayerGuideScreen(
                            settings = settings,
                            onOpenWuduGuide = { navController.navigate(NoorRoutes.WUDU_GUIDE) },
                            onOpenFiveDaily = { navController.navigate(NoorRoutes.FIVE_DAILY_PRAYERS) },
                            onOpenPrayerDetail = { prayerId ->
                                navController.navigate(NoorRoutes.prayerDetailRoute(prayerId))
                            }
                        )
                    }

                    composable(
                        route = NoorRoutes.FIVE_DAILY_PRAYERS,
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) {
                        FiveDailyPrayersScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onOpenPrayerDetail = { prayerId ->
                                navController.navigate(NoorRoutes.prayerDetailRoute(prayerId))
                            },
                            onToggleBookmark = viewModel::toggleBookmarkedPrayer
                        )
                    }

                    composable(
                        route = NoorRoutes.PRAYER_DETAIL,
                        arguments = listOf(navArgument("prayerId") { type = NavType.StringType }),
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) { entry ->
                        val prayerId = entry.arguments?.getString("prayerId") ?: "fajr"
                        PrayerDetailScreen(
                            prayerId = prayerId,
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onTogglePrayerBookmark = viewModel::toggleBookmarkedPrayer,
                            onToggleFavDua = viewModel::toggleFavouritePrayerDua,
                            onToggleStepCompleted = viewModel::togglePrayerStep,
                            onMarkAllStepsCompleted = viewModel::markPrayerAllStepsCompleted,
                            onUpdateFontSizes = viewModel::setFontSizes
                        )
                    }

                    composable(
                        route = NoorRoutes.WUDU_GUIDE,
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) {
                        WuduGuideScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onToggleStepComplete = viewModel::toggleWuduStep,
                            onMarkGuideCompleted = viewModel::markWuduGuideCompleted,
                            onResetProgress = viewModel::resetWuduProgress
                        )
                    }

                    composable(
                        route = NoorRoutes.STORIES_HUB,
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) {
                        StoriesHubScreen(
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onOpenCategory = { cat ->
                                navController.navigate(NoorRoutes.storyCategoryRoute(cat.code))
                            },
                            onOpenStory = { storyId ->
                                navController.navigate(NoorRoutes.storyDetailRoute(storyId))
                            }
                        )
                    }

                    composable(
                        route = NoorRoutes.STORY_CATEGORY,
                        arguments = listOf(navArgument("categoryCode") { type = NavType.StringType }),
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) { entry ->
                        val catCode = entry.arguments?.getString("categoryCode") ?: "prophets"
                        StoryCategoryScreen(
                            categoryCode = catCode,
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onOpenStory = { storyId ->
                                navController.navigate(NoorRoutes.storyDetailRoute(storyId))
                            }
                        )
                    }

                    composable(
                        route = NoorRoutes.STORY_DETAIL,
                        arguments = listOf(navArgument("storyId") { type = NavType.StringType }),
                        enterTransition = {
                            slideInHorizontally(tween(260)) { it / 3 } + fadeIn(tween(220))
                        },
                        exitTransition = {
                            slideOutHorizontally(tween(220)) { it / 3 } + fadeOut(tween(180))
                        },
                        popEnterTransition = {
                            slideInHorizontally(tween(220)) { -it / 4 } + fadeIn(tween(200))
                        },
                        popExitTransition = {
                            slideOutHorizontally(tween(240)) { it / 3 } + fadeOut(tween(180))
                        }
                    ) { entry ->
                        val storyId = entry.arguments?.getString("storyId") ?: "prophet_adam"
                        StoryDetailScreen(
                            storyId = storyId,
                            settings = settings,
                            onBack = { navController.popBackStack() },
                            onNavigateStory = { nextId ->
                                navController.navigate(NoorRoutes.storyDetailRoute(nextId)) {
                                    popUpTo(NoorRoutes.STORY_DETAIL) { inclusive = true }
                                }
                            },
                            onToggleBookmark = viewModel::toggleBookmarkedStory,
                            onMarkRead = viewModel::markStoryRead,
                            onToggleDarkReadingMode = viewModel::toggleStoryDarkReadingMode,
                            onUpdateFontSizes = viewModel::setFontSizes
                        )
                    }
                }
            }
        }
    }
}
