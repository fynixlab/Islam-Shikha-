package com.example.ui.components

import android.content.Context
import android.speech.tts.TextToSpeech
import android.speech.tts.UtteranceProgressListener
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Pause
import androidx.compose.material.icons.filled.PlayArrow
import androidx.compose.material.icons.filled.Repeat
import androidx.compose.material.icons.filled.RepeatOne
import androidx.compose.material.icons.filled.Replay
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.ui.theme.LocalNoorPalette
import java.util.Locale

/**
 * Clause-based Arabic TextToSpeech audio controller providing genuine Play, Pause, Replay,
 * Progress tracking, Repeat mode, and honest unavailable-voice reporting (never fake audio).
 */
class PrayerTtsController(context: Context) {
    var activeDuaId by mutableStateOf<String?>(null)
        private set
    var isPlaying by mutableStateOf(false)
        private set
    var isPaused by mutableStateOf(false)
        private set
    var repeatEnabled by mutableStateOf(false)
    var progressFraction by mutableFloatStateOf(0f)
        private set
    var unavailableMessage by mutableStateOf<String?>(null)
        private set

    private var ttsReady by mutableStateOf(false)
    private var currentClauses: List<String> = emptyList()
    private var currentClauseIdx by mutableIntStateOf(0)
    private var currentText: String = ""
    private var tts: TextToSpeech? = null

    init {
        tts = TextToSpeech(context.applicationContext) { status ->
            if (status == TextToSpeech.SUCCESS) {
                val res = tts?.setLanguage(Locale("ar"))
                ttsReady = res != TextToSpeech.LANG_MISSING_DATA && res != TextToSpeech.LANG_NOT_SUPPORTED
                tts?.setSpeechRate(0.88f)
                tts?.setOnUtteranceProgressListener(object : UtteranceProgressListener() {
                    override fun onStart(utteranceId: String?) {
                        if (currentClauses.isNotEmpty()) {
                            progressFraction = ((currentClauseIdx + 0.5f) / currentClauses.size).coerceIn(0f, 1f)
                        }
                    }

                    override fun onDone(utteranceId: String?) {
                        if (!isPlaying || isPaused) return
                        val next = currentClauseIdx + 1
                        if (next < currentClauses.size) {
                            currentClauseIdx = next
                            speakCurrentClause()
                        } else if (repeatEnabled && activeDuaId != null) {
                            currentClauseIdx = 0
                            progressFraction = 0f
                            speakCurrentClause()
                        } else {
                            isPlaying = false
                            isPaused = false
                            progressFraction = 1f
                        }
                    }

                    @Deprecated("Deprecated in Java")
                    override fun onError(utteranceId: String?) {
                        isPlaying = false
                        isPaused = false
                    }
                })
            }
        }
    }

    private fun splitClauses(arabic: String): List<String> {
        return arabic.split("،", "۝", ".")
            .map { it.trim() }
            .filter { it.isNotEmpty() }
            .ifEmpty { listOf(arabic) }
    }

    private fun speakCurrentClause() {
        val clause = currentClauses.getOrNull(currentClauseIdx) ?: return
        val id = activeDuaId ?: "dua"
        tts?.speak(clause, TextToSpeech.QUEUE_FLUSH, null, "${id}_$currentClauseIdx")
    }

    fun playOrTogglePause(duaId: String, arabicText: String, lang: AppLanguage) {
        if (!ttsReady) {
            val check = tts?.setLanguage(Locale("ar"))
            ttsReady = check != TextToSpeech.LANG_MISSING_DATA && check != TextToSpeech.LANG_NOT_SUPPORTED
        }
        if (!ttsReady) {
            unavailableMessage = when (lang) {
                AppLanguage.BENGALI -> "এই ডিভাইসে আরবি TTS ভয়েস ইনস্টল করা নেই; উপরে আরবি ও বাংলা উচ্চারণ দেওয়া আছে।"
                AppLanguage.ENGLISH -> "Arabic TTS voice is not installed on this device; please follow the Arabic & transliteration."
                AppLanguage.ARABIC -> "حزمة الصوت العربية غير متوفرة على هذا الجهاز."
                else -> "Arabic TTS voice is not installed on this device; please follow the Arabic & transliteration."
            }
            return
        }
        unavailableMessage = null

        if (activeDuaId == duaId) {
            if (isPlaying) {
                isPaused = true
                isPlaying = false
                tts?.stop()
                return
            } else if (isPaused) {
                isPaused = false
                isPlaying = true
                speakCurrentClause()
                return
            }
        }

        tts?.stop()
        activeDuaId = duaId
        currentText = arabicText
        currentClauses = splitClauses(arabicText)
        currentClauseIdx = 0
        progressFraction = 0f
        isPaused = false
        isPlaying = true
        speakCurrentClause()
    }

