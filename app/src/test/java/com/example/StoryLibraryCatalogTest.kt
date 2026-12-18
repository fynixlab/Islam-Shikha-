package com.example

import com.example.data.verified.StoryCategoryId
import com.example.data.verified.StoryLengthType
import com.example.data.verified.StoryLibraryCatalog
import com.example.data.verified.StoryVerificationStatus
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class StoryLibraryCatalogTest {

    @Test
    fun hub_hasAllEightCategoriesInOrder_withVerifiedStories() {
        assertEquals(8, StoryLibraryCatalog.categories.size)
        StoryLibraryCatalog.categories.forEach { cat ->
            val list = StoryLibraryCatalog.verifiedStoriesForCategory(cat)
            assertTrue("Category ${cat.code} should have verified stories", list.isNotEmpty())
            assertEquals(list.size, StoryLibraryCatalog.verifiedCountForCategory(cat))
        }
    }

    @Test
    fun allPublishedStories_mustBeVerifiedWithCompleteFields() {
        val published = StoryLibraryCatalog.verifiedStories
        assertTrue(published.size >= 50)
        val ids = published.map { it.storyId }
        assertEquals("Story IDs must be unique", ids.distinct().size, ids.size)

        published.forEach { story ->
            assertEquals(StoryVerificationStatus.VERIFIED, story.verificationStatus)
            assertTrue("Missing titleBn for ${story.storyId}", story.titleBn.isNotBlank())
            assertTrue("Missing titleEn for ${story.storyId}", story.titleEn.isNotBlank())
            assertTrue("Missing fullStoryBn for ${story.storyId}", story.fullStoryBn.isNotBlank())
            assertTrue("Missing referenceBook for ${story.storyId}", story.referenceBook.isNotBlank())
            assertTrue("Missing sourceReference for ${story.storyId}", story.sourceReference.isNotBlank())
            assertTrue("Missing lessonsBn for ${story.storyId}", story.lessonsBn.isNotEmpty())
            if (!story.arabicOriginalText.isNullOrBlank()) {
                assertFalse("Arabic translationBn missing for ${story.storyId}", story.translationBn.isNullOrBlank())
            }
            val chapters = story.resolvedChapterPages()
            assertTrue("Story ${story.storyId} must have at least 1 chapter page", chapters.isNotEmpty())
            assertTrue("Story ${story.storyId} totalReaderPages must be >= 2", story.totalReaderPages >= 2)
            chapters.forEach { page ->
                assertTrue("Blank pageTitleBn in ${story.storyId}", page.pageTitleBn.isNotBlank())
                assertTrue("Blank pageTitleEn in ${story.storyId}", page.pageTitleEn.isNotBlank())
                assertTrue("Blank contentBn in ${story.storyId}", page.contentBn.isNotBlank())
                assertTrue("Blank contentEn in ${story.storyId}", page.contentEn.isNotBlank())
            }
        }
    }

    @Test
    fun libraryIncludesShortMediumAndLongPaginatedStories() {
        val shorts = StoryLibraryCatalog.searchVerifiedStories("", lengthFilter = StoryLengthType.SHORT)
        val mediums = StoryLibraryCatalog.searchVerifiedStories("", lengthFilter = StoryLengthType.MEDIUM)
        val longs = StoryLibraryCatalog.searchVerifiedStories("", lengthFilter = StoryLengthType.LONG)

        assertTrue("Library should contain short stories", shorts.size >= 10)
        assertTrue("Library should contain medium stories", mediums.size >= 15)
        assertTrue("Library should contain long stories", longs.size >= 20)

        longs.forEach { longStory ->
            assertTrue(
                "Long story ${longStory.storyId} should have at least 4 chapter pages (5+ total reader pages)",
                longStory.resolvedChapterPages().size >= 4 && longStory.totalReaderPages >= 5
            )
        }

        val nuh = StoryLibraryCatalog.findVerifiedById("prophet_nuh")
        assertTrue(nuh != null && nuh.lengthType == StoryLengthType.LONG && nuh.totalReaderPages >= 6)
    }

    @Test
    fun unverifiedWeakFabricatedRejectedStories_areStrictlyBlockedFromPublication() {
        val sample = StoryLibraryCatalog.verifiedStories.first()
        val mixed = listOf(
            sample,
            sample.copy(storyId = "pending_test", verificationStatus = StoryVerificationStatus.PENDING_VERIFICATION),
            sample.copy(storyId = "weak_test", verificationStatus = StoryVerificationStatus.WEAK_NARRATION),
            sample.copy(storyId = "fab_test", verificationStatus = StoryVerificationStatus.FABRICATED),
            sample.copy(storyId = "rej_test", verificationStatus = StoryVerificationStatus.REJECTED)
        )
        val published = StoryLibraryCatalog.filterPublished(mixed)
        assertEquals(1, published.size)
        assertEquals(sample.storyId, published.first().storyId)
    }

    @Test
    fun search_supportsBothBengaliAndEnglish_andCategoryFilter() {
        val bnResults = StoryLibraryCatalog.searchVerifiedStories("ইউনুস")
        assertTrue(bnResults.any { it.storyId == "prophet_yunus" })

        val enResults = StoryLibraryCatalog.searchVerifiedStories("Ta'if", StoryCategoryId.SEERAH)
        assertTrue(enResults.any { it.storyId == "seerah_taif_mercy" })
    }
}
