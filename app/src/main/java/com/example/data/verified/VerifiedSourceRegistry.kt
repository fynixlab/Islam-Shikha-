package com.example.data.verified

/**
 * Central Islamic Source & Reference registry backed by verifiable catalog citations
 * (Quran Surah:Ayah, Sahih Hadith book/number/grade, Hisnul Muslim, Fiqh notes).
 *
 * Honesty guarantee: All bundled records start as [VerificationStatus.PENDING_REVIEW]
 * or [VerificationStatus.UNVERIFIED] (when missing explicit primary citations) until
 * explicitly reviewed locally via the Editorial Review Panel. No external Alim board or
 * scholar credentials are fabricated.
 */
object VerifiedSourceRegistry {

    val fiqhSourceEntries: List<ContentSourceMeta> = listOf(
        ContentSourceMeta(
            contentId = "fiqh_asr_shadow",
            domain = ContentDomain.FIQH,
            titleBn = "আসর নামাজের ওয়াক্ত ও মাযহাবগত পার্থক্য",
            titleEn = "Asr Prayer Time & Madhhab Difference",
            primaryReference = "Sahih al-Bukhari 544; Sunan Abi Dawud 393; Al-Hidayah (Hanafi)",
            collectionBook = "Comparative Fiqh (Hanafi 2x vs Shafi'i/Maliki/Hanbali 1x)",
            gradingOrTafsir = "Agreed principle based on solar shadow length ratio",
            publisherName = "Sunnah.com Reference Archive",
            sourceUrl = "https://sunnah.com/bukhari:544",
            madhhabNoteBn = "জমহুর (শাফেয়ী, মালেকী, হাম্বলী) মতে বস্তুর ছায়া ১ গুণ হলে আসর শুরু হয়; ইমাম আবু হানীফা (রহ.)-এর মতে ছায়া ২ গুণ হলে আসর শুরু হয়। উভয়ই প্রসিদ্ধ ফিকহি মত।",
            madhhabNoteEn = "Majority (Shafi'i, Maliki, Hanbali) begin Asr at 1x object shadow; Hanafi school uses 2x object shadow. Both are established classical Fiqh positions.",
            defaultStatus = VerificationStatus.PENDING_REVIEW
        ),
        ContentSourceMeta(
            contentId = "fiqh_witr_qaza",
            domain = ContentDomain.FIQH,
            titleBn = "বিতর নামাজ ও কাযা বিধান",
            titleEn = "Witr Prayer & Qaza Ruling",
            primaryReference = "Sunan al-Tirmidhi 453; Abu Dawud 1418; Nur al-Idah",
            collectionBook = "Hanafi Wajib vs Majority Sunnah Mu'akkadah",
            gradingOrTafsir = "Authentic narrations regarding Witr practice",
            publisherName = "Sunnah.com Reference Archive",
            sourceUrl = "https://sunnah.com/tirmidhi:453",
            madhhabNoteBn = "হানাফি মাযহাবে বিতর ওয়াজিব হওয়ায় ছুটে গেলে কাযা করা আবশ্যক। শাফেয়ী ও অন্যান্য মাযহাবে এটি সুন্নতে মুয়াক্কাদাহ।",
            madhhabNoteEn = "In the Hanafi school Witr is Wajib and requires Qaza if missed; in Shafi'i/Maliki/Hanbali schools it is Sunnah Mu'akkadah.",
            defaultStatus = VerificationStatus.PENDING_REVIEW
        ),
        ContentSourceMeta(
            contentId = "fiqh_hijri_moon_sighting",
            domain = ContentDomain.FIQH,
            titleBn = "হিজরি তারিখ ও চাঁদ দেখার নীতি",
            titleEn = "Hijri Date & Hilal Sighting Principle",
            primaryReference = "Sahih al-Bukhari 1909; Sahih Muslim 1081",
            collectionBook = "Kitab al-Sawm (Book of Fasting)",
            gradingOrTafsir = "Sahih (Agreed Upon) — Fasting & Eid depend on verified sighting",
            publisherName = "Sunnah.com Reference Archive",
            sourceUrl = "https://sunnah.com/bukhari:1909",
            madhhabNoteBn = "অ্যাপে প্রদর্শিত হিজরি তারিখ গাণিতিক হিসাব (Tabular Estimate)। রমজান, ঈদ বা অন্যান্য ফরজ/ওয়াজিব ইবাদতের ক্ষেত্রে আপনার দেশের জাতীয় চাঁদ দেখা কমিটির ঘোষণা অনুসরণ করুন।",
            madhhabNoteEn = "Hijri dates in the app use an astronomical tabular estimate. Always follow local verified Hilal sighting or your national moon-sighting authority for Ramadan and Eid.",
            defaultStatus = VerificationStatus.PENDING_REVIEW
        )
    )

