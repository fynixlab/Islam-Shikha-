package com.example.data.verified

import com.example.data.model.AyahItem
import com.example.data.model.RevelationType
import com.example.data.model.SurahInfo

object QuranCatalog {
    private val M = RevelationType.MAKKI
    private val D = RevelationType.MADANI

    val allSurahs: List<SurahInfo> = listOf(
        SurahInfo(1, "الفاتحة", "Al-Fatihah", "আল-ফাতিহা", "The Opening", "সূচনা", 7, M, 1),
        SurahInfo(2, "البقرة", "Al-Baqarah", "আল-বাকারা", "The Cow", "বকনা-বাছুর", 286, D, 1),
        SurahInfo(3, "آل عمران", "Ali 'Imran", "আলে-ইমরান", "Family of Imran", "ইমরানের পরিবার", 200, D, 3),
        SurahInfo(4, "النساء", "An-Nisa", "আন-নিসা", "The Women", "নারী", 176, D, 4),
        SurahInfo(5, "المائدة", "Al-Ma'idah", "আল-মায়িদাহ", "The Table Spread", "খাদ্য পরিবেশিত পাত্র", 120, D, 6),
        SurahInfo(6, "الأنعام", "Al-An'am", "আল-আনআম", "The Cattle", "গবাদি পশু", 165, M, 7),
        SurahInfo(7, "الأعراف", "Al-A'raf", "আল-আরাফ", "The Heights", "উচ্চ স্থান", 206, M, 8),
        SurahInfo(8, "الأنفال", "Al-Anfal", "আল-আনফাল", "The Spoils of War", "যুদ্ধলব্ধ সম্পদ", 75, D, 9),
        SurahInfo(9, "التوبة", "At-Tawbah", "আত-তাওবাহ", "The Repentance", "অনুশোচনা", 129, D, 10),
        SurahInfo(10, "يونس", "Yunus", "ইউনুস", "Jonah", "নবী ইউনুস (আ.)", 109, M, 11),
        SurahInfo(11, "هود", "Hud", "হুদ", "Hud", "নবী হুদ (আ.)", 123, M, 11),
        SurahInfo(12, "يوسف", "Yusuf", "ইউসুফ", "Joseph", "নবী ইউসুফ (আ.)", 111, M, 12),
        SurahInfo(13, "الرعد", "Ar-Ra'd", "আর-রাদ", "The Thunder", "বজ্রনাদ", 43, D, 13),
        SurahInfo(14, "ابراهيم", "Ibrahim", "ইবরাহিম", "Abraham", "নবী ইবরাহিম (আ.)", 52, M, 13),
        SurahInfo(15, "الحجر", "Al-Hijr", "আল-হিজর", "The Rocky Tract", "পাথুরে উপত্যকা", 99, M, 14),
        SurahInfo(16, "النحل", "An-Nahl", "আন-নাহল", "The Bee", "মৌমাছি", 128, M, 14),
        SurahInfo(17, "الإسراء", "Al-Isra", "বনী ইসরাঈল", "The Night Journey", "নৈশ ভ্রমণ", 111, M, 15),
        SurahInfo(18, "الكهف", "Al-Kahf", "আল-কাহফ", "The Cave", "গুহা", 110, M, 15),
        SurahInfo(19, "مريم", "Maryam", "মারইয়াম", "Mary", "মরিয়ম (আ.)", 98, M, 16),
        SurahInfo(20, "طه", "Taha", "ত্বা-হা", "Ta-Ha", "ত্বা-হা", 135, M, 16),
        SurahInfo(21, "الأنبياء", "Al-Anbya", "আল-আম্বিয়া", "The Prophets", "নবীগণ", 112, M, 17),
        SurahInfo(22, "الحج", "Al-Hajj", "আল-হাজ্জ", "The Pilgrimage", "হজ", 78, D, 17),
        SurahInfo(23, "المؤمنون", "Al-Mu'minun", "আল-মুমিনুন", "The Believers", "মুমিনগণ", 118, M, 18),
        SurahInfo(24, "النور", "An-Nur", "আন-নূর", "The Light", "আলো", 64, D, 18),
        SurahInfo(25, "الفرقان", "Al-Furqan", "আল-ফুরকান", "The Criterion", "সত্য-মিথ্যার মানদণ্ড", 77, M, 18),
        SurahInfo(26, "الشعراء", "Ash-Shu'ara", "আশ-শুআরা", "The Poets", "কবিগণ", 227, M, 19),
        SurahInfo(27, "النمل", "An-Naml", "আন-নামল", "The Ant", "পিপীলিকা", 93, M, 19),
        SurahInfo(28, "القصص", "Al-Qasas", "আল-কাসাস", "The Stories", "কাহিনী", 88, M, 20),
        SurahInfo(29, "العنكبوت", "Al-'Ankabut", "আল-আনকাবুত", "The Spider", "মাকড়সা", 69, M, 20),
        SurahInfo(30, "الروم", "Ar-Rum", "আর-রূম", "The Romans", "রোমান জাতি", 60, M, 21),
        SurahInfo(31, "لقمان", "Luqman", "লুকমান", "Luqman", "হযরত লুকমান", 34, M, 21),
        SurahInfo(32, "السجدة", "As-Sajdah", "আস-সাজদাহ", "The Prostration", "সিজদাহ", 30, M, 21),
        SurahInfo(33, "الأحزاب", "Al-Ahzab", "আল-আহযাব", "The Combined Forces", "সম্মিলিত বাহিনী", 73, D, 21),
        SurahInfo(34, "سبإ", "Saba", "সাবা", "Sheba", "সাবা জাতি", 54, M, 22),
        SurahInfo(35, "فاطر", "Fatir", "ফাতির", "Originator", "স্রষ্টা", 45, M, 22),
        SurahInfo(36, "يس", "Ya-Sin", "ইয়াসীন", "Ya Sin", "ইয়াসীন", 83, M, 22),
        SurahInfo(37, "الصافات", "As-Saffat", "আস-সাফফাত", "Those Ranged in Ranks", "সারিবদ্ধভাবে দণ্ডায়মান", 182, M, 23),
        SurahInfo(38, "ص", "Sad", "ছোয়াদ", "The Letter Sad", "ছোয়াদ", 88, M, 23),
        SurahInfo(39, "الزمر", "Az-Zumar", "আয-যুমার", "The Troops", "দলসমূহ", 75, M, 23),
        SurahInfo(40, "غافر", "Ghafir", "আল-মু'মিন", "The Forgiver", "ক্ষমাকারী", 85, M, 24),
        SurahInfo(41, "فصلت", "Fussilat", "হামীম সাজদাহ", "Explained in Detail", "সুস্পষ্ট বিবরণ", 54, M, 24),
        SurahInfo(42, "الشورى", "Ash-Shuraa", "আশ-শূরা", "The Consultation", "পরামর্শ", 53, M, 25),
        SurahInfo(43, "الزخرف", "Az-Zukhruf", "আয-যুখরুফ", "The Ornaments of Gold", "স্বর্ণালংকার", 89, M, 25),
        SurahInfo(44, "الدخان", "Ad-Dukhan", "আদ-দুখান", "The Smoke", "ধোঁয়া", 59, M, 25),
        SurahInfo(45, "الجاثية", "Al-Jathiyah", "আল-জাসিয়াহ", "The Crouching", "নতজানু", 37, M, 25),
        SurahInfo(46, "الأحقاف", "Al-Ahqaf", "আল-আহকাফ", "The Wind-Curved Sandhills", "বালুর পাহাড়", 35, M, 26),
        SurahInfo(47, "محمد", "Muhammad", "মুহাম্মদ", "Muhammad", "হযরত মুহাম্মদ (সা.)", 38, D, 26),
        SurahInfo(48, "الفتح", "Al-Fath", "আল-ফাতহ", "The Victory", "বিজয়", 29, D, 26),
        SurahInfo(49, "الحجرات", "Al-Hujurat", "আল-হুজুরাত", "The Rooms", "বাসগৃহসমূহ", 18, D, 26),
        SurahInfo(50, "ق", "Qaf", "ক্বাফ", "The Letter Qaf", "ক্বাফ", 45, M, 26),
        SurahInfo(51, "الذاريات", "Adh-Dhariyat", "আয-যারিয়াত", "The Winnowing Winds", "বিক্ষেপকারী বাতাস", 60, M, 26),
        SurahInfo(52, "الطور", "At-Tur", "আত-তূর", "The Mount", "তূর পর্বত", 49, M, 27),
        SurahInfo(53, "النجم", "An-Najm", "আন-নাজম", "The Star", "নক্ষত্র", 62, M, 27),
        SurahInfo(54, "القمر", "Al-Qamar", "আল-কামার", "The Moon", "চন্দ্র", 55, M, 27),
        SurahInfo(55, "الرحمن", "Ar-Rahman", "আর-রহমান", "The Beneficent", "পরম করুণাময়", 78, D, 27),
        SurahInfo(56, "الواقعة", "Al-Waqi'ah", "আল-ওয়াকিয়াহ", "The Inevitable", "অবশ্যম্ভাবী ঘটনা", 96, M, 27),
        SurahInfo(57, "الحديد", "Al-Hadid", "আল-হাদীদ", "The Iron", "লৌহ", 29, D, 27),
        SurahInfo(58, "المجادلة", "Al-Mujadila", "আল-মুজাদিলাহ", "The Pleading Woman", "অনুযোগকারিণী", 22, D, 28),
        SurahInfo(59, "الحشر", "Al-Hashr", "আল-হাশর", "The Exile", "সমাবেশ", 24, D, 28),
        SurahInfo(60, "الممتحنة", "Al-Mumtahanah", "আল-মুমতাহিনাহ", "She that is to be examined", "পরীক্ষিত নারী", 13, D, 28),
        SurahInfo(61, "الصف", "As-Saf", "আস-সাফ", "The Ranks", "সারিবদ্ধ সৈন্য", 14, D, 28),
        SurahInfo(62, "الجمعة", "Al-Jumu'ah", "আল-জুমুআহ", "The Congregation", "শুক্রবার", 11, D, 28),
        SurahInfo(63, "المنافقون", "Al-Munafiqun", "আল-মুনাফিকুন", "The Hypocrites", "কপট বিশ্বাসীগণ", 11, D, 28),
        SurahInfo(64, "التغابن", "At-Taghabun", "আত-তাগাবুন", "The Mutual Disillusion", "ক্ষতি ও প্রতারণা", 18, D, 28),
        SurahInfo(65, "الطلاق", "At-Talaq", "আত-তালাক", "The Divorce", "তালাক", 12, D, 28),
        SurahInfo(66, "التحريم", "At-Tahrim", "আত-তাহরীম", "The Prohibition", "নিষিদ্ধকরণ", 12, D, 28),
        SurahInfo(67, "الملك", "Al-Mulk", "আল-মুলক", "The Sovereignty", "সার্বভৌমত্ব", 30, M, 29),
        SurahInfo(68, "القلم", "Al-Qalam", "আল-কলম", "The Pen", "কলম", 52, M, 29),
        SurahInfo(69, "الحاقة", "Al-Haqqah", "আল-হাক্কাহ", "The Reality", "সুনিশ্চিত সত্য", 52, M, 29),
        SurahInfo(70, "المعارج", "Al-Ma'arij", "আল-মাআরিজ", "The Ascending Stairways", "উন্নয়নের সোপান", 44, M, 29),
        SurahInfo(71, "نوح", "Nuh", "নূহ", "Noah", "নবী নূহ (আ.)", 28, M, 29),
        SurahInfo(72, "الجن", "Al-Jinn", "আল-জিন", "The Jinn", "জিন জাতি", 28, M, 29),
        SurahInfo(73, "المزمل", "Al-Muzzammil", "আল-মুযযাম্মিল", "The Enshrouded One", "বস্ত্রাবৃত", 20, M, 29),
        SurahInfo(74, "المدثر", "Al-Muddaththir", "আল-মুদ্দাসসির", "The Cloaked One", "আবৃত", 56, M, 29),
        SurahInfo(75, "القيامة", "Al-Qiyamah", "আল-কিয়ামাহ", "The Resurrection", "পুনরুত্থান", 40, M, 29),
        SurahInfo(76, "الانسان", "Al-Insan", "আদ-দাহর / আল-ইনসান", "The Man", "মানুষ", 31, D, 29),
        SurahInfo(77, "المرسلات", "Al-Mursalat", "আল-মুরসালাত", "The Emissaries", "প্রেরিত বায়ু", 50, M, 29),
        SurahInfo(78, "النبإ", "An-Naba", "আন-নাবা", "The Tidings", "মহাসংবাদ", 40, M, 30),
        SurahInfo(79, "النازعات", "An-Nazi'at", "আন-নাযিআত", "Those who drag forth", "প্রচেষ্টাকারী", 46, M, 30),
        SurahInfo(80, "عبس", "'Abasa", "আবাসা", "He Frowned", "ভ্রুকুটি করলেন", 42, M, 30),
        SurahInfo(81, "التكوير", "At-Takwir", "আত-তাকভীর", "The Overthrowing", "আলোহীন হওয়া", 29, M, 30),
        SurahInfo(82, "الإنفطار", "Al-Infitar", "আল-ইনফিতার", "The Cleaving", "বিদীর্ণ হওয়া", 19, M, 30),
        SurahInfo(83, "المطففين", "Al-Mutaffifin", "আল-মুতাফফিফীন", "The Defrauding", "ওজনে কমদানকারী", 36, M, 30),
        SurahInfo(84, "الإنشقاق", "Al-Inshiqaq", "আল-ইনশিকাক", "The Sundering", "ফেটে যাওয়া", 25, M, 30),
        SurahInfo(85, "البروج", "Al-Buruj", "আল-বুরুজ", "The Mansions of the Stars", "নক্ষত্রপুঞ্জ", 22, M, 30),
        SurahInfo(86, "الطارق", "At-Tariq", "আত-তারিক", "The Nightcommer", "রাতের আগন্তুক", 17, M, 30),
        SurahInfo(87, "الأعلى", "Al-A'la", "আল-আ'লা", "The Most High", "সর্বোচ্চ", 19, M, 30),
        SurahInfo(88, "الغاشية", "Al-Ghashiyah", "আল-গাশিয়াহ", "The Overwhelming", "বিহ্বলকর ঘটনা", 26, M, 30),
        SurahInfo(89, "الفجر", "Al-Fajr", "আল-ফজর", "The Dawn", "ভোর", 30, M, 30),
        SurahInfo(90, "البلد", "Al-Balad", "আল-বালাদ", "The City", "নগর", 20, M, 30),
        SurahInfo(91, "الشمس", "Ash-Shams", "আশ-শামস", "The Sun", "সূর্য", 15, M, 30),
        SurahInfo(92, "الليل", "Al-Layl", "আল-লাইল", "The Night", "রাত্রি", 21, M, 30),
        SurahInfo(93, "الضحى", "Ad-Duhaa", "আদ-দুহা", "The Morning Hours", "পূর্বাহ্ণ", 11, M, 30),
        SurahInfo(94, "الشرح", "Ash-Sharh", "আল-ইনশিরাহ", "The Relief", "বক্ষ প্রশস্তকরণ", 8, M, 30),
        SurahInfo(95, "التين", "At-Tin", "আত-তীন", "The Fig", "ডুমুর", 8, M, 30),
        SurahInfo(96, "العلق", "Al-'Alaq", "আল-আলাক", "The Clot", "রক্তপিণ্ড", 19, M, 30),
        SurahInfo(97, "القدر", "Al-Qadr", "আল-কদর", "The Power", "মহিমান্বিত রাত", 5, M, 30),
        SurahInfo(98, "البينة", "Al-Bayyinah", "আল-বাইয়্যিনাহ", "The Clear Proof", "সুস্পষ্ট প্রমাণ", 8, D, 30),
        SurahInfo(99, "الزلزلة", "Az-Zalzalah", "আয-যিলযাল", "The Earthquake", "ভূমিকম্প", 8, D, 30),
        SurahInfo(100, "العاديات", "Al-'Adiyat", "আল-আদিয়াত", "The Courser", "অভিযানকারী অশ্বরাজি", 11, M, 30),
        SurahInfo(101, "القارعة", "Al-Qari'ah", "আল-কারিয়াহ", "The Calamity", "মহাসংকট", 11, M, 30),
        SurahInfo(102, "التكاثر", "At-Takathur", "আত-তাকাসুর", "The Rivalry in world increase", "প্রাচুর্যের প্রতিযোগিতা", 8, M, 30),
        SurahInfo(103, "العصر", "Al-'Asr", "আল-আসর", "The Declining Day", "সময়ের শপথ", 3, M, 30),
        SurahInfo(104, "الهمزة", "Al-Humazah", "আল-হুমাযাহ", "The Traducer", "পরনিন্দাকারী", 9, M, 30),
        SurahInfo(105, "الفيل", "Al-Fil", "আল-ফীল", "The Elephant", "হাতি", 5, M, 30),
        SurahInfo(106, "قريش", "Quraysh", "কুরাইশ", "Quraysh", "কুরাইশ গোত্র", 4, M, 30),
        SurahInfo(107, "الماعون", "Al-Ma'un", "আল-মাউন", "The Small Kindnesses", "নিত্যপ্রয়োজনীয় সাহায্য", 7, M, 30),
        SurahInfo(108, "الكوثر", "Al-Kawthar", "আল-কাওসার", "The Abundance", "প্রাচুর্য", 3, M, 30),
        SurahInfo(109, "الكافرون", "Al-Kafirun", "আল-কাফিরুন", "The Disbelievers", "অবিশ্বাসীগণ", 6, M, 30),
        SurahInfo(110, "النصر", "An-Nasr", "আন-নাসর", "The Divine Support", "সাহায্য", 3, D, 30),
        SurahInfo(111, "المسد", "Al-Masad", "আল-লাহাব", "The Palm Fiber", "পাকানো রশি", 5, M, 30),
        SurahInfo(112, "الإخلاص", "Al-Ikhlas", "আল-ইখলাস", "The Sincerity", "একনিষ্ঠতা", 4, M, 30),
        SurahInfo(113, "الفلق", "Al-Falaq", "আল-ফালাক", "The Daybreak", "নিশিভোর", 5, M, 30),
        SurahInfo(114, "الناس", "An-Nas", "আন-নাস", "Mankind", "মানবজাতি", 6, M, 30)
    )

