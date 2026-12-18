package com.example.data.verified

object ProphetLongStoryPages {

    fun lengthFor(storyId: String): StoryLengthType = when (storyId) {
        "prophet_adam", "prophet_nuh", "prophet_ibrahim", "prophet_yusuf",
        "prophet_musa", "prophet_sulaiman", "prophet_isa",
        "seerah_first_revelation", "seerah_cave_thawr", "seerah_taif_mercy",
        "seerah_miraj_salah", "seerah_hudaybiyyah", "seerah_conquest_makkah" -> StoryLengthType.LONG

        "prophet_ismail", "prophet_yunus", "prophet_ayyub", "prophet_dawud",
        "seerah_farewell_sermon" -> StoryLengthType.MEDIUM

        else -> StoryLengthType.SHORT
    }

    fun pagesFor(storyId: String): List<StoryPage> = map[storyId].orEmpty()

    private val map: Map<String, List<StoryPage>> = mapOf(
        "prophet_adam" to listOf(
            StoryPage(
                pageTitleBn = "১. খলিফা সৃষ্টি ও ফেরেশতাদের সিজদা",
                pageTitleEn = "1. Creation of the Vicegerent",
                contentBn = "আল্লাহ তাআলা ফেরেশতাদের জানালেন যে তিনি পৃথিবীতে খলিফা (প্রতিনিধি) সৃষ্টি করতে যাচ্ছেন (সূরা আল-বাকারা ২:৩০)। এরপর তিনি নিজ কুদরতে মাটি থেকে প্রথম মানব আদম (আ.)-কে সৃষ্টি করেন, তাঁর মধ্যে রূহ ফুঁকে দেন এবং তাঁকে সকল বস্তুর নাম শিক্ষা দেন।\n\nজ্ঞানের এই মর্যাদা প্রকাশ পাওয়ার পর আল্লাহ ফেরেশতাদের নির্দেশ দিলেন আদম (আ.)-কে সম্মানসূচক সিজদা করতে। সমস্ত ফেরেশতা বিনম্রভাবে আল্লাহর আদেশ পালন করলেও জিন জাতির অন্তর্ভুক্ত ইবলিস অহংকার করে অস্বীকৃতি জানাল এবং বলল সে আগুনের তৈরি, আর আদম মাটির তৈরি (সূরা আল-আ‘রাফ ৭:১১-১২)।",
                contentEn = "Allah informed the angels that He would place a vicegerent on earth (Quran 2:30). He shaped Adam (AS) from clay, breathed spirit into him, and taught him the names of all things.\n\nWhen Allah commanded the angels to bow in honor before Adam, every angel obeyed except Iblis, who refused out of arrogance, claiming fire was superior to clay (Quran 7:11-12)."
            ),
            StoryPage(
                pageTitleBn = "২. জান্নাতে বসবাস ও পরীক্ষার বৃক্ষ",
                pageTitleEn = "2. Life in Paradise & The Forbidden Tree",
                contentBn = "আল্লাহ তাআলা আদম (আ.) ও তাঁর সঙ্গিনী হাওয়া (আ.)-কে জান্নাতে বসবাস করার অনুমতি দিলেন এবং জান্নাতের যেকোনো স্থান থেকে স্বাচ্ছন্দ্যে ফলমূল আহারের স্বাধীনতা দিলেন। কেবল একটি নির্দিষ্ট গাছের নিকটবর্তী হতে নিষেধ করে সতর্ক করলেন যে ইবলিস তাঁদের প্রকাশ্য শত্রু (সূরা ত্বা-হা ২০:১১৭-১১৯)।\n\nকিন্তু অভিশপ্ত শয়তান চিরস্থায়ী জীবন ও চিরন্তন রাজত্বের প্রলোভন দেখিয়ে মিথ্যা শপথ করে তাঁদেরকে প্ররোচিত করল (সূরা আল-আ‘রাফ ৭:২০-২১)। মানবীয় ভুলে তাঁরা সেই নিষিদ্ধ বৃক্ষের ফল ভক্ষণ করে ফেললেন।",
                contentEn = "Allah placed Adam and Hawwa (AS) in Paradise with abundant provision, forbidding only one tree and warning them that Shaytan was their sworn enemy (Quran 20:117-119).\n\nDeceived by Iblis's false oath promising eternity and dominion (Quran 7:20-21), they slipped and ate from the forbidden tree."
            ),
            StoryPage(
                pageTitleBn = "৩. অনুশোচনা ও পৃথিবীতে অবতরণ",
                pageTitleEn = "3. Remorse & Descent to Earth",
                contentBn = "ফল ভক্ষণের সঙ্গে সঙ্গেই তাঁদের ওপর থেকে জান্নাতি পোশাক খসে গেল এবং তাঁরা লজ্জায় জান্নাতের পাতা দিয়ে নিজেদের আবৃত করতে লাগলেন। আল্লাহ তাআলা তাঁদেরকে সতর্ক করে জিজ্ঞেস করলেন যে তিনি কি ওই গাছ থেকে নিষেধ করেননি ও শয়তান সম্পর্কে সাবধান করেননি?\n\nতাঁরা কোনো অজুহাত দাঁড় করালেন না, বরং পৃথিবীতে অবতরণের নির্দেশ মেনে নিলেন (সূরা আল-বাকারা ২:৩৬)। পৃথিবী ছিল পরীক্ষার ক্ষেত্র—যেখানে হেদায়েত অনুসরণ করলে ভয় ও দুঃখ থাকবে না।",
                contentEn = "Immediately their garments fell away and they covered themselves with leaves of Paradise. Allah reminded them of His warning.\n\nInstead of making excuses like Iblis, they humbly accepted the decree to descend to earth (Quran 2:36), where humanity would be tested with divine guidance."
            ),
            StoryPage(
                pageTitleBn = "৪. তাওবা কবুল ও মানবজাতির শিক্ষা",
                pageTitleEn = "4. Accepted Repentance & Guidance",
                contentBn = "পৃথিবীতে এসে আদম ও হাওয়া (আ.) আল্লাহর শিখিয়ে দেওয়া বাণীতে কাতরভাবে ক্ষমা প্রার্থনা করলেন: 'হে আমাদের রব! আমরা নিজেদের ওপর জুলুম করেছি; আপনি ক্ষমা ও দয়া না করলে আমরা ক্ষতিগ্রস্ত হয়ে যাব।' (সূরা আল-আ‘রাফ ৭:২৩)।\n\nআল্লাহ তাআলা তাঁর প্রথম নবীর তাওবা কবুল করলেন ও তাঁকে হেদায়েতের পথ দেখালেন (সূরা আল-বাকারা ২:৩৭-৩৮)। এই ঘটনা আদম-সন্তানদের চিরদিনের জন্য শিখিয়ে দেয় যে মানুষ ভুল করলে অহংকার নয়, বরং তাওবাই মুক্তির একমাত্র পথ।",
                contentEn = "Allah inspired Adam (AS) with words of repentance: 'Our Lord, we have wronged ourselves, and if You do not forgive us and have mercy on us, we will be among the losers' (Quran 7:23).\n\nAllah accepted their sincere turning back and chose Adam for guidance (Quran 2:37-38)—teaching humanity that repentance, never despair or pride, opens the door to mercy."
            )
        ),

        "prophet_nuh" to listOf(
            StoryPage(
                pageTitleBn = "১. তাওহীদের প্রথম রাসূল ও ৯৫০ বছরের দাওয়াত",
                pageTitleEn = "1. First Messenger & 950 Years of Calling",
                contentBn = "আদম (আ.)-এর অনেক প্রজন্ম পর মানুষের মধ্যে মূর্তিপূজার প্রচলন শুরু হলে আল্লাহ তাআলা হযরত নূহ (আ.)-কে প্রথম রাসূল হিসেবে প্রেরণ করেন। তিনি নিজ জাতিকে স্পষ্ট ভাষায় ডাকলেন: 'হে আমার জাতি! এক আল্লাহর ইবাদত করো; তিনি ব্যতীত তোমাদের কোনো সত্য ইলাহ নেই।' (সূরা আল-আ‘রাফ ৭:৫৯)।\n\nসূরা আল-আনকাবুত (২৯:১৪) অনুযায়ী তিনি পঞ্চাশ কম এক হাজার অর্থাৎ দীর্ঘ ৯৫০ বছর জাতির মাঝে অবস্থান করে দিন-রাত গোপনে ও প্রকাশ্যে দাওয়াত দিতে থাকেন (সূরা নূহ ৭১:৫-৯)।",
                contentEn = "Generations after Adam (AS), when idol worship arose, Allah sent Nuh (AS) as the first Messenger calling people to worship Allah alone (Quran 7:59).\n\nAs Surah al-Ankabut (29:14) confirms, Nuh remained among his people for 950 years, calling them gently by night and day, in private and public (Quran 71:5-9)."
            ),
            StoryPage(
                pageTitleBn = "২. নেতাদের অহংকার ও অসহায় মুমিনদের দৃঢ়তা",
                pageTitleEn = "2. Arrogance of Elites & Faith of the Humble",
                contentBn = "জাতির দাম্ভিক নেতারা নূহ (আ.)-এর দাওয়াত প্রত্যাখ্যান করে বলল যে কেবল সমাজের দরিদ্র ও সাধারণ মানুষই তাঁর অনুসরণ করেছে (সূরা হূদ ১১:২৭)। তারা কানে আঙুল দিত ও কাপড়ে মুখ ঢেকে অহংকার করত (সূরা নূহ ৭১:৭)।\n\nনূহ (আ.) বিনয়ের সাথে জবাব দিলেন যে তিনি কোনো পারিশ্রমিক চান না, তাঁর প্রতিদান কেবল আল্লাহর কাছেই; এবং ঈমানদার দরিদ্র মানুষগুলোকে তিনি কখনো তাড়িয়ে দেবেন না (সূরা হূদ ১১:২৯-৩০)।",
                contentEn = "Wealthy leaders mocked Nuh (AS), noting only humble ordinary folk followed him (Quran 11:27), plugging their ears and wrapping their garments in disdain (Quran 71:7).\n\nNuh answered with dignity that he sought no worldly wage, his reward lay with Allah, and he would never turn away sincere believers regardless of social rank (Quran 11:29-30)."
            ),
            StoryPage(
                pageTitleBn = "৩. ওহি, নৌকা নির্মাণ ও বিদ্রূপের জবাব",
                pageTitleEn = "3. Divine Decree & Building the Ark",
                contentBn = "শতাব্দীর পর শতাব্দী দাওয়াতের পর আল্লাহ ওহি পাঠালেন যে ইতিপূর্বে যারা ঈমান এনেছে তারা ছাড়া আর কেউ ঈমান আনবে না। অতঃপর আল্লাহ তাঁকে তাঁর প্রত্যক্ষ তত্ত্বাবধানে একটি বিশাল নৌকা নির্মাণ করার নির্দেশ দিলেন (সূরা হূদ ১১:৩৬-৩৭)।\n\nনূহ (আ.) যখন শুকনো ভূমিতে নৌকা তৈরি করছিলেন, জাতির লোকেরা পাশ দিয়ে যাওয়ার সময় উপহাস করত। তিনি শান্তভাবে বলতেন: 'আজ তোমরা আমাদের নিয়ে উপহাস করছ; অচিরেই আমরাও তোমাদের পরিণতি দেখে হাসব।' (সূরা হূদ ১১:৩৮)।",
                contentEn = "When Allah revealed that no more of his people would believe, He commanded Nuh (AS) to build a great Ark under divine guidance (Quran 11:36-37).\n\nWhenever passing mockers ridiculed building a ship on dry land, Nuh calmly replied that their turn for sorrow would soon arrive (Quran 11:38)."
            ),
            StoryPage(
                pageTitleBn = "৪. মহাপ্লাবন ও পুত্রের প্রতি শেষ আহ্বান",
                pageTitleEn = "4. The Great Flood & Trial of His Son",
                contentBn = "অতঃপর আল্লাহর প্রতিশ্রুতি সত্য হলো—তন্দুর (চুলা) থেকে পানি উথলে উঠল, আসমান থেকে মুষলধারে বৃষ্টি নামল ও জমিনের প্রস্রবণসমূহ ফেটে পড়ল (সূরা আল-কামার ৫৪:১১-১২)। আল্লাহর হুকুমে নূহ (আ.) প্রতিটি প্রাণীর এক জোড়া, তাঁর ঈমানদার পরিবার ও অল্পসংখ্যক মুমিনকে নৌকায় তুলে নিলেন (সূরা হূদ ১১:৪০)।\n\nপাহাড়সম ঢেউয়ের মাঝে নূহ (আ.) তাঁর অবাধ্য পুত্রকে ডেকে বললেন, 'বৎস! আমাদের সাথে নৌকায় ওঠো।' কিন্তু সে পাহাড়ে আশ্রয় নেওয়ার অহংকারে অনড় রইল ও ডুবে গেল। নূহ (আ.) পুত্রের জন্য ফরিয়াদ করলে আল্লাহ স্পষ্ট করে দিলেন যে ঈমানহীন আত্মীয়তা কারো মুক্তির ভিত্তি হতে পারে না (সূরা হূদ ১১:৪৫-৪৬)।",
                contentEn = "Then the promised hour struck: skies poured torrents and springs burst from the earth (Quran 54:11-12). Nuh (AS) boarded pairs of every creature, believers, and faithful family members (Quran 11:40).\n\nSeeing his disbelieving son apart in towering waves, Nuh pleaded with him to embark, yet the son insisted a mountain could save him and drowned. Allah reminded Nuh that faith—not bloodline—defines a prophet's true household (Quran 11:45-46)."
            ),
            StoryPage(
                pageTitleBn = "৫. জূদী পাহাড়ে অবতরণ ও শান্তির সূচনা",
                pageTitleEn = "5. Landing on Mount Judi & New Beginning",
                contentBn = "অবাধ্য জাতির ওপর থেকে আজাব সমাপ্ত হলে আল্লাহ আসমান ও জমিনকে নির্দেশ দিলেন: 'হে পৃথিবী! তুমি তোমার পানি গিলে ফেলো এবং হে আকাশ! থেমে যাও।' ধীরে ধীরে পানি কমে গেল এবং নৌকাটি জূদী পাহাড়ে গিয়ে স্থির হলো (সূরা হূদ ১১:৪৪)।\n\nআল্লাহর পক্ষ থেকে শান্তি ও বরকতের ঘোষণা দিয়ে নূহ (আ.) ও মুমিনগণ নিরাপদে অবতরণ করলেন (সূরা হূদ ১১:৪৮)। এভাবেই দীর্ঘ ৯৫০ বছরের ধৈর্য, তাওয়াক্কুল ও তাওহীদের এক মহাকাব্যিক অধ্যায় সমাপ্ত হলো।",
                contentEn = "Once the decree was fulfilled, Allah commanded earth to swallow its water and sky to cease, bringing the Ark safely to rest upon Mount Judi (Quran 11:44).\n\nNuh (AS) and the believers disembarked in peace and blessings from Allah (Quran 11:48), leaving an enduring monument to patience and trust."
            )
        ),

        "prophet_ibrahim" to listOf(
            StoryPage(
                pageTitleBn = "১. সত্যের অন্বেষণ ও পিতার প্রতি কোমল দাওয়াত",
                pageTitleEn = "1. Calling His Father With Gentleness",
                contentBn = "ইবরাহিম (আ.) এমন এক সমাজে জন্মগ্রহণ করেন যেখানে মানুষ মাটি-পাথরের মূর্তি এবং নক্ষত্রের উপাসনা করত। কৈশোর থেকেই তিনি বিশুদ্ধ ফিতরাত ও যুক্তি দিয়ে পিতা আজরকে অত্যন্ত কোমল ভাষায় বুঝিয়েছিলেন: 'হে আমার পিতা! আপনি এমন বস্তুর ইবাদত কেন করেন যা শোনে না, দেখে না এবং আপনার কোনো উপকারও করতে পারে না?' (সূরা মারইয়াম ১৯:৪২)।\n\nতাঁর পিতা ক্রুদ্ধ হয়ে পাথর মারার হুমকি দিলেও ইবরাহিম (আ.) ভদ্রতা হারাননি—তিনি 'সালামুন আলাইকা' বলে পিতার জন্য ক্ষমা প্রার্থনার প্রতিশ্রুতি দেন (সূরা মারইয়াম ১৯:৪৬-৪৭)।",
                contentEn = "Born into a society worshipping carved idols and celestial bodies, young Ibrahim (AS) gently reasoned with his father Azar: why worship what neither hears, sees, nor benefits you? (Quran 19:42).\n\nEven when threatened with stoning, Ibrahim responded with calm dignity and promised to pray for his father's guidance (Quran 19:46-47)."
            ),
            StoryPage(
                pageTitleBn = "২. নক্ষত্র, চাঁদ ও সূর্য পূজারির সামনে যুক্তি",
                pageTitleEn = "2. Reasoning With Worshippers of the Skies",
                contentBn = "যারা গ্রহ-নক্ষত্রের উপাসনা করত, তাদের ভ্রান্তি ধরিয়ে দিতে ইবরাহিম (আ.) রাতের তারা, চাঁদ ও সূর্য ডুবে যাওয়ার প্রকৃত অর্থ তুলে ধরেন। প্রতিটি উজ্জ্বল বস্তুই যখন অস্তমিত হয়ে যায়, তখন তিনি ঘোষণা করেন: 'আমি অস্তগামী বস্তুগুলোকে ভালোবাসি না; আমি আমার মুখমণ্ডল একনিষ্ঠভাবে সেই সত্তার দিকে ফেরালাম যিনি আকাশমণ্ডলী ও পৃথিবী সৃষ্টি করেছেন।' (সূরা আল-আনআম ৬:৭৬-৭৯)।",
                contentEn = "To awaken those who revered stars, moon, and sun, Ibrahim (AS) pointed out that every created body sets and fades—none deserves worship. He proclaimed: 'I have turned my face toward Him who created the heavens and the earth, inclining toward truth' (Quran 6:76-79)."
            ),
            StoryPage(
                pageTitleBn = "৩. মূর্তি ভাঙা ও বিবেক জাগানো প্রশ্ন",
                pageTitleEn = "3. Exposing Helpless Idols",
                contentBn = "শহরের সবাই উৎসবের জন্য বাইরে গেলে ইবরাহিম (আ.) মন্দিরে প্রবেশ করে বড় মূর্তিটি ছাড়া বাকি মূর্তিগুলো ভেঙে টুকরো করে বড়টির কাঁধে কুঠার রেখে দেন (সূরা আল-আম্বিয়া ২১:৫৭-৫৮)। লোকজন ফিরে এসে তাঁকে জিজ্ঞাসাবাদ করলে তিনি বলেন, 'বড় মূর্তিটিই তো কুঠার হাতে নিয়ে আছে—পারলে তাদের জিজ্ঞেস করো, যদি তারা কথা বলতে পারে!'\n\nমুহূর্তের জন্য তাদের বিবেক কেঁপে উঠল এবং তারা স্বীকার করল যে এই মূর্তিগুলো কথাও বলতে পারে না (সূরা আল-আম্বিয়া ২১:৬৩-৬৫)।",
                contentEn = "While the townsfolk attended a festival, Ibrahim (AS) broke the smaller idols and hung the axe on the largest idol (Quran 21:57-58). Questioned before the assembly, he challenged them: 'Ask them, if they can speak!'\n\nConfounded, they briefly admitted their idols could not speak or defend themselves before turning to force instead of truth (Quran 21:63-65)."
            ),
            StoryPage(
                pageTitleBn = "৪. নমরুদের অগ্নিকুণ্ড ও আল্লাহর অসাধ্য সাধ্য",
                pageTitleEn = "4. Into the Blazing Fire With Full Tawakkul",
                contentBn = "যুক্তিতে পরাজিত হয়ে অত্যাচারী শাসক ও জনতা সিদ্ধান্ত নিল তাঁকে জীবন্ত পুড়িয়ে মারার। বিশাল অগ্নিকুণ্ড জ্বালিয়ে তাঁকে নিক্ষেপ করা হলো। সহিহ বুখারিতে (৪৫৬৩) ইবনে আব্বাস (রা.) বর্ণনা করেন, আগুনে নিক্ষিপ্ত হওয়ার মুহূর্তে ইবরাহিম (আ.) বলেছিলেন: 'হাসবুনাল্লাহু ওয়া নি‘মাল ওয়াকিল' (আমাদের জন্য আল্লাহই যথেষ্ট এবং তিনি কত উত্তম কর্মবিধায়ক)।\n\nসঙ্গে সঙ্গে আল্লাহ আগুনকে নির্দেশ দিলেন: 'হে আগুন! ইবরাহিমের জন্য শীতল ও শান্তিময় হয়ে যাও।' (সূরা আল-আম্বিয়া ২১:৬৯)। আগুন কেবল তাঁর বাঁধন পুড়িয়ে দিল, শরীরের একটি লোমও স্পর্শ করতে পারল না।",
                contentEn = "Defeated in reason, the tyrants built a towering furnace and hurled Ibrahim (AS) into it. Ibn Abbas (RA) narrated in Sahih al-Bukhari (4563) that his words at that moment were: 'Hasbunallahu wa ni'mal-Wakil (Allah is sufficient for us, and He is the best Disposer of affairs).'\n\nAllah commanded: 'O fire, be coolness and safety upon Ibrahim' (Quran 21:69), leaving him completely unharmed."
            ),
            StoryPage(
                pageTitleBn = "৫. মক্কায় হিজরত ও কাবাঘর নির্মাণ",
                pageTitleEn = "5. Building the Sacred Ka'bah in Makkah",
                contentBn = "পরবর্তী জীবনে ইবরাহিম (আ.) আল্লাহর নির্দেশে তাঁর স্ত্রী হাজেরা (আ.) ও শিশুপুত্র ইসমাইল (আ.)-কে মক্কার জনমানবহীন উপত্যকায় রেখে আসেন এবং তাঁদের জন্য রিযিক ও নিরাপত্তার দোয়া করেন—যা থেকেই যমযমের ঝরনা প্রবাহিত হয় (সূরা ইবরাহিম ১৪:৩৭; সহিহ বুখারি ৩৩৬৪)।\n\nবহু বছর পর ইসমাইল (আ.)-কে সাথে নিয়ে ইবরাহিম (আ.) পবিত্র কাবাঘরের ভিত্তি পুনর্নির্মাণ করেন এবং দোয়া করেন যেন আল্লাহ এখান থেকে শেষ নবী মুহাম্মাদ ﷺ-কে প্রেরণ করেন (সূরা আল-বাকারা ২:১২৭-১২৯)।",
                contentEn = "Later, by divine command, Ibrahim (AS) settled Hajar (AS) and infant Ismail (AS) in the barren valley of Makkah and prayed for provision and protection—where Allah caused the spring of Zamzam to gush forth (Quran 14:37; Bukhari 3364).\n\nYears later, father and son raised the foundations of the Ka'bah together, praying for future generations and a Messenger from among them (Quran 2:127-129)."
            )
        ),

        "prophet_ismail" to listOf(
            StoryPage(
                pageTitleBn = "১. যমযমের উপত্যকায় তাওয়াক্কুলের সূচনা",
                pageTitleEn = "1. Growing Up by the Spring of Zamzam",
                contentBn = "হযরত ইবরাহিম (আ.) আল্লাহর হুকুমে হাজেরা (আ.) ও শিশুপুত্র ইসমাইল (আ.)-কে কাবা প্রাঙ্গণের কাছে রেখে ফিরে যাওয়ার সময় হাজেরা (আ.) জিজ্ঞেস করলেন: 'আল্লাহ কি আপনাকে এর নির্দেশ দিয়েছেন?' ইবরাহিম (আ.) 'হ্যাঁ' বললে হাজেরা (আ.) দৃঢ়বিশ্বাসে বললেন: 'তাহলে আল্লাহ আমাদের কখনো ধ্বংস করবেন না।' (সহিহ বুখারি ৩৩৬৪)।\n\nপানি ফুরিয়ে গেলে হাজেরা (আ.) সাফা ও মারওয়া পাহাড়ে সাতবার দৌড়ান; তখন আল্লাহ ফেরেশতা জিবরীল (আ.)-এর মাধ্যমে যমযম কূপ প্রবাহিত করেন। সেই পবিত্র স্থানেই ইসমাইল (আ.) বেড়ে ওঠেন।",
                contentEn = "When Ibrahim (AS) left Hajar and infant Ismail (AS) near the sacred site in Makkah and confirmed it was Allah's command, Hajar replied with certainty: 'Then He will not abandon us' (Bukhari 3364).\n\nAfter running between Safa and Marwah seeking water, Allah caused Zamzam to spring forth by Jibril (AS), and Ismail (AS) grew up in that blessed valley."
            ),
            StoryPage(
                pageTitleBn = "২. কুরবানির স্বপ্ন ও পুত্রের অপূর্ব উত্তর",
                pageTitleEn = "2. The Vision of Sacrifice & Willing Submission",
                contentBn = "ইসমাইল (আ.) যখন পিতার সাথে চলাফেরার বয়সে পৌঁছান, তখন ইবরাহিম (আ.) স্বপ্নে দেখলেন যে তিনি প্রিয় পুত্রকে কুরবানি করছেন—আর নবীদের স্বপ্ন সত্য ওহি হয়ে থাকে। পিতা স্নেহভরে সন্তানকে বিষয়টি জানালে ইসমাইল (আ.) বিন্দুমাত্র বিচলিত না হয়ে বললেন:\n\n'হে আমার পিতা! আপনাকে যা আদেশ করা হয়েছে তা-ই পালন করুন; ইনশাআল্লাহ আপনি আমাকে ধৈর্যশীলদের অন্তর্ভুক্ত পাবেন।' (সূরা আস-সাফফাত ৩৭:১০২)।",
                contentEn = "When Ismail (AS) reached the age of working beside his father, Ibrahim (AS) saw in a vision that he was sacrificing him. Gently asking his son's view, Ismail answered without hesitation:\n\n'O my father, do as you are commanded. You will find me, if Allah wills, of the steadfast' (Quran 37:102)."
            ),
            StoryPage(
                pageTitleBn = "৩. আনুগত্যের পরীক্ষায় উত্তীর্ণ ও মহান মুক্তিপণ",
                pageTitleEn = "3. Great Ransom & Legacy Across Generations",
                contentBn = "পিতা-পুত্র উভয়েই আল্লাহর হুকুমের সামনে পূর্ণ আত্মসমর্পণ করলেন এবং ইবরাহিম (আ.) পুত্রকে কপালে ভর দিয়ে শুইয়ে দিলেন (সূরা আস-সাফফাত ৩৭:১০৩)।\n\nঠিক সেই মুহূর্তে আল্লাহ আসমান থেকে ডাক দিলেন: 'হে ইবরাহিম! তুমি তো স্বপ্ন সত্যে পরিণত করেছ!' আল্লাহ ইসমাইল (আ.)-এর পরিবর্তে একটি মহান কুরবানির পশু প্রেরণ করলেন (৩৭:১০৪-১০৭)। সেই অবিস্মরণীয় আনুগত্যের স্মৃতিতেই মুসলিম উম্মাহ প্রতিবছর ঈদুল আজহায় কুরবানি আদায় করে।",
                contentEn = "Both submitted completely, and Ibrahim laid his son down upon his forehead (Quran 37:103).\n\nAt that decisive moment, Allah called out that Ibrahim had fulfilled the vision, ransoming Ismail with a great sacrifice (37:104-107)—an enduring legacy commemorated every Eid al-Adha."
            )
        ),

        "prophet_yusuf" to listOf(
            StoryPage(
                pageTitleBn = "১. বিস্ময়কর স্বপ্ন ও পিতার সতর্কবাণী",
                pageTitleEn = "1. The Prophetic Dream & Father's Counsel",
                contentBn = "বালক ইউসুফ (আ.) তাঁর পিতা নবী ইয়াকুব (আ.)-কে এসে বললেন: 'হে আমার পিতা! আমি স্বপ্নে দেখেছি এগারোটি নক্ষত্র, সূর্য এবং চাঁদ আমাকে সিজদা করছে।' (সূরা ইউসুফ ১২:৪)।\n\nপ্রজ্ঞাবান পিতা বুঝলেন আল্লাহ ইউসুফকে নবুয়ত ও উচ্চ মর্যাদার জন্য মনোনীত করবেন। তাই তিনি সতর্ক করলেন যেন এই স্বপ্নের কথা তাঁর ভাইদের সামনে না বলা হয়, পাছে শয়তান তাদের মনে হিংসার আগুন জ্বালিয়ে দেয় (১২:৫-৬)।",
                contentEn = "Young Yusuf (AS) told his father Ya'qub (AS) of a dream in which eleven stars, the sun, and the moon prostrated to him (Quran 12:4).\n\nRecognizing signs of future honor and prophethood, Ya'qub tenderly advised him not to share the dream with his brothers lest envy incite harm (12:5-6)."
            ),
            StoryPage(
                pageTitleBn = "২. ভাইদের ষড়যন্ত্র ও অন্ধকূপ",
                pageTitleEn = "2. Betrayal & The Dark Well",
                contentBn = "ইউসুফ ও তাঁর ছোট ভাই বিনইয়ামিনের প্রতি পিতার গভীর স্নেহ দেখে সৎভাইয়েরা ঈর্ষান্বিত হয়ে উঠল। তারা পিতাকে খেলার কথা বলে রাজি করিয়ে ইউসুফ (আ.)-কে দূরে নিয়ে গেল এবং এক গভীর অন্ধকূপে ফেলে দিল (সূরা ইউসুফ ১২:১৫)।\n\nবাড়ি ফিরে তারা রক্তমাখা জামা দেখিয়ে নেকড়ে বাঘের মিথ্যা গল্প সাজাল। শোকে মুহ্যমান ইয়াকুব (আ.) ধৈর্যের পথ বেছে নিয়ে বললেন: 'সাবরুন জামিল—উত্তম ধৈর্যই আমার অবলম্বন।' (১২:১৮)। এদিকে এক কাফেলা কূপ থেকে পানি তুলতে গিয়ে ইউসুফকে উদ্ধার করে মিসরের বাজারে দাস হিসেবে বিক্রি করে দেয়।",
                contentEn = "Envious of their father's affection, the brothers persuaded Ya'qub to let Yusuf accompany them, then cast him into a deep well (Quran 12:15), returning with a bloodstained shirt and a false tale of a wolf. Ya'qub turned to Allah in 'beautiful patience' (12:18).\n\nA passing caravan drew Yusuf from the well and sold him in Egypt."
            ),
            StoryPage(
                pageTitleBn = "৩. মিসরের প্রাসাদ ও চারিত্রিক পবিত্রতা",
                pageTitleEn = "3. Integrity & Chastity in Egypt",
                contentBn = "মিসরের এক উচ্চপদস্থ কর্মকর্তা আযিয ইউসুফ (আ.)-কে কিনে এনে স্ত্রীকে বললেন তাঁকে সম্মানের সাথে রাখতে (১২:২১)। যৌবনে পদার্পণ করলে আল্লাহ তাঁকে প্রজ্ঞা ও জ্ঞান দান করলেন। সেই প্রাসাদে যখন কঠিন প্রলোভন ও পাপের আহ্বান এলো, তখন ইউসুফ (আ.) দরজার দিকে ছুটে গিয়ে আল্লাহর আশ্রয় চাইলেন: 'মা‘আযাল্লাহ—আল্লাহর আশ্রয় চাই! নিশ্চয়ই তিনি আমার প্রতিপালক, আমাকে উত্তম আশ্রয় দিয়েছেন।' (১২:২৩)।\n\nনির্দোষ হওয়া সত্ত্বেও সম্মান রক্ষার্থে তিনি কারাগারকেই বেছে নিলেন এবং আল্লাহর কাছে প্রলোভনের চেয়ে জেলখানাকেই শ্রেয় বলে দোয়া করলেন (১২:৩৩)।",
                contentEn = "Purchased by a high Egyptian official who urged his wife to honor him (Quran 12:21), Yusuf grew in wisdom and integrity. When tested with fierce temptation inside the palace, he fled toward the door seeking Allah's refuge (12:23).\n\nThough proven innocent, Yusuf chose imprisonment over moral compromise, praying that prison was dearer to him than disobedience to Allah (12:33)."
            ),
            StoryPage(
                pageTitleBn = "৪. কারাগারে দাওয়াত ও স্বপ্নের ব্যাখ্যা",
                pageTitleEn = "4. Teaching Tawhid in Prison & Dream Interpretation",
                contentBn = "কারাগারেও ইউসুফ (আ.) হতাশ না হয়ে সৎ চরিত্র ও মানুষের সেবায় যুক্ত হলেন। দুই বন্দি যুবক নিজেদের স্বপ্নের ব্যাখ্যা জানতে এলে তিনি ব্যাখ্যা দেওয়ার আগে প্রজ্ঞার সাথে তাদেরকে এক আল্লাহর তাওহীদের দাওয়াত দিলেন (১২:৩৭-৪০)। এরপর নির্ভুলভাবে বললেন, একজন মুক্তি পেয়ে বাদশাহর সাকি হবে ও অপরজন মৃত্যুদণ্ড পাবে—এবং ঠিক তা-ই ঘটল।\n\nআরও কয়েক বছর পর মিসরের বাদশাহ সাতটি মোটা গাভীকে সাতটি শীর্ণ গাভীর খেয়ে ফেলার অদ্ভুত স্বপ্ন দেখলেন। তখন সেই মুক্তিপ্রাপ্ত ব্যক্তি ইউসুফ (আ.)-এর কথা স্মরণ করল। ইউসুফ (আ.) শুধু স্বপ্নের অর্থই বললেন না, বরং সাত বছরের সুসময় ও পরবর্তী সাত বছরের দুর্ভিক্ষ মোকাবিলার সুপরিকল্পিত খাদ্য-নীতিও বলে দিলেন (১২:৪৭-৪৯)।",
                contentEn = "Even in prison, Yusuf served others with kindness and used two inmates' dreams as an opening to invite them to pure Tawhid before giving accurate interpretations (Quran 12:37-40).\n\nYears later, when the king dreamed of seven lean cows devouring seven fat cows, Yusuf was remembered. From prison, he interpreted the seven years of harvest and seven years of famine, outlining a wise national food-storage strategy (12:47-49)."
            ),
            StoryPage(
                pageTitleBn = "৫. নির্দোষ প্রমাণ ও মিসরের কোষাগারের দায়িত্ব",
                pageTitleEn = "5. Vindication & Stewardship of Egypt's Treasury",
                contentBn = "মুক্তি পাওয়ার আগে ইউসুফ (আ.) দাবি করলেন যেন বাদশাহ তাঁর নির্দোষিতা প্রকাশ্যে যাচাই করেন, যাতে ভবিষ্যতে কেউ তাঁর সততা নিয়ে প্রশ্ন না তোলে। সংশ্লিষ্ট নারীরা সত্য স্বীকার করলে তাঁর পবিত্রতা সূর্যের মতো স্পষ্ট হলো (১২:৫১-৫৩)।\n\nঅতঃপর মিসরের বাদশাহ তাঁকে সাদরে সম্মানিত পদে অধিষ্ঠিত করলেন এবং ইউসুফ (আ.) দুর্ভিক্ষ মোকাবিলায় আমানতদারিতা ও দক্ষতার সাথে দেশের খাদ্য ও অর্থ ব্যবস্থাপনা পরিচালনার দায়িত্ব নিলেন (১২:৫৪-৫৫)।",
                contentEn = "Before leaving prison, Yusuf insisted on a full inquiry clearing his honor so no shadow of doubt remained; the truth was openly testified (Quran 12:51-53).\n\nAppointed over Egypt's storehouses with full trust, Yusuf managed the abundant years and saved Egypt and neighboring lands when famine struck (12:54-55)."
            ),
            StoryPage(
                pageTitleBn = "৬. ভাইদের আগমন, মহৎ ক্ষমা ও স্বপ্নের বাস্তবায়ন",
                pageTitleEn = "6. Reunion, Noble Forgiveness & Fulfillment",
                contentBn = "দুর্ভিক্ষে খাদ্য সংগ্রহ করতে কেনান থেকে ইউসুফ (আ.)-এর সেই ভাইয়েরাই মিসরে এলো। প্রজ্ঞাপূর্ণ কৌশলে ছোট ভাই বিনইয়ামিনকে কাছে রাখার পর এক পর্যায়ে ইউসুফ (আ.) নিজের প্রকৃত পরিচয় প্রকাশ করলেন। ভাইয়েরা ভয়ে ও লজ্জায় নত হয়ে নিজেদের ভুল স্বীকার করল।\n\nপ্রতিশোধের সমস্ত ক্ষমতা হাতে থাকা সত্ত্বেও নবী ইউসুফ (আ.) বললেন: 'আজ তোমাদের বিরুদ্ধে কোনো ভর্ৎসনা নেই; আল্লাহ তোমাদের ক্ষমা করুন!' (১২:৯২)। অতঃপর বৃদ্ধ পিতা-মাতা ও এগারো ভাই মিসরে এলে তাঁরা সম্মানসূচক সিজদায় লুটিয়ে পড়লেন এবং ইউসুফ (আ.) বললেন: 'হে আমার পিতা! এটাই আমার পূর্বের স্বপ্নের বাস্তব ব্যাখ্যা; আল্লাহ একে সত্যে পরিণত করেছেন।' (১২:১০০)।",
                contentEn = "When famine drove his brothers to Egypt for grain, Yusuf carefully orchestrated reuniting with his younger brother Binyamin before finally revealing his identity. Terrified and ashamed, his brothers confessed their wrong.\n\nHolding absolute authority, Yusuf chose mercy: 'No blame upon you today; may Allah forgive you' (Quran 12:92). When Ya'qub and the family arrived and bowed in honor, Yusuf looked upon his father and declared his childhood dream fulfilled by Allah's grace (12:100)."
            )
        ),

        "prophet_musa" to listOf(
            StoryPage(
                pageTitleBn = "১. নীল নদে ভাসানো ও ফেরাউনের প্রাসাদে লালন",
                pageTitleEn = "1. Cast Into the Nile & Raised in the Palace",
                contentBn = "মিসরের অত্যাচারী ফেরাউন বনি ইসরাঈলের নবজাতক পুত্র সন্তানদের হত্যা করার হুকুম জারি করেছিল (সূরা আল-কাসাস ২৮:৪)। এমন আতঙ্কময় সময়ে মূসা (আ.) জন্ম নিলে আল্লাহ তাঁর মায়ের অন্তরে ওহি প্রেরণ করলেন শিশুটিকে দুধ পান করিয়ে একটি বাক্সে করে নীল নদে ভাসিয়ে দিতে—এবং অঙ্গীকার করলেন যে তিনি শিশুটিকে মায়ের কোলেই ফিরিয়ে দেবেন ও রাসূল বানাবেন (২৮:৭)।\n\nআল্লাহর কুদরতে ফেরাউনের স্ত্রী আসিয়া (আ.)-ই নদী থেকে শিশুটিকে তুলে নিলেন এবং তাঁকে হত্যা না করার অনুরোধ জানালেন। অন্য কোনো ধাত্রীর দুধ মূসা (আ.) গ্রহণ না করায় শেষ পর্যন্ত তাঁর মাকেই দুধ-মা হিসেবে নিযুক্ত করা হলো (২৮:১২-১৩)!",
                contentEn = "When Fir'awn ordered the slaughter of every newborn Israelite boy, Allah inspired Musa's mother to place her infant in a chest upon the Nile, promising to return him safely and make him a Messenger (Quran 28:4, 7).\n\nFir'awn's righteous wife Asiyah rescued the child from the river. Because infant Musa refused all wet nurses, Allah reunited him right back into his own mother's arms inside the palace (28:12-13)."
            ),
            StoryPage(
                pageTitleBn = "২. মাদইয়ানে প্রবাস ও তূর পাহাড়ে ওহি",
                pageTitleEn = "2. Years in Madyan & Prophethood at Mount Tur",
                contentBn = "যৌবনে এক অত্যাচারীকে প্রতিহত করতে গিয়ে অনিচ্ছাকৃত দুর্ঘটনার পর মূসা (আ.) নিরাপদ আশ্রয়ের খোঁজে মাদইয়ানে চলে যান। সেখানে কূপের ধারে দুই সৎ নারীর মেষপালের পানি পান করিয়ে তিনি আশ্রয় ও কর্মসংস্থান লাভ করেন এবং তাদের একজনকে বিয়ে করে দীর্ঘ আট থেকে দশ বছর সততা ও পরিশ্রমের সাথে দায়িত্ব পালন করেন (সূরা আল-কাসাস ২৮:২৩-২৮)।\n\nপরিবারসহ ফিরে আসার পথে তূর পর্বতের পাদদেশে আগুনের আলো দেখে এগিয়ে গেলে আল্লাহ সরাসরি তাঁর সাথে কথা বলেন, তাঁকে নবুয়ত দান করেন এবং লাঠি ও উজ্জ্বল হাতের মুজিযাসহ ফেরাউনের কাছে দাওয়াতের দায়িত্ব দেন (সূরা ত্বা-হা ২০:৯-২৪)।",
                contentEn = "Forced to flee Egypt after an unintended incident defending an oppressed man, Musa (AS) reached Madyan, chivalrously helped two modest women water their flock, and worked honorably for eight to ten years (Quran 28:23-28).\n\nOn his journey back, at Mount Tur, Allah spoke directly to Musa, bestowed prophethood upon him, and equipped him and his brother Harun (AS) to call Fir'awn to truth (Quran 20:9-24)."
            ),
            StoryPage(
                pageTitleBn = "৩. জাদুকরদের পরাজয় ও ঈমানের ঘোষণা",
                pageTitleEn = "3. Triumph Over Magicians & Their Instant Faith",
                contentBn = "ফেরাউনের সামনে মূসা (আ.) ও হারুন (আ.) তাওহীদ ও বনি ইসরাঈলের মুক্তির দাবি জানালে ফেরাউন অহংকারে তা অস্বীকার করে এবং উৎসবের দিনে রাজ্যের শ্রেষ্ঠ জাদুকরদের সাথে মোকাবিলার আয়োজন করে। জাদুকররা রশি ও লাঠি ফেললে সেগুলো সাপের মতো দেখাতে লাগল (সূরা ত্বা-হা ২০:৬৫-৬৬)।\n\nআল্লাহর নির্দেশে মূসা (আ.) লাঠি নিক্ষেপ করলে তা প্রকৃত অজগরে পরিণত হয়ে জাদুগুলো গ্রাস করে ফেলল। সত্য স্পষ্ট বুঝতে পেরে জাদুকরেরা সঙ্গে সঙ্গে সিজদায় লুটিয়ে পড়ে ঘোষণা করল: 'আমরা বিশ্বজগতের রব—মূসা ও হারুনের রবের ওপর ঈমান আনলাম।' ফেরাউনের মৃত্যুদণ্ডের হুমকিও তাদের ঈমান টলাতে পারেনি (২০:৭০-৭৩)।",
                contentEn = "Before Fir'awn's court on the festival day, master sorcerers cast ropes and staffs that appeared to slither. Allah told Musa not to fear; when Musa cast his staff, it devoured their illusions (Quran 20:65-69).\n\nRecognizing real miracle from sleight of hand, the sorcerers fell in prostration declaring faith in the Lord of Musa and Harun, defying Fir'awn's threats of torture (20:70-73)."
            ),
            StoryPage(
                pageTitleBn = "৪. নৈশ অভিযান ও লোহিত সাগরের তীরে সংকট",
                pageTitleEn = "4. Night Exodus & Trapped Before the Sea",
                contentBn = "একের পর এক নিদর্শন ও সতর্কবার্তা পাওয়ার পরও ফেরাউনের হৃদয় নরম হয়নি। অবশেষে আল্লাহর আদেশে মূসা (আ.) বনি ইসরাঈলকে নিয়ে রাতের অন্ধকারে মিসর ত্যাগ করেন (সূরা আশ-শুআরা ২৬:৫২)।\n\nভোরবেলা ফেরাউন বিশাল সশস্ত্র বাহিনী নিয়ে পিছু ধাওয়া করে এবং সাগরের তীরে তাদের নাগাল পেয়ে যায়। সামনে উত্তাল সাগর আর পেছনে মৃত্যুদূতের মতো সৈন্যদল! আতঙ্কিত বনি ইসরাঈল চিৎকার করে বলল, 'আমরা তো ধরা পড়ে গেলাম!' ঠিক তখন মূসা (আ.) অবিচল বিশ্বাস নিয়ে ঘোষণা করলেন: 'কখনোই নয়! আমার সাথে আমার রব আছেন, তিনিই আমাকে পথ দেখাবেন।' (২৬:৬১-৬২)।",
                contentEn = "After repeated clear signs, Allah ordered Musa (AS) to lead Bani Israel out of Egypt by night (Quran 26:52). Fir'awn pursued them with a massive army until catching sight of them at sunrise beside the sea.\n\nSeeing the ocean ahead and soldiers behind, Bani Israel panicked, crying they were trapped. Musa (AS) stood resolute: 'No! Indeed, with me is my Lord; He will guide me' (26:61-62)."
            ),
            StoryPage(
                pageTitleBn = "৫. সাগরে বারো পথ ও ফেরাউনের সলিল সমাধি",
                pageTitleEn = "5. Parting of the Sea & Downfall of Fir'awn",
                contentBn = "আল্লাহ মূসা (আ.)-কে আদেশ দিলেন: 'তোমার লাঠি দিয়ে সাগরে আঘাত করো।' আঘাত করার সাথে সাথে সাগর দ্বিধা বিভক্ত হয়ে গেল এবং প্রতিটি অংশ বিশাল পাহাড়ের মতো স্থির দাঁড়িয়ে শুকনো পথ তৈরি করল (সূরা আশ-শুআরা ২৬:৬৩)।\n\nবনি ইসরাঈল নিরাপদে পার হয়ে যাওয়ার পর ফেরাউন তার বাহিনীসহ সেই পথে নেমে পড়ল; ঠিক মাঝামাঝি পৌঁছলে সাগর আবার পূর্বাবস্থায় ফিরে এসে ফেরাউন ও তার দলবলকে ডুবিয়ে দিল। ডুবন্ত মুহূর্তে ফেরাউন ঈমান আনার দাবি করলেও তা আর কবুল হয়নি (সূরা ইউনুস ১০:৯০-৯১)।",
                contentEn = "Allah commanded Musa to strike the sea with his staff. Instantly the waters parted, each side towering like a great mountain, revealing a dry path (Quran 26:63).\n\nOnce the believers crossed safely, Fir'awn and his troops charged into the gap—only for the waters to crash back over them. His last-second cry of belief came too late (Quran 10:90-91)."
            ),
            StoryPage(
                pageTitleBn = "৬. তূর পর্বতে তাওরাত ও ধৈর্যের শিক্ষা",
                pageTitleEn = "6. Receiving the Torah & Leadership Lessons",
                contentBn = "মুক্তির পরও মূসা (আ.)-কে বহু পরীক্ষা ও জাতির অবাধ্যতার মোকাবিলা করতে হয়েছে। তূর পাহাড়ে চল্লিশ রাত ইবাদতের পর আল্লাহ তাঁকে তাওরাত কিতাব দান করেন (সূরা আল-আ‘রাফ ৭:১৪২-১৪৫)।\n\nসামিরীর বাছুর পূজা থেকে শুরু করে নানা অকৃতজ্ঞতার পরও তিনি জাতিকে তাওহীদ ও শরিয়তের পথে পরিচালিত করে গেছেন। মূসা (আ.)-এর জীবন শেখায়—বড় জালিমের সামনেও নির্ভীক তাওয়াক্কুলই বিজয়ের মূল চাবিকাঠি।",
                contentEn = "After deliverance, Musa (AS) fasted and worshipped forty nights at Mount Tur to receive the Tablets of the Torah (Quran 7:142-145), patiently guiding a stubborn community through trials.\n\nHis life stands forever as proof that fearless reliance on Allah overcomes the greatest tyranny on earth."
            )
        ),

        "prophet_yunus" to listOf(
            StoryPage(
                pageTitleBn = "১. নিনাওয়া ত্যাগ ও সমুদ্রের লটারি",
                pageTitleEn = "1. Leaving Nineveh & Lots Drawn at Sea",
                contentBn = "নূহ-পরবর্তী যুগে নিনাওয়ার অধিবাসীদের প্রতি হযরত ইউনুস (আ.) প্রেরিত হয়েছিলেন। দীর্ঘদিন দাওয়াতের পরও জাতি সাড়া না দেওয়ায় তিনি আল্লাহর অনুমতির অপেক্ষা না করেই বিরক্ত হয়ে এলাকা ত্যাগ করেন (সূরা আল-আম্বিয়া ২১:৮৭)।\n\nএকটি বোঝাই জাহাজে ওঠার পর উত্তাল ঝড় দেখা দিলে নাবিকেরা বোঝা কমাতে লটারি করে; পরপর কয়েকবার ইউনুস (আ.)-এর নামই উঠে আসে। ফলে তাঁকে সমুদ্রে নিক্ষেপ করা হয় এবং আল্লাহর নির্দেশে এক বিশাল মাছ তাঁকে অক্ষত অবস্থায় গিলে ফেলে (সূরা আস-সাফফাত ৩৭:১৪০-১৪২)।",
                contentEn = "Sent to the people of Nineveh, Prophet Yunus (AS) grew frustrated by their rejection and departed before receiving Allah's permission (Quran 21:87).\n\nAboard an overloaded ship caught in a violent storm, lots were cast to lighten the vessel—and repeatedly fell upon Yunus. Cast into the sea, a giant fish swallowed him whole without harming him (Quran 37:140-142)."
            ),
            StoryPage(
                pageTitleBn = "২. তিন স্তরের অন্ধকার ও অবিস্মরণীয় তাসবিহ",
                pageTitleEn = "2. Prayer From Three Layers of Darkness",
                contentBn = "রাতের অন্ধকার, গভীর সমুদ্রের অন্ধকার এবং বিশাল মাছের পেটের অন্ধকার—এই তিন স্তরের ঘোর অমানিশায় ইউনুস (আ.) জ্ঞান হারাননি; বরং অনুতপ্ত হৃদয়ে আল্লাহকে ডাকলেন:\n\n'লা ইলাহা ইল্লা আনতা সুবহানাকা ইন্নি কুনতু মিনায যালিমিন'—আপনি ছাড়া কোনো ইলাহ নেই, আপনি মহাপবিত্র; নিশ্চয়ই আমি নিজের ওপর জুলুমকারীদের অন্তর্ভুক্ত ছিলাম (২১:৮৭)। এই তাসবিহকে রাসূলুল্লাহ ﷺ মুমিনের বিপদমুক্তির অনন্য দোয়া হিসেবে শিক্ষা দিয়েছেন (তিরমিযী ৩৫০৫)।",
                contentEn = "Inside three layers of darkness—night, ocean depths, and the whale's belly—Yunus (AS) called out with pure humility: 'La ilaha illa Anta, Subhanaka inni kuntu minaz-zalimin' (Quran 21:87).\n\nThe Prophet ﷺ confirmed that no believer recites this supplication in distress without Allah answering them (Tirmidhi 3505)."
            ),
            StoryPage(
                pageTitleBn = "৩. উপকূলে মুক্তি ও এক লক্ষ মানুষের তাওবা",
                pageTitleEn = "3. Deliverance & Whole City's Repentance",
                contentBn = "আল্লাহ তাঁর কাতর তাসবিহ কবুল করলেন; মাছটি তাঁকে অসুস্থ ও দুর্বল অবস্থায় উপকূলে উগড়ে দিলে আল্লাহ সেখানে ছায়া ও পুষ্টির জন্য লাউয়ের লতানো গাছ উৎপন্ন করেন (সূরা আস-সাফফাত ৩৭:১৪৫-১৪৬)।\n\nএদিকে তাঁর ফেলে আসা এক লক্ষ বা তারও বেশি অধিবাসী আজাবের পূর্বাভাস দেখে আন্তরিকভাবে তাওবা ও ক্ষমা প্রার্থনা করলে আল্লাহ তাদের ওপর থেকেও শাস্তি তুলে নেন (সূরা ইউনুস ১০:৯৮; ৩৭:১৪৭-১৪৮)।",
                contentEn = "Allah answered his prayer, had the fish cast him safely onto shore, and grew a broad-leafed gourd plant to shade and nourish him while he recovered (Quran 37:145-146).\n\nMeanwhile, his city of over a hundred thousand people turned to Allah in sincere repentance, and Allah lifted the punishment and blessed them (Quran 10:98; 37:147-148)."
            )
        ),

        "prophet_ayyub" to listOf(
            StoryPage(
                pageTitleBn = "১. প্রাচুর্য থেকে দীর্ঘ রোগ-শোকের পরীক্ষা",
                pageTitleEn = "1. From Abundance to Prolonged Trial",
                contentBn = "হযরত আইয়ুব (আ.) ছিলেন বিপুল সম্পদ, সন্তান-সন্ততি ও সম্মানের অধিকারী এক নবী। আল্লাহর পক্ষ থেকে কঠিন পরীক্ষার সূচনা হলে একে একে তাঁর সম্পদ ও সন্তান-সন্ততি হারিয়ে যায় এবং দীর্ঘ বছর ধরে শরীর জটিল রোগে আক্রান্ত থাকে।\n\nএত দীর্ঘ কষ্টের পরও তাঁর জিহ্বা ও অন্তর থেকে কখনো অভিযোগ বা অকৃতজ্ঞতার একটি শব্দও বের হয়নি; তাঁর পুণ্যবতী স্ত্রী নিষ্ঠার সাথে তাঁর সেবা করে গেছেন।",
                contentEn = "Prophet Ayyub (AS) was once blessed with abundant wealth, family, and respect, yet faced years of severe illness and the loss of his livelihood and children.\n\nThrough every stage of affliction, neither bitterness nor complaint touched his tongue, while his faithful wife stood loyally by him."
            ),
            StoryPage(
                pageTitleBn = "২. বিনয়ী দোয়া ও শীতল ঝরনায় আরোগ্য",
                pageTitleEn = "2. Humble Supplication & Healing Spring",
                contentBn = "দীর্ঘ ১৮ বছরের ধৈর্যের পর (ইবনে হিব্বান ২৯০৩, সহিহ সূত্র) আইয়ুব (আ.) অত্যন্ত আদব ও বিনয়ের সাথে রবকে ডাকলেন: 'হে আমার রব! আমাকে দুঃখ-কষ্ট স্পর্শ করেছে, আর আপনি তো দয়ালুদের মধ্যে সর্বশ্রেষ্ঠ দয়ালু।' (সূরা আল-আম্বিয়া ২১:৮৩)।\n\nসঙ্গে সঙ্গে আল্লাহর দয়া নাজিল হলো। নির্দেশ এলো: 'তোমার পা দিয়ে মাটিতে আঘাত করো—এই হলো গোসল ও পান করার জন্য শীতল পানি।' তা ব্যবহার করেই তিনি সম্পূর্ণ সুস্থ হয়ে ওঠেন (সূরা সাদ ৩৮:৪২)।",
                contentEn = "Calling upon Allah with profound politeness—never accusing or demanding—Ayyub (AS) simply said: 'Adversity has touched me, and You are the Most Merciful of the merciful' (Quran 21:83).\n\nAllah commanded him to strike the earth, gushing a cool spring for bathing and drinking that restored his full health (Quran 38:42)."
            ),
            StoryPage(
                pageTitleBn = "৩. দ্বিগুণ নেয়ামত ও কুরআনিক প্রশংসা",
                pageTitleEn = "3. Double Restoration & Divine Praise",
                contentBn = "আল্লাহ আইয়ুব (আ.)-কে কেবল সুস্থতাই দেননি, বরং নিজ রহমতের নিদর্শনস্বরূপ তাঁর পরিবার ও সম্পদ দ্বিগুণ করে ফিরিয়ে দেন (সূরা আল-আম্বিয়া ২১:৮৪)।\n\nকুরআনে আল্লাহ তাআলা তাঁর উচ্চ প্রশংসা করে ঘোষণা করেছেন: 'নিশ্চয়ই আমি তাঁকে পেয়েছি পরম ধৈর্যশীল। কত উত্তম বান্দা তিনি! নিশ্চয়ই তিনি ছিলেন সর্বদা আল্লাহর অভিমুখী।' (সূরা সাদ ৩৮:৪৪)।",
                contentEn = "Not only did Allah heal his body, He restored his family and doubled them as a mercy and reminder for believers (Quran 21:84).\n\nAllah immortalized his honor in Scripture: 'Indeed, We found him patient, an excellent servant! Indeed, he was one repeatedly turning back to Allah' (Quran 38:44)."
            )
        ),

        "prophet_sulaiman" to listOf(
            StoryPage(
                pageTitleBn = "১. নবুয়ত, জ্ঞান ও অদ্বিতীয় রাজত্ব",
                pageTitleEn = "1. Wisdom & Extraordinary Kingdom",
                contentBn = "পিতা দাউদ (আ.)-এর উত্তরাধিকারী হিসেবে হযরত সুলাইমান (আ.) লাভ করেছিলেন নবুয়ত, গভীর প্রজ্ঞা এবং পাখির ভাষা বোঝার ক্ষমতা। আল্লাহ বাতাসকে তাঁর অনুগত করে দিয়েছিলেন এবং জিন ও মানুষদের নিয়ে গঠিত ছিল তাঁর সুশৃঙ্খল বাহিনী (সূরা আন-নামল ২৭:১৬-১৭)।\n\nএকবার পিঁপড়াদের উপত্যকা দিয়ে যাওয়ার সময় একটি পিঁপড়ার সতর্কবার্তা শুনে তিনি মুচকি হেসে দোয়া করলেন: 'হে আমার রব! আপনি আমাকে ও আমার পিতামাতাকে যে নেয়ামত দিয়েছেন তার কৃতজ্ঞতা আদায়ের তাওফিক দিন।' (২৭:১৯)।",
                contentEn = "Inheriting prophethood and deep wisdom from Dawud (AS), Sulaiman (AS) was granted command over the wind, jinn, and speech of birds (Quran 27:16-17).\n\nHearing an ant warn its colony as his army approached, Sulaiman smiled in gratitude and prayed to remain thankful and righteous (27:19)."
            ),
            StoryPage(
                pageTitleBn = "২. হুদহুদ পাখির অনুপস্থিতি ও সাবার সংবাদ",
                pageTitleEn = "2. The Hoopoe's Report From Sheba",
                contentBn = "বাহিনীর পাখিদের পরিদর্শনের সময় হুদহুদকে অনুপস্থিত দেখে শৃঙ্খলাভঙ্গের কারণ জানতে চাইলেন সুলাইমান (আ.) (২৭:২০-২১)। কিছুক্ষণের মধ্যেই হুদহুদ এসে গুরুত্বপূর্ণ সংবাদ দিল যে দূর সাবা (ইয়েমেন) রাজ্যের এক শক্তিশালী রানী ও তাঁর জাতি আল্লাহকে ছেড়ে সূর্যের উপাসনা করছে (২৭:২২-২৪)।\n\nসুলাইমান (আ.) অন্ধভাবে সংবাদ বিশ্বাস না করে যাচাইয়ের সিদ্ধান্ত নিলেন: 'আমরা দেখব তুমি সত্য বলছ নাকি মিথ্যাবাদী।' (২৭:২৭)।",
                contentEn = "During inspection of the birds, Sulaiman (AS) noticed the hoopoe absent (Quran 27:20-21). Soon the hoopoe returned reporting that a wealthy queen in Sheba and her people were prostrating to the sun instead of Allah (27:22-24).\n\nDemonstrating leadership discipline, Sulaiman decided to verify the report personally before acting (27:27)."
            ),
            StoryPage(
                pageTitleBn = "৩. বিসমিল্লাহ দিয়ে লেখা দাওয়াতি চিঠি",
                pageTitleEn = "3. The Noble Letter Beginning With Bismillah",
                contentBn = "সুলাইমান (আ.) হুদহুদের মাধ্যমে সাবার রানী বিলকিসের কাছে এক সংক্ষিপ্ত ও মর্যাদাপূর্ণ চিঠি পাঠালেন। রানী পরামর্শদাতাদের সামনে চিঠিটি পড়ে শোনালেন: 'নিশ্চয়ই এটি সুলাইমানের পক্ষ থেকে এবং নিশ্চয়ই তা শুরু হয়েছে পরম করুণাময়, অসীম দয়ালু আল্লাহর নামে—আমার ওপর ঔদ্ধত্য প্রদর্শন করো না এবং অনুগত (মুসলিম) হয়ে আমার কাছে এসো।' (সূরা আন-নামল ২৭:৩০-৩১)।\n\nযুদ্ধ এড়িয়ে রানী উপহার পাঠালে সুলাইমান (আ.) স্পষ্ট জানিয়ে দিলেন যে আল্লাহর প্রদত্ত নেয়ামতই তাঁর জন্য যথেষ্ট, তিনি সম্পদ নয় বরং সত্যের আনুগত্য চান (২৭:৩৬)।",
                contentEn = "Sulaiman (AS) sent a dignified letter carried by the hoopoe opening with 'Bismillahir-Rahmanir-Rahim,' calling Sheba away from arrogance to humble submission to Allah (Quran 27:30-31).\n\nWhen the queen tested him with lavish gifts, he firmly declined, stating Allah's spiritual blessings were far superior to worldly treasures (27:36)."
            ),
            StoryPage(
                pageTitleBn = "৪. রাজদরবারে নিদর্শন ও তাওহীদ গ্রহণ",
                pageTitleEn = "4. Truth Prevails in Sulaiman's Court",
                contentBn = "সাবার রানী আসার পূর্বেই সুলাইমান (আ.) এক ইলমধারী বান্দার মাধ্যমে চোখের পলকে রানীর সিংহাসন তাঁর দরবারে আনিয়ে নিলেন এবং তা দেখে বললেন: 'এটি আমার রবের অনুগ্রহ, যাতে তিনি পরীক্ষা করেন আমি কৃতজ্ঞ হই নাকি অকৃতজ্ঞ।' (২৭:৪০)।\n\nরানী নিজের সিংহাসনের সদৃশ রূপ ও কাঁচের তৈরি স্বচ্ছ প্রাসাদের দৃশ্য দেখে আল্লাহর মহিমা অনুধাবন করলেন এবং ঘোষণা দিলেন: 'হে আমার রব! আমি নিজের ওপর জুলুম করেছিলাম; এখন আমি সুলাইমানের সাথে বিশ্বজগতের রব আল্লাহর কাছে আত্মসমর্পণ (ইসলাম গ্রহণ) করলাম।' (২৭:৪৪)।",
                contentEn = "Before the queen arrived, her throne was miraculously brought in the blink of an eye—causing Sulaiman (AS) to immediately credit Allah's grace as a test of gratitude (Quran 27:40).\n\nWitnessing these clear signs and the majestic glass courtyard, the Queen of Sheba recognized truth and declared: 'My Lord, indeed I have wronged myself, and I submit with Sulaiman to Allah, Lord of the worlds' (27:44)."
            )
        ),

        "prophet_dawud" to listOf(
            StoryPage(
                pageTitleBn = "১. জালুতের বিরুদ্ধে বিজয় ও যাবুর লাভ",
                pageTitleEn = "1. Victory Over Goliath & The Gift of Zabur",
                contentBn = "যৌবনে তালুতের বাহিনীতে যোগ দিয়ে দাউদ (আ.) অত্যাচারী জালুতকে পরাজিত করেন এবং আল্লাহর অনুগ্রহে রাজত্ব ও প্রজ্ঞা লাভ করেন (সূরা আল-বাকারা ২:২৫১)।\n\nআল্লাহ তাঁকে আসমানি কিতাব 'যাবুর' দান করেন ও এমন সুমধুর কণ্ঠস্বর দেন যে তিনি তিলাওয়াত করলে পাহাড় ও পাখিরাও তাঁর সাথে আল্লাহর পবিত্রতা ঘোষণা করত (সূরা সাদ ৩৮:১৮-১৯)।",
                contentEn = "In youth, Dawud (AS) defeated the tyrant Jalut (Goliath) by Allah's permission and later received kingship and wisdom (Quran 2:251).\n\nGranted the Zabur and a wondrous voice of devotion, even mountains and birds echoed his glorification of Allah (Quran 38:18-19)."
            ),
            StoryPage(
                pageTitleBn = "২. নিজ হাতের উপার্জন ও সেরা রোজা-নামাজ",
                pageTitleEn = "2. Honest Manual Labor & Balanced Devotion",
                contentBn = "বিশাল সাম্রাজ্যের সম্রাট হয়েও দাউদ (আ.) রাষ্ট্রীয় কোষাগারের ওপর নির্ভর না করে নিজ হাতে লোহার বর্ম তৈরি করে বিক্রি করতেন ও তা থেকে আহার করতেন (সহিহ বুখারি ২০৭২)।\n\nরাসূলুল্লাহ ﷺ তাঁর ইবাদতকে সর্বশ্রেষ্ঠ ভারসাম্যের দৃষ্টান্ত বলেছেন: তিনি অর্ধেক রাত ঘুমাতেন, এক-তৃতীয়াংশ রাত নামাজে কাটাতেন ও শেষ ষষ্ঠাংশ আবার বিশ্রাম নিতেন; আর একদিন রোজা রাখতেন ও একদিন রোজা ভাঙতেন (সহিহ বুখারি ১১৩১)।",
                contentEn = "Despite ruling a kingdom, Dawud (AS) earned his food strictly by crafting armor with his own hands (Bukhari 2072).\n\nThe Prophet ﷺ praised his worship as the most balanced and beloved to Allah: sleeping half the night, praying a third, sleeping a sixth, and fasting every alternate day (Bukhari 1131)."
            ),
            StoryPage(
                pageTitleBn = "৩. ন্যায়বিচার ও ক্ষমা প্রার্থনার শিক্ষা",
                pageTitleEn = "3. Impartial Judgment & Returning to Allah",
                contentBn = "বিচারকার্যে আল্লাহ দাউদ (আ.)-কে ফয়সালাকারী প্রজ্ঞা দিয়েছিলেন (সূরা সাদ ৩৮:২০)। একতরফা বক্তব্য শুনে তাৎক্ষণিক সিদ্ধান্ত দেওয়ার মানবিক ত্রুটি বুঝতে পারার সাথে সাথেই তিনি আল্লাহর কাছে ক্ষমা চেয়ে সিজদায় লুটিয়ে পড়েন ও তাওবা করেন (৩৮:২৪-২৫)।\n\nএ ঘটনা প্রতিটি শাসক ও বিচারকের জন্য আদর্শ—উভয় পক্ষের কথা শোনা, ন্যায় বজায় রাখা এবং ভুল ধরা পড়লে তৎক্ষণাৎ আল্লাহর দিকে ফিরে আসা।",
                contentEn = "Blessed with keen judgment (Quran 38:20), Dawud (AS) immediately recognized when two disputants tested his rush to hear only one side—falling in prostration and repentance before Allah (38:24-25).\n\nHis example reminds every leader and judge to listen fairly to both sides and stay humble before Allah."
            )
        ),

        "prophet_lut" to listOf(
            StoryPage(
                pageTitleBn = "১. নৈতিক অবক্ষয়ের বিরুদ্ধে আপসহীন দাওয়াত",
                pageTitleEn = "1. Calling a Corrupt Society to Purity",
                contentBn = "ইবরাহিম (আ.)-এর ভ্রাতুষ্পুত্র নবী লুত (আ.) প্রেরিত হয়েছিলেন সাদুম জনপদে, যারা প্রকাশ্য অশ্লীলতা, পথিকদের লুণ্ঠন ও সমকামিতার মতো বিকৃত অপরাধে লিপ্ত ছিল (সূরা আল-আনকাবুত ২৯:২৮-২৯)।\n\nতিনি তাদেরকে লজ্জা, আল্লাহভীতি ও পবিত্র পারিবারিক জীবনের দিকে আহ্বান করলেন; কিন্তু তারা ঔদ্ধত্য দেখিয়ে বলল—লুত ও তাঁর পরিবার যেন শহর ছেড়ে চলে যায়, কারণ 'এরা বড় পবিত্র সাজতে চায়!' (সূরা আল-আ‘রাফ ৭:৮২)।",
                contentEn = "Nephew of Ibrahim (AS), Prophet Lut (AS) was sent to a people entrenched in unprecedented indecency and highway robbery (Quran 29:28-29).\n\nWhen he urged them toward purity and fear of Allah, they mocked him and threatened expulsion simply because he and his household kept themselves pure (Quran 7:82)."
            ),
            StoryPage(
                pageTitleBn = "২. ফেরেশতাদের আগমন ও রাতের আঁধারে মুক্তি",
                pageTitleEn = "2. Angel Messengers & Dawn Rescue",
                contentBn = "লুত (আ.) আল্লাহর কাছে ফ্যাসাদ সৃষ্টিকারীদের বিরুদ্ধে সাহায্য চাইলেন (২৯:৩০)। সুদর্শন মেহমানরূপে ফেরেশতারা এসে তাঁকে আশ্বস্ত করলেন এবং নির্দেশ দিলেন যেন তিনি রাতের শেষ প্রহরে ঈমানদার পরিবারকে নিয়ে শহর ত্যাগ করেন—কেউ যেন পেছনে ফিরে না তাকায় (সূরা হূদ ১১:৮১)।\n\nঅবিশ্বাসী স্ত্রী পেছনে পড়ে অবাধ্যদের পরিণতির শিকার হলো, আর ফজরের সময় জনপদ উল্টে গিয়ে ও পাথর বর্ষণে পাপাচারীদের চূড়ান্ত শাস্তি সম্পন্ন হলো।",
                contentEn = "Lut (AS) prayed for help against the corrupting people (29:30). Angels arrived as guests, assured him of protection, and instructed him to depart before dawn with the believers without looking back (Quran 11:81).\n\nHis disbelieving wife stayed behind with the doomed towns, while Lut and the faithful walked out safely at daybreak."
            )
        ),

        "prophet_isa" to listOf(
            StoryPage(
                pageTitleBn = "১. মারইয়াম (আ.)-এর ইবাদত ও পবিত্র জন্ম",
                pageTitleEn = "1. Devoted Maryam (AS) & Glad Tidings",
                contentBn = "ইমরানের স্ত্রী তাঁর গর্ভের সন্তানকে আল্লাহর ঘরের খিদমতের জন্য মানত করেছিলেন; কন্যাসন্তান মারইয়াম (আ.) জন্ম নিলে আল্লাহ তাঁকে সাদরে কবুল করেন ও জাকারিয়া (আ.)-এর তত্ত্বাবধানে লালিত করেন (সূরা আলে ইমরান ৩:৩৫-৩৭)।\n\nআল্লাহর আদেশে ফেরেশতা জিবরীল (আ.) মানবাকৃতিতে এসে তাঁকে এক পবিত্র পুত্রের সুসংবাদ দেন। বিবাহহীন অবস্থায় সন্তান জন্মের কথা শুনে তিনি বিস্মিত হলে জিবরীল (আ.) জানান যে আল্লাহর কুদরতের কাছে এটি অতি সহজ (সূরা মারইয়াম ১৯:১৭-২১)।",
                contentEn = "Dedicated before birth to serve the Sanctuary under Prophet Zakariyya's care, Maryam (AS) grew in extraordinary devotion and purity (Quran 3:35-37).\n\nAngel Jibril (AS) appeared announcing a pure son by Allah's direct decree—demonstrating that creation without a father is effortless for the Creator of Adam (Quran 19:17-21; 3:59)."
            ),
            StoryPage(
                pageTitleBn = "২. খেজুর গাছের নিচে ও দোলনায় প্রথম কথা",
                pageTitleEn = "2. Comfort Under the Palm & Speaking in Cradle",
                contentBn = "প্রসববেদনা শুরু হলে মারইয়াম (আ.) এক শুকনো খেজুর গাছের নিচে আশ্রয় নেন। আল্লাহ সেখানে পায়ের নিচ থেকে শীতল ঝরনা ও গাছ ঝাঁকালে তাজা খেজুরের ব্যবস্থা করে দিয়ে তাঁকে শান্ত করলেন (সূরা মারইয়াম ১৯:২৩-২৬)।\n\nসদ্যোজাত শিশু কোলে নিয়ে লোকালয়ে ফিরে এলে লোকজন অপবাদ তুলতে শুরু করল। আল্লাহর নির্দেশে নীরব থেকে তিনি দোলনায় থাকা শিশু ঈসা (আ.)-এর দিকে ইঙ্গিত করলেন—তখনই শিশুটি কথা বলে নিজের পরিচয় ও মায়ের পবিত্রতা ঘোষণা করল (১৯:২৯-৩৩)।",
                contentEn = "In distress near a palm tree, Allah comforted Maryam (AS) with a fresh stream beneath her and ripe dates falling from above (Quran 19:23-26).\n\nReturning to her people carrying the newborn, she stayed silent under a vow and pointed to the cradle—where infant Isa (AS) spoke clearly, clearing his mother's honor (19:29-33)."
            ),
            StoryPage(
                pageTitleBn = "৩. 'ইন্নি আবদুল্লাহ' ও আল্লাহর প্রদত্ত মুজিযা",
                pageTitleEn = "3. 'Servant of Allah' & Clear Miracles",
                contentBn = "দোলনা থেকে ঈসা (আ.) সর্বপ্রথম বললেন: 'নিশ্চয়ই আমি আল্লাহর বান্দা; তিনি আমাকে কিতাব দিয়েছেন, নবী করেছেন, মায়ের প্রতি অনুগত করেছেন এবং আমাকে নামাজ ও যাকাতের নির্দেশ দিয়েছেন।' (সূরা মারইয়াম ১৯:৩০-৩২)।\n\nপরবর্তীতে আল্লাহর অনুমতিক্রমে ('বি-ইযনিল্লাহ') তিনি মাটির পাখিতে ফুঁ দিয়ে জীবন্ত করা, জন্মান্ধ ও কুষ্ঠরোগীকে সুস্থ করা এবং মৃতকে জীবিত করার মতো বিস্ময়কর নিদর্শন দেখিয়ে বনি ইসরাঈলকে এক আল্লাহর ইবাদতের দিকে ডাকলেন (সূরা আলে ইমরান ৩:৪৯)।",
                contentEn = "From the cradle, Isa (AS) proclaimed his true identity: 'Indeed, I am the servant of Allah; He has given me the Scripture and made me a prophet' (Quran 19:30).\n\nLater, strictly by Allah's permission (bi-idhnillah), he healed the blind and lepers and raised the dead to call Bani Israel back to pure monotheism (Quran 3:49)."
            ),
            StoryPage(
                pageTitleBn = "৪. ইঞ্জিল, শিরক প্রত্যাখ্যান ও আসমানি সুরক্ষা",
                pageTitleEn = "4. Pure Monotheism & Divine Protection",
                contentBn = "ঈসা (আ.) তাওরাতের সত্যতা নিশ্চিত করে ইঞ্জিল লাভ করেন এবং তাঁর পরে 'আহমাদ' (মুহাম্মাদ ﷺ) নামক রাসূল আসার সুসংবাদ দেন (সূরা আস-সাফ ৬১:৬)।\n\nবিরোধীরা তাঁকে হত্যার ষড়যন্ত্র করলে আল্লাহ তাআলা স্পষ্ট জানিয়ে দেন যে তারা তাঁকে হত্যাও করেনি এবং শূলেও চড়ায়নি; বরং আল্লাহ তাঁকে নিজের দিকে তুলে নিয়েছেন (সূরা আন-নিসা ৪:১৫৭-১৫৮)। কুরআন স্পষ্ট ঘোষণা করে যে ঈসা (আ.) আল্লাহর প্রিয় রাসূল, আল্লাহর অংশ বা পুত্র নন।",
                contentEn = "Confirming the Torah and bringing the Injil, Isa (AS) foretold the coming of the final Messenger Ahmad (Muhammad ﷺ) (Quran 61:6).\n\nWhen enemies plotted to kill him, Allah protected His Messenger, affirming they neither killed nor crucified him, rather Allah raised him unto Himself (Quran 4:157-158)."
            )
        ),

        // ==================== SEERAH LONG & MEDIUM STORIES ====================
        "seerah_first_revelation" to listOf(
            StoryPage(
                pageTitleBn = "১. নবুয়তের পূর্বে সত্য স্বপ্ন ও হেরা গুহায় ধ্যান",
                pageTitleEn = "1. True Dreams & Seclusion in Cave Hira",
                contentBn = "নবুয়ত প্রাপ্তির পূর্বে রাসূলুল্লাহ ﷺ-এর জীবনে প্রথম সূচনা হয়েছিল সত্য স্বপ্নের মাধ্যমে—রাতে যা দেখতেন, ভোরের আলোর মতো তা সত্য হয়ে ঘটত (সহিহ বুখারি ৩)। এরপর তাঁর অন্তরে নির্জনতার ভালোবাসা সৃষ্টি হয়।\n\nতিনি খাদ্য-পানীয় সঙ্গে নিয়ে মক্কার জাবালে নূরের হেরা গুহায় গিয়ে কয়েক রাত একটানা আল্লাহর ইবাদত ও সৃষ্টিজগৎ নিয়ে ধ্যানে কাটাতেন, তারপর ঘরে ফিরে আবার রসদ নিয়ে যেতেন।",
                contentEn = "Revelation began for the Prophet ﷺ with true visions that unfolded clearly like dawn (Bukhari 3). Soon solitude grew beloved to his heart.\n\nCarrying provisions up Mount Nur to Cave Hira, he spent nights in pure worship and reflection before returning briefly home to Khadijah (RA) for supplies."
            ),
            StoryPage(
                pageTitleBn = "২. জিবরীল (আ.)-এর আগমন ও 'ইকরা' ওহি",
                pageTitleEn = "2. Angel Jibril & The First Five Verses",
                contentBn = "রমজান মাসের এক মহিমান্বিত রাতে হেরা গুহায় ফেরেশতা জিবরীল (আ.) আগমন করে বললেন: 'ইকরা' (পড়ুন)। রাসূলুল্লাহ ﷺ বললেন, 'আমি তো পড়তে জানি না।' জিবরীল (আ.) তাঁকে বুকে এমন জোরে আলিঙ্গন করলেন যেন শক্তি ফুরিয়ে যাচ্ছে, অতঃপর ছেড়ে দিয়ে আবার বললেন 'পড়ুন'—এভাবে তিনবার হলো।\n\nঅতঃপর নাজিল হলো সূরা আল-আলাকের প্রথম পাঁচ আয়াত: 'পড়ুন আপনার রবের নামে, যিনি সৃষ্টি করেছেন... যিনি কলমের মাধ্যমে শিক্ষা দিয়েছেন।' (৯৬:১-৫; বুখারি ৩)।",
                contentEn = "One blessed night in Ramadan, Angel Jibril (AS) appeared inside Cave Hira and commanded: 'Read!' The Prophet ﷺ replied: 'I cannot read.' Jibril embraced him firmly three times until revealing the opening verses of Surah al-Alaq: 'Read in the name of your Lord who created... Who taught by the pen' (96:1-5; Bukhari 3)."
            ),
            StoryPage(
                pageTitleBn = "৩. খাদিজা (রা.)-এর অসাধারণ প্রজ্ঞা ও সান্ত্বনা",
                pageTitleEn = "3. Khadijah's Comfort & Witness to Character",
                contentBn = "কম্পিত হৃদয়ে ঘরে ফিরে রাসূলুল্লাহ ﷺ বললেন, 'যাম্মিলুনি, যাম্মিলুনি—আমাকে চাদর জড়িয়ে দাও।' শান্ত হওয়ার পর তিনি নিজের প্রাণের আশঙ্কার কথা খাদিজা (রা.)-কে জানালেন।\n\nউম্মুল মুমিনীন খাদিজা (রা.) বিন্দুমাত্র ভয় না পেয়ে ইতিহাসের অন্যতম শ্রেষ্ঠ সান্ত্বনাবাক্য বললেন: 'কখনোই নয়! আল্লাহ আপনাকে কখনো অপমানিত করবেন না। আপনি তো আত্মীয়তার সম্পর্ক রক্ষা করেন, অসহায়ের বোঝা বহন করেন, নিঃস্বকে উপার্জনের ব্যবস্থা করেন, মেহমানের আপ্যায়ন করেন এবং সত্যের পথে সাহায্য করেন।' (বুখারি ৩)।",
                contentEn = "Returning home trembling, the Prophet ﷺ asked Khadijah (RA) to cover him and expressed fear for himself.\n\nWith serene conviction, Khadijah reassured him: 'Never! By Allah, Allah will never disgrace you. You uphold kinship ties, bear the burdens of the weak, honor guests, and assist people in truthful causes' (Bukhari 3)."
            ),
            StoryPage(
                pageTitleBn = "৪. ওয়ারাকা ইবনে নওফেলের সাক্ষ্য",
                pageTitleEn = "4. Testimony of Waraqah ibn Nawfal",
                contentBn = "খাদিজা (রা.) নবীজি ﷺ-কে নিয়ে তাঁর চাচাতো ভাই বৃদ্ধ পণ্ডিত ওয়ারাকা ইবনে নওফেলের কাছে গেলেন, যিনি হিব্রু ও তাওরাত-ইঞ্জিলের জ্ঞান রাখতেন। সম্পূর্ণ ঘটনা শুনে ওয়ারাকা উচ্ছ্বসিত হয়ে বললেন: 'ইনি তো সেই নামুস (জিবরীল আ.), যাঁকে আল্লাহ মূসা (আ.)-এর কাছে পাঠিয়েছিলেন!'\n\nতিনি আরও ভবিষ্যদ্বাণী করলেন যে তাঁর নিজ জাতি একদিন তাঁকে মক্কা থেকে বের করে দেবে; আর তখন জীবিত থাকলে তিনি সর্বশক্তি দিয়ে নবীজি ﷺ-কে সাহায্য করবেন (সহিহ বুখারি ৩, মুসলিম ১৬০)।",
                contentEn = "Khadijah brought him to her elderly scholarly cousin Waraqah ibn Nawfal. Listening carefully, Waraqah declared: 'This is the same Namus (Jibril) whom Allah sent down to Musa!'—adding that his own people would oppose and expel him for carrying this pure truth (Bukhari 3, Muslim 160)."
            )
        ),

        "seerah_cave_thawr" to listOf(
            StoryPage(
                pageTitleBn = "১. হত্যার ষড়যন্ত্র ও হিজরতের অনুমতি",
                pageTitleEn = "1. The Plot & Command to Migrate",
                contentBn = "তেরো বছর মক্কায় নির্যাতন সহ্য করার পর কুরাইশ নেতারা দারুন নাদওয়ায় বসে রাসূলুল্লাহ ﷺ-কে হত্যার চূড়ান্ত ষড়যন্ত্র করে। ঠিক তখনই আল্লাহ তাআলা তাঁকে মদিনায় হিজরতের অনুমতি দান করেন। তিনি দুপুরে এসে আবু বকর (রা.)-কে হিজরতের সঙ্গী হওয়ার সুসংবাদ দিলে আনন্দে আবু বকর (রা.)-এর চোখ অশ্রুসজল হয়ে ওঠে (সহিহ বুখারি ৩৯০৫)।\n\nমক্কাবাসীর গচ্ছিত আমানত ফিরিয়ে দেওয়ার দায়িত্ব দিয়ে আলী (রা.)-কে নিজের বিছানায় শুইয়ে রেখে নবীজি ﷺ ও আবু বকর (রা.) রাতের আঁধারে বের হয়ে পড়েন।",
                contentEn = "After thirteen years of persecution, Quraysh plotted at Dar an-Nadwah to assassinate the Prophet ﷺ. Allah granted permission for Hijrah, and the Prophet ﷺ informed Abu Bakr (RA)—who wept from joy to accompany him (Bukhari 3905).\n\nEntrusting Ali (RA) to return Makkans' valuables left in his safekeeping, the Prophet ﷺ departed by night with Abu Bakr."
            ),
            StoryPage(
                pageTitleBn = "২. সাওর গুহায় আশ্রয় ও আবু বকর (রা.)-এর ত্যাগ",
                pageTitleEn = "2. Sheltering in Cave Thawr",
                contentBn = "শত্রুদের বিভ্রান্ত করতে তাঁরা মদিনার উত্তর দিকের বদলে দক্ষিণের দুর্গম সাওর পর্বতের গুহায় তিন রাত অবস্থান করেন। আবু বকর (রা.)-এর পুত্র আবদুল্লাহ (রা.) দিনের খবরাখবর রাতে এসে পৌঁছে দিতেন, রাখাল আমির ইবনে ফুহাইরা ছাগল চরিয়ে পদচিহ্ন মুছে দিতেন এবং কন্যা আসমা (রা.) খাবার পৌঁছে দিতেন (সহিহ বুখারি ৩৯০৫)।\n\nগুহায় প্রবেশের আগে আবু বকর (রা.) নিজে ভেতরে গিয়ে পরিষ্কার করেন, যাতে কোনো বিষাক্ত প্রাণী নবীজি ﷺ-কে কষ্ট দিতে না পারে।",
                contentEn = "To mislead trackers, they headed south to Cave Thawr for three nights. Abu Bakr's son Abdullah gathered intelligence by day and reported at night, Amir ibn Fuhayrah grazed sheep over their tracks, and Asma (RA) brought food (Bukhari 3905)."
            ),
            StoryPage(
                pageTitleBn = "৩. গুহার মুখে শত্রু ও 'লা তাহযান' প্রশান্তি",
                pageTitleEn = "3. Pursuers Outside & 'Allah Is With Us'",
                contentBn = "খুঁজতে খুঁজতে কুরাইশদের অনুসন্ধানকারী দল সাওর গুহার একেবারে মুখের কাছে এসে দাঁড়াল। ভীত ও ব্যাকুল আবু বকর (রা.) ফিসফিস করে বললেন: 'হে আল্লাহর রাসূল! ওদের কেউ যদি নিজের পায়ের নিচে তাকায় তবে আমাদের দেখে ফেলবে!'\n\nসেই শ্বাসরুদ্ধকর মুহূর্তে রাসূলুল্লাহ ﷺ প্রশান্ত ও অবিচল কণ্ঠে বললেন: 'হে আবু বকর! সেই দুজন সম্পর্কে আপনার কী ধারণা, যাঁদের তৃতীয়জন হলেন স্বয়ং আল্লাহ!' (বুখারি ৩৬৫৩)। সূরা আত-তাওবায় (৯:৪০) আল্লাহ এ মুহূর্তে 'সাকিনা' বা প্রশান্তি নাজিল করার কথা ঘোষণা করেছেন।",
                contentEn = "Trackers climbed right up to Cave Thawr's mouth. Worried for the Prophet's safety, Abu Bakr whispered that if one looked down at his feet, he would see them.\n\nWith sublime certainty, the Prophet ﷺ replied: 'What do you think of two when Allah is their third?' (Bukhari 3653; Quran 9:40)—and Allah sent tranquility down upon them, shielding their sight."
            ),
            StoryPage(
                pageTitleBn = "৪. সুরাকা ইবনে মালিকের পিছু ধাওয়া ও সুরক্ষা",
                pageTitleEn = "4. Pursuit of Suraqah & Divine Protection",
                contentBn = "একশ উটের পুরস্কারের লোভে সুরাকা ইবনে মালিক মদিনার পথে তাঁদের নাগাল ধরে ফেলে। কিন্তু প্রতিবার কাছাকাছি আসতেই তার ঘোড়ার সামনের পা শক্ত বালু ও পাথরের ভেতর হাঁটু পর্যন্ত দেবে যায় (সহিহ বুখারি ৩৯০৬)।\n\nতখন সুরাকা বুঝতে পারে যে এক অদৃশ্য শক্তি নবীজি ﷺ-কে রক্ষা করছেন। সে ক্ষমা চেয়ে নিরাপত্তার পত্র নিয়ে ফিরে যায় এবং অন্য অনুসন্ধানকারীদেরও ফিরিয়ে দেয়।",
                contentEn = "Chasing the hundred-camel bounty, Suraqah ibn Malik caught sight of the travelers—only for his horse's front legs to sink repeatedly into solid ground (Bukhari 3906).\n\nRealizing divine protection guarded the Prophet ﷺ, Suraqah sought peace, received a written pledge of safety, and turned other pursuers away."
            ),
            StoryPage(
                pageTitleBn = "৫. কুবা ও মদিনায় অভূতপূর্ব অভ্যর্থনা",
                pageTitleEn = "5. Arrival at Quba & Joyous Welcome in Madinah",
                contentBn = "দীর্ঘ মরুযাত্রার পর রাসূলুল্লাহ ﷺ প্রথমে কুবা পল্লীতে পৌঁছেন এবং ইসলামের প্রথম মসজিদ 'মসজিদে কুবা' প্রতিষ্ঠা করেন (বুখারি ৩৯০৬)।\n\nঅতঃপর শুক্রবার মদিনায় প্রবেশ করলে আনসার ও মুহাজির নারী-পুরুষ-শিশু সবাই আনন্দে রাস্তায় নেমে এসে নবীজি ﷺ-কে সাদর অভ্যর্থনা জানান। এখান থেকেই ইসলামের নতুন অধ্যায় ও হিজরি বর্ষের সূচনা হয়।",
                contentEn = "Reaching Quba safely, the Prophet ﷺ laid the foundations of Islam's first mosque, Masjid Quba (Bukhari 3906).\n\nEntering Madinah on Friday, families and children poured out in joy to greet the Messenger of Allah ﷺ—marking the dawn of an empowered community and the Hijri era."
            )
        ),

        "seerah_taif_mercy" to listOf(
            StoryPage(
                pageTitleBn = "১. আমুল হুযন (শোকের বছর) ও তায়েফের সফর",
                pageTitleEn = "1. Year of Sorrow & Journey to Ta'if",
                contentBn = "নবুয়তের দশম বছরে পরপর প্রিয় চাচা আবু তালিব এবং সহধর্মিণী খাদিজা (রা.)-এর ইন্তেকালের পর মক্কায় নির্যাতন চরমে পৌঁছে যায়। দ্বীনের জন্য নতুন আশ্রয়ের খোঁজে রাসূলুল্লাহ ﷺ পালকপুত্র যায়েদ ইবনে হারিসা (রা.)-কে সাথে নিয়ে পায়ে হেঁটে প্রায় ৬০ মাইল দূরের তায়েফ শহরে যাত্রা করেন (সহিহ বুখারি ৩২৩১ ও সিরাত গ্রন্থ)।",
                contentEn = "After losing both Abu Talib and Khadijah (RA) in the tenth year of Prophethood, persecution in Makkah intensified. Seeking new support for Islam, the Prophet ﷺ walked with Zayd ibn Harithah (RA) to the mountain city of Ta'if."
            ),
            StoryPage(
                pageTitleBn = "২. রূঢ় প্রত্যাখ্যান ও রক্তাক্ত পা",
                pageTitleEn = "2. Harsh Rejection & Stoning",
                contentBn = "তায়েফের সর্দারেরা কেবল দাওয়াত প্রত্যাখ্যানই করেনি, বরং শহরের উচ্ছৃঙ্খল লোক ও বালকদের পেছনে লেলিয়ে দেয়। তারা কটূক্তি করতে করতে পাথর নিক্ষেপ করে—যাতে নবীজি ﷺ-এর পবিত্র পা দুটি রক্তাক্ত হয়ে জুতা রক্তে ভরে যায় এবং যায়েদ (রা.) ঢাল হয়ে রক্ষা করতে গিয়ে আহত হন (বুখারি ৩২৩১; সীরাতে ইবনে হিশাম)।",
                contentEn = "Ta'if's chiefs coldly rejected his call and incited mobs to jeer and hurl stones until the Prophet's feet bled into his sandals and Zayd (RA) was wounded shielding him (Bukhari 3231)."
            ),
            StoryPage(
                pageTitleBn = "৩. বাগানে বসে কাতর দোয়া ও আদ্দাসের ইসলাম",
                pageTitleEn = "3. Supplication & Faith of Addas",
                contentBn = "শহরের বাইরে কুরাইশদের একটি বাগানে আশ্রয় নিয়ে নবীজি ﷺ আল্লাহর দরবারে নিজের অসহায়ত্ব ও দুর্বলতার কথা তুলে ধরেন এবং কোনো অভিযোগ না করেই কেবল আল্লাহর সন্তুষ্টি কামনা করেন (সিরাত গ্রন্থ)।\n\nবাগানের মালিকেরা খ্রিষ্টান দাস আদ্দাসের হাতে এক থালা আঙুর পাঠালে নবীজি ﷺ 'বিসমিল্লাহ' বলে খেতে শুরু করেন; 'নিনাওয়ার ইউনুস (আ.) আমার ভাই' শুনে আদ্দাস ইসলাম ও সত্যের মর্যাদা অনুধাবন করে হাত-পায়ে চুম্বন করে (ইবনে হিশাম)।",
                contentEn = "Resting in a shaded orchard outside town, the Prophet ﷺ poured out his heart to Allah, caring only that Allah not be displeased with him. When a Christian servant named Addas brought grapes, hearing 'Bismillah' and the Prophet's honor for his fellow prophet Yunus of Nineveh deeply moved Addas's heart."
            ),
            StoryPage(
                pageTitleBn = "৪. পাহাড়ের ফেরেশতা ও রহমতের অনন্য জবাব",
                pageTitleEn = "4. Angel of the Mountains & Mercy Over Revenge",
                contentBn = "মক্কার দিকে ফেরার পথে 'কারনুস সাআলিব' নামক স্থানে জিবরীল (আ.) পাহাড়ের ফেরেশতাকে নিয়ে উপস্থিত হয়ে বললেন: 'আপনার জাতি যা বলেছে আল্লাহ তা শুনেছেন। আপনি নির্দেশ দিলে মক্কা ও তায়েফের দুই পাহাড় চাপিয়ে এদের ধ্বংস করে দেব!'\n\nরক্তাক্ত হৃদয়ের নবীজি ﷺ বললেন: 'না! বরং আমি আশা করি আল্লাহ এদের বংশধরদের মধ্য থেকে এমন মানুষ সৃষ্টি করবেন, যারা কেবল এক আল্লাহরই ইবাদত করবে এবং তাঁর সাথে কোনো শরিক করবে না।' (সহিহ বুখারি ৩২৩১, মুসলিম ১৭৯৫)।",
                contentEn = "On the walk back, Jibril (AS) appeared with the Angel of the Mountains, offering to crush the city between two mountains upon his command.\n\nThe Prophet of Mercy refused: 'Rather, I hope Allah will bring forth from their descendants people who worship Allah alone without associating anything with Him' (Bukhari 3231, Muslim 1795)."
            )
        ),

        "seerah_miraj_salah" to listOf(
            StoryPage(
                pageTitleBn = "১. বুরাকে করে বায়তুল মাকদিসে যাত্রা (ইসরা)",
                pageTitleEn = "1. Night Journey (Isra) to Al-Aqsa",
                contentBn = "মক্কার কঠিন পরীক্ষার দিনগুলোতে আল্লাহ তাঁর প্রিয় হাবিব ﷺ-কে সান্ত্বনা ও মহামর্যাদা দিতে ঐতিহাসিক ইসরা ও মিরাজ দান করেন (সূরা বনি ইসরাঈল ১৭:১)। এক রাতে জিবরীল (আ.) 'বুরাক' নামক জান্নাতি বাহন নিয়ে আসেন, যার একেকটি কদম দৃষ্টির শেষ সীমায় গিয়ে পড়ে।\n\nমসজিদুল হারাম থেকে মুহূর্তের মধ্যে মসজিদুল আকসায় পৌঁছে নবীজি ﷺ পূর্ববর্তী সকল নবী-রাসূলের (আ.) ইমাম হয়ে দুই রাকাত নামাজ আদায় করেন (সহিহ মুসলিম ১৬২ ও ১৭২)।",
                contentEn = "During trials in Makkah, Allah honored His Messenger ﷺ with the Night Journey (Quran 17:1). Riding Al-Buraq accompanied by Jibril (AS), he traveled swiftly from Al-Masjid al-Haram to Al-Masjid al-Aqsa, where he led all previous Prophets in prayer (Muslim 162, 172)."
            ),
            StoryPage(
                pageTitleBn = "২. সাত আসমান ভ্রমণ ও নবীদের সাথে সাক্ষাৎ",
                pageTitleEn = "2. Ascension Through the Seven Heavens",
                contentBn = "অতঃপর মসজিদুল আকসা থেকে জিবরীল (আ.) তাঁকে নিয়ে ঊর্ধ্বাকাশে গমন করেন (মিরাজ)। প্রতিটি আসমানের দরজায় ফেরেশতারা সাদর অভ্যর্থনা জানান। প্রথম আসমানে আদম (আ.), দ্বিতীয়তে ইয়াহইয়া ও ঈসা (আ.), তৃতীয়তে ইউসুফ (আ.), চতুর্থে ইদরিস (আ.), পঞ্চমে হারুন (আ.), ষষ্ঠে মূসা (আ.) এবং সপ্তম আসমানে বায়তুল মা‘মুরের কাছে ইবরাহিম (আ.)-এর সাথে সাক্ষাৎ ও সালাম বিনিময় হয় (সহিহ বুখারি ৩৪৯ ও ৩২০৭)।",
                contentEn = "Ascending through the seven heavens, each gate opened to warm greetings: meeting Adam in the first, Yahya and Isa in the second, Yusuf in the third, Idris in the fourth, Harun in the fifth, Musa in the sixth, and Ibrahim (AS) leaning by Al-Bayt al-Ma'mur in the seventh (Bukhari 349, 3207)."
            ),
            StoryPage(
                pageTitleBn = "৩. সিদরাতুল মুনতাহা ও ৫০ ওয়াক্ত নামাজ",
                pageTitleEn = "3. Sidrat al-Muntaha & Fifty Prayers",
                contentBn = "সপ্তম আসমানের ওপরে অপূর্ব 'সিদরাতুল মুনতাহা' (শেষ সীমার বৃক্ষ) অতিক্রম করে রাসূলুল্লাহ ﷺ সরাসরি আল্লাহর সান্নিধ্য লাভ করেন। সেখানেই ওহির মাধ্যমে সূরা বাকারার শেষ দুটি আয়াত, শিরকমুক্ত উম্মতের ক্ষমার প্রতিশ্রুতি এবং প্রতিদিন পঞ্চাশ ওয়াক্ত নামাজ ফরজ করা হয় (সহিহ মুসলিম ১৬২ ও ১৭৩)।",
                contentEn = "Above the seventh heaven at Sidrat al-Muntaha, the Prophet ﷺ received immense gifts directly: the concluding verses of Surah al-Baqarah, promise of pardon for those free of shirk, and fifty daily prayers prescribed upon the Ummah (Muslim 162, 173)."
            ),
            StoryPage(
                pageTitleBn = "৪. মূসা (আ.)-এর পরামর্শ ও পাঁচ ওয়াক্তে পঞ্চাশের সওয়াব",
                pageTitleEn = "4. Five Daily Prayers With Fiftyfold Reward",
                contentBn = "ফেরার পথে ষষ্ঠ আসমানে মূসা (আ.) নামাজের সংখ্যা শুনে স্নেহভরে বললেন: 'আপনার উম্মত প্রতিদিন পঞ্চাশ ওয়াক্ত পড়তে সক্ষম হবে না; ফিরে গিয়ে রবের কাছে সহজ করার আবেদন করুন।' তাঁর পরামর্শে নবীজি ﷺ কয়েকবার আল্লাহর দরবারে আবেদন জানালে সংখ্যা কমে পাঁচ ওয়াক্তে নির্ধারিত হয়।\n\nতখন আল্লাহ ঘোষণা দিলেন: 'হে মুহাম্মাদ! এগুলো আদায়ে পাঁচ ওয়াক্ত, তবে প্রতিটি নেক কাজের বিনিময়ে দশগুণ হারে পঞ্চাশ ওয়াক্তেরই সওয়াব থাকবে।' (সহিহ বুখারি ৩৪৯, মুসলিম ১৬২)।",
                contentEn = "Passing Musa (AS) on descent, Musa compassionately urged him to ask Allah for ease for the Ummah. Returning repeatedly until five daily prayers were fixed, Allah declared: 'They are five in performance, yet fifty in reward; My Word never alters' (Bukhari 349, Muslim 162)."
            ),
            StoryPage(
                pageTitleBn = "৫. মক্কায় ফেরা ও আবু বকর (রা.)-এর 'সিদ্দিক' সাক্ষ্য",
                pageTitleEn = "5. Confirmation in Makkah & Abu Bakr's Faith",
                contentBn = "সকালে মক্কায় এ ঘটনা জানালে কুরাইশরা বিদ্রূপ করল, কারণ মক্কা থেকে বায়তুল মাকদিস যেতে-আসতে প্রায় দুই মাস লাগে। আবু বকর (রা.)-কে তা জানালে তিনি বিন্দুমাত্র দ্বিধা না করে বললেন: 'তিনি যদি বলে থাকেন, তবে তা অবশ্যই সত্য; আমি তো এর চেয়েও বড় কথা—আসমান থেকে প্রতিদিন তাঁর কাছে ওহি আসার কথাও বিশ্বাস করি!' (মুস্তাদরাক ও প্রামাণ্য সিরাত)।\n\nতাঁর দাবি প্রমাণে আল্লাহ নবীজি ﷺ-এর সামনে বায়তুল মাকদিসের ছবি দৃশ্যমান করেন এবং তিনি কুরাইশদের প্রতিটি প্রশ্নের নিখুঁত বিবরণ ও মক্কায় ফিরতি কাফেলার সময়ও বলে দেন (বুখারি ৩৮৮৬)।",
                contentEn = "When Quraysh ridiculed the overnight journey, Abu Bakr (RA) immediately affirmed: 'If he said it, it is true—I believe him in revelation from heaven far greater than this!' Allah also displayed Bayt al-Maqdis before the Prophet ﷺ so he answered every architectural detail accurately (Bukhari 3886)."
            )
        ),

        "seerah_hudaybiyyah" to listOf(
            StoryPage(
                pageTitleBn = "১. উমরার স্বপ্ন ও ১৪০০ সাহাবীর শান্তিপূর্ণ যাত্রা",
                pageTitleEn = "1. Peaceful March for Umrah",
                contentBn = "৬ষ্ঠ হিজরির যিলকদ মাসে রাসূলুল্লাহ ﷺ স্বপ্নে দেখলেন যে তিনি সাহাবীদের নিয়ে নিরাপদে কাবা শরীফ তাওয়াফ করছেন। তাৎক্ষণিক ১৪০০ সাহাবীকে নিয়ে তিনি ইহরাম বেঁধে ও কুরবানির পশু সাথে নিয়ে সম্পূর্ণ নিরস্ত্র অবস্থায় (কেবল ভ্রমণের কোষবদ্ধ তরবারি ছাড়া) উমরার উদ্দেশ্যে রওনা হন (সহিহ বুখারি ২৭৩১ ও ৪১৭৮)।",
                contentEn = "In Dhul-Qa'dah 6 AH, after seeing a true dream of performing Umrah peacefully, the Prophet ﷺ set out with 1,400 Companions in Ihram, bringing sacrificial animals and zero war equipment (Bukhari 2731, 4178)."
            ),
            StoryPage(
                pageTitleBn = "২. হুদায়বিয়ায় অবতরণ ও বায়আতে রিদওয়ান",
                pageTitleEn = "2. Halting at Hudaybiyyah & Pledge of Ridwan",
                contentBn = "মক্কার উপকণ্ঠে হুদায়বিয়ায় কুরাইশরা বাধা দিলে রক্তপাত এড়াতে তিনি দূত হিসেবে উসমান (রা.)-কে প্রেরণ করেন। গুজব ছড়াল যে উসমান (রা.) শহীদ হয়েছেন। তখন রাসূলুল্লাহ ﷺ একটি গাছের নিচে বসে সাহাবীদের কাছ থেকে মৃত্যুর আগ পর্যন্ত অটল থাকার শপথ গ্রহণ করেন—যা কুরআনে 'বায়আতে রিদওয়ান' নামে প্রশংসিত হয়েছে (সূরা আল-ফাতহ ৪৮:১৮)।",
                contentEn = "Halted by Quraysh outside Makkah, the Prophet ﷺ sent Uthman (RA) as envoy. When rumors spread that Uthman had been killed, the Companions pledged steadfast loyalty beneath a tree—earning Allah's eternal pleasure in Quran 48:18 (Bay'at ar-Ridwan)."
            ),
            StoryPage(
                pageTitleBn = "৩. কঠিন শর্তাবলি ও নবীজি ﷺ-এর দূরদর্শিতা",
                pageTitleEn = "3. Difficult Clauses & Prophetic Foresight",
                contentBn = "উসমান (রা.) নিরাপদে ফিরে আসার পর সুহাইল ইবনে আমরের সাথে ১০ বছরের যুদ্ধবিরতি চুক্তি হয়। শর্ত ছিল—সে বছর উমরা না করে পরের বছর আসতে হবে, এবং মক্কা থেকে কেউ মুসলিম হয়ে মদিনায় গেলে তাকে ফেরত দিতে হবে, কিন্তু মদিনা থেকে কেউ মক্কায় গেলে ফেরত দিতে হবে না। উমর (রা.)সহ অনেকেই ব্যথিত হলেও নবীজি ﷺ স্পষ্ট জানিয়ে দেন: 'আমি আল্লাহর রাসূল, আমি তাঁর অবাধ্য হতে পারি না এবং তিনিই আমার সাহায্যকারী।' (বুখারি ২৭৩১)।",
                contentEn = "A ten-year truce was negotiated with Suhayl ibn Amr requiring Muslims to return that year and defer Umrah, alongside seemingly lopsided extradition clauses. When Companions felt pained, the Prophet ﷺ stood firm in trust: 'I am Allah's Messenger; I will not disobey Him, and He will support me' (Bukhari 2731)."
            ),
            StoryPage(
                pageTitleBn = "৪. 'ফাতহুম মুবিন' (সুস্পষ্ট বিজয়) ও দ্রুত প্রসার",
                pageTitleEn = "4. Revelation of Surah Al-Fath & Rapid Growth",
                contentBn = "হুদায়বিয়া থেকে মদিনায় ফেরার পথে নাজিল হলো সূরা আল-ফাতহ: 'নিশ্চয়ই আমি আপনাকে দিয়েছি এক সুস্পষ্ট বিজয়।' (৪৮:১)। যুদ্ধবিরতির শান্তিপূর্ণ পরিবেশে মানুষ নির্ভয়ে মদিনায় এসে ইসলাম জানতে পারল। ফলে মাত্র দুই বছরে যে পরিমাণ মানুষ ইসলাম গ্রহণ করে, তা আগের আঠারো বছরেও হয়নি—এবং দুই বছর পর ১০,০০০ সাহাবী নিয়ে মক্কা বিজয়ের পথ উন্মুক্ত হয়।",
                contentEn = "En route back, Allah revealed Quran 48:1 declaring the treaty 'a clear conquest.' In the newfound atmosphere of peace, open dialogue flourished—and within two years more people embraced Islam than in all preceding years combined."
            )
        ),

        "seerah_conquest_makkah" to listOf(
            StoryPage(
                pageTitleBn = "১. চুক্তিভঙ্গ ও ১০,০০০ সাহাবীর গোপন অভিযান",
                pageTitleEn = "1. Breach of Truce & March of 10,000",
                contentBn = "দুই বছর পর কুরাইশদের মিত্র বনি বকর মুসলিম মিত্র খুজায়া গোত্রের ওপর অতর্কিত হামলা চালালে হুদায়বিয়ার সন্ধি ভেঙে যায়। ৮ম হিজরির রমজান মাসে রাসূলুল্লাহ ﷺ রক্তপাত এড়াতে অত্যন্ত গোপনীয়তার সাথে ১০,০০০ সাহাবীর বিশাল বাহিনী নিয়ে মক্কা অভিমুখে যাত্রা করেন (সহিহ বুখারি ৪২৭৪ ও ৪২৮০)।",
                contentEn = "When Quraysh's allies violated the truce by attacking the Prophet's allies, the Prophet ﷺ marched secretly toward Makkah in Ramadan 8 AH with 10,000 Companions, praying to surprise Quraysh without bloodshed (Bukhari 4274, 4280)."
            ),
            StoryPage(
                pageTitleBn = "২. বিনয়াবনত প্রবেশ ও নিরাপত্তার ঘোষণা",
                pageTitleEn = "2. Humble Entry & Zones of Safety",
                contentBn = "রাতের অন্ধকারে মক্কার অদূরে মাররুয যাহরানে দশ হাজার আগুন প্রজ্বলিত দেখে আবু সুফিয়ান বিস্মিত হয়ে ইসলাম গ্রহণ করেন। নবীজি ﷺ ঘোষণা করেন—যে আবু সুফিয়ানের ঘরে প্রবেশ করবে, যে কাবা ঘরে থাকবে অথবা যে নিজের ঘরের দরজা বন্ধ রাখবে, সে নিরাপদ (সহিহ মুসলিম ১৭৮০)।\n\nবিজয়ের মুহূর্তে অহংকারের বদলে তিনি বিনয়ে এতটাই মাথা ঝুঁকিয়ে রেখেছিলেন যে তাঁর পবিত্র দাড়ি উটের গদি স্পর্শ করছিল।",
                contentEn = "Seeing 10,000 campfires at Marr az-Zahran, Abu Sufyan accepted Islam. The Prophet ﷺ announced broad protection for anyone staying indoors, entering the Ka'bah, or Abu Sufyan's home (Muslim 1780).\n\nRather than triumphalism, he rode into Makkah with his head bowed low in deep humility before Allah."
            ),
            StoryPage(
                pageTitleBn = "৩. কাবা পবিত্রকরণ ও বিলালের (রা.) আজান",
                pageTitleEn = "3. Purifying the Ka'bah & Bilal's Adhan",
                contentBn = "কাবা প্রাঙ্গণে পৌঁছে তিনি হাতে থাকা ছড়ি দিয়ে ৩৬০টি মূর্তির দিকে ইশারা করে তিলাওয়াত করছিলেন: 'সত্য এসেছে ও মিথ্যা বিলুপ্ত হয়েছে; নিশ্চয়ই মিথ্যা বিলুপ্ত হওয়ারই যোগ্য।' (সূরা বনি ইসরাঈল ১৭:৮১)—আর মূর্তিগুলো একে একে মুখ থুবড়ে পড়ছিল (সহিহ বুখারি ২৪৭৮ ও ৪২৮৭)। এরপর তিনি কাবা ঘরে প্রবেশ করে নামাজ পড়েন ও কাবার ছাদে উঠে বিলাল (রা.)-কে আজান দেওয়ার নির্দেশ দেন।",
                contentEn = "At the Ka'bah, touching each of the 360 idols with his staff while reciting Quran 17:81—'Truth has come and falsehood has vanished'—every idol toppled (Bukhari 2478, 4287). He prayed inside the Ka'bah and instructed Bilal (RA) to climb atop it and call the Adhan."
            ),
            StoryPage(
                pageTitleBn = "৪. কুরাইশদের প্রতি ঐতিহাসিক সাধারণ ক্ষমা",
                pageTitleEn = "4. General Amnesty to Former Persecutors",
                contentBn = "দীর্ঘ ২১ বছর ধরে যারা তাঁকে, তাঁর সাহাবীদের এবং তাঁর পরিবারকে অত্যাচার ও মক্কাছাড়া করেছিল, তারা আজ ভীতসন্ত্রস্ত অবস্থায় কাবার চত্বরে দাঁড়িয়ে অপেক্ষা করছে। নবীজি ﷺ জিজ্ঞেস করলেন: 'আজ তোমরা আমার কাছ থেকে কী আচরণ আশা করো?' তারা বলল, 'আপনি তো আমাদের সম্ভ্রান্ত ভাই ও ভাইয়ের সন্তান।'\n\nদয়ার নবী ﷺ ইউসুফ (আ.)-এর মতো ঘোষণা করলেন: 'আজ তোমাদের বিরুদ্ধে কোনো ভর্ৎসনা নেই; তোমরা সবাই মুক্ত (ফাজহাবু ফা-আনতুমুত তুলাকা)!' (সীরাতে ইবনে হিশাম ও বায়হাকি; ইসলামের ক্ষমার চিরন্তন দৃষ্টান্ত)।",
                contentEn = "Facing the very people who had boycotted, tortured, and driven him out, the Prophet ﷺ asked what they expected. They answered: 'A noble brother and son of a noble brother.'\n\nEchoing Prophet Yusuf (AS), he declared general amnesty: 'No blame is upon you today—go, for you are free!' (Ibn Hisham)—winning the hearts of Makkah to Islam."
            ),
            StoryPage(
                pageTitleBn = "৫. কাবার চাবি আমানতদারের কাছে ফেরত",
                pageTitleEn = "5. Returning the Keys With Justice",
                contentBn = "কাবার চাবি আগে থেকেই উসমান ইবনে তালহার (রা.) বংশের দায়িত্বে ছিল। বিজয়ের পর সূরা আন-নিসার (৪:৫৮) আয়াত নাজিল হয়—'নিশ্চয়ই আল্লাহ তোমাদের আমানতসমূহ তার প্রকৃত হকদারদের কাছে পৌঁছে দেওয়ার নির্দেশ দেন।' রাসূলুল্লাহ ﷺ সেই ঐতিহাসিক চাবিটি পুনরায় উসমান ইবনে তালহা (রা.)-এর হাতেই চিরস্থায়ী আমানত হিসেবে তুলে দেন।",
                contentEn = "Following the revelation of Quran 4:58 commanding that trusts be returned to their rightful keepers, the Prophet ﷺ restored the keys of the Ka'bah permanently to Uthman ibn Talhah (RA) and his family—cementing justice over favoritism."
            )
        ),

        "seerah_farewell_sermon" to listOf(
            StoryPage(
                pageTitleBn = "১. আরাফাতের ময়দানে লক্ষাধিক সাহাবীর সমাবেশ",
                pageTitleEn = "1. The Gathering at Arafat (10 AH)",
                contentBn = "দশম হিজরিতে নবী করীম ﷺ জীবনের একমাত্র হজ আদায়ের জন্য মক্কা অভিমুখে যাত্রা করেন; প্রায় এক লক্ষাধিক সাহাবী এই বরকতময় সফরে শরিক হন। ৯ই জিলহজ আরাফাতের ময়দানে উটনীর পিঠে বসে তিনি উম্মতের উদ্দেশ্যে এক ঐতিহাসিক বিদায়ী ভাষণ দেন (সহিহ মুসলিম ১২১৮)।",
                contentEn = "In 10 AH, the Prophet ﷺ performed his single Hajj alongside over a hundred thousand Companions. Seated on his camel in the plain of Arafat on 9 Dhul-Hijjah, he delivered a timeless farewell address (Muslim 1218)."
            ),
            StoryPage(
                pageTitleBn = "২. জীবন-সম্পদের পবিত্রতা ও নারীর অধিকার",
                pageTitleEn = "2. Sanctity of Life & Rights of Women",
                contentBn = "তিনি স্পষ্ট ঘোষণা করেন: 'নিশ্চয়ই তোমাদের রক্ত ও সম্পদ আজকের এই দিন, এই মাস ও এই শহরের মতোই পবিত্র।' জাহিলিয়াতের সমস্ত রক্তের বদলা ও সুদ (রিবা) তিনি বাতিল ঘোষণা করেন।\n\nনারীদের ব্যাপারে তিনি জোর দিয়ে বলেন: 'নারীদের ব্যাপারে তোমরা আল্লাহকে ভয় করো; কারণ তোমরা আল্লাহর আমানত হিসেবেই তাদের গ্রহণ করেছ।' এবং প্রত্যেক মুসলিম একে অপরের ভাই হিসেবে সম্মান রক্ষা করবে (মুসলিম ১২১৮)।",
                contentEn = "He proclaimed that every believer's blood, property, and honor are sacred, abolished pre-Islamic blood feuds and usury, and urged the Ummah: 'Fear Allah regarding women, for you have taken them as a trust from Allah' (Muslim 1218)."
            ),
            StoryPage(
                pageTitleBn = "৩. আল-কুরআনের ওসিয়ত ও দ্বীনের পূর্ণতা",
                pageTitleEn = "3. Holding Fast to Quran & Perfection of Deen",
                contentBn = "তিনি উম্মতের উদ্দেশ্যে শেষ বার্তা দিয়ে বলেন: 'আমি তোমাদের মাঝে এমন একটি জিনিস রেখে যাচ্ছি, যা দৃঢ়ভাবে আঁকড়ে ধরলে তোমরা কখনো পথভ্রষ্ট হবে না—আর তা হলো আল্লাহর কিতাব (আল-কুরআন)।' এরপর উপস্থিত জনতাকে সাক্ষ্য রেখে আসমানের দিকে আঙুল তুলে বললেন: 'হে আল্লাহ! আপনি সাক্ষী থাকুন।' (মুসলিম ১২১৮)।\n\nসেদিনই সূরা আল-মায়েদার (৫:৩) আয়াত নাজিল হয়ে ইসলামের পরিপূর্ণতা ঘোষিত হয় (বুখারি ৪৫)।",
                contentEn = "He left a clear safeguard: 'I have left among you that which if you hold fast to, you will never go astray—the Book of Allah,' raising his finger to the sky calling Allah as witness (Muslim 1218).\n\nThat day Quran 5:3 was revealed proclaiming the religion perfected (Bukhari 45)."
            )
        )
    )
}
