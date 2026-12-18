package com.example.data.verified

import com.example.core.i18n.AppLanguage

object StoryLibraryCatalog {

    // Master list combining all curated records + rich continuous multi-page resource packs
    val allEntries: List<IslamicStory> by lazy {
        val loadedPacks = StoryAssetPackLoader.loadAllPacks()

        val prophetsHydrated = ProphetStoriesCatalog.stories.map { story ->
            val override = loadedPacks.overridesById[story.storyId]
            story.copy(
                lengthType = override?.first ?: ProphetLongStoryPages.lengthFor(story.storyId),
                pages = override?.second ?: ProphetLongStoryPages.pagesFor(story.storyId)
            )
        }
        val companionsHydrated = CompanionAndHistoryStoriesCatalog.stories.map { story ->
            val override = loadedPacks.overridesById[story.storyId]
            story.copy(
                lengthType = override?.first ?: CompanionHistoryLongPages.lengthFor(story.storyId),
                pages = override?.second ?: CompanionHistoryLongPages.pagesFor(story.storyId)
            )
        }
        val hadithHydrated = HadithAndLessonsStoriesCatalog.stories.map { story ->
            val override = loadedPacks.overridesById[story.storyId]
            story.copy(
                lengthType = override?.first ?: HadithHereafterLongPages.lengthFor(story.storyId),
                pages = override?.second ?: HadithHereafterLongPages.pagesFor(story.storyId)
            )
        }

        val existingIds = (prophetsHydrated + companionsHydrated + hadithHydrated)
            .mapTo(hashSetOf()) { it.storyId }

        val extras = loadedPacks.extraStories.filter { it.storyId !in existingIds }

        prophetsHydrated + companionsHydrated + hadithHydrated + extras
    }

    // Strict Anti-Fabrication Gate: ONLY VERIFIED stories are ever exposed to users
    val verifiedStories: List<IslamicStory> by lazy {
        allEntries.filter { it.verificationStatus == StoryVerificationStatus.VERIFIED }
    }

    val categories: List<StoryCategoryId> = StoryCategoryId.entries.sortedBy { it.order }

    fun verifiedStoriesForCategory(categoryId: StoryCategoryId): List<IslamicStory> =
        verifiedStories
            .filter { it.categoryId == categoryId }
            .sortedBy { it.storyNumber }

    fun verifiedCountForCategory(categoryId: StoryCategoryId): Int =
        verifiedStories.count { it.categoryId == categoryId }

    fun findVerifiedById(storyId: String): IslamicStory? =
        verifiedStories.firstOrNull { it.storyId == storyId }

    fun searchVerifiedStories(
        query: String,
        categoryFilter: StoryCategoryId? = null,
        lengthFilter: StoryLengthType? = null,
        bookmarkedIds: Set<String>? = null
    ): List<IslamicStory> {
        val q = query.trim()
        return verifiedStories.filter { story ->
            val matchesCategory = categoryFilter == null || story.categoryId == categoryFilter
            val matchesLength = lengthFilter == null || story.lengthType == lengthFilter
            val matchesBookmark = bookmarkedIds == null || story.storyId in bookmarkedIds
            val matchesQuery = q.isEmpty() ||
                story.titleBn.contains(q, ignoreCase = true) ||
                story.titleEn.contains(q, ignoreCase = true) ||
                story.descriptionBn.contains(q, ignoreCase = true) ||
                story.descriptionEn.contains(q, ignoreCase = true) ||
                story.referenceBook.contains(q, ignoreCase = true) ||
                (story.hadithNumber?.contains(q, ignoreCase = true) == true) ||
                (story.quranSurah?.contains(q, ignoreCase = true) == true)
            matchesCategory && matchesLength && matchesBookmark && matchesQuery
        }
    }

    fun adjacentStories(story: IslamicStory): Pair<IslamicStory?, IslamicStory?> {
        val siblings = verifiedStoriesForCategory(story.categoryId)
        val idx = siblings.indexOfFirst { it.storyId == story.storyId }
        if (idx == -1) return null to null
        val prev = siblings.getOrNull(idx - 1)
        val next = siblings.getOrNull(idx + 1)
        return prev to next
    }

    fun filterPublished(stories: List<IslamicStory>): List<IslamicStory> =
        stories.filter { it.verificationStatus == StoryVerificationStatus.VERIFIED }

    fun formatShareText(story: IslamicStory, lang: AppLanguage): String {
        val sb = StringBuilder()
        sb.appendLine(story.title(lang))
        sb.appendLine("${story.categoryId.title(lang)} • ${story.lengthType.label(lang)}")
        sb.appendLine()
        val chapters = story.resolvedChapterPages()
        if (chapters.size > 1) {
            chapters.forEachIndexed { idx, page ->
                sb.appendLine("${idx + 1}. ${page.title(lang)}")
                sb.appendLine(page.content(lang))
                sb.appendLine()
            }
        } else {
            sb.appendLine(if (lang == AppLanguage.BENGALI) story.fullStoryBn else story.fullStoryEn)
        }
        if (!story.arabicOriginalText.isNullOrBlank()) {
            sb.appendLine()
            sb.appendLine(story.arabicOriginalText)
            val trans = if (lang == AppLanguage.BENGALI) story.translationBn else story.translationEn
            if (!trans.isNullOrBlank()) sb.appendLine(trans)
        }
        sb.appendLine()
        sb.appendLine("উৎস / Source: ${story.sourceReference}")
        sb.appendLine("মান / Grade: ${story.hadithAuthenticity}")
        sb.appendLine("— Islam Shikkha (Verified Islamic Library)")
        return sb.toString().trim()
    }
}
