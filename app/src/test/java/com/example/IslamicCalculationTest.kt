package com.example

import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.data.model.AsrMethod
import com.example.data.model.CalculationMethod
import com.example.data.verified.LocationCatalog
import com.example.data.verified.QuranCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class IslamicCalculationTest {

    @Test
    fun quranCatalog_hasAll114SurahsInOrder() {
        assertEquals(114, QuranCatalog.allSurahs.size)
        assertEquals(1, QuranCatalog.allSurahs.first().number)
        assertEquals(114, QuranCatalog.allSurahs.last().number)
        assertEquals(7, QuranCatalog.getSurah(1).ayahCount)
        assertEquals(286, QuranCatalog.getSurah(2).ayahCount)
    }

    @Test
    fun qiblaBearing_dhaka_isWestNorthwest() {
        val dhaka = LocationCatalog.findById("dhaka")
        val bearing = PrayerTimeCalculator.calculateQiblaBearing(dhaka.latitude, dhaka.longitude)
        assertTrue("Expected Dhaka Qibla bearing ~277 deg, got $bearing", bearing in 275.0..280.0)
    }

    @Test
    fun prayerTimes_dhaka_areChronological() {
        val dhaka = LocationCatalog.findById("dhaka")
        val times = PrayerTimeCalculator.calculateForDate(
            year = 2026,
            month = 3,
            day = 1,
            location = dhaka,
            method = CalculationMethod.KARACHI_BD,
            asrMethod = AsrMethod.HANAFI
        )
        assertTrue(times.sehriEndMinutes < times.fajrMinutes)
        assertTrue(times.fajrMinutes < times.sunriseMinutes)
        assertTrue(times.sunriseMinutes < times.dhuhrMinutes)
        assertTrue(times.dhuhrMinutes < times.asrMinutes)
        assertTrue(times.asrMinutes < times.sunsetMinutes)
        assertTrue(times.sunsetMinutes <= times.maghribMinutes)
        assertTrue(times.maghribMinutes < times.ishaMinutes)
    }

    @Test
    fun solarTimes_varyByLocation() {
        val chattogram = LocationCatalog.findById("chattogram")
        val rajshahi = LocationCatalog.findById("rajshahi")
        val chattogramTimes = PrayerTimeCalculator.calculateForDate(
            year = 2026,
            month = 3,
            day = 15,
            location = chattogram,
            method = CalculationMethod.KARACHI_BD,
            asrMethod = AsrMethod.HANAFI
        )
        val rajshahiTimes = PrayerTimeCalculator.calculateForDate(
            year = 2026,
            month = 3,
            day = 15,
            location = rajshahi,
            method = CalculationMethod.KARACHI_BD,
            asrMethod = AsrMethod.HANAFI
        )
        // Chattogram is further east than Rajshahi, so sunrise and sunset occur earlier.
        assertTrue(chattogramTimes.sunriseMinutes < rajshahiTimes.sunriseMinutes)
        assertTrue(chattogramTimes.sunsetMinutes < rajshahiTimes.sunsetMinutes)
    }

    @Test
    fun ramadanSchedule_has30Days() {
        val dhaka = LocationCatalog.findById("dhaka")
        val schedule = HijriCalendarHelper.buildRamadan30DaySchedule(
            hijriYear = 1447,
            location = dhaka,
            method = CalculationMethod.KARACHI_BD,
            asrMethod = AsrMethod.HANAFI,
            lang = AppLanguage.BENGALI
        )
        assertEquals(30, schedule.size)
        assertEquals(1, schedule.first().ramadanDay)
        assertEquals(30, schedule.last().ramadanDay)
    }
}
