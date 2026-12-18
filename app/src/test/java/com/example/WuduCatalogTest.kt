package com.example

import com.example.core.i18n.AppLanguage
import com.example.data.verified.WuduCatalog
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNotNull
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class WuduCatalogTest {

    @Test
    fun wuduSteps_hasNineOrderedSteps_withNoUnprovenLimbDuas() {
        assertEquals(9, WuduCatalog.steps.size)
        WuduCatalog.steps.forEachIndexed { idx, step ->
            assertEquals(idx + 1, step.stepNumber)
            assertTrue(step.meta.sourceReference.bn.isNotBlank())
            assertTrue(step.meta.sourceReference.en.isNotBlank())
            assertTrue(step.meta.sourceReference.ar.isNotBlank())
            if (step.stepNumber == 1) {
                assertNotNull(step.arabicDua)
                assertNotNull(step.hadithReliabilityNote)
            } else {
                assertNull("Step ${step.stepNumber} must not fabricate a limb-specific dua", step.arabicDua)
                assertNotNull(step.noSeparateDuaNote)
            }
        }
    }

    @Test
    fun wuduRulings_containsFourHanafiFardAndSunnahItems() {
        val fardItems = WuduCatalog.rulings.filter { it.isFard }
        val sunnahItems = WuduCatalog.rulings.filter { !it.isFard }
        assertEquals(4, fardItems.size)
        assertTrue(sunnahItems.isNotEmpty())
        assertTrue(WuduCatalog.madhabDifferences.isNotEmpty())
    }

    @Test
    fun wuduEndDua_matchesSahihMuslim234() {
        val sahihEndDua = WuduCatalog.wuduDuas.first { it.id == "dua_wudu_end_muslim" }
        assertTrue(sahihEndDua.arabic.contains("أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ"))
        assertTrue(sahihEndDua.meta.sourceReference.get(AppLanguage.BENGALI).contains("২৩৪"))
    }
}
