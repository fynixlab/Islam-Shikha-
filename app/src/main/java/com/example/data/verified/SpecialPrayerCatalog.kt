package com.example.data.verified

import com.example.core.i18n.LocalizedText

object SpecialPrayerCatalog {

    val specialPrayers: List<PrayerGuideDetail> = listOf(
        buildEidPrayer(),
        buildTahajjudPrayer(),
        buildJanazahPrayer(),
        buildTarawihPrayer(),
        buildIstikharaPrayer(),
        buildWitrPrayer()
    )

    private fun buildEidPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সহিহ বুখারি ৯৫৬, ৯৬৩; সহিহ মুসলিম ৮৮৯; সুনানে আবু দাউদ ১১৫০; আল-হিদায়াহ",
                "Sahih al-Bukhari 956, 963; Muslim 889; Abu Dawud 1150; Al-Hidayah",
                "البخاري ٩٥٦؛ مسلم ٨٨٩؛ أبو داود ١١٥٠؛ الهداية"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "eid",
            title = LocalizedText("ঈদের নামাজ (ঈদুল ফিতর ও ঈদুল আজহা)", "Eid Prayer (Eid al-Fitr & Eid al-Adha)", "صلاة العيدين (الفطر والأضحى)"),
            shortIntro = LocalizedText(
                "ঈদুল ফিতর ও ঈদুল আজহার নামাজ ২ রাকাত, যা হানাফি ফিকহে জামাতের সাথে আদায় করা ওয়াজিব (শাফেয়ি মতে সুন্নতে মুয়াক্কাদাহ)। এতে আজান ও ইকামত নেই এবং অতিরিক্ত ৬টি তাকবির রয়েছে (হানাফি মতে)।",
                "A 2-Rak'at congregational prayer (Wajib in Hanafi Fiqh; Sunnah Mu'akkadah in Shafi'i Fiqh) with no Adhan or Iqamah and extra Takbirs, followed by two Khutbahs.",
                "صلاة العيدين ركعتان بلا أذان ولا إقامة، واجبة عند الحنفية وسنة مؤكدة عند الشافعية."
            ),
            totalRakatsAndType = LocalizedText("২ রাকাত (ওয়াজিব — হানাফি) • অতিরিক্ত ৬ তাকবির (হানাফি) / ৭+৫ তাকবির (শাফেয়ি)", "2 Rak'ats Wajib (Hanafi) • 6 Extra Takbirs (Hanafi) / 7+5 (Shafi'i)", "ركعتان • ٦ تكبيرات زوائد عند الحنفية"),
            timeWindow = LocalizedText("সূর্যোদয়ের পর সূর্য এক বর্শা পরিমাণ উপরে উঠলে (প্রায় ১৫–২০ মিনিট পর) থেকে জাওয়াল (দ্বিপ্রহর) এর পূর্ব পর্যন্ত।", "From ~15–20 minutes after sunrise until just before solar zenith (Zawal).", "من ارتفاع الشمس قدر رمح إلى الزوال."),
            preparation = LocalizedText(
                "গোসল করা, সুন্দর ও পরিচ্ছন্ন পোশাক পরা, সুগন্ধি ব্যবহার করা, পায়ে হেঁটে ঈদগাহে যাওয়া এবং যাওয়ার পথে তাকবির বলা সুন্নত (ঈদুল ফিতরে নীরবে এবং ঈদুল আজহায় উচ্চৈঃস্বরে তাকবিরে তাশরিক বলা)।",
                "Perform Ghusl, wear clean clothes, apply perfume, walk to the Eidgah reciting Takbir.",
                "الاغتسال والتطيب ولبس أحسن الثياب والذهاب ماشياً مع التكبير."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে এই নিয়ত রাখবেন: আমি ইমামের পেছনে কিবলামুখী হয়ে ঈদুল ফিতর / ঈদুল আজহার ২ রাকাত ওয়াজিব নামাজ অতিরিক্ত তাকবিরসহ আদায় করছি। (মৌখিক নির্দিষ্ট বাক্য বাধ্যতামূলক নয়)।",
                "Intend in the heart: praying 2 Rak'at Eid al-Fitr or Eid al-Adha prayer behind the Imam with extra Takbirs.",
                "النية في القلب لأداء ركعتي عيد الفطر أو الأضحى مع التكبيرات الزوائد."
            ),
            madhabOverview = LocalizedText(
                "হানাফি ও শাফেয়ি পার্থক্য: হানাফি ফিকহে ১ম রাকাতে সানার পর সূরা ফাতিহার আগে ৩টি অতিরিক্ত তাকবির এবং ২য় রাকাতে কিরাতের পর রুকুর আগে ৩টি অতিরিক্ত তাকবির (মোট ৬টি অতিরিক্ত তাকবির)। শাফেয়ি মাজহাবে ১ম রাকাতে কিরাতের আগে ৭টি এবং ২য় রাকাতে কিরাতের আগে ৫টি অতিরিক্ত তাকবির বলা হয়।",
                "Hanafi vs Shafi'i: Hanafi adds 3 extra Takbirs in Rak'at 1 (before Fatihah) and 3 in Rak'at 2 (after recitation, before Ruku) = 6 extra. Shafi'i adds 7 before recitation in Rak'at 1 and 5 before recitation in Rak'at 2.",
                "الحنفية: ثلاث تكبيرات زوائد في كل ركعة (٦ زوائد) • الشافعية: سبع في الأولى وخمس في الثانية."
            ),
            specialSection = PrayerSpecialSection(
                title = LocalizedText("ঈদুল ফিতর ও ঈদুল আজহার পার্থক্য", "Key Differences: Eid al-Fitr vs Eid al-Adha", "الفرق بين عيد الفطر وعيد الأضحى"),
                rows = listOf(
                    PrayerComparisonRow(
                        label = LocalizedText("নামাজের আগে খাওয়া", "Eating Before Prayer", "الأكل قبل الصلاة"),
                        detail = LocalizedText(
                            "ঈদুল ফিতরে নামাজের আগে বিজোড় সংখ্যক (১, ৩ বা ৫টি) খেজুর বা মিষ্টান্ন খাওয়া সুন্নত। ঈদুল আজহায় নামাজের আগে না খেয়ে কুরবানির গোশত দিয়ে খাওয়া শুরু করা মুস্তাহাব।",
                            "On Eid al-Fitr, eating an odd number of dates before prayer is Sunnah (Bukhari 953). On Eid al-Adha, delaying eating until after prayer (if sacrificing) is Sunnah (Tirmidhi 542).",
                            "يُسنّ الفطر على تمرات قبل صلاة الفطر، وتأخير الأكل بعد الصلاة في الأضحى."
                        )
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("সদকাতুল ফিতর বনাম কুরবানি", "Sadaqatul Fitr vs Qurbani", "زكاة الفطر والأضحية"),
                        detail = LocalizedText(
                            "ঈদুল ফিতরে নামাজের আগে সদকাতুল ফিতর আদায় করা ওয়াজিব। ঈদুল আজহায় ঈদের নামাজের পর সামর্থ্যবানদের জন্য কুরবানি করা ওয়াজিব (হানাফি মতে)।",
                            "Sadaqatul Fitr is given before Eid al-Fitr prayer; Qurbani is offered after Eid al-Adha prayer.",
                            "زكاة الفطر قبل صلاة الفطر، والأضحية بعد صلاة الأضحى."
                        )
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("তাকবিরে তাশরিক", "Takbir-e-Tashriq", "تكبيرات التشريق"),
                        detail = LocalizedText(
                            "ঈদুল আজহায় ৯ই জিলহজ ফজর থেকে ১৩ই জিলহজ আসর পর্যন্ত প্রতি ফরজ নামাজের পর ১ বার তাকবিরে তাশরিক বলা ওয়াজিব এবং পথে উচ্চৈঃস্বরে পড়া হয়।",
                            "In Eid al-Adha, Takbir al-Tashriq is recited from Fajr of 9th Dhul-Hijjah until Asr of 13th Dhul-Hijjah.",
                            "تكبيرات التشريق من فجر يوم عرفة إلى عصر آخر أيام التشريق."
                        ),
                        arabic = "اللَّهُ أَكْبَرُ اللَّهُ أَكْبَرُ لَا إِلَٰهَ إِلَّا اللَّهُ وَاللَّهُ أَكْبَرُ اللَّهُ أَكْبَرُ وَلِلَّهِ الْحَمْدُ",
                        pronunciationBn = "আল্লাহু আকবার আল্লাহু আকবার, লা ইলাহা ইল্লাল্লাহু ওয়াল্লাহু আকবার আল্লাহু আকবার ওয়া লিল্লাহিল হামদ।",
                        meaningBn = "আল্লাহ সর্বশ্রেষ্ঠ, আল্লাহ সর্বশ্রেষ্ঠ, আল্লাহ ছাড়া কোনো সত্য ইলাহ নেই; আল্লাহ সর্বশ্রেষ্ঠ, আল্লাহ সর্বশ্রেষ্ঠ এবং সকল প্রশংসা আল্লাহরই।"
                    )
                )
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. প্রস্তুতি, আজান-ইকামত ছাড়া দাঁড়ানো ও নিয়ত", "1. Preparation & Standing (No Adhan/Iqamah)", "١. الاستعداد والقيام بلا أذان ولا إقامة"),
                    pose = PrayerPoseType.STANDING,
                    explanation = LocalizedText(
                        "ঈদের নামাজে আজান ও ইকামত নেই। ইমামের পেছনে কাতার সোজা করে দাঁড়িয়ে অন্তরে ঈদুল ফিতর বা ঈদুল আজহার ২ রাকাত নামাজের নিয়ত করুন।",
                        "Stand in straight rows behind the Imam with heart intention. No Adhan or Iqamah is called.",
                        "تُقام صلاة العيد بلا أذان ولا إقامة مع النية في القلب."
                    ),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. প্রথম রাকাত: তাকবিরে তাহরিমা ও সানা", "2. First Rak'at: Opening Takbir & Sana", "٢. الركعة الأولى: تكبيرة الإحرام والاستفتاح"),
                    pose = PrayerPoseType.TAKBIR,
                    explanation = LocalizedText(
                        "“আল্লাহু আকবার” বলে কান বরাবর হাত তুলে নাভির নিচে হাত বাঁধুন এবং চুপিচুপি সানা (সুবহানাকা...) পড়ুন।",
                        "Say 'Allahu Akbar', fold hands, and recite Sana silently.",
                        "كبّر للإحرام ثم اقرأ دعاء الاستفتاح سراً."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir, PrayerCommonDuas.sana),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. প্রথম রাকাতের অতিরিক্ত ৩টি তাকবির", "3. First Rak'at: 3 Extra Takbirs", "٣. التكبيرات الزوائد في الركعة الأولى"),
                    pose = PrayerPoseType.EID_EXTRA_TAKBIR,
                    explanation = LocalizedText(
                        "সানার পর ইমামের সাথে ৩টি অতিরিক্ত তাকবির বলুন: ১ম ও ২য় তাকবিরে কান পর্যন্ত হাত তুলে ছেড়ে দেবেন (হাত বাঁধবেন না), আর ৩য় তাকবিরে হাত তুলে নাভির নিচে হাত বেঁধে ফেলবেন।",
                        "Say 3 extra Takbirs raising hands each time: drop hands to sides after the 1st and 2nd Takbir, and fold hands after the 3rd Takbir (Hanafi).",
                        "كبّر ثلاثاً برفع اليدين: أرسلهما في الأولى والثانية، واعقدهما بعد الثالثة."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir),
                    madhabNote = LocalizedText(
                        "শাফেয়ি মাজহাবে ১ম রাকাতে অতিরিক্ত ৭টি তাকবির এবং প্রতি তাকবিরের মাঝে তাসবিহ পড়া মুস্তাহাব।",
                        "Shafi'i school performs 7 extra Takbirs in the 1st Rak'at.",
                        "عند الشافعية: سبع تكبيرات زوائد في الأولى."
                    ),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 4,
                    title = LocalizedText("৪. সূরা ফাতিহা, সূরা পাঠ ও ১ম রাকাতের রুকু-সিজদা", "4. Surah Recitation, Ruku & Sujud (Rak'at 1)", "٤. القراءة والركوع والسجود في الأولى"),
                    pose = PrayerPoseType.RUKU,
                    explanation = LocalizedText(
                        "অতিরিক্ত তাকবির শেষে ইমাম সশব্দে সূরা ফাতিহা ও অন্য একটি সূরা (সুন্নত হিসেবে সূরা আ'লা) পাঠ করবেন; মুক্তাদি চুপ থাকবেন। এরপর সাধারণ নামাজের মতো রুকু, কওমা ও দুটি সিজদা আদায় করে ২য় রাকাতের জন্য দাঁড়াবেন।",
                        "The Imam recites Al-Fatihah and a Surah aloud (Sunnah: Surah Al-A'la), followed by Ruku, Qawmah, and two Sujuds.",
                        "يقرأ الإمام الفاتحة وسورة جهراً ثم يركع ويسجد سجدتين."
                    ),
                    duas = listOf(PrayerCommonDuas.fatihah, PrayerCommonDuas.rukuTasbih, PrayerCommonDuas.sujudTasbih),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 5,
                    title = LocalizedText("৫. দ্বিতীয় রাকাত: সূরা পাঠ ও রুকুর আগে ৩ তাকবির", "5. Second Rak'at: Recitation & 3 Extra Takbirs", "٥. الركعة الثانية: القراءة ثم ٣ تكبيرات قبل الركوع"),
                    pose = PrayerPoseType.EID_EXTRA_TAKBIR,
                    explanation = LocalizedText(
                        "২য় রাকাতে দাঁড়িয়ে ইমাম প্রথমে সূরা ফাতিহা ও আরেকটি সূরা (সুন্নত হিসেবে সূরা গাশিয়াহ) পড়বেন। এরপর রুকুতে যাওয়ার আগে ৩টি অতিরিক্ত তাকবির বলে প্রতিবার হাত তুলে ছেড়ে দেবেন এবং ৪র্থ তাকবির (“আল্লাহু আকবার”) বলে রুকুতে যাবেন।",
                        "In Rak'at 2, the Imam recites Al-Fatihah + a Surah first (Sunnah: Al-Ghashiyah), then says 3 extra Takbirs raising & dropping hands, followed by the 4th Takbir into Ruku (Hanafi).",
                        "في الثانية يقرأ الإمام الفاتحة وسورة ثم يكبر ثلاثاً قبل الركوع ويركع بالتكبيرة الرابعة."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 6,
                    title = LocalizedText("৬. রুকু, সিজদা, বৈঠক ও সালাম ফেরানো", "6. Ruku, Sujud, Final Sitting & Salam", "٦. الركوع والسجود والتشهد والتسليم"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "সাধারণ নামাজের মতো রুকু, কওমা ও দুটি সিজদা শেষ করে শেষ বৈঠকে বসুন। আত্তাহিয়্যাতু, দরুদ ও দোয়ায়ে মাসুরা পড়ে ডানে ও বামে সালাম ফিরিয়ে নামাজ শেষ করুন।",
                        "Complete Ruku, Qawmah, two Sujuds, final Tashahhud, Durood, Dua, and conclude with Salam right and left.",
                        "أتم الركوع والسجدتين والتشهد الأخير ثم سلّم."
                    ),
                    duas = listOf(PrayerCommonDuas.tashahhud, PrayerCommonDuas.duroodIbrahim, PrayerCommonDuas.salam),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 7,
                    title = LocalizedText("৭. ঈদের খুতবা শোনা ও পরের করণীয়", "7. Listening to Eid Khutbah & Sunnah After", "٧. سماع خطبة العيد وما بعدها"),
                    pose = PrayerPoseType.TASHAHHUD,
                    explanation = LocalizedText(
                        "সালামের পর ইমাম দুটি খুতবা দেবেন—মনোযোগ দিয়ে খুতবা শোনা সুন্নত/ওয়াজিব পর্যায়ের গুরুত্বপূর্ণ আমল। এরপর ঈদের মোবারকবাদ বিনিময় (‘তাকাব্বালাল্লাহু মিন্না ওয়া মিনকুম’) এবং ভিন্ন রাস্তা দিয়ে বাড়ি ফেরা সুন্নত (সহিহ বুখারি ৯৮৬)।",
                        "Listen attentively to the two Eid Khutbahs given after the prayer, greet Muslims ('TaqabbalAllahu minna wa minkum'), and return home via a different route (Bukhari 986).",
                        "الاستماع للخطبتين بعد الصلاة وتبادل التهنئة والعودة من طريق آخر."
                    ),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("জুমার খুতবা নামাজের আগে হয়, কিন্তু ঈদের খুতবা নামাজের পরে হয়।", "Unlike Jumu'ah, the Eid Khutbah takes place AFTER the 2-Rak'at prayer (Bukhari 956).", "خطبة العيد بعد الصلاة بخلاف الجمعة."),
                LocalizedText("কেউ যদি জামাত না পান, তবে হানাফি ফিকহে ঈদের নামাজ একা পড়া যায় না (শাফেয়ি মতে একা পড়া যায়)।", "In Hanafi Fiqh, Eid prayer requires congregation; in Shafi'i Fiqh, a missed Eid prayer can be prayed individually.", "صلاة العيد جماعة عند الحنفية، وتجوز منفرداً عند الشافعية.")
            ),
            meta = meta
        )
    }

    private fun buildTahajjudPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সুরা আল-ইসরা ১৭:৭৯; সহিহ বুখারি ১১২০, ১১৪৫, ৯৯০; সহিহ মুসলিম ৭৩৬, ৭৪৯",
                "Quran 17:79; Sahih al-Bukhari 1120, 1145, 990; Muslim 736, 749",
                "الإسراء ٧٩؛ البخاري ١١٢٠، ١١٤٥؛ مسلم ٧٣٦، ٧٤٩"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "tahajjud",
            title = LocalizedText("তাহাজ্জুদ নামাজ", "Tahajjud Prayer (Night Prayer)", "صلاة التهجد"),
            shortIntro = LocalizedText(
                "ফরজ নামাজের পর সর্বশ্রেষ্ঠ নফল নামাজ হলো তাহাজ্জুদ (সহিহ মুসলিম ১১৬৩)। গভীর রাতে ঘুম থেকে উঠে একান্ত মনে আল্লাহর ইবাদত ও দোয়ার শ্রেষ্ঠ সময় এটি।",
                "The most virtuous voluntary prayer after the obligatory prayers (Sahih Muslim 1163), prayed in the quiet depth of night.",
                "أفضل الصلاة بعد الفريضة صلاة الليل (صحيح مسلم ١١٦٣)."
            ),
            totalRakatsAndType = LocalizedText("২ রাকাত করে মোট ২, ৪, ৬, ৮ বা ১২ রাকাত (সর্বোত্তম ৮ রাকাত + বিতর) • নফল", "2 Rak'ats at a time: 2, 4, 6, 8, or more (Prophetic Sunnah often 8 + Witr)", "مثنى مثنى: ٢ إلى ٨ ركعات أو أكثر + الوتر"),
            timeWindow = LocalizedText(
                "এশার নামাজের পর থেকে সুবহে সাদিকের আগ পর্যন্ত; তবে রাতের শেষ তৃতীয়াংশ (সেহরির আগে) সর্বোত্তম সময় (সহিহ বুখারি ১১৪৫)।",
                "After Isha until Fajr; the last third of the night is the most blessed time (Bukhari 1145).",
                "من بعد العشاء إلى طلوع الفجر، وأفضله الثلث الأخير من الليل."
            ),
            preparation = LocalizedText(
                "ঘুম থেকে জেগে মুখ মুছে অজু ও মিসওয়াক করা এবং অন্তরের প্রশান্তি নিয়ে জায়নামাজে দাঁড়ানো (সহিহ বুখারি ১৮৩, ২৪৫)।",
                "Wake up, wipe away sleep, make Wudu, use Miswak if available, and stand calmly.",
                "الاستيقاظ والوضوء والسواك والقيام بخشوع."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে তাহাজ্জুদের ২ রাকাত নফল নামাজের নিয়ত করা: আমি আল্লাহর সন্তুষ্টির জন্য ২ রাকাত তাহাজ্জুদ নামাজ আদায় করছি। (মৌখিক বাক্য বাধ্যতামূলক নয়)।",
                "Intend in the heart: praying 2 Rak'at Nafl of Tahajjud for Allah.",
                "النية في القلب لصلاة ركعتي التهجد."
            ),
            madhabOverview = LocalizedText(
                "হাদিস অনুযায়ী রাতের নামাজ 'মাসনা-মাসনা' অর্থাৎ দুই-দুই রাকাত করে পড়া সুন্নত (সহিহ বুখারি ৯৯০)। দুই রাকাত করে যত রাকাত সহজ হয় পড়ে শেষে বিতর পড়া হয় (যদি এশার পর আগেই বিতর পড়া না হয়ে থাকে)।",
                "Night prayer is prayed in sets of two Rak'ats (Bukhari 990). If Witr was already prayed after Isha, do NOT repeat Witr (Abu Dawud 1439).",
                "صلاة الليل مثنى مثنى (البخاري ٩٩٠)، ولا وتران في ليلة."
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. রাতের শেষ ভাগে ওঠা ও হালকা ২ রাকাত দিয়ে শুরু", "1. Waking & Beginning with 2 Light Rak'ats", "١. القيام والبدء بركعتين خفيفتين"),
                    pose = PrayerPoseType.STANDING,
                    explanation = LocalizedText(
                        "তাহাজ্জুদের জন্য ২ রাকাত করে নিয়ত করুন। সহিহ মুসলিমে (৭৬৮) রাসুলুল্লাহ (সা.) হালকা ২ রাকাত দিয়ে রাতের নামাজ শুরু করার নির্দেশ দিয়েছেন। প্রতি ২ রাকাতের পর সালাম ফেরানো সুন্নত।",
                        "Stand for 2 Rak'ats at a time. Sahih Muslim 768 recommends starting night prayer with two brief Rak'ats.",
                        "البدء بركعتين خفيفتين ثم الزيادة مثنى مثنى (مسلم ٧٦٨)."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. ধীরস্থির কিরাত ও দোয়া", "2. Unhurried Recitation & Reflection", "٢. القراءة بتدبر وخشوع"),
                    pose = PrayerPoseType.HANDS_FOLDED,
                    explanation = LocalizedText(
                        "সানা, সূরা ফাতিহা ও নিজের জানা সূরা বা আয়াতসমূহ ধীরস্থিরভাবে অর্থের দিকে খেয়াল রেখে পড়ুন। তাহাজ্জুদে দীর্ঘ কিরাত বা জানা সূরা বারবার পড়াও জায়েয।",
                        "Recite Sana, Al-Fatihah, and any Quranic Surahs unhurriedly with reflection.",
                        "قراءة الاستفتاح والفاتحة وما تيسر من القرآن بتدبر."
                    ),
                    duas = listOf(PrayerCommonDuas.sana, PrayerCommonDuas.fatihah),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. দীর্ঘ রুকু ও সিজদায় দোয়া", "3. Calm Ruku & Heartfelt Sujud", "٣. إطالة الركوع والسجود والدعاء"),
                    pose = PrayerPoseType.SUJUD,
                    explanation = LocalizedText(
                        "রুকু ও সিজদায় তাসবিহ বেশি বেশি পড়ুন। সিজদায় বান্দা আল্লাহর সবচেয়ে নিকটবর্তী থাকে (সহিহ মুসলিম ৪৮২), তাই সিজদায় মাসনুন আরবি দোয়া করা অত্যন্ত উত্তম।",
                        "In Sujud a servant is closest to Allah (Muslim 482); lengthen Sujud with Tasbih and Prophetic Duas.",
                        "أقرب ما يكون العبد من ربه وهو ساجد، فأكثروا فيه الدعاء (مسلم ٤٨٢)."
                    ),
                    duas = listOf(PrayerCommonDuas.rukuTasbih, PrayerCommonDuas.sujudTasbih),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 4,
                    title = LocalizedText("৪. সালাম ও তাহাজ্জুদের পর দোয়া-ইস্তিগফার", "4. Salam & Post-Tahajjud Dua / Istighfar", "٤. السلام والدعاء والاستغفار بعد التهجد"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "প্রতি ২ রাকাত শেষে আত্তাহিয়্যাতু, দরুদ ও দোয়ায়ে মাসুরা পড়ে সালাম ফেরান। তাহাজ্জুদ শেষে এবং রাতের শেষ তৃতীয়াংশে আল্লাহর কাছে ইস্তিগফার ও কল্যাণ প্রার্থনা করুন—কারণ এই সময়ে আল্লাহ বান্দার দোয়া কবুল করেন (সহিহ বুখারি ১১৪৫)।",
                        "Conclude every 2 Rak'ats with Tashahhud, Durood, and Salam. Afterward, engage in Istighfar and heartfelt Dua in the last third of the night (Bukhari 1145).",
                        "التشهد والتسليم ثم الإكثار من الاستغفار والدعاء في السحر."
                    ),
                    duas = listOf(PrayerCommonDuas.tashahhud, PrayerCommonDuas.duaMasurah, PrayerCommonDuas.salam),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("যদি এশার পর বিতর পড়ে থাকেন তবে তাহাজ্জুদের পর আর বিতর পড়বেন না—এক রাতে দুটি বিতর হয় না (আবু দাউদ ১৪৩৯)।", "If you already prayed Witr after Isha, do not repeat Witr after Tahajjud (Abu Dawud 1439).", "لا وتران في ليلة."),
                LocalizedText("সাহারির আগে অন্তত ২ রাকাত তাহাজ্জুদ ও ইস্তিগফার (أَسْتَغْفِرُ اللَّهَ) পড়া রমজানের অন্যতম শ্রেষ্ঠ আমল (সুরা আয-যারিয়াত ৫১:১৮)।", "Praying even 2 Rak'at before Suhoor with Istighfar is deeply rewarded (Quran 51:18).", "وَبِالْأَسْحَارِ هُمْ يَسْتَغْفِرُونَ.")
            ),
            meta = meta
        )
    }

    private fun buildJanazahPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সহিহ বুখারি ১২৪৫, ১৩৩৪; সহিহ মুসলিম ৯৬৩; আবু দাউদ ৩২০১; তিরমিযী ১০২৪",
                "Sahih al-Bukhari 1245, 1334; Muslim 963; Abu Dawud 3201; Tirmidhi 1024",
                "البخاري ١٢٤٥؛ مسلم ٩٦٣؛ أبو داود ٣٢٠١؛ الترمذي ١٠٢٤"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "janazah",
            title = LocalizedText("জানাজার নামাজ", "Janazah (Funeral) Prayer", "صلاة الجنازة"),
            shortIntro = LocalizedText(
                "মৃত মুসলিমের মাগফিরাত কামনার জন্য ৪ তাকবিরের সাথে দাঁড়িয়ে জানাজার নামাজ আদায় করা ফরজে কিফায়া। গুরুত্বপূর্ণ বিষয়: জানাজার নামাজে কোনো রুকু বা সিজদা নেই!",
                "A communal obligation (Fard Kifayah) prayed standing with 4 Takbirs to supplicate for the deceased. Important: There is NO Ruku and NO Sujud in Janazah prayer!",
                "فرض كفاية بأربع تكبيرات قياماً للدعاء للميت، وليس فيها ركوع ولا سجود."
            ),
            totalRakatsAndType = LocalizedText("দাঁড়িয়ে ৪ তাকবির • ফরজে কিফায়া • কোনো রুকু ও সিজদা নেই", "Standing 4 Takbirs • Fard Kifayah • NO Ruku & NO Sujud", "٤ تكبيرات قياماً • بلا ركوع ولا سجود"),
            timeWindow = LocalizedText("যেকোনো পবিত্র সময়ে (তিন নিষিদ্ধ সময় অর্থাৎ ঠিক সূর্যোদয়, দ্বিপ্রহর ও ঠিক সূর্যাস্ত ব্যতীত) আদায় করা হয়।", "Anytime except the three forbidden sunrise/zenith/sunset moments (Muslim 831).", "تُصلى في أي وقت عدا أوقات النهي الثلاثة."),
            preparation = LocalizedText(
                "মৃত ব্যক্তিকে গোসল ও কাফন পরানোর পর কিবলার দিকে আড়াআড়িভাবে রাখা হয় এবং ইমাম মৃতের বুক/মাথা বরাবর (পুরুষ ও নারীর ক্ষেত্রে সুন্নাহ অনুযায়ী) দাঁড়ান। অজু সহকারে বিজোড় সংখ্যায় (৩, ৫ বা ৭) কাতার করে দাঁড়ানো উত্তম।",
                "Ensure Wudu, align behind the Imam in odd-numbered rows if possible, facing the Qibla.",
                "الوضوء وتراص الصفوف خلف الإمام واستقبال القبلة."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে নিয়ত করবেন: আমি আল্লাহর সন্তুষ্টির জন্য ও এই মৃত ব্যক্তির মাগফিরাতের উদ্দেশ্যে ইমামের পেছনে ৪ তাকবিরে জানাজার ফরজে কিফায়া নামাজ আদায় করছি।",
                "Intend in the heart: praying 4-Takbir Janazah Fard Kifayah for Allah and supplicating for the deceased behind the Imam.",
                "النية في القلب لأداء صلاة الجنازة بأربع تكبيرات والدعاء للميت."
            ),
            madhabOverview = LocalizedText(
                "হানাফি ও শাফেয়ি পার্থক্য: হানাফি ফিকহে ১ম তাকবিরের পর সানা (ওয়া জাল্লা সানাউকা সংযুক্ত বা সাধারণ সানা) পড়া হয় এবং সূরা ফাতিহা পড়া হয় না (শুধু দোয়ার নিয়তে পড়লে ভিন্ন); আর ৪র্থ তাকবিরের পর ডানে ও বামে সালাম ফেরানো হয়। শাফেয়ি মাজহাবে ১ম তাকবিরের পর সূরা ফাতিহা পড়া ফরজ এবং শুধু তাকবিরে তাহরিমা ছাড়াও সব তাকবিরে হাত তোলা হয়।",
                "Hanafi vs Shafi'i: Hanafi recites Sana after 1st Takbir (raising hands only on 1st Takbir) and gives two Salams. Shafi'i recites Surah Al-Fatihah after 1st Takbir, raises hands on every Takbir, and may give one or two Salams.",
                "الحنفية: قراءة الثناء في الأولى ورفع اليدين في الأولى فقط • الشافعية: قراءة الفاتحة ورفع اليدين في كل تكبيرة."
            ),
            specialSection = PrayerSpecialSection(
                title = LocalizedText("প্রাপ্তবয়স্ক পুরুষ, নারী ও শিশুর জানাজার দোয়ার পার্থক্য", "Janazah Dua Differences: Adult Male, Adult Female & Child", "الفرق في دعاء البالغ والبالغة والطفل"),
                highlightNotice = LocalizedText(
                    "সতর্কতা: জানাজার নামাজে কোনো রুকু এবং কোনো সিজদা নেই—পুরো নামাজটি দাঁড়িয়ে ৪টি তাকবিরের মাধ্যমে আদায় করতে হয়।",
                    "Reminder: Janazah prayer has NO Ruku and NO Sujud—the entire prayer is performed standing with 4 Takbirs.",
                    "تنبيه: صلاة الجنازة قيام كله بأربع تكبيرات وليس فيها ركوع ولا سجود."
                ),
                rows = listOf(
                    PrayerComparisonRow(
                        label = LocalizedText("প্রাপ্তবয়স্ক পুরুষ ও নারীর সাধারণ দোয়া (সহিহ হাদিস)", "Adult Male & Female Dua (Sahih Abu Dawud 3201)", "دعاء البالغ والبالغة"),
                        detail = LocalizedText(
                            "প্রাপ্তবয়স্ক পুরুষ ও নারী উভয়ের জন্যই এই প্রসিদ্ধ সহিহ দোয়াটি পড়া যায় (কারণ এতে ذَكَرِنَا وَأُنْثَانَا উভয়েই অন্তর্ভুক্ত)।",
                            "This comprehensive Sahih Dua applies to both adult male and adult female deceased.",
                            "يُقال هذا الدعاء الصحيح للذكر والأنثى من البالغين."
                        ),
                        arabic = "اللَّهُمَّ اغْفِرْ لِحَيِّنَا وَمَيِّتِنَا، وَشَاهِدِنَا وَغَائِبِنَا، وَصَغِيرِنَا وَكَبِيرِنَا، وَذَكَرِنَا وَأُنْثَانَا، اللَّهُمَّ مَنْ أَحْيَيْتَهُ مِنَّا فَأَحْيِهِ عَلَى الْإِسْلَامِ، وَمَنْ تَوَفَّيْتَهُ مِنَّا فَتَوَفَّهُ عَلَى الْإِيمَانِ",
                        pronunciationBn = "আল্লাহুম্মাগফির লিহাইয়িনা ওয়া মায়্যিতিনা, ওয়া শাহিদিনা ওয়া গায়েবিনা, ওয়া সাগীরিনা ওয়া কাবীরিনা, ওয়া জাকারিনা ওয়া উনসানা। আল্লাহুম্মা মান আহইয়াইতাহু মিন্না ফাআহইয়িহী আলাল ইসলাম, ওয়া মান তাওয়াফফাইতাহু মিন্না ফাতাওয়াফফাহু আলাল ঈমান।",
                        meaningBn = "হে আল্লাহ! আমাদের জীবিত ও মৃত, উপস্থিত ও অনুপস্থিত, ছোট ও বড়, পুরুষ ও নারী সকলকে ক্ষমা করুন। হে আল্লাহ! আমাদের মধ্য থেকে যাকে আপনি জীবিত রাখেন তাকে ইসলামের ওপর জীবিত রাখুন এবং যাকে মৃত্যু দেন তাকে ঈমানের ওপর মৃত্যু দিন।",
                        sourceNote = LocalizedText("সুনানে আবু দাউদ ৩২০১; তিরমিযী ১০২৪ (সহিহ)", "Abu Dawud 3201; Tirmidhi 1024 (Sahih)", "أبو داود ٣٢٠١؛ الترمذي ١٠٢٤")
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("প্রাপ্তবয়স্ক পুরুষ বনাম নারী সর্বনাম পার্থক্য (সহিহ মুসলিম ৯৬৩)", "Pronoun Change for Male (هُ) vs Female (هَا)", "الفرق في الضمير للرجل والمرأة"),
                        detail = LocalizedText(
                            "এছাড়া সহিহ মুসলিম (৯৬৩)-এ বর্ণিত দোয়া 'اللَّهُمَّ اغْفِرْ لَهُ وَارْحَمْهُ...' পড়লে পুরুষের ক্ষেত্রে (لَهُ / وَارْحَمْهُ) এবং নারীর ক্ষেত্রে স্ত্রীলিঙ্গ সর্বনাম (لَهَا / وَارْحَمْهَا) ব্যবহার করা হয়।",
                            "When reciting Sahih Muslim 963, use masculine pronouns (lahu / warhamhu) for a man and feminine (laha / warhamha) for a woman.",
                            "في حديث مسلم ٩٦٣ يُقال للمرأة: اللهم اغفر لها وارحمها..."
                        ),
                        sourceNote = LocalizedText("সহিহ মুসলিম, হাদিস ৯৬৩", "Sahih Muslim 963", "صحيح مسلم ٩٦٣")
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("নাবালেগ শিশুর (ছেলে/মেয়ে) জানাজার দোয়া", "Dua for Deceased Child (Boy / Girl)", "دعاء الطفل المتوفى"),
                        detail = LocalizedText(
                            "নাবালেগ শিশুর গুনাহ না থাকায় মাগফিরাতের বদলে পিতামাতার জন্য অগ্রগামী সওয়াব ও সুপারিশকারী হওয়ার দোয়া পড়া হয়। মেয়ে শিশু হলে 'فَرَطًا' ও 'شَافِعَةً وَمُشَفَّعَةً' (হাজা/হাজিহি অনুযায়ী) পড়া হয়।",
                            "Since a child has no sin, supplicate for them to be a forerunner of reward and intercessor for parents (use feminine ending for a girl).",
                            "يُدعى للطفل بأن يكون فرطاً وذخراً وشافعاً لوالديه (وبالتأنيث للأنثى)."
                        ),
                        arabic = "اللَّهُمَّ اجْعَلْهُ لَنَا فَرَطًا، وَاجْعَلْهُ لَنَا أَجْرًا وَذُخْرًا، وَاجْعَلْهُ لَنَا شَافِعًا وَمُشَفَّعًا",
                        pronunciationBn = "আল্লাহুম্মাজ-আলহু লানা ফারাতাও, ওয়াজ-আলহু লানা আজরাও ওয়া যুখরাও, ওয়াজ-আলহু লানা শাফিআও ওয়া মুশাফফাআ। (মেয়ে হলে 'আলহু'-এর স্থানে 'আলহা' এবং 'শাফিআতান ওয়া মুশাফফাআহ')।",
                        meaningBn = "হে আল্লাহ! তাকে আমাদের জন্য অগ্রগামী সওয়াব, প্রতিদান ও সঞ্চয় হিসেবে কবুল করুন এবং আমাদের জন্য সুপারিশকারী ও যার সুপারিশ কবুল করা হয় তেমন বানিয়ে দিন।",
                        sourceNote = LocalizedText("সুনানে বায়হাকি / আল-হিদায়াহ (হানাফি ফিকহ; বুখারি, বাবু সানাঈমুল ফরাত)", "Al-Bayhaqi / Al-Hidayah (Hanafi Fiqh)", "البيهقي؛ الهداية الحنفية")
                    )
                )
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. ১ম তাকবির (তাকবিরে তাহরিমা) ও সানা", "1. First Takbir & Sana", "١. التكبيرة الأولى والاستفتاح"),
                    pose = PrayerPoseType.JANAZAH_STANDING,
                    explanation = LocalizedText(
                        "হাত কান বরাবর তুলে প্রথমবার “আল্লাহু আকবার” বলে নাভির নিচে হাত বাঁধুন এবং চুপিচুপি সানা পড়ুন (হানাফি ফিকহ)। [শাফেয়ি মতে ১ম তাকবিরের পর সূরা ফাতিহা পড়া ফরজ]। পুরো জানাজার নামাজে দাঁড়িয়ে থাকতে হয়—রুকু বা সিজদা নেই।",
                        "Raise hands, say 'Allahu Akbar', fold hands, and recite Sana silently (Hanafi) or Surah Al-Fatihah (Shafi'i). Remain standing—NO Ruku or Sujud.",
                        "التكبيرة الأولى مع رفع اليدين ثم قراءة الاستفتاح (أو الفاتحة عند الشافعية) قياماً بلا ركوع."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir, PrayerCommonDuas.sana),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. ২য় তাকবির ও দরুদ ইবরাহিম", "2. Second Takbir & Durood-e-Ibrahim", "٢. التكبيرة الثانية والصلاة على النبي ﷺ"),
                    pose = PrayerPoseType.JANAZAH_STANDING,
                    explanation = LocalizedText(
                        "হাত না তুলেই (হানাফি মতে; শাফেয়ি মতে হাত তুলে) ২য় বার “আল্লাহু আকবার” বলুন এবং চুপিচুপি দরুদে ইবরাহিম পাঠ করুন।",
                        "Say the 2nd 'Allahu Akbar' (hands remain folded in Hanafi; raised in Shafi'i) and silently recite Durood-e-Ibrahim.",
                        "التكبيرة الثانية ثم قراءة الصلاة الإبراهيمية سراً."
                    ),
                    duas = listOf(PrayerCommonDuas.duroodIbrahim),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. ৩য় তাকবির ও জানাজার দোয়া", "3. Third Takbir & Janazah Dua", "٣. التكبيرة الثالثة والدعاء للميت"),
                    pose = PrayerPoseType.JANAZAH_STANDING,
                    explanation = LocalizedText(
                        "৩য় বার “আল্লাহু আকবার” বলে মৃত ব্যক্তির মাগফিরাত ও রহমতের জন্য জানাজার দোয়া পড়ুন (প্রাপ্তবয়স্ক বা শিশু অনুযায়ী)।",
                        "Say the 3rd 'Allahu Akbar' and recite the Janazah supplication for the deceased (adult or child).",
                        "التكبيرة الثالثة ثم الدعاء للميت بما ورد في السنة."
                    ),
                    duas = listOf(
                        PrayerDuaItem(
                            id = "dua_janazah_step",
                            title = LocalizedText("জানাজার মাসনুন দোয়া (প্রাপ্তবয়স্ক)", "Authentic Janazah Dua (Adult)", "دعاء الجنازة"),
                            arabic = "اللَّهُمَّ اغْفِرْ لِحَيِّنَا وَمَيِّتِنَا، وَشَاهِدِنَا وَغَائِبِنَا، وَصَغِيرِنَا وَكَبِيرِنَا، وَذَكَرِنَا وَأُنْثَانَا، اللَّهُمَّ مَنْ أَحْيَيْتَهُ مِنَّا فَأَحْيِهِ عَلَى الْإِسْلَامِ، وَمَنْ تَوَفَّيْتَهُ مِنَّا فَتَوَفَّهُ عَلَى الْإِيمَانِ",
                            pronunciationBn = "আল্লাহুম্মাগফির লিহাইয়িনা ওয়া মায়্যিতিনা, ওয়া শাহিদিনা ওয়া গায়েবিনা, ওয়া সাগীরিনা ওয়া কাবীরিনা, ওয়া জাকারিনা ওয়া উনসানা। আল্লাহুম্মা মান আহইয়াইতাহু মিন্না ফাআহইয়িহী আলাল ইসলাম, ওয়া মান তাওয়াফফাইতাহু মিন্না ফাতাওয়াফফাহু আলাল ঈমান।",
                            pronunciationEn = "Allahummaghfir lihayyina wa mayyitina wa shahidina wa gha'ibina wa saghirina wa kabirina wa dhakarina wa unthana...",
                            meaning = LocalizedText(
                                "হে আল্লাহ! আমাদের জীবিত ও মৃত, উপস্থিত ও অনুপস্থিত, ছোট ও বড়, পুরুষ ও নারী সকলকে ক্ষমা করুন...",
                                "O Allah, forgive our living and our dead, those present and absent, our young and old, our males and females...",
                                "اللهم اغفر لحينا وميتنا..."
                            ),
                            sourceReference = LocalizedText("আবু দাউদ ৩২০১; তিরমিযী ১০২৪", "Abu Dawud 3201; Tirmidhi 1024", "أبو داود ٣٢٠١؛ الترمذي ١٠٢٤"),
                            hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
                        )
                    ),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 4,
                    title = LocalizedText("৪. ৪র্থ তাকবির ও সালাম ফেরানো", "4. Fourth Takbir & Salam", "٤. التكبيرة الرابعة والتسليم"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "৪র্থ বার “আল্লাহু আকবার” বলুন। হানাফি মতে এরপর কোনো দোয়া না পড়ে ডান দিকে ও বাম দিকে সালাম ফিরিয়ে হাত ছেড়ে দিন এবং জানাজার নামাজ শেষ করুন। (কোনো রুকু বা সিজদা নেই)।",
                        "Say the 4th 'Allahu Akbar', pause briefly, and conclude with Salam to the right and left while standing (no Ruku or Sujud).",
                        "التكبيرة الرابعة ثم التسليم يميناً وشمالاً."
                    ),
                    duas = listOf(PrayerCommonDuas.salam),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("জানাজার নামাজে রুকু, সিজদা এবং আত্তাহিয়্যাতু বসা নেই—পুরোটাই দাঁড়িয়ে ৪ তাকবিরে পড়া হয়।", "Janazah has NO Ruku, NO Sujud, and NO sitting Tashahhud.", "ليس في صلاة الجنازة ركوع ولا سجود ولا تشهد."),
                LocalizedText("কেউ কিছু তাকবির পরে জামাতে শরিক হলে ইমামের সাথে সালাম না ফিরিয়ে দাঁড়িয়ে বাকি তাকবিরগুলো পূর্ণ করে সালাম ফেরাবেন।", "Latecomers join the Imam and complete missed Takbirs before Salam.", "من فاته شيء من التكبيرات قضاه قبل أن يسلم.")
            ),
            meta = meta
        )
    }

    private fun buildTarawihPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সহিহ বুখারি ২০০৯, ২০১০, ২০১২; সহিহ মুসলিম ৭৫৯; মুয়াত্তা মালিক; আল-হিদায়াহ",
                "Sahih al-Bukhari 2009, 2010; Muslim 759; Muwatta Malik; Al-Hidayah",
                "البخاري ٢٠٠٩؛ مسلم ٧٥٩؛ موطأ مالك؛ الهداية"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "tarawih",
            title = LocalizedText("তারাবির নামাজ", "Tarawih Prayer", "صلاة التراويح"),
            shortIntro = LocalizedText(
                "পবিত্র রমজান মাসের বিশেষ ইবাদত কিয়ামুল লাইল বা তারাবির নামাজ। হানাফি, শাফেয়ি ও হাম্বলি ফিকহ এবং বাংলাদেশে প্রচলিত সুন্নত অনুযায়ী জামাতে ২০ রাকাত আদায় করা হয়।",
                "Special Ramadan night prayer (Qiyam al-Layl), performed in sets of 2 Rak'ats after Isha throughout Ramadan.",
                "صلاة التراويح في ليالي شهر رمضان المبارك، مثنى مثنى بعد صلاة العشاء."
            ),
            totalRakatsAndType = LocalizedText("২০ রাকাত সুন্নতে মুয়াক্কাদাহ (হানাফি/জমহুর) • প্রতি ২ রাকাতে সালাম • প্রতি ৪ রাকাতে বিশ্রাম", "20 Rak'ats Sunnah Mu'akkadah (Hanafi/Majority) • 2x2 • Rest every 4 Rak'ats", "٢٠ ركعة سنة مؤكدة عند الحنفية والجمهور (ووردت رواية ٨ ركعات)"),
            timeWindow = LocalizedText("রমজান মাসে এশার ফরজ ও ২ রাকাত সুন্নতের পর থেকে সুবহে সাদিকের আগ পর্যন্ত। (বিতরের আগে বা পরে পড়া যায়, তবে আগে পড়ে শেষে জামাতে বিতর পড়া উত্তম)।", "After Isha Fard & Sunnah until dawn in Ramadan (usually prayed before Witr).", "بعد فرض العشاء وسنتها إلى الفجر."),
            preparation = LocalizedText(
                "সুন্দরভাবে অজু করে এশার ৪ ফরজ ও ২ সুন্নত আদায়ের পর খতম বা সূরা তারাবির জামাতে শরিক হওয়া।",
                "Pray Isha Fard & 2 Sunnah first, then join the Tarawih congregation (or pray at home).",
                "أداء صلاة العشاء أولاً ثم صلاة التراويح جماعة أو فرادى."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে নিয়ত করবেন: আমি আল্লাহর সন্তুষ্টির জন্য পবিত্র রমজানের ২ রাকাত তারাবির সুন্নতে মুয়াক্কাদাহ নামাজ আদায় করছি। (প্রতি ২ রাকাতে নিয়ত করা যথেষ্ট)।",
                "Intend in the heart: praying 2 Rak'at Sunnah of Tarawih for Allah.",
                "النية في القلب لأداء ركعتي التراويح."
            ),
            madhabOverview = LocalizedText(
                "রাকাত সংখ্যা ও মাজহাবভেদে মতামত: উমর (রা.)-এর যুগ থেকে মক্কা-মদিনা ও হানাফি, শাফেয়ি, হাম্বলি চার মাজহাবের অধিকাংশ ইমামের আমল অনুযায়ী ২০ রাকাত তারাবি সুন্নতে মুয়াক্কাদাহ হিসেবে প্রতিষ্ঠিত। অপরদিকে আয়েশা (রা.)-এর হাদিস (বুখারি ২০১৩)-এর আলোকে কিছু আলেম (আহলে হাদিস/সালাফি স্কলারগণ) ৮ রাকাত কিয়ামুল লাইলের মত দিয়ে থাকেন। দুই-দুই রাকাত করে নামাজ পড়া সর্বসম্মত।",
                "Rak'at Views: Hanafi, Shafi'i, and Hanbali majority uphold 20 Rak'ats (practiced since Caliph Umar r.a. & in Makkah/Madinah). Some scholars cite Bukhari 2013 (8 Rak'ats + 3 Witr). Praying in sets of 2 is agreed upon.",
                "الجمهور (الحنفية والشافعية والحنابلة): ٢٠ ركعة كما ثبت في عهد عمر رضي الله عنه • ويرى بعض العلماء الاقتصار على ٨ ركعات استناداً لحديث عائشة رضي الله عنها."
            ),
            specialSection = PrayerSpecialSection(
                title = LocalizedText("তারাবির দোয়া, বিশ্রাম, জামাত ও বিতরের সম্পর্ক", "Tarawih Rest, Dua Authenticity, Jama'at & Witr Relation", "الاستراحة والدعاء والجماعة وعلاقتها بالوتر"),
                rows = listOf(
                    PrayerComparisonRow(
                        label = LocalizedText("প্রতি ৪ রাকাত পর বিশ্রাম (তারউইহা)", "Rest After Every 4 Rak'ats", "الاستراحة بعد كل أربع ركعات"),
                        detail = LocalizedText(
                            "চার রাকাত (অর্থাৎ দুই-দুই রাকাত করে ২ বার) আদায় করার পর কিছুক্ষণ বসে বিশ্রাম নেওয়া মুস্তাহাব—এ কারণেই এর নাম 'তারাবিহ' (বিশ্রাম)।",
                            "Resting briefly after every 4 Rak'ats (two sets of 2) is Sunnah—hence the name 'Tarawih' (resting).",
                            "تُسَنّ الاستراحة بعد كل أربع ركعات، ومنها سُمّيت التراويح."
                        )
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("তারাবির দোয়ার প্রামাণ্যতা (Critical Accuracy Note)", "Tarawih Dua Authenticity Notice", "تنبيه حول الدعاء المشتهر في التراويح"),
                        detail = LocalizedText(
                            "চার রাকাত পর 'সুবহানা যিল মুলকি ওয়াল মালাকুতি...' দোয়াটি রাসুলুল্লাহ (সা.) থেকে সহিহ হাদিসে প্রমাণিত নয়; পরবর্তী যুগের কিছু ফিকহ গ্রন্থে জিকির হিসেবে উল্লেখ থাকায় বাংলাদেশ-ভারতে পড়া হয়। কেউ চাইলে যেকোনো সহিহ জিকির (যেমন: সুবহানাল্লাহ, আলহামদুলিল্লাহ, আল্লাহু আকবার, ইস্তিগফার) বা চুপ থাকতে পারেন।",
                            "Note: 'Subhana dhil-mulki wal-malakuti...' is NOT a Prophetic Hadith; it is a later pious dhikr mentioned in some manuals. You may recite any authentic Tasbih/Istighfar or sit silently.",
                            "تنبيه: دعاء «سبحان ذي الملك والملكوت...» لم يثبت مرفوعاً في السنة، ويُشرع الذكر العام والاستغفار أو السكوت في الاستراحة."
                        ),
                        arabic = "سُبْحَانَ اللَّهِ وَالْحَمْدُ لِلَّهِ وَلَا إِلَٰهَ إِلَّا اللَّهُ وَاللَّهُ أَكْبَرُ",
                        pronunciationBn = "সুবহানাল্লাহি ওয়াল হামদুলিল্লাহি ওয়া লা ইলাহা ইল্লাল্লাহু ওয়াল্লাহু আকবার (বা 'আস্তাগফিরুল্লাহ')।",
                        meaningBn = "আল্লাহ পবিত্র, সকল প্রশংসা আল্লাহর, আল্লাহ ছাড়া কোনো ইলাহ নেই এবং আল্লাহ সর্বশ্রেষ্ঠ।"
                    ),
                    PrayerComparisonRow(
                        label = LocalizedText("জামাতে তারাবি ও বিতরের সম্পর্ক", "Jama'at & Relation to Witr", "الجماعة وعلاقتها بصلاة الوتر"),
                        detail = LocalizedText(
                            "রমজানে মসজিদে জামাতের সাথে তারাবি আদায় করা সুন্নতে মুয়াক্কাদাহ কিফায়াহ এবং পুরুষদের জন্য অত্যন্ত ফজিলতপূর্ণ (জামাতে শেষ পর্যন্ত ইমামের সাথে থাকলে সারা রাত ইবাদতের সওয়াব মেলে — তিরমিযী ৮০৬, সহিহ)। সাধারণত ২০ রাকাত তারাবির পর জামাতেই ৩ রাকাত বিতর আদায় করা হয় (রমজান ছাড়া বিতর জামাতে পড়া হয় না)।",
                            "Praying Tarawih in congregation until the Imam finishes earns the reward of the whole night (Tirmidhi 806, Sahih). In Ramadan, Witr is also prayed in congregation right after Tarawih.",
                            "من قام مع الإمام حتى ينصرف كُتب له قيام ليلة (الترمذي ٨٠٦)، ويُصلى الوتر جماعة بعد التراويح في رمضان."
                        )
                    )
                )
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. দুই রাকাত করে নিয়ত ও নামাজ শুরু", "1. Begin Sets of 2 Rak'ats", "١. الشروع مثنى مثنى"),
                    pose = PrayerPoseType.TAKBIR,
                    explanation = LocalizedText(
                        "এশার ফরজ ও ২ সুন্নত আদায় করে তারাবির নিয়তে “আল্লাহু আকবার” বলে ২ রাকাত নামাজ শুরু করুন। ইমাম সশব্দে সূরা ফাতিহা ও কুরআন তিলাওয়াত করবেন।",
                        "After Isha Fard & Sunnah, begin 2 Rak'ats of Tarawih with Takbir; the Imam recites aloud.",
                        "تكبيرة الإحرام لركعتي التراويح بعد سنة العشاء."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir, PrayerCommonDuas.sana, PrayerCommonDuas.fatihah),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. রুকু, সিজদা ও ২ রাকাত শেষে সালাম", "2. Ruku, Sujud & Salam Every 2 Rak'ats", "٢. الركوع والسجود والتسليم كل ركعتين"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "সাধারণ ২ রাকাত সুন্নতের মতো রুকু, সিজদা, আত্তাহিয়্যাতু, দরুদ ও দোয়ায়ে মাসুরা পড়ে সালাম ফেরাবেন। এভাবে ২ রাকাত করে ৪ রাকাত পূর্ণ হলে একটু বিশ্রাম নেবেন এবং মোট ২০ রাকাত (১০ সালাম) পূর্ণ করবেন।",
                        "Complete Ruku, Sujud, Tashahhud, Durood, and Salam every 2 Rak'ats, resting briefly after every 4 Rak'ats up to 20 Rak'ats.",
                        "أتم ركعتين بالتشهد والتسليم، ثم كرر حتى ٢٠ ركعة مع الاستراحة كل أربع."
                    ),
                    duas = listOf(PrayerCommonDuas.rukuTasbih, PrayerCommonDuas.sujudTasbih, PrayerCommonDuas.tashahhud, PrayerCommonDuas.salam),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. তারাবির পর বিতর জামাত", "3. Witr in Congregation After Tarawih", "٣. صلاة الوتر جماعة بعد التراويح"),
                    pose = PrayerPoseType.STANDING,
                    explanation = LocalizedText(
                        "২০ রাকাত তারাবি শেষ হলে ইমামের সাথে ৩ রাকাত বিতর নামাজ জামাতে আদায় করুন (রমজানে এটি সুন্নত ও প্রচলিত উত্তম আমল)।",
                        "Once Tarawih finishes, pray 3 Rak'at Witr in congregation with the Imam.",
                        "بعد التراويح تُصلى صلاة الوتر جماعة في رمضان."
                    ),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("তাড়াহুড়ো করে কুরআন এমন দ্রুত পড়া অনুচিত যাতে তাজবিদ ও উচ্চারণ নষ্ট হয়।", "Avoid rushing Quran recitation during Tarawih so Tajwid and clarity remain intact.", "الترتيل والخشوع أولى من السرعة المخلة."),
                LocalizedText("তারাবির মাঝে ৪ রাকাত পর বিশ্রামের জন্য কোনো নির্দিষ্ট দোয়া বাধ্যতামূলক নয়; সহিহ জিকির বা দোয়া পড়াই উত্তম।", "No specific fixed Dua is mandatory during the 4-Rak'at rest; use authentic Dhikr.", "لا يتعين دعاء مخصوص في الاستراحة.")
            ),
            meta = meta
        )
    }

    private fun buildIstikharaPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সহিহ বুখারি, হাদিস ১১৬২, ৬৩৮২, ৭৩৯০",
                "Sahih al-Bukhari 1162, 6382, 7390",
                "صحيح البخاري ١١٦٢، ٦٣٨٢، ٧٣٩٠"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "istikhara",
            title = LocalizedText("ইস্তিখারার নামাজ", "Istikhara Prayer", "صلاة الاستخارة"),
            shortIntro = LocalizedText(
                "ইস্তিখারা অর্থ আল্লাহর কাছে কল্যাণ কামনা করা। জীবনের গুরুত্বপূর্ণ বৈধ সিদ্ধান্তে (যেমন—বিবাহ, ব্যবসা, চাকরি বা সফর) দ্বিধা হলে ২ রাকাত নফল নামাজ পড়ে ইস্তিখারার দোয়া করা সুন্নত।",
                "Istikhara means seeking Allah's goodness and guidance when deciding on a permissible important matter (marriage, work, travel, etc.).",
                "طلب الخيرة من الله تعالى عند العزم على أمر مباح مهم."
            ),
            totalRakatsAndType = LocalizedText("২ রাকাত নফল নামাজ + ইস্তিখারার মাসনুন দোয়া", "2 Rak'ats Nafl Prayer + Istikhara Dua", "ركعتان نفل + دعاء الاستخارة"),
            timeWindow = LocalizedText("যেকোনো পবিত্র সময়ে (নামাজের নিষিদ্ধ তিন সময় ব্যতীত) পড়া যায়।", "Anytime except the 3 prohibited prayer times.", "تُصلى في أي وقت غير أوقات النهي."),
            preparation = LocalizedText(
                "যেকোনো বিষয়ে পক্ষপাতিত্ব ছাড়া মনকে মুক্ত রেখে অজু করে পবিত্র অবস্থায় ২ রাকাত নফল নামাজ আদায় করা।",
                "Keep an open heart free of stubborn bias, make Wudu, and pray 2 Rak'ats of Nafl.",
                "الوضوء وتفويض الأمر لله بقلب خالٍ من الهوى."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে নিয়ত করবেন: আমি আল্লাহর কাছে কল্যাণ কামনার উদ্দেশ্যে ২ রাকাত ইস্তিখারার নফল নামাজ আদায় করছি।",
                "Intend in the heart: praying 2 Rak'at Nafl of Istikhara seeking Allah's guidance.",
                "النية في القلب لركعتي الاستخارة."
            ),
            madhabOverview = LocalizedText(
                "দোয়া পড়ার সময়: হানাফি ও শাফেয়ি উভয় মাজহাবেই ২ রাকাত নফল নামাজের সালাম ফেরানোর পর ইস্তিখারার দোয়া পড়া সুন্নত (যেমন হাদিসে এসেছে: 'থুম্মা লি-ইয়াকুল')। কেউ চাইলে সালামের আগে শেষ বৈঠকেও দোয়ার পর সালাম ফেরাতে পারেন।",
                "Timing of Dua: In both Hanafi and Shafi'i schools, the Istikhara Dua is recited right after concluding the 2 Rak'ats with Salam (Bukhari 1162).",
                "يُقرأ دعاء الاستخارة بعد السلام من الركعتين عند الحنفية والشافعية."
            ),
            specialSection = PrayerSpecialSection(
                title = LocalizedText("ইস্তিখারার পর করণীয় ও স্বপ্ন সংক্রান্ত ভুল ধারণা", "After Istikhara & Dream Clarification", "ما بعد الاستخارة وحقيقة الرؤيا"),
                highlightNotice = LocalizedText(
                    "গুরুত্বপূর্ণ স্পষ্টীকরণ: ইস্তিখারার পর স্বপ্ন দেখা মোটেও বাধ্যতামূলক নয়! কোনো স্বপ্ন দেখা না গেলেও ইস্তিখারা আদায় হয়ে যায়।",
                    "Crucial Clarification: Seeing a dream after Istikhara is NOT mandatory or required! Istikhara is complete without any dream.",
                    "تنبيه مهم: لا يُشترط رؤية منام بعد الاستخارة أبداً؛ فالتوفيق يُعرف بالتيسير وانشراح الصدر."
                ),
                rows = listOf(
                    PrayerComparisonRow(
                        label = LocalizedText("ইস্তিখারার পর কীভাবে ফলাফল বুঝবেন?", "How to Proceed After Istikhara?", "ماذا يفعل المسلم بعد الاستخارة؟"),
                        detail = LocalizedText(
                            "১. অভিজ্ঞ ও বিশ্বস্ত মানুষদের সাথে পরামর্শ (মাশওয়ারা) করুন।\n" +
                                "২. এরপর যে দিকটিতে মন প্রশস্ত হয় (ইনশিরাহুস সাদর) এবং আল্লাহর পক্ষ থেকে পথ সহজ হয়ে যায়, বিসমিল্লাহ বলে সেদিকে অগ্রসর হোন।\n" +
                                "৩. যদি কোনো কাজে বারবার বাধা আসে বা মন অস্থির থাকে, তবে তা থেকে বিরত থাকাই আল্লাহর কল্যাণের ইঙ্গিত হতে পারে।\n" +
                                "৪. প্রয়োজনে একাধিক দিন (৩ বা ৭ বার পর্যন্ত) ইস্তিখারা পুনরাবৃত্তি করা যায়।",
                            "1. Consult trustworthy, knowledgeable people (Shura).\n" +
                                "2. Move forward with whatever your heart feels inclined toward and Allah facilitates.\n" +
                                "3. If obstacles arise repeatedly or the heart turns away, trust that Allah averted harm.\n" +
                                "4. You may repeat Istikhara on subsequent days if still undecided.",
                            "١. استشارة أهل الخبرة والأمانة.\n٢. الإقدام على ما ينشرح له الصدر وتتيسر أسبابه.\n٣. الرضا بتيسير الله أو صرفه للأمر."
                        )
                    )
                )
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. ২ রাকাত নফল নামাজ আদায়", "1. Pray 2 Rak'ats of Nafl", "١. صلاة ركعتين نفل"),
                    pose = PrayerPoseType.STANDING,
                    explanation = LocalizedText(
                        "অন্যান্য নফল নামাজের মতো সম্পূর্ণ মনোযোগ দিয়ে ২ রাকাত নফল নামাজ আদায় করুন। ১ম রাকাতে সূরা ফাতিহার পর সূরা কাফিরুন এবং ২য় রাকাতে সূরা ফাতিহার পর সূরা ইখলাস পড়া উত্তম বলে কিছু আলেম পরামর্শ দিয়েছেন (তবে যেকোনো সূরা পড়াই যথেষ্ট ও সহিহ হাদিসসম্মত)।",
                        "Pray 2 normal Rak'ats of Nafl with any Surahs after Al-Fatihah, concluding with Tashahhud, Durood, and Salam.",
                        "صلّ ركعتين من غير الفريضة بأي سورة بعد الفاتحة ثم سلّم."
                    ),
                    duas = listOf(PrayerCommonDuas.takbir, PrayerCommonDuas.fatihah, PrayerCommonDuas.surahIkhlas, PrayerCommonDuas.salam),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. সালামের পর হাত তুলে ইস্তিখারার দোয়া পাঠ", "2. Recite the Istikhara Dua After Salam", "٢. قراءة دعاء الاستخارة بعد السلام"),
                    pose = PrayerPoseType.TASHAHHUD,
                    explanation = LocalizedText(
                        "নামাজ শেষে কিবলামুখী বসে দুই হাত তুলে (দরুদ শরীফসহ) সহিহ বুখারিতে বর্ণিত ইস্তিখারার দোয়াটি পড়ুন। দোয়ার ভেতরে 'هَٰذَا الْأَمْرَ' (হাজাল আমরা) বলার সময় নিজের সেই নির্দিষ্ট কাজটির কথা অন্তরে স্মরণ করুন (যেমন—বিবাহ, চাকরি ইত্যাদি)।",
                        "After Salam, raise hands and recite the authentic Istikhara Dua from Sahih al-Bukhari 1162. When reaching 'hadhal-amr' (this matter), keep your specific decision in mind.",
                        "ارفع يديك بعد السلام واقرأ دعاء الاستخارة، واستحضر حاجتك عند قولك «هذا الأمر»."
                    ),
                    duas = listOf(
                        PrayerDuaItem(
                            id = "dua_istikhara_main",
                            title = LocalizedText("ইস্তিখারার মাসনুন দোয়া", "Authentic Istikhara Dua", "دعاء الاستخارة"),
                            arabic = "اللَّهُمَّ إِنِّي أَسْتَخِيرُكَ بِعِلْمِكَ، وَأَسْتَقْدِرُكَ بِقُدْرَتِكَ، وَأَسْأَلُكَ مِنْ فَضْلِكَ الْعَظِيمِ، فَإِنَّكَ تَقْدِرُ وَلَا أَقْدِرُ، وَتَعْلَمُ وَلَا أَعْلَمُ، وَأَنْتَ عَلَّامُ الْغُيُوبِ، اللَّهُمَّ إِنْ كُنْتَ تَعْلَمُ أَنَّ هَٰذَا الْأَمْرَ خَيْرٌ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي فَقْدُرْهُ لِي وَيَسِّرْهُ لِي ثُمَّ بَارِكْ لِي فِيهِ، وَإِنْ كُنْتَ تَعْلَمُ أَنَّ هَٰذَا الْأَمْرَ شَرٌّ لِي فِي دِينِي وَمَعَاشِي وَعَاقِبَةِ أَمْرِي فَاصْرِفْهُ عَنِّي وَاصْرِفْنِي عَنْهُ وَاقْدُرْ لِيَ الْخَيْرَ حَيْثُ كَانَ ثُمَّ أَرْضِنِي بِهِ",
                            pronunciationBn = "আল্লাহুম্মা ইন্নী আসতাখীরুকা বি-ইলমিকা, ওয়া আসতাকদিরুকা বিকুদরাতিকা, ওয়া আসআলুকা মিন ফাদলিকাল আজীম। ফা-ইন্নাকা তাকদিরু ওয়া লা আকদিরু, ওয়া তা'লামু ওয়া লা আ'লামু, ওয়া আনতা আল্লামুল গুয়ূব। আল্লাহুম্মা ইন কুনতা তা'লামু আন্না হাজাল আমরা খাইরুল লী ফী দীনী ওয়া মাআশী ওয়া আকিবাতি আমরী ফাকদুরহু লী ওয়া ইয়াসসিরহু লী ছুম্মা বারিক লী ফীহ। ওয়া ইন কুনতা তা'লামু আন্না হাজাল আমরা শাররুল লী ফী দীনী ওয়া মাআশী ওয়া আকিবাতি আমরী ফাসরিফহু আন্নী ওয়াসরিফনী আনহু ওয়াকদুর লিয়াল খাইরা হাইছু কানা ছুম্মা আরদিনী বিহ।",
                            pronunciationEn = "Allahumma inni astakhiruka bi-'ilmika, wa astaqdiruka bi-qudratika, wa as'aluka min fadlikal-'azim. Fa-innaka taqdiru wa la aqdiru, wa ta'lamu wa la a'lamu, wa Anta 'Allamul-ghuyub...",
                            meaning = LocalizedText(
                                "হে আল্লাহ! আমি আপনার জ্ঞানের মাধ্যমে আপনার কাছে কল্যাণ কামনা করছি এবং আপনার শক্তির মাধ্যমে সামর্থ্য প্রার্থনা করছি এবং আপনার মহান অনুগ্রহ চাচ্ছি। নিশ্চয়ই আপনি সক্ষম, আমি অক্ষম; আপনি জানেন, আমি জানি না; এবং আপনি অদৃশ্য বিষয়ে পরিজ্ঞাত। হে আল্লাহ! আপনার জ্ঞানে যদি এই বিষয়টি আমার দ্বীন, জীবন-জীবিকা ও পরিণামের দিক থেকে কল্যাণকর হয়, তবে তা আমার জন্য নির্ধারিত ও সহজ করে দিন এবং তাতে বরকত দান করুন। আর যদি আপনার জ্ঞানে এই বিষয়টি আমার দ্বীন, জীবন-জীবিকা ও পরিণামের জন্য ক্ষতিকর হয়, তবে তা আমার থেকে এবং আমাকে তা থেকে ফিরিয়ে নিন, এবং যেখানেই কল্যাণ থাকুক তা আমার জন্য নির্ধারিত করে তাতে আমাকে সন্তুষ্ট রাখুন।",
                                "O Allah, I seek Your guidance through Your knowledge, and ability through Your power, and ask You of Your great bounty. For You have power and I do not, You know and I do not, and You are the Knower of the unseen...",
                                "دعاء الاستخارة كاملاً كما في صحيح البخاري ١١٦٢."
                            ),
                            sourceReference = LocalizedText("সহিহ বুখারি ১১৬২", "Sahih al-Bukhari 1162", "صحيح البخاري ١١٦٢"),
                            hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
                        )
                    ),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("হারাম বা ফরজ বিষয়ে ইস্তিখারা করা হয় না (ফরজ অবশ্যপালনীয় এবং হারাম বর্জনীয়)।", "Istikhara is only for permissible choices, not obligatory or forbidden matters.", "الاستخارة في المباحات فقط."),
                LocalizedText("স্বপ্ন দেখার অপেক্ষা করে জরুরি কাজ আটকে রাখবেন না—ইস্তিখারার পর পরামর্শ করে আল্লাহর ওপর ভরসা (তাওয়াক্কুল) করে পদক্ষেপ নিন।", "Do not wait passively for a dream; consult wise advisors and rely on Allah.", "لا يُشترط رؤية منام، بل يُعمل بالتيسير والمشورة.")
            ),
            meta = meta
        )
    }

    private fun buildWitrPrayer(): PrayerGuideDetail {
        val meta = ReligiousMeta(
            sourceReference = LocalizedText(
                "সহিহ বুখারি ৯৯৮; সহিহ মুসলিম ৭৫১; তিরমিযী ৪৬৪; আবু দাউদ ১৪২৫; বায়হাকি ২/২১০; আল-হিদায়াহ",
                "Sahih al-Bukhari 998; Muslim 751; Tirmidhi 464; Abu Dawud 1425; Al-Hidayah",
                "البخاري ٩٩٨؛ مسلم ٧٥١؛ الترمذي ٤٦٤؛ أبو داود ١٤٢٥؛ الهداية"
            ),
            verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
        )
        return PrayerGuideDetail(
            id = "witr",
            title = LocalizedText("বিতরের নামাজ", "Witr Prayer", "صلاة الوتر"),
            shortIntro = LocalizedText(
                "রাতের নামাজের সমাপ্তিকারী বিজোড় রাকাতের নামাজ বিতর। হানাফি ফিকহ অনুযায়ী ৩ রাকাত বিতর নামাজ ওয়াজিব। (শাফেয়ি মাজহাবে বিতর সুন্নতে মুয়াক্কাদাহ, ১ বা ৩ রাকাত ২+১ ভাবে পড়া যায়)।",
                "The odd-numbered prayer concluding the night prayers. In Hanafi Fiqh, 3-Rak'at Witr is Wajib; in Shafi'i Fiqh, it is Sunnah Mu'akkadah (1 or 2+1 Rak'ats).",
                "صلاة الوتر: ٣ ركعات واجبة عند الحنفية، وسنة مؤكدة عند الشافعية (ركعة أو ثلاثاً)."
            ),
            totalRakatsAndType = LocalizedText("৩ রাকাত ওয়াজিব (হানাফি — এক সালামে) • দোয়ায়ে কুনুতসহ", "3 Rak'ats Wajib (Hanafi — single Salam) • Includes Dua Qunoot", "٣ ركعات واجبة عند الحنفية بتسليمة واحدة"),
            timeWindow = LocalizedText("এশার ফরজ আদায়ের পর থেকে সুবহে সাদিকের আগ পর্যন্ত। (তাহাজ্জুদ পড়া নিশ্চিত থাকলে শেষ রাতে পড়া উত্তম — সহিহ মুসলিম ৭৫৫)।", "After Isha Fard until true dawn. Best delayed to late night if confident of waking (Muslim 755).", "من بعد العشاء إلى طلوع الفجر."),
            preparation = LocalizedText(
                "এশার ফরজ ও ২ সুন্নত আদায়ের পর পবিত্র অজু ও শান্ত মন নিয়ে কিবলামুখী দাঁড়ানো।",
                "Perform after Isha Fard and Sunnah in a state of Wudu.",
                "تُصلى بعد فرض العشاء وسنتها."
            ),
            niyyahGuidance = LocalizedText(
                "অন্তরে নিয়ত করবেন: আমি আল্লাহর সন্তুষ্টির জন্য ৩ রাকাত বিতরের ওয়াজিব নামাজ আদায় করছি। (মৌখিক নির্দিষ্ট বাক্য বাধ্যতামূলক নয়)।",
                "Intend in the heart: praying 3 Rak'at Witr for Allah.",
                "النية في القلب لصلاة الوتر."
            ),
            madhabOverview = LocalizedText(
                "হানাফি ও শাফেয়ি পার্থক্য:\n" +
                    "• হানাফি মাজহাব: এক সালামে ৩ রাকাত; ২য় রাকাতে বৈঠক (আত্তাহিয়্যাতু) ও ৩য় রাকাতে কিরাত শেষে রুকুর আগে তাকবির বলে কান পর্যন্ত হাত তুলে দোয়ায়ে কুনুত ('আল্লাহুম্মা ইন্না নাস্তাঈনুকা...') পড়া ওয়াজিব।\n" +
                    "• শাফেয়ি মাজহাব: ২ রাকাত পড়ে সালাম ফিরিয়ে আলাদা ১ রাকাত (অথবা একসাথে ৩ রাকাত এক বৈঠকে) পড়া যায়; এবং রমজানের শেষার্ধে রুকু থেকে ওঠার পর 'আল্লাহুম্মাহদিনী ফীমান হাদাইত...' কুনুত পড়া সুন্নত।",
                "Hanafi vs Shafi'i:\n" +
                    "• Hanafi: 3 Rak'ats with 1 Salam; sit after 2nd Rak'at for Attahiyyat; in 3rd Rak'at after recitation, say Takbir raising hands and recite Qunoot BEFORE Ruku.\n" +
                    "• Shafi'i: Commonly 2 + 1 Rak'ats; Qunoot ('Allahummah-dini...') is recited AFTER rising from Ruku in the final Rak'at during the second half of Ramadan.",
                "الحنفية: ثلاث ركعات متصلة بتسليمة واحدة والقنوت قبل الركوع • الشافعية: ركعتان ثم ركعة، والقنوت بعد الركوع في النصف الثاني من رمضان."
            ),
            steps = listOf(
                PrayerStepItem(
                    stepNumber = 1,
                    title = LocalizedText("১. প্রথম ও দ্বিতীয় রাকাত আদায়", "1. First & Second Rak'ats", "١. الركعة الأولى والثانية والتشهد الأول"),
                    pose = PrayerPoseType.HANDS_FOLDED,
                    explanation = LocalizedText(
                        "হানাফি ফিকহ অনুযায়ী তাকবিরে তাহরিমা বলে হাত বেঁধে সানা, সূরা ফাতিহা ও অন্য সূরা (১ম রাকাতে সূরা আ'লা, ২য় রাকাতে সূরা কাফিরুন পড়া মুস্তাহাব) পড়ে রুকু-সিজদা করে ২য় রাকাত শেষে প্রথম বৈঠকে শুধু আত্তাহিয়্যাতু পড়ে ৩য় রাকাতের জন্য দাঁড়িয়ে যান।",
                        "Pray Rak'ats 1 and 2 like regular prayer (Sunnah Surahs: Al-A'la in 1st, Al-Kafirun in 2nd), sit after 2nd Rak'at for Attahiyyat only, then stand for the 3rd Rak'at.",
                        "صلّ الركعتين الأوليين مع التشهد الأول بعد الثانية ثم قم للثالثة."
                    ),
                    duas = listOf(PrayerCommonDuas.sana, PrayerCommonDuas.fatihah, PrayerCommonDuas.tashahhud),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 2,
                    title = LocalizedText("২. তৃতীয় রাকাতের কিরাত ও তাকবির দিয়ে কুনুতের প্রস্তুতি", "2. Third Rak'at Recitation & Takbir for Qunoot", "٢. القراءة في الثالثة وتكبيرة القنوت"),
                    pose = PrayerPoseType.TAKBIR,
                    explanation = LocalizedText(
                        "৩য় রাকাতে সূরা ফাতিহা এবং অন্য একটি সূরা (সুন্নত হিসেবে সূরা ইখলাস) পড়ুন। এরপর রুকুতে না গিয়ে “আল্লাহু আকবার” বলে কান বরাবর দুই হাত তুলে পুনরায় নাভির নিচে হাত বেঁধে দোয়ায়ে কুনুত পাঠ করুন (হানাফি ফিকহ)।",
                        "In the 3rd Rak'at, recite Surah Al-Fatihah and another Surah (Sunnah: Al-Ikhlas). Then before Ruku, say 'Allahu Akbar', raise hands to earlobes, fold them again, and recite Dua Qunoot (Hanafi).",
                        "في الثالثة اقرأ الفاتحة وسورة (كالإخلاص)، ثم كبّر رافعاً يديك قبل الركوع واقرأ القنوت."
                    ),
                    duas = listOf(PrayerCommonDuas.fatihah, PrayerCommonDuas.surahIkhlas, PrayerCommonDuas.takbir),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 3,
                    title = LocalizedText("৩. দোয়ায়ে কুনুত পাঠ", "3. Reciting Dua Qunoot", "٣. دعاء القنوت"),
                    pose = PrayerPoseType.HANDS_FOLDED,
                    explanation = LocalizedText(
                        "হাত বাঁধা অবস্থায় চুপিচুপি হানাফি ফিকহে প্রচলিত দোয়ায়ে কুনুত পাঠ করুন। (যদি কারো মুখস্থ না থাকে তবে সাময়িকভাবে রাব্বানা আতিনা... বা আল্লাহর কাছে ক্ষমা প্রার্থনামূলক সহজ দোয়া পড়া যায় এবং ধীরে ধীরে মুখস্থ করে নেওয়া উচিত)।",
                        "Recite Dua Qunoot silently while standing before Ruku (or the Sahih Sunnah Qunoot in the Shafi'i school).",
                        "اقرأ دعاء القنوت سراً بخشوع."
                    ),
                    duas = listOf(
                        PrayerDuaItem(
                            id = "dua_qunoot_hanafi",
                            title = LocalizedText("দোয়ায়ে কুনুত (হানাফি ফিকহ / উমর রা.-এর বর্ণনা)", "Dua Qunoot (Hanafi / Narration of Umar r.a.)", "دعاء القنوت (المشهور عند الحنفية)"),
                            arabic = "اللَّهُمَّ إِنَّا نَسْتَعِينُكَ وَنَسْتَغْفِرُكَ وَنُؤْمِنُ بِكَ وَنَتَوَكَّلُ عَلَيْكَ وَنُثْنِي عَلَيْكَ الْخَيْرَ وَنَشْكُرُكَ وَلَا نَكْفُرُكَ وَنَخْلَعُ وَنَتْرُكُ مَنْ يَفْجُرُكَ، اللَّهُمَّ إِيَّاكَ نَعْبُدُ وَلَكَ نُصَلِّي وَنَسْجُدُ وَإِلَيْكَ نَسْعَىٰ وَنَحْفِدُ وَنَرْجُو رَحْمَتَكَ وَنَخْشَىٰ عَذَابَكَ إِنَّ عَذَابَكَ بِالْكُفَّارِ مُلْحِقٌ",
                            pronunciationBn = "আল্লাহুম্মা ইন্না নাসতাঈনুকা ওয়া নাসতাগফিরুকা ওয়া নু'মিনু বিকা ওয়া নাতাওয়াক্কালু আলাইকা ওয়া নুছনী আলাইকাল খাইর, ওয়া নাশকুরুকা ওয়া লা নাকফুরুকা ওয়া নাখলাউ ওয়া নাতরুকু মাইঁ-ইয়াফজুরুক। আল্লাহুম্মা ইয়্যাকা না'বুদু ওয়া লাকা নুসাল্লী ওয়া নাসজুদু ওয়া ইলাইকা নাস'আ ওয়া নাহফিদু ওয়া নারজু রাহমাতাকা ওয়া নাখশা আজাবাকা, ইন্না আজাবাকা বিল কুফফারি মুলহিক।",
                            pronunciationEn = "Allahumma inna nasta'inuka wa nastaghfiruka wa nu'minu bika wa natawakkalu 'alayka wa nuthni 'alaykal-khayr...",
                            meaning = LocalizedText(
                                "হে আল্লাহ! আমরা আপনারই সাহায্য চাই, আপনারই কাছে ক্ষমা চাই, আপনার প্রতি ঈমান রাখি, আপনার ওপর ভরসা করি, আপনার উত্তম প্রশংসা করি, আপনার কৃতজ্ঞতা আদায় করি এবং অকৃতজ্ঞ হই না; আর যে আপনার অবাধ্য হয় তাকে পরিত্যাগ করি। হে আল্লাহ! আমরা কেবল আপনারই ইবাদত করি, আপনারই জন্য নামাজ পড়ি ও সিজদা করি, আপনারই দিকে ধাবিত হই ও আনুগত্যের জন্য প্রস্তুত থাকি; আপনার রহমতের আশা করি এবং আপনার শাস্তিকে ভয় করি। নিশ্চয়ই আপনার শাস্তি কাফিরদের ওপর পতিত হবে।",
                                "O Allah, we seek Your help, ask Your forgiveness, believe in You, rely upon You, praise You well, thank You and do not disbelieve in You... O Allah, You alone we worship, to You we pray and prostrate...",
                                "دعاء القنوت المأثور عن عمر بن الخطاب رضي الله عنه."
                            ),
                            sourceReference = LocalizedText(
                                "সুনানুল কুবরা লিল-বায়হাকি ২/২১০ (উমর রা. থেকে সহিহ সনদ); আল-হিদায়াহ",
                                "Al-Sunan al-Kubra lil-Bayhaqi 2/210 (Sahih chain to Umar r.a.); Al-Hidayah",
                                "السنن الكبرى للبيهقي ٢/٢١٠؛ الهداية الحنفية"
                            ),
                            hadithGrade = LocalizedText("সাহাবির সহিহ আসার", "Sahih Athar", "أثر صحيح")
                        ),
                        PrayerDuaItem(
                            id = "dua_qunoot_shafii",
                            title = LocalizedText("নববী দোয়ায়ে কুনুত (হাসান বিন আলি রা. / শাফেয়ি মাজহাব)", "Prophetic Qunoot (Abu Dawud 1425 / Shafi'i)", "دعاء القنوت (حديث الحسن بن علي)"),
                            arabic = "اللَّهُمَّ اهْدِنِي فِيمَنْ هَدَيْتَ، وَعَافِنِي فِيمَنْ عَافَيْتَ، وَتَوَلَّنِي فِيمَنْ تَوَلَّيْتَ، وَبَارِكْ لِي فِيمَا أَعْطَيْتَ، وَقِنِي شَرَّ مَا قَضَيْتَ، فَإِنَّكَ تَقْضِي وَلَا يُقْضَىٰ عَلَيْكَ، إِنَّهُ لَا يَذِلُّ مَنْ وَالَيْتَ، تَبَارَكْتَ رَبَّنَا وَتَعَالَيْتَ",
                            pronunciationBn = "আল্লাহুম্মাহদিনী ফীমান হাদাইত, ওয়া আফিনী ফীমান আফাইত, ওয়া তাওয়াল্লানী ফীমান তাওয়াল্লাইত, ওয়া বারিক লী ফীমা আ'তাইত, ওয়া কিনী শাররা মা কাদাইত, ফা-ইন্নাকা তাকদী ওয়া লা ইউকদা আলাইক, ইন্নাহু লা ইয়াযিল্লু মাও ওয়ালাইত, তাবারাকতা রাব্বানা ওয়া তাআলাইত।",
                            pronunciationEn = "Allahummah-dini fiman hadayt, wa 'afini fiman 'afayt, wa tawallani fiman tawallayt, wa barik li fima a'tayt, wa qini sharra ma qadayt...",
                            meaning = LocalizedText(
                                "হে আল্লাহ! আপনি যাদের হিদায়াত দিয়েছেন তাদের সাথে আমাকেও হিদায়াত দিন, যাদের নিরাপত্তা দিয়েছেন আমাকেও দিন, যাদের অভিভাবক হয়েছেন আমারও অভিভাবক হোন, যা দান করেছেন তাতে বরকত দিন এবং আপনি যা ফয়সালা করেছেন তার অকল্যাণ থেকে আমাকে রক্ষা করুন...",
                                "O Allah, guide me among those You have guided, pardon me among those You have pardoned, turn to me in friendship among those on whom You have turned in friendship...",
                                "حديث الحسن بن علي رضي الله عنهما — أبو داود ١٤٢٥."
                            ),
                            sourceReference = LocalizedText("সুনানে আবু দাউদ ১৪২৫; জামে তিরমিযী ৪৬৪", "Abu Dawud 1425; Tirmidhi 464", "أبو داود ١٤٢٥؛ الترمذي ٤٦٤"),
                            hadithGrade = LocalizedText("সহিহ", "Sahih", "صحيح")
                        )
                    ),
                    meta = meta
                ),
                PrayerStepItem(
                    stepNumber = 4,
                    title = LocalizedText("৪. রুকু, সিজদা, শেষ বৈঠক ও সালাম", "4. Ruku, Sujud, Final Sitting & Salam", "٤. الركوع والسجود والتشهد والتسليم"),
                    pose = PrayerPoseType.SALAM,
                    explanation = LocalizedText(
                        "দোয়ায়ে কুনুত শেষে “আল্লাহু আকবার” বলে রুকুতে যান এবং রুকু-কওমা ও দুই সিজদা শেষ করে শেষ বৈঠকে বসুন। আত্তাহিয়্যাতু, দরুদ ও দোয়ায়ে মাসুরা পড়ে ডানে ও বামে সালাম ফিরিয়ে বিতর নামাজ সম্পন্ন করুন।",
                        "After Qunoot, say 'Allahu Akbar' into Ruku, perform Qawmah and two Sujuds, sit for final Tashahhud, Durood, Dua, and end with Salam.",
                        "اركع بعد القنوت ثم اسجد سجدتين، وأتم التشهد الأخير والتسليم."
                    ),
                    duas = listOf(PrayerCommonDuas.rukuTasbih, PrayerCommonDuas.sujudTasbih, PrayerCommonDuas.tashahhud, PrayerCommonDuas.salam),
                    meta = meta
                )
            ),
            tipsAndWarnings = listOf(
                LocalizedText("বিতরের ৩য় রাকাতে ভুলবশত দোয়ায়ে কুনুত না পড়ে রুকুতে চলে গেলে নামাজের শেষে সিজদা সাহু দিলেই নামাজ শুদ্ধ হয়ে যাবে (রুকু থেকে ফিরে আসবেন না)।", "If you forget Qunoot and enter Ruku, do NOT stand back up; complete the prayer with Sujud Sahw before/at Salam (Hanafi Fiqh).", "إن نسي القنوت وركع لا يعود إليه ويسجد للسهو."),
                LocalizedText("একই রাতে দুইবার বিতর পড়া যায় না (আবু দাউদ ১৪৩৯)।", "Do not pray Witr twice in the same night (Abu Dawud 1439).", "لا وتران في ليلة (أبو داود ١٤٣٩).")
            ),
            meta = meta
        )
    }
}
