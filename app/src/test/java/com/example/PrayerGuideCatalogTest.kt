package com.example

import com.example.data.verified.PrayerGuideCatalog
import com.example.data.verified.PrayerPoseType
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PrayerGuideCatalogTest {

    @Test
    fun categories_hasAllSevenSerializedCategories() {
        assertEquals(7, PrayerGuideCatalog.categories.size)
        val expectedNumbers = listOf("01", "02", "03", "04", "05", "06", "07")
        assertEquals(expectedNumbers, PrayerGuideCatalog.categories.map { it.serial })
    }

    @Test
    fun fiveDailyPrayers_containsAllFiveOrderedPrayers() {
        assertEquals(listOf("fajr", "dhuhr", "asr", "maghrib", "isha"), PrayerGuideCatalog.fiveDailyPrayers.map { it.id })
    }

    @Test
    fun allPrayers_haveValidStepsAndNonEmptyArabicAndBanglaDuas() {
        val all = PrayerGuideCatalog.allPrayers()
        assertEquals(11, all.size)
        all.forEach { prayer ->
            assertTrue("Missing steps for ${prayer.id}", prayer.steps.isNotEmpty())
            assertTrue(prayer.meta.sourceReference.bn.isNotBlank())
            assertTrue(prayer.meta.sourceReference.en.isNotBlank())
            prayer.steps.forEachIndexed { idx, step ->
                assertEquals(idx + 1, step.stepNumber)
                assertTrue(step.explanation.bn.isNotBlank())
                step.duas.forEach { dua ->
                    assertTrue("Blank Arabic in ${prayer.id}/${dua.id}", dua.arabic.isNotBlank())
                    assertTrue("Blank Bangla pronunciation in ${prayer.id}/${dua.id}", dua.pronunciationBn.isNotBlank())
                    assertTrue("Blank Bangla meaning in ${prayer.id}/${dua.id}", dua.meaning.bn.isNotBlank())
                }
            }
        }
    }

    @Test
    fun janazahPrayer_hasNoRukuOrSujudPoses() {
        val janazah = PrayerGuideCatalog.findById("janazah")
        assertNotNull(janazah)
        val poses = janazah!!.steps.map { it.pose }
        assertFalse(poses.contains(PrayerPoseType.RUKU))
        assertFalse(poses.contains(PrayerPoseType.SUJUD))
        assertTrue(
            poses.all {
                it == PrayerPoseType.STANDING ||
                    it == PrayerPoseType.TAKBIR ||
                    it == PrayerPoseType.HANDS_FOLDED ||
                    it == PrayerPoseType.JANAZAH_STANDING ||
                    it == PrayerPoseType.SALAM
            }
        )
    }

    @Test
    fun istikhara_explicitlyStatesDreamIsNotMandatory() {
        val istikhara = PrayerGuideCatalog.findById("istikhara")
        assertNotNull(istikhara)
        val notice = istikhara!!.specialSection?.highlightNotice
        assertNotNull(notice)
        assertTrue(notice!!.bn.contains("বাধ্যতামূলক নয়"))
        assertTrue(notice.en.contains("NOT mandatory"))
    }
}
