package com.example.data.verified

object HadithAndLessonsStoriesCatalog {
    val stories: List<IslamicStory> = listOf(
        // ==================== 5. HADITH STORIES (7 Verified Stories from Sahihain) ====================
        IslamicStory(
            storyId = "hadith_three_men_cave",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 1,
            titleBn = "গুহায় আটকে পড়া তিন ব্যক্তি ও নেক আমলের ওসিলা",
            titleEn = "Three Men in the Cave: Saved by Sincere Deeds",
            descriptionBn = "পাথরের নিচে আটকা পড়া তিন ব্যক্তির পিতামাতার সেবা, পাপবর্জন ও আমানত রক্ষার বিখ্যাত হাদিস।",
            descriptionEn = "Three men trapped by a boulder called on Allah through their purest deeds.",
            introBn = "সহিহ বুখারি ও মুসলিমের অন্যতম বিখ্যাত শিক্ষণীয় হাদিস, যা শেখায় নিঃস্বার্থ নেক আমল চরম বিপদে কীভাবে মুক্তির পথ খুলে দেয়।",
            introEn = "One of the most famous parables in Sahihayn showing how deeds done purely for Allah rescue us in hardship.",
            fullStoryBn = "পূর্ববর্তী যুগে তিন ব্যক্তি বৃষ্টির কারণে একটি গুহায় আশ্রয় নেয়, হঠাৎ পাহাড় থেকে বিশাল পাথর গড়িয়ে গুহার মুখ বন্ধ হয়ে যায়। তাঁরা বুঝলেন, একমাত্র একনিষ্ঠ নেক আমলের ওসিলায় আল্লাহকে ডাকা ছাড়া বের হওয়ার আর কোনো উপায় নেই। প্রথমজন মা-বাবার খেদমতের ঘটনা তুলে ধরে দোয়া করলে পাথর কিছুটা সরে। দ্বিতীয়জন হাতের নাগালে পেয়েও আল্লাহর ভয়ে ব্যভিচার থেকে বিরত থাকার ঘটনা বললে পাথর আরও সরে। তৃতীয়জন এক মজুরের পাওনা মজুরি বছরের পর বছর বিনিয়োগ করে বহুগুণ বাড়িয়ে ফিরিয়ে দেওয়ার কথা উল্লেখ করে দোয়া করলে পাথর সম্পূর্ণ সরে যায় এবং তাঁরা নিরাপদে বের হয়ে আসেন।",
            fullStoryEn = "Three travelers sheltered in a cave when a massive boulder rolled across its entrance. Knowing no human could save them, each appealed to Allah through one deed done purely for His sake: honoring elderly parents before one's own children, turning away from temptation purely out of fear of Allah, and honestly investing an unpaid laborer's wages and returning the multiplied flock years later. Step by step, the boulder moved until they walked free.",
            arabicOriginalText = "اللَّهُمَّ إِنْ كُنْتَ تَعْلَمُ أَنِّي فَعَلْتُ ذَٰلِكَ ابْتِغَاءَ وَجْهِكَ فَفَرِّجْ عَنَّا",
            translationBn = "হে আল্লাহ! আপনি যদি জানেন যে আমি কাজটি কেবল আপনার সন্তুষ্টির জন্যই করেছিলাম, তবে আমাদের এ বিপদ দূর করে দিন।",
            translationEn = "O Allah, if You know that I did that solely seeking Your Countenance, then relieve us of our distress.",
            narratorName = "আবদুল্লাহ ইবনে উমর (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ২২৭২ ও ৩৪৬৫, সহিহ মুসলিম ২৭৪৩",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "পিতামাতার সেবা করা আল্লাহর সন্তুষ্টি ও বিপদমুক্তির অন্যতম শ্রেষ্ঠ মাধ্যম।",
                "ক্ষমতা থাকা সত্ত্বেও আল্লাহর ভয়ে গোপন পাপ থেকে ফিরে আসা বিরাট ঈমানের পরিচয়।",
                "শ্রমিকের ন্যায্য পাওনা ও আমানত রক্ষা করলে আল্লাহ বরকত দান করেন।"
            ),
            lessonsEn = listOf(
                "Honoring parents opens doors of relief in life's darkest moments.",
                "Refraining from sin solely out of fear of Allah is a priceless treasure.",
                "Honesty with workers' wages and trusts earns Allah's help."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 2272, 3465; Sahih Muslim 2743"
        ),
        IslamicStory(
            storyId = "hadith_kindness_animal",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 2,
            titleBn = "পিপাসার্ত প্রাণীকে পানি পান করিয়ে ক্ষমা লাভ",
            titleEn = "Mercy to a Thirsty Creature Brings Forgiveness",
            descriptionBn = "প্রতিটি প্রাণবন্ত সৃষ্টিকে দয়া ও সাহায্য করার মাধ্যমে আল্লাহর ক্ষমা ও সওয়াব লাভ।",
            descriptionEn = "Authentic Hadith teaching that compassion to any living being carries reward.",
            introBn = "ইসলামে কেবল মানুষের প্রতি নয়, প্রতিটি প্রাণীর প্রতিও দয়া দেখানো ইবাদতের অন্তর্ভুক্ত।",
            introEn = "Compassion toward even humble creatures can earn Allah's mercy and pardon.",
            fullStoryBn = "রাসূলুল্লাহ ﷺ বর্ণনা করেন, পূর্ববর্তী যুগে এক পাপী পথিক বা পাপিষ্ঠা নারী প্রচণ্ড তৃষ্ণার্ত অবস্থায় কূপ থেকে পানি পান করে উপরে উঠে দেখেন একটি তৃষ্ণার্ত কুকুর তৃষ্ণায় ভেজা মাটি চাটছে। প্রাণীর কষ্টে ব্যথিত হয়ে তিনি আবার কূপে নেমে নিজের জুতায় করে পানি তুলে সেটিকে পান করান। আল্লাহ তাআলা তাঁর এই নিঃস্বার্থ দয়ার কদর করে তাঁর সমস্ত গুনাহ ক্ষমা করে দেন। সাহাবীগণ বিস্মিত হয়ে জিজ্ঞেস করলে নবীজি ﷺ বললেন: 'প্রতিটি প্রাণবন্ত সৃষ্টিকে দয়া প্রদর্শনে সওয়াব রয়েছে।'",
            fullStoryEn = "The Prophet ﷺ narrated that a person climbed down a well to quench their severe thirst and then saw a panting dog licking mud from thirst. Moved by pity, they descended again, filled their leather shoe with water, and gave the dog to drink—so Allah appreciated that mercy and forgave their sins. When Companions asked if animals bring reward, he replied: 'In every living creature there is reward' (Bukhari 2466, 3467).",
            arabicOriginalText = "فِي كُلِّ كَبِدٍ رَطْبَةٍ أَجْرٌ",
            translationBn = "প্রতিটি প্রাণবন্ত সৃষ্টিকে (পানি ও দয়া) প্রদানে সওয়াব রয়েছে।",
            translationEn = "There is a reward for serving any living creature.",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ২৩৬৩, ২৪৬৬ ও ৩৪৬৭, সহিহ মুসলিম ২২৪৪ ও ২২৪৫",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "দয়া ও মানবিকতার একটি আন্তরিক কাজ জীবনের গুনাহ মাফের কারণ হতে পারে।",
                "পশুপাখি ও প্রকৃতির প্রতি নিষ্ঠুরতা পরিহার করে দয়াশীল হওয়া ইসলামের শিক্ষা।",
                "আল্লাহর রহমত থেকে কোনো পাপীরই নিরাশ হওয়া উচিত নয়।"
            ),
            lessonsEn = listOf(
                "One sincere act of mercy can invite Allah's forgiveness.",
                "Kindness to animals is a genuine act of worship.",
                "Never judge others or despair of Allah's mercy."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 2363, 2466, 3467; Sahih Muslim 2244, 2245"
        ),
        IslamicStory(
            storyId = "hadith_status_mother",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 3,
            titleBn = "মা-বাবার মর্যাদা: মায়ের অগ্রাধিকার তিনগুণ",
            titleEn = "Highest Honor of Parents: The Mother Three Times",
            descriptionBn = "সর্বোত্তম সদ্ব্যবহারের অধিকারী কে—এক সাহাবীর প্রশ্নে রাসূলুল্লাহ ﷺ-এর চিরন্তন উত্তর।",
            descriptionEn = "Who deserves our best companionship? The Prophet's threefold answer honoring the mother.",
            introBn = "পরিবারে ও জীবনে সর্বাধিক সদ্ব্যবহার পাওয়ার যোগ্য কারা—এই হাদিস তা সুস্পষ্ট করে দিয়েছে।",
            introEn = "Among all people on earth, parents—and especially the mother—hold the foremost right to our kindness.",
            fullStoryBn = "এক ব্যক্তি রাসূলুল্লাহ ﷺ-এর নিকট এসে জিজ্ঞেস করলেন: 'হে আল্লাহর রাসূল! মানুষের মধ্যে আমার কাছ থেকে সর্বোত্তম সদ্ব্যবহার ও সাহচর্য পাওয়ার সবচেয়ে বেশি অধিকার কার?' নবীজি ﷺ বললেন: 'তোমার মায়ের।' তিনি আবার জিজ্ঞেস করলেন: 'তারপর কার?' নবীজি ﷺ বললেন: 'তোমার মায়ের।' তৃতীয়বারও একই প্রশ্ন করলে উত্তর এলো: 'তোমার মায়ের।' চতুর্থবার জিজ্ঞেস করলে বললেন: 'অতঃপর তোমার পিতার।' এ হাদিস দ্বারা মায়ের ত্যাগ ও পিতার মর্যাদা উভয়ই সুপ্রতিষ্ঠিত হয়েছে।",
            fullStoryEn = "A man asked the Prophet ﷺ: 'Who is most deserving of my good companionship?' He replied: 'Your mother.' The man asked: 'Then who?' 'Your mother.' 'Then who?' 'Your mother.' When asked a fourth time, the Prophet ﷺ replied: 'Then your father' (Bukhari 5971, Muslim 2548).",
            arabicOriginalText = "قَالَ: أُمُّكَ، قَالَ: ثُمَّ مَنْ؟ قَالَ: أُمُّكَ، قَالَ: ثُمَّ مَنْ؟ قَالَ: أُمُّكَ، قَالَ: ثُمَّ مَنْ؟ قَالَ: أَبُوكَ",
            translationBn = "তিনি বললেন, 'তোমার মা।' জিজ্ঞেস করলেন, 'তারপর কে?' বললেন, 'তোমার মা।' জিজ্ঞেস করলেন, 'তারপর কে?' বললেন, 'তোমার মা।' জিজ্ঞেস করলেন, 'তারপর কে?' বললেন, 'তোমার বাবা।'",
            translationEn = "He said, 'Your mother.' He asked, 'Then who?' He said, 'Your mother.' He asked, 'Then who?' He said, 'Your mother.' He asked, 'Then who?' He said, 'Then your father.'",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৫৯৭১, সহিহ মুসলিম ২৫৪৮",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "গর্ভধারণ, লালন-পালন ও কষ্টের কারণে মায়ের সেবাকে ইসলাম সর্বোচ্চ মর্যাদা দিয়েছে।",
                "মা ও বাবার প্রতি নম্র ভাষা, সময় ও সেবা নিশ্চিত করা সন্তানের প্রধান কর্তব্য।",
                "পিতামাতার সন্তুষ্টিতে আল্লাহর সন্তুষ্টি নিহিত।"
            ),
            lessonsEn = listOf(
                "A mother's sacrifice earns threefold priority in love and service.",
                "Parents deserve consistent gentleness, respect, and care.",
                "Pleasing parents rightly brings Allah's pleasure."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 5971; Sahih Muslim 2548"
        ),
        IslamicStory(
            storyId = "hadith_mosque_caretaker",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 4,
            titleBn = "মসজিদ পরিচ্ছন্নকারী নারীর প্রতি নবীজি ﷺ-এর সম্মান",
            titleEn = "Honor of the Woman Who Cleaned the Mosque",
            descriptionBn = "নীরব সেবিকার মৃত্যুতে নবীজি ﷺ-এর কবর জিয়ারত ও জানাজা আদায়ের অনুপম ঘটনা।",
            descriptionEn = "How the Prophet ﷺ honored a humble mosque caretaker by praying at her grave.",
            introBn = "সমাজের চোখে নগণ্য হলেও আল্লাহর ঘরে নীরব সেবা প্রদানকারী মানুষের মর্যাদা রাসূলুল্লাহ ﷺ-এর কাছে ছিল অনেক উঁচুতে।",
            introEn = "Quiet service to the House of Allah carries immense dignity even if society overlooks it.",
            fullStoryBn = "মসজিদে নববী ঝাড়ু দিতেন একজন দরিদ্র মহিলা (অন্য বর্ণনায় যুবক)। কয়েক দিন তাঁকে না দেখে রাসূলুল্লাহ ﷺ খোঁজ নিলে সাহাবীগণ জানালেন যে তিনি রাতে ইন্তেকাল করেছেন এবং আপনাকে না জাগিয়ে দাফন করে দিয়েছেন। নবীজি ﷺ অনুযোগ করে বললেন: 'তোমরা আমাকে জানালে না কেন? আমাকে তাঁর কবর দেখিয়ে দাও।' এরপর তিনি সাহাবীদের সাথে তাঁর কবরের কাছে গিয়ে সারিবদ্ধ হয়ে তাঁর জন্য জানাজার নামাজ ও দোয়া আদায় করেন।",
            fullStoryEn = "A humble woman used to clean Masjid an-Nabawi. Noticing her absence, the Prophet ﷺ asked about her and learned she had died and been buried at night while others thought it trivial to wake him. He said: 'Why did you not inform me? Show me her grave.' He went to her grave and led the funeral prayer for her (Bukhari 458, Muslim 956).",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৪৫৮ ও ১৩৩৭, সহিহ মুসলিম ৯৫৬",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "পেশা বা সামাজিক অবস্থান দিয়ে নয়, আল্লাহ ও রাসূলের ﷺ ভালোবাসা অর্জিত হয় একনিষ্ঠ খিদমতের মাধ্যমে।",
                "মসজিদ পরিষ্কার-পরিচ্ছন্ন রাখা অত্যন্ত ফজিলতপূর্ণ আমল।",
                "নেতৃত্বের উচিত সমাজের সাধারণ ও পরিশ্রমী মানুষেরও খোঁজখবর রাখা।"
            ),
            lessonsEn = listOf(
                "Never underestimate quiet service; Allah values sincere care of His mosques.",
                "Every community member deserves dignity and remembrance.",
                "True leaders notice and honor humble servants."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 458, 1337; Sahih Muslim 956"
        ),
        IslamicStory(
            storyId = "hadith_truthfulness",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 5,
            titleBn = "সত্যবাদিতার পথ জান্নাত ও মিথ্যার পরিণাম",
            titleEn = "Truthfulness Guides to Paradise",
            descriptionBn = "সত্য বলার অভ্যাস মানুষকে পুণ্য ও জান্নাতে পৌঁছে দেয়, আর মিথ্যা ডাকে ধ্বংসের দিকে।",
            descriptionEn = "Prophetic guidance on why honesty transforms character toward Jannah.",
            introBn = "চরিত্র গঠনের মূল ভিত্তি হলো সত্যবাদিতা; ছোট মিথ্যাও ধীরে ধীরে মানুষকে পাপের গভীরে নিয়ে যায়।",
            introEn = "Truthfulness is the root of righteousness, while habitual lying erodes faith and integrity.",
            fullStoryBn = "রাসূলুল্লাহ ﷺ স্পষ্ট সতর্কবাণী উচ্চারণ করে বলেন: মানুষ যখন নিয়মিত সত্য বলে ও সত্যের অন্বেষণে থাকে, তখন আল্লাহর দরবারে তাকে 'সিদ্দিক' (সত্যনিষ্ঠ) হিসেবে লিপিবদ্ধ করা হয়—আর সত্য পুণ্যের দিকে ও পুণ্য জান্নাতের দিকে পরিচালিত করে। অপরদিকে মানুষ যখন মিথ্যা বলতে অভ্যস্ত হয়ে পড়ে, তখন মিথ্যা তাকে পাপাচারের দিকে এবং পাপাচার জাহান্নামের দিকে নিয়ে যায়।",
            fullStoryEn = "The Prophet ﷺ taught that persisting in truthfulness leads to righteousness, and righteousness leads to Paradise until one is recorded with Allah as completely truthful (Siddiq). Conversely, persisting in lying leads to wickedness and ultimately to Hellfire (Bukhari 6094, Muslim 2607).",
            arabicOriginalText = "إِنَّ الصِّدْقَ يَهْدِي إِلَى الْبِرِّ، وَإِنَّ الْبِرَّ يَهْدِي إِلَى الْجَنَّةِ",
            translationBn = "নিশ্চয়ই সত্যবাদিতা পুণ্যের পথ দেখায়, আর পুণ্য জান্নাতের পথ দেখায়।",
            translationEn = "Indeed, truthfulness leads to righteousness, and righteousness leads to Paradise.",
            narratorName = "আবদুল্লাহ ইবনে মাসউদ (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৬০৯৪, সহিহ মুসলিম ২৬০৭",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "কথায়, ব্যবসায়, পরীক্ষায় এবং পারিবারিক জীবনে সর্বদা সত্য বলা।",
                "ক্ষতির ভয়েও মিথ্যার আশ্রয় না নেওয়া—সত্যতেই আল্লাহর সাহায্য থাকে।",
                "সন্তানদের ছোটবেলা থেকেই সত্যবাদী হতে উৎসাহিত করা।"
            ),
            lessonsEn = listOf(
                "Practice honesty in speech, trade, and everyday promises.",
                "Never normalize 'harmless' lies.",
                "Consistent truthfulness transforms a believer's heart."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 6094; Sahih Muslim 2607"
        ),
        IslamicStory(
            storyId = "hadith_true_wealth",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 6,
            titleBn = "প্রকৃত ধনী কে? অন্তরের প্রাচুর্যের শিক্ষা",
            titleEn = "True Richness Is Contentment of the Soul",
            descriptionBn = "অর্থ-বিত্তের প্রাচুর্য নয়, বরং অল্পে তুষ্টি ও মনের প্রশান্তিই প্রকৃত সচ্ছলতা।",
            descriptionEn = "Why true wealth lies in a contented heart rather than overflowing possessions.",
            introBn = "দুনিয়ায় অঢেল সম্পদ থেকেও অনেকে অতৃপ্ত থাকে, অথচ অল্পে তুষ্ট মানুষ সুখী জীবনযাপন করে।",
            introEn = "The Prophet ﷺ redefined success away from materialism toward inner contentment.",
            fullStoryBn = "মানুষ সাধারণত বাড়ি-গাড়ি ও টাকার স্তূপকে ধনসম্পদ মনে করে। কিন্তু রাসূলুল্লাহ ﷺ মানুষের দৃষ্টিভঙ্গি সংশোধন করে ঘোষণা করেন: 'আসবাবপত্র বা ধনসম্পদের আধিক্যের নাম প্রকৃত ধনাঢ্যতা নয়; বরং প্রকৃত ধনাঢ্যতা হলো অন্তরের প্রাচুর্য (অল্পে তুষ্টি ও তৃপ্ত হৃদয়)।' (সহিহ বুখারি ৬৪৪৬)। আল্লাহর বণ্টনে সন্তুষ্ট ব্যক্তি লোভ ও দুশ্চিন্তা থেকে মুক্ত থাকে।",
            fullStoryEn = "Correcting common materialism, the Prophet ﷺ declared: 'Wealth is not having many possessions; rather, true wealth is richness of the soul' (Bukhari 6446, Muslim 1051). A grateful heart finds peace free from endless greed.",
            arabicOriginalText = "لَيْسَ الْغِنَى عَنْ كَثْرَةِ الْعَرَضِ، وَلَٰكِنَّ الْغِنَى غِنَى النَّفْسِ",
            translationBn = "প্রকৃত সচ্ছলতা অর্থ-সামগ্রীর আধিক্যের নাম নয়; বরং প্রকৃত সচ্ছলতা হলো অন্তরের প্রাচুর্য (তুষ্টি)।",
            translationEn = "Richness is not having many belongings; rather, true richness is the richness of the soul (contentment).",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৬৪৪৬, সহিহ মুসলিম ১০৫১",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "পরিশ্রম ও বৈধ উপার্জনের পাশাপাশি আল্লাহর বণ্টনে সন্তুষ্ট (কানাআত) থাকা।",
                "অতিরিক্ত লোভ মানুষের মানসিক শান্তি নষ্ট করে দেয়।",
                "শোকরগোজার অন্তরই দুনিয়ার সবচেয়ে বড় সম্পদ।"
            ),
            lessonsEn = listOf(
                "Cultivate gratitude and contentment alongside lawful effort.",
                "Greed brings anxiety while contentment brings freedom.",
                "Inner peace outlasts material accumulation."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 6446; Sahih Muslim 1051"
        ),
        IslamicStory(
            storyId = "hadith_anger_control",
            categoryId = StoryCategoryId.HADITH_STORIES,
            storyNumber = 7,
            titleBn = "রাগ নিয়ন্ত্রণ ও প্রকৃত বীরত্বের শিক্ষা",
            titleEn = "True Strength: Mastering Yourself in Anger",
            descriptionBn = "কুস্তিতে জয়ী হওয়া নয়, বরং রাগের সময় নিজেকে সংযত রাখাই প্রকৃত শক্তিশালী হওয়া।",
            descriptionEn = "The Prophet's lesson that self-restraint during anger is greater than physical power.",
            introBn = "রাগের বশে মানুষ বহু সম্পর্ক, আমল ও শান্তি নষ্ট করে ফেলে—তাই নবীজি ﷺ রাগ দমনের ওপর জোর দিয়েছেন।",
            introEn = "Unchecked anger destroys relationships and deeds; Islam teaches self-mastery as real strength.",
            fullStoryBn = "এক সাহাবী উপদেশ চাইলে নবীজি ﷺ বারবার বলেন 'লা তাগদাব'—রাগ করো না (বুখারি ৬১১৬)। আর অন্য হাদিসে তিনি শক্তিশালী মানুষের সংজ্ঞা বদলে দিয়ে বলেন: 'যে কুস্তিতে অন্যকে পরাজিত করে সে প্রকৃত শক্তিশালী নয়; বরং প্রকৃত শক্তিশালী তো সেই ব্যক্তি, যে রাগের মুহূর্তে নিজেকে নিয়ন্ত্রণ করতে পারে।' (বুখারি ৬১১৪)।",
            fullStoryEn = "While one man repeatedly received the counsel 'Do not get angry' (Bukhari 6116), the Prophet ﷺ taught everyone: 'The strong person is not the one who overcomes others in wrestling; rather, the truly strong one is he who controls himself when angry' (Bukhari 6114, Muslim 2609).",
            arabicOriginalText = "لَيْسَ الشَّدِيدُ بِالصُّرَعَةِ، إِنَّمَا الشَّدِيدُ الَّذِي يَمْلِكُ نَفْسَهُ عِنْدَ الْغَضَبِ",
            translationBn = "কুস্তিতে অন্যকে পরাজিতকারী ব্যক্তি প্রকৃত শক্তিশালী নয়; বরং প্রকৃত শক্তিশালী সে-ই, যে রাগের সময় নিজেকে নিয়ন্ত্রণ করতে পারে।",
            translationEn = "The strong one is not the one who overcomes people by strength, but the one who controls himself while in anger.",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৬১১৪, সহিহ মুসলিম ২৬০৯",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "রাগ আসলে 'আউযুবিল্লাহি মিনাশ শাইতানির রাজিম' পড়া, চুপ থাকা ও অবস্থান পরিবর্তন (বসে বা শুয়ে পড়া) সুন্নাহ।",
                "আত্মনিয়ন্ত্রণ শারীরিক শক্তির চেয়ে অনেক বড় বীরত্ব।",
                "রাগের মুহূর্তের সিদ্ধান্ত ও কটু কথা পরিহার করে সংযমী হওয়া।"
            ),
            lessonsEn = listOf(
                "Seek refuge in Allah, stay silent, and pause before reacting in anger.",
                "Emotional self-mastery is far nobler than physical force.",
                "Patience in moments of tension preserves family and community peace."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 6114; Sahih Muslim 2609"
        ),

        // ==================== 7. PARADISE & HELL (6 Verified Accounts) ====================
        IslamicStory(
            storyId = "hereafter_paradise_unseen",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 1,
            titleBn = "জান্নাতের অকল্পনীয় নিয়ামত — যা চোখ দেখেনি",
            titleEn = "Unimaginable Bliss of Paradise (Jannah)",
            descriptionBn = "কুদসি হাদিস ও সূরা সাজদায় বর্ণিত জান্নাতের সেই নিয়ামত, যা মানুষের কল্পনারও অতীত।",
            descriptionEn = "Hadith Qudsi & Quranic promise of blessings no eye has seen nor heart imagined.",
            introBn = "আল্লাহ তাআলা তাঁর নেককার বান্দাদের জন্য এমন জান্নাত প্রস্তুত রেখেছেন, যার সৌন্দর্য মানুষের কল্পনাশক্তির বাইরে।",
            introEn = "Allah has prepared for His righteous servants joys beyond anything human imagination can conceive.",
            fullStoryBn = "হাদিসে কুদসিতে রাসূলুল্লাহ ﷺ বলেন, আল্লাহ তাআলা ঘোষণা করেছেন: 'আমি আমার নেককার বান্দাদের জন্য এমন নিয়ামত প্রস্তুত করে রেখেছি—যা কোনো চোখ কখনো দেখেনি, কোনো কান কখনো শোনেনি এবং কোনো মানুষের অন্তরেও কখনো তা কল্পিত হয়নি।' এরপর নবীজি ﷺ সূরা আস-সাজদার ১৭ নম্বর আয়াত তিলাওয়াত করেন (সহিহ বুখারি ৩২৪৪, মুসলিম ২৮২৪)। সেখানে আর কোনো ভয়, ক্লান্তি, রোগ বা দুঃখ থাকবে না।",
            fullStoryEn = "In a Hadith Qudsi, Allah says: 'I have prepared for My righteous servants what no eye has seen, no ear has heard, and what has never occurred to the human heart.' Then the Prophet ﷺ recited Quran 32:17 (Bukhari 3244, Muslim 2824).",
            arabicOriginalText = "فَلَا تَعْلَمُ نَفْسٌ مَّا أُخْفِيَ لَهُم مِّن قُرَّةِ أَعْيُنٍ جَزَاءً بِمَا كَانُوا يَعْمَلُونَ",
            translationBn = "সুতরাং কোনো মানুষই জানে না তাদের কৃতকর্মের প্রতিদানস্বরূপ চোখ জুড়ানো কী নিয়ামত তাদের জন্য গোপন রাখা হয়েছে।",
            translationEn = "And no soul knows what has been hidden for them of comfort for eyes as reward for what they used to do.",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি, সহিহ মুসলিম ও আল-কুরআন",
            hadithNumber = "সহিহ বুখারি ৩২৪৪, সহিহ মুসলিম ২৮২৪",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (হাদিসে কুদসি ও কুরআন)",
            quranSurah = "সূরা আস-সাজদা (৩২:১৭)",
            quranAyahReference = "৩২:১৭",
            lessonsBn = listOf(
                "দুনিয়ার ক্ষণস্থায়ী কষ্টের বিপরীতে জান্নাতের শান্তি চিরস্থায়ী ও অকল্পনীয়।",
                "তাহাজ্জুদ ও গোপন নেক আমল বান্দাকে জান্নাতের বিশেষ পুরস্কারের উপযুক্ত করে।",
                "প্রতিটি নেক কাজে ইখলাস ও উৎসাহ নিয়ে অগ্রসর হওয়া।"
            ),
            lessonsEn = listOf(
                "Temporary earthly struggles fade beside eternal blessings in Jannah.",
                "Quiet acts of devotion earn hidden treasures from Allah.",
                "Strive toward Paradise with hope and sincerity."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Quran 32:17; Sahih al-Bukhari 3244; Sahih Muslim 2824"
        ),
        IslamicStory(
            storyId = "hereafter_seeing_allah",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 2,
            titleBn = "জান্নাতে আল্লাহ তাআলার দর্শন — সর্বোচ্চ নিয়ামত",
            titleEn = "Beholding Allah in Paradise: The Greatest Reward",
            descriptionBn = "পূর্ণিমার চাঁদের মতো নির্বিঘ্নে জান্নাতিগণ তাঁদের রবকে দর্শন করবেন—সাহিহ হাদিস।",
            descriptionEn = "The supreme blessing of Paradise: seeing Allah clearly with joy and peace.",
            introBn = "জান্নাতের সকল বাগান ও নিয়ামতের চেয়েও শ্রেষ্ঠ পুরস্কার হলো আল্লাহ তাআলার দীদার বা দর্শন লাভ।",
            introEn = "Above all delights of Paradise, nothing equals beholding the Countenance of Allah.",
            fullStoryBn = "এক রাতে সাহাবীগণ পূর্ণিমার চাঁদ দেখছিলেন, তখন রাসূলুল্লাহ ﷺ বললেন: 'নিশ্চয়ই তোমরা যেভাবে এই পূর্ণিমার চাঁদকে কোনো ভিড় ও কষ্ট ছাড়াই স্পষ্ট দেখছো, তেমনিভাবে কিয়ামতের দিন (জান্নাতে) তোমরা তোমাদের রবকে দেখবে।' (বুখারি ৫৫৪)। আর সুহাইব (রা.) থেকে সহিহ মুসলিমে বর্ণিত হয়েছে, জান্নাতিরা জান্নাতে প্রবেশ করার পর আল্লাহ পর্দা সরিয়ে দেবেন; তখন আল্লাহর দর্শনের চেয়ে প্রিয় আর কোনো নিয়ামতই তাঁদের কাছে মনে হবে না (সহিহ মুসলিম ১৮১)।",
            fullStoryEn = "Looking at a full moon on a clear night, the Prophet ﷺ told his Companions: 'Indeed, you will see your Lord just as you see this moon, with no difficulty in seeing Him' (Bukhari 554). Sahih Muslim (181) adds that once the veil is lifted in Paradise, nothing ever given to the believers will be more beloved than gazing upon their Lord.",
            arabicOriginalText = "وُجُوهٌ يَوْمَئِذٍ نَّاضِرَةٌ إِلَىٰ رَبِّهَا نَاظِرَةٌ",
            translationBn = "সেদিন বহু মুখমণ্ডল হবে উজ্জ্বল-প্রফুল্ল, তারা তাদের রবের দিকে তাকিয়ে থাকবে।",
            translationEn = "[Some] faces, that Day, will be radiant, looking at their Lord.",
            narratorName = "জারীর ইবনে আবদুল্লাহ (রা.) ও সুহাইব (রা.)",
            referenceBook = "সহিহ আল-বুখারি, সহিহ মুসলিম ও আল-কুরআন",
            hadithNumber = "সহিহ বুখারি ৫৫৪ ও ৭৪৩৪, সহিহ মুসলিম ১৮১ ও ৬৩৩",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            quranSurah = "সূরা আল-কিয়ামা (৭৫:২২-২৩)",
            quranAyahReference = "৭৫:২২-২৩",
            lessonsBn = listOf(
                "ফজর ও আসরের নামাজ যথাযথ আদায় করা এই মহাসৌভাগ্যের কারণ (বুখারি ৫৫৪)।",
                "মুমিনের সর্বোচ্চ লক্ষ্য কেবল হুর বা বাগান নয়, বরং আল্লাহর সন্তুষ্টি ও দীদার।",
                "সৎ জীবন ও তাওহীদই হৃদয়কে আল্লাহর নৈকট্যের উপযোগী করে।"
            ),
            lessonsEn = listOf(
                "Guarding Fajr and Asr prayers leads toward this ultimate honor (Bukhari 554).",
                "The highest aim of a believer is Allah's pleasure and nearness.",
                "Pure faith prepares the heart for eternal joy."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Quran 75:22-23; Sahih al-Bukhari 554; Sahih Muslim 181"
        ),
        IslamicStory(
            storyId = "hereafter_last_man_jannah",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 3,
            titleBn = "সর্বশেষ জান্নাতে প্রবেশকারী ব্যক্তির বিস্ময়কর ঘটনা",
            titleEn = "The Last Person to Enter Paradise",
            descriptionBn = "সর্বনিম্ন মর্যাদার জান্নাতিকেও আল্লাহ দুনিয়ার দশগুণ রাজত্ব দান করবেন।",
            descriptionEn = "Even the very last person admitted to Paradise receives ten times the world.",
            introBn = "আল্লাহ তাআলার দানশীলতা কত বিশাল, তা বোঝাতে নবীজি ﷺ সর্বশেষ জান্নাতে প্রবেশকারী ব্যক্তির ঘটনা শুনিয়েছেন।",
            introEn = "The Prophet ﷺ described the last soul leaving the Fire and entering Jannah to show Allah's boundless generosity.",
            fullStoryBn = "আবদুল্লাহ ইবনে মাসউদ (রা.) বর্ণনা করেন, রাসূলুল্লাহ ﷺ বলেছেন: জান্নাতে সর্বশেষ প্রবেশকারী ব্যক্তি সিরাতের ওপর হামাগুড়ি দিয়ে চলতে চলতে এবং আগুন থেকে মুক্তি পেয়ে জান্নাতের দিকে অগ্রসর হবেন। যখন আল্লাহ তাঁকে বলবেন 'যাও, জান্নাতে প্রবেশ করো', তিনি দেখবেন জান্নাত যেন পরিপূর্ণ। তিনবার ফিরে এসে বলার পর আল্লাহ বলবেন: 'তোমার জন্য থাকল দুনিয়ার সমান এবং তার দশগুণ বিশাল রাজত্ব।' তখন তিনি বিস্ময়ে বলবেন: 'হে রব! আপনি সকল রাজাধিরাজ হয়ে কি আমার সাথে রসিকতা করছেন?' একথা বর্ণনা করে রাসূলুল্লাহ ﷺ নিজেও এমনভাবে হেসেছিলেন যে তাঁর মাড়ির দাঁত দেখা গিয়েছিল।",
            fullStoryEn = "The Prophet ﷺ told of the very last person to emerge from punishment and reach Paradise. After believing Jannah looked full, Allah tells him: 'Enter Paradise, for you shall have the like of the entire world and ten times as much!' Astonished, the man cries, 'Do You mock me while You are the King?'—at which the Prophet ﷺ smiled broadly (Bukhari 6571, Muslim 186).",
            narratorName = "আবদুল্লাহ ইবনে মাসউদ (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৬৫৭১ ও ৭৫১১, সহিহ মুসলিম ১৮৬",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "তাওহীদ নিয়ে মৃত্যুবরণ করলে মুমিন শেষ পর্যন্ত আল্লাহর রহমতে মুক্তি লাভ করবে।",
                "জান্নাতের সর্বনিম্ন ব্যক্তির সম্মানও আমাদের কল্পনার চেয়ে বহুগুণ বিশাল।",
                "কখনো তাওবা ও আল্লাহর করুণার ওপর ভরসা হারানো উচিত নয়।"
            ),
            lessonsEn = listOf(
                "Pure Tawhid ultimately saves the believer by Allah's mercy.",
                "Even the smallest portion in Paradise eclipses the entire earth tenfold.",
                "Never lose hope in Allah's vastness and generosity."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 6571, 7511; Sahih Muslim 186"
        ),
        IslamicStory(
            storyId = "hereafter_mercy_salvation",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 4,
            titleBn = "কেবল আমল নয়—আল্লাহর রহমতেই জান্নাত লাভ",
            titleEn = "Entering Paradise Through Allah's Mercy",
            descriptionBn = "আমলের ওপর অহংকার বর্জন করে আল্লাহর রহমতের আশ্রয় নেওয়ার সহিহ হাদিস।",
            descriptionEn = "No one enters Jannah by deeds alone unless Allah covers them with His mercy.",
            introBn = "অনেকেই ইবাদত করে অহংকার করে বসেন; কিন্তু সহিহ হাদিসে নবীজি ﷺ আমল ও আল্লাহর রহমতের সম্পর্ক বুঝিয়েছেন।",
            introEn = "Good deeds are vital, yet salvation ultimately flows from Allah's grace and mercy.",
            fullStoryBn = "রাসূলুল্লাহ ﷺ সাহাবীদের বলেন: 'তোমাদের কেউ কেবল নিজের আমলের জোরে জান্নাতে প্রবেশ করতে পারবে না।' সাহাবীগণ জিজ্ঞেস করলেন: 'হে আল্লাহর রাসূল! আপনিও কি নয়?' তিনি বললেন: 'হ্যাঁ, আমিও নয়—তবে যদি আল্লাহ আমাকে তাঁর অনুগ্রহ ও রহমত দ্বারা আবৃত করে নেন। অতএব তোমরা মধ্যমপন্থা অবলম্বন করো, নৈকট্য অর্জনের চেষ্টা করো ও সকাল-সন্ধ্যা ইবাদতে মগ্ন থাকো।' (বুখারি ৫৬৭৩)। উল্লেখ্য, নেক আমলের দ্বারা জান্নাতের স্তর নির্ধারিত হয় (কুরআন ৩২:১৭), আর প্রবেশ হয় আল্লাহর রহমতে।",
            fullStoryEn = "The Prophet ﷺ told his Companions: 'None of you will enter Paradise by his deeds alone.' They asked: 'Not even you, Messenger of Allah?' He replied: 'Not even I, unless Allah encompasses me with His grace and mercy. So stay balanced, strive uprightly, and worship steadily' (Bukhari 5673, Muslim 2816).",
            arabicOriginalText = "لَنْ يُدْخِلَ أَحَدًا عَمَلُهُ الْجَنَّةَ، قَالُوا: وَلَا أَنْتَ يَا رَسُولَ اللَّهِ؟ قَالَ: لَا، وَلَا أَنَا، إِلَّا أَنْ يَتَغَمَّدَنِي اللَّهُ بِفَضْلٍ وَرَحْمَةٍ",
            translationBn = "তোমাদের কাউকে তার আমল জান্নাতে প্রবেশ করাবে না। তাঁরা বললেন, 'আপনাকেও না, হে আল্লাহর রাসূল?' তিনি বললেন, 'না, আমাকেও নয়—তবে যদি আল্লাহ আমাকে তাঁর অনুগ্রহ ও রহমতে ঢেকে নেন।'",
            translationEn = "No one's deeds will admit him to Paradise. They asked, 'Not even you, O Messenger of Allah?' He said, 'No, not even me, unless Allah covers me with His grace and mercy.'",
            narratorName = "আবু হুরায়রা (রা.) ও আয়েশা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৫৬৭৩ ও ৬৪৬৩, সহিহ মুসলিম ২৮১৬",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "নেক আমল কখনো ত্যাগ করা যাবে না, তবে আমলের অহংকারও করা যাবে না।",
                "সর্বদা আল্লাহর রহমত ও ক্ষমার দোয়া করা।",
                "দ্বীনের কাজে ভারসাম্য ও ধারাবাহিকতা বজায় রাখা।"
            ),
            lessonsEn = listOf(
                "Perform good deeds consistently without ever feeling self-righteous.",
                "Always beg Allah for His mercy.",
                "Steadfast moderation in worship is better than burnout."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 5673, 6463; Sahih Muslim 2816"
        ),
        IslamicStory(
            storyId = "hereafter_shield_fire",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 5,
            titleBn = "জাহান্নাম থেকে বাঁচার সহজ পথ: আধা খেজুর ও ভালো কথা",
            titleEn = "Shield Yourself from the Fire Even With Half a Date",
            descriptionBn = "কিয়ামতের দিনের ভয়াবহ হিসাব থেকে বাঁচতে সামান্য দান এবং মিষ্টি কথার গুরুত্ব।",
            descriptionEn = "Authentic Hadith urging charity and kind speech as protection from Hellfire.",
            introBn = "কুরআন ও হাদিসে জাহান্নামের সতর্কতার পাশাপাশি তা থেকে বাঁচার সহজ আমলও শেখানো হয়েছে।",
            introEn = "Warnings about Hellfire are accompanied by practical, accessible ways to earn protection.",
            fullStoryBn = "আদী ইবনে হাতিম (রা.) থেকে বর্ণিত, রাসূলুল্লাহ ﷺ বললেন: 'তোমাদের প্রত্যেকের সাথেই তাঁর রব সরাসরি কথা বলবেন—কোনো দোভাষী থাকবে না। মানুষ ডানে-বামে তাকাবে, তখন কেবল নিজের কৃতকর্ম ও সামনে আগুন দেখতে পাবে। অতএব তোমরা জাহান্নামের আগুন থেকে নিজেদের রক্ষা করো—যদি তা একটি খেজুরের অর্ধেক দান করেও হয়! আর কেউ তাও না পেলে, অন্তত একটি সুন্দর ও ভালো কথা বলে (সুরক্ষা অর্জন করো)।' (সহিহ বুখারি ৬৫৩৯ ও ৭৫১২)।",
            fullStoryEn = "Adi ibn Hatim (RA) narrated the Prophet ﷺ saying each person will stand before Allah without a translator, seeing only their past deeds ahead and the Fire before them: 'So protect yourselves from the Fire even with half a date [in charity]; and if one cannot find that, then with a good word' (Bukhari 1417, 6539, 7512).",
            arabicOriginalText = "اتَّقُوا النَّارَ وَلَوْ بِشِقِّ تَمْرَةٍ، فَمَنْ لَمْ يَجِدْ فَبِكَلِمَةٍ طَيِّبَةٍ",
            translationBn = "তোমরা জাহান্নামের আগুন থেকে বাঁচো, যদিও তা অর্ধেক খেজুর দান করেও হয়; আর তাও না পেলে অন্তত একটি ভালো কথার মাধ্যমে।",
            translationEn = "Protect yourselves from the Fire even with half a date; and whoever cannot find that, then with a good word.",
            narratorName = "আদী ইবনে হাতিম (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ১৪১৭, ৬৫৩৯ ও ৭৫১২, সহিহ মুসলিম ১০১৬",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "সামান্য দানকেও কখনো ছোট করে দেখবেন না—আন্তরিকতা থাকলে তা আখিরাতে ঢাল হয়ে দাঁড়াবে।",
                "অর্থ না থাকলে মানুষের সাথে সুন্দর ও সান্ত্বনাদায়ক কথা বলাই সদকা।",
                "কিয়ামতের দিন আল্লাহর সামনে ব্যক্তিগত জবাবদিহিতার প্রস্তুতি নেওয়া।"
            ),
            lessonsEn = listOf(
                "Never belittle a small act of charity given sincerely.",
                "Kind, uplifting words are a shield when wealth is lacking.",
                "Live mindful of our personal standing before Allah."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 1417, 6539, 7512; Sahih Muslim 1016"
        ),
        IslamicStory(
            storyId = "hereafter_avoid_arrogance",
            categoryId = StoryCategoryId.PARADISE_HELL,
            storyNumber = 6,
            titleBn = "অহংকার ও মানুষের ওপর জুলুম থেকে সতর্কতা",
            titleEn = "Warning Against Arrogance & Oppression",
            descriptionBn = "অণু পরিমাণ অহংকারও জান্নাতে প্রবেশে বাধা এবং মুফলিছ (দেউলিয়া) ব্যক্তির সতর্কবার্তা।",
            descriptionEn = "Why arrogance bars one from Paradise and how harming others bankrupts good deeds.",
            introBn = "কেবল নামাজ-রোজাই যথেষ্ট নয়, যদি কারো অন্তরে অহংকার থাকে বা সে মানুষের ওপর জুলুম করে।",
            introEn = "True piety demands humility and justice alongside outward acts of worship.",
            fullStoryBn = "নবী করীম ﷺ বলেছেন: 'যার অন্তরে অণু পরিমাণ অহংকার থাকবে, সে জান্নাতে প্রবেশ করবে না।' এক ব্যক্তি জিজ্ঞেস করলে তিনি বুঝিয়ে দিলেন—সুন্দর পোশাক বা জুতা পরা অহংকার নয়; বরং অহংকার হলো 'সত্যকে প্রত্যাখ্যান করা এবং মানুষকে তুচ্ছ জ্ঞান করা' (সহিহ মুসলিম ৯১)। অন্যদিকে 'মুফলিছ' বা প্রকৃত দেউলিয়া হাদিসে (মুসলিম ২৫৮১) তিনি জানান যে, অনেক ব্যক্তি নামাজ-রোজা-যাকাত নিয়ে এসেও কারো গিবত, গালি বা প্রহারের জুলুম করার কারণে নিজের নেকি হারিয়ে জাহান্নামে নিক্ষিপ্ত হবে।",
            fullStoryEn = "The Prophet ﷺ warned: 'Whoever has an atom's weight of arrogance in his heart will not enter Paradise'—clarifying that arrogance is 'rejecting the truth and looking down on people,' not wearing clean clothes (Muslim 91). In another Hadith (Muslim 2581), he warned that harming or slandering others causes a worshipper's deeds to be given away on Judgment Day.",
            arabicOriginalText = "لَا يَدْخُلُ الْجَنَّةَ مَنْ كَانَ فِي قَلْبِهِ مِثْقَالُ ذَرَّةٍ مِنْ كِبْرٍ",
            translationBn = "যার অন্তরে অণু পরিমাণ অহংকার থাকবে, সে জান্নাতে প্রবেশ করবে না।",
            translationEn = "He who has in his heart the weight of a mustard seed of pride shall not enter Paradise.",
            narratorName = "আবদুল্লাহ ইবনে মাসউদ (রা.) ও আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ মুসলিম",
            hadithNumber = "সহিহ মুসলিম ৯১ ও ২৫৮১",
            hadithAuthenticity = "সহিহ (সহিহ মুসলিম)",
            lessonsBn = listOf(
                "সত্য স্বীকার করার নম্রতা থাকা এবং কাউকে ছোট মনে না করা।",
                "কারো হক নষ্ট, গিবত বা জুলুম করে নিজের নামাজ-রোজার সওয়াব ধ্বংস না করা।",
                "দুনিয়ায় থাকতেই মানুষের কাছ থেকে ক্ষমা ও পাওনা মিটিয়ে নেওয়া।"
            ),
            lessonsEn = listOf(
                "Accept truth humbly and treat every human being with respect.",
                "Protect your worship by refraining from slander and injustice.",
                "Settle rights with others in this life before Judgment Day."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih Muslim 91, 2581"
        ),

        // ==================== 8. ISLAMIC LESSONS (6 Verified Teachings) ====================
        IslamicStory(
            storyId = "lesson_muslim_character",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 1,
            titleBn = "প্রকৃত মুসলিমের পরিচয়: জিহ্বা ও হাতের নিরাপত্তা",
            titleEn = "True Muslim: Safe Tongue & Safe Hands",
            descriptionBn = "কারা প্রকৃত মুসলিম ও প্রকৃত মুহাজির—সহিহ বুখারি ও মুসলিমের মৌলিক শিক্ষা।",
            descriptionEn = "A true Muslim is one from whose tongue and hand other Muslims are safe.",
            introBn = "ইসলামের সামাজিক আদর্শের সবচেয়ে সংক্ষিপ্ত ও শক্তিশালী সংজ্ঞা এই সহিহ হাদিসে বিবৃত হয়েছে।",
            introEn = "This foundational Hadith defines Islamic character through how we treat everyone around us.",
            fullStoryBn = "আবদুল্লাহ ইবনে আমর (রা.) বর্ণনা করেন, রাসূলুল্লাহ ﷺ বলেছেন: 'প্রকৃত মুসলিম সেই ব্যক্তি, যার জিহ্বা (কথা) এবং হাত থেকে অন্য মুসলিমগণ নিরাপদ থাকে। আর প্রকৃত মুহাজির সে-ই, যে আল্লাহ যা নিষেধ করেছেন তা পরিত্যাগ করে।' (বুখারি ১০)। অর্থাৎ কটু কথা, গালি, গিবত ও শারীরিক বা ডিজিটাল ক্ষতির হাত থেকে অন্য মানুষকে নিরাপদ রাখাই ইসলামের বাস্তব অনুশীলন।",
            fullStoryEn = "Abdullah ibn Amr (RA) narrated the Prophet ﷺ stating: 'A Muslim is the one from whose tongue and hand the Muslims are safe, and the Muhajir is the one who abandons what Allah has forbidden' (Bukhari 10, Muslim 40). Safety from hurtful words, slander, and harm lies at the core of Islam.",
            arabicOriginalText = "الْمُسْلِمُ مَنْ سَلِمَ الْمُسْلِمُونَ مِنْ لِسَانِهِ وَيَدِهِ",
            translationBn = "প্রকৃত মুসলিম সেই ব্যক্তি, যার জিহ্বা ও হাত থেকে অন্য মুসলিমগণ নিরাপদ থাকে।",
            translationEn = "A Muslim is one from whose tongue and hand the Muslims are safe.",
            narratorName = "আবদুল্লাহ ইবনে আমর (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ১০ ও ৬৪৮৪, সহিহ মুসলিম ৪০",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "কটু কথা, অপমান, গিবত ও অনলাইনে খারাপ মন্তব্য থেকে জিহ্বা-হাতকে সংযত রাখা।",
                "অন্যদের জন্য শান্তি ও নিরাপত্তার উৎস হওয়া।",
                "গুনাহ ও নিষিদ্ধ কাজ বর্জন করাই বাস্তব হিজরত।"
            ),
            lessonsEn = listOf(
                "Guard speech and written words from harming anyone.",
                "Be a source of peace and safety for others.",
                "Abandoning sin is an ongoing spiritual migration."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 10, 6484; Sahih Muslim 40"
        ),
        IslamicStory(
            storyId = "lesson_brotherly_love",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 2,
            titleBn = "অন্যের কল্যাণকামিতা ও পরিপূর্ণ ঈমানের শর্ত",
            titleEn = "Love for Others What You Love for Yourself",
            descriptionBn = "নিজের জন্য যা পছন্দ করো, ভাইয়ের জন্য তা পছন্দ না করা পর্যন্ত ঈমান পূর্ণ হয় না।",
            descriptionEn = "Faith is incomplete until we wish for others the same good we want for ourselves.",
            introBn = "হিংসা-বিদ্বেষমুক্ত একটি ভালোবাসাপূর্ণ সমাজ গঠনে নবীজি ﷺ এই সোনার মূলনীতি দিয়েছেন।",
            introEn = "Envy and selfishness vanish when believers follow this Golden Rule of faith.",
            fullStoryBn = "আনাস ইবনে মালিক (রা.) হতে বর্ণিত, নবী করীম ﷺ বলেছেন: 'তোমাদের কেউ পরিপূর্ণ মুমিন হতে পারবে না, যতক্ষণ না সে নিজের জন্য যা ভালোবাসে তা তার ভাইয়ের (অপর মানুষের) জন্যও ভালোবাসে।' (বুখারি ১৩)। নিজের জন্য যেমন আমরা সুস্থতা, সম্মান, নিরাপত্তা ও হেদায়েত কামনা করি, অন্যের জন্যও মনেপ্রাণে তা-ই চাওয়া প্রকৃত ঈমানের দাবি।",
            fullStoryEn = "Anas ibn Malik (RA) narrated the Prophet ﷺ declaring: 'None of you truly believes until he loves for his brother what he loves for himself' (Bukhari 13, Muslim 45). Wishing others the same dignity, safety, and guidance we desire heals envy.",
            arabicOriginalText = "لَا يُؤْمِنُ أَحَدُكُمْ حَتَّى يُحِبَّ لِأَخِيهِ مَا يُحِبُّ لِنَفْسِهِ",
            translationBn = "তোমাদের কেউ পরিপূর্ণ মুমিন হতে পারবে না, যতক্ষণ না সে নিজের জন্য যা ভালোবাসে, তার ভাইয়ের জন্যও তা ভালোবাসে।",
            translationEn = "None of you [truly] believes until he loves for his brother what he loves for himself.",
            narratorName = "আনাস ইবনে মালিক (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ১৩, সহিহ মুসলিম ৪৫",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "অন্যের সাফল্যে হিংসা না করে খুশি হওয়া ও কল্যাণের দোয়া করা।",
                "লেনদেন ও আচরণে নিজেকে অন্যের জায়গায় বসিয়ে বিচার করা।",
                "স্বার্থপরতা ত্যাগ করে ভ্রাতৃত্ববোধ জাগ্রত করা।"
            ),
            lessonsEn = listOf(
                "Celebrate others' blessings instead of feeling envy.",
                "Treat others with the fairness you hope to receive.",
                "Replace selfishness with sincere care."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 13; Sahih Muslim 45"
        ),
        IslamicStory(
            storyId = "lesson_believer_affair",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 3,
            titleBn = "মুমিনের সব অবস্থাই কল্যাণকর: শোকর ও সবর",
            titleEn = "Every Affair of a Believer Is Good: Gratitude & Patience",
            descriptionBn = "সুখে কৃতজ্ঞতা আর দুঃখে ধৈর্য—উভয় অবস্থাই কীভাবে মুমিনের জন্য বিজয় বয়ে আনে।",
            descriptionEn = "How gratitude in ease and patience in hardship make every state rewarding.",
            introBn = "জীবন কেবল সুখ বা কেবল দুঃখের নয়; মুমিনের সৌন্দর্য হলো উভয় অবস্থাকেই আল্লাহর নেয়ামত ও পরীক্ষা হিসেবে গ্রহণ করা।",
            introEn = "Life shifts between ease and hardship, yet the believer profits spiritually in both.",
            fullStoryBn = "সুহাইব (রা.) থেকে বর্ণিত, রাসূলুল্লাহ ﷺ বলেছেন: 'মুমিনের বিষয়টি কী আশ্চর্যজনক! তার সব কিছুই কল্যাণকর, আর এটি কেবল মুমিনের জন্যই প্রযোজ্য। যখন তার ওপর কোনো আনন্দ আসে তখন সে শোকর আদায় করে—ফলে তা তার জন্য কল্যাণকর হয়; আর যখন কোনো কষ্ট স্পর্শ করে তখন সে সবর করে—ফলে তাও তার জন্য কল্যাণকর হয়।' (সহিহ মুসলিম ২৯৯৯)।",
            fullStoryEn = "Suhayb (RA) narrated the Prophet ﷺ saying: 'Wondrous is the affair of the believer, for there is good for him in every matter—and this is for none except the believer. If something good happens to him, he gives thanks, and that is good for him. If harm befalls him, he is patient, and that is good for him' (Muslim 2999).",
            arabicOriginalText = "عَجَبًا لِأَمْرِ الْمُؤْمِنِ إِنَّ أَمْرَهُ كُلَّهُ خَيْرٌ، وَلَيْسَ ذَاكَ لِأَحَدٍ إِلَّا لِلْمُؤْمِنِ",
            translationBn = "মুমিনের বিষয়টি বড়ই আশ্চর্যজনক! তার প্রতিটি কাজই কল্যাণকর—আর এই সৌভাগ্য একমাত্র মুমিন ছাড়া আর কারো নেই।",
            translationEn = "Wondrous is the affair of the believer, for there is good for him in every matter, and this is not the case for anyone except the believer.",
            narratorName = "সুহাইব ইবনে সিনান (রা.)",
            referenceBook = "সহিহ মুসলিম",
            hadithNumber = "সহিহ মুসলিম ২৯৯৯",
            hadithAuthenticity = "সহিহ (সহিহ মুসলিম)",
            lessonsBn = listOf(
                "সুসময়ে অহংকার না করে 'আলহামদুলিল্লাহ' বলা ও শোকর আদায় করা।",
                "বিপদে হতাশ না হয়ে ধৈর্য ধারণ করলে গুনাহ মাফ ও মর্যাদা বৃদ্ধি হয়।",
                "সবর ও শোকর মুমিনকে মানসিক প্রশান্তি ও হতাশামুক্ত জীবন দেয়।"
            ),
            lessonsEn = listOf(
                "Turn blessings into worship through sincere gratitude.",
                "Turn trials into growth and pardon through patience.",
                "Hope in Allah prevents despair."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih Muslim 2999"
        ),
        IslamicStory(
            storyId = "lesson_smile_charity",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 4,
            titleBn = "হাসিমুখে সাক্ষাৎ ও কোনো ভালো কাজকে তুচ্ছ না করা",
            titleEn = "A Smile Is Charity: Never Belittle Any Good Deed",
            descriptionBn = "হাসিমুখে কথা বলা, উত্তম পরামর্শ ও প্রতিদিনের ছোট সদকার ফজিলত।",
            descriptionEn = "How smiling, greeting kindly, and small acts of goodness become ongoing charity.",
            introBn = "ইসলামে সদকা মানে কেবল টাকা দেওয়া নয়—সদাচরণ ও প্রশান্ত হাসিও মূল্যবান সদকা।",
            introEn = "Charity in Islam includes warmth, kindness, and simple everyday courtesy.",
            fullStoryBn = "আবু যার (রা.) থেকে বর্ণিত, রাসূলুল্লাহ ﷺ বলেছেন: 'তোমার ভাইয়ের মুখে হাসিমুখে তাকানোও তোমার জন্য একটি সদকা। সৎকাজের আদেশ ও অন্যায় থেকে নিষেধ করা সদকা। পথহারা মানুষকে পথ দেখিয়ে দেওয়া, দুর্বলদৃষ্টি সম্পন্নকে সাহায্য করা এবং রাস্তা থেকে কাঁটা বা কষ্টদায়ক বস্তু সরিয়ে দেওয়াও সদকা।' (জামে আত-তিরমিযী ১৯৫৬)। সহিহ মুসলিমেও (২৬২৬) তিনি বলেছেন: 'কোনো ভালো কাজকেই তুচ্ছ মনে করো না, যদিও তা তোমার ভাইয়ের সাথে হাসিমুখে সাক্ষাৎ করা হয়।'",
            fullStoryEn = "Abu Dharr (RA) narrated the Prophet ﷺ teaching: 'Your smiling in the face of your brother is charity for you; enjoining good and forbidding evil is charity; guiding a lost person or clearing a harmful obstacle from the road is charity' (Tirmidhi 1956, Hasan). In Sahih Muslim (2626) he added: 'Do not belittle any good deed, even meeting your brother with a cheerful face.'",
            arabicOriginalText = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ",
            translationBn = "তোমার ভাইয়ের সামনে হাসিমুখে সাক্ষাৎ করা তোমার জন্য একটি সদকা।",
            translationEn = "Your smiling in the face of your brother is charity for you.",
            narratorName = "আবু যার (রা.)",
            referenceBook = "জামে আত-তিরমিযী ও সহিহ মুসলিম",
            hadithNumber = "তিরমিযী ১৯৫৬ (হাসান-সহিহ), সহিহ মুসলিম ২৬২৬",
            hadithAuthenticity = "হাসান ও সহিহ (তিরমিযী ও সহিহ মুসলিম)",
            lessonsBn = listOf(
                "অর্থ না থাকলেও হাসিমুখ, মিষ্টি কথা ও সাহায্যের হাত দিয়ে রোজ সদকা করা সম্ভব।",
                "রাস্তাঘাট পরিচ্ছন্ন রাখা ও মানুষের কষ্ট দূর করা ঈমানের অংশ।",
                "ছোট কোনো নেক কাজকেও অবহেলা করা উচিত নয়।"
            ),
            lessonsEn = listOf(
                "Everyone can give charity daily through warmth and kindness.",
                "Keeping paths safe and helping strangers are acts of worship.",
                "Never underestimate small, consistent acts of goodness."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Jami` at-Tirmidhi 1956; Sahih Muslim 2626"
        ),
        IslamicStory(
            storyId = "lesson_neighbor_guest",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 5,
            titleBn = "প্রতিবেশী, অতিথি ও শালীন কথাবার্তার আদব",
            titleEn = "Honor the Neighbor, Guest & Speak Only Good",
            descriptionBn = "আল্লাহ ও পরকালে বিশ্বাসী মুমিনের তিনটি প্রধান সামাজিক দায়িত্বের হাদিস।",
            descriptionEn = "Three signs of true faith in Allah and the Last Day: kind speech, neighbor care, and hospitality.",
            introBn = "একজন মুমিনের ঈমান কতটা শক্তিশালী, তা প্রতিফলিত হয় তাঁর প্রতিবেশী ও অতিথির সাথে আচরণে এবং কথাবার্তায়।",
            introEn = "Faith in the Last Day manifests directly in hospitality, neighborliness, and guarded speech.",
            fullStoryBn = "আবু হুরায়রা (রা.) থেকে বর্ণিত, রাসূলুল্লাহ ﷺ বলেছেন: 'যে ব্যক্তি আল্লাহ ও আখিরাত দিবসের ওপর ঈমান রাখে, সে যেন তার প্রতিবেশীকে কষ্ট না দেয়; যে আল্লাহ ও আখিরাত দিবসের ওপর ঈমান রাখে, সে যেন তার মেহমানকে সম্মান করে; এবং যে আল্লাহ ও আখিরাত দিবসের ওপর ঈমান রাখে, সে যেন উত্তম কথা বলে অথবা চুপ থাকে।' (সহিহ বুখারি ৬০১৮, ৬১৩৬)।",
            fullStoryEn = "Abu Hurairah (RA) reported the Prophet ﷺ saying: 'Whoever believes in Allah and the Last Day, let him not harm his neighbor; whoever believes in Allah and the Last Day, let him honor his guest; and whoever believes in Allah and the Last Day, let him speak good or remain silent' (Bukhari 6018, 6136; Muslim 47).",
            arabicOriginalText = "مَنْ كَانَ يُؤْمِنُ بِاللَّهِ وَالْيَوْمِ الْآخِرِ فَلْيَقُلْ خَيْرًا أَوْ لِيَصْمُتْ",
            translationBn = "যে ব্যক্তি আল্লাহ ও আখিরাত দিবসের প্রতি ঈমান রাখে, সে যেন উত্তম কথা বলে অথবা চুপ থাকে।",
            translationEn = "Whoever believes in Allah and the Last Day should speak what is good or remain silent.",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ আল-বুখারি ও সহিহ মুসলিম",
            hadithNumber = "সহিহ বুখারি ৬০১৮ ও ৬১৩৬, সহিহ মুসলিম ৪৭",
            hadithAuthenticity = "মুত্তাফাকুন আলাইহি (সহিহ বুখারি ও মুসলিম)",
            lessonsBn = listOf(
                "অপ্রয়োজনীয় তর্ক ও পরনিন্দা পরিহার করে কল্যাণকর কথা বলা বা নীরব থাকা।",
                "প্রতিবেশীর কষ্টের কারণ হওয়া ঈমানের পরিপন্থী—তাঁদের খোঁজখবর নেওয়া সুন্নাহ।",
                "সামর্থ্য অনুযায়ী অতিথিকে হাসিমুখে আপ্যায়ন করা বরকত আনে।"
            ),
            lessonsEn = listOf(
                "Mindful silence is far better than idle or hurtful talk.",
                "Never inconvenience or harm neighbors.",
                "Warm hospitality is a sacred Prophetic etiquette."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih al-Bukhari 6018, 6136; Sahih Muslim 47"
        ),
        IslamicStory(
            storyId = "lesson_heart_taqwa",
            categoryId = StoryCategoryId.ISLAMIC_LESSONS,
            storyNumber = 6,
            titleBn = "বাহ্যিক রূপ নয়—আল্লাহ দেখেন অন্তর ও আমল",
            titleEn = "Allah Looks at Hearts & Deeds, Not Outward Status",
            descriptionBn = "মানবসমাজে বর্ণ-বংশ-সম্পদের বৈষম্য দূর করে তাকওয়াকে একমাত্র মাপকাঠি ঘোষণা।",
            descriptionEn = "True honor before Allah lies strictly in purity of heart (Taqwa) and righteous deeds.",
            introBn = "ইসলাম মানুষের মর্যাদা নির্ধারণে অর্থ, গায়ের রঙ বা বংশকে নয়—বরং অন্তরের তাকওয়া ও চরিত্রকে সর্বোচ্চ স্থান দিয়েছে।",
            introEn = "Quran 49:13 and Sahih Muslim 2564 dismantle racism and class pride through Taqwa.",
            fullStoryBn = "সূরা হুজুরাতে আল্লাহ তাআলা সমগ্র মানবজাতিকে স্মরণ করিয়ে দেন যে, তিনি মানুষেকে বিভিন্ন জাতি ও গোত্রে বিভক্ত করেছেন কেবল পরস্পর পরিচিতির জন্য; আল্লাহর কাছে সর্বাপেক্ষা সম্মানিত সেই ব্যক্তি যে সবচেয়ে বেশি মুত্তাকি (তাকওয়াবান)। আর রাসূলুল্লাহ ﷺ ইরশাদ করেন: 'নিশ্চয়ই আল্লাহ তোমাদের চেহারা-সুরত ও ধনসম্পদের দিকে তাকান না; বরং তিনি তোমাদের অন্তর ও আমলের দিকে তাকান।' (সহিহ মুসলিম ২৫৬৪)।",
            fullStoryEn = "Allah proclaims in the Quran that human diversity exists so we may know one another, while the most honored before Him is the most righteous. The Prophet ﷺ likewise affirmed: 'Verily Allah does not look at your appearance or your wealth, but He looks at your hearts and your deeds' (Muslim 2564).",
            arabicOriginalText = "إِنَّ اللَّهَ لَا يَنْظُرُ إِلَى صُوَرِكُمْ وَأَمْوَالِكُمْ، وَلَٰكِنْ يَنْظُرُ إِلَى قُلُوبِكُمْ وَأَعْمَالِكُمْ",
            translationBn = "নিশ্চয়ই আল্লাহ তোমাদের বাহ্যিক আকৃতি ও ধনসম্পদের দিকে তাকান না; বরং তিনি তোমাদের অন্তর ও আমলের দিকে তাকান।",
            translationEn = "Verily Allah does not look at your appearances or wealth, but rather He looks at your hearts and your deeds.",
            narratorName = "আবু হুরায়রা (রা.)",
            referenceBook = "সহিহ মুসলিম ও আল-কুরআন",
            hadithNumber = "সহিহ মুসলিম ২৫৬৪",
            hadithAuthenticity = "সহিহ (সহিহ মুসলিম ও আল-কুরআন)",
            quranSurah = "সূরা আল-হুজুরাত (৪৯:১৩)",
            quranAyahReference = "৪৯:১৩",
            lessonsBn = listOf(
                "গায়ের রঙ, ভাষা, ধন বা বংশ নিয়ে কখনো অহংকার বা বৈষম্য করা যাবে না।",
                "অন্তরকে হিংসা, রিয়া (লোকদেখানো) ও ঘৃণা থেকে পবিত্র রাখা প্রধান সাধনা।",
                "আল্লাহর সন্তুষ্টির জন্য গোপনে ও প্রকাশ্যে নেক আমল করা।"
            ),
            lessonsEn = listOf(
                "Reject all prejudice based on race, language, or wealth.",
                "Cleanse the heart of envy and showing off.",
                "Strive for sincerity in both private and public deeds."
            ),
            verificationStatus = StoryVerificationStatus.VERIFIED,
            sourceReference = "Sahih Muslim 2564; Quran 49:13"
        )
    )
}
