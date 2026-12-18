package com.example.data.verified

import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedText

object PrayerCommonDuas {
    val takbir = PrayerDuaItem(
        id = "dua_takbir",
        title = LocalizedText("তাকবিরে তাহরিমা", "Opening Takbir", "تكبيرة الإحرام"),
        arabic = "اللَّهُ أَكْبَرُ",
        pronunciationBn = "আল্লাহু আকবার",
        pronunciationEn = "Allahu Akbar",
        meaning = LocalizedText("আল্লাহ সর্বশ্রেষ্ঠ।", "Allah is the Greatest.", "الله أكبر."),
        sourceReference = LocalizedText("সহিহ বুখারি ৭৮৯; সহিহ মুসলিম ৩৯৭", "Sahih al-Bukhari 789; Muslim 397", "البخاري ٧٨٩؛ مسلم ٣٩٧"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val sana = PrayerDuaItem(
        id = "dua_sana",
        title = LocalizedText("সানা (হানাফি মাজহাব)", "Sana (Opening Supplication)", "دعاء الاستفتاح (سبحانك اللهم)"),
        arabic = "سُبْحَانَكَ اللَّهُمَّ وَبِحَمْدِكَ، وَتَبَارَكَ اسْمُكَ، وَتَعَالَىٰ جَدُّكَ، وَلَا إِلَٰهَ غَيْرُكَ",
        pronunciationBn = "সুবহানাকাল্লাহুম্মা ওয়া বিহামদিকা, ওয়া তাবারাকাসমুকা, ওয়া তাআলা জাদ্দুকা, ওয়া লা ইলাহা গাইরুক।",
        pronunciationEn = "Subhanaka Allahumma wa bihamdika, wa tabarakasmuka, wa ta'ala jadduka, wa la ilaha ghayruk.",
        meaning = LocalizedText(
            "হে আল্লাহ! আপনি পবিত্র এবং প্রশংসা আপনারই। আপনার নাম বরকতময়, আপনার মহত্ত্ব অতি উচ্চ এবং আপনি ছাড়া কোনো সত্য উপাস্য নেই।",
            "Glory be to You, O Allah, and praise be to You. Blessed is Your name, exalted is Your majesty, and there is no deity besides You.",
            "سبحانك اللهم وبحمدك وتبارك اسمك وتعالى جدك ولا إله غيرك."
        ),
        sourceReference = LocalizedText("সুনানে আবু দাউদ ৭৭৫; জামে তিরমিযী ২৪৩", "Abu Dawud 775; Tirmidhi 243", "أبو داود ٧٧٥؛ الترمذي ٢٤٣"),
        hadithGrade = LocalizedText("সহিহ (শাফেয়ি মতে 'ওয়াজ্জাহতু' পড়া হয় — মুসলিম ৭৭১)", "Sahih (Shafi'i uses Wajjahtu — Muslim 771)", "صحيح")
    )

    val fatihah = PrayerDuaItem(
        id = "dua_fatihah",
        title = LocalizedText("সূরা আল-ফাতিহা", "Surah Al-Fatihah", "سورة الفاتحة"),
        arabic = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ۝ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ ۝ الرَّحْمَٰنِ الرَّحِيمِ ۝ مَالِكِ يَوْمِ الدِّينِ ۝ إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ ۝ اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ ۝ صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ",
        pronunciationBn = "বিসমিল্লাহির রাহমানির রাহীম। আলহামদুলিল্লাহি রাব্বিল আলামীন। আর-রাহমানির রাহীম। মালিকি ইয়াওমিদ্দীন। ইয়্যাকা না'বুদু ওয়া ইয়্যাকা নাস্তাঈন। ইহদিনাস-সিরাতাল মুস্তাকীম। সিরাতাল্লাযীনা আন'আমতা আলাইহিম, গাইরিল মাগদুবি আলাইহিম ওয়ালাদ-দাল্লীন।",
        pronunciationEn = "Bismillahir-Rahmanir-Rahim. Al-hamdu lillahi Rabbil-'alamin. Ar-Rahmanir-Rahim. Maliki yawmid-din. Iyyaka na'budu wa iyyaka nasta'in. Ihdinas-siratal-mustaqim. Siratal-ladhina an'amta 'alayhim ghayril-maghdubi 'alayhim wa lad-dallin.",
        meaning = LocalizedText(
            "পরম করুণাময় অসীম দয়ালু আল্লাহর নামে। সকল প্রশংসা জগতসমূহের প্রতিপালক আল্লাহর জন্য। যিনি পরম করুণাময়, অতি দয়ালু। বিচার দিনের মালিক। আমরা কেবল আপনারই ইবাদত করি এবং কেবল আপনারই সাহায্য প্রার্থনা করি। আমাদেরকে সরল পথ দেখান। তাদের পথ, যাদেরকে আপনি অনুগ্রহ দান করেছেন; তাদের পথ নয় যারা অভিশপ্ত ও পথভ্রষ্ট হয়েছে।",
            "In the name of Allah, the Entirely Merciful, the Especially Merciful. All praise is due to Allah, Lord of the worlds...",
            "سورة الفاتحة كاملة — أم الكتاب."
        ),
        sourceReference = LocalizedText("সূরা আল-ফাতিহা ১:১-৭; সহিহ বুখারি ৭৫৬", "Quran 1:1-7; Sahih al-Bukhari 756", "سورة الفاتحة ١-٧؛ البخاري ٧٥٦"),
        hadithGrade = LocalizedText("কুরআনুল কারিম (মুতাওয়াতির)", "Quranic Text (Mutawatir)", "قرآن كريم")
    )

    val surahIkhlas = PrayerDuaItem(
        id = "dua_ikhlas",
        title = LocalizedText("সূরা আল-ইখলাস (উদাহরণস্বরূপ সূরা)", "Surah Al-Ikhlas (Sample Surah)", "سورة الإخلاص"),
        arabic = "قُلْ هُوَ اللَّهُ أَحَدٌ ۝ اللَّهُ الصَّمَدُ ۝ لَمْ يَلِدْ وَلَمْ يُولَدْ ۝ وَلَمْ يَكُن لَّهُ كُفُوًا أَحَدٌ",
        pronunciationBn = "কুল হুওয়াল্লাহু আহাদ। আল্লাহুস সামাদ। লাম ইয়ালিদ ওয়া লাম ইউলাদ। ওয়া লাম ইয়াকুল্লাহু কুফুওয়ান আহাদ।",
        pronunciationEn = "Qul Huwallahu Ahad. Allahus-Samad. Lam yalid wa lam yulad. Wa lam yakun lahu kufuwan ahad.",
        meaning = LocalizedText(
            "বলুন, তিনিই আল্লাহ, একক। আল্লাহ অমুখাপেক্ষী। তিনি কাউকে জন্ম দেননি এবং তাঁকেও জন্ম দেওয়া হয়নি। আর তাঁর সমকক্ষ কেউ নেই।",
            "Say, 'He is Allah, [who is] One, Allah, the Eternal Refuge. He neither begets nor is born, nor is there to Him any equivalent.'",
            "سورة الإخلاص كاملة."
        ),
        sourceReference = LocalizedText("সূরা আল-ইখলাস ১১২:১-৪", "Quran 112:1-4", "سورة الإخلاص ١-٤"),
        hadithGrade = LocalizedText("কুরআনুল কারিম", "Quranic Text", "قرآن كريم")
    )

    val rukuTasbih = PrayerDuaItem(
        id = "dua_ruku",
        title = LocalizedText("রুকুর তাসবিহ (কমপক্ষে ৩ বার)", "Ruku Tasbih (At least 3x)", "تسبيح الركوع"),
        arabic = "سُبْحَانَ رَبِّيَ الْعَظِيمِ",
        pronunciationBn = "সুবহানা রাব্বিয়াল আজীম",
        pronunciationEn = "Subhana Rabbiyal-'Azim",
        meaning = LocalizedText("আমার মহান প্রতিপালক পবিত্র।", "Glory be to my Lord, the Most Great.", "سبحان ربي العظيم."),
        sourceReference = LocalizedText("সহিহ মুসলিম ৭৭২; সুনানে আবু দাউদ ৮৭০", "Sahih Muslim 772; Abu Dawud 870", "صحيح مسلم ٧٧٢؛ أبو داود ٨٧٠"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val qawmahTasbih = PrayerDuaItem(
        id = "dua_qawmah",
        title = LocalizedText("রুকু থেকে ওঠার তাসবিহ", "Tasbih Rising from Ruku", "الرفع من الركوع"),
        arabic = "سَمِعَ اللَّهُ لِمَنْ حَمِدَهُ • رَبَّنَا وَلَكَ الْحَمْدُ",
        pronunciationBn = "সামিআল্লাহু লিমান হামিদাহ • রাব্বানা ওয়া লাকাল হামদ",
        pronunciationEn = "Sami'Allahu liman hamidah • Rabbana wa lakal-hamd",
        meaning = LocalizedText(
            "যে ব্যক্তি আল্লাহর প্রশংসা করে, আল্লাহ তার প্রশংসা শোনেন • হে আমাদের প্রতিপালক, আপনারই জন্য সকল প্রশংসা।",
            "Allah hears those who praise Him • Our Lord, to You belongs all praise.",
            "سمع الله لمن حمده • ربنا ولك الحمد."
        ),
        sourceReference = LocalizedText("সহিহ বুখারি ৭৮৯, ৭৯৫", "Sahih al-Bukhari 789, 795", "صحيح البخاري ٧٨٩، ٧٩٥"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val sujudTasbih = PrayerDuaItem(
        id = "dua_sujud",
        title = LocalizedText("সিজদার তাসবিহ (কমপক্ষে ৩ বার)", "Sujud Tasbih (At least 3x)", "تسبيح السجود"),
        arabic = "سُبْحَانَ رَبِّيَ الْأَعْلَى",
        pronunciationBn = "সুবহানা রাব্বিয়াল আ'লা",
        pronunciationEn = "Subhana Rabbiyal-A'la",
        meaning = LocalizedText("আমার সুমহান প্রতিপালক পবিত্র।", "Glory be to my Lord, the Most High.", "سبحان ربي الأعلى."),
        sourceReference = LocalizedText("সহিহ মুসলিম ৭৭২", "Sahih Muslim 772", "صحيح مسلم ٧٧٢"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val jalsaDua = PrayerDuaItem(
        id = "dua_jalsa",
        title = LocalizedText("দুই সিজদার মাঝখানে দোয়া", "Dua Between Two Sujuds", "الدعاء بين السجدتين"),
        arabic = "رَبِّ اغْفِرْ لِي، رَبِّ اغْفِرْ لِي",
        pronunciationBn = "রাব্বিগফির লী, রাব্বিগফির লী",
        pronunciationEn = "Rabbighfir li, Rabbighfir li",
        meaning = LocalizedText("হে আমার রব, আমাকে ক্ষমা করুন; আমাকে ক্ষমা করুন।", "My Lord, forgive me; My Lord, forgive me.", "رب اغفر لي، رب اغفر لي."),
        sourceReference = LocalizedText("সুনানে আবু দাউদ ৮৭৪; ইবনে মাজাহ ৮৯৭", "Abu Dawud 874; Ibn Majah 897", "أبو داود ٨٧٤؛ ابن ماجه ٨٩٧"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val tashahhud = PrayerDuaItem(
        id = "dua_tashahhud",
        title = LocalizedText("তাশাহহুদ (আত্তাহিয়্যাতু)", "Tashahhud (Attahiyyat)", "التشهد"),
        arabic = "التَّحِيَّاتُ لِلَّهِ وَالصَّلَوَاتُ وَالطَّيِّبَاتُ، السَّلَامُ عَلَيْكَ أَيُّهَا النَّبِيُّ وَرَحْمَةُ اللَّهِ وَبَرَكَاتُهُ، السَّلَامُ عَلَيْنَا وَعَلَىٰ عِبَادِ اللَّهِ الصَّالِحِينَ، أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
        pronunciationBn = "আত্তাহিয়্যাতু লিল্লাহি ওয়াস-সালাওয়াতু ওয়াত-তায়্যিবাত, আস-সালামু আলাইকা আইয়্যুহান-নাবিয়্যু ওয়া রাহমাতুল্লাহি ওয়া বারাকাতুহ, আস-সালামু আলাইনা ওয়া আলা ইবাদিল্লাহিস-সালিহীন। আশহাদু আল্লা ইলাহা ইল্লাল্লাহু ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসূলুহ।",
        pronunciationEn = "At-tahiyyatu lillahi was-salawatu wat-tayyibat, as-salamu 'alayka ayyuhan-Nabiyyu wa rahmatullahi wa barakatuh, as-salamu 'alayna wa 'ala 'ibadillahis-salihin. Ashhadu alla ilaha illAllahu wa ashhadu anna Muhammadan 'abduhu wa rasuluh.",
        meaning = LocalizedText(
            "সকল মৌখিক, শারীরিক ও আর্থিক ইবাদত আল্লাহর জন্য। হে নবী, আপনার ওপর আল্লাহর শান্তি, রহমত ও বরকত বর্ষিত হোক। আমাদের ওপর এবং আল্লাহর নেক বান্দাদের ওপর শান্তি বর্ষিত হোক। আমি সাক্ষ্য দিচ্ছি আল্লাহ ছাড়া কোনো উপাস্য নেই এবং মুহাম্মদ (সা.) তাঁর বান্দা ও রাসূল।",
            "All compliments, prayers and pure words are due to Allah. Peace be upon you, O Prophet, and the mercy of Allah and His blessings...",
            "التحيات لله والصلوات والطيبات..."
        ),
        sourceReference = LocalizedText("সহিহ বুখারি ৮৩১; সহিহ মুসলিম ৪০২", "Sahih al-Bukhari 831; Muslim 402", "البخاري ٨٣١؛ مسلم ٤٠٢"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val duroodIbrahim = PrayerDuaItem(
        id = "dua_durood",
        title = LocalizedText("দরুদ ইবরাহিম (শেষ বৈঠকে)", "Durood-e-Ibrahim (Final Sitting)", "الصلاة الإبراهيمية"),
        arabic = "اللَّهُمَّ صَلِّ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ كَمَا صَلَّيْتَ عَلَىٰ إِبْرَاهِيمَ وَعَلَىٰ آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ، اللَّهُمَّ بَارِكْ عَلَىٰ مُحَمَّدٍ وَعَلَىٰ آلِ مُحَمَّدٍ كَمَا بَارَكْتَ عَلَىٰ إِبْرَاهِيمَ وَعَلَىٰ آلِ إِبْرَاهِيمَ إِنَّكَ حَمِيدٌ مَجِيدٌ",
        pronunciationBn = "আল্লাহুম্মা সাল্লি আলা মুহাম্মাদিউ ওয়া আলা আলি মুহাম্মাদ, কামা সাল্লাইতা আলা ইবরাহীমা ওয়া আলা আলি ইবরাহীম, ইন্নাকা হামীদুম মাজীদ। আল্লাহুম্মা বারিক আলা মুহাম্মাদিউ ওয়া আলা আলি মুহাম্মাদ, কামা বারাকতা আলা ইবরাহীমা ওয়া আলা আলি ইবরাহীম, ইন্নাকা হামীদুম মাজীদ।",
        pronunciationEn = "Allahumma salli 'ala Muhammadin wa 'ala ali Muhammad, kama sallayta 'ala Ibrahima wa 'ala ali Ibrahim, innaka Hamidun Majid. Allahumma barik 'ala Muhammadin wa 'ala ali Muhammad, kama barakta 'ala Ibrahima wa 'ala ali Ibrahim, innaka Hamidun Majid.",
        meaning = LocalizedText(
            "হে আল্লাহ, মুহাম্মদ (সা.) এবং তাঁর পরিবারবর্গের ওপর রহমত বর্ষণ করুন, যেমন আপনি ইবরাহিম (আ.) ও তাঁর পরিবারবর্গের ওপর রহমত বর্ষণ করেছেন। নিশ্চয়ই আপনি প্রশংসিত ও মহিমান্বিত। হে আল্লাহ, মুহাম্মদ (সা.) ও তাঁর পরিবারবর্গের ওপর বরকত দান করুন...",
            "O Allah, send prayers upon Muhammad and the family of Muhammad, as You sent prayers upon Ibrahim and the family of Ibrahim; indeed You are Praiseworthy and Glorious...",
            "اللهم صل على محمد وعلى آل محمد..."
        ),
        sourceReference = LocalizedText("সহিহ বুখারি ৩৩৭০; সহিহ মুসলিম ৪০৬", "Sahih al-Bukhari 3370; Muslim 406", "البخاري ٣٣٧٠؛ مسلم ٤٠٦"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val duaMasurah = PrayerDuaItem(
        id = "dua_masurah",
        title = LocalizedText("দোয়ায়ে মাসুরা (সালামের আগে)", "Dua Masurah (Before Salam)", "الدعاء قبل السلام"),
        arabic = "اللَّهُمَّ إِنِّي ظَلَمْتُ نَفْسِي ظُلْمًا كَثِيرًا وَلَا يَغْفِرُ الذُّنُوبَ إِلَّا أَنْتَ، فَاغْفِرْ لِي مَغْفِرَةً مِنْ عِنْدِكَ وَارْحَمْنِي إِنَّكَ أَنْتَ الْغَفُورُ الرَّحِيمُ",
        pronunciationBn = "আল্লাহুম্মা ইন্নী জালামতু নাফসী জুলমান কাসীরা, ওয়া লা ইয়াগফিরুজ-জুনূবা ইল্লা আনতা, ফাগফিরলী মাগফিরাতাম মিন ইনদিকা ওয়ারহামনী, ইন্নাকা আনতাল গফূরুর রাহীম।",
        pronunciationEn = "Allahumma inni zalamtu nafsi zulman kathira, wa la yaghfirudh-dhunuba illa Anta, faghfir li maghfiratan min 'indika warhamni, innaka Antal-Ghafurur-Rahim.",
        meaning = LocalizedText(
            "হে আল্লাহ! আমি নিজের ওপর অনেক জুলুম করেছি, আর আপনি ছাড়া গুনাহ ক্ষমা করার কেউ নেই। অতএব আপনার পক্ষ থেকে আমাকে বিশেষ ক্ষমা দ্বারা মাফ করুন এবং আমার প্রতি দয়া করুন। নিশ্চয়ই আপনি ক্ষমাশীল, পরম দয়ালু।",
            "O Allah, I have indeed wronged myself much, and none forgives sins except You. So forgive me with forgiveness from You and have mercy on me; verily You are the Forgiving, the Merciful.",
            "اللهم إني ظلمت نفسي ظلماً كثيراً..."
        ),
        sourceReference = LocalizedText("সহিহ বুখারি ৮৩৪; সহিহ মুসলিম ২৭০৫", "Sahih al-Bukhari 834; Muslim 2705", "البخاري ٨٣٤؛ مسلم ٢٧٠٥"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )

    val salam = PrayerDuaItem(
        id = "dua_salam",
        title = LocalizedText("সালাম ফেরানো", "Taslim (Salam)", "التسليم"),
        arabic = "السَّلَامُ عَلَيْكُمْ وَرَحْمَةُ اللَّهِ",
        pronunciationBn = "আস-সালামু আলাইকুম ওয়া রাহমাতুল্লাহ",
        pronunciationEn = "As-salamu 'alaykum wa rahmatullah",
        meaning = LocalizedText("আপনাদের ওপর আল্লাহর শান্তি ও রহমত বর্ষিত হোক।", "Peace and the mercy of Allah be upon you.", "السلام عليكم ورحمة الله."),
        sourceReference = LocalizedText("সহিহ মুসলিম ৫৮২; আবু দাউদ ৯৯৬", "Sahih Muslim 582; Abu Dawud 996", "مسلم ٥٨٢؛ أبو داود ٩٩٦"),
        hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
    )
}

object PrayerGuideCatalog {

    val categories: List<PrayerCategorySummary> = listOf(
        PrayerCategorySummary(
            serial = "01",
            id = PrayerCategoryId.FIVE_DAILY,
            title = LocalizedText("পাঁচ ওয়াক্ত নামাজ", "Five Daily Prayers", "الصلوات الخمس المفروضة"),
            subtitle = LocalizedText("প্রতিদিনের পাঁচ ওয়াক্ত নামাজের সম্পূর্ণ নিয়ম।", "Complete guide to the five daily obligatory prayers.", "دليل الصلوات الخمس اليومية."),
            badge = LocalizedText("৫ ওয়াক্ত", "5 Prayers", "٥ صلوات")
        ),
        PrayerCategorySummary(
            serial = "02",
            id = PrayerCategoryId.EID,
            title = LocalizedText("ঈদের নামাজ", "Eid Prayer", "صلاة العيدين"),
            subtitle = LocalizedText("ঈদুল ফিতর ও ঈদুল আজহার নামাজের নিয়ম।", "Complete guide for Eid al-Fitr & Eid al-Adha.", "أحكام صلاة عيد الفطر والأضحى."),
            badge = LocalizedText("২ রাকাত ওয়াজিব", "2 Rak'at Wajib", "ركعتان")
        ),
        PrayerCategorySummary(
            serial = "03",
            id = PrayerCategoryId.TAHAJJUD,
            title = LocalizedText("তাহাজ্জুদ নামাজ", "Tahajjud Prayer", "صلاة التهجد"),
            subtitle = LocalizedText("রাতের নফল নামাজের নিয়ম।", "Guide to voluntary late-night prayer.", "أحكام قيام الليل والتهجد."),
            badge = LocalizedText("নফল / সুন্নত", "Voluntary Night", "نافلة الليل")
        ),
        PrayerCategorySummary(
            serial = "04",
            id = PrayerCategoryId.JANAZAH,
            title = LocalizedText("জানাজার নামাজ", "Janazah Prayer", "صلاة الجنازة"),
            subtitle = LocalizedText("মৃত ব্যক্তির জন্য জানাজার নামাজের সম্পূর্ণ নিয়ম।", "Complete funeral prayer rules (no Ruku/Sujud).", "أحكام صلاة الجنازة وأدعيتها."),
            badge = LocalizedText("ফরজে কিফায়া", "Fard Kifayah", "فرض كفاية")
        ),
        PrayerCategorySummary(
            serial = "05",
            id = PrayerCategoryId.TARAWIH,
            title = LocalizedText("তারাবির নামাজ", "Tarawih Prayer", "صلاة التراويح"),
            subtitle = LocalizedText("পবিত্র রমজান মাসের তারাবির নামাজের নিয়ম।", "Ramadan night prayer guide & Madhab overview.", "أحكام صلاة التراويح في رمضان."),
            badge = LocalizedText("সুন্নতে মুয়াক্কাদাহ", "Ramadan Sunnah", "سنة مؤكدة")
        ),
        PrayerCategorySummary(
            serial = "06",
            id = PrayerCategoryId.ISTIKHARA,
            title = LocalizedText("ইস্তিখারার নামাজ", "Istikhara Prayer", "صلاة الاستخارة"),
            subtitle = LocalizedText("গুরুত্বপূর্ণ বিষয়ে আল্লাহর কাছে কল্যাণ চাওয়ার নিয়ম।", "Seeking Allah's guidance for life decisions.", "صلاة الاستخارة ودعاؤها."),
            badge = LocalizedText("২ রাকাত নফল", "2 Rak'at Nafl", "ركعتان نفل")
        ),
        PrayerCategorySummary(
            serial = "07",
            id = PrayerCategoryId.WITR,
            title = LocalizedText("বিতরের নামাজ", "Witr Prayer", "صلاة الوتر"),
            subtitle = LocalizedText("বিতরের নামাজের সম্পূর্ণ নিয়ম ও দোয়া।", "Complete Witr rules & Dua Qunoot.", "أحكام صلاة الوتر ودعاء القنوت."),
            badge = LocalizedText("৩ রাকাত ওয়াজিব", "3 Rak'at Wajib", "٣ ركعات")
        )
    )

    val fiveDailyPrayers: List<PrayerGuideDetail> = listOf(
        buildDailyPrayer(
            id = "fajr",
            title = LocalizedText("ফজরের নামাজ", "Fajr Prayer", "صلاة الفجر"),
            shortIntro = LocalizedText(
                "দিনের প্রথম ওয়াক্ত ফজর। এর ২ রাকাত সুন্নতে মুয়াক্কাদাহের অনেক ফজিলত রয়েছে এবং এরপর ২ রাকাত ফরজ আদায় করতে হয়।",
                "The first daily prayer before sunrise, consisting of 2 emphasized Sunnah Rak'ats followed by 2 obligatory Fard Rak'ats.",
                "أول صلاة في اليوم، وتتكون من ركعتي سنة مؤكدة ثم ركعتي فرض."
            ),
            totalRakats = LocalizedText("মোট ৪ রাকাত: ২ রাকাত সুন্নতে মুয়াক্কাদাহ + ২ রাকাত ফরজ", "Total 4 Rak'ats: 2 Sunnah Mu'akkadah + 2 Fard", "٤ ركعات: ٢ سنة مؤكدة + ٢ فرض"),
            timeWindow = LocalizedText("সুবহে সাদিক থেকে সূর্যোদয়ের পূর্ব পর্যন্ত।", "From true dawn (Subh Sadiq) until just before sunrise.", "من طلوع الفجر الصادق إلى قبيل طلوع الشمس."),
            niyyah = LocalizedText(
                "অন্তরে ফজরের সুন্নত বা ফরজ নামাজ আদায়ের দৃঢ় সংকল্প করাই নিয়ত (মুখে নির্দিষ্ট বাক্য বলা বাধ্যতামূলক নয়)। যেমন অন্তরে: আমি কেবলামুখী হয়ে আল্লাহর ওয়াস্তে ফজরের ২ রাকাত সুন্নত/ফরজ নামাজ আদায় করছি।",
                "Intention (Niyyah) is made in the heart: resolving to pray 2 Rak'at Sunnah or Fard of Fajr facing Qibla for Allah's sake (no spoken formula is obligatory).",
                "النية محلها القلب: القصد لأداء ركعتي الفجر (السنة أو الفرض) تقرباً إلى الله."
            ),
            recitationNote = LocalizedText(
                "ফজরের ২ রাকাত ফরজে কিরাত সশব্দে (ইমাম বা একাকী) একটু লম্বা করে পড়া সুন্নত; উভয় রাকাতে সূরা ফাতিহার পর অন্য সূরা মিলানো হয়। ২ রাকাত শেষে আত্তাহিয়্যাতু, দরুদ ও দোয়ায়ে মাসুরা পড়ে সালাম ফেরাতে হয়।",
                "In Fajr Fard, recitation is aloud (when leading or alone if preferred); Surah Al-Fatihah + another Surah are recited in both Rak'ats, followed by final Tashahhud, Durood, Dua and Salam.",
                "يُجهر بالقراءة في فرض الفجر، وتُقرأ الفاتحة وسورة في الركعتين."
            ),
            hadithRef = LocalizedText("সহিহ বুখারি ৫৭৪, ৭৫৬; সহিহ মুসলিম ৭২৫; আল-হিদায়াহ", "Sahih al-Bukhari 574, 756; Muslim 725; Al-Hidayah", "البخاري ٥٧٤؛ مسلم ٧٢٥")
        ),
        buildDailyPrayer(
            id = "dhuhr",
            title = LocalizedText("যোহরের নামাজ", "Dhuhr Prayer", "صلاة الظهر"),
            shortIntro = LocalizedText(
                "দুপুরের সূর্য ঢলে যাওয়ার পর যোহরের ওয়াক্ত শুরু হয়। হানাফি ফিকহে যোহরে ৪ সুন্নত, ৪ ফরজ, ২ সুন্নত এবং ২ নফল আদায় করা হয়।",
                "Midday prayer after the sun passes its zenith. In Hanafi Fiqh: 4 Sunnah Mu'akkadah, 4 Fard, 2 Sunnah Mu'akkadah, plus 2 optional Nafl.",
                "صلاة الظهر: ٤ سنة مؤكدة + ٤ فرض + ٢ سنة مؤكدة (+ ٢ نفل)."
            ),
            totalRakats = LocalizedText("মোট ১২ রাকাত: ৪ সুন্নত + ৪ ফরজ + ২ সুন্নত + ২ নফল", "Total 12 Rak'ats: 4 Sunnah + 4 Fard + 2 Sunnah + 2 Nafl", "١٢ ركعة: ٤ سنة + ٤ فرض + ٢ سنة + ٢ نفل"),
            timeWindow = LocalizedText("সূর্য পশ্চিম আকাশে ঢলে যাওয়া থেকে আসরের পূর্ব পর্যন্ত।", "From solar zenith decline until Asr begins.", "من زوال الشمس إلى دخول وقت العصر."),
            niyyah = LocalizedText(
                "অন্তরে যোহরের ৪ রাকাত সুন্নত বা ৪ রাকাত ফরজ আদায়ের নিয়ত করবেন। চার রাকাত নামাজের ২য় রাকাতের পর প্রথম বৈঠকে কেবল আত্তাহিয়্যাতু পড়ে ৩য় রাকাতে দাঁড়াতে হয়।",
                "Resolve in the heart for 4 Sunnah or 4 Fard of Dhuhr. After the 2nd Rak'at, sit for first Tashahhud (Attahiyyat only), then rise for the 3rd Rak'at.",
                "النية في القلب لأربع ركعات الظهر، والجلوس للتشهد الأول بعد الركعة الثانية."
            ),
            recitationNote = LocalizedText(
                "যোহরের সকল রাকাতে কিরাত চুপিচুপি (আস্তে) পড়তে হয়। ফরজের ১ম ও ২য় রাকাতে সূরা ফাতিহার পর অন্য সূরা পড়া হয়; আর ৩য় ও ৪র্থ রাকাতে শুধু সূরা ফাতিহা পড়া হয় (সুন্নত ও নফলের সব রাকাতেই ফাতিহার পর সূরা মিলাতে হয়)।",
                "All Dhuhr Rak'ats are recited silently. In Fard Rak'ats 3 & 4, only Surah Al-Fatihah is recited (in Sunnah/Nafl, a Surah follows Fatihah in all Rak'ats).",
                "تُسرّ القراءة في الظهر؛ وفي الركعتين الأخيرتين من الفرض تُقرأ الفاتحة فقط عند الحنفية (أو التسبيح)."
            ),
            hadithRef = LocalizedText("সহিহ বুখারি ৭৫৯, ৮৩০; সহিহ মুসলিম ৬১২, ৭২৮; আল-হিদায়াহ", "Sahih al-Bukhari 759, 830; Muslim 612, 728; Al-Hidayah", "البخاري ٧٥٩؛ مسلم ٦١٢")
        ),
        buildDailyPrayer(
            id = "asr",
            title = LocalizedText("আসরের নামাজ", "Asr Prayer", "صلاة العصر"),
            shortIntro = LocalizedText(
                "বিকেলের নামাজ আসর। এতে ৪ রাকাত সুন্নতে গাইরে মুয়াক্কাদাহ (পড়া উত্তম ও সওয়াবের) এবং ৪ রাকাত ফরজ আদায় করা হয়।",
                "Late afternoon prayer: 4 Sunnah Ghair Mu'akkadah (recommended) followed by 4 obligatory Fard Rak'ats.",
                "صلاة العصر: ٤ سنة غير مؤكدة + ٤ فرض."
            ),
            totalRakats = LocalizedText("মোট ৮ রাকাত: ৪ রাকাত সুন্নত (গাইরে মুয়াক্কাদাহ) + ৪ রাকাত ফরজ", "Total 8 Rak'ats: 4 Sunnah (Ghair Mu'akkadah) + 4 Fard", "٨ ركعات: ٤ سنة غير مؤكدة + ٤ فرض"),
            timeWindow = LocalizedText(
                "হানাফি মতে কোনো বস্তুর ছায়া মূল ছায়ার দ্বিগুণ হলে (শাফেয়ি মতে ১ গুণ হলে) আসর শুরু হয় এবং সূর্যাস্তের আগ পর্যন্ত থাকে।",
                "Begins when shadow reaches 2x object length (Hanafi) or 1x (Shafi'i) until sunset.",
                "يدخل وقت العصر بمصير ظل الشيء مثليه عند الحنفية (ومثله عند الشافعية) إلى الغروب."
            ),
            niyyah = LocalizedText(
                "অন্তরে আসরের ৪ রাকাত ফরজ বা সুন্নতের নিয়ত রাখুন। ২য় রাকাত শেষে প্রথম বৈঠকে শুধু আত্তাহিয়্যাতু পড়ে দাঁড়িয়ে যান এবং ৪র্থ রাকাত শেষে পূর্ণ বৈঠক করে সালাম ফেরান।",
                "Hold intention in the heart for Asr. Sit after Rak'at 2 for Attahiyyat only, then complete Rak'ats 3–4 and end with full sitting and Salam.",
                "النية في القلب لصلاة العصر، والتشهد الأول بعد الركعة الثانية ثم الإتمام."
            ),
            recitationNote = LocalizedText(
                "আসরের ফরজের ৪ রাকাতেই কিরাত চুপিচুপি পড়তে হয়। ১ম ও ২য় রাকাতে সূরা ফাতিহা ও অন্য সূরা এবং ৩য় ও ৪র্থ রাকাতে শুধু সূরা ফাতিহা পড়া হয়। (হানাফি ফিকহে আসরের ফরজের পর কোনো নফল নামাজ পড়া মাকরুহ)।",
                "Recitation in Asr is silent in all Rak'ats. Note: No voluntary Nafl prayer is performed after Asr Fard until Maghrib (Sahih Bukhari 586).",
                "تُسرّ القراءة في صلاة العصر، ولا تُصلّى نافلة بعد فرض العصر حتى تغرب الشمس (البخاري ٥٨٦)."
            ),
            hadithRef = LocalizedText("সহিহ বুখারি ৫৮৬, ৭৫৯; তিরমিযী ৪৩০ (হাসান); আল-হিদায়াহ", "Sahih al-Bukhari 586, 759; Tirmidhi 430; Al-Hidayah", "البخاري ٥٨٦، ٧٥٩؛ الترمذي ٤٣٠")
        ),
        buildDailyPrayer(
            id = "maghrib",
            title = LocalizedText("মাগরিবের নামাজ", "Maghrib Prayer", "صلاة المغرب"),
            shortIntro = LocalizedText(
                "সূর্যাস্তের পরপরই মাগরিবের ওয়াক্ত শুরু হয় এবং দ্রুত আদায় করা সুন্নত। এতে প্রথমে ৩ রাকাত ফরজ, এরপর ২ রাকাত সুন্নতে মুয়াক্কাদাহ এবং চাইলে ২ রাকাত নফল পড়া হয়।",
                "Sunset prayer performed promptly after sunset: 3 Fard Rak'ats, followed by 2 Sunnah Mu'akkadah and 2 optional Nafl.",
                "صلاة المغرب: ٣ فرض + ٢ سنة مؤكدة + ٢ نفل."
            ),
            totalRakats = LocalizedText("মোট ৭ রাকাত: ৩ রাকাত ফরজ + ২ রাকাত সুন্নতে মুয়াক্কাদাহ + ২ রাকাত নফল", "Total 7 Rak'ats: 3 Fard + 2 Sunnah Mu'akkadah + 2 Nafl", "٧ ركعات: ٣ فرض + ٢ سنة مؤكدة + ٢ نفل"),
            timeWindow = LocalizedText("সূর্যাস্তের পর থেকে পশ্চিম আকাশের লালিমা (শাফাক) অদৃশ্য হওয়ার আগ পর্যন্ত।", "From sunset until twilight (evening glow) disappears.", "من غروب الشمس إلى مغيب الشفق."),
            niyyah = LocalizedText(
                "অন্তরে মাগরিবের ৩ রাকাত ফরজের নিয়ত করুন। ২য় রাকাত শেষে বসে আত্তাহিয়্যাতু পড়ে ৩য় রাকাতের জন্য দাঁড়াতে হবে।",
                "Intend 3 Rak'at Fard of Maghrib in the heart. Sit after Rak'at 2 for Attahiyyat only, then stand for the 3rd Rak'at.",
                "النية لثلاث ركعات فرض المغرب، والجلوس بعد الثانية للتشهد الأول ثم القيام للثالثة."
            ),
            recitationNote = LocalizedText(
                "মাগরিবের ফরজের প্রথম ২ রাকাতে কিরাত সশব্দে (সূরা ফাতিহা + অন্য সূরা) এবং ৩য় রাকাতে চুপিচুপি শুধু সূরা ফাতিহা পড়া হয়। ৩য় রাকাত শেষে পূর্ণ বৈঠক (আত্তাহিয়্যাতু, দরুদ, দোয়া) করে সালাম ফেরাতে হয়।",
                "First 2 Rak'ats of Maghrib Fard are recited aloud (Fatihah + Surah); the 3rd Rak'at is silent (Fatihah only), ending with full sitting and Salam.",
                "يُجهر بالقراءة في الركعتين الأوليين وتُسرّ الفاتحة في الثالثة."
            ),
            hadithRef = LocalizedText("সহিহ বুখারি ৫৫৯, ৭৬৩; সহিহ মুসলিম ৭২৮; আল-হিদায়াহ", "Sahih al-Bukhari 559, 763; Muslim 728; Al-Hidayah", "البخاري ٥٥٩، ٧٦٣؛ مسلم ٧٢٨")
        ),
        buildDailyPrayer(
            id = "isha",
            title = LocalizedText("এশার নামাজ", "Isha Prayer", "صلاة العشاء"),
            shortIntro = LocalizedText(
                "রাতের প্রধান নামাজ এশা। হানাফি ফিকহে এশায় ৪ সুন্নত (গাইরে মুয়াক্কাদাহ), ৪ ফরজ, ২ সুন্নতে মুয়াক্কাদাহ, ২ নফল এবং এরপর ৩ রাকাত বিতর ওয়াজিব ও ২ নফল পড়া হয়।",
                "Night prayer: 4 Sunnah (recommended), 4 Fard, 2 Sunnah Mu'akkadah, 2 Nafl, followed by 3 Rak'at Witr (Wajib in Hanafi Fiqh) and 2 Nafl.",
                "صلاة العشاء: ٤ سنة غير مؤكدة + ٤ فرض + ٢ سنة مؤكدة + ٢ نفل + ٣ وتر."
            ),
            totalRakats = LocalizedText("মোট ১৭ রাকাত (বিতরসহ): ৪ সুন্নত + ৪ ফরজ + ২ সুন্নত + ২ নফল + ৩ বিতর + ২ নফল", "Total 17 Rak'ats (with Witr): 4 Sunnah + 4 Fard + 2 Sunnah + 2 Nafl + 3 Witr + 2 Nafl", "١٧ ركعة بالوتر"),
            timeWindow = LocalizedText("সন্ধ্যার লাল/সাদা আভা অদৃশ্য হওয়া থেকে সুবহে সাদিকের পূর্ব পর্যন্ত (মধ্যরাতের আগে আদায় উত্তম)।", "From end of twilight until before dawn (best prayed before midnight).", "من مغيب الشفق إلى الفجر الصادق، وتأخيرها إلى ثلث الليل أو نصفه أفضل ما لم يشق."),
            niyyah = LocalizedText(
                "অন্তরে এশার ৪ রাকাত ফরজের নিয়ত রাখুন। ২য় রাকাতে প্রথম বৈঠকে আত্তাহিয়্যাতু পড়ে ৩য় ও ৪র্থ রাকাত আদায় করে পূর্ণ বৈঠক শেষে সালাম ফেরান।",
                "Hold heart intention for 4 Fard of Isha. Sit after 2nd Rak'at for Attahiyyat, complete 3rd & 4th Rak'at, and end with Salam.",
                "النية في القلب لصلاة العشاء، والتشهد الأول بعد الركعة الثانية."
            ),
            recitationNote = LocalizedText(
                "এশার ফরজের প্রথম ২ রাকাতে কিরাত সশব্দে (সূরা ফাতিহা + অন্য সূরা) এবং শেষ ২ রাকাতে চুপিচুপি শুধু সূরা ফাতিহা পড়া হয়। এশার পর ৩ রাকাত বিতর নামাজ (হানাফি মতে ওয়াজিব) আদায় করা হয়।",
                "First 2 Rak'ats of Isha Fard are aloud; last 2 Rak'ats are silent (Fatihah only). Followed by Sunnah/Nafl and Witr prayer.",
                "يُجهر في الركعتين الأوليين وتُسرّ القراءة في الأخريين، ثم تُصلّى السنة والوتر."
            ),
            hadithRef = LocalizedText("সহিহ বুখারি ৫৬৯, ৭৬৫; সহিহ মুসলিম ৬৩৮, ৭২৮; আল-হিদায়াহ", "Sahih al-Bukhari 569, 765; Muslim 638, 728; Al-Hidayah", "البخاري ٥٦٩؛ مسلم ٦٣٨")
        )
    )

    private fun buildDailyPrayer(
        id: String,
        title: LocalizedText,
        shortIntro: LocalizedText,
        totalRakats: LocalizedText,
        timeWindow: LocalizedText,
        niyyah: LocalizedText,
        recitationNote: LocalizedText,
        hadithRef: LocalizedText
    ): PrayerGuideDetail {
        val metaSahih = ReligiousMeta(
            sourceReference = hadithRef,
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = id,
            title = title,
            shortIntro = shortIntro,
            totalRakatsAndType = totalRakats,
            timeWindow = timeWindow,
            preparation = LocalizedText(
                "পবিত্র অজু থাকা, শরীর ও পোশাক পাক-পবিত্র হওয়া, সতর ঢাকা (পুরুষের নাভি থেকে হাঁটুর নিচ পর্যন্ত; নারীর মুখমণ্ডল ও হাতের কবজি বাদে সম্পূর্ণ শরীর), কিবলামুখী হয়ে জায়নামাজে দাঁড়ানো।",
                "Ensure valid Wudu, clean body/clothes/place, proper Awrah coverage, and stand facing the Qibla calmly.",
                "الطهارة بالوضوء، وستر العورة، واستقبال القبلة بقلب خاشع."
            ),
            niyyahGuidance = niyyah,
            madhabOverview = LocalizedText(
                "হানাফি ও শাফেয়ি পার্থক্য: হানাফি মাজহাবে তাকবিরে তাহরিমায় হাত তুলে নাভির নিচে বাঁধা হয়, ইমামের পেছনে চুপ থাকা হয়, 'আমিন' আস্তে বলা হয় এবং রুকুতে যাওয়া-ওঠায় রফউল ইয়াদাইন করা হয় না। শাফেয়ি মাজহাবে হাত বুকের নিচে/উপরে বাঁধা হয়, 'আমিন' জোরে বলা হয়, ইমামের পেছনেও সূরা ফাতিহা পড়া ফরজ এবং রুকুর সময় রফউল ইয়াদাইন সুন্নত। উভয় পদ্ধতিই সুন্নাহ-ভিত্তিক ও সম্মানিত।",
                "Hanafi vs Shafi'i: Hanafi folds hands below navel, says Amin softly, recites silently behind Imam without Raf' al-Yadayn at Ruku. Shafi'i folds higher, says Amin aloud, recites Fatihah behind Imam, and performs Raf' al-Yadayn. Both are established valid schools.",
                "الحنفية: وضع اليدين تحت السرة والإسرار بالتأمين • الشافعية: رفع اليدين عند الركوع وقراءة الفاتحة خلف الإمام والجهر بالتأمين."
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. কিবলামুখী হয়ে দাঁড়ানো ও নিয়ত", "1. Stand Facing Qibla & Niyyah", "١. القيام واستقبال القبلة والنية"),
                    pose = PrayerPoseType.STANDING,
                    explanation = LocalizedText(
                        "${niyyah.bn}\nদুই পায়ের মাঝে প্রায় চার আঙুল পরিমাণ স্বাভাবিকভাবে ফাঁক রেখে সোজা দাঁড়ান এবং সিজদার স্থানে দৃষ্টি রাখুন।",
                        "${niyyah.en}\nStand upright facing the Qibla with eyes looking at the place of Sujud.",
                        "${niyyah.ar} والنظر إلى موضع السجود."
                    ),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. তাকবিরে তাহরিমা (আল্লাহু আকবার)", "2. Opening Takbir (Allahu Akbar)", "٢. تكبيرة الإحرام"),
                    pose = PrayerPoseType.TAKBIR,
                    explanation = LocalizedText(
                        "পুরুষগণ কানের লতি বরাবর (এবং নারীগণ কাঁধ বরাবর) দুই হাত তুলে আঙুলগুলো স্বাভাবিকভাবে খোলা ও কিবলামুখী রেখে “আল্লাহু আকবার” বলে নামাজ শুরু করবেন।",
                        "Raise both hands up to the earlobes (or shoulders for women / Shafi'i school) saying 'Allahu Akbar' to enter prayer.",
                        "ارفع اليدين حذو الأذنين أو المنكبين وقل: «الله أكبر»."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir),
                    madhabNote = LocalizedText(
                        "হানাফি: পুরুষ কানের লতি বরাবর ও নারী কাঁধ বরাবর • শাফেয়ি: কাঁধ বরাবর বা কান বরাবর",
                        "Hanafi: Earlobes for men, shoulders for women • Shafi'i: Shoulders or ears",
                        "الحنفية: حذو الأذنين للرجل والمنكبين للمرأة • الشافعية: حذو المنكبين"
                    ),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. হাত বাঁধা, সানা ও কিরাত", "3. Fold Hands, Sana & Recitation", "٣. وضع اليدين والاستفتاح والقراءة"),
                    pose = PrayerPoseType.HANDS_FOLDED,
                    explanation = LocalizedText(
                        "তাকবিরের পর ডান হাত বাম হাতের ওপর রেখে (হানাফি মতে পুরুষ নাভির নিচে, নারী বুকের ওপর; শাফেয়ি মতে নাভির ওপর বুকের নিচে) হাত বাঁধুন। প্রথমে সানা, তারপর আউজুবিল্লাহ ও বিসমিল্লাহ পড়ে সূরা ফাতিহা এবং অন্য একটি সূরা বা অন্তত ছোট তিন আয়াত পাঠ করুন।\n\n${recitationNote.bn}",
                        "Place right hand over left, recite Sana, Ta'awwudh, Bismillah, Surah Al-Fatihah and another Surah.\n\n${recitationNote.en}",
                        "ضع اليمنى على اليسرى، واقرأ الاستفتاح ثم الفاتحة وسورة."
                    ),
                    duas = listOf(PrayerCommonDuas.sana, PrayerCommonDuas.fatihah, PrayerCommonDuas.surahIkhlas),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 4,
                    title = LocalizedText("৪. রুকু করা", "4. Ruku (Bowing)", "٤. الركوع"),
                    pose = PrayerPoseType.RUKU,
                    explanation = LocalizedText(
                        "“আল্লাহু আকবার” বলে রুকুতে যান। দুই হাত দিয়ে দুই হাঁটু শক্ত করে ধরুন (আঙুলগুলো ফাঁক করে রাখুন), পিঠ ও মাথা সম্পূর্ণ সমান্তরাল রাখুন এবং ৩, ৫ বা ৭ বার রুকুর তাসবিহ পড়ুন।",
                        "Say 'Allahu Akbar' and bow so your back is flat, gripping knees with fingers spread, and recite the Ruku Tasbih 3 times.",
                        "اركع قائلاً «الله أكبر» مع استواء الظهر وتمكين اليدين من الركبتين، وسبّح ثلاثاً."
                    ),
                    duas = listOf(PrayerCommonDuas.rukuTasbih),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 5,
                    title = LocalizedText("৫. রুকু থেকে সোজা হয়ে দাঁড়ানো (কওমা)", "5. Qawmah (Rising Upright)", "٥. الاعتدال من الركوع"),
                    pose = PrayerPoseType.QAWMAH,
                    explanation = LocalizedText(
                        "“সামিআল্লাহু লিমান হামিদাহ” বলে সম্পূর্ণ সোজা হয়ে দাঁড়ান (মুক্তাদি শুধু “রাব্বানা ওয়া লাকাল হামদ” বলবেন; একাকী নামাজি উভয়টি বলবেন)।",
                        "Rise completely upright saying 'Sami'Allahu liman hamidah' followed by 'Rabbana wa lakal-hamd'.",
                        "ارفع من الركوع قائلاً «سمع الله لمن حمده» ثم «ربنا ولك الحمد»."
                    ),
                    duas = listOf(PrayerCommonDuas.qawmahTasbih),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 6,
                    title = LocalizedText("৬. প্রথম সিজদা", "6. First Sujud (Prostration)", "٦. السجدة الأولى"),
                    pose = PrayerPoseType.SUJUD,
                    explanation = LocalizedText(
                        "“আল্লাহু আকবার” বলে সিজদায় যান। প্রথমে হাঁটু, তারপর হাত, তারপর নাক ও কপাল মাটিতে রাখুন (হানাফি মতে; শাফেয়ি মতে হাত আগে রাখা সুন্নত)। কপাল, নাক, দুই হাতের তালু, দুই হাঁটু ও উভয় পায়ের আঙুলের পেট জমিনে স্থির রেখে কমপক্ষে ৩ বার তাসবিহ পড়ুন।",
                        "Say 'Allahu Akbar' and prostrate on seven bones (forehead/nose, two palms, two knees, toes of both feet) and recite Sujud Tasbih 3 times.",
                        "اسجد على الأعضاء السبعة وسبّح «سبحان ربي الأعلى» ثلاث مرات."
                    ),
                    duas = listOf(PrayerCommonDuas.sujudTasbih),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 7,
                    title = LocalizedText("৭. দুই সিজদার মাঝখানে বসা ও দ্বিতীয় সিজদা", "7. Sitting Between Sujuds & Second Sujud", "٧. الجلوس بين السجدتين والسجدة الثانية"),
                    pose = PrayerPoseType.JALSA,
                    explanation = LocalizedText(
                        "“আল্লাহু আকবার” বলে মাথা তুলে স্থির হয়ে বসুন, “রাব্বিগফির লী” পড়ুন, এরপর আবার “আল্লাহু আকবার” বলে দ্বিতীয় সিজদা আদায় করুন এবং ১ম রাকাত সম্পন্ন করে ২য় রাকাতের জন্য দাঁড়ান।",
                        "Say 'Allahu Akbar', sit calmly reciting 'Rabbighfir li', then say 'Allahu Akbar' and perform the second Sujud.",
                        "اجلس مطمئناً بين السجدتين وقل «رب اغفر لي»، ثم اسجد السجدة الثانية."
                    ),
                    duas = listOf(PrayerCommonDuas.jalsaDua),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 8,
                    title = LocalizedText("৮. বৈঠক ও তাশাহহুদ (আত্তাহিয়্যাতু, দরুদ ও দোয়া)", "8. Sitting: Tashahhud, Durood & Dua", "٨. الجلوس للتشهد والصلاة الإبراهيمية"),
                    pose = PrayerPoseType.TASHAHHUD,
                    explanation = LocalizedText(
                        "দুই রাকাত পূর্ণ হলে বসে আত্তাহিয়্যাতু পড়ুন (‘আশহাদু আল্লা ইলাহা’ বলার সময় ডান হাতের শাহাদাত আঙুল উঁচু করে ‘ইল্লাল্লাহু’-তে নামানো বা নাড়ানো সুন্নত)। ৩ বা ৪ রাকাত নামাজের ১ম বৈঠকে শুধু আত্তাহিয়্যাতু পড়ে দাঁড়াবেন; আর শেষ বৈঠকে আত্তাহিয়্যাতু, দরুদ ইবরাহিম এবং দোয়ায়ে মাসুরা পাঠ করবেন।",
                        "After 2 Rak'ats, sit and recite Tashahhud (raising index finger during Shahadah). In a 3 or 4 Rak'at prayer, rise after Attahiyyat at the first sitting; in the final sitting, add Durood-e-Ibrahim and Dua before Salam.",
                        "اقرأ التشهد في الجلوس، وفي القعدة الأخيرة أتمّ الصلاة الإبراهيمية والدعاء."
                    ),
                    duas = listOf(PrayerCommonDuas.tashahhud, PrayerCommonDuas.duroodIbrahim, PrayerCommonDuas.duaMasurah),
                    meta = metaSahih
                ),
                PrayerStepItem(
                    stepNumber = 9,
                    title = LocalizedText("৯. সালাম ফিরিয়ে নামাজ শেষ করা", "9. Salam (Concluding the Prayer)", "٩. التسليم وختام الصلاة"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "দোয়ায়ে মাসুরা পাঠের পর প্রথমে ডান কাঁধের দিকে মুখ ঘুরিয়ে “আস-সালামু আলাইকুম ওয়া রাহমাতুল্লাহ” এবং এরপর বাম কাঁধের দিকে মুখ ঘুরিয়ে “আস-সালামু আলাইকুম ওয়া রাহমাতুল্লাহ” বলে নামাজ শেষ করুন।",
                        "Turn your head right saying 'As-salamu 'alaykum wa rahmatullah', then turn left saying the same to conclude prayer.",
                        "التفت يميناً ثم شمالاً قائلاً «السلام عليكم ورحمة الله»."
                    ),
                    duas = listOf(PrayerCommonDuas.salam),
                    meta = metaSahih
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("রুকু, কওমা, সিজদা ও দুই সিজদার মাঝখানে তাড়াহুড়ো না করে কমপক্ষে এক তাসবিহ পরিমাণ স্থির থাকা (তাদীলুল আরকান) ওয়াজিব/আবশ্যিক।", "Maintain calmness and pause (Tuma'ninah) in Ruku, standing, Sujud, and sitting (Sahih Bukhari 757).", "الطمانينة في الأركان ركن/واجب في الصلاة."),
                LocalizedText("নামাজের মধ্যে এদিক-ওদিক তাকানো, কাপড় নিয়ে খেলা বা অহেতুক নড়াচড়া থেকে বিরত থাকুন।", "Keep gaze at the place of Sujud and avoid unnecessary movement.", "الخشوع وتجنب الالتفات والحركة الزائدة."),
                LocalizedText("সালাম ফেরানোর পর মাসনুন জিকির (আস্তাগফিরুল্লাহ ৩ বার, আয়াতুল কুরসি, সুবহানাল্লাহ ৩৩, আলহামদুলিল্লাহ ৩৩, আল্লাহু আকবার ৩৪) পড়া সুন্নত।", "After Salam, recite Istighfar 3x, Ayat al-Kursi, and Tasbih Fatimi (Muslim 591, 597).", "الأذكار المسنونة بعد السلام.")
            ),
            meta = metaSahih
        )
    }

    fun findById(id: String): PrayerGuideDetail? {
        return fiveDailyPrayers.firstOrNull { it.id == id }
            ?: SpecialPrayerCatalog.specialPrayers.firstOrNull { it.id == id }
    }

    fun allPrayers(): List<PrayerGuideDetail> = fiveDailyPrayers + SpecialPrayerCatalog.specialPrayers
}
