package com.example.data.verified

import com.example.data.model.IslamicArticleItem
import com.example.data.model.RuqyahItem

object RuqyahAndArticlesCatalog {
    val ruqyahItems: List<RuqyahItem> = listOf(
        RuqyahItem(
            id = "ruqyah_fatihah",
            titleBn = "সূরা আল-ফাতিহা (শ্রেষ্ঠ আরোগ্য ও রুকইয়াহ)",
            titleEn = "Surah Al-Fatihah (The Greatest Healing Surah)",
            titleAr = "سورة الفاتحة",
            arabic = "بِسْمِ اللَّهِ الرَّحْمَٰنِ الرَّحِيمِ ۝ الْحَمْدُ لِلَّهِ رَبِّ الْعَالَمِينَ ۝ الرَّحْمَٰنِ الرَّحِيمِ ۝ مَالِكِ يَوْمِ الدِّينِ ۝ إِيَّاكَ نَعْبُدُ وَإِيَّاكَ نَسْتَعِينُ ۝ اهْدِنَا الصِّرَاطَ الْمُسْتَقِيمَ ۝ صِرَاطَ الَّذِينَ أَنْعَمْتَ عَلَيْهِمْ غَيْرِ الْمَغْضُوبِ عَلَيْهِمْ وَلَا الضَّالِّينَ",
            transliterationBn = "বিসমিল্লাহির রাহমানির রাহীম... (১-৭ নং আয়াত সম্পূর্ণ)।",
            transliterationEn = "Bismillahir-Rahmanir-Rahim... (Surah 1:1-7).",
            translationBn = "সকল প্রশংসা আল্লাহর, যিনি জগতসমূহের রব। আমরা কেবল আপনারই ইবাদত করি ও সাহায্য চাই। (সহীহ বুখারী ২২৭৬: সাহাবী আবু সাঈদ খুদরী রা. সূরা ফাতিহা দিয়ে রুকইয়াহ করেছিলেন এবং রাসূলুল্লাহ ﷺ তা অনুমোদন করেন।)",
            translationEn = "All praise is for Allah, Lord of the worlds. It is You we worship and ask for help. (Sahih al-Bukhari 2276)",
            reference = "Quran 1:1-7; Sahih al-Bukhari 2276, 5736",
            repeatHintBn = "৩ বার বা ৭ বার পড়ে ফুঁ দিন"
        ),
        RuqyahItem(
            id = "ruqyah_ayatul_kursi",
            titleBn = "আয়াতুল কুরসি (জ্বিন ও শয়তান থেকে সুরক্ষা)",
            titleEn = "Ayatul Kursi (Protection Against Harm & Devils)",
            titleAr = "آية الكرسي",
            arabic = "اللَّهُ لَا إِلَٰهَ إِلَّا هُوَ الْحَيُّ الْقَيُّومُ ۚ لَا تَأْخُذُهُ سِنَةٌ وَلَا نَوْمٌ ۚ لَّهُ مَا فِي السَّمَاوَاتِ وَمَا فِي الْأَرْضِ ۗ مَن ذَا الَّذِي يَشْفَعُ عِندَهُ إِلَّا بِإِذْنِهِ ۚ يَعْلَمُ مَا بَيْنَ أَيْدِيهِمْ وَمَا خَلْفَهُمْ ۖ وَلَا يُحِيطُونَ بِشَيْءٍ مِّنْ عِلْمِهِ إِلَّا بِمَا شَاءَ ۚ وَسِعَ كُرْسِيُّهُ السَّمَاوَاتِ وَالْأَرْضَ ۖ وَلَا يَئُودُهُ حِفْظُهُمَا ۚ وَهُوَ الْعَلِيُّ الْعَظِيمُ",
            transliterationBn = "আল্লাহু লা ইলাহা ইল্লা হুওয়াল হাইয়্যুল কাইয়্যূম, লা তা’খুযুহু সিনাতুও ওয়া লা নাওম...",
            transliterationEn = "Allahu la ilaha illa Huwal-Hayyul-Qayyum...",
            translationBn = "আল্লাহ—তিনি ছাড়া কোনো সত্য উপাস্য নেই। তিনি চিরঞ্জীব, সর্বসত্তার ধারক। ঘুমানোর পূর্বে এটি পাঠ করলে সকাল পর্যন্ত আল্লাহর পক্ষ থেকে একজন রক্ষক নিয়োজিত থাকেন।",
            translationEn = "Allah - there is no deity except Him, the Ever-Living, Sustainer of existence. Reciting it before sleep brings a guardian from Allah until morning.",
            reference = "Quran 2:255; Sahih al-Bukhari 2311",
            repeatHintBn = "সকাল-সন্ধ্যা ও ঘুমানোর আগে ১ বার"
        ),
        RuqyahItem(
            id = "ruqyah_three_quls",
            titleBn = "তিন কুল (ইখলাস, ফালাক, নাস — বদনজর ও জাদু থেকে রক্ষা)",
            titleEn = "Al-Mu'awwidhat (Surahs 112, 113, 114)",
            titleAr = "المعوذات (الإخلاص والفلق والناس)",
            arabic = "قُلْ هُوَ اللَّهُ أَحَدٌ ۝ قُلْ أَعُوذُ بِرَبِّ الْفَلَقِ ۝ قُلْ أَعُوذُ بِرَبِّ النَّاسِ",
            transliterationBn = "কুল হুওয়াল্লাহু আহাদ... / কুল আউযু বিরাব্বিল ফালাক... / কুল আউযু বিরাব্বিন নাস...",
            transliterationEn = "Qul Huwallahu Ahad... / Qul a'udhu bi-Rabbil-falaq... / Qul a'udhu bi-Rabbin-nas...",
            translationBn = "রাসূলুল্লাহ ﷺ ঘুমানোর পূর্বে এবং অসুস্থ হলে এই তিন সূরা পড়ে দুই হাতে ফুঁ দিয়ে মাথা ও শরীরে মুছে নিতেন এবং সকাল-সন্ধ্যায় ৩ বার করে পাঠ করার নির্দেশ দিয়েছেন।",
            translationEn = "The Prophet (peace be upon him) used to recite these three surahs, blow into his palms, and wipe over his body before sleeping and when unwell.",
            reference = "Sahih al-Bukhari 5017, Abu Dawud 5082 (Sahih)",
            repeatHintBn = "প্রতিটি ৩ বার করে"
        ),
        RuqyahItem(
            id = "ruqyah_shifa_dua",
            titleBn = "আরোগ্য লাভের মাসনুন রুকইয়াহ দোয়া",
            titleEn = "Prophetic Ruqyah Supplication for Healing",
            titleAr = "أذهب البأس رب الناس",
            arabic = "أَذْهِبِ الْبَأْسَ رَبَّ النَّاسِ، اشْفِ وَأَنْتَ الشَّافِي، لَا شِفَاءَ إِلَّا شِفَاؤُكَ، شِفَاءً لَا يُغَادِرُ سَقَمًا",
            transliterationBn = "আযহিবিল বা'সা রাব্বান-নাস, ইশফি ওয়া আনতাশ-শাফী, লা শিফাআ ইল্লা শিফাউকা, শিফাআল লা ইউগাদিরু সাকামা।",
            transliterationEn = "Adhhibil-ba'sa Rabban-nas, ishfi wa Antash-Shafi, la shifa'a illa shifa'uk, shifa'an la yughadiru saqama.",
            translationBn = "হে মানুষের রব! কষ্ট দূর করে দিন, আরোগ্য দান করুন; আপনিই একমাত্র আরোগ্যদাতা। আপনার আরোগ্য ছাড়া কোনো আরোগ্য নেই—এমন আরোগ্য দান করুন যা কোনো রোগ অবশিষ্ট রাখে না।",
            translationEn = "Remove the harm, O Lord of mankind, and heal; You are the Healer. There is no healing except Your healing—a healing that leaves no illness behind.",
            reference = "Sahih al-Bukhari 5743, Sahih Muslim 2191",
            repeatHintBn = "৩ বার বা ৭ বার"
        ),
        RuqyahItem(
            id = "ruqyah_jibril",
            titleBn = "হিংসা ও বদনজর থেকে জিবরীল (আ.)-এর রুকইয়াহ",
            titleEn = "Ruqyah Recited by Angel Jibril for the Prophet",
            titleAr = "بسم الله أرقيك",
            arabic = "بِسْمِ اللَّهِ أَرْقِيكَ، مِنْ كُلِّ شَيْءٍ يُؤْذِيكَ، مِنْ شَرِّ كُلِّ نَفْسٍ أَوْ عَيْنِ حَاسِدٍ، اللَّهُ يَشْفِيكَ، بِسْمِ اللَّهِ أَرْقِيكَ",
            transliterationBn = "বিসমিল্লাহি আরকীকা, মিন কুল্লি শাইয়িন ইউযীকা, মিন শাররি কুল্লি নাফসিন আও আইনি হাসিদিন, আল্লাহু ইয়াশফীকা, বিসমিল্লাহি আরকীকা।",
            transliterationEn = "Bismillahi arqik, min kulli shay'in yu'dhik, min sharri kulli nafsin aw 'ayni hasidin, Allahu yashfik, bismillahi arqik.",
            translationBn = "আল্লাহর নামে আমি আপনাকে ঝাড়ফুঁক করছি—সব কষ্টদায়ক বিষয় থেকে, প্রত্যেক আত্মা ও হিংসুক চোখের অনিষ্ট থেকে; আল্লাহ আপনাকে সুস্থতা দিন, আল্লাহর নামে আমি আপনাকে ঝাড়ফুঁক করছি।",
            translationEn = "In the name of Allah I perform Ruqyah for you from everything that harms you, from the evil of every soul or envious eye. May Allah heal you.",
            reference = "Sahih Muslim 2186",
            repeatHintBn = "৩ বার"
        ),
        RuqyahItem(
            id = "ruqyah_children_protection",
            titleBn = "সন্তান ও নিজেকে রক্ষার দোয়া (হাসান-হুসাইন রা.-এর জন্য)",
            titleEn = "Prophetic Protection for Children & Family",
            titleAr = "أعيذكما بكلمات الله التامة",
            arabic = "أُعِيذُكُمَا بِكَلِمَاتِ اللَّهِ التَّامَّةِ مِنْ كُلِّ شَيْطَانٍ وَهَامَّةٍ، وَمِنْ كُلِّ عَيْنٍ لَامَّةٍ",
            transliterationBn = "উঈযুকুমা বিকালিমাতিল্লাহিত তাম্মাতি মিন কুল্লি শাইতানিও ওয়া হাম্মাহ, ওয়া মিন কুল্লি আইনিন লাম্মাহ।",
            transliterationEn = "U'idhukuma bi-kalimatillahit-tammati min kulli shaytanin wa hammah, wa min kulli 'aynin lammah.",
            translationBn = "আমি তোমাদের উভয়কে আল্লাহর পরিপূর্ণ বাণীগুলোর আশ্রয়ে দিচ্ছি—প্রত্যেক শয়তান, বিষাক্ত প্রাণী এবং প্রত্যেক ক্ষতিকর বদনজর থেকে। (একজনের জন্য বললে: উঈযুকা / উঈযুকি)।",
            translationEn = "I seek protection for you in the perfect words of Allah from every devil, poisonous creature, and every evil eye.",
            reference = "Sahih al-Bukhari 3371",
            repeatHintBn = "সকাল-সন্ধ্যা ও ঘুমানোর আগে"
        )
    )

