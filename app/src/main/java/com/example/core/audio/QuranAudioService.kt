package com.example.core.audio

import android.app.Notification
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.app.Service
import android.content.Context
import android.content.Intent
import android.content.pm.ServiceInfo
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.graphics.drawable.Icon
import android.media.AudioAttributes
import android.media.MediaMetadata
import android.media.MediaPlayer
import android.media.session.MediaSession
import android.media.session.PlaybackState
import android.os.Build
import android.os.IBinder
import androidx.core.app.ServiceCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.core.notifications.PrayerNotificationHelper
import com.example.data.verified.QuranCatalog
import com.example.ui.AudioPlayerState
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.cancel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import java.io.File

object QuranAudioPlaybackBridge {
    private val _audioState = MutableStateFlow(AudioPlayerState())
    val audioState: StateFlow<AudioPlayerState> = _audioState.asStateFlow()

    @Volatile
    var currentLanguage: AppLanguage = AppLanguage.BENGALI

    internal fun updateState(transform: (AudioPlayerState) -> AudioPlayerState) {
        _audioState.update(transform)
    }

    internal fun setState(state: AudioPlayerState) {
        _audioState.value = state
    }
}

class QuranAudioService : Service() {

    private val serviceScope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private var progressJob: Job? = null
    private var mediaPlayer: MediaPlayer? = null
    private var mediaSession: MediaSession? = null
    private var albumArtBitmap: Bitmap? = null

    override fun onCreate() {
        super.onCreate()
        ensureAudioChannel(this)
        albumArtBitmap = decodeAlbumArt()
        mediaSession = MediaSession(this, "IslamShikkhaQuranAudio").apply {
            setCallback(object : MediaSession.Callback() {
                override fun onPlay() {
                    val current = QuranAudioPlaybackBridge.audioState.value
                    if (mediaPlayer != null && !current.isPlaying && !current.isPreparing) {
                        resumeCurrent()
                    } else {
                        playSurah(current.surahNumber.coerceIn(1, 114))
                    }
                }

                override fun onPause() {
                    pauseCurrent()
                }

                override fun onSkipToPrevious() {
                    val prev = (QuranAudioPlaybackBridge.audioState.value.surahNumber - 1).coerceAtLeast(1)
                    playSurah(prev)
                }

                override fun onSkipToNext() {
                    val next = (QuranAudioPlaybackBridge.audioState.value.surahNumber + 1).coerceAtMost(114)
                    playSurah(next)
                }

                override fun onSeekTo(pos: Long) {
                    seekToMs(pos.toInt())
                }

                override fun onStop() {
                    stopPlaybackAndService()
                }
            })
            isActive = true
        }
    }

    override fun onBind(intent: Intent?): IBinder? = null

    override fun onStartCommand(intent: Intent?, flags: Int, startId: Int): Int {
        // Always satisfy startForegroundService contract synchronously first.
        promoteForeground()

        when (intent?.action) {
            ACTION_TOGGLE_SURAH -> {
                val surahNum = intent.getIntExtra(EXTRA_SURAH_NUMBER, 1).coerceIn(1, 114)
                val current = QuranAudioPlaybackBridge.audioState.value
                if (current.surahNumber == surahNum && mediaPlayer != null && !current.isPreparing) {
                    if (current.isPlaying) pauseCurrent() else resumeCurrent()
                } else {
                    playSurah(surahNum)
                }
            }
            ACTION_PLAY_PAUSE -> {
                val current = QuranAudioPlaybackBridge.audioState.value
                if (mediaPlayer != null && !current.isPreparing) {
                    if (current.isPlaying) pauseCurrent() else resumeCurrent()
                } else {
                    playSurah(current.surahNumber.coerceIn(1, 114))
                }
            }
            ACTION_PREV -> {
                val prev = (QuranAudioPlaybackBridge.audioState.value.surahNumber - 1).coerceAtLeast(1)
                playSurah(prev)
            }
            ACTION_NEXT -> {
                val next = (QuranAudioPlaybackBridge.audioState.value.surahNumber + 1).coerceAtMost(114)
                playSurah(next)
            }
            ACTION_SEEK -> {
                val fraction = intent.getFloatExtra(EXTRA_SEEK_FRACTION, 0f)
                val mp = mediaPlayer
                if (mp != null && mp.duration > 0) {
                    val target = (fraction.coerceIn(0f, 1f) * mp.duration).toInt()
                    seekToMs(target)
                } else {
                    syncNotificationState()
                }
            }
            ACTION_STOP -> {
                stopPlaybackAndService()
            }
            ACTION_REFRESH_NOTIFICATION -> {
                syncNotificationState()
            }
        }
        return START_NOT_STICKY
    }

