package com.example.core.notifications

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.content.pm.PackageManager
import android.os.Build
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import androidx.core.content.ContextCompat
import com.example.MainActivity
import com.example.R

object PrayerNotificationHelper {
    const val CHANNEL_ID = "noor_prayer_alerts"
    const val CHANNEL_QURAN = "noor_quran_reminders"
    const val CHANNEL_DHIKR = "noor_dhikr_reminders"
    const val CHANNEL_JUMMAH = "noor_jummah_reminders"
    const val CHANNEL_ISLAMIC_DATE = "noor_islamic_dates"
    const val CHANNEL_CUSTOM = "noor_custom_reminders"
    const val CHANNEL_BROADCAST = "noor_admin_broadcasts"

    fun ensureChannel(context: Context) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
            val channels = listOf(
                NotificationChannel(
                    CHANNEL_ID,
                    "Prayer, Sunrise/Sunset & Sehri Alerts",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Automatic alerts for Fajr, Dhuhr, Asr, Maghrib/Iftar, Isha, Sehri, Sunrise & Sunset."
                },
                NotificationChannel(
                    CHANNEL_QURAN,
                    "Quran Reading Reminders",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Daily scheduled Quran reading and recitation reminders."
                },
                NotificationChannel(
                    CHANNEL_DHIKR,
                    "Dhikr & Dua Reminders",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Morning, evening, or scheduled Dhikr reminders."
                },
                NotificationChannel(
                    CHANNEL_JUMMAH,
                    "Jummah (Friday) Reminders",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Friday Jummah preparation, Surah Al-Kahf, and Durood reminders."
                },
                NotificationChannel(
                    CHANNEL_ISLAMIC_DATE,
                    "Islamic Hijri Date Reminders",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "Astronomical Hijri date and notable Islamic day informational reminders."
                },
                NotificationChannel(
                    CHANNEL_CUSTOM,
                    "Custom Worship Reminders",
                    NotificationManager.IMPORTANCE_DEFAULT
                ).apply {
                    description = "User-defined daily worship and study reminders."
                },
                NotificationChannel(
                    CHANNEL_BROADCAST,
                    "Community & Ramadan Announcements",
                    NotificationManager.IMPORTANCE_HIGH
                ).apply {
                    description = "Important Islamic calendar, Ramadan, Eid, and app announcements."
                }
            )
            channels.forEach { manager.createNotificationChannel(it) }
        }
    }

    fun hasNotificationPermission(context: Context): Boolean {
        return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            ContextCompat.checkSelfPermission(
                context,
                Manifest.permission.POST_NOTIFICATIONS
            ) == PackageManager.PERMISSION_GRANTED
        } else {
            true
        }
    }

    fun showPrayerNotification(
        context: Context,
        title: String,
        message: String,
        id: Int = 1001,
        channelId: String = CHANNEL_ID
    ) {
        ensureChannel(context)
        if (!hasNotificationPermission(context)) return

        val intent = Intent(context, MainActivity::class.java).apply {
            flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP
        }
        val pendingIntent = PendingIntent.getActivity(
            context,
            id,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )

        val priority = if (channelId == CHANNEL_ID || channelId == CHANNEL_JUMMAH) {
            NotificationCompat.PRIORITY_HIGH
        } else {
            NotificationCompat.PRIORITY_DEFAULT
        }

        val notification = NotificationCompat.Builder(context, channelId)
            .setSmallIcon(R.drawable.ic_notification_noor)
            .setContentTitle(title)
            .setContentText(message)
            .setStyle(NotificationCompat.BigTextStyle().bigText(message))
            .setPriority(priority)
            .setAutoCancel(true)
            .setContentIntent(pendingIntent)
            .build()

        try {
            NotificationManagerCompat.from(context).notify(id, notification)
        } catch (_: SecurityException) {
            // Permission revoked mid-flight
        }
    }

    fun showBroadcastNotification(
        context: Context,
        notifId: String,
        title: String,
        body: String
    ) {
        val stableIntId = 80000 + (notifId.hashCode() and 0x7FFF)
        showPrayerNotification(
            context = context,
            title = title,
            message = body,
            id = stableIntId,
            channelId = CHANNEL_BROADCAST
        )
    }
}