    val articles: List<IslamicArticleItem> = listOf(
        IslamicArticleItem(
            id = "art_khushu_salah",
            categoryBn = "সালাত ও আত্মশুদ্ধি",
            categoryEn = "Prayer & Spirituality",
            titleBn = "নামাজে মনোযোগ (খুশু) অর্জনের ৭টি কার্যকর উপায়",
            titleEn = "7 Practical Ways to Achieve Khushu (Focus) in Salah",
            summaryBn = "অন্তরের উপস্থিতি ছাড়া নামাজ প্রাণহীন দেহের মতো। কুরআন ও সুন্নাহর আলোকে খুশু বৃদ্ধির বাস্তব উপায়।",
            summaryEn = "Practical Sunnah steps to overcome distractions and experience tranquility in daily prayers.",
            bodyBn = "আল্লাহ তাআলা সফল মুমিনদের প্রথম গুণ হিসেবে বলেছেন: 'নিশ্চয়ই সফল হয়েছে সেই মুমিনগণ, যারা নিজেদের সালাতে বিনয়ী ও মনোযোগী (খুশুশীল)।' (সূরা মুমিনুন ২৩:১-২)\n\n" +
                "১. উত্তমরূপে অজু করা: ঠান্ডা মাথায় সুন্নাহ অনুযায়ী অজু করলে শয়তানের ওয়াসওয়াসা দূর হয় এবং মন নামাজের জন্য প্রস্তুত হয়।\n" +
                "২. আযানের পর পরই প্রস্তুতি নেওয়া: কাজের চাপে শেষ মুহূর্ত পর্যন্ত অপেক্ষা না করে আযানের জবাব দিয়ে নামাজে দাঁড়ানো।\n" +
                "৩. তিলাওয়াত ও তাসবিহের অর্থ বোঝা: সূরা ফাতিহা এবং রুকু-সিজদার ছোট তাসবিহগুলোর অর্থ অন্তরে অনুধাবন করা।\n" +
                "৪. ধীরস্থিরতা (তুমআনীনা) বজায় রাখা: রুকু থেকে সোজা হয়ে দাঁড়ানো এবং দুই সিজদার মাঝে স্থির হয়ে বসা। তাড়াহুড়ো নামাজের প্রাণ নষ্ট করে।\n" +
                "৫. সিজদার স্থানে দৃষ্টি রাখা: এদিক-ওদিক বা আকাশের দিকে না তাকিয়ে সিজদার জায়গায় নজর রাখা (হানাফি ও অধিকাংশ ফকিহদের মতে; মালিকী মতে সামনের দিকে)।\n" +
                "৬. বিদায়ী নামাজের অনুভূতি: হাদিসে এসেছে, 'এভাবে সালাত আদায় করো যেন এটিই তোমার জীবনের শেষ সালাত।' (ইবনে মাজাহ ৪১৭১, হাসান)।\n" +
                "৭. ফরজ নামাজের পর তাওবা ও যিকির: সালাম ফিরিয়ে ৩ বার আস্তাগফিরুল্লাহ বলা নামাজের ত্রুটি পূরণের অন্যতম মাধ্যম।",
            bodyEn = "Allah states: 'Successful indeed are the believers who are humble and focused in their prayers.' (Quran 23:1-2).\n\n1. Perform Wudu calmly.\n2. Prepare soon after Adhan.\n3. Reflect on the meanings of Al-Fatihah and Tasbih.\n4. Maintain stillness (Tuma'ninah) in Ruku and Sujud.\n5. Keep your gaze on the place of prostration.\n6. Pray as if it is your farewell prayer (Ibn Majah 4171).\n7. Seek forgiveness after Salam.",
            references = "Quran 23:1-2; Sahih al-Bukhari 757; Sunan Ibn Majah 4171",
            readMinutes = 4
        ),
        IslamicArticleItem(
            id = "art_taqwa_ramadan",
            categoryBn = "তাকওয়া ও সিয়াম",
            categoryEn = "Taqwa & Fasting",
            titleBn = "সিয়ামের মূল উদ্দেশ্য: অন্তরে তাকওয়া ও চরিত্র গঠন",
            titleEn = "The Core Purpose of Fasting: Cultivating Taqwa",
            summaryBn = "রোজা কেবল পানাহার বর্জন নয়—জিহ্বা, চোখ ও আচরণকে পাপ থেকে সংযত রাখার প্রশিক্ষণ।",
            summaryEn = "How fasting trains self-restraint, sincerity, and compassion beyond abstaining from food.",
            bodyBn = "আল্লাহ তাআলা বলেন: 'তোমাদের ওপর সিয়াম ফরজ করা হয়েছে যাতে তোমরা তাকওয়া অর্জন করতে পারো।' (সূরা বাকারা ২:১৮৩)\n\n" +
                "তাকওয়া অর্থ হলো আল্লাহর ভয় ও ভালোবাসায় তাঁর নির্দেশ পালন করা এবং নিষিদ্ধ কাজ থেকে বেঁচে থাকা। গোপনে কেউ না দেখলেও রোজাদার পানি পান করেন না—কারণ তিনি বিশ্বাস করেন আল্লাহ তাঁকে দেখছেন। এই 'মুরাকাবা' বা আল্লাহর দৃষ্টিতে থাকার অনুভূতিই রোজার সবচেয়ে বড় শিক্ষা।\n\n" +
                "নবী কারীম ﷺ সতর্ক করে বলেছেন: 'যে ব্যক্তি মিথ্যা কথা ও মন্দ কাজ পরিত্যাগ করল না, তার পানাহার ত্যাগ করায় আল্লাহর কোনো প্রয়োজন নেই।' (সহীহ বুখারী ১৯০৩)।\n\n" +
                "তাই রোজার পাশাপাশি গীবত, মিথ্যা, রাগ নিয়ন্ত্রণ, মা-বাবার খেদমত এবং দরিদ্রদের প্রতি দানশীলতা বাড়ানোই প্রকৃত সাফল্য।",
            bodyEn = "Fasting builds Muraqabah—awareness that Allah watches us in private and public (Quran 2:183). The Prophet (peace be upon him) taught that whoever does not abandon false speech and harmful actions, Allah has no need for them leaving food and drink (Sahih al-Bukhari 1903).",
            references = "Quran 2:183; Sahih al-Bukhari 1903, 1904",
            readMinutes = 3
        ),
        IslamicArticleItem(
            id = "art_dua_etiquette",
            categoryBn = "দোয়া ও আমল",
            categoryEn = "Supplication Etiquette",
            titleBn = "দোয়া কবুলের সুন্নাহ আদব ও বিশেষ সময়সমূহ",
            titleEn = "Sunnah Etiquettes & Best Times for Accepted Dua",
            summaryBn = "দোয়া ইবাদতের মূল। কখন ও কীভাবে দোয়া করলে কবুলের সম্ভাবনা সবচেয়ে বেশি হয়?",
            summaryEn = "Prophetic guidelines on praising Allah, sending Salawat, and choosing blessed times for Dua.",
            bodyBn = "রাসূলুল্লাহ ﷺ বলেছেন: 'দোয়াই হলো ইবাদত।' (তিরমিযি ৩৩৭২, সহীহ)।\n\nদোয়া কবুলের প্রধান আদবগুলো:\n" +
                "• হালাল উপার্জন: হালাল খাদ্য ও উপার্জন দোয়া কবুলের পূর্বশর্ত (সহীহ মুসলিম ১০১৫)।\n" +
                "• আল্লাহর প্রশংসা ও দরুদ দিয়ে শুরু ও শেষ করা: ফুদালা ইবনে উবাইদ (রা.) থেকে বর্ণিত, রাসূল ﷺ বলেছেন—তোমরা দোয়া করলে প্রথমে আল্লাহর হামদ ও প্রশংসা করবে, এরপর নবীর ওপর দরুদ পড়বে, তারপর যা চাইতে হয় চাইবে (তিরমিযি ৩৪৭৭, সহীহ)।\n" +
                "• পূর্ণ একিন ও একাগ্রতা: আল্লাহ অবশ্যই শুনছেন এবং কল্যাণ দেবেন—এই দৃঢ় বিশ্বাস রাখা।\n\nদোয়া কবুলের বিশেষ মুহূর্ত:\n" +
                "১. রাতের শেষ তৃতীয়াংশ (তাহাজ্জুদের সময়)\n২. আযান ও ইকামতের মধ্যবর্তী সময়\n৩. নামাজের সিজদায় থাকা অবস্থায়\n৪. জুমার দিনে আসর থেকে মাগরিবের মধ্যবর্তী বিশেষ মুহূর্ত\n৫. রোজাদারের ইফতারের মুহূর্ত ও বৃষ্টির সময়।",
            bodyEn = "Dua is the essence of worship (Tirmidhi 3372). Key etiquettes: halal livelihood (Sahih Muslim 1015), praising Allah and sending Salawat first (Tirmidhi 3477), and praying with certainty during Tahajjud, Sujud, between Adhan and Iqamah, and at Iftar.",
            references = "Sahih Muslim 1015; Jami` at-Tirmidhi 3372, 3477; Sahih al-Bukhari 1145",
            readMinutes = 4
        ),
        IslamicArticleItem(
            id = "art_istighfar_durood",
            categoryBn = "যিকির ও আত্মশুদ্ধি",
            categoryEn = "Dhikr & Repentance",
            titleBn = "ইস্তিগফার ও দরুদ শরীফের অসামান্য ফজিলত",
            titleEn = "Virtues of Regular Istighfar and Durood (Salawat)",
            summaryBn = "অল্প আমল অথচ ভারী সওয়াব—দৈনিক ১০০ বার ইস্তিগফার ও দরুদ জীবনের রিজিক ও প্রশান্তি আনে।",
            summaryEn = "How consistent seeking of forgiveness and Salawat bring peace, mercy, and ease in life.",
            bodyBn = "কুরআন ও সুন্নাহয় ইস্তিগফার (ক্ষমা প্রার্থনা) এবং দরুদ পাঠকে জীবনের সমস্ত সংকট মোচনের চাবিকাঠি বলা হয়েছে।\n\n" +
                "ইস্তিগফারের ফজিলত:\n• নূহ (আ.)-এর ভাষ্যে আল্লাহ বলেন: 'তোমরা তোমাদের রবের কাছে ক্ষমা চাও; নিশ্চয়ই তিনি অতি ক্ষমাশীল। তিনি তোমাদের জন্য প্রচুর বৃষ্টি বর্ষণ করবেন, ধন-সম্পদ ও সন্তান দিয়ে সাহায্য করবেন।' (সূরা নূহ ৭১:১০-১২)।\n" +
                "• রাসূলুল্লাহ ﷺ নিজেই দিনে ৭০ থেকে ১০০ বার ইস্তিগফার করতেন (সহীহ বুখারী ৬৩০৭, সহীহ মুসলিম ২৭০২)।\n\n" +
                "দরুদ শরীফের ফজিলত:\n• রাসূল ﷺ বলেছেন: 'যে ব্যক্তি আমার ওপর একবার দরুদ পাঠ করবে, আল্লাহ তার ওপর দশবার রহমত নাজিল করবেন, তার দশটি গুনাহ মাফ করবেন এবং দশটি মর্যাদা বাড়িয়ে দেবেন।' (নাসায়ী ১২৯৭, সহীহ Muslim ৪০৮)।",
            bodyEn = "Prophet Muhammad (peace be upon him) sought forgiveness 70 to 100 times daily (Sahih al-Bukhari 6307, Muslim 2702). Sending one Salawat brings ten blessings from Allah and removes ten sins (Sahih Muslim 408).",
            references = "Quran 71:10-12; Sahih al-Bukhari 6307; Sahih Muslim 408, 2702",
            readMinutes = 3
        ),
        IslamicArticleItem(
            id = "art_parents_rights",
            categoryBn = "আখলাক ও পরিবার",
            categoryEn = "Character & Family",
            titleBn = "মাতা-পিতার প্রতি সদাচরণ ও আত্মীয়তার সম্পর্ক রক্ষা",
            titleEn = "Honoring Parents & Maintaining Kinship Ties",
            summaryBn = "আল্লাহর ইবাদতের পরপরই কুরআনে মাতা-পিতার প্রতি উত্তম আচরণের নির্দেশ এসেছে।",
            summaryEn = "Quranic and Prophetic emphasis on kindness to parents and family bonds.",
            bodyBn = "আল্লাহ তাআলা নির্দেশ দিয়েছেন: 'তোমার রব আদেশ দিয়েছেন যে, তোমরা তিনি ছাড়া অন্য কারো ইবাদত করবে না এবং মাতা-পিতার প্রতি সদ্ব্যবহার করবে। তাঁদের একজন বা উভয়েই যদি তোমার জীবদ্দশায় বার্ধক্যে উপনীত হন, তবে তাঁদেরকে উফ পর্যন্ত বলবে না এবং তাঁদের সাথে ধমক দিয়ে কথা বলবে না।' (সূরা বনী ইসরাঈল ১৭:২৩)\n\n" +
                "এক সাহাবী জিজ্ঞাসা করলেন: 'আল্লাহর কাছে সবচেয়ে প্রিয় আমল কোনটি?' নবী ﷺ বললেন: 'সময়মতো সালাত আদায় করা।' সাহাবী বললেন, 'তারপর কোনটি?' তিনি বললেন: 'মাতা-পিতার সাথে সদ্ব্যবহার।' (সহীহ বুখারী ৫২৭)।\n\n" +
                "মাতা-পিতা বেঁচে থাকলে তাঁদের খেদমত, আর ইন্তেকাল করলে তাঁদের জন্য নিয়মিত দোয়া, সাদকায়ে জারিয়া ও তাঁদের বন্ধু-আত্মীয়দের সম্মান করা সন্তানের ওপর পবিত্র দায়িত্ব।",
            bodyEn = "Immediately after commanding exclusive worship of Allah, the Quran commands kindness and humility toward parents (Quran 17:23-24). After timely prayer, kindness to parents is among the most beloved deeds to Allah (Sahih al-Bukhari 527).",
            references = "Quran 17:23-24; Sahih al-Bukhari 527",
            readMinutes = 3
        )
    )
}
