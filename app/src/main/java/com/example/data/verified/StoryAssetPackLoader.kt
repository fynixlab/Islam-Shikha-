package com.example.data.verified

import com.squareup.moshi.JsonClass
import com.squareup.moshi.Moshi
import com.squareup.moshi.kotlin.reflect.KotlinJsonAdapterFactory

@JsonClass(generateAdapter = true)
data class StoryPageJson(
    val pageTitleBn: String,
    val pageTitleEn: String,
    val contentBn: String,
    val contentEn: String,
    val continuityBn: String? = null,
    val continuityEn: String? = null
)

@JsonClass(generateAdapter = true)
data class StoryLengthOverrideJson(
    val storyId: String,
    val lengthType: String,
    val pages: List<StoryPageJson>
)

@JsonClass(generateAdapter = true)
data class NewVerifiedStoryJson(
    val storyId: String,
    val categoryCode: String,
    val storyNumber: Int,
    val titleBn: String,
    val titleEn: String,
    val descriptionBn: String,
    val descriptionEn: String,
    val introBn: String,
    val introEn: String,
    val fullStoryBn: String,
    val fullStoryEn: String,
    val lengthType: String,
    val pages: List<StoryPageJson>,
    val arabicOriginalText: String? = null,
    val translationBn: String? = null,
    val translationEn: String? = null,
    val narratorName: String? = null,
    val referenceBook: String,
    val hadithNumber: String? = null,
    val hadithAuthenticity: String,
    val quranSurah: String? = null,
    val quranAyahReference: String? = null,
    val lessonsBn: List<String>,
    val lessonsEn: List<String>,
    val verificationStatus: String = "VERIFIED",
    val sourceReference: String
)

@JsonClass(generateAdapter = true)
data class StoryPackJson(
    val packId: String,
    val pageOverrides: List<StoryLengthOverrideJson> = emptyList(),
    val extraStories: List<NewVerifiedStoryJson> = emptyList()
)

data class LoadedStoryPacks(
    val overridesById: Map<String, Pair<StoryLengthType, List<StoryPage>>>,
    val extraStories: List<IslamicStory>
)

object StoryAssetPackLoader {

    private val packFileNames = listOf(
        "stories/01_prophets_part1.json",
        "stories/01_prophets_part2.json",
        "stories/01_prophets_part3.json",
        "stories/01_prophets_part4.json",
        "stories/01_prophets_part5.json",
        "stories/01_prophets_part6.json",
        "stories/01_prophets_part7.json",
        "stories/02_seerah_part1.json",
        "stories/02_seerah_part2.json",
        "stories/02_seerah_part3.json",
        "stories/02_seerah_part4.json",
        "stories/02_seerah_part5.json",
        "stories/02_seerah_part6.json",
        "stories/02_seerah_part7.json",
        "stories/02_seerah_part8.json",
        "stories/02_seerah_part9.json",
        "stories/03_sahaba_part1.json",
        "stories/03_sahaba_part2.json",
        "stories/03_sahaba_part3.json",
        "stories/03_sahaba_part4.json",
        "stories/04_sahabiyat_part1.json",
        "stories/04_sahabiyat_part2.json",
        "stories/04_sahabiyat_part3.json",
        "stories/05_hadith_part1.json",
        "stories/05_hadith_part2.json",
        "stories/05_hadith_part3.json",
        "stories/05_hadith_part4.json",
        "stories/06_islamic_history_part1.json",
        "stories/06_islamic_history_part2.json",
        "stories/06_islamic_history_part3.json",
        "stories/07_paradise_hell.json",
        "stories/07_paradise_hell_part2.json",
        "stories/08_islamic_lessons.json"
    )

    private val moshi: Moshi by lazy {
        Moshi.Builder()
            .addLast(KotlinJsonAdapterFactory())
            .build()
    }

    private val packAdapter by lazy {
        moshi.adapter(StoryPackJson::class.java)
    }

    fun loadAllPacks(): LoadedStoryPacks {
        val overrides = linkedMapOf<String, Pair<StoryLengthType, List<StoryPage>>>()
        val extras = mutableListOf<IslamicStory>()
        val classLoader = StoryAssetPackLoader::class.java.classLoader

        packFileNames.forEach { resourcePath ->
            val stream = classLoader?.getResourceAsStream(resourcePath) ?: return@forEach
            val jsonText = stream.bufferedReader(Charsets.UTF_8).use { it.readText() }
            if (jsonText.isBlank()) return@forEach
            val pack = runCatching { packAdapter.fromJson(jsonText) }.getOrNull() ?: return@forEach

            pack.pageOverrides.forEach { override ->
                if (override.pages.isNotEmpty()) {
                    overrides[override.storyId] = parseLength(override.lengthType) to override.pages.map { it.toStoryPage() }
                }
            }

            pack.extraStories.forEach { raw ->
                extras += raw.toIslamicStory()
            }
        }

        return LoadedStoryPacks(
            overridesById = overrides,
            extraStories = extras
        )
    }

    private fun parseLength(code: String): StoryLengthType = when (code.trim().lowercase()) {
        "long" -> StoryLengthType.LONG
        "medium" -> StoryLengthType.MEDIUM
        else -> StoryLengthType.SHORT
    }

    private fun parseVerificationStatus(status: String): StoryVerificationStatus =
        StoryVerificationStatus.entries.firstOrNull { it.name.equals(status.trim(), ignoreCase = true) }
            ?: StoryVerificationStatus.PENDING_VERIFICATION

    private fun StoryPageJson.toStoryPage(): StoryPage = StoryPage(
        pageTitleBn = pageTitleBn,
        pageTitleEn = pageTitleEn,
        contentBn = contentBn,
        contentEn = contentEn,
        continuityBn = continuityBn,
        continuityEn = continuityEn
    )

    private fun NewVerifiedStoryJson.toIslamicStory(): IslamicStory = IslamicStory(
        storyId = storyId,
        categoryId = StoryCategoryId.fromCode(categoryCode),
        storyNumber = storyNumber,
        titleBn = titleBn,
        titleEn = titleEn,
        descriptionBn = descriptionBn,
        descriptionEn = descriptionEn,
        introBn = introBn,
        introEn = introEn,
        fullStoryBn = fullStoryBn,
        fullStoryEn = fullStoryEn,
        lengthType = parseLength(lengthType),
        pages = pages.map { it.toStoryPage() },
        narrativeLabelBn = "ধারাবাহিক কুরআন ও সহিহ হাদিস-ভিত্তিক বিবরণ (নিচে স্ক্রল করে পড়ুন; মূল বাণী ও রেফারেন্স শেষে দেওয়া হয়েছে)",
        narrativeLabelEn = "Continuous Quran & Sahih Hadith Narrative (Scroll down to read sequentially; original citations at end)",
        arabicOriginalText = arabicOriginalText,
        translationBn = translationBn,
        translationEn = translationEn,
        narratorName = narratorName,
        referenceBook = referenceBook,
        hadithNumber = hadithNumber,
        hadithAuthenticity = hadithAuthenticity,
        quranSurah = quranSurah,
        quranAyahReference = quranAyahReference,
        lessonsBn = lessonsBn,
        lessonsEn = lessonsEn,
        verificationStatus = parseVerificationStatus(verificationStatus),
        sourceReference = sourceReference
    )
}
