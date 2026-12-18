package com.example.core.notifications

import android.content.BroadcastReceiver
import android.content.Context
import android.content.Intent
import com.example.data.preferences.UserPreferencesRepository
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.launch

class SmartReminderReceiver : BroadcastReceiver() {
    override fun onReceive(context: Context, intent: Intent) {
        val title = intent.getStringExtra(NotificationScheduler.EXTRA_TITLE) ?: return
        val message = intent.getStringExtra(NotificationScheduler.EXTRA_MESSAGE) ?: ""
        val channelId = intent.getStringExtra(NotificationScheduler.EXTRA_CHANNEL_ID)
            ?: PrayerNotificationHelper.CHANNEL_ID
        val notifId = intent.getIntExtra(NotificationScheduler.EXTRA_NOTIF_ID, 2001)

        PrayerNotificationHelper.showPrayerNotification(
            context = context,
            title = title,
            message = message,
            id = notifId,
            channelId = channelId
        )

        val pendingResult = goAsync()
        CoroutineScope(Dispatchers.IO).launch {
            try {
                val settings = UserPreferencesRepository(context).settingsFlow.first()
                NotificationScheduler.rescheduleAll(context, settings)
            } finally {
                pendingResult.finish()
            }
        }
    }
}