    val registryEntries: List<ContentSourceMeta> by lazy {
        val quranEntries = QuranCatalog.allSurahs.take(15).map { surah ->
            ContentSourceMeta(
                contentId = "surah_${surah.number}",
                domain = ContentDomain.QURAN,
                titleBn = "সূরা ${surah.nameBengali} (${surah.number}:1-${surah.ayahCount})",
                titleEn = "Surah ${surah.nameEnglish} (${surah.number}:1-${surah.ayahCount})",
                primaryReference = "Al-Quran ${surah.number}:1-${surah.ayahCount}",
                collectionBook = "Al-Quran al-Karim (${surah.revelationType.name})",
                gradingOrTafsir = "Tafsir source: Ibn Kathir (EN) / Ahsanul Bayaan (BN) when fetched",
                publisherName = "Quran.com",
                sourceUrl = "https://quran.com/${surah.number}",
                defaultStatus = VerificationStatus.PENDING_REVIEW
            )
        }

        val hadithEntries = HadithCatalog.allHadiths.map { h ->
            ContentSourceMeta(
                contentId = h.id,
                domain = ContentDomain.HADITH,
                titleBn = "হাদিস: ${h.narratorBn}",
                titleEn = "Hadith: ${h.narratorEn}",
                primaryReference = h.reference.ifBlank { "Reference not recorded" },
                collectionBook = h.reference.substringBefore(",").trim().ifBlank { "Hadith Collection" },
                gradingOrTafsir = if (h.reference.contains("Bukhari", true) || h.reference.contains("Muslim", true)) {
                    "Muttafaqun Alayh / Sahih collection citation"
                } else {
                    "Grade per listed Hadith book citation"
                },
                publisherName = "Sunnah.com",
                sourceUrl = buildSunnahUrl(h.reference),
                defaultStatus = if (h.reference.isBlank()) VerificationStatus.UNVERIFIED else VerificationStatus.PENDING_REVIEW
            )
        }

        val duaEntries = DuaCatalog.allDuas.map { d ->
            ContentSourceMeta(
                contentId = d.id,
                domain = ContentDomain.DUA,
                titleBn = d.titleBn,
                titleEn = d.titleEn,
                primaryReference = d.reference.ifBlank { "Reference not recorded" },
                collectionBook = if (d.reference.contains("Quran", true)) "Al-Quran" else "Hisn al-Muslim / Hadith",
                gradingOrTafsir = "Supplication citation recorded in catalog",
                publisherName = if (d.reference.contains("Quran", true)) "Quran.com" else "Sunnah.com",
                sourceUrl = if (d.reference.contains("Quran", true)) "https://quran.com" else "https://sunnah.com/hisn",
                defaultStatus = if (d.reference.isBlank()) VerificationStatus.UNVERIFIED else VerificationStatus.PENDING_REVIEW
            )
        }

        val articleEntries = RuqyahAndArticlesCatalog.articles.map { a ->
            ContentSourceMeta(
                contentId = a.id,
                domain = ContentDomain.ARTICLE,
                titleBn = a.titleBn,
                titleEn = a.titleEn,
                primaryReference = a.references.ifBlank { "Reference not recorded" },
                collectionBook = a.categoryEn,
                gradingOrTafsir = "Educational Islamic article with listed references",
                publisherName = "Quran.com / Sunnah.com",
                sourceUrl = "https://quran.com",
                defaultStatus = if (a.references.isBlank()) VerificationStatus.UNVERIFIED else VerificationStatus.PENDING_REVIEW
            )
        }

        fiqhSourceEntries + hadithEntries + duaEntries + articleEntries + quranEntries
    }

