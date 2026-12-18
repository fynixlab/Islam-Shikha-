package com.example.core.astro

import com.example.core.i18n.AppLanguage
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.model.CityLocation
import com.example.data.model.IslamicEvent
import com.example.data.model.RamadanDaySchedule
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale
import kotlin.math.floor

data class HijriDate(
    val day: Int,
    val month: Int, // 1..12
    val year: Int
) {
    fun monthName(lang: AppLanguage): String {
        val idx = (month - 1).coerceIn(0, 11)
        return when (lang) {
            AppLanguage.BENGALI -> MONTHS_BN[idx]
            AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> MONTHS_AR[idx]
            AppLanguage.TURKISH -> MONTHS_TR[idx]
            else -> MONTHS_EN[idx]
        }
    }

    fun formatted(lang: AppLanguage): String = when (lang) {
        AppLanguage.BENGALI -> "$day ${monthName(lang)}, $year হিজরি"
        AppLanguage.ARABIC -> "$day ${monthName(lang)} $year هـ"
        AppLanguage.URDU -> "$day ${monthName(lang)} $year ہجری"
        AppLanguage.PERSIAN -> "$day ${monthName(lang)} $year هجری قمری"
        AppLanguage.TURKISH -> "$day ${monthName(lang)} $year H"
        else -> "$day ${monthName(lang)} $year AH"
    }

    companion object {
        private val MONTHS_EN = listOf(
            "Muharram", "Safar", "Rabi' al-Awwal", "Rabi' al-Thani",
            "Jumada al-Ula", "Jumada al-Thani", "Rajab", "Sha'ban",
            "Ramadan", "Shawwal", "Dhu al-Qi'dah", "Dhu al-Hijjah"
        )
        private val MONTHS_TR = listOf(
            "Muharrem", "Safer", "Rebiülevvel", "Rebiülahir",
            "Cemaziyelevvel", "Cemaziyelahir", "Recep", "Şaban",
            "Ramazan", "Şevval", "Zilkade", "Zilhicce"
        )
        private val MONTHS_BN = listOf(
            "মুহাররম", "সফর", "রবিউল আউয়াল", "রবিউস সানি",
            "জমাদিউল আউয়াল", "জমাদিউস সানি", "রজব", "শাবান",
            "রমজান", "শাওয়াল", "জিলকদ", "জিলহজ"
        )
        private val MONTHS_AR = listOf(
            "محرم", "صفر", "ربيع الأول", "ربيع الآخر",
            "جمادى الأولى", "جمادى الآخرة", "رجب", "شعبان",
            "رمضان", "شوال", "ذو القعدة", "ذو الحجة"
        )
    }
}

object HijriCalendarHelper {

    fun gregorianToHijri(
        year: Int,
        month: Int, // 1..12
        day: Int,
        dayAdjustment: Int = 0
    ): HijriDate {
        val jd = gregorianToJulianDay(year, month, day) + dayAdjustment
        val l = jd - 1948440 + 10632
        val n = floor((l - 1) / 10631.0).toInt()
        val l2 = l - 10631 * n + 354
        val j = (floor((10985 - l2) / 5316.0).toInt()) * (floor((50 * l2) / 17719.0).toInt()) +
            (floor(l2 / 5670.0).toInt()) * (floor((43 * l2) / 15238.0).toInt())
        val l3 = l2 - (floor((30 - j) / 15.0).toInt()) * (floor((17719 * j) / 50.0).toInt()) -
            (floor(j / 16.0).toInt()) * (floor((15238 * j) / 43.0).toInt()) + 29
        val hMonth = floor((24 * l3) / 709.0).toInt()
        val hDay = l3 - floor((709 * hMonth) / 24.0).toInt()
        val hYear = 30 * n + j - 30
        return HijriDate(day = hDay, month = hMonth, year = hYear)
    }

    fun todayHijri(calendar: Calendar = Calendar.getInstance(), dayAdjustment: Int = 0): HijriDate {
        return gregorianToHijri(
            year = calendar.get(Calendar.YEAR),
            month = calendar.get(Calendar.MONTH) + 1,
            day = calendar.get(Calendar.DAY_OF_MONTH),
            dayAdjustment = dayAdjustment
        )
    }

    fun hijriToGregorianCalendar(hijriYear: Int, hijriMonth: Int, hijriDay: Int): Calendar {
        val jd = floor((11 * hijriYear + 3) / 30.0).toInt() +
            354 * hijriYear + 30 * hijriMonth -
            floor((hijriMonth - 1) / 2.0).toInt() + hijriDay + 1948440 - 385
        val l = jd + 68569
        val n = floor((4 * l) / 146097.0).toInt()
        val l2 = l - floor((146097 * n + 3) / 4.0).toInt()
        val i = floor((4000 * (l2 + 1)) / 1461001.0).toInt()
        val l3 = l2 - floor((1461 * i) / 4.0).toInt() + 31
        val j = floor((80 * l3) / 2447.0).toInt()
        val d = l3 - floor((2447 * j) / 80.0).toInt()
        val l4 = floor(j / 11.0).toInt()
        val m = j + 2 - 12 * l4
        val y = 100 * (n - 49) + i + l4
        return Calendar.getInstance().apply {
            set(Calendar.YEAR, y)
            set(Calendar.MONTH, m - 1)
            set(Calendar.DAY_OF_MONTH, d)
            set(Calendar.HOUR_OF_DAY, 0)
            set(Calendar.MINUTE, 0)
            set(Calendar.SECOND, 0)
            set(Calendar.MILLISECOND, 0)
        }
    }