    val featuredDailyVerses: List<AyahItem> = listOf(
        AyahItem(
            surahNumber = 2,
            ayahNumber = 183,
            arabicText = "يَا أَيُّهَا الَّذِينَ آمَنُوا كُتِبَ عَلَيْكُمُ الصِّيَامُ كَمَا كُتِبَ عَلَى الَّذِينَ مِن قَبْلِكُمْ لَعَلَّكُمْ تَتَّقُونَ",
            transliteration = "Ya ayyuhalladhina amanu kutiba 'alaykumus-siyamu kama kutiba 'alalladhina min qablikum la'allakum tattaqun.",
            bengaliTranslation = "হে ঈমানদারগণ! তোমাদের ওপর সিয়াম (রোজা) ফরজ করা হয়েছে, যেমন ফরজ করা হয়েছিল তোমাদের পূর্ববর্তীদের ওপর, যাতে তোমরা তাকওয়া অর্জন করতে পারো।",
            englishTranslation = "O you who have believed, decreed upon you is fasting as it was decreed upon those before you that you may become righteous."
        ),
        AyahItem(
            surahNumber = 2,
            ayahNumber = 185,
            arabicText = "شَهْرُ رَمَضَانَ الَّذِي أُنزِلَ فِيهِ الْقُرْآنُ هُدًى لِّلنَّاسِ وَبَيِّنَاتٍ مِّنَ الْهُدَىٰ وَالْفُرْقَانِ",
            transliteration = "Shahru Ramadanal-ladhi unzila fihil-Qur'anu hudan lin-nasi wa bayyinatin minal-huda wal-furqan.",
            bengaliTranslation = "রমজান মাস, যে মাসে কুরআন নাজিল করা হয়েছে মানুষের জন্য হেদায়েত এবং সত্য-মিথ্যার পার্থক্যকারী সুস্পষ্ট নিদর্শনস্বরূপ।",
            englishTranslation = "The month of Ramadan is that in which was revealed the Quran, a guidance for the people and clear proofs of guidance and criterion."
        ),
        AyahItem(
            surahNumber = 2,
            ayahNumber = 186,
            arabicText = "وَإِذَا سَأَلَكَ عِبَادِي عَنِّي فَإِنِّي قَرِيبٌ ۖ أُجِيبُ دَعْوَةَ الدَّاعِ إِذَا دَعَانِ",
            transliteration = "Wa idha sa'alaka 'ibadi 'anni fa-inni qaribun ujibu da'watad-da'i idha da'an.",
            bengaliTranslation = "আর আমার বান্দারা যখন তোমার কাছে আমার সম্পর্কে জিজ্ঞেস করে, তখন নিশ্চয়ই আমি নিকটেই আছি। আমি আহ্বানকারীর ডাকে সাড়া দিই যখন সে আমাকে ডাকে।",
            englishTranslation = "And when My servants ask you concerning Me - indeed I am near. I respond to the invocation of the supplicant when he calls upon Me."
        ),
        AyahItem(
            surahNumber = 2,
            ayahNumber = 153,
            arabicText = "يَا أَيُّهَا الَّذِينَ آمَنُوا اسْتَعِينُوا بِالصَّبْرِ وَالصَّلَاةِ ۚ إِنَّ اللَّهَ مَعَ الصَّابِرِينَ",
            transliteration = "Ya ayyuhalladhina amanus-ta'inu bis-sabri was-salah, innAllaha ma'as-sabirin.",
            bengaliTranslation = "হে ঈমানদারগণ! তোমরা ধৈর্য ও সালাতের মাধ্যমে সাহায্য প্রার্থনা করো। নিশ্চয়ই আল্লাহ ধৈর্যশীলদের সাথে আছেন।",
            englishTranslation = "O you who have believed, seek help through patience and prayer. Indeed, Allah is with the patient."
        ),
        AyahItem(
            surahNumber = 97,
            ayahNumber = 1,
            arabicText = "إِنَّا أَنزَلْنَاهُ فِي لَيْلَةِ الْقَدْرِ",
            transliteration = "Inna anzalnahu fi laylatil-qadr.",
            bengaliTranslation = "নিশ্চয়ই আমি একে (কুরআন) নাজিল করেছি মহিমান্বিত রাতে (লাইলাতুল কদরে)।",
            englishTranslation = "Indeed, We sent the Quran down during the Night of Decree."
        )
    )

