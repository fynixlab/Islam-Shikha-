package com.example.core.notifications

import android.app.AlarmManager
import android.app.PendingIntent
import android.content.Context
import android.content.Intent
import android.os.Build
import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.data.model.CityLocation
import com.example.data.preferences.UserSettings
import com.example.data.verified.LocationCatalog
import java.util.Calendar
import java.util.TimeZone

object NotificationScheduler {

    const val EXTRA_REMINDER_KEY = "extra_reminder_key"
    const val EXTRA_TITLE = "extra_title"
    const val EXTRA_MESSAGE = "extra_message"
    const val EXTRA_CHANNEL_ID = "extra_channel_id"
    const val EXTRA_NOTIF_ID = "extra_notif_id"

    private const val REQ_SEHRI = 2101
    private const val REQ_FAJR = 2102
    private const val REQ_DHUHR = 2103
    private const val REQ_ASR = 2104
    private const val REQ_MAGHRIB = 2105
    private const val REQ_ISHA = 2106
    private const val REQ_SUNRISE = 2107
    private const val REQ_SUNSET = 2108
    private const val REQ_QURAN = 2201
    private const val REQ_DHIKR = 2202
    private const val REQ_JUMMAH = 2203
    private const val REQ_ISLAMIC_DATE = 2204
    private const val REQ_CUSTOM = 2205