    fun daysUntilNextRamadan(today: Calendar = Calendar.getInstance()): Pair<Int, Int> {
        val hToday = todayHijri(today)
        val targetHijriYear = if (hToday.month > 9) hToday.year + 1 else hToday.year
        if (hToday.month == 9) return 0 to hToday.year
        val ramadanStart = hijriToGregorianCalendar(targetHijriYear, 9, 1)
        val diffMillis = ramadanStart.timeInMillis - today.timeInMillis
        val days = (diffMillis / (24L * 60 * 60 * 1000)).toInt().coerceAtLeast(0)
        return days to targetHijriYear
    }

    fun buildRamadan30DaySchedule(
        hijriYear: Int,
        location: CityLocation,
        method: CalculationMethod,
        asrMethod: AsrMethod,
        lang: AppLanguage,
        adjustments: PrayerTimeAdjustments = PrayerTimeAdjustments()
    ): List<RamadanDaySchedule> {
        val startCal = hijriToGregorianCalendar(hijriYear, 9, 1)
        val todayCal = Calendar.getInstance()
        val fmt = SimpleDateFormat("MMM d", Locale.ENGLISH)

        return (1..30).map { rDay ->
            val dayCal = (startCal.clone() as Calendar).apply {
                add(Calendar.DAY_OF_MONTH, rDay - 1)
            }
            val times = PrayerTimeCalculator.calculateForDate(
                year = dayCal.get(Calendar.YEAR),
                month = dayCal.get(Calendar.MONTH) + 1,
                day = dayCal.get(Calendar.DAY_OF_MONTH),
                location = location,
                method = method,
                asrMethod = asrMethod,
                adjustments = adjustments
            )
            val isSameDay = dayCal.get(Calendar.YEAR) == todayCal.get(Calendar.YEAR) &&
                dayCal.get(Calendar.DAY_OF_YEAR) == todayCal.get(Calendar.DAY_OF_YEAR)
            val hijriStr = when (lang) {
                AppLanguage.BENGALI -> "$rDay রমজান"
                AppLanguage.ARABIC, AppLanguage.URDU, AppLanguage.PERSIAN -> "$rDay رمضان"
                else -> "$rDay Ram"
            }
            RamadanDaySchedule(
                ramadanDay = rDay,
                gregorianDateLabel = fmt.format(dayCal.time),
                hijriLabel = hijriStr,
                times = times,
                isToday = isSameDay
            )
        }
    }

    val islamicEvents: List<IslamicEvent> = listOf(
        IslamicEvent(1, 1, "হিজরি নববর্ষ", "Islamic New Year", "رأس السنة الهجرية", "১ মুহাররম", "1st of Muharram", "١ محرم"),
        IslamicEvent(10, 1, "আশুরা", "Day of Ashura", "يوم عاشوراء", "১০ মুহাররম — নফল রোজা", "10th Muharram — Recommended fast", "١٠ محرم"),
        IslamicEvent(15, 8, "শবে বরাত (মধ্য শাবান)", "Mid-Sha'ban", "ليلة النصف من شعبان", "১৫ শাবান", "15th of Sha'ban", "١٥ شعبان"),
        IslamicEvent(1, 9, "মাহে রমজান শুরু", "Start of Ramadan", "بداية شهر رمضان", "১ রমজান — সিয়াম সাধনার মাস", "1st Ramadan — Month of Fasting", "١ رمضان"),
        IslamicEvent(27, 9, "সম্ভাব্য লাইলাতুল কদর", "27th Night (Laylatul Qadr)", "ليلة القدر (الليالي الوترية)", "শেষ দশকের বেজোড় রাত (২১, ২৩, ২৫, ২৭, ২৯)", "Seek in odd nights 21–29", "في العشر الأواخر"),
        IslamicEvent(1, 10, "ঈদুল ফিতর", "Eid al-Fitr", "عيد الفطر المبارك", "১ শাওয়াল — আনন্দের দিন", "1st Shawwal — Festival of Breaking Fast", "١ شوال"),
        IslamicEvent(9, 12, "আরাফার দিন", "Day of Arafah", "يوم عرفة", "৯ জিলহজ — নফল রোজা", "9th Dhu al-Hijjah", "٩ ذو الحجة"),
        IslamicEvent(10, 12, "ঈদুল আযহা", "Eid al-Adha", "عيد الأضحى المبارك", "১০ জিলহজ", "10th Dhu al-Hijjah", "١٠ ذو الحجة")
    )

    private fun gregorianToJulianDay(year: Int, month: Int, day: Int): Int {
        return ((1461 * (year + 4800 + (month - 14) / 12)) / 4 +
            (367 * (month - 2 - 12 * ((month - 14) / 12))) / 12 -
            (3 * ((year + 4900 + (month - 14) / 12) / 100)) / 4 +
            day - 32075)
    }
}