    fun resolveForItem(
        contentId: String,
        domain: ContentDomain,
        titleBn: String,
        titleEn: String,
        rawReference: String
    ): ContentSourceMeta {
        registryEntries.firstOrNull { it.contentId == contentId }?.let { return it }

        if (domain == ContentDomain.QURAN && contentId.startsWith("ayah_")) {
            val parts = contentId.removePrefix("ayah_").split("_")
            val s = parts.getOrNull(0)?.toIntOrNull() ?: 1
            val a = parts.getOrNull(1)?.toIntOrNull() ?: 1
            return ContentSourceMeta(
                contentId = contentId,
                domain = ContentDomain.QURAN,
                titleBn = titleBn,
                titleEn = titleEn,
                primaryReference = "Al-Quran $s:$a",
                collectionBook = "Mushaf Uthmani / Al-Quran Cloud Edition",
                gradingOrTafsir = "Original Arabic script + BN/EN translations",
                publisherName = "Quran.com",
                sourceUrl = "https://quran.com/$s/$a",
                defaultStatus = VerificationStatus.PENDING_REVIEW
            )
        }

        val hasRef = rawReference.isNotBlank()
        return ContentSourceMeta(
            contentId = contentId,
            domain = domain,
            titleBn = titleBn,
            titleEn = titleEn,
            primaryReference = if (hasRef) rawReference else "No primary source recorded yet",
            collectionBook = if (hasRef) rawReference.substringBefore(",").trim() else "Unassigned",
            gradingOrTafsir = if (hasRef) "Listed in item metadata — awaiting scholar/editorial check" else "Needs source verification",
            publisherName = if (rawReference.contains("Quran", true)) "Quran.com" else "Sunnah.com",
            sourceUrl = buildSunnahUrl(rawReference),
            defaultStatus = if (hasRef) VerificationStatus.PENDING_REVIEW else VerificationStatus.UNVERIFIED
        )
    }

    private fun buildSunnahUrl(reference: String): String {
        val bukhari = Regex("Bukhari\\s+(\\d+)", RegexOption.IGNORE_CASE).find(reference)?.groupValues?.get(1)
        if (bukhari != null) return "https://sunnah.com/bukhari:$bukhari"
        val muslim = Regex("Muslim\\s+(\\d+)", RegexOption.IGNORE_CASE).find(reference)?.groupValues?.get(1)
        if (muslim != null) return "https://sunnah.com/muslim:$muslim"
        val tirmidhi = Regex("Tirmidhi\\s+(\\d+)", RegexOption.IGNORE_CASE).find(reference)?.groupValues?.get(1)
        if (tirmidhi != null) return "https://sunnah.com/tirmidhi:$tirmidhi"
        val abudawud = Regex("Abu Dawud\\s+(\\d+)", RegexOption.IGNORE_CASE).find(reference)?.groupValues?.get(1)
        if (abudawud != null) return "https://sunnah.com/abudawud:$abudawud"
        val quranRef = Regex("(\\d{1,3}):(\\d{1,3})").find(reference)
        if (quranRef != null) return "https://quran.com/${quranRef.groupValues[1]}/${quranRef.groupValues[2]}"
        return "https://sunnah.com"
    }
}