    private fun playSurah(surahNumber: Int) {
        releaseMediaPlayer()
        QuranAudioPlaybackBridge.setState(
            AudioPlayerState(
                surahNumber = surahNumber,
                isPlaying = false,
                isPreparing = true,
                errorMessage = null,
                currentPositionMs = 0,
                durationMs = 0
            )
        )
        syncMediaSession()
        promoteForeground()

        val localDir = File(filesDir, "quran_audio")
        val localFile = File(localDir, "surah_$surahNumber.mp3")
        val dataSource = if (localFile.exists() && localFile.length() > 0L) {
            localFile.absolutePath
        } else {
            "https://cdn.islamic.network/quran/audio-surah/128/ar.alafasy/$surahNumber.mp3"
        }

        try {
            val mp = MediaPlayer().apply {
                setAudioAttributes(
                    AudioAttributes.Builder()
                        .setContentType(AudioAttributes.CONTENT_TYPE_MUSIC)
                        .setUsage(AudioAttributes.USAGE_MEDIA)
                        .build()
                )
                setDataSource(dataSource)
                setOnPreparedListener { player ->
                    player.start()
                    QuranAudioPlaybackBridge.updateState {
                        it.copy(
                            isPreparing = false,
                            isPlaying = true,
                            errorMessage = null,
                            durationMs = player.duration.coerceAtLeast(1)
                        )
                    }
                    startProgressTicker()
                    syncMediaSession()
                    promoteForeground()
                }
                setOnCompletionListener {
                    progressJob?.cancel()
                    QuranAudioPlaybackBridge.updateState {
                        it.copy(isPlaying = false, currentPositionMs = 0)
                    }
                    syncMediaSession()
                    detachForegroundWithNotification()
                }
                setOnErrorListener { _, _, _ ->
                    progressJob?.cancel()
                    QuranAudioPlaybackBridge.updateState {
                        it.copy(
                            isPreparing = false,
                            isPlaying = false,
                            errorMessage = "Audio stream unavailable offline."
                        )
                    }
                    syncMediaSession()
                    stopForegroundAndRemoveNotification()
                    stopSelf()
                    true
                }
                prepareAsync()
            }
            mediaPlayer = mp
        } catch (_: Exception) {
            QuranAudioPlaybackBridge.updateState {
                it.copy(
                    isPreparing = false,
                    isPlaying = false,
                    errorMessage = "Audio stream unavailable offline."
                )
            }
            stopForegroundAndRemoveNotification()
            stopSelf()
        }
    }

    private fun pauseCurrent() {
        mediaPlayer?.runCatching {
            if (isPlaying) pause()
        }
        progressJob?.cancel()
        QuranAudioPlaybackBridge.updateState {
            it.copy(
                isPlaying = false,
                currentPositionMs = mediaPlayer?.currentPosition ?: it.currentPositionMs
            )
        }
        syncMediaSession()
        detachForegroundWithNotification()
    }

    private fun resumeCurrent() {
        mediaPlayer?.runCatching {
            start()
        }
        QuranAudioPlaybackBridge.updateState { it.copy(isPlaying = true, errorMessage = null) }
        startProgressTicker()
        syncMediaSession()
        promoteForeground()
    }

    private fun seekToMs(targetMs: Int) {
        mediaPlayer?.let { mp ->
            val duration = mp.duration
            if (duration > 0) {
                val clamped = targetMs.coerceIn(0, duration)
                mp.seekTo(clamped)
                QuranAudioPlaybackBridge.updateState {
                    it.copy(currentPositionMs = clamped, durationMs = duration)
                }
                syncMediaSession()
                syncNotificationState()
            }
        }
    }

    private fun stopPlaybackAndService() {
        progressJob?.cancel()
        releaseMediaPlayer()
        QuranAudioPlaybackBridge.updateState {
            it.copy(isPlaying = false, isPreparing = false, currentPositionMs = 0)
        }
        syncMediaSession()
        stopForegroundAndRemoveNotification()
        stopSelf()
    }

    private fun startProgressTicker() {
        progressJob?.cancel()
        progressJob = serviceScope.launch {
            while (isActive) {
                val mp = mediaPlayer
                if (mp != null && mp.isPlaying) {
                    QuranAudioPlaybackBridge.updateState {
                        it.copy(
                            currentPositionMs = mp.currentPosition,
                            durationMs = mp.duration.coerceAtLeast(1)
                        )
                    }
                    syncMediaSession()
                }
                delay(1000L)
            }
        }
    }

    private fun syncNotificationState() {
        val state = QuranAudioPlaybackBridge.audioState.value
        if (state.isPlaying || state.isPreparing) {
            promoteForeground()
        } else if (mediaPlayer != null) {
            detachForegroundWithNotification()
        } else {
            stopForegroundAndRemoveNotification()
            stopSelf()
        }
    }