    fun replay(duaId: String, arabicText: String, lang: AppLanguage) {
        activeDuaId = null
        isPaused = false
        isPlaying = false
        playOrTogglePause(duaId, arabicText, lang)
    }

    fun toggleRepeat() {
        repeatEnabled = !repeatEnabled
    }

    fun shutdown() {
        tts?.stop()
        tts?.shutdown()
        tts = null
    }
}

@Composable
fun PrayerDuaAudioBar(
    duaId: String,
    arabicText: String,
    lang: AppLanguage,
    controller: PrayerTtsController
) {
    val palette = LocalNoorPalette.current
    val isThisActive = controller.activeDuaId == duaId
    val isThisPlaying = isThisActive && controller.isPlaying
    val isThisPaused = isThisActive && controller.isPaused
    val progress = if (isThisActive) controller.progressFraction else 0f

    Surface(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(14.dp),
        color = Color(0xFF133A31),
        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.45f))
    ) {
        Column(modifier = Modifier.padding(horizontal = 10.dp, vertical = 8.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    IconButton(
                        onClick = { controller.playOrTogglePause(duaId, arabicText, lang) },
                        modifier = Modifier.testTag("audio_play_pause_$duaId")
                    ) {
                        Icon(
                            imageVector = if (isThisPlaying) Icons.Default.Pause else Icons.Default.PlayArrow,
                            contentDescription = if (isThisPlaying) "Pause" else "Play",
                            tint = Color(0xFFEBD08C),
                            modifier = Modifier.size(24.dp)
                        )
                    }
                    IconButton(
                        onClick = { controller.replay(duaId, arabicText, lang) },
                        modifier = Modifier.testTag("audio_replay_$duaId")
                    ) {
                        Icon(
                            imageVector = Icons.Default.Replay,
                            contentDescription = "Replay",
                            tint = Color(0xFFDCE8DF),
                            modifier = Modifier.size(20.dp)
                        )
                    }
                    Spacer(modifier = Modifier.width(4.dp))
                    Text(
                        text = when {
                            isThisPlaying -> when (lang) {
                                AppLanguage.BENGALI -> "অডিও চলছে..."
                                AppLanguage.ENGLISH -> "Playing..."
                                AppLanguage.ARABIC -> "جاري التشغيل..."
                                else -> "Playing..."
                            }
                            isThisPaused -> when (lang) {
                                AppLanguage.BENGALI -> "বিরতি"
                                AppLanguage.ENGLISH -> "Paused"
                                AppLanguage.ARABIC -> "متوقف مؤقتاً"
                                else -> "Paused"
                            }
                            else -> when (lang) {
                                AppLanguage.BENGALI -> "অডিও শুনুন"
                                AppLanguage.ENGLISH -> "Listen Audio"
                                AppLanguage.ARABIC -> "استمع"
                                else -> "Listen Audio"
                            }
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = Color(0xFFEBD08C),
                        fontWeight = FontWeight.SemiBold
                    )
                }

                IconButton(
                    onClick = { controller.toggleRepeat() },
                    modifier = Modifier.testTag("audio_repeat_$duaId")
                ) {
                    Icon(
                        imageVector = if (controller.repeatEnabled) Icons.Default.RepeatOne else Icons.Default.Repeat,
                        contentDescription = "Repeat Audio",
                        tint = if (controller.repeatEnabled) Color(0xFFEBD08C) else Color(0xFF9BB4A9),
                        modifier = Modifier.size(20.dp)
                    )
                }
            }

            LinearProgressIndicator(
                progress = { progress },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(4.dp)
                    .clip(RoundedCornerShape(4.dp)),
                color = Color(0xFFEBD08C),
                trackColor = Color(0xFF245C4E)
            )

            if (controller.unavailableMessage != null && isThisActive.not()) {
                Spacer(modifier = Modifier.height(6.dp))
                Text(
                    text = controller.unavailableMessage!!,
                    style = MaterialTheme.typography.labelSmall,
                    color = Color(0xFFFFD59E)
                )
            }
        }
    }
}
