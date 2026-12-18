package com.example.data.verified

import com.example.data.model.DuaCategory
import com.example.data.model.DuaItem
import com.example.data.model.TasbihPreset

object DuaCatalog {
    val allDuas: List<DuaItem> = listOf(
        // 1. SALAH (সালাত ও নামাজের দোয়া)
        DuaItem(
            id = "dua_salah_sana",
            category = DuaCategory.SALAH,
            titleBn = "নামাজের শুরুতে সানা",
            titleEn = "Opening Supplication (Sana) in Salah",
            titleAr = "دعاء الاستفتاح (سبحانك اللهم)",
            arabic = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَىٰ جَدُّكَ، وَلَا إِلَٰهَ غَيْرُكَ",
            transliteration = "SubhanakAllahumma wa bihamdika, wa tabarakasmuka, wa ta'ala jadduka, wa la ilaha ghayruk.",
            transliterationBn = "সুবহানাকা আল্লাহুম্মা ওয়া বিহামদিকা, ওয়া তাবারাকাসমুকা, ওয়া তাআলা জাদ্দুকা, ওয়া লা ইলাহা গাইরুক।",
            translationBn = "হে আল্লাহ! আমি আপনার প্রশংসাসহ পবিত্রতা ঘোষণা করছি। আপনার নাম বরকতময়, আপনার মহিমা অতি উচ্চ এবং আপনি ব্যতীত কোনো সত্য উপাস্য নেই।",
            translationEn = "Glory be to You, O Allah, and praise be to You. Blessed is Your name, exalted is Your majesty, and there is no deity worthy of worship except You.",
            reference = "Sunan Abi Dawud 776, Tirmidhi 243 (Sahih)"
        ),
        DuaItem(
            id = "dua_salah_ruku_sujud",
            category = DuaCategory.SALAH,
            titleBn = "রুকু ও সিজদার তাসবিহ ও দোয়া",
            titleEn = "Tasbih & Dua in Ruku and Sujud",
            titleAr = "تسبيح الركوع والسجود",
            arabic = "سُبْحَانَكَ اللَّهُمَّ رَبَّنَا وَبِحَمْدِكَ اللَّهُمَّ اغْفِرْ لِي",
            transliteration = "SubhanakAllahumma Rabbana wa bihamdikAllahummaghfir li.",
            transliterationBn = "সুবহানাকা আল্লাহুম্মা রাব্বানা ওয়া বিহামদিকা, আল্লাহুম্মাগফির লি।",
            translationBn = "হে আল্লাহ, আমাদের প্রতিপালক! আপনার প্রশংসাসহ আপনার পবিত্রতা ঘোষণা করছি। হে আল্লাহ, আমাকে ক্ষমা করুন।",
            translationEn = "Glory be to You, O Allah our Lord, and praise be to You. O Allah, forgive me.",
            reference = "Sahih al-Bukhari 794, Sahih Muslim 484"
        ),
        DuaItem(
            id = "dua_salah_between_sujud",
            category = DuaCategory.SALAH,
            titleBn = "দুই সিজদার মাঝখানে বসার দোয়া",
            titleEn = "Dua Between the Two Prostrations",
            titleAr = "الدعاء بين السجدتين",
            arabic = "رَبِّ اغْفِرْ لِي، رَبِّ اغْفِرْ لِي",
            transliteration = "Rabbighfir li, Rabbighfir li.",
            transliterationBn = "রাব্বিগফির লি, রাব্বিগফির লি।",
            translationBn = "হে আমার প্রতিপালক! আমাকে ক্ষমা করুন, আমাকে ক্ষমা করুন।",
            translationEn = "My Lord, forgive me! My Lord, forgive me!",
            reference = "Sunan Abi Dawud 874, Ibn Majah 897 (Sahih)"
        ),
        DuaItem(
            id = "dua_salah_masurah",
            category = DuaCategory.SALAH,
            titleBn = "দোয়ায়ে মাসূরা (সালামের পূর্বে)",
            titleEn = "Dua before Ending Salah (Abu Bakr's Dua)",
            titleAr = "الدعاء قبل السلام",
            arabic = "اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي ظُلْمًا كَثِيرًا، وَلَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ، فَاغْفِرْ لِي مَغْفِرَةً مِّنْ عِنْدِكَ وَارْحَمْنِي إِنَّكَ أَنْتَ الْغَفُورُ الرَّحِيمُ",
            transliteration = "Allahumma inni zalamtu nafsi zulman kathiran, wa la yaghfirudh-dhunuba illa Anta, faghfir li maghfiratan min 'indika warhamni innaka Antal-Ghafurur-Rahim.",
            transliterationBn = "আল্লাহুম্মা ইন্নি জালামতু নাফসি জুলমান কাসিরা, ওয়া লা ইয়াগফিরুয যুনুবা ইল্লা আনতা, ফাগফির লি মাগফিরাতাম মিন ইনদিকা ওয়ারহামনি ইন্নাকা আনতাল গাফুরুর রাহীম।",
            translationBn = "হে আল্লাহ! আমি নিজের ওপর অনেক জুলুম করেছি, আর আপনি ছাড়া গুনাহ ক্ষমা করার কেউ নেই। সুতরাং আপনার পক্ষ থেকে আমাকে বিশেষ ক্ষমা করুন এবং আমার ওপর দয়া করুন। নিশ্চয়ই আপনি অতি ক্ষমাশীল, পরম দয়ালু।",
            translationEn = "O Allah, I have wronged myself greatly and none forgives sins except You; so grant me forgiveness from Yourself and have mercy on me. Indeed, You are the Oft-Forgiving, the Most Merciful.",
            reference = "Sahih al-Bukhari 834, Sahih Muslim 2705"
        ),
        DuaItem(
            id = "dua_salah_after_salam",
            category = DuaCategory.SALAH,
            titleBn = "ফরজ নামাজের সালামের পরের দোয়া",
            titleEn = "Dua Immediately After Ending Salah",
            titleAr = "الذكر بعد السلام",
            arabic = "أَسْتَغْفِرُ اللَّهَ (ثَلَاثًا) اللَّهُمَّ أَنْتَ السَّلَامُ وَمِنْكَ السَّلَامُ تَبَارَكْتَ يَا ذَا الْجَلَالِ وَالْإِكْرَامِ",
            transliteration = "Astaghfirullah (3x). Allahumma Antas-Salamu wa minkas-salam, tabarakta ya Dhal-Jalali wal-Ikram.",
            transliterationBn = "আস্তাগফিরুল্লাহ (৩ বার)। আল্লাহুম্মা আনতাস সালামু ওয়া মিনকাস সালাম, তাবারাকতা ইয়া যাল জালালি ওয়াল ইকরাম।",
            translationBn = "আমি আল্লাহর কাছে ক্ষমা চাই (৩ বার)। হে আল্লাহ! আপনি শান্তিময় এবং আপনার থেকেই শান্তি আসে। হে মহিমাময় ও সম্মানিত, আপনি বরকতময়।",
            translationEn = "I seek forgiveness from Allah (3x). O Allah, You are Peace and from You comes peace; blessed are You, O Possessor of Majesty and Honor.",
            reference = "Sahih Muslim 591"
        ),

        // 2. DAILY (দৈনন্দিন জীবনের দোয়া)
        DuaItem(
            id = "dua_daily_exit_home",
            category = DuaCategory.DAILY,
            titleBn = "ঘর থেকে বের হওয়ার দোয়া",
            titleEn = "Dua When Leaving Home",
            titleAr = "دعاء الخروج من المنزل",
            arabic = "بِسْمِ اللَّهِ تَوَكَّلْتُ عَلَى اللَّهِ، وَلَا حَوْلَ وَلَا قُوَّةَ إِلَّا بِاللَّهِ",
            transliteration = "Bismillahi tawakkaltu 'alAllahi, wa la hawla wa la quwwata illa billah.",
            transliterationBn = "বিসমিল্লাহি তাওয়াক্কালতু আলাল্লাহ, ওয়া লা হাওলা ওয়া লা কুওয়াতা ইল্লা বিল্লাহ।",
            translationBn = "আল্লাহর নামে বের হচ্ছি, আমি আল্লাহর ওপর ভরসা করলাম। আল্লাহর সাহায্য ছাড়া গুনাহ থেকে ফেরার ও নেক কাজের কোনো ক্ষমতা নেই।",
            translationEn = "In the name of Allah, I place my trust in Allah; there is no might nor power except through Allah.",
            reference = "Sunan Abi Dawud 5095, Tirmidhi 3426 (Sahih)"
        ),
        DuaItem(
            id = "dua_daily_enter_mosque",
            category = DuaCategory.DAILY,
            titleBn = "মসজিদে প্রবেশ ও বের হওয়ার দোয়া",
            titleEn = "Dua Entering & Leaving the Mosque",
            titleAr = "دعاء دخول المسجد والخروج منه",
            arabic = "اللَّهُمَّ افْتَحْ لِي أَبْوَابَ رَحْمَتِكَ ۝ اللَّهُمَّ إِنِّي أَسْأَلُكَ مِنْ فَضْلِكَ",
            transliteration = "Allahummaftah li abwaba rahmatik (Entering) / Allahumma inni as'aluka min fadlik (Leaving).",
            transliterationBn = "আল্লাহুম্মাফতাহ লি আবওয়াবা রাহমাতিক (প্রবেশ) / আল্লাহুম্মা ইন্নি আসআলুকা মিন ফাদলিক (বের হওয়া)।",
            translationBn = "প্রবেশ: হে আল্লাহ, আমার জন্য আপনার রহমতের দরজাগুলো খুলে দিন। বের হওয়া: হে আল্লাহ, আমি আপনার অনুগ্রহ প্রার্থনা করছি।",
            translationEn = "Entering: O Allah, open for me the gates of Your mercy. Leaving: O Allah, I ask You from Your bounty.",
            reference = "Sahih Muslim 713"
        ),
        DuaItem(
            id = "dua_daily_toilet",
            category = DuaCategory.DAILY,
            titleBn = "টয়লেটে প্রবেশ ও বের হওয়ার দোয়া",
            titleEn = "Dua Entering & Leaving the Restroom",
            titleAr = "دعاء دخول الخلاء والخروج منه",
            arabic = "اللَّهُمَّ إِنِّي أَعُوذُ بِكَ مِنَ الْخُبُثِ وَالْخَبَائِثِ ۝ غُفْرَانَكَ",
            transliteration = "Allahumma inni a'udhu bika minal-khubuthi wal-khaba'ith (Entering) / Ghufranak (Leaving).",
            transliterationBn = "আল্লাহুম্মা ইন্নি আউযু বিকা মিনাল খুবুসি ওয়াল খাবাইস (প্রবেশ) / গুফরানাকা (বের হওয়া)।",
            translationBn = "প্রবেশ: হে আল্লাহ! আমি দুষ্ট পুরুষ ও নারী জিনদের অনিষ্ট থেকে আপনার আশ্রয় চাই। বের হওয়া: হে আল্লাহ, আপনার ক্ষমা চাই।",
            translationEn = "Entering: O Allah, I seek refuge in You from male and female evil spirits. Leaving: I ask Your forgiveness.",
            reference = "Sahih al-Bukhari 142, Sunan Abi Dawud 30 (Sahih)"
        ),
        DuaItem(
            id = "dua_forgiveness_rabbighfir",
            category = DuaCategory.DAILY,
            titleBn = "ক্ষমা ও তাওবার দোয়া",
            titleEn = "Dua for Forgiveness and Repentance",
            titleAr = "رَبِّ اغْفِرْ لِي وَتُبْ عَلَيَّ",
            arabic = "رَبِّ اغْفِرْ لِي وَتُبْ عَلَيَّ إِنَّكَ أَنْتَ التَّوَّابُ الرَّحِيمُ",
            transliteration = "Rabbighfir li wa tub 'alayya innaka Antat-Tawwabur-Rahim.",
            transliterationBn = "রাব্বিগফির লি ওয়া তুব আলাইয়্যা, ইন্নাকা আনতাত তাওয়াবুর রাহীম।",
            translationBn = "হে আমার রব! আমাকে ক্ষমা করুন এবং আমার তাওবা কবুল করুন। নিশ্চয়ই আপনি তাওবা কবুলকারী, পরম দয়ালু।",
            translationEn = "My Lord, forgive me and accept my repentance, for You are the Accepter of Repentance, the Most Merciful.",
            reference = "Sunan Abi Dawud 1516, Tirmidhi 3434 (Sahih)"
        ),
        DuaItem(
            id = "dua_parents",
            category = DuaCategory.DAILY,
            titleBn = "পিতা-মাতার জন্য কুরআনি দোয়া",
            titleEn = "Quranic Dua for Parents",
            titleAr = "دعاء للوالدين",
            arabic = "رَّبِّ ارْحَمْهُمَا كَمَا رَبَّيَانِي صَغِيرًا",
            transliteration = "Rabbir-hamhuma kama rabbayani saghira.",
            transliterationBn = "রাব্বির হামহুমা কামা রাব্বায়ানি সাগীরা।",
            translationBn = "হে আমার প্রতিপালক! তাঁদের উভয়ের প্রতি দয়া করুন, যেমন তাঁরা আমাকে শৈশবে লালন-পালন করেছেন।",
            translationEn = "My Lord, have mercy upon them as they brought me up when I was small.",
            reference = "Quran 17:24"
        ),

        // 3. MORNING & EVENING (সকাল-সন্ধ্যার যিকির)
        DuaItem(
            id = "dua_sayyidul_istighfar",
            category = DuaCategory.MORNING_EVENING,
            titleBn = "সাইয়্যিদুল ইস্তিগফার (শ্রেষ্ঠ ক্ষমা প্রার্থনা)",
            titleEn = "Sayyidul Istighfar (Master Supplication for Forgiveness)",
            titleAr = "سيد الاستغفار",
            arabic = "اللَّهُمَّ أَنْتَ رَبِّي لَا إِلَٰهَ إِلَّا أَنْتَ، خَلَقْتَنِي وَأَنَا عَبْدُكَ، وَأَنَا عَلَىٰ عَهْدِكَ وَوَعْدِكَ مَا اسْتَطَعْتُ، أَعُوذُ بِكَ مِنْ شَرِّ مَا صَنَعْتُ، أَبُوءُ لَكَ بِنِعْمَتِكَ عَلَيَّ، وَأَبُوءُ بِذَنْبِي فَاغْفِرْ لِي فَإِنَّهُ لَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ",
            transliteration = "Allahumma Anta Rabbi la ilaha illa Anta, khalaqtani wa ana 'abduka, wa ana 'ala 'ahdika wa wa'dika mastata'tu, a'udhu bika min sharri ma sana'tu, abu'u laka bini'matika 'alayya, wa abu'u bidhanbi faghfir li fa-innahu la yaghfirudh-dhunuba illa Anta.",
            transliterationBn = "আল্লাহুম্মা আনতা রাব্বি লা ইলাহা ইল্লা আনতা, খালাকতানি ওয়া আনা আবদুকা, ওয়া আনা আলা আহদিকা ওয়া ওয়া’দিকা মাসতাতা’তু, আউযু বিকা মিন শাররি মা সানা’তু, আবুউ লাকা বিনি’মাতিকা আলাইয়্যা, ওয়া আবুউ বিযানবি ফাগফির লি ফা-ইন্নাহু লা ইয়াগফিরুয যুনুবা ইল্লা আনতা।",
            translationBn = "হে আল্লাহ! আপনি আমার রব, আপনি ছাড়া কোনো সত্য উপাস্য নেই। আপনি আমাকে সৃষ্টি করেছেন এবং আমি আপনার বান্দা। আমি সাধ্যমতো আপনার অঙ্গীকার ও প্রতিশ্রুতির ওপর আছি। আমি আমার কৃতকর্মের অনিষ্ট থেকে আপনার আশ্রয় চাই। আমার ওপর আপনার অনুগ্রহ স্বীকার করছি এবং আমার গুনাহও স্বীকার করছি। অতএব আমাকে ক্ষমা করুন, কারণ আপনি ছাড়া গুনাহ ক্ষমা করার কেউ নেই।",
            translationEn = "O Allah, You are my Lord, none has the right to be worshipped except You. You created me and I am Your servant, and I abide to Your covenant and promise as best I can. I seek refuge in You from the evil of what I have done. I acknowledge Your favor upon me and I acknowledge my sin, so forgive me, for verily none can forgive sins except You.",
            reference = "Sahih al-Bukhari 6306"
        ),
        DuaItem(
            id = "dua_morning_protection",
            category = DuaCategory.MORNING_EVENING,
            titleBn = "সকাল-সন্ধ্যার নিরাপত্তা দোয়া (৩ বার)",
            titleEn = "Morning & Evening Protection Dhikr",
            titleAr = "دعاء الحفظ في الصباح والمساء",
            arabic = "بِسْمِ اللَّهِ الَّذِي لَا يَضُرُّ مَعَ اسْمِهِ شَيْءٌ فِي الْأَرْضِ وَلَا فِي السَّمَاءِ وَهُوَ السَّمِيعُ الْعَلِيمُ",
            transliteration = "Bismillahil-ladhi la yadurru ma'as-mihi shay'un fil-ardi wa la fis-sama'i wa Huwas-Sami'ul-'Alim.",
            transliterationBn = "বিসমিল্লাহিল্লাযি লা ইয়াদুররু মাআসমিহি শাইউন ফিল আরদি ওয়া লা ফিস সামা-ই ওয়া হুওয়াস সামীউল আলীম।",
            translationBn = "আল্লাহর নামে শুরু করছি, যাঁর নামের বরকতে আসমান ও জমিনের কোনো কিছুই ক্ষতি করতে পারে না। তিনি সর্বশ্রোতা, সর্বজ্ঞ।",
            translationEn = "In the name of Allah with whose name nothing is harmed on earth nor in the heavens, and He is the All-Hearing, the All-Knowing.",
            reference = "Sunan Abi Dawud 5088, Tirmidhi 3388 (Sahih)",
            repeatCount = 3
        ),
        DuaItem(
            id = "dua_evening_praise",
            category = DuaCategory.MORNING_EVENING,
            titleBn = "সন্ধ্যার প্রশংসা ও তাওহীদের যিকির",
            titleEn = "Evening Remembrance of Sovereignty",
            titleAr = "أذكار المساء",
            arabic = "أَمْسَيْنَا وَأَمْسَى الْمُلْكُ لِلَّهِ، وَالْحَمْدُ لِلَّهِ، لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، لَهُ الْمُلْكُ وَلَهُ الْحَمْدُ وَهُوَ عَلَىٰ كُلِّ شَيْءٍ قَدِيرٌ",
            transliteration = "Amsayna wa amsal-mulku lillahi, wal-hamdu lillahi, la ilaha illAllahu wahdahu la sharika lahu, lahul-mulku wa lahul-hamdu wa Huwa 'ala kulli shay'in Qadir.",
            transliterationBn = "আমসাইনা ওয়া আমসাল মুলকু লিল্লাহি, ওয়াল হামদু লিল্লাহি, লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারীকা লাহু, লাহুল মুলকু ওয়া লাহুল হামদু ওয়া হুওয়া আলা কুল্লি শাইয়িন কাদীর।",
            translationBn = "আমরা সন্ধ্যায় উপনীত হয়েছি এবং সমস্ত রাজত্ব আল্লাহর জন্যই সন্ধ্যায় উপনীত হয়েছে। সকল প্রশংসা আল্লাহর। এক আল্লাহ ছাড়া কোনো উপাস্য নেই, তাঁর কোনো শরিক নেই। রাজত্ব ও প্রশংসা তাঁরই এবং তিনি সর্ববিষয়ে ক্ষমতাবান।",
            translationEn = "We have reached the evening and at this very time all sovereignty belongs to Allah. All praise is for Allah. None has the right to be worshipped except Allah alone without partner; to Him belongs all sovereignty and praise, and He is over all things omnipotent.",
            reference = "Sahih Muslim 2723"
        ),
        DuaItem(
            id = "dua_evening_hasbi",
            category = DuaCategory.MORNING_EVENING,
            titleBn = "দুশ্চিন্তা ও ভরসার দোয়া (৭ বার)",
            titleEn = "Sufficiency in Allah (HasbiyAllahu)",
            titleAr = "حسبي الله لا إله إلا هو",
            arabic = "حَسْبِيَ اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ عَلَيْهِ تَوَكَّلْتُ وَهُوَ رَبُّ الْعَرْشِ الْعَظِيمِ",
            transliteration = "HasbiyAllahu la ilaha illa Huwa, 'alayhi tawakkaltu wa Huwa Rabbul-'Arshil-'Azim.",
            transliterationBn = "হাসবিয়াল্লাহু লা ইলাহা ইল্লা হুওয়া, আলাইহি তাওয়াক্কালতু ওয়া হুওয়া রাব্বুল আরশিল আজীম।",
            translationBn = "আমার জন্য আল্লাহই যথেষ্ট; তিনি ব্যতীত কোনো সত্য উপাস্য নেই। আমি তাঁরই ওপর ভরসা করি এবং তিনি মহান আরশের অধিপতি।",
            translationEn = "Allah is sufficient for me; there is no deity except Him. On Him I have relied, and He is the Lord of the Great Throne.",
            reference = "Quran 9:129; Sunan Abi Dawud 5081",
            repeatCount = 7
        ),

        // 4. SLEEP (ঘুম ও ঘুম থেকে ওঠার দোয়া)
        DuaItem(
            id = "dua_sleep_before",
            category = DuaCategory.SLEEP,
            titleBn = "ঘুমানোর আগের দোয়া",
            titleEn = "Dua Before Going to Sleep",
            titleAr = "دعاء النوم",
            arabic = "بِاسْمِكَ اللَّهُمَّ أَمُوتُ وَأَحْيَا",
            transliteration = "BismikAllahumma amutu wa ahya.",
            transliterationBn = "বিসমিকা আল্লাহুম্মা আমুতু ওয়া আহইয়া।",
            translationBn = "হে আল্লাহ! আপনার নামেই আমি মৃত্যুবরণ করি (ঘুমাই) এবং আপনার নামেই জীবিত হই (জাগ্রত হই)।",
            translationEn = "In Your name, O Allah, I die and I live.",
            reference = "Sahih al-Bukhari 6324"
        ),
        DuaItem(
            id = "dua_sleep_wake_up",
            category = DuaCategory.SLEEP,
            titleBn = "ঘুম থেকে ওঠার দোয়া",
            titleEn = "Dua Upon Waking Up",
            titleAr = "دعاء الاستيقاظ من النوم",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَحْيَانَا بَعْدَ مَا أَمَاتَنَا وَإِلَيْهِ النُّشُورُ",
            transliteration = "Alhamdulillahil-ladhi ahyana ba'da ma amatana wa ilayhin-nushur.",
            transliterationBn = "আলহামদুলিল্লাহিল্লাযি আহইয়ানা বা’দা মা আমাতানা ওয়া ইলাইহিন নুশূর।",
            translationBn = "সকল প্রশংসা সেই আল্লাহর জন্য, যিনি আমাদের মৃত্যুর (ঘুমের) পর পুনরায় জীবিত করলেন এবং তাঁরই কাছে আমাদের প্রত্যাবর্তন।",
            translationEn = "All praise is for Allah who gave us life after having taken it from us, and unto Him is the resurrection.",
            reference = "Sahih al-Bukhari 6312"
        ),

        // 5. FOOD & DRINK (খাবার ও পানীয়ের দোয়া)
        DuaItem(
            id = "dua_food_start",
            category = DuaCategory.FOOD,
            titleBn = "খাওয়া ও পান করার শুরুর দোয়া",
            titleEn = "Dua Before Eating or Drinking",
            titleAr = "الدعاء قبل الطعام",
            arabic = "بِسْمِ اللَّهِ ۝ (ভুলে গেলে) بِسْمِ اللَّهِ أَوَّلَهُ وَآخِرَهُ",
            transliteration = "Bismillah. (If forgotten: Bismillahi awwalahu wa akhirahu.)",
            transliterationBn = "বিসমিল্লাহ। (ভুলে গেলে: বিসমিল্লাহি আওয়ালাহু ওয়া আখিরাহু।)",
            translationBn = "আল্লাহর নামে (শুরু করছি)। শুরুতে বলতে ভুলে গেলে মাঝখানে স্মরণ হলে বলবে: শুরু ও শেষ আল্লাহর নামে।",
            translationEn = "In the name of Allah. (If forgotten at start: In the name of Allah at its beginning and its end.)",
            reference = "Sunan Abi Dawud 3767, Tirmidhi 1858 (Sahih)"
        ),
        DuaItem(
            id = "dua_food_end",
            category = DuaCategory.FOOD,
            titleBn = "খাওয়া ও পান করা শেষ করার দোয়া",
            titleEn = "Dua After Finishing a Meal",
            titleAr = "الدعاء بعد الفراغ من الطعام",
            arabic = "الْحَمْدُ لِلَّهِ الَّذِي أَطْعَمَنِي هَٰذَا وَرَزَقَنِيهِ مِنْ غَيْرِ حَوْلٍ مِّنِّي وَلَا قُوَّةٍ",
            transliteration = "Alhamdulillahil-ladhi at'amani hadha wa razaqanihi min ghayri hawlin minni wa la quwwah.",
            transliterationBn = "আলহামদুলিল্লাহিল্লাযি আতআমানি হাযা ওয়া রাযাকানিহি মিন গাইরি হাওলিম মিন্নি ওয়া লা কুওয়াহ।",
            translationBn = "সকল প্রশংসা আল্লাহর জন্য, যিনি আমাকে এই খাবার খাওয়ালেন এবং আমার কোনো শক্তি ও সামর্থ্য ছাড়াই আমাকে এ রিজিক দান করলেন।",
            translationEn = "All praise is for Allah who fed me this and provided it for me without any might or power from myself.",
            reference = "Sunan Abi Dawud 4023, Tirmidhi 3458 (Hasan)"
        ),

        // 6. TRAVEL (সফরের দোয়া)
        DuaItem(
            id = "dua_travel_start",
            category = DuaCategory.TRAVEL,
            titleBn = "যানবাহনে আরোহণ ও সফরের দোয়া",
            titleEn = "Dua for Travelling & Boarding a Vehicle",
            titleAr = "دعاء السفر والركوب",
            arabic = "سُبْحَانَ الَّذِي سَخَّرَ لَنَا هَٰذَا وَمَا كُنَّا لَهُ مُقْرِنِينَ وَإِنَّا إِلَىٰ رَبِّنَا لَمُنقَلِبُونَ",
            transliteration = "Subhanalladhi sakhkhara lana hadha wa ma kunna lahu muqrinin, wa inna ila Rabbina lamunqalibun.",
            transliterationBn = "সুবহানাল্লাযি সাখখারা লানা হাযা ওয়া মা কুন্না লাহু মুকরিনীন, ওয়া ইন্না ইলা রাব্বিনা লামুনকালিবূন।",
            translationBn = "পবিত্রতা সেই সত্তার, যিনি আমাদের জন্য এ বাহনকে বশীভূত করে দিয়েছেন, নতুবা আমরা একে বশ করতে পারতাম না। আর আমরা আমাদের রবের কাছেই ফিরে যাব।",
            translationEn = "Glory be to Him who has subjected this to us, and we could never have it by our efforts; and verily to our Lord we are returning.",
            reference = "Quran 43:13-14; Sahih Muslim 1342"
        ),
        DuaItem(
            id = "dua_travel_return",
            category = DuaCategory.TRAVEL,
            titleBn = "সফর থেকে ফিরে আসার দোয়া",
            titleEn = "Dua When Returning from Travel",
            titleAr = "دعاء الرجوع من السفر",
            arabic = "آيِبُونَ تَائِبُونَ عَابِدُونَ لِرَبِّنَا حَامِدُونَ",
            transliteration = "Ayibuna ta'ibuna 'abiduna li-Rabbina hamidun.",
            transliterationBn = "আয়িবূনা তা-ইবূনা আবিদুনা লিরাব্বিনা হামিদূন।",
            translationBn = "আমরা প্রত্যাবর্তনকারী, তাওবাকারী, ইবাদতকারী এবং আমাদের রবের প্রশংসাকারী।",
            translationEn = "Returning, repenting, worshipping, and praising our Lord.",
            reference = "Sahih al-Bukhari 1797, Sahih Muslim 1342"
        ),

        // 7. ILLNESS & DISTRESS (অসুস্থতা ও বিপদের দোয়া)
        DuaItem(
            id = "dua_illness_visit",
            category = DuaCategory.ILLNESS,
            titleBn = "রোগী দেখতে গিয়ে পড়ার দোয়া",
            titleEn = "Dua When Visiting a Sick Person",
            titleAr = "الدعاء للمريض",
            arabic = "لَا بَأْسَ طَهُورٌ إِنْ شَاءَ اللَّهُ",
            transliteration = "La ba'sa tahurun in sha' Allah.",
            transliterationBn = "লা বা'সা তাহুরুন ইনশাআল্লাহ।",
            translationBn = "কোনো ভয় নেই, ইনশাআল্লাহ এই অসুস্থতা গুনাহ থেকে পবিত্রকারী হবে।",
            translationEn = "No harm; it will be a purification (from sins), if Allah wills.",
            reference = "Sahih al-Bukhari 3616"
        ),
        DuaItem(
            id = "dua_illness_pain",
            category = DuaCategory.ILLNESS,
            titleBn = "শরীরের ব্যথা উপশমের দোয়া",
            titleEn = "Dua for Pain in the Body",
            titleAr = "دعاء عند الشعور بالألم",
            arabic = "بِسْمِ اللَّهِ (৩ বার) ۝ أَعُوذُ بِاللَّهِ وَقُدْرَتِهِ مِنْ شَرِّ مَا أَجِدُ وَأُحَاذِرُ (৭ বার)",
            transliteration = "Bismillah (3x). A'udhu billahi wa qudratihi min sharri ma ajidu wa uhadhir (7x).",
            transliterationBn = "বিসমিল্লাহ (৩ বার)। আউযু বিল্লাহি ওয়া কুদরাতিহি মিন শাররি মা আজিদু ওয়া উহাযির (৭ বার ব্যথার স্থানে হাত রেখে)।",
            translationBn = "আল্লাহর নামে (৩ বার)। আমি যে ব্যথা অনুভব করছি ও যে ক্ষতির আশঙ্কা করছি, তা থেকে আল্লাহ ও তাঁর ক্ষমতার আশ্রয় চাই (৭ বার)।",
            translationEn = "In the name of Allah (3x). I seek refuge in Allah and His power from the evil of what I find and fear (7x).",
            reference = "Sahih Muslim 2202",
            repeatCount = 7
        ),
        DuaItem(
            id = "dua_distress_calamity",
            category = DuaCategory.ILLNESS,
            titleBn = "বিপদ-মুসিবত ও দুশ্চিন্তা মুক্তির দোয়া",
            titleEn = "Dua During Calamity & Anxiety",
            titleAr = "دعاء المصيبة والهم",
            arabic = "إِنَّا لِلَّهِ وَإِنَّا إِلَيْهِ رَاجِعُونَ، اللَّهُمَّ أْجُرْنِي فِي مُصِيبَتِي وَأَخْلِفْ لِي خَيْرًا مِنْهَا",
            transliteration = "Inna lillahi wa inna ilayhi raji'un. Allahummajurni fi musibati wa akhlif li khayran minha.",
            transliterationBn = "ইন্না লিল্লাহি ওয়া ইন্না ইলাইহি রাজিউন। আল্লাহুম্মাজুরনী ফী মুসীবাতী ওয়া আখলিফ লী খাইরাম মিনহা।",
            translationBn = "নিশ্চয়ই আমরা আল্লাহর জন্য এবং তাঁরই কাছে ফিরে যাব। হে আল্লাহ! আমার এ বিপদে আমাকে সওয়াব দান করুন এবং এর চেয়ে উত্তম প্রতিদান দিন।",
            translationEn = "Indeed we belong to Allah and to Him we shall return. O Allah, reward me in my affliction and replace it for me with something better.",
            reference = "Sahih Muslim 918"
        ),

        // 8. RAMADAN & FASTING (রমজান ও রোজার দোয়া)
        DuaItem(
            id = "dua_iftar_sahih",
            category = DuaCategory.RAMADAN,
            titleBn = "ইফতারের সুন্নাহ দোয়া",
            titleEn = "Authentic Dua for Breaking Fast (Iftar)",
            titleAr = "دعاء الإفطار الصحيح",
            arabic = "ذَهَبَ الظَّمَأُ وَابْتَلَّتِ الْعُرُوقُ، وَثَبَتَ الْأَجْرُ إِنْ شَاءَ اللَّهُ",
            transliteration = "Dhahaba az-zama'u wabtallatil-'urooqu wa thabatal-ajru in sha' Allah.",
            transliterationBn = "যাহাবায যামাউ ওয়াবতাল্লাতিল উরূকু ওয়া ছাবাতাল আজরু ইনশাআল্লাহ।",
            translationBn = "পিপাসা দূর হয়েছে, শিরা-উপশিরা সিক্ত হয়েছে এবং ইনশাআল্লাহ সওয়াব নির্ধারিত হয়েছে।",
            translationEn = "The thirst is gone, the veins are moistened, and the reward is confirmed, if Allah wills.",
            reference = "Sunan Abi Dawud 2357 (Hasan)"
        ),
        DuaItem(
            id = "dua_laylatul_qadr",
            category = DuaCategory.RAMADAN,
            titleBn = "লাইলাতুল কদরের দোয়া",
            titleEn = "Dua for Laylatul Qadr",
            titleAr = "دعاء ليلة القدر",
            arabic = "اللَّهُمَّ إِنَّكَ عَفُوٌّ تُحِبُّ الْعَفْوَ فَاعْفُ عَنِّي",
            transliteration = "Allahumma innaka 'afuwwun tuhibbul-'afwa fa'fu 'anni.",
            transliterationBn = "আল্লাহুম্মা ইন্নাকা আফুউন তুহিব্বুল আফওয়া ফা’ফু আন্নি।",
            translationBn = "হে আল্লাহ! নিশ্চয়ই আপনি ক্ষমাশীল, ক্ষমা করতে ভালোবাসেন; অতএব আমাকে ক্ষমা করে দিন।",
            translationEn = "O Allah, You are Pardoning and You love to pardon, so pardon me.",
            reference = "Jami` at-Tirmidhi 3513 (Sahih)"
        ),
        DuaItem(
            id = "dua_sehri_note",
            category = DuaCategory.RAMADAN,
            titleBn = "সেহরি ও রোজার নিয়ত (ফিকহি নোটসহ)",
            titleEn = "Sehri & Intention (Niyyah) Guidance",
            titleAr = "نية الصيام والسحور",
            arabic = "نَوَيْتُ أَنْ أَصُومَ غَدًا مِّنْ شَهْرِ رَمَضَانَ الْمُبَارَكِ فَرْضًا لَّكَ يَا اللَّهُ",
            transliteration = "Nawaytu an asuma ghadan min shahri Ramadanal-mubaraki fardan laka ya Allah.",
            transliterationBn = "নাওয়াইতু আন আসুমা গাদাম মিন শাহরি রামাদ্বানাল মুবারাকি ফারদ্বান লাকা ইয়া আল্লাহ।",
            translationBn = "আমি আগামীকাল পবিত্র রমজান মাসের ফরজ রোজা রাখার নিয়ত করলাম হে আল্লাহ। (ফিকহি নোট: রোজার নিয়ত অন্তরের সংকল্প; মুখে নির্দিষ্ট কোনো আরবি বাক্য পড়া বাধ্যতামূলক নয়।)",
            translationEn = "I intend to fast tomorrow in the blessed month of Ramadan as an obligation for You, O Allah. (Note: Intention is in the heart; uttering it verbally is not required in Sunnah.)",
            reference = "Fiqh Principle (Al-Bukhari 1)"
        ),
        DuaItem(
            id = "dua_iftar_host",
            category = DuaCategory.RAMADAN,
            titleBn = "মেহমানদারির পর ইফতারের দোয়া",
            titleEn = "Dua When Breaking Fast at Someone's Home",
            titleAr = "الدعاء لمن أفطر عنده",
            arabic = "أَفْطَرَ عِنْدَكُمُ الصَّائِمُونَ، وَأَكَلَ طَعَامَكُمُ الْأَبْرَارُ، وَصَلَّتْ عَلَيْكُمُ الْمَلَائِكَةُ",
            transliteration = "Aftara 'indakumus-sa'imuna wa akala ta'amakumul-abraru wa sallat 'alaykumul-mala'ikah.",
            transliterationBn = "আফতারা ইনদাকুমুস সা-ইমূনা ওয়া আকালা তাআমাকুমুল আবরারু ওয়া সাল্লাত আলাইকুমুল মালাইকাহ।",
            translationBn = "আপনাদের নিকট রোজাদারগণ ইফতার করুন, নেককার ব্যক্তিরা আপনাদের খাদ্য আহার করুন এবং ফেরেশতাগণ আপনাদের জন্য রহমতের দোয়া করুন।",
            translationEn = "May the fasting break their fast with you, may the righteous eat your food, and may the angels send blessings upon you.",
            reference = "Sunan Abi Dawud 3854 (Sahih)"
        ),

        // 9. OTHER ESSENTIALS (অন্যান্য প্রয়োজনীয় দোয়া)
        DuaItem(
            id = "dua_other_rabbana_dunya",
            category = DuaCategory.OTHER,
            titleBn = "দুনিয়া ও আখিরাতের কল্যাণের শ্রেষ্ঠ দোয়া",
            titleEn = "Comprehensive Quranic Dua for Both Worlds",
            titleAr = "ربنا آتنا في الدنيا حسنة",
            arabic = "رَبَّنَا آتِنَا فِي الدُّنْيَا حَسَنَةً وَفِي الْآخِرَةِ حَسَنَةً وَقِنَا عَذَابَ النَّارِ",
            transliteration = "Rabbana atina fid-dunya hasanatan wa fil-akhirati hasanatan wa qina 'adhaban-nar.",
            transliterationBn = "রাব্বানা আতিনা ফিদ্দুনিয়া হাসানাতান ওয়া ফিল আখিরাতি হাসানাতান ওয়া কিনা আযাবান্নার।",
            translationBn = "হে আমাদের রব! আমাদেরকে দুনিয়াতে কল্যাণ দান করুন, আখিরাতেও কল্যাণ দান করুন এবং জাহান্নামের আজাব থেকে রক্ষা করুন।",
            translationEn = "Our Lord, give us in this world good and in the Hereafter good and protect us from the punishment of the Fire.",
            reference = "Quran 2:201; Sahih al-Bukhari 4522"
        ),
        DuaItem(
            id = "dua_other_knowledge",
            category = DuaCategory.OTHER,
            titleBn = "উপকারী ইলম, হালাল রিজিক ও কবুল আমলের দোয়া",
            titleEn = "Dua for Beneficial Knowledge & Halal Provision",
            titleAr = "اللهم إني أسألك علماً نافعاً",
            arabic = "اللَّهُمَّ إِنِّي أَسْأَلُكَ عِلْمًا نَافِعًا، وَرِزْقًا طَيِّبًا، وَعَمَلًا مُتَقَبَّلًا",
            transliteration = "Allahumma inni as'aluka 'ilman nafi'an, wa rizqan tayyiban, wa 'amalan mutaqabbalan.",
            transliterationBn = "আল্লাহুম্মা ইন্নি আসআলুকা ইলমান নাফিআ, ওয়া রিযকান তাইয়্যেবা, ওয়া আমালান মুতাকাব্বালা।",
            translationBn = "হে আল্লাহ! আমি আপনার কাছে উপকারী জ্ঞান, পবিত্র-হালাল রিজিক এবং কবুলযোগ্য নেক আমল প্রার্থনা করছি।",
            translationEn = "O Allah, I ask You for beneficial knowledge, goodly (halal) provision, and acceptable deeds.",
            reference = "Sunan Ibn Majah 925 (Sahih)"
        ),
        DuaItem(
            id = "dua_other_rain",
            category = DuaCategory.OTHER,
            titleBn = "বৃষ্টির সময়ের সুন্নাহ দোয়া",
            titleEn = "Dua When It Rains",
            titleAr = "الدعاء عند نزول المطر",
            arabic = "اللَّهُمَّ صَيِّبًا نَافِعًا",
            transliteration = "Allahumma sayyiban nafi'an.",
            transliterationBn = "আল্লাহুম্মা সায়্যিবান নাফিআ।",
            translationBn = "হে আল্লাহ! উপকারী ও কল্যাণকর বৃষ্টি বর্ষণ করুন।",
            translationEn = "O Allah, make it a beneficial rain.",
            reference = "Sahih al-Bukhari 1032"
        )
    )

