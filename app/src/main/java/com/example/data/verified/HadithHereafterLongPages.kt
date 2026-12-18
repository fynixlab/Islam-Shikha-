package com.example.data.verified

object HadithHereafterLongPages {

    fun lengthFor(storyId: String): StoryLengthType = when (storyId) {
        "hadith_three_men_cave", "hereafter_last_man_jannah" -> StoryLengthType.LONG

        "hadith_kindness_animal", "hadith_mosque_caretaker",
        "hereafter_paradise_unseen", "hereafter_seeing_allah",
        "hereafter_avoid_arrogance" -> StoryLengthType.MEDIUM

        else -> StoryLengthType.SHORT
    }

    fun pagesFor(storyId: String): List<StoryPage> = map[storyId].orEmpty()

    private val map: Map<String, List<StoryPage>> = mapOf(
        "hadith_three_men_cave" to listOf(
            StoryPage(
                pageTitleBn = "১. ঝড়বৃষ্টি ও বিশাল পাথরে গুহামুখ বন্ধ হওয়া",
                pageTitleEn = "1. Trapped Inside the Cave by a Massive Boulder",
                contentBn = "আবদুল্লাহ ইবনে উমর (রা.) বর্ণনা করেন, নবী করীম ﷺ আমাদের পূর্ববর্তী যুগের এক বিস্ময়কর ঘটনা শুনিয়েছেন: তিন ব্যক্তি সফরে বের হয়ে পথিমধ্যে প্রবল বৃষ্টির কবলে পড়লেন। আশ্রয় নেওয়ার জন্য তাঁরা একটি পাহাড়ের গুহায় প্রবেশ করলেন।\n\nহঠাৎ পাহাড়ের ওপর থেকে বিশাল একটি পাথর গড়িয়ে এসে গুহার মুখটি সম্পূর্ণ বন্ধ করে দিল! তাঁরা সমস্ত শক্তি দিয়ে চেষ্টা করেও সেটি এক চুল নড়াতে পারলেন না। তখন তাঁরা বুঝলেন—আল্লাহর কাছে নিজেদের একান্ত খাঁটি নেক আমলের ওসিলা দিয়ে দোয়া করা ছাড়া বের হওয়ার আর কোনো উপায় নেই (সহিহ বুখারি ২২৭২, ৩৪৬৫; মুসলিম ২৭৪৩)।",
                contentEn = "Ibn Umar (RA) reported the Prophet ﷺ recounting three travelers from an earlier nation who sheltered inside a mountain cave from heavy rain—only for a massive boulder to crash down and seal the entrance shut.\n\nUnable to budge the rock, they realized nothing could save them except appealing to Allah sincerely through deeds done purely for His sake (Bukhari 2272, 3465; Muslim 2743)."
            ),
            StoryPage(
                pageTitleBn = "২. প্রথম ব্যক্তি: বৃদ্ধ পিতামাতার প্রতি অনন্য সেবা",
                pageTitleEn = "2. First Man: Serving Elderly Parents Before All Else",
                contentBn = "প্রথমজন হাত তুলে দোয়া করলেন: 'হে আল্লাহ! আমার অতিবৃদ্ধ পিতামাতা ছিলেন। আমি কখনো তাঁদের আগে আমার স্ত্রী, সন্তান বা গৃহকর্মীদের দুধ পান করাতাম না। একদিন পশু চারণের কাজে দেরি হয়ে যাওয়ায় ফিরে দেখি তাঁরা ঘুমিয়ে পড়েছেন।\n\nতাঁদের ঘুম ভাঙানো ঠিক মনে করলাম না, আবার তাঁদের আগে ক্ষুধার্ত শিশুদেরও দুধ দিলাম না। আমি সারারাত দুধের পেয়ালা হাতে দাঁড়িয়ে অপেক্ষা করলাম—আমার পায়ের কাছে শিশুরা ক্ষুধায় কাঁদছিল! অবশেষে ফজর হলে তাঁরা জেগে দুধ পান করেন। হে আল্লাহ! আমি যদি কাজটি কেবল আপনার সন্তুষ্টির জন্যই করে থাকি, তবে পাথরটি সরিয়ে দিন।' তখন পাথরটি সামান্য সরল, তবে বের হওয়া সম্ভব হলো না।",
                contentEn = "The first pleaded: 'O Allah, I had elderly parents and never fed my family or workers before them. Returning late one night to find them asleep, I refused to wake them yet would not serve my crying children first—standing bowl in hand until dawn when they woke and drank. If I did that solely for You, open this rock for us!' The boulder shifted slightly, not yet enough to exit."
            ),
            StoryPage(
                pageTitleBn = "৩. দ্বিতীয় ব্যক্তি: আল্লাহর ভয়ে পাপ থেকে ফিরে আসা",
                pageTitleEn = "3. Second Man: Turning Away From Sin Out of Fear of Allah",
                contentBn = "এবার দ্বিতীয়জন দোয়া করলেন: 'হে আল্লাহ! আমার এক চাচাতো বোন ছিল, যাকে আমি প্রচণ্ড ভালোবাসতাম। আমি তাকে অনৈতিক প্রস্তাব দিলে সে প্রত্যাখ্যান করে। পরে এক দুর্ভিক্ষের বছর সে আমার কাছে আর্থিক সাহায্য চাইলে আমি ১২০টি স্বর্ণমুদ্রা দেওয়ার বিনিময়ে একটি অন্যায় শর্তে রাজি করালাম।\n\nযখন আমি তার একেবারে কাছাকাছি হলাম, তখন সে অশ্রুসিক্ত চোখে বলল: আল্লাহকে ভয় করো! অন্যায়ভাবে এই পবিত্র সীমা লঙ্ঘন করো না। এ কথা শুনে আমার অন্তর কেঁপে উঠল; আমি সেই ১২০টি স্বর্ণমুদ্রাও তাকে ছেড়ে দিয়ে ফিরে এলাম। হে আল্লাহ! কাজটি কেবল আপনার ভয়ে করে থাকলে বিপদ দূর করে দিন।' পাথর আরেকটু সরল, তবুও বের হওয়া যাচ্ছিল না।",
                contentEn = "The second called out: 'O Allah, I loved my cousin deeply, and when famine drove her to seek my help, she reluctantly agreed to my sinful condition for 120 gold coins. At the decisive moment, she wept and said: Fear Allah and do not break the seal unlawfully. Trembling out of fear of You, I stepped away and let her keep the gold. If I did that purely for You, relieve us!' The rock moved further, still too narrow to pass."
            ),
            StoryPage(
                pageTitleBn = "৪. তৃতীয় ব্যক্তি: শ্রমিকের মজুরি বৃদ্ধি ও পূর্ণ মুক্তি",
                pageTitleEn = "4. Third Man: Multiplying a Worker's Wages & Freedom",
                contentBn = "সবশেষে তৃতীয়জন বললেন: 'হে আল্লাহ! আমি কিছু মজুর নিয়োগ করেছিলাম এবং সবার মজুরি পরিশোধ করে দিয়েছিলাম—কেবল একজন তার পাওনা না নিয়েই চলে গিয়েছিল। আমি তার সামান্য মজুরি নষ্ট না করে ব্যবসা ও পশুপালনে বিনিয়োগ করলাম; তাতে তা থেকে গরু, ছাগল, উট ও রাখাল সমৃদ্ধ বিশাল সম্পদ সৃষ্টি হলো।\n\nবহু বছর পর সেই মজুর ফিরে এসে মজুরি চাইলে আমি সমস্ত পাল দেখিয়ে বললাম—এ সবই তোমার মজুরি ও তার ফল! সে অবাক হয়ে পরিহাস ভাবলে আমি তাকে নিশ্চিত করি যে সবই তার। অতঃপর সে সব নিয়ে যায়। হে আল্লাহ! এটি কেবল আপনার সন্তুষ্টির জন্য করে থাকলে আমাদের উদ্ধার করুন!' সাথে সাথে পাথরটি সম্পূর্ণ সরে গেল এবং তাঁরা তিনজন নিরাপদে হেঁটে বের হয়ে এলেন (বুখারি ২২৭২, মুসলিম ২৭৪৩)।",
                contentEn = "The third prayed: 'O Allah, one laborer I hired departed without taking his wage. I invested his wage over the years until it multiplied into herds of camels, cattle, sheep, and attendants. When he returned years later claiming his pay, I handed over the entire valley of livestock, and he took all without leaving a single piece. If I did that solely for Your sake, free us!' Instantly the boulder rolled completely aside, and they walked out safely (Bukhari 2272, Muslim 2743)."
            )
        ),

        "hadith_kindness_animal" to listOf(
            StoryPage(
                pageTitleBn = "১. মরুভূমির তৃষ্ণা ও পাপীর হৃদয়ে জাগ্রত দয়া",
                pageTitleEn = "1. Severe Thirst & Compassion Awakened",
                contentBn = "রাসূলুল্লাহ ﷺ পূর্ববর্তী যুগের এক ব্যক্তির (অপর সহিহ বর্ণনায় এক পাপিষ্ঠা নারীর) ঘটনা শুনিয়েছেন। মরুভূমির তীব্র রোদে হাঁটতে হাঁটতে তিনি প্রচণ্ড তৃষ্ণার্ত হয়ে পড়েন। অনেক খুঁজে একটি কূপ পেয়ে ভেতরে নেমে পানি পান করে ওপরে উঠে আসেন।\n\nওপরে এসে দেখেন একটি কুকুর তৃষ্ণায় হাঁপাচ্ছে এবং জিহ্বা বের করে কূপের পাশের ভেজা মাটি চাটছে! প্রাণীটির কষ্ট দেখে তাঁর অন্তর ব্যথিত হলো—ভাবলেন, আমার যেমন তৃষ্ণা লেগেছিল, অবলা প্রাণীটিও ঠিক তেমনই কষ্ট পাচ্ছে (সহিহ বুখারি ২৩৬৩, ২৪৬৬, ৩৪৬৭)।",
                contentEn = "The Prophet ﷺ told of a traveler—and in another authentic narration, a sinful woman—who grew severely thirsty on a journey, climbed down a well, and drank.\n\nClimbing back out, they spotted a dog panting intensely and licking damp earth from thirst, realizing the creature was suffering the same agony they had just felt (Bukhari 2363, 2466, 3467)."
            ),
            StoryPage(
                pageTitleBn = "২. জুতায় পানি তোলা, ক্ষমা ও নববী ঘোষণা",
                pageTitleEn = "2. Mercy Rewarded With Full Forgiveness",
                contentBn = "পানি তোলার কোনো বালতি-রশি ছিল না। তাই তিনি আবার কষ্ট করে কূপের ভেতর নামলেন, নিজের চামড়ার মোজা (জুতা) পানি দিয়ে পূর্ণ করে দাঁতে কামড়ে ধরে ওপরে উঠে কুকুরটিকে পানি পান করালেন। আল্লাহ তাআলা তাঁর এই নিঃস্বার্থ মানবিকতা ও দয়াকে এতটাই পছন্দ করলেন যে তাঁর সমস্ত গুনাহ ক্ষমা করে দিলেন!\n\nসাহাবীগণ বিস্মিত হয়ে জিজ্ঞেস করলেন: 'হে আল্লাহর রাসূল! অবলা পশুপাখির সেবাতেও কি আমাদের জন্য সওয়াব রয়েছে?' নবীজি ﷺ বললেন: 'হ্যাঁ, প্রতিটি প্রাণবন্ত সৃষ্টিকে দয়া ও সাহায্য করায় সওয়াব রয়েছে।' (সহিহ বুখারি ২৪৬৬, মুসলিম ২২৪৪)।",
                contentEn = "Having no bucket, they descended again, filled their leather shoe with water, gripped it with their teeth to climb back up, and gave the dog to drink—for which Allah praised that mercy and forgave their sins.\n\nWhen Companions asked if kindness to animals earns reward, the Prophet ﷺ affirmed: 'In every living creature there is reward' (Bukhari 2466, Muslim 2244)."
            )
        ),

        "hadith_mosque_caretaker" to listOf(
            StoryPage(
                pageTitleBn = "১. নীরব সেবিকা ও মসজিদে নববীর পরিচ্ছন্নতা",
                pageTitleEn = "1. Quiet Devotion to the House of Allah",
                contentBn = "মদিনায় মসজিদে নববীতে এক দরিদ্র কৃষ্ণাঙ্গ নারী (অন্য বর্ণনায় যুবক) থাকতেন, যিনি নীরবে ও নিয়মিতভাবে মসজিদের ময়লা-আবর্জনা ও খড়কুটো পরিষ্কার করে রাখতেন। সমাজের প্রভাবশালী ব্যক্তিদের মতো তাঁর কোনো খ্যাতি বা প্রতিপত্তি ছিল না, কিন্তু আল্লাহর ঘরের প্রতি তাঁর ভালোবাসা ছিল গভীর (সহিহ বুখারি ৪৫৮ ও ১৩৩৭; মুসলিম ৯৫৬)।",
                contentEn = "A humble woman quietly tended Masjid an-Nabawi every day, sweeping away dust and stray twigs without seeking attention or praise (Bukhari 458, 1337; Muslim 956)."
            ),
            StoryPage(
                pageTitleBn = "২. নবীজি ﷺ-এর খোঁজ নেওয়া ও কবরের পাশে জানাজা",
                pageTitleEn = "2. The Prophet ﷺ Prays at Her Grave",
                contentBn = "কয়েক দিন তাঁকে মসজিদে না দেখে রাসূলুল্লাহ ﷺ সাহাবীদের কাছে তাঁর খোঁজ নিলেন। সাহাবীগণ জানালেন: 'হে আল্লাহর রাসূল! তিনি রাতে ইন্তেকাল করেছেন এবং আমরা রাতের বেলা আপনাকে কষ্ট দিয়ে জাগানো উচিত মনে না করেই দাফন করে দিয়েছি।'\n\nনবী করীম ﷺ ব্যথিত হয়ে বললেন: 'তোমরা আমাকে জানালে না কেন? আমাকে তাঁর কবর দেখিয়ে দাও।' এরপর তিনি সাহাবীদের সাথে তাঁর কবরের কাছে যান, সারিবদ্ধ হয়ে তাঁর জন্য জানাজার নামাজ পড়েন এবং তাঁর মাগফিরাতের জন্য দোয়া করেন (সহিহ বুখারি ৪৫৮, মুসলিম ৯৫৬)।",
                contentEn = "Missing her for a few days, the Prophet ﷺ asked after her and learned she had died and been buried at night while Companions hesitated to wake him. Saddened, he asked why he wasn't informed, walked directly to her grave with his Companions, and led funeral prayers and supplication for her (Bukhari 458, Muslim 956)."
            )
        ),

        "hereafter_paradise_unseen" to listOf(
            StoryPage(
                pageTitleBn = "১. হাদিসে কুদসিতে জান্নাতের ঘোষণা",
                pageTitleEn = "1. The Hadith Qudsi Promise of Jannah",
                contentBn = "জান্নাতের সুখ-শান্তি কতটা অকল্পনীয়, তা বোঝাতে আল্লাহ তাআলা হাদিসে কুদসিতে তাঁর নেককার বান্দাদের সম্পর্কে ঘোষণা করেছেন (যা রাসূলুল্লাহ ﷺ আমাদের শুনিয়েছেন):\n\n'আমি আমার নেককার বান্দাদের জন্য এমন নিয়ামত প্রস্তুত করে রেখেছি—যা কোনো চোখ কখনো দেখেনি, কোনো কান কখনো শোনেনি এবং কোনো মানুষের হৃদয়েও কখনো তার কল্পনা জাগেনি।' (সহিহ বুখারি ৩২৪৪, ৪৭৭৯; সহিহ মুসলিম ২৮২৪)।",
                contentEn = "Describing blessings beyond earthly comparison, the Prophet ﷺ narrated Allah's statement in a Hadith Qudsi: 'I have prepared for My righteous servants what no eye has seen, no ear has heard, and what has never crossed any human heart' (Bukhari 3244, Muslim 2824)."
            ),
            StoryPage(
                pageTitleBn = "২. সূরা সাজদার রাতের ইবাদতকারীর পুরস্কার",
                pageTitleEn = "2. Reward for Night Worshippers",
                contentBn = "এই হাদিসে কুদসি বর্ণনার পর রাসূলুল্লাহ ﷺ সাহাবীদের বললেন: তোমরা চাইলে সূরা আস-সাজদার আয়াতটি পড়ে নাও—'তাদের পার্শ্বদেশ বিছানা থেকে আলাদা থাকে (রাতের তাহাজ্জুদে); তারা আশা ও ভয় নিয়ে রবকে ডাকে... সুতরাং কোনো প্রাণীই জানে না তাদের কৃতকর্মের প্রতিদানস্বরূপ চোখ জুড়ানো কী নিয়ামত গোপন রাখা হয়েছে।' (সূরা আস-সাজদা ৩২:১৬-১৭)।",
                contentEn = "After quoting Allah's promise, the Prophet ﷺ invited Companions to recite Quran 32:16-17—showing how believers who forsake warm beds to supplicate at night have hidden delights awaiting them beyond imagination."
            ),
            StoryPage(
                pageTitleBn = "৩. চিরস্থায়ী শান্তি, ক্লান্তি ও রোগহীন জীবন",
                pageTitleEn = "3. Life Free of Fear, Sickness & Sorrow",
                contentBn = "সহিহ মুসলিমে (২৮৩৭) বর্ণিত হয়েছে, জান্নাতে প্রবেশ করার পর এক ঘোষক ঘোষণা করবেন: 'তোমাদের জন্য এখানে চিরসুস্থতা—আর কখনো রোগ আসবে না; চিরজীবন—আর কখনো মৃত্যু আসবে না; চিরযৌবন—আর কখনো বার্ধক্য স্পর্শ করবে না; এবং চিরআনন্দ—আর কখনো দুঃখ আসবে না।' এর তুলনায় দুনিয়ার সামান্য কষ্ট ক্ষণিকের মেহমান মাত্র।",
                contentEn = "Sahih Muslim (2837) adds that a caller will proclaim to Paradise's dwellers: eternal health without illness, eternal life without death, eternal youth without aging, and eternal joy without sorrow."
            )
        ),

        "hereafter_seeing_allah" to listOf(
            StoryPage(
                pageTitleBn = "১. পূর্ণিমার চাঁদের উপমা ও ফজর-আসরের নামাজ",
                pageTitleEn = "1. Clear as the Full Moon & Guarding Fajr and Asr",
                contentBn = "জারীর ইবনে আবদুল্লাহ (রা.) বর্ণনা করেন, এক রাতে আমরা নবী করীম ﷺ-এর সাথে বসেছিলাম; তিনি পূর্ণিমার চাঁদের দিকে তাকিয়ে বললেন: 'নিশ্চয়ই তোমরা যেমন এই চাঁদটিকে কোনো ভিড় বা কষ্ট ছাড়া স্পষ্ট দেখতে পাচ্ছো, তেমনিভাবে কিয়ামতের পর তোমরা তোমাদের রবকেও দেখবে!'\n\nঅতঃপর নবীজি ﷺ একটি বিশেষ আমলের নির্দেশ দিয়ে বললেন: 'সুতরাং তোমরা যদি সূর্যোদয়ের পূর্বের (ফজর) এবং সূর্যাস্তের পূর্বের (আসর) নামাজের ব্যাপারে অক্ষম ও অলস না হতে পারো, তবে তা যথাযথ আদায় কোরো।' (সহিহ বুখারি ৫৫৪, ৭৪৩৪)।",
                contentEn = "Gazing at a full moon, the Prophet ﷺ told his Companions: 'You will surely see your Lord just as clearly as you see this moon, without crowding or strain—so strive never to be overcome regarding the prayer before sunrise (Fajr) and before sunset (Asr)' (Bukhari 554, 7434)."
            ),
            StoryPage(
                pageTitleBn = "২. 'যিয়াদাহ' — জান্নাতের শ্রেষ্ঠতম উপহার",
                pageTitleEn = "2. Al-Ziyadah: The Supreme Joy of Jannah",
                contentBn = "সুহাইব (রা.) থেকে সহিহ মুসলিমে (১৮১) বর্ণিত: জান্নাতিগণ জান্নাতে প্রবেশ করার পর আল্লাহ জিজ্ঞেস করবেন, 'তোমাদের কি আরও কিছু চাওয়া আছে?' তাঁরা বলবেন, 'আপনি তো আমাদের চেহারা উজ্জ্বল করেছেন, জান্নাতে দিয়েছেন ও জাহান্নাম থেকে বাঁচিয়েছেন—আর কী চাইব?' তখন আল্লাহ পর্দা সরিয়ে দেবেন; আর তখন জান্নাতিদের কাছে তাঁদের রবের দীদার ও দর্শনের চেয়ে প্রিয় কোনো নেয়ামতই থাকবে না! এটিই সূরা ইউনুসের (১০:২৬) 'যিয়াদাহ' বা অতিরিক্ত শ্রেষ্ঠ পুরস্কার।",
                contentEn = "In Sahih Muslim (181), once believers enter Jannah, Allah removes the veil so they gaze upon Him—and instantly nothing ever given to them compares to beholding their Lord, which scholars confirm is 'al-Ziyadah' promised in Quran 10:26."
            )
        ),

        "hereafter_last_man_jannah" to listOf(
            StoryPage(
                pageTitleBn = "১. সিরাত পার হয়ে আগুনের প্রান্ত থেকে মুক্তি",
                pageTitleEn = "1. Crossing the Sirat & Final Salvation",
                contentBn = "আবদুল্লাহ ইবনে মাসউদ (রা.) ও আবু যার (রা.) বর্ণনা করেন, রাসূলুল্লাহ ﷺ বলেছেন: জান্নাতে সর্বশেষ প্রবেশকারী ও জাহান্নাম থেকে সর্বশেষ মুক্তিপ্রাপ্ত এক ব্যক্তির ঘটনা আমি জানি। তিনি কখনো হেঁটে, কখনো হামাগুড়ি দিয়ে এবং আগুনের ঝাপটা খেয়ে পার হবেন।\n\nপার হওয়ার পর পেছনে ফিরে তিনি আল্লাহর শোকর আদায় করে বলবেন: 'আলহামদুলিল্লাহ, যিনি আমাকে এই আগুন থেকে রক্ষা করেছেন এবং এমন এক দান দিয়েছেন যা পূর্বাপর কাউকে দেননি!' (সহিহ বুখারি ৬৫৭১, ৭৫১১; মুসলিম ১৮৬)।",
                contentEn = "The Prophet ﷺ described the very last person pulled from punishment and admitted to Paradise: crawling and stumbling free of the Fire, he turns back and praises Allah, feeling blessed above all others simply for escaping (Bukhari 6571, Muslim 186)."
            ),
            StoryPage(
                pageTitleBn = "২. দূর থেকে জান্নাতের ছায়া ও ঝরনার আকর্ষণ",
                pageTitleEn = "2. Drawn Toward the Fragrance of Jannah",
                contentBn = "তারপর তাঁর সামনে দূর থেকে একটি সবুজ-শ্যামল গাছ দেখানো হবে; তিনি আরজ করবেন—'হে রব! আমাকে ওই গাছটির কাছে পৌঁছে দিন, কেবল ছায়ায় বসে পানি পান করব—আর কিছু চাইব না।' আল্লাহ তাঁকে প্রতিশ্রুতি নিয়ে সেখানে পৌঁছে দেবেন। অতঃপর জান্নাতের দরজার কাছে আরও সুন্দর গাছ ও সুবাস দেখা যাবে—প্রতিবার তাঁর বিনয়ী আবেদন কবুল করে আল্লাহ তাঁকে এগিয়ে নিতে থাকবেন।",
                contentEn = "First shown a distant shaded tree and cool spring, he pleads for just that shelter and promises to ask no more; yet as Allah mercifully draws him closer to even fairer trees and finally the gate of Paradise, his heart yearns anew."
            ),
            StoryPage(
                pageTitleBn = "৩. 'জান্নাত ভরে গেছে' ধারণা ও তিনবার ফিরে আসা",
                pageTitleEn = "3. Believing Paradise Already Full",
                contentBn = "জান্নাতের দরজায় দাঁড়িয়ে ভিতরের আনন্দধ্বনি শুনে তিনি আবার আরজ করবেন—'হে রব! আমাকে শুধু ভেতরে প্রবেশ করিয়ে দিন।' আল্লাহ অনুগ্রহ করে বলবেন: 'যাও, জান্নাতে প্রবেশ করো।' কিন্তু ভেতরে উঁকি দিতেই তাঁর চোখে এমন দৃশ্য ভাসবে যেন পুরো জান্নাত পরিপূর্ণ হয়ে গেছে—এক তিল জায়গাও খালি নেই!\n\nতখন তিনি বিনয়ে ফিরে এসে বলবেন: 'হে আমার রব! আমি তো দেখছি জান্নাত মানুষে পরিপূর্ণ হয়ে গেছে।' পরপর তিনবার এভাবে ফিরে এলে আল্লাহর অসীম দয়া প্রকাশিত হলো (সহিহ বুখারি ৬৫৭১, মুসলিম ১৮৬)।",
                contentEn = "At the gate, hearing the joy within, Allah tells him: 'Enter Paradise.' Peering inside, it appears completely full to him—so he returns humbly saying there seems no space left! Three times he returns in awe (Bukhari 6571, Muslim 186)."
            ),
            StoryPage(
                pageTitleBn = "৪. দুনিয়ার দশগুণ রাজত্ব ও নবীজি ﷺ-এর মুচকি হাসি",
                pageTitleEn = "4. Ten Times the World & The Prophet's Smile",
                contentBn = "তৃতীয়বার আল্লাহ তাআলা বলবেন: 'যাও, জান্নাতে প্রবেশ করো; সেখানে তোমার জন্য থাকল গোটা দুনিয়ার সমান এবং তার সাথে আরও দশগুণ বিশাল রাজত্ব!'\n\nবিস্মিত ও অভিভূত সেই বান্দা বলে উঠবেন: 'হে রব! আপনি সকল রাজাধিরাজ হয়ে কি আমার সাথে রসিকতা করছেন?' (বর্ণনাকারী সাহাবী বলেন:) এ ঘটনা বর্ণনা করতে গিয়ে রাসূলুল্লাহ ﷺ নিজেই এতখানি হেসেছিলেন যে তাঁর পবিত্র মাড়ির দাঁতগুলো পর্যন্ত দেখা গিয়েছিল! আর নবীজি ﷺ জানিয়ে দিলেন—এটাই জান্নাতের সর্বনিম্ন স্তরের ব্যক্তির মর্যাদা (বুখারি ৬৫৭১, মুসলিম ১৮৬)।",
                contentEn = "On the third time, Allah declares: 'Enter Paradise, for you shall have the like of the entire world and ten times over!' Stunned, the man exclaims: 'Do You mock me while You are the Sovereign King?'\n\nAt this, the Prophet ﷺ laughed so joyfully that his back teeth showed, confirming this was the very lowest rank of Paradise (Bukhari 6571, Muslim 186)."
            )
        ),

        "hereafter_avoid_arrogance" to listOf(
            StoryPage(
                pageTitleBn = "১. অহংকারের প্রকৃত অর্থ ও সুন্দর পোশাকের পার্থক্য",
                pageTitleEn = "1. What True Arrogance (Kibr) Means",
                contentBn = "আবদুল্লাহ ইবনে মাসউদ (রা.) বর্ণনা করেন, নবী করীম ﷺ বলেছেন: 'যার অন্তরে সরিষার দানা (বা অণু) পরিমাণ অহংকার থাকবে, সে জান্নাতে প্রবেশ করবে না।' এক সাহাবী উদ্বেগের সাথে জিজ্ঞেস করলেন: 'মানুষ তো চায় তার পোশাক সুন্দর হোক এবং জুতা সুন্দর হোক!' নবীজি ﷺ সুন্দরভাবে সংশোধন করে দিলেন: 'নিশ্চয়ই আল্লাহ সুন্দর এবং তিনি সৌন্দর্য পছন্দ করেন; অহংকার হলো সত্যকে অহংকারভরে প্রত্যাখ্যান করা (বাতরুল হাক্ক) এবং মানুষকে তুচ্ছ জ্ঞান করা (গামতুন নাস)।' (সহিহ মুসলিম ৯১)।",
                contentEn = "When the Prophet ﷺ warned that an atom's weight of arrogance bars entry to Paradise, a Companion worried about liking nice clothes and shoes. He clarified: 'Allah is Beautiful and loves beauty; arrogance is rejecting the truth and looking down upon people' (Muslim 91)."
            ),
            StoryPage(
                pageTitleBn = "২. প্রকৃত 'মুফলিছ' বা দেউলিয়া ব্যক্তির সতর্কবার্তা",
                pageTitleEn = "2. The True Bankrupt (Muflis) on Judgment Day",
                contentBn = "আবু হুরায়রা (রা.) থেকে সহিহ মুসলিমে (২৫৮১) বর্ণিত, নবীজি ﷺ সাহাবীদের জিজ্ঞেস করলেন: 'তোমরা কি জানো প্রকৃত দেউলিয়া (মুফলিছ) কে?' সাহাবীগণ বললেন, 'যার টাকা ও সম্পদ নেই।' নবীজি ﷺ বললেন:\n\n'আমার উম্মতের প্রকৃত দেউলিয়া সে, যে কিয়ামতের দিন বিপুল নামাজ, রোজা ও যাকাতের সওয়াব নিয়ে আসবে; কিন্তু দুনিয়ায় কাউকে গালি দিয়েছে, অপবাদ দিয়েছে, কারো সম্পদ আত্মসাৎ করেছে বা অন্যায়ভাবে প্রহার করেছে। ফলে তার নেকিগুলো ভুক্তভোগীদের দিয়ে দেওয়া হবে; নেকি শেষ হয়ে গেলে তাদের গুনাহ তার কাঁধে চাপিয়ে তাকে জাহান্নামে নিক্ষেপ করা হবে।' (মুসলিম ২৫৮১)।",
                contentEn = "In Sahih Muslim (2581), the Prophet ﷺ warned of the spiritually bankrupt on Judgment Day: one who arrives with mountains of prayer, fasting, and zakat, yet abused, slandered, cheated, or struck others—causing their good deeds to be transferred to the wronged until their debts leave them cast into the Fire."
            )
        )
    )
}