    private val offlineSurahVerses: Map<Int, List<AyahItem>> = mapOf(
        1 to listOf(
            AyahItem(1, 1, "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ", "Bismillahir-Rahmanir-Rahim", "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে (শুরু করছি)।", "In the name of Allah, the Entirely Merciful, the Especially Merciful."),
            AyahItem(1, 2, "الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ", "Al-hamdu lillahi Rabbil-'alamin", "সকল প্রশংসা সমগ্র জগতের প্রতিপালক আল্লাহর জন্য।", "All praise is due to Allah, Lord of the worlds."),
            AyahItem(1, 3, "الرَّحْمَٰنِ الرَّحِيمِ", "Ar-Rahmanir-Rahim", "যিনি পরম করুণাময়, অসীম দয়ালু।", "The Entirely Merciful, the Especially Merciful."),
            AyahItem(1, 4, "مَالِكِ يَوْمِ الدِّينِ", "Maliki yawmid-din", "যিনি বিচার দিনের মালিক।", "Sovereign of the Day of Recompense."),
            AyahItem(1, 5, "إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ", "Iyyaka na'budu wa iyyaka nasta'in", "আমরা কেবল আপনারই ইবাদত করি এবং কেবল আপনারই সাহায্য প্রার্থনা করি।", "It is You we worship and You we ask for help."),
            AyahItem(1, 6, "اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ", "Ihdinas-siratal-mustaqim", "আমাদেরকে সরল-সঠিক পথ প্রদর্শন করুন।", "Guide us to the straight path."),
            AyahItem(1, 7, "صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ", "Siratalladhina an'amta 'alayhim ghayril-maghdubi 'alayhim wa lad-dallin", "তাদের পথ, যাদের ওপর আপনি অনুগ্রহ করেছেন; তাদের পথ নয়, যারা অভিশপ্ত ও পথভ্রষ্ট হয়েছে।", "The path of those upon whom You have bestowed favor, not of those who have evoked anger or of those who are astray.")
        ),
        2 to listOf(
            AyahItem(2, 183, "يَا أَيُّهَا الَّذِينَ آمَنُوا كُتِبَ عَلَيْكُمُ الصِّيَامُ كَمَا كُتِبَ عَلَى الَّذِينَ مِن قَبْلِكُمْ لَعَلَّكُمْ تَتَّقُونَ", "Ya ayyuhalladhina amanu kutiba 'alaykumus-siyamu kama kutiba 'alalladhina min qablikum la'allakum tattaqun.", "হে ঈমানদারগণ! তোমাদের ওপর সিয়াম (রোজা) ফরজ করা হয়েছে, যেমন ফরজ করা হয়েছিল তোমাদের পূর্ববর্তীদের ওপর, যাতে তোমরা তাকওয়া অর্জন করতে পারো।", "O you who have believed, decreed upon you is fasting as it was decreed upon those before you that you may become righteous."),
            AyahItem(2, 184, "أَيَّامًا مَّعْدُودَاتٍ ۚ فَمَن كَانَ مِنكُم مَّرِيضًا أَوْ عَلَىٰ سَفَرٍ فَعِدَّةٌ مِّنْ أَيَّامٍ أُخَرَ", "Ayyaman ma'dudat, faman kana minkum maridan aw 'ala safarin fa'iddatun min ayyamin ukhar.", "তা গণনার কয়েকটি দিন মাত্র। অতঃপর তোমাদের মধ্যে কেউ অসুস্থ হলে বা সফরে থাকলে অন্য দিনগুলোতে এই সংখ্যা পূর্ণ করে নেবে।", "Fasting for a limited number of days. So whoever among you is ill or on a journey - then an equal number of days are to be made up."),
            AyahItem(2, 185, "شَهْرُ رَمَضَانَ الَّذِي أُنزِلَ فِيهِ الْقُرْآنُ هُدًى لِّلنَّاسِ وَبَيِّنَاتٍ مِّنَ الْهُدَىٰ وَالْفُرْقَانِ", "Shahru Ramadanal-ladhi unzila fihil-Qur'anu hudan lin-nasi wa bayyinatin minal-huda wal-furqan.", "রমজান মাস, যে মাসে কুরআন নাজিল করা হয়েছে মানুষের জন্য হেদায়েত এবং সত্য-মিথ্যার পার্থক্যকারী সুস্পষ্ট নিদর্শনস্বরূপ।", "The month of Ramadan is that in which was revealed the Quran, a guidance for the people and clear proofs of guidance and criterion."),
            AyahItem(2, 186, "وَإِذَا سَأَلَكَ عِبَادِي عَنِّي فَإِنِّي قَرِيبٌ ۖ أُجِيبُ دَعْوَةَ الدَّاعِ إِذَا دَعَانِ", "Wa idha sa'alaka 'ibadi 'anni fa-inni qaribun ujibu da'watad-da'i idha da'an.", "আর আমার বান্দারা যখন তোমার কাছে আমার সম্পর্কে জিজ্ঞেস করে, তখন নিশ্চয়ই আমি নিকটেই আছি। আমি আহ্বানকারীর ডাকে সাড়া দিই যখন সে আমাকে ডাকে।", "And when My servants ask you concerning Me - indeed I am near. I respond to the invocation of the supplicant when he calls upon Me."),
            AyahItem(2, 255, "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ", "Allahu la ilaha illa Huwal-Hayyul-Qayyum, la ta'khudhuhu sinatun wa la nawm, lahu ma fis-samawati wa ma fil-ard.", "আল্লাহ—তিনি ছাড়া কোনো উপাস্য নেই। তিনি চিরঞ্জীব, সর্বসত্তার ধারক। তন্দ্রা ও নিদ্রা তাঁকে স্পর্শ করে না। আসমান ও জমিনে যা কিছু আছে সবই তাঁর। (আয়াতুল কুরসি)", "Allah - there is no deity except Him, the Ever-Living, the Sustainer of all existence. Neither drowsiness overtakes Him nor sleep. To Him belongs whatever is in the heavens and whatever is on the earth.")
        ),
        97 to listOf(
            AyahItem(97, 1, "إِنَّا أَنزَلْنَاهُ فِي لَيْلَةِ الْقَدْرِ", "Inna anzalnahu fi laylatil-qadr", "নিশ্চয়ই আমি এই কুরআন নাজিল করেছি মহিমান্বিত রজনীতে (লাইলাতুল কদরে)।", "Indeed, We sent the Quran down during the Night of Decree."),
            AyahItem(97, 2, "وَمَا أَدْرَاكَ مَا لَيْلَةُ الْقَدْرِ", "Wa ma adraka ma laylatul-qadr", "আর কিসে আপনাকে জানাবে লাইলাতুল কদর কী?", "And what can make you know what is the Night of Decree?"),
            AyahItem(97, 3, "لَيْلَةُ الْقَدْرِ خَيْرٌ مِّنْ أَلْفِ شَهْرٍ", "Laylatul-qadri khayrun min alfi shahr", "লাইলাতুল কদর এক হাজার মাসের চেয়েও উত্তম।", "The Night of Decree is better than a thousand months."),
            AyahItem(97, 4, "تَنَزَّلُ الْمَلَائِكَةُ وَالرُّوحُ فِيهَا بِإِذْنِ رَبِّهِم مِّن كُلِّ أَمْرٍ", "Tanazzalul-mala'ikatu war-ruhu fiha bi-idhni Rabbihim min kulli amr", "সে রাতে ফেরেশতাগণ ও রূহ (জিবরীল) তাদের প্রতিপালকের অনুমতিক্রমে সকল সিদ্ধান্ত নিয়ে অবতরণ করেন।", "The angels and the Spirit descend therein by permission of their Lord for every matter."),
            AyahItem(97, 5, "سَلَامٌ هِيَ حَتَّىٰ مَطْلَعِ الْفَجْرِ", "Salamun hiya hatta matla'il-fajr", "শান্তিময় সেই রাত ফজর উদিত হওয়া পর্যন্ত।", "Peace it is until the emergence of dawn.")
        ),
        103 to listOf(
            AyahItem(103, 1, "وَالْعَصْرِ", "Wal-'asr", "সময়ের কসম!", "By time,"),
            AyahItem(103, 2, "إِنَّ الْإِنسَانَ لَفِي خُسْرٍ", "Innal-insana lafi khusr", "নিশ্চয়ই মানুষ ক্ষতির মধ্যে রয়েছে,", "Indeed, mankind is in loss,"),
            AyahItem(103, 3, "إِلَّا الَّذِينَ آمَنُوا وَعَمِلُوا الصَّالِحَاتِ وَتَوَاصَوْا بِالْحَقِّ وَتَوَاصَوْا بِالصَّبْرِ", "Illalladhina amanu wa 'amilus-salihati wa tawasaw bil-haqqi wa tawasaw bis-sabr", "তারা ব্যতীত যারা ঈমান এনেছে, সৎকর্ম করেছে এবং পরস্পরকে সত্য ও ধৈর্যের উপদেশ দিয়েছে।", "Except for those who have believed and done righteous deeds and advised each other to truth and advised each other to patience.")
        ),
        108 to listOf(
            AyahItem(108, 1, "إِنَّا أَعْطَيْنَاكَ الْكَوْثَرَ", "Inna a'taynakal-kawthar", "নিশ্চয়ই আমি আপনাকে কাওসার (অজস্র কল্যাণ) দান করেছি।", "Indeed, We have granted you Al-Kawthar."),
            AyahItem(108, 2, "فَصَلِّ لِرَبِّكَ وَانْحَرْ", "Fasalli li-Rabbika wanhar", "অতএব আপনার প্রতিপালকের উদ্দেশ্যে সালাত আদায় করুন এবং কুরবানি করুন।", "So pray to your Lord and sacrifice."),
            AyahItem(108, 3, "إِنَّ شَانِئَكَ هُوَ الْأَبْتَرُ", "Inna shani'aka huwal-abtar", "নিশ্চয়ই আপনার প্রতি বিদ্বেষ পোষণকারীই নির্বংশ।", "Indeed, your enemy is the one cut off.")
        ),
        109 to listOf(
            AyahItem(109, 1, "قُلْ يَا أَيُّهَا الْكَافِرُونَ", "Qul ya ayyuhal-kafirun", "বলুন, হে কাফেরগণ!", "Say, O disbelievers,"),
            AyahItem(109, 2, "لَا أَعْبُدُ مَا تَعْبُدُونَ", "La a'budu ma ta'budun", "তোমরা যার ইবাদত করো, আমি তার ইবাদত করি না।", "I do not worship what you worship."),
            AyahItem(109, 3, "وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "Wa la antum 'abiduna ma a'bud", "এবং আমি যার ইবাদত করি, তোমরা তাঁর ইবাদতকারী নও।", "Nor are you worshippers of what I worship."),
            AyahItem(109, 4, "وَلَا أَنَا عَابِدٌ مَّا عَبَدتُّمْ", "Wa la ana 'abidum-ma 'abadtum", "আর আমি কখনো তাদের ইবাদতকারী হবো না যাদের ইবাদত তোমরা করছো।", "Nor will I be a worshipper of what you worship."),
            AyahItem(109, 5, "وَلَا أَنتُمْ عَابِدُونَ مَا أَعْبُدُ", "Wa la antum 'abiduna ma a'bud", "এবং তোমরাও তাঁর ইবাদতকারী নও যাঁর ইবাদত আমি করি।", "Nor will you be worshippers of what I worship."),
            AyahItem(109, 6, "لَكُمْ دِينُكُمْ وَلِيَ دِينِ", "Lakum dinukum wa liya din", "তোমাদের দ্বীন তোমাদের জন্য, আর আমার দ্বীন আমার জন্য।", "For you is your religion, and for me is my religion.")
        ),
        112 to listOf(
            AyahItem(112, 1, "قُلْ هُوَ اللَّهُ أَحَدٌ", "Qul Huwallahu Ahad", "বলুন, তিনি আল্লাহ, এক ও অদ্বিতীয়।", "Say, He is Allah, the One."),
            AyahItem(112, 2, "اللَّهُ الصَّمَدُ", "Allahus-Samad", "আল্লাহ অমুখাপেক্ষী (সকলে তাঁর মুখাপেক্ষী)।", "Allah, the Eternal Refuge."),
            AyahItem(112, 3, "لَمْ يَلِدْ وَلَمْ يُولَدْ", "Lam yalid wa lam yulad", "তিনি কাউকে জন্ম দেননি এবং তাঁকেও জন্ম দেওয়া হয়নি।", "He neither begets nor is born."),
            AyahItem(112, 4, "وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ", "Wa lam yakun lahu kufuwan ahad", "এবং তাঁর সমতুল্য কেউ নেই।", "Nor is there to Him any equivalent.")
        ),
        113 to listOf(
            AyahItem(113, 1, "قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ", "Qul a'udhu bi-Rabbil-falaq", "বলুন, আমি আশ্রয় প্রার্থনা করছি ভোরের প্রতিপালকের,", "Say, I seek refuge in the Lord of daybreak,"),
            AyahItem(113, 2, "مِن شَرِّ مَا خَلَقَ", "Min sharri ma khalaq", "তিনি যা সৃষ্টি করেছেন তার অনিষ্ট থেকে,", "From the evil of that which He created,"),
            AyahItem(113, 3, "وَمِن شَرِّ غَاسِقٍ إِذَا وَقَبَ", "Wa min sharri ghasiqin idha waqab", "অন্ধকার রাত্রির অনিষ্ট থেকে, যখন তা গভীর হয়,", "And from the evil of darkness when it settles,"),
            AyahItem(113, 4, "وَمِن شَرِّ النَّفَّاثَاتِ فِي الْعُقَدِ", "Wa min sharrin-naffathati fil-'uqad", "গ্রন্থিতে ফুঁৎকারকারিণীদের অনিষ্ট থেকে,", "And from the evil of the blowers in knots,"),
            AyahItem(113, 5, "وَمِن شَرِّ حَاسِدٍ إِذَا حَسَدَ", "Wa min sharri hasidin idha hasad", "এবং হিংসুকের অনিষ্ট থেকে, যখন সে হিংসা করে।", "And from the evil of an envier when he envies.")
        ),
        114 to listOf(
            AyahItem(114, 1, "قُلْ أَعُوذُ بِرَبِّ النَّاسِ", "Qul a'udhu bi-Rabbin-nas", "বলুন, আমি আশ্রয় প্রার্থনা করছি মানুষের প্রতিপালকের,", "Say, I seek refuge in the Lord of mankind,"),
            AyahItem(114, 2, "مَلِكِ النَّاسِ", "Malikin-nas", "মানুষের অধিপতির,", "The Sovereign of mankind,"),
            AyahItem(114, 3, "إِلَٰهِ النَّاسِ", "Ilahin-nas", "মানুষের উপাস্যের,", "The God of mankind,"),
            AyahItem(114, 4, "مِن شَرِّ الْوَسْوَاسِ الْخَنَّاسِ", "Min sharril-waswasil-khannas", "আত্মগোপনকারী কুমন্ত্রণাদাতার অনিষ্ট থেকে,", "From the evil of the retreating whisperer,"),
            AyahItem(114, 5, "الَّذِي يُوَسْوِسُ فِي صُدُورِ النَّاسِ", "Alladhi yuwaswisu fi sudurin-nas", "যে মানুষের অন্তরে কুমন্ত্রণা দেয়,", "Who whispers in the breasts of mankind,"),
            AyahItem(114, 6, "مِنَ الْجِنَّةِ وَالنَّاسِ", "Minal-jinnati wan-nas", "জিন ও মানুষের মধ্য থেকে।", "From among the jinn and mankind.")
        )
    )

    fun getOfflineVersesForSurah(surahNumber: Int): List<AyahItem> =
        offlineSurahVerses[surahNumber].orEmpty()

    fun getAllOfflineVerses(): List<AyahItem> =
        offlineSurahVerses.values.flatten()

    fun getSurah(surahNumber: Int): SurahInfo =
        allSurahs.firstOrNull { it.number == surahNumber } ?: allSurahs.first()

    val allJuz: List<com.example.data.model.JuzInfo> = listOf(
        com.example.data.model.JuzInfo(1, "آلم", "আলিফ-লাম-মীম", "Alif Lam Meem", 1, 1, 2, 141),
        com.example.data.model.JuzInfo(2, "سَيَقُولُ", "সায়াকুলু", "Sayaqool", 2, 142, 2, 252),
        com.example.data.model.JuzInfo(3, "تِلْكَ الرُّسُلُ", "তিলকার রুসুলু", "Tilkal Rusul", 2, 253, 3, 92),
        com.example.data.model.JuzInfo(4, "لَنْ تَنَالُوا", "লান তানালু", "Lan Tana Loo", 3, 93, 4, 23),
        com.example.data.model.JuzInfo(5, "وَالْمُحْصَنَاتُ", "ওয়াল মুহসানাত", "Wal Mohsanat", 4, 24, 4, 147),
        com.example.data.model.JuzInfo(6, "لَا يُحِبُّ اللَّهُ", "লা ইউহিব্বুল্লাহ", "La Yuhibbullah", 4, 148, 5, 81),
        com.example.data.model.JuzInfo(7, "وَإِذَا سَمِعُوا", "ওয়া ইযা সামিউ", "Wa Iza Samiu", 5, 82, 6, 110),
        com.example.data.model.JuzInfo(8, "وَلَوْ أَنَّنَا", "ওয়া লাও আন্নানা", "Wa Lau Annana", 6, 111, 7, 87),
        com.example.data.model.JuzInfo(9, "قَالَ الْمَلَأُ", "কালাল মালাউ", "Qalal Malao", 7, 88, 8, 40),
        com.example.data.model.JuzInfo(10, "وَاعْلَمُوا", "ওয়া’লামু", "Wa A'lamu", 8, 41, 9, 92),
        com.example.data.model.JuzInfo(11, "يَعْتَذِرُونَ", "ইয়া’তাযিরুন", "Yatazeroon", 9, 93, 11, 5),
        com.example.data.model.JuzInfo(12, "وَمَا مِنْ دَابَّةٍ", "ওয়া মা মিন দাব্বাতিন", "Wa Mamin Da'abat", 11, 6, 12, 52),
        com.example.data.model.JuzInfo(13, "وَمَا أُبَرِّئُ", "ওয়া মা উবাররিউ", "Wa Ma Ubarri'u", 12, 53, 14, 52),
        com.example.data.model.JuzInfo(14, "رُبَمَا", "রুবামা", "Rubama", 15, 1, 16, 128),
        com.example.data.model.JuzInfo(15, "سُبْحَانَ الَّذِي", "সুবহানাল্লাযি", "Subhanallazi", 17, 1, 18, 74),
        com.example.data.model.JuzInfo(16, "قَالَ أَلَمْ", "কালা আলাম", "Qal Alam", 18, 75, 20, 135),
        com.example.data.model.JuzInfo(17, "اقْتَرَبَ لِلنَّاسِ", "ইকতারাবা লিন্নাস", "Aqtarabo", 21, 1, 22, 78),
        com.example.data.model.JuzInfo(18, "قَدْ أَفْلَحَ", "কাদ আফলাহা", "Qadd Aflaha", 23, 1, 25, 20),
        com.example.data.model.JuzInfo(19, "وَقَالَ الَّذِينَ", "ওয়া কালাল্লাযিনা", "Wa Qalallazina", 25, 21, 27, 55),
        com.example.data.model.JuzInfo(20, "أَمَّنْ خَلَقَ", "আম্মান খালাকা", "A'man Khalaq", 27, 56, 29, 45),
        com.example.data.model.JuzInfo(21, "اتْلُ مَا أُوحِيَ", "উতলু মা উহিয়া", "Utlu Ma Oohi", 29, 46, 33, 30),
        com.example.data.model.JuzInfo(22, "وَمَنْ يَقْنُتْ", "ওয়া মাইঁ ইয়াকনুত", "Wa Manyaqnut", 33, 31, 36, 27),
        com.example.data.model.JuzInfo(23, "وَمَا لِيَ", "ওয়া মা লিয়া", "Wa Mali", 36, 28, 39, 31),
        com.example.data.model.JuzInfo(24, "فَمَنْ أَظْلَمُ", "ফামান আজলামু", "Faman Azlam", 39, 32, 41, 46),
        com.example.data.model.JuzInfo(25, "إِلَيْهِ يُرَدُّ", "ইলাইহি ইউরাদ্দু", "Elahe Yuruddo", 41, 47, 45, 37),
        com.example.data.model.JuzInfo(26, "حم", "হা-মীম", "Ha'a Meem", 46, 1, 51, 30),
        com.example.data.model.JuzInfo(27, "قَالَ فَمَا خَطْبُكُمْ", "কালা ফামা খাতবুকুম", "Qala Fama Khatbukum", 51, 31, 57, 29),
        com.example.data.model.JuzInfo(28, "قَدْ سَمِعَ اللَّهُ", "কাদ সামিআল্লাহু", "Qadd Sami Allah", 58, 1, 66, 12),
        com.example.data.model.JuzInfo(29, "تَبَارَكَ الَّذِي", "তাবারাকাল্লাযি", "Tabarakallazi", 67, 1, 77, 50),
        com.example.data.model.JuzInfo(30, "عَمَّ يَتَسَاءَلُونَ", "আম্মা ইয়াতাসাআলুন", "Amma Yatasa'aloon", 78, 1, 114, 6)
    )

    private val offlineTafsirNotesBn: Map<String, String> = mapOf(
        "1:1" to "প্রত্যেক ভালো ও গুরুত্বপূর্ণ কাজ আল্লাহর নামে শুরু করা সুন্নাহ ও বরকতের মাধ্যম। 'রাহমান' অর্থ যিনি দুনিয়ায় সকল সৃষ্টির প্রতি দয়াশীল, আর 'রাহীম' অর্থ যিনি আখিরাতে বিশেষভাবে মুমিনদের প্রতি করুণাময়। (তাফসীর ইবনে কাসীর)",
        "1:2" to "সকল প্রশংসা ও কৃতজ্ঞতা একমাত্র আল্লাহর; তিনি সব সৃষ্টির স্রষ্টা, প্রতিপালক ও নিয়ন্ত্রক। 'আল-আলামীন' দ্বারা মানব, জিন, ফেরেশতা ও সমগ্র সৃষ্টিজগৎ বোঝায়।",
        "1:5" to "তাওহীদের মূল সারকথা: আমরা কেবল আল্লাহরই ইবাদত করি (শিরক থেকে মুক্ত থেকে) এবং কেবল তাঁরই সাহায্য কামনা করি।",
        "1:6" to "সিরাতুল মুস্তাকীম হলো কুরআন ও সুন্নাহর সরল-সঠিক পথ—নবীগণ, সিদ্দীক, শহীদ ও সৎকর্মশীলদের পথ।",
        "2:183" to "রোজা কেবল ক্ষুধা-তৃষ্ণা ত্যাগের নাম নয়; এর মূল উদ্দেশ্য অন্তরে আল্লাহর ভয় ও তাকওয়া (সৎকর্মশীলতা) সৃষ্টি করা। (তাফসীর ইবনে কাসীর)",
        "2:185" to "রমজান মাসের শ্রেষ্ঠত্বের প্রধান কারণ হলো এ মাসেই আল-কুরআন অবতীর্ণ হয়েছে। অসুস্থ ও মুসাফিরদের জন্য রোজা কাজা করার সুযোগ ইসলামি শরিয়তের সহজ বিধানের প্রমাণ।",
        "2:186" to "বান্দা যখন একনিষ্ঠভাবে আল্লাহর কাছে দোয়া করে, আল্লাহ সরাসরি তা শোনেন ও কবুল করেন—কোনো মাধ্যম ছাড়াই।",
        "2:255" to "আয়াতুল কুরসি কুরআনের সর্বশ্রেষ্ঠ আয়াত (সহীহ মুসলিম ৮১০)। এতে আল্লাহর একত্ববাদ, চিরঞ্জীব সত্তা, সর্বময় ক্ষমতা ও অসীম জ্ঞানের ঘোষণা রয়েছে। প্রতি ফরজ নামাজের পর ও ঘুমানোর আগে পাঠ করা অত্যন্ত ফজিলতপূর্ণ।",
        "97:1" to "রমজানের শেষ দশকের বিজোড় রাত্রিগুলোর একটি মহিমান্বিত লাইলাতুল কদর, যাতে হাজার মাসের (৮৩ বছর ৪ মাসের) ইবাদতের চেয়েও অধিক সওয়াব রয়েছে।",
        "103:1" to "ইমাম শাফেয়ী (রহ.) বলেন: মানুষ যদি কেবল এই একটি সূরা নিয়ে গভীরভাবে চিন্তা করত, তবে তাই তাদের হেদায়েতের জন্য যথেষ্ট হতো। সফলতার চারটি শর্ত: ঈমান, নেক আমল, হকের দাওয়াত ও সবর।",
        "112:1" to "সূরা ইখলাস কুরআনের এক-তৃতীয়াংশের সমতুল্য (সহীহ বুখারী ৫০১৫)। এটি আল্লাহর একত্ববাদ ও সব ধরনের শরিক থেকে পবিত্রতার ঘোষণাপত্র।"
    )

    private val offlineTafsirNotesEn: Map<String, String> = mapOf(
        "1:1" to "Beginning every good deed with Bismillah brings blessing. Ar-Rahman conveys Allah's universal mercy to all creation, while Ar-Rahim signifies His special mercy for the believers in the Hereafter. (Tafsir Ibn Kathir)",
        "1:5" to "The essence of Tawhid: worship is directed exclusively to Allah, and ultimate reliance and help are sought only from Him.",
        "2:183" to "The primary goal of fasting is cultivating Taqwa (God-consciousness, self-restraint, and righteousness).",
        "2:255" to "Ayatul Kursi is the greatest verse of the Quran (Sahih Muslim 810), affirming Allah's absolute oneness, eternal life, sovereignty, and all-encompassing knowledge.",
        "97:1" to "Laylatul Qadr in the last ten nights of Ramadan carries worship reward better than a thousand months.",
        "103:1" to "Four pillars of salvation from loss: sincere faith (Iman), righteous deeds, advising one another to truth, and mutual perseverance (Sabr).",
        "112:1" to "Surah Al-Ikhlas equals one-third of the Quran in reward (Sahih al-Bukhari 5015), declaring Allah's absolute Oneness."
    )

    fun getOfflineTafsir(surahNumber: Int, ayahNumber: Int, isEnglish: Boolean): String? {
        val key = "$surahNumber:$ayahNumber"
        return if (isEnglish) offlineTafsirNotesEn[key] ?: offlineTafsirNotesBn[key]
        else offlineTafsirNotesBn[key] ?: offlineTafsirNotesEn[key]
    }
}