    fun rescheduleAll(context: Context, settings: UserSettings) {
        PrayerNotificationHelper.ensureChannel(context)
        val alarmManager = context.getSystemService(Context.ALARM_SERVICE) as? AlarmManager ?: return
        val baseCity = LocationCatalog.findById(settings.cityId)
        val city = if (settings.gpsLat != null && settings.gpsLon != null) {
            val tzHours = TimeZone.getDefault().getOffset(System.currentTimeMillis()) / 3_600_000.0
            CityLocation(
                id = baseCity.id,
                nameEn = settings.gpsPlaceName?.takeIf { it.isNotBlank() } ?: baseCity.nameEn,
                nameBn = settings.gpsPlaceName?.takeIf { it.isNotBlank() } ?: baseCity.nameBn,
                nameAr = settings.gpsPlaceName?.takeIf { it.isNotBlank() } ?: baseCity.nameAr,
                countryEn = settings.gpsCountryName?.takeIf { it.isNotBlank() } ?: baseCity.countryEn,
                countryBn = settings.gpsCountryName?.takeIf { it.isNotBlank() } ?: baseCity.countryBn,
                countryAr = settings.gpsCountryName?.takeIf { it.isNotBlank() } ?: baseCity.countryAr,
                latitude = settings.gpsLat,
                longitude = settings.gpsLon,
                timeZoneOffsetHours = tzHours,
                isBangladesh = baseCity.isBangladesh
            )
        } else {
            baseCity
        }

        val nowCal = Calendar.getInstance()
        val tomorrowCal = (nowCal.clone() as Calendar).apply { add(Calendar.DAY_OF_YEAR, 1) }

        val todayTimes = PrayerTimeCalculator.calculateToday(
            location = city,
            method = settings.calculationMethod,
            asrMethod = settings.asrMethod,
            adjustments = settings.prayerAdjustments(),
            calendar = nowCal
        )
        val tomorrowTimes = PrayerTimeCalculator.calculateToday(
            location = city,
            method = settings.calculationMethod,
            asrMethod = settings.asrMethod,
            adjustments = settings.prayerAdjustments(),
            calendar = tomorrowCal
        )
        val lang = settings.language
        val cityLabel = city.shortName(lang)
        val use24h = settings.use24HourFormat

        fun fmt(minutes: Int) = PrayerTimeCalculator.formatMinutes(minutes, use24h)

        // Sehri end alert
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifySehri,
            requestCode = REQ_SEHRI,
            todayMinute = todayTimes.sehriEndMinutes,
            tomorrowMinute = tomorrowTimes.sehriEndMinutes,
            nowCal = nowCal,
            key = "sehri"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "সেহরির শেষ সময় — $cityLabel" to
                    "সেহরির শেষ সময় ($timeStr)। ফজরের ওয়াক্ত শুরুর আগেই সেহরি সম্পন্ন করুন।"
                AppLanguage.ARABIC -> "نهاية السحور — $cityLabel" to
                    "ينتهي وقت السحور الساعة $timeStr. أكمل سحورك قبل أذان الفجر."
                else -> "Sehri Ends — $cityLabel" to
                    "Sehri time ends at $timeStr. Complete your Sehri before Fajr begins."
            }
        }

        // Fajr waqt alert (includes local sunrise time)
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifyFajr,
            requestCode = REQ_FAJR,
            todayMinute = todayTimes.fajrMinutes,
            tomorrowMinute = tomorrowTimes.fajrMinutes,
            nowCal = nowCal,
            key = "fajr"
        ) { targetMin, isTomorrow ->
            val timeStr = fmt(targetMin)
            val sunriseStr = fmt(if (isTomorrow) tomorrowTimes.sunriseMinutes else todayTimes.sunriseMinutes)
            when (lang) {
                AppLanguage.BENGALI -> "ফজরের ওয়াক্ত শুরু — $cityLabel" to
                    "ফজরের ওয়াক্ত শুরু হয়ে গেছে ($timeStr), নামাজের জন্য প্রস্তুতি নিন। সূর্যোদয়: $sunriseStr।"
                AppLanguage.ARABIC -> "وقت صلاة الفجر — $cityLabel" to
                    "دخل وقت صلاة الفجر ($timeStr)، استعد للصلاة. الشروق: $sunriseStr."
                else -> "Fajr Prayer Time — $cityLabel" to
                    "Fajr prayer time has begun ($timeStr). Prepare for prayer. Sunrise: $sunriseStr."
            }
        }

        // Sunrise alert (optional, location-based)
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifySunrise,
            requestCode = REQ_SUNRISE,
            todayMinute = todayTimes.sunriseMinutes,
            tomorrowMinute = tomorrowTimes.sunriseMinutes,
            nowCal = nowCal,
            key = "sunrise"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "সূর্যোদয়ের সময় — $cityLabel" to
                    "আপনার অবস্থান ($cityLabel) অনুযায়ী সূর্যোদয় হয়েছে ($timeStr)। ফজরের ওয়াক্ত শেষ হয়েছে।"
                AppLanguage.ARABIC -> "وقت الشروق — $cityLabel" to
                    "أشرقت الشمس في $cityLabel الساعة $timeStr وانتهى وقت الفجر."
                else -> "Sunrise Time — $cityLabel" to
                    "Sunrise in $cityLabel is at $timeStr. Fajr time has ended."
            }
        }

        // Dhuhr waqt alert
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifyDhuhr,
            requestCode = REQ_DHUHR,
            todayMinute = todayTimes.dhuhrMinutes,
            tomorrowMinute = tomorrowTimes.dhuhrMinutes,
            nowCal = nowCal,
            key = "dhuhr"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "যোহরের ওয়াক্ত শুরু — $cityLabel" to
                    "যোহরের ওয়াক্ত শুরু হয়ে গেছে ($timeStr), নামাজের জন্য প্রস্তুতি নিন।"
                AppLanguage.ARABIC -> "وقت صلاة الظهر — $cityLabel" to
                    "دخل وقت صلاة الظهر ($timeStr)، استعد للصلاة."
                else -> "Dhuhr Prayer Time — $cityLabel" to
                    "Dhuhr prayer time has begun ($timeStr). Prepare for prayer."
            }
        }

        // Asr waqt alert (includes local sunset time)
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifyAsr,
            requestCode = REQ_ASR,
            todayMinute = todayTimes.asrMinutes,
            tomorrowMinute = tomorrowTimes.asrMinutes,
            nowCal = nowCal,
            key = "asr"
        ) { targetMin, isTomorrow ->
            val timeStr = fmt(targetMin)
            val sunsetStr = fmt(if (isTomorrow) tomorrowTimes.sunsetMinutes else todayTimes.sunsetMinutes)
            when (lang) {
                AppLanguage.BENGALI -> "আসরের ওয়াক্ত শুরু — $cityLabel" to
                    "আসরের ওয়াক্ত শুরু হয়ে গেছে ($timeStr), নামাজের জন্য প্রস্তুতি নিন। সূর্যাস্ত: $sunsetStr।"
                AppLanguage.ARABIC -> "وقت صلاة العصر — $cityLabel" to
                    "دخل وقت صلاة العصر ($timeStr)، استعد للصلاة. الغروب: $sunsetStr."
                else -> "Asr Prayer Time — $cityLabel" to
                    "Asr prayer time has begun ($timeStr). Prepare for prayer. Sunset: $sunsetStr."
            }
        }

        // Sunset alert (optional, location-based)
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifySunset,
            requestCode = REQ_SUNSET,
            todayMinute = todayTimes.sunsetMinutes,
            tomorrowMinute = tomorrowTimes.sunsetMinutes,
            nowCal = nowCal,
            key = "sunset"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "সূর্যাস্তের সময় — $cityLabel" to
                    "আপনার অবস্থান ($cityLabel) অনুযায়ী সূর্যাস্ত হয়েছে ($timeStr)। মাগরিবের ওয়াক্ত আসন্ন।"
                AppLanguage.ARABIC -> "وقت الغروب — $cityLabel" to
                    "غربت الشمس في $cityLabel الساعة $timeStr واقترب وقت المغرب."
                else -> "Sunset Time — $cityLabel" to
                    "Sunset in $cityLabel is at $timeStr. Maghrib prayer time begins shortly."
            }
        }

        // Maghrib & Iftar waqt alert
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifyMaghrib,
            requestCode = REQ_MAGHRIB,
            todayMinute = todayTimes.maghribMinutes,
            tomorrowMinute = tomorrowTimes.maghribMinutes,
            nowCal = nowCal,
            key = "maghrib"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "মাগরিব ও ইফতারের ওয়াক্ত — $cityLabel" to
                    "মাগরিবের ওয়াক্ত শুরু হয়ে গেছে ($timeStr), নামাজ ও ইফতারের জন্য প্রস্তুতি নিন।"
                AppLanguage.ARABIC -> "وقت صلاة المغرب والإفطار — $cityLabel" to
                    "دخل وقت صلاة المغرب ($timeStr)، استعد للصلاة والإفطار."
                else -> "Maghrib & Iftar Time — $cityLabel" to
                    "Maghrib prayer & Iftar time has begun ($timeStr). Prepare for prayer."
            }
        }

        // Isha waqt alert
        schedulePrayerWaqt(
            context = context,
            alarmManager = alarmManager,
            enabled = settings.notifyIsha,
            requestCode = REQ_ISHA,
            todayMinute = todayTimes.ishaMinutes,
            tomorrowMinute = tomorrowTimes.ishaMinutes,
            nowCal = nowCal,
            key = "isha"
        ) { targetMin, _ ->
            val timeStr = fmt(targetMin)
            when (lang) {
                AppLanguage.BENGALI -> "ইশার ওয়াক্ত শুরু — $cityLabel" to
                    "ইশার ওয়াক্ত শুরু হয়ে গেছে ($timeStr), নামাজের জন্য প্রস্তুতি নিন।"
                AppLanguage.ARABIC -> "وقت صلاة العشاء — $cityLabel" to
                    "دخل وقت صلاة العشاء ($timeStr)، استعد للصلاة."
                else -> "Isha Prayer Time — $cityLabel" to
                    "Isha prayer time has begun ($timeStr). Prepare for prayer."
            }
        }

        // Quran Reading Reminder
        scheduleOrCancelDailyHourMin(
            context, alarmManager, settings.notifyQuranReminder, REQ_QURAN,
            hour = settings.quranReminderHour, minute = settings.quranReminderMinute,
            key = "quran",
            channelId = PrayerNotificationHelper.CHANNEL_QURAN,
            title = if (lang == AppLanguage.BENGALI) "দৈনিক কুরআন তিলাওয়াত রিমাইন্ডার" else "Daily Quran Reading Reminder",
            message = if (lang == AppLanguage.BENGALI) "আজকের লক্ষ্য: ${settings.quranDailyPageGoal} পৃষ্ঠা তিলাওয়াত।" else "Daily goal: ${settings.quranDailyPageGoal} pages of Al-Quran."
        )

        // Dhikr Reminder
        scheduleOrCancelDailyHourMin(
            context, alarmManager, settings.notifyDhikrReminder, REQ_DHIKR,
            hour = settings.dhikrReminderHour, minute = settings.dhikrReminderMinute,
            key = "dhikr",
            channelId = PrayerNotificationHelper.CHANNEL_DHIKR,
            title = if (lang == AppLanguage.BENGALI) "সকাল-সন্ধ্যা যিকির ও তাসবিহ" else "Daily Dhikr & Tasbih Reminder",
            message = if (lang == AppLanguage.BENGALI) "আল্লাহর স্মরণে কিছু সময় যিকির ও ইস্তিগফার করুন।" else "Take a peaceful moment for Dhikr and Istighfar."
        )

        // Jummah (Friday) Weekly Reminder
        if (settings.notifyJummahReminder) {
            val cal = nextWeeklyOccurrence(Calendar.FRIDAY, settings.jummahReminderHour, settings.jummahReminderMinute)
            scheduleAlarmAt(
                context, alarmManager, REQ_JUMMAH, cal.timeInMillis,
                key = "jummah",
                channelId = PrayerNotificationHelper.CHANNEL_JUMMAH,
                title = if (lang == AppLanguage.BENGALI) "পবিত্র জুমার দিন — প্রস্তুতি ও সূরা কাহফ" else "Jummah Mubarak — Surah Al-Kahf & Durood",
                message = if (lang == AppLanguage.BENGALI) "জুমার প্রস্তুতি, গোসল, সূরা আল-কাহফ পাঠ ও বেশি বেশি দরুদ পড়ুন।"
                else "Prepare early for Jummah, recite Surah Al-Kahf, and send abundant Durood."
            )
        } else {
            cancelAlarm(context, alarmManager, REQ_JUMMAH)
        }

        // Islamic Hijri Date informational reminder (astronomical estimate)
        if (settings.notifyIslamicDates) {
            val cal = nextDailyOccurrence(6, 30)
            val hijri = HijriCalendarHelper.todayHijri(cal)
            scheduleAlarmAt(
                context, alarmManager, REQ_ISLAMIC_DATE, cal.timeInMillis,
                key = "islamic_dates",
                channelId = PrayerNotificationHelper.CHANNEL_ISLAMIC_DATE,
                title = if (lang == AppLanguage.BENGALI) "আজকের হিজরি তারিখ (আনুমানিক)" else "Islamic Hijri Date (Estimated)",
                message = if (lang == AppLanguage.BENGALI) "${hijri.formatted(lang)} • চাঁদ দেখার ওপর নির্ভরশীল"
                else "${hijri.formatted(lang)} • Astronomical estimate pending local sighting"
            )
        } else {
            cancelAlarm(context, alarmManager, REQ_ISLAMIC_DATE)
        }

        // Custom User Reminder
        val customTitle = settings.customReminderTitle.ifBlank {
            if (lang == AppLanguage.BENGALI) "ব্যক্তিগত ইবাদত রিমাইন্ডার" else "Personal Worship Reminder"
        }
        scheduleOrCancelDailyHourMin(
            context, alarmManager, settings.customReminderEnabled, REQ_CUSTOM,
            hour = settings.customReminderHour, minute = settings.customReminderMinute,
            key = "custom",
            channelId = PrayerNotificationHelper.CHANNEL_CUSTOM,
            title = customTitle,
            message = if (lang == AppLanguage.BENGALI) "আপনার নির্ধারিত ইবাদত বা অধ্যয়নের সময় হয়েছে।"
            else "Time for your scheduled worship or study reminder."
        )
    }

    private inline fun schedulePrayerWaqt(
        context: Context,
        alarmManager: AlarmManager,
        enabled: Boolean,
        requestCode: Int,
        todayMinute: Int,
        tomorrowMinute: Int,
        nowCal: Calendar,
        key: String,
        buildText: (targetMinute: Int, isTomorrow: Boolean) -> Pair<String, String>
    ) {
        if (!enabled) {
            cancelAlarm(context, alarmManager, requestCode)
            return
        }
        val todayTarget = (nowCal.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, (todayMinute / 60).coerceIn(0, 23))
            set(Calendar.MINUTE, (todayMinute % 60).coerceIn(0, 59))
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        val isTomorrow = todayTarget.timeInMillis <= nowCal.timeInMillis + 5000L
        val chosenMinute = if (isTomorrow) tomorrowMinute else todayMinute
        val targetCal = if (isTomorrow) {
            (nowCal.clone() as Calendar).apply {
                add(Calendar.DAY_OF_YEAR, 1)
                set(Calendar.HOUR_OF_DAY, (chosenMinute / 60).coerceIn(0, 23))
                set(Calendar.MINUTE, (chosenMinute % 60).coerceIn(0, 59))
                set(Calendar.SECOND, 0)
                set(Calendar.MILLISECOND, 0)
            }
        } else {
            todayTarget
        }
        val (title, message) = buildText(chosenMinute, isTomorrow)
        scheduleAlarmAt(
            context = context,
            alarmManager = alarmManager,
            requestCode = requestCode,
            triggerAtMillis = targetCal.timeInMillis,
            key = key,
            channelId = PrayerNotificationHelper.CHANNEL_ID,
            title = title,
            message = message
        )
    }

    private fun scheduleOrCancelDailyHourMin(
        context: Context,
        alarmManager: AlarmManager,
        enabled: Boolean,
        requestCode: Int,
        hour: Int,
        minute: Int,
        key: String,
        channelId: String,
        title: String,
        message: String
    ) {
        if (!enabled) {
            cancelAlarm(context, alarmManager, requestCode)
            return
        }
        val cal = nextDailyOccurrence(hour, minute)
        scheduleAlarmAt(context, alarmManager, requestCode, cal.timeInMillis, key, channelId, title, message)
    }

    private fun nextDailyOccurrence(hour: Int, minute: Int): Calendar {
        val now = Calendar.getInstance()
        val target = (now.clone() as Calendar).apply {
            set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
            set(Calendar.MINUTE, minute.coerceIn(0, 59))
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (target.timeInMillis <= now.timeInMillis + 5000L) {
            target.add(Calendar.DAY_OF_YEAR, 1)
        }
        return target
    }

    private fun nextWeeklyOccurrence(dayOfWeek: Int, hour: Int, minute: Int): Calendar {
        val now = Calendar.getInstance()
        val target = (now.clone() as Calendar).apply {
            set(Calendar.DAY_OF_WEEK, dayOfWeek)
            set(Calendar.HOUR_OF_DAY, hour.coerceIn(0, 23))
            set(Calendar.MINUTE, minute.coerceIn(0, 59))
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
        if (target.timeInMillis <= now.timeInMillis + 5000L) {
            target.add(Calendar.WEEK_OF_YEAR, 1)
        }
        return target
    }

    private fun scheduleAlarmAt(
        context: Context,
        alarmManager: AlarmManager,
        requestCode: Int,
        triggerAtMillis: Long,
        key: String,
        channelId: String,
        title: String,
        message: String
    ) {
        val intent = Intent(context, SmartReminderReceiver::class.java).apply {
            putExtra(EXTRA_REMINDER_KEY, key)
            putExtra(EXTRA_TITLE, title)
            putExtra(EXTRA_MESSAGE, message)
            putExtra(EXTRA_CHANNEL_ID, channelId)
            putExtra(EXTRA_NOTIF_ID, requestCode)
        }
        val pi = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )
        runCatching {
            val canExact = Build.VERSION.SDK_INT < Build.VERSION_CODES.S || alarmManager.canScheduleExactAlarms()
            if (canExact) {
                alarmManager.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            } else {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            }
        }.onFailure {
            runCatching {
                alarmManager.setAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAtMillis, pi)
            }
        }
    }

    private fun cancelAlarm(context: Context, alarmManager: AlarmManager, requestCode: Int) {
        val intent = Intent(context, SmartReminderReceiver::class.java)
        val pi = PendingIntent.getBroadcast(
            context,
            requestCode,
            intent,
            PendingIntent.FLAG_NO_CREATE or PendingIntent.FLAG_IMMUTABLE
        )
        if (pi != null) {
            alarmManager.cancel(pi)
            pi.cancel()
        }
    }
}
