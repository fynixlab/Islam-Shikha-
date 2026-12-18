package com.example.data.verified

object CompanionHistoryLongPages {

    fun lengthFor(storyId: String): StoryLengthType = when (storyId) {
        "sahaba_abubakr", "sahaba_umar", "sahaba_salman", "sahaba_bilal",
        "sahabiyat_khadijah", "sahabiyat_umm_sulaym",
        "history_badr_victory", "history_quran_compilation" -> StoryLengthType.LONG

        "sahaba_uthman", "sahaba_ali", "sahaba_abu_hurairah",
        "sahabiyat_aisha", "sahabiyat_fatimah", "sahabiyat_asma", "sahabiyat_umm_umarah",
        "history_brotherhood_masjid", "history_charter_madinah",
        "history_qibla_change", "history_musab_daawah" -> StoryLengthType.MEDIUM

        else -> StoryLengthType.SHORT
    }

    fun pagesFor(storyId: String): List<StoryPage> = map[storyId].orEmpty()

    private val map: Map<String, List<StoryPage>> = mapOf(
        "sahaba_abubakr" to listOf(
            StoryPage(
                pageTitleBn = "১. নিঃশর্ত ঈমান ও নির্যাতিতদের মুক্তিদান",
                pageTitleEn = "1. Unhesitating Faith & Freeing the Oppressed",
                contentBn = "প্রাপ্তবয়স্ক পুরুষদের মধ্যে সর্বপ্রথম ইসলাম গ্রহণ করেছিলেন হযরত আবু বকর (রা.)। রাসূলুল্লাহ ﷺ নিজেও সাক্ষ্য দিয়েছেন: 'আমি যাকেই ইসলামের দাওয়াত দিয়েছি তার মধ্যে কিছু দ্বিধা ছিল, একমাত্র আবু বকর ছাড়া—সে বিন্দুমাত্র দ্বিধা করেনি।' (সীরাতে ইবনে হিশাম)।\n\nমক্কায় যখন অসহায় ক্রীতদাস মুসলিমদের ওপর অত্যাচার চলছিল, তখন তিনি নিজের বিপুল সম্পদ ব্যয় করে বিলাল (রা.), আমির ইবনে ফুহাইরাসহ সাতজন নির্যাতিত দাস-দাসীকে কিনে আজাদ করে দিয়েছিলেন (ইবনে হিশাম ও বুখারি)।",
                contentEn = "Abu Bakr (RA) was the first adult man to embrace Islam without a moment's hesitation. When helpless enslaved Muslims were tortured in Makkah, he spent his personal wealth purchasing and freeing believers including Bilal (RA) and Amir ibn Fuhayrah."
            ),
            StoryPage(
                pageTitleBn = "২. হিজরত, দানশীলতা ও নবীজি ﷺ-এর প্রশংসা",
                pageTitleEn = "2. Companion in Hijrah & Unmatched Generosity",
                contentBn = "হিজরতের কঠিন রাতে রাসূলুল্লাহ ﷺ তাঁকেই সফরসঙ্গী হিসেবে নির্বাচন করেন, যা কুরআনে 'গুহায় দুইজনের দ্বিতীয়জন' হিসেবে অমর হয়ে আছে (সূরা আত-তাওবা ৯:৪০)। তাবুকের অভিযানের সময় নবীজি ﷺ দান করার আহ্বান জানালে আবু বকর (রা.) ঘরে থাকা সমস্ত সম্পদ নিয়ে আসেন এবং প্রশ্নের উত্তরে বলেন: 'আমি পরিবারের জন্য আল্লাহ ও তাঁর রাসূলকেই রেখে এসেছি।' (তিরমিযী ৩৬৭৫)।\n\nনবীজি ﷺ বলেছেন: 'সাহচর্য ও সম্পদ দ্বারা আমাকে সবচেয়ে বেশি উপকৃত করেছেন আবু বকর।' (বুখারি ৩৬৫৪)।",
                contentEn = "Chosen as the Prophet's sole companion in Cave Thawr (Quran 9:40), Abu Bakr (RA) continually gave for Allah's sake—at Tabuk donating all he possessed while leaving 'Allah and His Messenger' for his family (Tirmidhi 3675). The Prophet ﷺ affirmed no one aided him more in companionship and wealth than Abu Bakr (Bukhari 3654)."
            ),
            StoryPage(
                pageTitleBn = "৩. রাসূলুল্লাহ ﷺ-এর ওফাত ও মদিনায় শোকের ঝড়",
                pageTitleEn = "3. Grief in Madinah at the Prophet's Passing",
                contentBn = "১১ হিজরির রবিউল আউয়াল মাসে রাসূলুল্লাহ ﷺ ইন্তেকাল করলে গোটা মদিনায় যেন আকাশ ভেঙে পড়ল। প্রবল শোক ও বিহ্বলতায় উমর ইবনুল খাত্তাব (রা.)-সহ বহু সাহাবী বিশ্বাসই করতে পারছিলেন না যে নবীজি ﷺ ইন্তেকাল করেছেন (সহিহ বুখারি ১২৪১ ও ৩৬৬৭)। কেউ দাঁড়িয়ে পড়তে পারছিলেন না, পুরো মসজিদ স্তব্ধ হয়ে গিয়েছিল।",
                contentEn = "When the Prophet ﷺ passed away in Rabi' al-Awwal 11 AH, grief overwhelmed Madinah so deeply that even Umar (RA) could not bring himself to accept the news, and Companions stood stunned in Masjid an-Nabawi (Bukhari 1241, 3667)."
            ),
            StoryPage(
                pageTitleBn = "৪. ঐতিহাসিক ভাষণ ও উম্মাহকে ঐক্যবদ্ধ করা",
                pageTitleEn = "4. Historic Address & Steadying the Ummah",
                contentBn = "সংবাদ পেয়ে আবু বকর (রা.) ঘোড়ায় চড়ে দ্রুত মসজিদে এসে নবীজি ﷺ-এর কক্ষের কাপড় সরিয়ে তাঁর পবিত্র কপালে চুম্বন করে অশ্রুসিক্ত চোখে বললেন: 'জীবনেও আপনি পবিত্র ছিলেন, মৃত্যুতেও পবিত্র।' অতঃপর মসজিদে সমবেত লোকদের সামনে ঐতিহাসিক ঘোষণা দিলেন:\n\n'সাবধান! তোমাদের মধ্যে যে মুহাম্মাদের ইবাদত করত, জেনে রাখো মুহাম্মাদ ﷺ ইন্তেকাল করেছেন। আর যে আল্লাহর ইবাদত করে, নিশ্চয়ই আল্লাহ চিরঞ্জীব—তিনি কখনো মৃত্যুবরণ করেন না।' অতঃপর সূরা আলে ইমরানের ১৪৪ নম্বর আয়াত তিলাওয়াত করলে সাহাবীদের হুঁশ ফিরে আসে এবং উম্মাহ ঐক্যবদ্ধভাবে দ্বীনের পথে অটল থাকে (সহিহ বুখারি ১২৪১, ৩৬৬৭ ও ৪৪৫৪)।",
                contentEn = "Arriving swiftly, Abu Bakr (RA) kissed the Prophet's forehead with tears, then stepped before the stunned congregation and declared: 'Whoever worshipped Muhammad, Muhammad has died; whoever worships Allah, Allah is Ever-Living and never dies,' reciting Quran 3:144 (Bukhari 1241, 3667, 4454)—anchoring the entire Ummah back upon Tawhid."
            )
        ),

        "sahaba_umar" to listOf(
            StoryPage(
                pageTitleBn = "১. নবীজি ﷺ-এর দোয়া ও ইসলাম গ্রহণ",
                pageTitleEn = "1. Prophetic Dua & Embracing Islam",
                contentBn = "নবুয়তের প্রাথমিক বছরগুলোতে উমর ইবনুল খাত্তাব (রা.) ইসলামের কঠোর বিরোধী ছিলেন। তাঁর সাহস ও নেতৃত্বগুণ দেখে রাসূলুল্লাহ ﷺ দোয়া করেছিলেন: 'হে আল্লাহ! উমর ইবনুল খাত্তাব অথবা আমর ইবনে হিশামের (আবু জাহল) মধ্যে যে আপনার কাছে অধিক প্রিয়, তার মাধ্যমে ইসলামকে শক্তিশালী করুন।' (তিরমিযী ৩৬৮১, সহিহ)।\n\nআল্লাহ উমর (রা.)-কে কবুল করলেন; বোনের বাড়িতে সূরা ত্বা-হার আয়াত শুনে তাঁর হৃদয় বিগলিত হয় এবং তিনি রাসূলুল্লাহ ﷺ-এর দরবারে উপস্থিত হয়ে ইসলাম গ্রহণ করেন।",
                contentEn = "During the early Makkan years, the Prophet ﷺ prayed: 'O Allah, strengthen Islam with whichever of these two men is dearer to You: Umar ibn al-Khattab or Amr ibn Hisham' (Tirmidhi 3681). Allah guided Umar (RA), whose heart melted upon hearing Surah Ta-Ha and who hurried to declare faith before the Prophet ﷺ."
            ),
            StoryPage(
                pageTitleBn = "২. কাবা প্রাঙ্গণে প্রকাশ্য নামাজের সূচনা",
                pageTitleEn = "2. Open Prayer at the Sacred Ka'bah",
                contentBn = "উমর (রা.)-এর ইসলাম গ্রহণের আগে মুসলমানরা দারুল আরকামে গোপনে নামাজ পড়তেন; কাবা প্রাঙ্গণে প্রকাশ্যে নামাজ আদায় করা ছিল অসম্ভবপ্রায়। আবদুল্লাহ ইবনে মাসউদ (রা.) সাক্ষ্য দিয়েছেন:\n\n'উমর (রা.) ইসলাম গ্রহণ করার পর থেকে আমরা সর্বদা সম্মান ও শক্তি অনুভব করেছি। আগে আমরা কাবার চত্বরে নামাজ পড়তে পারতাম না—যতক্ষণ না উমর মুসলিম হয়ে কুরাইশদের সামনে দাঁড়িয়ে গেলেন!' (সহিহ বুখারি ৩৬৮৪ ও ৩৮৬৩)।",
                contentEn = "Before Umar's conversion, Muslims worshipped quietly in Dar al-Arqam. Abdullah ibn Mas'ud (RA) testified: 'We remained in honor and strength from the very day Umar accepted Islam—before him, we could not even pray openly beside the Ka'bah' (Bukhari 3684, 3863)."
            ),
            StoryPage(
                pageTitleBn = "৩. 'মুহাদ্দাস' প্রজ্ঞা ও ওহির সাথে সাদৃশ্য",
                pageTitleEn = "3. Divinely Guided Discernment",
                contentBn = "সহিহ বুখারিতে (৩৬৮৯) রাসূলুল্লাহ ﷺ বলেছেন: 'পূর্ববর্তী উম্মতদের মধ্যে এমন মানুষ থাকতেন যাঁদেরকে আল্লাহর পক্ষ থেকে প্রজ্ঞা ও সত্য-অনুপ্রেরণা (মুহাদ্দাস) দেওয়া হতো; আমার উম্মতের মধ্যে তেমন কেউ থাকলে সে হলো উমর।' মাকামে ইবরাহিমে নামাজ আদায়, পর্দার বিধান ও মদ নিষিদ্ধের মতো কয়েকটি বিষয়ে উমর (রা.)-এর আন্তরিক আকাঙ্ক্ষার সাথে কুরআনের আয়াতের সাদৃশ্য ঘটেছিল (সহিহ বুখারি ৪০২)।",
                contentEn = "The Prophet ﷺ praised his clarity in Sahih al-Bukhari (3689): 'Among nations before you were people granted inspired discernment—if there is one in my Ummah, it is Umar.' On multiple occasions—such as praying at Maqam Ibrahim—verses of revelation aligned with Umar's heartfelt hopes (Bukhari 402)."
            ),
            StoryPage(
                pageTitleBn = "৪. খিলাফতে ইনসাফ, বিনয় ও আদর্শ",
                pageTitleEn = "4. Humble Justice as Caliph",
                contentBn = "খলিফা হওয়ার পরও উমর (রা.) রাজপ্রাসাদ বানাননি, দেহরক্ষী রাখেননি এবং তালিযুক্ত সাধারণ জামা পরতেন। এক রাতের পাহারায় ক্ষুধার্ত পরিবারের কান্না শুনে তিনি নিজে পিঠে আটার বস্তা বয়ে নিয়ে তাঁদের জন্য খাবার রান্না করে দিয়েছিলেন (আল-বিদায়াহ ও তাবাকাত সূত্রে প্রতিষ্ঠিত)। তাঁর জীবন প্রমাণ করে—ক্ষমতা যত বাড়ে, মুমিনের আল্লাহভীতি ও ন্যায়বিচার তত বৃদ্ধি পাওয়া উচিত।",
                contentEn = "As Caliph over vast lands, Umar (RA) lived simply in patched garments without bodyguards, personally inspecting Madinah's streets by night to relieve the hungry—embodying justice paired with intense fear of Allah."
            )
        ),

        "sahaba_uthman" to listOf(
            StoryPage(
                pageTitleBn = "১. প্রথম সারির ঈমান ও হিজরতের ত্যাগ",
                pageTitleEn = "1. Early Faith & Twice-Honored Migration",
                contentBn = "আবু বকর (রা.)-এর দাওয়াতে একদম প্রথম দিকেই ইসলাম গ্রহণ করেন উসমান ইবনে আফফান (রা.)। ধনী ও সম্ভ্রান্ত ব্যবসায়ী হওয়া সত্ত্বেও ঈমানের কারণে নিজ চাচার হাতে নির্যাতিত হন। পরপর রাসূলুল্লাহ ﷺ-এর দুই কন্যা রুকাইয়্যা ও উম্মে কুলসুম (রা.)-এর সাথে বিবাহ হওয়ায় তিনি 'যুন-নূরাইন' (দুই আলোর অধিকারী) উপাধিতে ভূষিত হন (সহিহ বুখারি সূত্রে)।",
                contentEn = "Among the earliest believers via Abu Bakr (RA), Uthman (RA) endured family persecution despite high noble standing. Married successively to two daughters of the Prophet ﷺ, Ruqayyah and Umm Kulthum (RA), he earned the title 'Dhun-Nurayn' (Possessor of Two Lights)."
            ),
            StoryPage(
                pageTitleBn = "২. বি‘রে রুমা ক্রয় ও তাবুকের ব্যয়বহন",
                pageTitleEn = "2. Purchasing Well of Rumah & Outfitting Tabuk",
                contentBn = "মদিনায় হিজরতের পর বিশুদ্ধ পানির তীব্র অভাব দেখা দিলে রাসূলুল্লাহ ﷺ জান্নাতের সুসংবাদ দিয়ে বললেন: 'কে বি‘রে রুমা কূপটি কিনে মুসলমানদের কল্যাণে উন্মুক্ত করে দেবে?' উসমান (রা.) সাথে সাথে নিজ অর্থে কূপটি কিনে সকলের জন্য ওয়াকফ করে দেন (সহিহ বুখারি ২৭৭৮)।\n\nতাবুকের দুর্ভিক্ষময় অভিযানেও তিনি শত শত উট, ঘোড়া ও স্বর্ণমুদ্রা আল্লাহর পথে ব্যয় করেন; তখন নবীজি ﷺ খুশি হয়ে দোয়া করেন (তিরমিযী ৩৭০১)।",
                contentEn = "When fresh water ran scarce in Madinah, Uthman (RA) bought the Well of Rumah with his own funds and endowed it freely for the public (Bukhari 2778). During the hard Tabuk campaign, he outfitted the army with hundreds of camels and funds (Tirmidhi 3701)."
            ),
            StoryPage(
                pageTitleBn = "৩. যে লজ্জাশীলতায় ফেরেশতারাও সম্মান দেখাতেন",
                pageTitleEn = "3. Modesty Honored Even by Angels",
                contentBn = "ধন-সম্পদের পাশাপাশি উসমান (রা.)-এর চরিত্রের সবচেয়ে বড় ভূষণ ছিল তাঁর গভীর লজ্জাশীলতা (হায়া)। আয়েশা (রা.) বর্ণনা করেন, একদিন নবীজি ﷺ উসমান (রা.)-এর আসার খবর শুনে নিজের পোশাক ঠিক করে বসে বললেন:\n\n'আমি কি সেই ব্যক্তির সামনে লজ্জা করব না, যাঁর সামনে ফেরেশতারাও লজ্জাবোধ করেন?' (সহিহ মুসলিম ২৪০১)। কুরআন সংকলনে তাঁর খিলাফতের অবদান আজও সমগ্র বিশ্বকে এক মুসহাফে ঐক্যবদ্ধ রেখেছে।",
                contentEn = "Alongside immense generosity, Uthman (RA) embodied rare modesty. Aisha (RA) reported the Prophet ﷺ adjusting his garment upon Uthman's arrival and saying: 'Should I not feel shy before a man before whom even the angels feel shy?' (Muslim 2401)."
            )
        ),

        "sahaba_ali" to listOf(
            StoryPage(
                pageTitleBn = "১. নবীগৃহে শৈশব ও কিশোর বয়সে ঈমান",
                pageTitleEn = "1. Raised in the Prophet's Home",
                contentBn = "আলী ইবনে আবি তালিব (রা.) শৈশব থেকেই রাসূলুল্লাহ ﷺ-এর অভিভাবকত্বে প্রতিপালিত হয়েছিলেন। ফলে নবুয়তের শুরুতেই কিশোরদের মধ্যে সর্বপ্রথম তিনি ইসলাম গ্রহণ করেন। হিজরতের ভয়াবহ রাতে যখন শত্রুরা ঘর ঘিরে রেখেছিল, তখন তিনি নিজের জীবনের ঝুঁকি নিয়ে নবীজি ﷺ-এর বিছানায় শুয়ে থেকে মক্কাবাসীর গচ্ছিত আমানত ফিরিয়ে দেওয়ার দায়িত্ব পালন করেন (সীরাতে ইবনে হিশাম ও প্রামাণ্য সিরাত)।",
                contentEn = "Raised inside the Prophet's own household, Ali (RA) became the first youth to accept Islam. On the night of Hijrah, he bravely slept in the Prophet's bed to ensure all Makkans' entrusted valuables were safely returned before joining the Prophet in Madinah."
            ),
            StoryPage(
                pageTitleBn = "২. খায়বারের পতাকা ও অলৌকিক আরোগ্য",
                pageTitleEn = "2. The Banner of Khaybar & Instant Healing",
                contentBn = "৭ম হিজরিতে খায়বারের দুর্গ জয়ের সময় রাসূলুল্লাহ ﷺ ঘোষণা দিলেন: 'আগামীকাল আমি এমন এক ব্যক্তির হাতে পতাকা দেব, যাঁর মাধ্যমে আল্লাহ বিজয় দান করবেন; যিনি আল্লাহ ও তাঁর রাসূলকে ভালোবাসেন এবং আল্লাহ ও তাঁর রাসূলও তাঁকে ভালোবাসেন।' পরদিন আলী (রা.)-কে ডাকা হলে জানা গেল তিনি তীব্র চক্ষুরোগে ভুগছেন।\n\nনবীজি ﷺ তাঁর চোখে হাত বুলিয়ে দোয়া করলে চোখ সাথে সাথে সুস্থ হয়ে গেল (সহিহ বুখারি ৩০০৯, ৪২১০; মুসলিম ২৪০৬)।",
                contentEn = "At Khaybar, the Prophet ﷺ promised to give the banner to one who loves Allah and His Messenger and is loved by them. Summoned despite painful eye inflammation, Ali (RA) was healed instantly when the Prophet ﷺ applied saliva and supplicated (Bukhari 3009, 4210; Muslim 2406)."
            ),
            StoryPage(
                pageTitleBn = "৩. যুদ্ধের আগে দাওয়াত ও হেদায়েতের মূল্য",
                pageTitleEn = "3. Guiding One Soul Outweighs Worldly Wealth",
                contentBn = "পতাকা হাতে দিয়ে নবীজি ﷺ আলী (রা.)-কে চিরন্তন মূলনীতি শেখালেন: 'ধীরস্থিরভাবে এগিয়ে গিয়ে প্রথমে তাদেরকে ইসলামের দাওয়াত দাও এবং আল্লাহর হক সম্পর্কে জানাও।'\n\nঅতঃপর বললেন: 'আল্লাহর কসম! তোমার মাধ্যমে আল্লাহ যদি একজন মানুষকেও হেদায়েত দান করেন, তবে তা তোমার জন্য মূল্যবান লাল উটের (তৎকালীন শ্রেষ্ঠ সম্পদের) মালিক হওয়ার চেয়েও উত্তম।' (বুখারি ৩০০৯)।",
                contentEn = "Handing him the banner, the Prophet ﷺ taught the higher goal: advance calmly, invite them first to Islam, for 'by Allah, if Allah guides even one man through you, it is better for you than red camels' (Bukhari 3009)."
            )
        ),

        "sahaba_abu_hurairah" to listOf(
            StoryPage(
                pageTitleBn = "১. দরিদ্র অথচ ইলমের পিপাসু জীবন",
                pageTitleEn = "1. Choosing Knowledge Over Commerce",
                contentBn = "৭ম হিজরিতে খায়বারের সময় ইসলাম গ্রহণ করার পর আবু হুরায়রা (রা.) মাত্র তিন-চার বছর রাসূলুল্লাহ ﷺ-এর সান্নিধ্য পান, অথচ তিনি উম্মতের মধ্যে সর্বাধিক ৫,৩৭৪টি হাদিস সংরক্ষণ করেন! কেউ প্রশ্ন করলে তিনি নিজেই বলতেন: 'মুহাজির ভাইয়েরা বাজারে ব্যবসা করতেন আর আনসার ভাইয়েরা কৃষিকাজে ব্যস্ত থাকতেন; আর আমি কেবল পেটের খোরাক জোগাড় করে সারাক্ষণ নবীজি ﷺ-এর সাথেই পড়ে থাকতাম।' (সহিহ বুখারি ১১৮)।",
                contentEn = "Embracing Islam around 7 AH, Abu Hurairah (RA) spent just a few years with the Prophet ﷺ yet preserved more Hadith than any other Companion. He explained: while others traded or farmed, he stayed constantly at the Prophet's side, content with simple sustenance (Bukhari 118)."
            ),
            StoryPage(
                pageTitleBn = "২. ক্ষুধার কষ্ট ও মসজিদে নববীর সুফফা",
                pageTitleEn = "2. Suffering Hunger as a Student of Suffah",
                contentBn = "ইলম অর্জনের নেশায় আবু হুরায়রা (রা.) মসজিদে নববীর সুফফায় থাকতেন। অনেক সময় অনাহারে ও ক্ষুধার তীব্রতায় তিনি পেটে পাথর বেঁধে রাখতেন কিংবা রাস্তার পাশে মূর্ছা যেতেন—তবুও দুনিয়ার লোভে নবীজি ﷺ-এর মজলিস ছাড়েননি (সহিহ বুখারি ৬৪৫২ ও ৫৩৭৫)।",
                contentEn = "Living among the poor scholars of As-Suffah, Abu Hurairah endured days of severe hunger—sometimes collapsing from exhaustion rather than miss the Prophet's gatherings of knowledge (Bukhari 6452)."
            ),
            StoryPage(
                pageTitleBn = "৩. চাদর বিছিয়ে দোয়া ও অবিশ্বাস্য স্মৃতিশক্তি",
                pageTitleEn = "3. Blessed Memory Through Prophetic Dua",
                contentBn = "একবার তিনি আরজ করলেন: 'হে আল্লাহর রাসূল! আমি আপনার কাছ থেকে অনেক হাদিস শুনি কিন্তু ভুলে যাই।' নবীজি ﷺ বললেন: 'তোমার চাদর বিছিয়ে দাও।' তিনি চাদর বিছালে নবীজি ﷺ হাত দিয়ে দোয়ার ভঙ্গিতে মুষ্টি ভরে চাদরে রেখে বললেন: 'এটি বুকের সাথে চেপে ধরো।'\n\nআবু হুরায়রা (রা.) বলেন: 'আমি তা বুকে জড়িয়ে ধরলাম—এরপর থেকে আজ পর্যন্ত কোনো হাদিসই আমি আর ভুলিনি!' (সহিহ বুখারি ১১৯; মুসলিম ২৪৯২)।",
                contentEn = "When he complained of forgetting narrations, the Prophet ﷺ asked him to spread out his cloak, scooped his hands into it while supplicating, and told him to press it to his chest. Abu Hurairah testified: 'From that day onward, I never forgot anything I heard' (Bukhari 119; Muslim 2492)."
            )
        ),

        "sahaba_salman" to listOf(
            StoryPage(
                pageTitleBn = "১. পারস্যের প্রাচুর্য ছেড়ে সত্যের খোঁজে যাত্রা",
                pageTitleEn = "1. Leaving Comfort in Persia to Seek Truth",
                contentBn = "সালমান আল-ফারসি (রা.) পারস্যের ইসফাহানের এক ধনী অগ্নিপূজক জমিদারের সন্তান ছিলেন। বাবার আদরে ঘরের ভেতর বন্দির মতো বড় হলেও একটি গির্জায় মানুষের প্রার্থনা দেখে তাঁর মনে এক স্রষ্টার প্রতি আকর্ষণ জন্মাল। অগ্নিপূজার অসারতা বুঝতে পেরে তিনি বাবার প্রাসাদ ত্যাগ করে সিরিয়ার উদ্দেশ্যে বের হয়ে পড়েন (মুসনাদ আহমদ ২৩৭৩৭; হাসান সনদ ও প্রামাণ্য সিরাত)।",
                contentEn = "Born to a wealthy Zoroastrian landholder near Isfahan, young Salman (RA) felt empty worshipping fire. Moved upon witnessing Christian prayer, he left his father's luxury to travel westward in search of authentic divine guidance (Musnad Ahmad 23737)."
            ),
            StoryPage(
                pageTitleBn = "২. কয়েকজন সৎ পণ্ডিতের সঙ্গ ও শেষ নবীর নিদর্শন",
                pageTitleEn = "2. Monks Foretell the Final Prophet",
                contentBn = "তিনি একের পর এক মওসিল, নাসিবিন ও আম্মুরিয়ার ধর্মনিষ্ঠ আলেমদের সেবায় জীবন কাটান। সর্বশেষ আম্মুরিয়ার পাদরি মৃত্যুর আগে জানালেন যে আর কোনো সত্যনিষ্ঠ অনুসারী নেই, তবে খেজুর বাগান ঘেরা এক আরব শহরে ইবরাহিম (আ.)-এর দ্বীনসহ শেষ নবীর আবির্ভাব ঘনিয়ে এসেছে। তিনটি নিদর্শন বলে দিলেন: তিনি সাদকা খাবেন না, হাদিয়া গ্রহণ করবেন এবং তাঁর দুই কাঁধের মাঝে নবুয়তের মোহর থাকবে।",
                contentEn = "Serving devout teachers in Mosul, Nisibis, and Amorium, his final dying mentor foretold the imminent rise of a Prophet reviving Ibrahim's faith in a land of date palms between volcanic hills—recognized by accepting gifts, refusing charity, and bearing the Seal of Prophethood."
            ),
            StoryPage(
                pageTitleBn = "৩. দাসত্বের কষ্ট ও মদিনায় নিদর্শন যাচাই",
                pageTitleEn = "3. Hardship of Slavery & Verifying the Signs",
                contentBn = "মদিনাগামী এক আরব বণিক দলের সাথে চুক্তি করলেও বিশ্বাসঘাতকতা করে তারা সালমান (রা.)-কে মদিনায় দাস হিসেবে বিক্রি করে দেয়। একদিন খেজুর বাগানে কাজ করার সময় শুনলেন মদিনায় এক নবী হিজরত করে এসেছেন!\n\nকৌশল করে একবার খাবার নিয়ে গিয়ে বললেন 'এটি সদকা'—নবীজি ﷺ নিজে খেলেন না, সাহাবীদের দিলেন। পরের দিন আবার খাবার নিয়ে বললেন 'এটি হাদিয়া'—নবীজি ﷺ নিজেও খেলেন ও সবাইকে দিলেন। অতঃপর জানাজায় পিছনে দাঁড়িয়ে কাঁধের মাঝে মোহরে নবুয়ত দেখে কান্নায় ভেঙে পড়ে ইসলাম গ্রহণ করেন। নবীজি ﷺ ও সাহাবীদের সহযোগিতায় তিনি দাসত্ব থেকে মুক্ত হন।",
                contentEn = "Betrayed and sold into slavery in Madinah, Salman overheard news of the Prophet's arrival while atop a palm tree. Testing the first gift as charity (Sadaqah), the Prophet ﷺ left it to his Companions; the next day as a gift (Hadiyyah), he ate of it. Seeing the Seal of Prophethood between his shoulders, Salman wept and embraced Islam."
            ),
            StoryPage(
                pageTitleBn = "৪. খন্দক যুদ্ধের মহাপরামর্শ ও 'সালমান আমাদের পরিবার'",
                pageTitleEn = "4. Strategy of the Trench at Khandaq",
                contentBn = "৫ম হিজরিতে ১০,০০০ শত্রুসৈন্য মদিনা আক্রমণে এগিয়ে এলে রাসূলুল্লাহ ﷺ সাহাবীদের সাথে পরামর্শ (শূরা) করলেন। তখন সালমান (রা.) পারস্যের রণকৌশল থেকে বললেন: 'হে আল্লাহর রাসূল! আমাদের দেশে শত্রু ঘেরাও করলে আমরা চারপাশে গভীর পরিখা (খন্দক) খনন করতাম।' (প্রামাণ্য সিরাত ও বুখারি ৪১০১-৪১০২)।\n\nনবীজি ﷺ আনন্দের সাথে পরামর্শটি গ্রহণ করেন এবং স্বয়ং সাহাবীদের সাথে মাটি কেটে পরিখা খনন করেন—যে পরিখা পার হতে না পেরে শত্রুরা পরাজিত হয়ে ফিরে যায়।",
                contentEn = "In 5 AH, when 10,000 confederate forces marched on Madinah, Salman (RA) suggested digging a defensive trench along the exposed northern perimeter—a Persian defense unknown to Arab warfare (Bukhari 4101-4102). Adopting it enthusiastically, the Prophet ﷺ labored alongside his Companions, thwarting the siege."
            ),
            StoryPage(
                pageTitleBn = "৫. ঈমানদার জ্ঞানান্বেষীদের জন্য মর্যাদার সুসংবাদ",
                pageTitleEn = "5. Prophetic Honor for Seekers of Truth",
                contentBn = "সালমান (রা.)-এর নিষ্ঠা ও প্রজ্ঞায় খুশি হয়ে রাসূলুল্লাহ ﷺ বলেছিলেন: 'সালমান আমাদের আহলে বাইত (পরিবারের) অন্তর্ভুক্ত।' আর সূরা জুমুআ প্রসঙ্গে সাহাবীগণ জিজ্ঞেস করলে নবীজি ﷺ সালমান (রা.)-এর কাঁধে হাত রেখে বলেছিলেন: 'ঈমান যদি সুরাইয়া নক্ষত্রের কাছেও চলে যায়, তবে এদের মধ্যকার (পারস্য বংশীয়) মানুষ তা অর্জন করে আনবে।' (সহিহ বুখারি ৪৮৯৭, মুসলিম ২৫৪৬)।",
                contentEn = "The Prophet ﷺ honored him saying Salman belonged to his own household, and resting his hand on Salman (RA) declared that even if faith rose to the Pleiades, men from among his people would reach and attain it (Bukhari 4897; Muslim 2546)."
            )
        ),

        "sahaba_bilal" to listOf(
            StoryPage(
                pageTitleBn = "১. 'আহাদ, আহাদ' — উত্তপ্ত বালুতে অটল ঈমান",
                pageTitleEn = "1. 'Ahad, Ahad!' Under Scorching Torture",
                contentBn = "হাবশা (আবিসিনিয়া) বংশোদ্ভূত হযরত বিলাল ইবনে রাবাহ (রা.) মক্কার উমাইয়া ইবনে খালাফের ক্রীতদাস ছিলেন। ইসলাম গ্রহণের অপরাধে উমাইয়া তাঁকে প্রখর মধ্যাহ্নের তপ্ত বালুতে চিৎ করে শুইয়ে বুকের ওপর বিশাল পাথর চাপা দিয়ে রাখত এবং বলত মুহাম্মাদের দ্বীন ত্যাগ করে লাত-উজ্জার উপাসনা করতে।\n\nশ্বাসরুদ্ধকর যন্ত্রণার মধ্যেও বিলাল (রা.)-এর ঠোঁট থেকে কেবল একটিই ধ্বনি বের হতো—'আহাদ, আহাদ' (আল্লাহ এক, এক)! (সীরাতে ইবনে হিশাম ও মুসনাদ আহমদ)।",
                contentEn = "Enslaved in Makkah under Umayyah ibn Khalaf, Bilal (RA) was dragged onto scorching desert sands at midday with a crushing boulder placed on his chest to force him to recant Islam.\n\nThrough agonizing torture, his lips repeated only two words: 'Ahad, Ahad! (Allah is One, One!)'"
            ),
            StoryPage(
                pageTitleBn = "২. আবু বকর (রা.)-এর মাধ্যমে মুক্তিলাভ",
                pageTitleEn = "2. Emancipation by Abu Bakr (RA)",
                contentBn = "একদিন এমন অমানবিক নির্যাতনের সময় আবু বকর সিদ্দিক (রা.) সে পথ দিয়ে যাচ্ছিলেন। তিনি ক্ষুব্ধ ও ব্যথিত হয়ে উমাইয়াকে বললেন: 'এই অসহায় মানুষটির ব্যাপারে কি তুমি আল্লাহকে ভয় করো না?' অতঃপর তিনি চড়া মূল্য পরিশোধ করে বিলাল (রা.)-কে কিনে এনে আল্লাহর সন্তুষ্টির জন্য চিরতরে মুক্ত করে দেন (সহিহ বুখারি ৩৭৫৪ সূত্রে)।",
                contentEn = "Witnessing the cruelty, Abu Bakr (RA) rebuked Umayyah for lacking fear of Allah, paid a steep price on the spot, and freed Bilal (RA) purely for Allah's sake (Bukhari 3754)."
            ),
            StoryPage(
                pageTitleBn = "৩. ইসলামের প্রথম মুয়াজ্জিন ও মক্কা বিজয়",
                pageTitleEn = "3. Islam's First Mu'adhdhin & Atop the Ka'bah",
                contentBn = "মদিনায় মসজিদে নববী নির্মিত হওয়ার পর নামাজের ডাকের (আজান) প্রচলন হলে রাসূলুল্লাহ ﷺ তাঁর সুমধুর ও দরদী কণ্ঠের জন্য বিলাল (রা.)-কে ইসলামের প্রথম মুয়াজ্জিন মনোনীত করেন (সহিহ বুখারি ৬০৪)।\n\nযে মক্কায় তিনি নির্যাতিত ক্রীতদাস ছিলেন, ৮ম হিজরির মক্কা বিজয়ের দিনে সেই কাবা শরীফের ছাদে দাঁড়িয়ে তাঁর কণ্ঠেই উচ্চারিত হয়েছিল তাওহীদের প্রথম বিজয়-আজান! এ যেন ইসলামের সাম্যের চূড়ান্ত ঘোষণা।",
                contentEn = "When the Adhan was instituted in Madinah, the Prophet ﷺ chose Bilal (RA) as Islam's very first Mu'adhdhin (Bukhari 604). Years later at the Conquest of Makkah, the former slave climbed atop the Ka'bah itself to proclaim Tawhid over the city where he once suffered."
            ),
            StoryPage(
                pageTitleBn = "৪. জান্নাতে জুতার পদধ্বনি ও ওযুর আমল",
                pageTitleEn = "4. Footsteps in Paradise & Secret of Wudu",
                contentBn = "এক ফজরের নামাজের পর রাসূলুল্লাহ ﷺ স্নেহভরে জিজ্ঞেস করলেন: 'হে বিলাল! ইসলাম গ্রহণের পর তোমার করা কোন আমলটির ব্যাপারে তুমি সবচেয়ে বেশি আশাবাদী? কেননা আমি জান্নাতে আমার সামনে তোমার জুতার পদধ্বনি শুনতে পেয়েছি!'\n\nবিলাল (রা.) বিনয়ের সাথে বললেন: 'আমার কাছে এমন বিশেষ বড় আমল নেই; তবে দিন বা রাতের যেকোনো সময় আমি ওযু (পবিত্রতা) অর্জন করলে, সেই ওযু দিয়ে আল্লাহ আমার তকদিরে যতটুকু নির্ধারণ করেছেন ততটুকু (দুই রাকাত বা বেশি) নফল নামাজ পড়ি।' (সহিহ বুখারি ১১৪৯, মুসলিম ২৪৫৮)।",
                contentEn = "One morning after Fajr, the Prophet ﷺ asked Bilal (RA) which deed gave him greatest hope, saying: 'I heard the sound of your footsteps ahead of me in Paradise.' Bilal humbly replied that whenever he performed Wudu—by day or night—he prayed as much as Allah facilitated (Bukhari 1149, Muslim 2458)."
            )
        ),

        "sahabiyat_khadijah" to listOf(
            StoryPage(
                pageTitleBn = "১. আল-আমিন চরিত্রের স্বীকৃতি ও শুভ বিবাহ",
                pageTitleEn = "1. Honoring Truthfulness & Blessed Marriage",
                contentBn = "মক্কার সম্ভ্রান্ত, বুদ্ধিমতী ও ব্যবসায়ী নারী হযরত খাদিজা (রা.) জাহিলি যুগেও 'তাহিরা' (পবিত্রা) নামে পরিচিত ছিলেন। ব্যবসায়িক আমানতদারিতা ও উজ্জ্বল চরিত্র দেখে তিনি রাসূলুল্লাহ ﷺ-এর কাছে বিবাহের প্রস্তাব পাঠান এবং পঁচিশ বছর একসাথে সুখে-দুঃখে সংসার করেন। নবীজি ﷺ আজীবন তাঁর অনুপম ভালোবাসা স্মরণ করতেন (সহিহ বুখারি ৩৮১৬ ও ৩৮১৮)।",
                contentEn = "Noble, wise, and renowned in Makkah as At-Tahirah (the Pure), Khadijah (RA) recognized the Prophet's unmatched integrity through trade and proposed marriage. For twenty-five devoted years before and during prophethood, she was his truest confidante (Bukhari 3816, 3818)."
            ),
            StoryPage(
                pageTitleBn = "২. ওহির প্রথম রাত ও অটল ঈমান",
                pageTitleEn = "2. First Believer on the Night of Revelation",
                contentBn = "হেরা গুহা থেকে প্রথম ওহি পেয়ে রাসূলুল্লাহ ﷺ যখন ভীত-কম্পিত অবস্থায় বাড়ি ফেরেন, তখন তিনি দ্বিধা বা সন্দেহ করেননি; বরং দৃঢ় বিশ্বাস ও যুক্তি দিয়ে নবীজি ﷺ-এর মহান চরিত্রের সাক্ষ্য দিয়ে শান্তনা দেন এবং সর্বপ্রথম ইসলাম গ্রহণ করেন (সহিহ বুখারি ৩)। ওয়ারাকা ইবনে নওফেলের কাছে নিয়ে যাওয়ার প্রজ্ঞাময় পদক্ষেপও তিনিই নিয়েছিলেন।",
                contentEn = "When the Prophet ﷺ returned trembling from Cave Hira, Khadijah (RA) never wavered—steadying his heart with witness to his kindness to kin, the needy, and guests, becoming the very first believer in Islam (Bukhari 3)."
            ),
            StoryPage(
                pageTitleBn = "৩. শি‘বে আবি তালিবের অনাহার ও ত্যাগ",
                pageTitleEn = "3. Enduring Boycott for Allah's Sake",
                contentBn = "কুরাইশরা যখন মুসলিমদের সাথে সমস্ত ব্যবসা-বিয়ে-লেনদেন বয়কট করে শি‘বে আবি তালিবের উপত্যকায় দীর্ঘ তিন বছর অবরুদ্ধ করে রাখে, তখন মক্কার সবচেয়ে ধনী নারী হয়েও খাদিজা (রা.) নিজের সমস্ত সম্পদ দ্বীনের পথে ব্যয় করে ক্ষুধা ও কষ্ট মেনে নিয়ে নবীজি ﷺ-এর পাশে অবিচল থাকেন (সীরাতে ইবনে হিশাম)।",
                contentEn = "When Quraysh imposed a crushing three-year social and economic boycott in Shi'b Abi Talib, Makkah's wealthiest noblewoman sacrificed her fortune and endured hunger cheerfully beside the Prophet ﷺ."
            ),
            StoryPage(
                pageTitleBn = "৪. আল্লাহ ও জিবরীলের সালাম এবং মুক্তার প্রাসাদ",
                pageTitleEn = "4. Salam From Allah & Palace of Pearl",
                contentBn = "তাঁর এই অসীম ত্যাগের পুরস্কারস্বরূপ একদিন জিবরীল (আ.) এসে রাসূলুল্লাহ ﷺ-কে বললেন: 'এই যে খাদিজা খাদ্য-পানীয় নিয়ে আসছেন! তিনি এলে তাঁকে তাঁর রবের পক্ষ থেকে ও আমার পক্ষ থেকে সালাম জানাবেন এবং জান্নাতে একটি ফাঁপা মুক্তার প্রাসাদের সুসংবাদ দেবেন—যেখানে কোনো শোরগোল ও ক্লান্তি থাকবে না।' (সহিহ বুখারি ৩৮২০, মুসলিম ২৪৩২)।\n\nনবীজি ﷺ তাঁকে ও আসিয়া, মারইয়াম ও ফাতিমা (রা.)-কে সমগ্র পৃথিবীর শ্রেষ্ঠ নারী হিসেবে উল্লেখ করেছেন (বুখারি ৩৪৩২)।",
                contentEn = "In honor of her devotion, Jibril (AS) instructed the Prophet ﷺ to convey Salam from Allah and from himself to Khadijah (RA), giving glad tidings of a palace in Paradise of hollowed pearl with neither clamor nor fatigue (Bukhari 3820, Muslim 2432)."
            )
        ),

        "sahabiyat_aisha" to listOf(
            StoryPage(
                pageTitleBn = "১. নবীগৃহে ইলম ও ফিকহের গভীর চর্চা",
                pageTitleEn = "1. Deep Scholarship in the Prophet's Home",
                contentBn = "আবু বকর সিদ্দিক (রা.)-এর কন্যা হযরত আয়েশা (রা.) প্রখর মেধা ও স্মৃতিশক্তির অধিকারী ছিলেন। রাসূলুল্লাহ ﷺ-এর গৃহে ওহির অবতরণ ও পারিবারিক সুন্নাহ খুব কাছ থেকে দেখার সুযোগ পেয়ে তিনি ২,২১০টি হাদিস বর্ণনা করেন। বড় বড় সাহাবীরা জটিল মাসআলায় আটকে গেলে তাঁর কাছে জিজ্ঞেস করে সমাধান পেতেন (তিরমিযী ৩৮৮৩)।",
                contentEn = "Blessed with brilliant memory and insight, Aisha (RA) lived at the center of revelation and transmitted over 2,200 narrations. Senior Companions regularly consulted her whenever legal or spiritual questions seemed unclear (Tirmidhi 3883)."
            ),
            StoryPage(
                pageTitleBn = "২. লাইলাতুল কদরের দোয়া শিক্ষার প্রশ্ন",
                pageTitleEn = "2. Asking the Question That Gifted an Ummah",
                contentBn = "ইবাদতের প্রতি তাঁর আগ্রহ ছিল প্রবল। একবার তিনি রাসূলুল্লাহ ﷺ-কে জিজ্ঞেস করলেন: 'হে আল্লাহর রাসূল! আমি যদি জানতে পারি কোন রাতটি লাইলাতুল কদর, তবে সে রাতে আল্লাহর কাছে কী দোয়া করব?'\n\nনবীজি ﷺ তাঁকে শেখালেন: 'আল্লাহুম্মা ইন্নাকা আফুউউন তুহিব্বুল আফওয়া ফা‘ফু আন্নি—হে আল্লাহ! আপনি ক্ষমাশীল, ক্ষমা করতে ভালোবাসেন; অতএব আমাকে ক্ষমা করুন।' (তিরমিযী ৩৫১৩, সহিহ)।",
                contentEn = "Ever eager to learn worship, Aisha (RA) asked what supplication to make if she witnessed Laylatul Qadr. The Prophet ﷺ gifted the entire Ummah through her: 'O Allah, You are Pardoning and love to pardon, so pardon me' (Tirmidhi 3513)."
            ),
            StoryPage(
                pageTitleBn = "৩. দানশীলতা ও সাদাসিধে জীবন",
                pageTitleEn = "3. Generosity & Simple Living",
                contentBn = "ইতিহাস সাক্ষী, একসময় আয়েশা (রা.)-এর হাতে বহু সম্পদ ও দিরহাম এলেও তিনি সূর্য ডোবার আগেই অভাবীদের মাঝে সব বিলিয়ে দিতেন, অথচ নিজের ইফতারের জন্য ঘরে সামান্য রুটি-তেলটুকু রাখতেন—রোজা ভেঙে ভুলে নিজের জন্য কিছু না রাখার মতো ত্যাগও তিনি করেছেন (হিলয়াতুল আউলিয়া ও মুস্তাদরাক)।",
                contentEn = "Even when stipends and gifts reached thousands of dirhams, Aisha (RA) distributed everything to the needy before sunset, often keeping barely bread and oil for her own fast-breaking."
            )
        ),

        "sahabiyat_fatimah" to listOf(
            StoryPage(
                pageTitleBn = "১. নবীজি ﷺ-এর ভালোবাসা ও অনাড়ম্বর জীবন",
                pageTitleEn = "1. Beloved Daughter & Humble Life",
                contentBn = "হযরত ফাতিমা (রা.)-এর প্রতি রাসূলুল্লাহ ﷺ-এর স্নেহ ছিল অতুলনীয়—তিনি যখন আসতেন নবীজি ﷺ দাঁড়িয়ে হাত ধরে কপালে চুম্বন করে নিজের জায়গায় বসাতেন (আবু দাউদ ৫২১৭, সহিহ)। অথচ যাতা ঘুরিয়ে হাতে ফোসকা পড়ে যাওয়া সত্ত্বেও তিনি গৃহকর্মীর পরিবর্তে বাবার শেখানো 'সুবহানাল্লাহ ৩৩, আলহামদুলিল্লাহ ৩৩, আল্লাহু আকবার ৩৪' তাসবিহ পেয়ে সন্তুষ্ট ছিলেন (সহিহ বুখারি ৩৭০৫)।",
                contentEn = "Whenever Fatimah (RA) visited, the Prophet ﷺ stood, kissed her forehead, and seated her beside him (Abu Dawud 5217). When blisters formed from grinding grain, she accepted the nightly Tasbih of 33 SubhanAllah, 33 Alhamdulillah, and 34 Allahu Akbar as better than a servant (Bukhari 3705)."
            ),
            StoryPage(
                pageTitleBn = "২. বিদায়বেলায় গোপন কথা: কান্না ও হাসি",
                pageTitleEn = "2. The Whispered Secret: Tears & Smile",
                contentBn = "ওফাতের পূর্বের অসুস্থতায় নবীজি ﷺ ফাতিমা (রা.)-এর কানে কানে একটি কথা বললে তিনি কেঁদে ফেলেন, আর একটু পর দ্বিতীয় কথা বললে হেসে ওঠেন। পরে আয়েশা (রা.)-এর প্রশ্নের জবাবে তিনি জানান: প্রথমবার বাবা জানিয়েছিলেন এ রোগেই তাঁর ওফাত হবে, তাই কেঁদেছিলাম; দ্বিতীয়বার জানিয়েছেন তাঁর পরিবারের মধ্যে আমিই সর্বপ্রথম তাঁর সাথে মিলিত হব এবং জান্নাতের মুমিন নারীদের নেত্রী হব—তাই আনন্দিত হয়েছিলাম (সহিহ বুখারি ৩৬২৪, মুসলিম ২৪৫০)।",
                contentEn = "During the Prophet's final illness, he whispered twice to Fatimah (RA)—making her first weep, then smile. Later she shared that first he foretold his imminent passing, then comforted her that she would be first of his family to join him and leader of the women of Paradise (Bukhari 3624, Muslim 2450)."
            )
        ),

        "sahabiyat_asma" to listOf(
            StoryPage(
                pageTitleBn = "১. 'জাতুন নিতাকাইন' ও সাওর গুহায় খাদ্য সরবরাহ",
                pageTitleEn = "1. 'She of the Two Waistbands'",
                contentBn = "হিজরতের রাতে রাসূলুল্লাহ ﷺ ও আবু বকর (রা.) রওনা হওয়ার সময় সফরের খাদ্য ও পানির মশক বাঁধার মতো কোনো রশি পাওয়া যাচ্ছিল না। তখন বুদ্ধিমতী আসমা (রা.) নিজের কোমরবন্ধনী (নিতাক) মাঝখান থেকে ছিঁড়ে দুই ভাগ করে এক ভাগ দিয়ে খাবারের থলে বেঁধে দেন এবং অপর ভাগ নিজে পরেন। এজন্য তিনি 'জাতুন নিতাকাইন' (দুই কোমরবন্ধনীর অধিকারিণী) হিসেবে চিরস্মরণীয় সম্মান পান (সহিহ বুখারি ২৯৭৯, ৩৯০৭)।",
                contentEn = "Finding no rope to tie provisions for the Prophet ﷺ and her father on Hijrah night, Asma (RA) tore her own waistband in two—tying the pouch with one half and wearing the other, earning the lifelong honorific 'Dhat an-Nitaqayn' (Bukhari 2979, 3907)."
            ),
            StoryPage(
                pageTitleBn = "২. আবু জাহলের সামনে অটল সাহসিকতা",
                pageTitleEn = "2. Courage Under Intimidation",
                contentBn = "হিজরতের পর আবু জাহল দলবল নিয়ে আবু বকর (রা.)-এর বাড়িতে চড়াও হয়ে ক্রুদ্ধ স্বরে আসমা (রা.)-কে জিজ্ঞেস করল: 'তোর বাপ কোথায়?' আসমা (রা.) অবিচলভাবে উত্তর দিলেন: 'আল্লাহর কসম, আমি জানি না আমার পিতা কোথায়।' আবু জাহল ক্ষিপ্ত হয়ে তাঁকে প্রচণ্ড থাপ্পড় মারলেও তিনি নবীজি ﷺ ও পিতার গোপন অবস্থান প্রকাশ করেননি (সীরাতে ইবনে হিশাম)।",
                contentEn = "When Abu Jahl stormed Abu Bakr's home demanding where her father had gone, Asma (RA) stood fearless despite being struck violently, refusing to betray the cave's location."
            ),
            StoryPage(
                pageTitleBn = "৩. শতবর্ষেও সত্যনিষ্ঠা ও পিতামাতার প্রতি সদ্ব্যবহার",
                pageTitleEn = "3. Lifelong Integrity & Kinship",
                contentBn = "একবার তাঁর অমুসলিম মা মক্কা থেকে উপহার নিয়ে মদিনায় এলে আসমা (রা.) নবীজি ﷺ-কে জিজ্ঞেস করলেন: 'আমি কি মায়ের সাথে সদ্ব্যবহার ও সম্পর্ক বজায় রাখব?' রাসূলুল্লাহ ﷺ স্পষ্ট উত্তর দিলেন: 'হ্যাঁ, অবশ্যই তোমার মায়ের সাথে সুসম্পর্ক রক্ষা করো।' (সহিহ বুখারি ২৬২০)। এভাবেই ঈমান ও মানবতার অপূর্ব দৃষ্টান্ত রেখে গেছেন তিনি।",
                contentEn = "When her non-Muslim mother later visited Madinah seeking affection, Asma (RA) consulted the Prophet ﷺ, who firmly told her: 'Yes, uphold kinship ties with your mother' (Bukhari 2620)."
            )
        ),

        "sahabiyat_umm_sulaym" to listOf(
            StoryPage(
                pageTitleBn = "১. আনাস (রা.)-এর মা ও হিজরতের উপহার",
                pageTitleEn = "1. Mother of Anas (RA) & Offering Service",
                contentBn = "উম্মে সুলাইম (রা.) মদিনায় ইসলামের প্রথম দিকের আনসার নারী। নবীজি ﷺ মদিনায় এলে সবার মতো দামি উপহার দেওয়ার সামর্থ্য তাঁর ছিল না, তাই তিনি দশ বছরের পুত্র আনাস (রা.)-কে নিয়ে এসে বললেন: 'হে আল্লাহর রাসূল! আনাস আপনার খিদমতের জন্য—তাঁর জন্য দোয়া করুন।' এভাবেই আনাস (রা.) দশ বছর নবীজি ﷺ-এর সান্নিধ্য লাভ করেন (সহিহ বুখারি ১৯৮২)।",
                contentEn = "An early Madinan believer, Umm Sulaym (RA) lacked costly gifts when the Prophet ﷺ arrived—so she brought her ten-year-old son Anas (RA) to serve him and asked for a prophetic prayer upon him (Bukhari 1982)."
            ),
            StoryPage(
                pageTitleBn = "২. শিশুপুত্রের ইন্তেকাল ও হৃদয়স্পর্শী ধৈর্য",
                pageTitleEn = "2. Serene Composure When Her Child Passed",
                contentBn = "একদিন তাঁর স্বামী আবু তালহা (রা.) বাড়ির বাইরে থাকা অবস্থায় অসুস্থ শিশুপুত্র ইন্তেকাল করে। উম্মে সুলাইম (রা.) শোক-চিৎকার না করে সন্তানকে গোসল-কাফন পরিয়ে এক পাশে ঢেকে রাখলেন এবং পরিবারের সবাইকে বলে দিলেন: 'আমি নিজে বলার আগে কেউ আবু তালহাকে সন্তানের কথা বলো না।' (সহিহ বুখারি ১৩০১, মুসলিম ২১৪৪)।",
                contentEn = "When her young son passed away while Abu Talhah (RA) was away, Umm Sulaym (RA) composed her grief, washed and shrouded the child, and instructed the household not to shock her husband until she broke the news gently herself (Bukhari 1301, Muslim 2144)."
            ),
            StoryPage(
                pageTitleBn = "৩. প্রজ্ঞাময় উপমা ও আবু তালহার প্রশান্তি",
                pageTitleEn = "3. Breaking Grief With Wisdom",
                contentBn = "রাতে আবু তালহা (রা.) রোজা রেখে ক্লান্ত অবস্থায় ঘরে ফিরলে ছেলের কথা জিজ্ঞেস করলেন; তিনি বললেন, 'সে আগের চেয়ে অনেক শান্ত আছে।' অতঃপর রাতের খাবার ও বিশ্রামের পর তিনি প্রজ্ঞাপূর্ণ ভাষায় জিজ্ঞেস করলেন: 'হে আবু তালহা! বলুন তো, কোনো গোত্র যদি অন্য কাউকে কোনো জিনিস ধার (আমানত) দেয় এবং পরে মালিক তা ফেরত চায়, তবে কি তারা তা আটকে রাখতে পারে?' তিনি বললেন, 'না।' তখন উম্মে সুলাইম বললেন: 'তাহলে আপনার ছেলের ব্যাপারে আল্লাহর ফয়সালায় সওয়াবের আশা করে সবর করুন!' (বুখারি ১৩০১)।",
                contentEn = "After Abu Talhah rested and ate, she asked tenderly: 'If people lend something to a household and later ask for it back, can the borrowers refuse?' When he replied no, she said: 'Then seek reward with Allah for your son' (Bukhari 1301)."
            ),
            StoryPage(
                pageTitleBn = "৪. নবীজি ﷺ-এর দোয়া ও বরকতময় বংশধর",
                pageTitleEn = "4. Prophetic Blessing Upon the Family",
                contentBn = "ভোরবেলা আবু তালহা (রা.) নবীজি ﷺ-এর কাছে সব ঘটনা বর্ণনা করলে রাসূলুল্লাহ ﷺ তাঁদের এই অসাধারণ ধৈর্যে অভিভূত হয়ে দোয়া করলেন: 'বারাকাল্লাহু লাকুমা—আল্লাহ তোমাদের উভয়ের রাত্রিতে বরকত দান করুন!' সেই দোয়ার বরকতে পরবর্তীতে তাঁদের ঘরে আবদুল্লাহ ইবনে আবি তালহা (রা.) জন্ম নেন এবং তাঁর বংশে কুরআনের নয়-দশজন হাফেজ-আলেম সন্তান জন্মগ্রহণ করেন (সহিহ বুখারি ১৩০১)।",
                contentEn = "Moved by their extraordinary patience upon hearing the account at dawn, the Prophet ﷺ prayed for Allah's blessing upon them—from which Allah granted them a son Abdullah and numerous righteous scholars of the Quran (Bukhari 1301)."
            )
        ),

        "sahabiyat_umm_umarah" to listOf(
            StoryPage(
                pageTitleBn = "১. আকাবার শপথ ও উহুদের ময়দানে সেবা",
                pageTitleEn = "1. Pledge of Aqabah & Nursing at Uhud",
                contentBn = "উম্মে উমারা নুসাইবা বিনতে কা'ব (রা.) ইসলামের প্রাথমিক যুগে আকাবার দ্বিতীয় শপথে অংশগ্রহণকারী দুজন নারীর একজন ছিলেন। উহুদ যুদ্ধের শুরুতে তিনি পানির মশক কাঁধে নিয়ে আহত সৈনিকদের পানি পান করানো ও প্রাথমিক চিকিৎসার সেবায় নিয়োজিত ছিলেন—যেমনটি আয়েশা ও উম্মে সুলাইম (রা.) সম্পর্কেও বুখারিতে (২৮৮০) বর্ণিত হয়েছে।",
                contentEn = "Umm Umarah Nusaybah bint Ka'b (RA) was one of two women at the Second Pledge of Aqabah. At the outset of Uhud, she carried water skins and tended the wounded alongside other devoted Sahabiyat (see Bukhari 2880)."
            ),
            StoryPage(
                pageTitleBn = "২. বিপদের মুহূর্তে নবীজি ﷺ-এর ঢাল হয়ে দাঁড়ানো",
                pageTitleEn = "2. Shielding the Prophet ﷺ in Crisis",
                contentBn = "উহুদের যুদ্ধের মোড় ঘুরে গিয়ে মুসলিম বাহিনী ছত্রভঙ্গ হয়ে পড়লে এবং শত্রুরা রাসূলুল্লাহ ﷺ-এর দিকে এগিয়ে এলে উম্মে উমারা (রা.) পানির মশক ফেলে হাতে তলোয়ার ও ঢাল নিয়ে নবীজি ﷺ-এর সামনে প্রাচীর হয়ে দাঁড়ান (সীরাতে ইবনে হিশাম ও আল-বিদায়াহ)। তিনি ও তাঁর স্বামী-সন্তানেরা সেদিন নবীজি ﷺ-কে রক্ষায় বারোটিরও বেশি আঘাত সহ্য করেছিলেন।",
                contentEn = "When the battle turned and enemy fighters closed in toward the Prophet ﷺ, Umm Umarah set down her water pouch, took up shield and sword, and fought beside him alongside her family—sustaining over a dozen wounds protecting the Messenger of Allah ﷺ (Ibn Hisham)."
            ),
            StoryPage(
                pageTitleBn = "৩. জান্নাতে সঙ্গ লাভের অনন্য দোয়া",
                pageTitleEn = "3. Asking for Companionship in Paradise",
                contentBn = "নবী করীম ﷺ উম্মে উমারা (রা.)-এর অসামান্য সাহসিকতা দেখে বললেন: 'আমি উহুদের দিন ডানে-বামে যেদিকেই তাকিয়েছি, উম্মে উমারাকে আমার সামনে যুদ্ধ করতে দেখেছি।' অতঃপর তিনি বললেন: 'চাও, কী চাও?' উম্মে উমারা দুনিয়ার কোনো সম্পদ চাননি; তিনি বললেন: 'আমি জান্নাতে আপনার সাহচর্য চাই!' তখন নবীজি ﷺ তাঁদের পরিবারের জন্য জান্নাতে সঙ্গ লাভের দোয়া করেন (সীরাতে ইবনে হিশাম ও তাবাকাত সূত্রে প্রসিদ্ধ)।",
                contentEn = "Praising her loyalty—noting everywhere he turned at Uhud he saw her defending him—the Prophet ﷺ asked what she wished. Requesting neither wealth nor status, she asked only for his companionship in Paradise, for which he supplicated on behalf of her household."
            )
        ),

        "history_brotherhood_masjid" to listOf(
            StoryPage(
                pageTitleBn = "১. ন্যায্যমূল্যে জমি ক্রয় ও মসজিদে নববী নির্মাণ",
                pageTitleEn = "1. Fair Purchase & Building Masjid an-Nabawi",
                contentBn = "মদিনায় পৌঁছে রাসূলুল্লাহ ﷺ-এর উটনী যে স্থানে বসেছিল, সেটি ছিল সাহল ও সুহাইল নামক দুই এতিম বালকের। তারা বিনা মূল্যে দান করতে চাইলেও নবীজি ﷺ ন্যায়বিচারের শিক্ষা দিয়ে ন্যায্যমূল্যে জমিটি ক্রয় করেন এবং নিজেই সাহাবীদের সাথে কাঁধে কাঁচা ইট-পাথর বয়ে মসজিদে নববী নির্মাণ করেন (সহিহ বুখারি ৩৯০৬)।",
                contentEn = "Where his camel knelt in Madinah, the property belonged to two young orphans, Sahl and Suhayl. Though they offered it freely, the Prophet ﷺ insisted on paying full value and carried mud bricks alongside Companions to build Masjid an-Nabawi (Bukhari 3906)."
            ),
            StoryPage(
                pageTitleBn = "২. আনসার-মুহাজিরদের ঐতিহাসিক ভ্রাতৃত্ব (মুওয়াখাত)",
                pageTitleEn = "2. Unprecedented Brotherhood (Mu'akhat)",
                contentBn = "মক্কা থেকে ঘরবাড়ি ও ব্যবসা ছেড়ে আসা মুহাজিরদের পুনর্বাসনের জন্য নবীজি ﷺ আনাস (রা.)-এর ঘরে বসে আনসার ও মুহাজিরদের একজনের সাথে আরেকজনের দ্বীনি ভ্রাতৃত্ব বন্ধন গড়ে দেন। আনসাররা নিজের বাগান ও ঘর অর্ধেক ভাগ করে দিতেও কুণ্ঠা বোধ করেননি—যার প্রশংসায় সূরা আল-হাশর (৫৯:৯) নাজিল হয়।",
                contentEn = "To integrate destitute migrants from Makkah, the Prophet ﷺ paired each Muhajir with an Ansar brother. The Ansar joyfully offered half their homes and groves—immortalized in Quran 59:9 for preferring others even amid scarcity."
            ),
            StoryPage(
                pageTitleBn = "৩. আব্দুর রহমান ইবনে আওফ (রা.)-এর স্বাবলম্বন",
                pageTitleEn = "3. Dignity of Self-Reliance",
                contentBn = "ভ্রাতৃত্ব বন্ধনের পর আনসার সাহাবী সা‘দ ইবনুর রাবি (রা.) আব্দুর রহমান ইবনে আওফ (রা.)-কে বললেন: 'আমার সমস্ত সম্পদের অর্ধেক গ্রহণ করুন।' উত্তরে আব্দুর রহমান (রা.) দোয়া করে বিনয়ের সাথে বললেন: 'আল্লাহ আপনার পরিবার ও সম্পদে বরকত দিন; আমাকে শুধু বাজারের রাস্তাটি দেখিয়ে দিন।' সেদিন থেকেই ছোট পনির-ঘিয়ের ব্যবসা শুরু করে নিজ শ্রমে তিনি মদিনার অন্যতম ধনী ও দানশীল সাহাবীতে পরিণত হন (সহিহ বুখারি ৩৭৮০)।",
                contentEn = "Offered half of Sa'd ibn ar-Rabi's property, Abdur-Rahman ibn Awf (RA) prayed blessings upon him and declined gracefully: 'Just show me the way to the market.' Starting from modest trade that very day, he became prosperous and wildly generous through honest labor (Bukhari 3780)."
            )
        ),

        "history_charter_madinah" to listOf(
            StoryPage(
                pageTitleBn = "১. বহু-গোত্রীয় মদিনার শান্তিপূর্ণ সংহতি",
                pageTitleEn = "1. Uniting a Diverse Society",
                contentBn = "নবী করীম ﷺ হিজরত করার আগে মদিনার আওস ও খাজরাজ গোত্র দীর্ঘ রক্তক্ষয়ী যুদ্ধে ক্লান্ত ছিল, আর তাদের পাশাপাশি কয়েকটি ইহুদি গোত্রও বসবাস করত। রাষ্ট্র পরিচালনার শুরুতেই তিনি সকল পক্ষের সম্মতিতে ইতিহাসের অন্যতম প্রথম লিখিত নাগরিক সনদ 'মদিনা সনদ' প্রণয়ন করেন (সীরাতে ইবনে হিশাম)।",
                contentEn = "Before Hijrah, Madinah's tribes of Aws and Khazraj were scarred by generations of civil war alongside several Jewish tribes. Soon after settling, the Prophet ﷺ established the Charter of Madinah uniting all inhabitants under written law (Ibn Hisham)."
            ),
            StoryPage(
                pageTitleBn = "২. ধর্মীয় স্বাধীনতা ও নাগরিক নিরাপত্তা",
                pageTitleEn = "2. Religious Freedom & Mutual Protection",
                contentBn = "এই সনদে স্পষ্ট ঘোষণা করা হয় যে মুসলিম ও চুক্তিবদ্ধ অমুসলিম সম্প্রদায় মিলে একটি সম্মিলিত নাগরিক সমাজ গঠন করবে—মুসলিমদের জন্য তাদের দ্বীন ও ইহুদিদের জন্য তাদের ধর্ম পালন সম্পূর্ণ স্বাধীন থাকবে। মদিনা বহিঃশত্রুর দ্বারা আক্রান্ত হলে সবাই মিলে শহরকে রক্ষা করবে এবং কেউ অত্যাচারীর পক্ষ নেবে না।",
                contentEn = "The Charter guaranteed freedom of religion for every signatory tribe, bound all residents to shared defense against external aggression, and replaced blind tribal revenge with individual legal accountability."
            ),
            StoryPage(
                pageTitleBn = "৩. সূরা মায়েদার ইনসাফের মূলনীতি",
                pageTitleEn = "3. Quranic Mandate of Impartial Justice",
                contentBn = "মদিনার সমাজব্যবস্থার মূল প্রাণ ছিল আল্লাহর নির্দেশিত নিরপেক্ষ ইনসাফ: 'কোনো গোত্রের প্রতি বিদ্বেষ যেন তোমাদেরকে বেইনসাফি করতে প্ররোচিত না করে; ইনসাফ করো, এটাই তাকওয়ার অধিক নিকটবর্তী।' (সূরা আল-মায়েদা ৫:৮)। অপরাধী যেই হোক বা যে গোত্রেরই হোক, প্রমাণের ভিত্তিতে সমান বিচার কার্যকর করা হতো।",
                contentEn = "Anchored in Quran 5:8—'Do not let hatred of a people prevent you from being just; be just, for that is nearer to righteousness'—Madinah rose into a beacon of covenantal justice."
            )
        ),

        "history_qibla_change" to listOf(
            StoryPage(
                pageTitleBn = "১. বায়তুল মাকদিসের দিকে নামাজ ও পবিত্র কাবার প্রত্যাশা",
                pageTitleEn = "1. Sixteen Months Facing Jerusalem",
                contentBn = "মদিনায় হিজরতের পর প্রায় ১৬ থেকে ১৭ মাস রাসূলুল্লাহ ﷺ ও সাহাবীগণ বায়তুল মাকদিসের (জেরুজালেম) দিকে ফিরে নামাজ আদায় করেছিলেন (সহিহ বুখারি ৪০ ও ৩৯৯)। তবে নবীজি ﷺ-এর অন্তরের গভীর আকাঙ্ক্ষা ছিল যেন ইবরাহিম ও ইসমাইল (আ.)-এর নির্মিত মক্কার কাবা শরীফই মুসলিম উম্মাহর কিবলা হয়, আর তিনি বারবার আকাশের দিকে ওহির প্রতীক্ষায় তাকাতেন।",
                contentEn = "For sixteen or seventeen months after arriving in Madinah, Muslims prayed facing Bayt al-Maqdis (Bukhari 40, 399), while the Prophet ﷺ silently hoped Allah would turn them toward the Sacred Ka'bah built by Ibrahim (AS)."
            ),
            StoryPage(
                pageTitleBn = "২. নামাজের মাঝেই ওহি ও আনুগত্যের অনুপম দৃশ্য",
                pageTitleEn = "2. Turning Mid-Prayer Upon Divine Command",
                contentBn = "অবশেষে ২য় হিজরিতে সূরা আল-বাকারার (২:১৪৪) আয়াত নাজিল হলো: 'নিশ্চয়ই আমি আপনার বারবার আকাশের দিকে তাকানো লক্ষ্য করেছি; অতএব এখনই আমি আপনাকে আপনার পছন্দের কিবলার দিকে ফিরিয়ে দিচ্ছি—আপনার মুখ মসজিদুল হারামের দিকে ফেরান।' নবীজি ﷺ আসরের (বা জোহরের) নামাজ পড়ার পর একজন সাহাবী মসজিদে কুবাবাসীকে খবরটি জানালে তারা রুকু অবস্থায় নামাজ না ভেঙেই সঙ্গে সঙ্গে কাবার দিকে ঘুরে দাঁড়ান (সহিহ বুখারি ৪০, ৪৪৮৬; মুসলিম ৫২৫)।",
                contentEn = "Allah revealed Quran 2:144 directing believers toward Al-Masjid al-Haram. When news reached worshippers mid-prayer at Masjid Quba, they immediately turned toward Makkah without breaking their prayer—displaying instant obedience (Bukhari 40, 4486; Muslim 525)."
            )
        ),

        "history_badr_victory" to listOf(
            StoryPage(
                pageTitleBn = "১. ১৭ই রমজানের প্রেক্ষাপট ও শূরা",
                pageTitleEn = "1. Context on 17 Ramadan 2 AH",
                contentBn = "হিজরতের পর মক্কাবাসীরা মদিনায় মুসলিমদের নির্মূল করতে সশস্ত্র প্রস্তুতি নেয়। ২য় হিজরির রমজান মাসে মাত্র ৩১৩ জন সাহাবী, মাত্র দুটি ঘোড়া ও সত্তরটি উট নিয়ে রাসূলুল্লাহ ﷺ মদিনা থেকে বের হন। বিপুল সংখ্যক কুরাইশ বাহিনী এগিয়ে আসার খবর পেয়ে তিনি মুহাজির ও আনসারদের নিয়ে পরামর্শ (শূরা) করলে উভয় দলই নবীজি ﷺ-এর সাথে অটল থাকার শপথ নেন (সহিহ বুখারি ৩৯৫২)।",
                contentEn = "In Ramadan 2 AH, 313 modestly equipped Companions set out from Madinah with only two horses and seventy camels. Learning a thousand-strong Qurayshi force awaited at Badr, the Prophet ﷺ consulted both Muhajirun and Ansar, who pledged steadfast loyalty (Bukhari 3952)."
            ),
            StoryPage(
                pageTitleBn = "২. অসম শক্তি ও রাতের কাতর মোনাজাত",
                pageTitleEn = "2. 313 Against 1,000 & A Night of Earnest Dua",
                contentBn = "বদরের প্রান্তরে একদিকে ছিল প্রায় ১,০০০ সুসজ্জিত যোদ্ধা ও শত শত ঘোড়া-বর্ম, অন্যদিকে ৩১৩ জন রোজাদার ও স্বল্প-অস্ত্রধারী মুমিন। যুদ্ধের আগের রাতে রাসূলুল্লাহ ﷺ কিবলামুখী হয়ে হাত তুলে এমন কাতর হয়ে দোয়া করেছিলেন যে তাঁর কাঁধ থেকে চাদর খসে পড়েছিল:\n\n'হে আল্লাহ! আপনি যে সাহায্যের প্রতিশ্রুতি দিয়েছেন তা পূরণ করুন। আজ যদি এই ক্ষুদ্র মুসলিম দলটি ধ্বংস হয়ে যায়, তবে পৃথিবীতে আপনার ইবাদত করার কেউ অবশিষ্ট থাকবে না।' তখন আবু বকর (রা.) চাদর তুলে কাঁধে দিয়ে সান্ত্বনা দিলেন (সহিহ মুসলিম ১৭৬৩)।",
                contentEn = "On the eve of battle, the Prophet ﷺ raised his hands toward the Qiblah pleading so intensely that his cloak slipped from his shoulders: 'O Allah, fulfill what You promised me; if this small band perishes today, You will not be worshipped on earth'—until Abu Bakr (RA) gently replaced his cloak and comforted him (Muslim 1763)."
            ),
            StoryPage(
                pageTitleBn = "৩. ফেরেশতাদের সাহায্য ও ঐতিহাসিক বিজয়",
                pageTitleEn = "3. Divine Aid & Angels at Badr",
                contentBn = "আল্লাহ তাআলা তাঁর রাসূলের দোয়া কবুল করলেন। প্রথমে হালকা বৃষ্টি বর্ষণ করে মুসলিমদের পায়ের নিচের আলগা বালু শক্ত করে দিলেন এবং কুরাইশদের এলাকা কর্দমাক্ত করে দিলেন; মুমিনদের অন্তরে প্রশান্তিময় তন্দ্রা দান করলেন (সূরা আল-আনফাল ৮:৯-১১)। অতঃপর ফেরেশতাদের সাহায্য প্রেরণ করে অল্প সময়ের মধ্যে সত্যের বিজয় নিশ্চিত করলেন এবং বহু নির্যাতনকারী নেতা পরাজিত হলো।",
                contentEn = "Allah answered immediately: calming believers with peaceful slumber and firm rain-packed sand while dispatching angels to reinforce them (Quran 8:9-11). By midday, truth triumphed decisively."
            ),
            StoryPage(
                pageTitleBn = "৪. সূরা আলে ইমরানের শিক্ষা ও শোকর",
                pageTitleEn = "4. Gratitude Over Material Strength",
                contentBn = "কুরআনে বদর দিবসকে 'ইয়াওমুল ফুরকান' (সত্য-মিথ্যার পার্থক্যকারী দিন) বলা হয়েছে এবং আল্লাহ ঘোষণা করেছেন: 'নিশ্চয়ই আল্লাহ তোমাদের বদরে সাহায্য করেছিলেন যখন তোমরা ছিলে দুর্বল; অতএব আল্লাহকে ভয় করো যাতে কৃতজ্ঞ হতে পারো।' (সূরা আলে ইমরান ৩:১২৩)। যুদ্ধবন্দিদের সাথে সদাচরণ এবং অক্ষরজ্ঞানহীন মুসলিম শিশুদের পড়ালেখা শেখানোর বিনিময়ে বন্দিদের মুক্তির মতো মানবিক নীতিও সেদিন ইসলাম স্থাপন করেছিল।",
                contentEn = "The Quran calls Badr 'Yawm al-Furqan'—the Day of Criterion—reminding believers victory came strictly from Allah when they were few (Quran 3:123). Even war captives were treated humanely, with literate captives earning freedom by teaching Madinah's children to read and write."
            )
        ),

        "history_musab_daawah" to listOf(
            StoryPage(
                pageTitleBn = "১. বিলাসবহুল জীবন ছেড়ে দ্বীনের পথ",
                pageTitleEn = "1. Giving Up Makkan Luxury for Islam",
                contentBn = "ইসলাম গ্রহণের পূর্বে মুস‘আব ইবনে উমাইর (রা.) ছিলেন মক্কার সবচেয়ে সুদর্শন ও বিত্তশালী পরিবারের আদরের সন্তান—তাঁর সুগন্ধি ও পোশাক মক্কায় উদাহরণ হিসেবে আলোচিত হতো। কিন্তু ঈমান আনার পর পরিবার তাঁকে ঘরবন্দি ও সম্পদ থেকে বঞ্চিত করলে তিনি হাসিমুখে সমস্ত বিলাসিতা ত্যাগ করে ছিন্নবস্ত্র পরেই দ্বীনকে আঁকড়ে ধরেন (সহিহ বুখারি ১২৭৬ ও ৩৯২৪; সীরাতে ইবনে হিশাম)।",
                contentEn = "Once Makkah's most pampered young nobleman known for finest garments and perfume, Mus'ab (RA) endured disownment and poverty cheerfully upon accepting Islam—choosing faith over luxury."
            ),
            StoryPage(
                pageTitleBn = "২. মদিনায় প্রথম দাঈ ও কোমল প্রজ্ঞার বিজয়",
                pageTitleEn = "2. First Ambassador to Madinah",
                contentBn = "আকাবার প্রথম শপথে ১২ জন মদিনাবাসী ইসলাম গ্রহণ করলে নবী করীম ﷺ তাঁদেরকে কুরআন ও ইসলাম শেখানোর জন্য মুস‘আব ইবনে উমাইর (রা.)-কে মদিনার প্রথম শিক্ষক (মুআল্লিম) হিসেবে প্রেরণ করেন (সহিহ বুখারি ৩৯২৪)।\n\nতিনি কখনো তর্ক-বিতর্ক বা কর্কশ ভাষা ব্যবহার করতেন না; বরং স্নিগ্ধ ব্যবহার ও মধুর কণ্ঠে কুরআন শুনিয়ে সা‘দ ইবনে মু‘আয এবং উসাইদ ইবনে হুদাইর (রা.)-এর মতো প্রধান নেতাদের হৃদয় জয় করেন—ফলে মদিনা হিজরতের জন্য প্রস্তুত হয়ে যায়।",
                contentEn = "After the First Pledge of Aqabah, the Prophet ﷺ dispatched Mus'ab (RA) as Madinah's first teacher of Quran and Islam (Bukhari 3924). Through calm manners and Quran recitation—never harshness—he won tribal chiefs Sa'd ibn Mu'adh and Usayd ibn Hudayr, opening Madinah to the Prophet ﷺ."
            ),
            StoryPage(
                pageTitleBn = "৩. উহুদ যুদ্ধে শাহাদাত ও অশ্রুসজল বিদায়",
                pageTitleEn = "3. Martyrdom & A Humbling Shroud",
                contentBn = "উহুদ যুদ্ধে মুস‘আব (রা.) ছিলেন মুসলিম বাহিনীর পতাকাবাহী। শত্রুরা তাঁকে আক্রমণ করে এক হাত কেটে দিলে তিনি অপর হাতে পতাকা ধরেন, দ্বিতীয় হাত কাটলে বুকের সাথে পতাকা চেপে ধরে শহীদ হন। দাফনের সময় দেখা গেল তাঁর গায়ে কেবল একটি ছোট চাদর—মাথা ঢাকলে পা বের হয়ে যায়, আর পা ঢাকলে মাথা খোলা থাকে!\n\nরাসূলুল্লাহ ﷺ-এর চোখ ভিজে গেল এবং বললেন: 'মাথা ঢেকে দাও আর পায়ে ইজখির ঘাস দিয়ে ঢেকে দাও।' (সহিহ বুখারি ১২৭৬)।",
                contentEn = "Carrying the banner at Uhud, Mus'ab (RA) fell a martyr. When Companions prepared his burial, they possessed only one small cloak: covering his head exposed his feet, and covering his feet exposed his head—until the Prophet ﷺ instructed covering his head and placing idhkhir grass over his feet (Bukhari 1276)."
            )
        ),

        "history_quran_compilation" to listOf(
            StoryPage(
                pageTitleBn = "১. নবীযুগে ওহি লিপিবদ্ধকরণ ও হিফজ",
                pageTitleEn = "1. Memorization & Scribes During Revelation",
                contentBn = "আল-কুরআন অবতরণের প্রথম দিন থেকেই দুটি সমান্তরাল মাধ্যমে সুরক্ষিত ছিল: অসংখ্য সাহাবীর নির্ভুল মুখস্থ (হিফজ) এবং নবীজি ﷺ-এর নিযুক্ত ওহি লেখক সাহাবীগণের (যেমন যায়েদ ইবনে সাবিত, আলী, উসমান, উবাই ইবনে কা‘ব রা.) মাধ্যমে পাথর, চামড়া ও খেজুরের ডালে লিখিত সংরক্ষণ। প্রতি রমজানে জিবরীল (আ.) নবীজি ﷺ-কে পুরো কুরআন পুনরাবৃত্তি (দাওর) শোনাতেন (সহিহ বুখারি ৩৬২৪ ও ৪৯৯৮)।",
                contentEn = "From day one, the Quran was preserved through two parallel safeguards: widespread memorization among Companions and immediate transcription by designated scribes including Zayd ibn Thabit (RA)—reviewed every Ramadan with Jibril (AS) (Bukhari 3624, 4998)."
            ),
            StoryPage(
                pageTitleBn = "২. ইয়ামামার যুদ্ধ ও আবু বকর (রা.)-এর উদ্যোগ",
                pageTitleEn = "2. After Yamamah: Abu Bakr's Initiative",
                contentBn = "নবীজি ﷺ-এর ওফাতের পর ১২ হিজরিতে ইয়ামামার যুদ্ধে অনেক হাফেজ সাহাবী শহীদ হন। বিচক্ষণ উমর (রা.) আবু বকর (রা.)-কে পরামর্শ দেন বিক্ষিপ্ত লিখিত কুরআন একত্র করে একটি সুবিন্যস্ত গ্রন্থে সংকলন করার। প্রথমে আবু বকর (রা.) ইতস্তত করলেও আল্লাহ তাঁর অন্তর খুলে দেন এবং তিনি নবীজি ﷺ-এর প্রধান ওহি লেখক যায়েদ ইবনে সাবিত (রা.)-কে এই মহাদায়িত্ব অর্পণ করেন (সহিহ বুখারি ৪৯৮৬)।",
                contentEn = "When many memorizers were martyred at Yamamah in 12 AH, Umar (RA) urged Caliph Abu Bakr (RA) to gather all written fragments into one unified volume. Though initially cautious, Abu Bakr recognized its necessity and appointed chief scribe Zayd ibn Thabit (RA) (Bukhari 4986)."
            ),
            StoryPage(
                pageTitleBn = "৩. যায়েদ ইবনে সাবিত (রা.)-এর কঠোর যাচাই পদ্ধতি",
                pageTitleEn = "3. Zayd ibn Thabit's Two-Witness Standard",
                contentBn = "যায়েদ (রা.) বলেন: 'একটি পাহাড় স্থানান্তর করাও আমার কাছে কুরআন সংকলনের এই আমানতের চেয়ে সহজ মনে হয়েছিল!' তিনি কেবল মুখস্থের ওপর নির্ভর করেননি, আবার কেবল লিখিত কাগজের ওপরও নয়—বরং প্রতিটি আয়াত গ্রহণের আগে দুটি লিখিত সাক্ষী ও নবীজি ﷺ-এর দরবারে লিখিত হওয়ার প্রমাণ মিলিয়ে চরম সতর্কতায় প্রথম 'মুসহাফ' তৈরি করেন। এ অনুলিপিটি আবু বকর (রা.), অতঃপর উমর (রা.) এবং পরবর্তীতে হাফসা (রা.)-এর কাছে সংরক্ষিত ছিল (বুখারি ৪৯৮৬)।",
                contentEn = "Calling the responsibility heavier than moving a mountain, Zayd (RA) verified every single verse against both unbroken memorization and two written witnesses prepared in the Prophet's presence—producing the master Mus'haf later safeguarded by Hafsah (RA) (Bukhari 4986)."
            ),
            StoryPage(
                pageTitleBn = "৪. উসমান (রা.)-এর যুগে অভিন্ন প্রতিলিপি ও অক্ষুণ্ণ সুরক্ষা",
                pageTitleEn = "4. Uthman's Standardized Copies & Divine Promise",
                contentBn = "উসমান (রা.)-এর খিলাফতে ইসলাম সিরিয়া, ইরাক, পারস্য ও আজারবাইজানে ছড়িয়ে পড়লে অনারব মুসলিমদের উচ্চারণে সামান্য বিভ্রান্তির আশঙ্কা দেখা দেয় (হুযাইফা রা.-এর সতর্কবার্তা অনুযায়ী)। উসমান (রা.) হাফসা (রা.)-এর কাছে থাকা মূল মুসহাফটি নিয়ে যায়েদ ইবনে সাবিতের নেতৃত্বে চার সদস্যের কমিটি গঠন করে কুরাইশী উচ্চারণে একাধিক অভিন্ন অনুলিপি প্রস্তুত করে প্রধান মুসলিম শহরগুলোতে পাঠিয়ে দেন (সহিহ বুখারি ৪৯৮৭)।\n\nএভাবেই সূরা হিজরের (১৫:৯) প্রতিশ্রুতি অনুযায়ী পৃথিবীর প্রতিটি দেশে আজও অবিকল এক অভিন্ন কুরআন বিদ্যমান।",
                contentEn = "As Islam spread across distant lands under Uthman (RA), Hudhayfah (RA) warned of regional dialect confusion. Uthman retrieved Hafsah's master Mus'haf, had Zayd's team produce exact standardized copies, and sent them to major capitals (Bukhari 4987)—fulfilling Allah's promise in Quran 15:9 forever."
            )
        )
    )
}