    val tasbihPresets: List<TasbihPreset> = listOf(
        TasbihPreset("subhanallah", "سُبْحَانَ اللَّهِ", "SubhanAllah", "আল্লাহ পবিত্র ও মহিমান্বিত", "Glory be to Allah", 33),
        TasbihPreset("alhamdulillah", "الْحَمْدُ لِلَّهِ", "Alhamdulillah", "সকল প্রশংসা আল্লাহর জন্য", "All praise is due to Allah", 33),
        TasbihPreset("allahuakbar", "اللَّهُ أَكْبَرُ", "Allahu Akbar", "আল্লাহ সর্বশ্রেষ্ঠ", "Allah is the Greatest", 34),
        TasbihPreset("astaghfirullah", "أَسْتَغْفِرُ اللَّهَ", "Astaghfirullah", "আমি আল্লাহর কাছে ক্ষমা প্রার্থনা করছি", "I seek forgiveness from Allah", 100),
        TasbihPreset("tahlil", "لَا إِلَٰهَ إِلَّا اللَّهُ", "La ilaha illAllah", "আল্লাহ ছাড়া কোনো সত্য উপাস্য নেই", "There is no deity worthy of worship except Allah", 100),
        TasbihPreset("subhanallahi_bihamdihi", "سُبْحَانَ اللَّهِ وَبِحَمْدِهِ", "SubhanAllahi wa bihamdihi", "আল্লাহর পবিত্রতা ও প্রশংসা বর্ণনা করছি", "Glory and praise be to Allah", 100)
    )
}