    private fun promoteForeground() {
        ensureAudioChannel(this)
        syncMediaSession()
        val notification = buildMediaNotification()
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            startForeground(
                NOTIFICATION_ID,
                notification,
                ServiceInfo.FOREGROUND_SERVICE_TYPE_MEDIA_PLAYBACK
            )
        } else {
            startForeground(NOTIFICATION_ID, notification)
        }
    }

    private fun detachForegroundWithNotification() {
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_DETACH)
        if (PrayerNotificationHelper.hasNotificationPermission(this)) {
            val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            manager.notify(NOTIFICATION_ID, buildMediaNotification())
        }
    }

    private fun stopForegroundAndRemoveNotification() {
        ServiceCompat.stopForeground(this, ServiceCompat.STOP_FOREGROUND_REMOVE)
        val manager = getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        manager.cancel(NOTIFICATION_ID)
    }

    private fun syncMediaSession() {
        val session = mediaSession ?: return
        val state = QuranAudioPlaybackBridge.audioState.value
        val lang = QuranAudioPlaybackBridge.currentLanguage
        val surah = QuranCatalog.getSurah(state.surahNumber)

        val metadata = MediaMetadata.Builder()
            .putString(MediaMetadata.METADATA_KEY_TITLE, "${surah.number}. ${surah.displayTitle(lang)}")
            .putString(MediaMetadata.METADATA_KEY_ARTIST, "${NoorStrings.audioRecitation.get(lang)} • Alafasy")
            .putString(MediaMetadata.METADATA_KEY_ALBUM, getString(R.string.app_name))
            .putLong(MediaMetadata.METADATA_KEY_DURATION, state.durationMs.toLong().coerceAtLeast(0L))
            .apply {
                albumArtBitmap?.let { putBitmap(MediaMetadata.METADATA_KEY_ALBUM_ART, it) }
            }
            .build()
        session.setMetadata(metadata)

        val pbStateCode = when {
            state.isPreparing -> PlaybackState.STATE_BUFFERING
            state.isPlaying -> PlaybackState.STATE_PLAYING
            state.errorMessage != null -> PlaybackState.STATE_ERROR
            else -> PlaybackState.STATE_PAUSED
        }
        val playbackState = PlaybackState.Builder()
            .setActions(
                PlaybackState.ACTION_PLAY_PAUSE or
                    PlaybackState.ACTION_PLAY or
                    PlaybackState.ACTION_PAUSE or
                    PlaybackState.ACTION_SKIP_TO_PREVIOUS or
                    PlaybackState.ACTION_SKIP_TO_NEXT or
                    PlaybackState.ACTION_SEEK_TO or
                    PlaybackState.ACTION_STOP
            )
            .setState(
                pbStateCode,
                state.currentPositionMs.toLong().coerceAtLeast(0L),
                if (state.isPlaying) 1.0f else 0.0f
            )
            .build()
        session.setPlaybackState(playbackState)
    }

    private fun buildMediaNotification(): Notification {
        val state = QuranAudioPlaybackBridge.audioState.value
        val lang = QuranAudioPlaybackBridge.currentLanguage
        val surah = QuranCatalog.getSurah(state.surahNumber)

        val contentIntent = PendingIntent.getActivity(
            this,
            10,
            Intent(this, MainActivity::class.java).apply {
                flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP
            },
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val prevAction = Notification.Action.Builder(
            Icon.createWithResource(this, R.drawable.ic_media_prev),
            "Previous",
            servicePendingIntent(ACTION_PREV, 11)
        ).build()

        val playPauseAction = Notification.Action.Builder(
            Icon.createWithResource(
                this,
                if (state.isPlaying || state.isPreparing) R.drawable.ic_media_pause else R.drawable.ic_media_play
            ),
            if (state.isPlaying) "Pause" else "Play",
            servicePendingIntent(ACTION_PLAY_PAUSE, 12)
        ).build()

        val nextAction = Notification.Action.Builder(
            Icon.createWithResource(this, R.drawable.ic_media_next),
            "Next",
            servicePendingIntent(ACTION_NEXT, 13)
        ).build()

        val stopPendingIntent = servicePendingIntent(ACTION_STOP, 14)
        val closeAction = Notification.Action.Builder(
            Icon.createWithResource(this, R.drawable.ic_media_close),
            "Close",
            stopPendingIntent
        ).build()

        val builder = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            Notification.Builder(this, CHANNEL_ID)
        } else {
            @Suppress("DEPRECATION")
            Notification.Builder(this)
        }

        builder
            .setSmallIcon(R.drawable.ic_notification_noor)
            .setContentTitle("${surah.number}. ${surah.displayTitle(lang)}")
            .setContentText("${NoorStrings.audioRecitation.get(lang)} • Alafasy")
            .setSubText(getString(R.string.app_name))
            .setContentIntent(contentIntent)
            .setDeleteIntent(stopPendingIntent)
            .setVisibility(Notification.VISIBILITY_PUBLIC)
            .setOnlyAlertOnce(true)
            .setOngoing(state.isPlaying || state.isPreparing)
            .addAction(prevAction)
            .addAction(playPauseAction)
            .addAction(nextAction)
            .addAction(closeAction)
            .setStyle(
                Notification.MediaStyle()
                    .setMediaSession(mediaSession?.sessionToken)
                    .setShowActionsInCompactView(0, 1, 2)
            )

        albumArtBitmap?.let { builder.setLargeIcon(it) }
        return builder.build()
    }

    private fun servicePendingIntent(action: String, requestCode: Int): PendingIntent {
        val intent = Intent(this, QuranAudioService::class.java).apply { this.action = action }
        val flags = PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            PendingIntent.getForegroundService(this, requestCode, intent, flags)
        } else {
            PendingIntent.getService(this, requestCode, intent, flags)
        }
    }

    private fun decodeAlbumArt(): Bitmap? {
        return runCatching {
            val opts = BitmapFactory.Options().apply { inSampleSize = 2 }
            BitmapFactory.decodeResource(resources, R.drawable.islam_shikkha_logo_1797499625009, opts)
        }.getOrNull()
    }

    private fun releaseMediaPlayer() {
        mediaPlayer?.runCatching {
            if (isPlaying) stop()
            release()
        }
        mediaPlayer = null
    }

    override fun onDestroy() {
        progressJob?.cancel()
        releaseMediaPlayer()
        mediaSession?.runCatching {
            isActive = false
            release()
        }
        mediaSession = null
        serviceScope.cancel()
        super.onDestroy()
    }

    companion object {
        const val CHANNEL_ID = "noor_audio_playback"
        const val NOTIFICATION_ID = 2001

        private const val ACTION_TOGGLE_SURAH = "com.islamshikkha.action.TOGGLE_SURAH"
        private const val ACTION_PLAY_PAUSE = "com.islamshikkha.action.PLAY_PAUSE"
        private const val ACTION_PREV = "com.islamshikkha.action.PREV"
        private const val ACTION_NEXT = "com.islamshikkha.action.NEXT"
        private const val ACTION_SEEK = "com.islamshikkha.action.SEEK"
        private const val ACTION_STOP = "com.islamshikkha.action.STOP"
        private const val ACTION_REFRESH_NOTIFICATION = "com.islamshikkha.action.REFRESH_NOTIFICATION"

        private const val EXTRA_SURAH_NUMBER = "extra_surah_number"
        private const val EXTRA_SEEK_FRACTION = "extra_seek_fraction"

        fun ensureAudioChannel(context: Context) {
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
                if (manager.getNotificationChannel(CHANNEL_ID) == null) {
                    val channel = NotificationChannel(
                        CHANNEL_ID,
                        "Quran Audio Player",
                        NotificationManager.IMPORTANCE_LOW
                    ).apply {
                        description = "Media controls for Surah audio recitation"
                        setShowBadge(false)
                        setSound(null, null)
                        lockscreenVisibility = Notification.VISIBILITY_PUBLIC
                    }
                    manager.createNotificationChannel(channel)
                }
            }
        }

        fun toggleSurah(context: Context, surahNumber: Int) {
            val intent = Intent(context, QuranAudioService::class.java).apply {
                action = ACTION_TOGGLE_SURAH
                putExtra(EXTRA_SURAH_NUMBER, surahNumber)
            }
            ContextCompat.startForegroundService(context, intent)
        }

        fun seek(context: Context, fraction: Float) {
            val current = QuranAudioPlaybackBridge.audioState.value
            if (!current.isPlaying && current.durationMs <= 0) return
            val intent = Intent(context, QuranAudioService::class.java).apply {
                action = ACTION_SEEK
                putExtra(EXTRA_SEEK_FRACTION, fraction)
            }
            ContextCompat.startForegroundService(context, intent)
        }

        fun refreshNotification(context: Context) {
            val current = QuranAudioPlaybackBridge.audioState.value
            if (!current.isPlaying && !current.isPreparing && current.durationMs <= 0) return
            val intent = Intent(context, QuranAudioService::class.java).apply {
                action = ACTION_REFRESH_NOTIFICATION
            }
            ContextCompat.startForegroundService(context, intent)
        }
    }
}
