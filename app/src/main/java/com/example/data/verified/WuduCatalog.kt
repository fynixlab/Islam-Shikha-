package com.example.data.verified

import com.example.core.i18n.AppLanguage
import com.example.core.i18n.LocalizedText

enum class ReligiousVerificationStatus(val label: LocalizedText) {
    PRIMARY_SOURCE_QURAN_SAHIH(
        LocalizedText(
            "মূল উৎস: কুরআন / সহিহ হাদিস",
            "Primary Source: Quran / Sahih Hadith",
            "المصدر: القرآن الكريم / حديث صحيح"
        )
    ),
    HASAN_HADITH_WITH_NOTE(
        LocalizedText(
            "হাদিসের মান: হাসান (সনদ পর্যালোচনাসহ)",
            "Hadith Grade: Hasan (with chain note)",
            "درجة الحديث: حسن (مع بيان الإسناد)"
        )
    ),
    HANAFI_FIQH_CONSENSUS(
        LocalizedText(
            "হানাফি ফিকহ: নির্ভরযোগ্য মত",
            "Hanafi Fiqh: Established Ruling",
            "الفقه الحنفي: قول معتمد"
        )
    ),
    SCHOLARLY_DISCUSSION_NOTED(
        LocalizedText(
            "মুহাদ্দিসদের পর্যালোচনা সংযুক্ত",
            "Scholarly Grading Note Attached",
            "مرفق بيان المحدثين في السند"
        )
    )
}

enum class ReligiousReviewStatus(val label: LocalizedText) {
    PENDING_ALIM_REVIEW(
        LocalizedText(
            "রিভিউ স্ট্যাটাস: আলেম যাচাইয়ের অপেক্ষায় (সূত্র সংযুক্ত)",
            "Review Status: Pending Qualified Scholar Sign-Off",
            "حالة المراجعة: بانتظار اعتماد عالم متخصص"
        )
    )
}

enum class WuduRulingType(val label: LocalizedText) {
    FARD(LocalizedText("ফরজ (আবশ্যিক)", "Fard (Obligatory)", "فرض")),
    SUNNAH(LocalizedText("সুন্নত", "Sunnah", "سنة")),
    FARD_AND_SUNNAH(
        LocalizedText(
            "ফরজ (১ বার) ও সুন্নত (৩ বার)",
            "Fard (1x) & Sunnah (3x)",
            "فرض (مرة) وسنة (ثلاثاً)"
        )
    )
}

data class ReligiousMeta(
    val sourceReference: LocalizedText,
    val verificationStatus: ReligiousVerificationStatus,
    val reviewStatus: ReligiousReviewStatus = ReligiousReviewStatus.PENDING_ALIM_REVIEW
)

data class WuduPrepTopic(
    val id: String,
    val title: LocalizedText,
    val body: LocalizedText,
    val highlightedNote: LocalizedText? = null,
    val meta: ReligiousMeta
)

data class WuduStepItem(
    val stepNumber: Int,
    val title: LocalizedText,
    val shortBadge: LocalizedText,
    val rulingType: WuduRulingType,
    val arabicDua: String? = null,
    val duaPronunciationBn: String? = null,
    val duaPronunciationEn: String? = null,
    val duaMeaning: LocalizedText? = null,
    val noSeparateDuaNote: LocalizedText? = null,
    val explanation: LocalizedText,
    val hadithReliabilityNote: LocalizedText? = null,
    val madhabNote: LocalizedText? = null,
    val meta: ReligiousMeta
)

data class WuduDuaItem(
    val id: String,
    val timingLabel: LocalizedText,
    val title: LocalizedText,
    val arabic: String,
    val pronunciationBn: String,
    val pronunciationEn: String,
    val meaning: LocalizedText,
    val gradingNote: LocalizedText,
    val meta: ReligiousMeta
)

data class WuduRulingItem(
    val id: String,
    val isFard: Boolean,
    val categoryLabel: LocalizedText,
    val title: LocalizedText,
    val detail: LocalizedText,
    val meta: ReligiousMeta
)

data class WuduMadhabDifference(
    val topic: LocalizedText,
    val hanafiView: LocalizedText,
    val shafiiView: LocalizedText,
    val sourceNote: LocalizedText
)

data class WuduMistakeItem(
    val id: String,
    val title: LocalizedText,
    val detail: LocalizedText,
    val meta: ReligiousMeta
)

data class WuduBreakerItem(
    val id: String,
    val title: LocalizedText,
    val detail: LocalizedText,
    val madhabComparison: LocalizedText? = null,
    val meta: ReligiousMeta
)

object WuduCatalog {

    val scholarAccuracyBanner = LocalizedText(
        "ধর্মীয় নির্ভুলতা ও যাচাই তথ্য: এখানে কুরআন, সহিহ হাদিস ও বাংলাদেশের প্রচলিত হানাফি ফিকহের নির্ভরযোগ্য সূত্র সংযুক্ত করা হয়েছে। প্রযোজ্য ক্ষেত্রে হাদিসের মান ও মাজহাবের পার্থক্য উল্লেখ করা হয়েছে। আনুষ্ঠানিক প্রকাশনার পূর্বে যোগ্য ইসলামিক আলেম/মুফতির মাধ্যমে চূড়ান্ত রিভিউ নির্ধারিত।",
        "Religious Accuracy Notice: All content cites Quran, Sahih Hadith, and established Hanafi Fiqh references, with Hadith grading and Hanafi/Shafi'i distinctions noted. Marked for final verification by a qualified Islamic scholar prior to public release.",
        "تنبيه الدقة الشرعية: جميع الأحكام مرفقة بمصادرها من القرآن الكريم والسنة الصحيحة والفقه الحنفي المعتمد مع بيان درجة الحديث والفروق الفقهية، ومعلّمة للمراجعة النهائية من قبل عالم متخصص."
    )

    val prepTopics: List<WuduPrepTopic> = listOf(
        WuduPrepTopic(
            id = "prep_what_and_why",
            title = LocalizedText(
                "অজু কী এবং কেন করতে হয়?",
                "What is Wudu and Why Is It Performed?",
                "ما هو الوضوء وما حكمه؟"
            ),
            body = LocalizedText(
                "শরীয়তের পরিভাষায় নামাজ বা ইবাদতের উদ্দেশ্যে পবিত্র পানি দিয়ে নির্দিষ্ট চারটি অঙ্গ (মুখমণ্ডল, কনুইসহ দুই হাত, মাথা মাসেহ ও টাখনুসহ দুই পা) সুন্নাহ পদ্ধতিতে ধৌত ও মাসেহ করাকে অজু বলে। অজু ছাড়া নামাজ, পবিত্র কুরআন স্পর্শ (মুসহাফ) এবং কাবা শরিফ তাওয়াফ শুদ্ধ হয় না। রাসুলুল্লাহ (সা.) বলেছেন: “পবিত্রতা ব্যতীত কোনো নামাজ কবুল করা হয় না।”",
                "In Islamic law, Wudu is washing and wiping specific parts of the body (face, arms to elbows, wiping the head, and washing feet to ankles) with pure water for worship. Prayer is not accepted without Wudu, and it is required before Salah, touching the Mushaf, and Tawaf. The Prophet (peace be upon him) said: 'No prayer is accepted without purification.'",
                "الوضوء شرعاً هو غسل ومسح أعضاء مخصوصة بماء طهور بنية التعبد ورفع الحدث الأصغر. ولا تُقبل الصلاة بغير طهور، كما يشترط للطواف ومسّ المصحف."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ মুসলিম ২২৪; সহিহ বুখারি ১৩৫",
                    "Quran 5:6; Sahih Muslim 224; Sahih al-Bukhari 135",
                    "سورة المائدة ٦؛ صحيح مسلم ٢٢٤؛ صحيح البخاري ١٣٥"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduPrepTopic(
            id = "prep_virtue",
            title = LocalizedText(
                "অজুর গুরুত্ব ও ফজিলত",
                "Importance & Virtues of Wudu",
                "فضل الوضوء وأهميته"
            ),
            body = LocalizedText(
                "আল্লাহ তাআলা বলেন: “নিশ্চয়ই আল্লাহ তাওবাকারীদের ভালোবাসেন এবং যারা পবিত্রতা অর্জন করে তাদেরও ভালোবাসেন।” (সুরা আল-বাকারা ২:২২২)। হাদিসে এসেছে, যে ব্যক্তি উত্তমরূপে অজু করে, তার অজুর পানির সাথে অথবা পানির শেষ ফোঁটার সাথে তার অঙ্গ-প্রত্যঙ্গের সগিরা গুনাহসমূহ ঝরে যায়।",
                "Allah says: 'Indeed, Allah loves those who are constantly repentant and loves those who purify themselves.' (Quran 2:222). In Sahih Muslim, whoever performs Wudu well, his minor sins depart from his body even from beneath his fingernails.",
                "قال الله تعالى: ﴿إِنَّ اللَّهَ يُحِبُّ التَّوَّابِينَ وَيُحِبُّ الْمُتَطَهِّرِينَ﴾. وفي صحيح مسلم أن الوضوء يخرج الخطايا من الجسد مع الماء أو مع آخر قطر الماء."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-বাকারা ২:২২২; সহিহ মুসলিম ২৪৪, ২৪৫",
                    "Quran 2:222; Sahih Muslim 244, 245",
                    "سورة البقرة ٢٢٢؛ صحيح مسلم ٢٤٤، ٢٤٥"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduPrepTopic(
            id = "prep_before_checklist",
            title = LocalizedText(
                "অজুর আগে কী কী বিষয় খেয়াল রাখতে হবে?",
                "What to Check Before Starting Wudu",
                "أمور تُراعى قبل البدء بالوضوء"
            ),
            body = LocalizedText(
                "১. পবিত্র পানি (মাউন তাহুর): এমন পরিষ্কার পানি ব্যবহার করা যা রঙ, গন্ধ ও স্বাদে নাপাকির কারণে পরিবর্তিত হয়নি।\n" +
                    "২. প্রতিবন্ধকতা দূর করা: নখে নেইল পলিশ, শুকনো রঙ, মোম বা আঠা থাকলে তা তুলে ফেলা যেন চামড়ায় পানি পৌঁছায়।\n" +
                    "৩. আংটি ও ঘড়ি: আঁটসাঁট আংটি বা ঘড়ি নেড়েচেড়ে নিচে পানি পৌঁছানো নিশ্চিত করা।\n" +
                    "৪. ইস্তিঞ্জা ও পবিত্র স্থান: প্রয়োজন হলে আগে ইস্তিঞ্জা সেরে নেওয়া এবং অপবিত্র ছিটা থেকে বাঁচতে পবিত্র স্থানে বসা।",
                "1. Pure Water: Use clean, uncontaminated water.\n" +
                    "2. Remove Barriers: Remove nail polish, dried paint, wax, or glue so water reaches skin/nails.\n" +
                    "3. Rings & Watches: Move tight rings/watches so water reaches underneath.\n" +
                    "4. Clean Place: Complete restroom needs first and sit in a clean place to avoid splashes.",
                "١. استعمال الماء الطهور.\n٢. إزالة ما يمنع وصول الماء إلى البشرة كالطلاء أو الشمع.\n٣. تحريك الخاتم والساعة الضيقة لوصول الماء.\n٤. الجلوس في مكان طاهر وتجنب رشاش النجاسة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "আল-হিদায়াহ (কিতাবুত তাহারাহ); সহিহ বুখারি ১৬৩ (আংটি নাড়ানো বিষয়ক বাব ও ফিকহ)",
                    "Al-Hidayah (Kitab al-Taharah); Hanafi Fiqh (Water & Barriers)",
                    "الهداية في الفقه الحنفي (كتاب الطهارة)"
                ),
                verificationStatus = ReligiousVerificationStatus.HANAFI_FIQH_CONSENSUS
            )
        ),
        WuduPrepTopic(
            id = "prep_niyyah",
            title = LocalizedText(
                "অজুর নিয়ত সম্পর্কে সঠিক ব্যাখ্যা",
                "Understanding Niyyah (Intention) in Wudu",
                "حكم النية في الوضوء ومحلها"
            ),
            body = LocalizedText(
                "নিয়ত অর্থ অন্তরের সংকল্প বা ইচ্ছা। অজুর শুরুতে মনে মনে এই সংকল্প করাই যথেষ্ট যে, আমি পবিত্রতা অর্জন বা সালাত আদায়ের উদ্দেশ্যে আল্লাহর সন্তুষ্টির জন্য অজু করছি।\n\n" +
                    "• কোনো নির্দিষ্ট আরবি বা বাংলা বাক্য মুখে উচ্চারণ করা বাধ্যতামূলক নয়; রাসুলুল্লাহ (সা.) বা সাহাবিদের থেকে অজুর নিয়তের কোনো নির্দিষ্ট মৌখিক দোয়া প্রমাণিত নেই।\n" +
                    "• মাজহাবের পার্থক্য: হানাফি মাজহাবে অজুর নিয়ত করা সুন্নত (অর্থাৎ নাপাকি দূর করতে নিয়ত ছাড়া ধুলেও অজু হয়ে যায়, তবে সওয়াবের জন্য নিয়ত সুন্নত)। শাফেয়ি মাজহাবে মুখমণ্ডল ধোয়ার শুরুতে অন্তরে নিয়ত করা ফরজ।",
                "Niyyah is an intention in the heart—resolving silently that you are making Wudu for purification and prayer for Allah's sake.\n\n" +
                    "• No specific verbal formula is obligatory or proven from the Sunnah.\n" +
                    "• Madhab Note: In Hanafi Fiqh, Niyyah in Wudu is Sunnah; in Shafi'i Fiqh, Niyyah in the heart when washing the face is Fard (obligatory).",
                "النية محلها القلب وهي القصد إلى الوضوء للطهارة والصلاة، ولا يُشترط التلفظ بصيغة معينة إذ لم يثبت في السنة صيغة للفظ النية.\n• الفرق الفقهي: النية سنة في الوضوء عند الحنفية، وفرض عند الشافعية عند غسل الوجه."
            ),
            highlightedNote = LocalizedText(
                "গুরুত্বপূর্ণ: নিয়ত অন্তরের বিষয়—কোনো নির্দিষ্ট মৌখিক বাক্য বাধ্যতামূলক নয়।",
                "Key Note: Intention is in the heart; no spoken sentence is obligatory.",
                "تنبيه: النية محلها القلب ولا تجب صيغة لفظية معينة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ বুখারি ১; সহিহ মুসলিম ১৯০৭; আল-হিদায়াহ (হানাফি) ও আল-মাজমু (শাফেয়ি)",
                    "Sahih al-Bukhari 1; Sahih Muslim 1907; Al-Hidayah (Hanafi) & Al-Majmu' (Shafi'i)",
                    "صحيح البخاري ١؛ صحيح مسلم ١٩٠٧؛ الهداية والمجموع"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        )
    )

    val steps: List<WuduStepItem> = listOf(
        WuduStepItem(
            stepNumber = 1,
            title = LocalizedText(
                "ধাপ ১: নিয়ত ও বিসমিল্লাহ বলা",
                "Step 1: Intention & Saying Bismillah",
                "الخطوة ١: النية والتسمية (بسم الله)"
            ),
            shortBadge = LocalizedText("শুরু", "Start", "البداية"),
            rulingType = WuduRulingType.SUNNAH,
            arabicDua = "بِسْمِ اللَّهِ",
            duaPronunciationBn = "বিসমিল্লাহ",
            duaPronunciationEn = "Bismillah",
            duaMeaning = LocalizedText(
                "আল্লাহর নামে শুরু করছি।",
                "In the name of Allah.",
                "بسم الله"
            ),
            explanation = LocalizedText(
                "অন্তরে পবিত্রতা ও ইবাদতের নিয়ত রেখে (কোনো নির্দিষ্ট মৌখিক বাক্য বাধ্যতামূলক নয়) অজুর শুরুতে “বিসমিল্লাহ” বলে শুরু করুন। বাথরুম বা টয়লেট সংযুক্ত স্থানে অজু করলে মনে মনে বিসমিল্লাহ পড়া উত্তম।",
                "Hold the intention of purification in your heart (no specific verbal wording is required) and begin by saying 'Bismillah'. If in a space containing a toilet, say it silently in the heart.",
                "ابدأ الوضوء باستحضار النية في القلب دون صيغة لفظية واجبة، وقل: «بسم الله» عند الشروع فيه."
            ),
            hadithReliabilityNote = LocalizedText(
                "হাদিস যাচাই: “যে ব্যক্তি অজুতে আল্লাহর নাম নেয় না, তার অজু পূর্ণ হয় না” (আবু দাউদ ১০১, তিরমিযী ২৫, ইবনে মাজাহ ৩৯৭)। ইমাম আহমাদ (রহ.) বলেন এ বিষয়ে একক কোনো শক্তিশালী সহিহ সনদ তাঁর জানা নেই; তবে ইবনে হাজার, আল-হাকিম ও আলবানি একাধিক সনদের ভিত্তিতে হাদিসটিকে ‘হাসান লি-গাইরিহি’ বলেছেন। হানাফি ও শাফেয়ি উভয় মাজহাবে বিসমিল্লাহ বলা সুন্নত (ফরজ নয়; ভুলে না বললেও অজু শুদ্ধ হবে)।",
                "Hadith Verification: 'There is no (complete) Wudu for one who does not mention Allah's name upon it' (Abu Dawud 101, Tirmidhi 25, Ibn Majah 397). Imam Ahmad noted no single strong chain was known to him, while Ibn Hajar, al-Hakim, and al-Albani graded it Hasan via multiple chains. Both Hanafi and Shafi'i schools rule saying Bismillah as Sunnah (not Fard).",
                "تحقيق الحديث: «لا وضوء لمن لم يذكر اسم الله عليه» (أبو داود ١٠١، الترمذي ٢٥، ابن ماجه ٣٩٧). قال الإمام أحمد لا أعلم فيه حديثاً له إسناد جيد، وحسّنه الحافظ ابن حجر والحاكم والألباني بمجموع طرقه. والتسمية سنة عند الحنفية والشافعية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুনানে আবু দাউদ ১০১; জামে তিরমিযী ২৫; সুনানে ইবনে মাজাহ ৩৯৭",
                    "Sunan Abi Dawud 101; Jami' at-Tirmidhi 25; Ibn Majah 397",
                    "سنن أبي داود ١٠١؛ جامع الترمذي ٢٥؛ سنن ابن ماجه ٣٩٧"
                ),
                verificationStatus = ReligiousVerificationStatus.HASAN_HADITH_WITH_NOTE
            )
        ),
        WuduStepItem(
            stepNumber = 2,
            title = LocalizedText(
                "ধাপ ২: দুই হাত কবজি পর্যন্ত ধোয়া",
                "Step 2: Wash Both Hands Up to Wrists",
                "الخطوة ٢: غسل الكفين إلى الرسغين"
            ),
            shortBadge = LocalizedText("৩ বার", "3 Times", "٣ مرات"),
            rulingType = WuduRulingType.SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لغسل الكفين."
            ),
            explanation = LocalizedText(
                "ডান হাত দিয়ে শুরু করে দুই হাত কবজি পর্যন্ত তিনবার ভালোভাবে ধুয়ে নিন। আঙুলের ফাঁকগুলোতে খিলাল করুন এবং হাতে আংটি থাকলে তা নাড়িয়ে নিচে পানি পৌঁছান।",
                "Wash both hands up to the wrists three times, starting with the right hand. Interlace fingers to wash between them and move any rings so water reaches underneath.",
                "اغسل الكفين إلى الرسغين ثلاث مرات مع تخليل الأصابع وتحريك الخاتم."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ বুখারি ১৫৯, ১৮৫; সহিহ মুসলিম ২২৬",
                    "Sahih al-Bukhari 159, 185; Sahih Muslim 226",
                    "صحيح البخاري ١٥٩، ١٨٥؛ صحيح مسلم ٢٢٦"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 3,
            title = LocalizedText(
                "ধাপ ৩: তিনবার কুলি করা",
                "Step 3: Rinse the Mouth (3 Times)",
                "الخطوة ٣: المضمضة ثلاث مرات"
            ),
            shortBadge = LocalizedText("৩ বার", "3 Times", "٣ مرات"),
            rulingType = WuduRulingType.SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة للمضمضة."
            ),
            explanation = LocalizedText(
                "ডান হাত দিয়ে মুখে পানি নিয়ে মুখের ভেতর ভালোভাবে নাড়াচাড়া করে তিনবার কুলি করুন। রোজাদার না হলে হালকা গড়গড়া করা উত্তম; তবে রোজা অবস্থায় গড়গড়া করবেন না যেন পানি ভেতরে চলে না যায়।",
                "Take water with your right hand, swirl it thoroughly in the mouth, and spit it out three times. Gargle gently only when not fasting; avoid deep gargling while fasting.",
                "تمضمض باليد اليمنى ثلاث مرات بتحريك الماء في الفم، وبالغ في المضمضة إلا أن تكون صائماً."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ বুখারি ১৫৯, ১৮৫; সহিহ মুসলিম ২২৬; আবু দাউদ ১৪২ (সহিহ)",
                    "Sahih al-Bukhari 159, 185; Sahih Muslim 226; Abu Dawud 142 (Sahih)",
                    "صحيح البخاري ١٥٩؛ صحيح مسلم ٢٢٦؛ سنن أبي داود ١٤٢"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 4,
            title = LocalizedText(
                "ধাপ ৪: নাকে পানি দেওয়া ও পরিষ্কার করা",
                "Step 4: Rinse & Clean the Nose (3 Times)",
                "الخطوة ٤: الاستنشاق والاستنثار ثلاثاً"
            ),
            shortBadge = LocalizedText("৩ বার", "3 Times", "٣ مرات"),
            rulingType = WuduRulingType.SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة للاستنشاق."
            ),
            explanation = LocalizedText(
                "ডান হাত দিয়ে নাকের নরম অংশ পর্যন্ত তিনবার পানি টেনে নিন (ইস্তিনশাক) এবং বাম হাতের কনিষ্ঠা ও বৃদ্ধাঙ্গুলির সাহায্যে নাক ঝেড়ে পরিষ্কার করুন (ইস্তিনসার)। রোজাদার হলে নাকের গভীর পর্যন্ত পানি টানবেন না।",
                "Sniff water gently into the nostrils with the right hand (Istinshaq) and blow it out while cleaning with the left hand (Istinthar), three times. Do not inhale deeply while fasting.",
                "استنشق الماء باليد اليمنى ثلاث مرات، واستنثر باليد اليسرى مع تجنب المبالغة للصائم."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ বুখারি ১৫৯, ১৮৫, ১৯১; সহিহ মুসলিম ২২৬; আবু দাউদ ১৪২",
                    "Sahih al-Bukhari 159, 185, 191; Sahih Muslim 226; Abu Dawud 142",
                    "صحيح البخاري ١٥٩، ١٩١؛ صحيح مسلم ٢٢٦؛ أبو داود ١٤٢"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 5,
            title = LocalizedText(
                "ধাপ ৫: সম্পূর্ণ মুখমণ্ডল ধোয়া",
                "Step 5: Wash the Entire Face",
                "الخطوة ٥: غسل الوجه كاملاً"
            ),
            shortBadge = LocalizedText("ফরজ • ৩ বার", "Fard • 3x", "فرض • ٣ مرات"),
            rulingType = WuduRulingType.FARD_AND_SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لغسل الوجه."
            ),
            explanation = LocalizedText(
                "কপালের উপরিভাগের স্বাভাবিক চুলের গোড়া থেকে থুতনির নিচ পর্যন্ত এবং এক কানের লতি থেকে অন্য কানের লতি পর্যন্ত সম্পূর্ণ মুখমণ্ডল ভালোভাবে ধুয়ে নিন। অন্তত ১ বার ধোয়া ফরজ এবং ৩ বার ধোয়া সুন্নত। ঘন দাড়ি থাকলে আঙুল দিয়ে খিলাল করা সুন্নত।",
                "Wash the entire face from the normal hairline at the top of the forehead down to the bottom of the chin, and from earlobe to earlobe. Washing once is Fard; washing 3 times and running wet fingers through a thick beard is Sunnah.",
                "اغسل الوجه كاملاً من منابت شعر الرأس المعتاد إلى أسفل الذقن طولاً، ومن الأذن إلى الأذن عرضاً. الغسلة الأولى فرض والثلاث سنة مع تخليل اللحية الكثة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ১৫৯; সহিহ মুসলিম ২২৬; আবু দাউদ ১৪৫",
                    "Quran 5:6; Sahih al-Bukhari 159; Sahih Muslim 226; Abu Dawud 145",
                    "سورة المائدة ٦؛ البخاري ١٥٩؛ مسلم ٢٢٦؛ أبو داود ١٤٥"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 6,
            title = LocalizedText(
                "ধাপ ৬: দুই হাত কনুইসহ ধোয়া",
                "Step 6: Wash Both Arms Including Elbows",
                "الخطوة ٦: غسل اليدين إلى المرفقين"
            ),
            shortBadge = LocalizedText("ফরজ • ৩ বার", "Fard • 3x", "فرض • ٣ مرات"),
            rulingType = WuduRulingType.FARD_AND_SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لغسل اليدين."
            ),
            explanation = LocalizedText(
                "প্রথমে ডান হাত আঙুলের ডগা থেকে কনুইসহ (কনুইয়ের ওপর সামান্য অংশসহ) ভালোভাবে তিনবার ধুয়ে নিন। এরপর একইভাবে বাম হাত কনুইসহ তিনবার ধুয়ে নিন। কনুইয়ের কোনো স্থান যেন শুকনো না থাকে সেদিকে লক্ষ্য রাখুন। ১ বার ধোয়া ফরজ, ৩ বার এবং ডান দিক থেকে শুরু করা সুন্নত।",
                "Wash the right arm from the fingertips up to and including the elbow three times, then wash the left arm including the elbow three times. Make sure no spot on the elbows stays dry. Washing once is Fard; 3 times and starting with the right is Sunnah.",
                "اغسل اليد اليمنى من أطراف الأصابع مع المرفق جيداً ثلاث مرات، ثم اليد اليسرى كذلك. الغسلة الأولى فرض والثلاث والتيامن سنة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ১৫৯, ১৬৮; সহিহ মুসলিম ২২৬",
                    "Quran 5:6; Sahih al-Bukhari 159, 168; Sahih Muslim 226",
                    "سورة المائدة ٦؛ صحيح البخاري ١٥٩، ١٦٨؛ صحيح مسلم ٢٢٦"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 7,
            title = LocalizedText(
                "ধাপ ৭: মাথা মাসেহ করা",
                "Step 7: Wipe the Head (Masah)",
                "الخطوة ٧: مسح الرأس"
            ),
            shortBadge = LocalizedText("ফরজ • ১ বার", "Fard • 1x", "فرض • مرة"),
            rulingType = WuduRulingType.FARD_AND_SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لمسح الرأس."
            ),
            explanation = LocalizedText(
                "দুই হাত পানি দিয়ে ভিজিয়ে (অতিরিক্ত পানি ঝেড়ে ফেলে) সামনের কপালের অংশ থেকে পেছনের ঘাড় পর্যন্ত একবার মাসেহ করুন এবং পুনরায় পেছন থেকে সামনে ফিরিয়ে আনুন (সুন্নত)।\n\n" +
                    "• হানাফি মাজহাব অনুযায়ী: মাথার অন্তত এক-চতুর্থাংশ (১/৪ অংশ) মাসেহ করা ফরজ এবং সম্পূর্ণ মাথা একবার মাসেহ করা সুন্নত।\n" +
                    "• শাফেয়ি মাজহাব অনুযায়ী: মাথার সামান্য অংশ মাসেহ করলেও ফরজ আদায় হয়, তবে পূর্ণ মাথা মাসেহ করা সুন্নত।",
                "Wet your hands, shake off excess water, and wipe over the head once from the front hairline to the back of the head and back forward.\n\n" +
                    "• Hanafi Fiqh: Wiping at least one-fourth (1/4) of the head is Fard, while wiping the full head once is Sunnah.\n" +
                    "• Shafi'i Fiqh: Wiping even a small portion fulfills Fard, while wiping the entire head is Sunnah.",
                "بلّل اليدين وامسح الرأس مرة واحدة من مقدم الرأس إلى قفاه ثم ردّهما إلى المقدم.\n• عند الحنفية: فرض المسح ربع الرأس، ومسح جميعه سنة.\n• عند الشافعية: يكفي مسح أقل ما يقع عليه الاسم، واستيعابه سنة."
            ),
            madhabNote = LocalizedText(
                "হানাফি: ১/৪ অংশ ফরজ, পূর্ণ মাথা সুন্নত • শাফেয়ি: সামান্য অংশ ফরজ, পূর্ণ মাথা সুন্নত",
                "Hanafi: 1/4 head Fard, full head Sunnah • Shafi'i: minimal part Fard, full head Sunnah",
                "الحنفية: فرضه ربع الرأس • الشافعية: يكفي أدنى جزء مع سنّية الاستيعاب"
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ১৮৫; সহিহ মুসলিম ২৩৫; আল-হিদায়াহ",
                    "Quran 5:6; Sahih al-Bukhari 185; Sahih Muslim 235; Al-Hidayah",
                    "سورة المائدة ٦؛ صحيح البخاري ١٨٥؛ صحيح مسلم ٢٣٥؛ الهداية"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 8,
            title = LocalizedText(
                "ধাপ ৮: কান মাসেহ করা",
                "Step 8: Wipe the Ears (Masah)",
                "الخطوة ٨: مسح الأذنين"
            ),
            shortBadge = LocalizedText("সুন্নত • ১ বার", "Sunnah • 1x", "سنة • مرة"),
            rulingType = WuduRulingType.SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لمسح الأذنين."
            ),
            explanation = LocalizedText(
                "মাথা মাসেহ করার পর ওই ভেজা হাতেই দুই হাতের তর্জনী (শাহাদাত আঙুল) দিয়ে কানের ভেতরের ভাঁজসমূহ এবং বৃদ্ধাঙ্গুলি দিয়ে কানের বাইরের পেছনের অংশ একবার মাসেহ করুন। হানাফি ফিকহে মাথা মাসেহের অবশিষ্ট ভেজাতেই কান মাসেহ করা সুন্নত (আলাদা নতুন পানি নেওয়া জরুরি নয়)।",
                "With the remaining moisture after wiping the head, insert your index fingers to wipe the inside folds of both ears while using your thumbs to wipe behind the outer ears once. In Hanafi Fiqh, fresh water is not required.",
                "امسح باطن الأذنين بالسبابتين وظاهرهما بالإبهامين مرة واحدة ببلل مسح الرأس دون تجديد الماء عند الحنفية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুনানে আবু দাউদ ১৩৫, ১৩৬; জামে তিরমিযী ৩৬ (হাসান সহিহ); আল-হিদায়াহ",
                    "Sunan Abi Dawud 135, 136; Jami' at-Tirmidhi 36 (Hasan Sahih)",
                    "سنن أبي داود ١٣٥، ١٣٦؛ جامع الترمذي ٣٦"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduStepItem(
            stepNumber = 9,
            title = LocalizedText(
                "ধাপ ৯: দুই পা টাখনুসহ ধোয়া",
                "Step 9: Wash Both Feet Including Ankles",
                "الخطوة ٩: غسل الرجلين إلى الكعبين"
            ),
            shortBadge = LocalizedText("ফরজ • ৩ বার", "Fard • 3x", "فرض • ٣ مرات"),
            rulingType = WuduRulingType.FARD_AND_SUNNAH,
            noSeparateDuaNote = LocalizedText(
                "এই ধাপে পড়ার জন্য সহিহ হাদিসে আলাদা কোনো দোয়া প্রমাণিত নয়।",
                "No separate limb-specific Dua is proven in Sahih Hadith for this step.",
                "لم يثبت دعاء خاص في السنة لغسل الرجلين."
            ),
            explanation = LocalizedText(
                "প্রথমে ডান পা এবং পরে বাম পা টাখনুসহ (পায়ের গিরাসহ) তিনবার ভালোভাবে ধুয়ে নিন। বাম হাতের কনিষ্ঠা আঙুল দিয়ে ডান পায়ের কনিষ্ঠা থেকে শুরু করে বাম পায়ের কনিষ্ঠা পর্যন্ত আঙুলের ফাঁকগুলো খিলাল করুন। খেয়াল রাখবেন, গোড়ালি বা টাখনুর কোনো অংশ যেন শুকনো না থাকে—হাদিসে শুকনো গোড়ালির ব্যাপারে কঠোর সতর্কবাণী এসেছে।",
                "Wash the right foot and then the left foot up to and including the ankles three times. Use the little finger of your left hand to wash between the toes. Ensure the heels and ankles are thoroughly wetted, as dry heels were strictly warned against in Sahih Hadith.",
                "اغسل الرجل اليمنى ثم اليسرى مع الكعبين ثلاث مرات، وخلّل بين الأصابع بخنصر اليد اليسرى، وتأكد من تعميم الماء على العقبين."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ৬০, ১৫৯; সহিহ মুসলিম ২২৬, ২৪১; আবু দাউদ ১৪৮",
                    "Quran 5:6; Sahih al-Bukhari 60, 159; Sahih Muslim 226, 241; Abu Dawud 148",
                    "سورة المائدة ٦؛ البخاري ٦٠، ١٥٩؛ مسلم ٢٢٦، ٢٤١؛ أبو داود ١٤٨"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        )
    )

    val wuduDuas: List<WuduDuaItem> = listOf(
        WuduDuaItem(
            id = "dua_wudu_start",
            timingLabel = LocalizedText("অজুর শুরুতে", "Before Starting Wudu", "عند بداية الوضوء"),
            title = LocalizedText(
                "বিসমিল্লাহ বলা",
                "Saying Bismillah",
                "التسمية عند الوضوء"
            ),
            arabic = "بِسْمِ اللَّهِ",
            pronunciationBn = "বিসমিল্লাহ",
            pronunciationEn = "Bismillah",
            meaning = LocalizedText(
                "আল্লাহর নামে শুরু করছি।",
                "In the name of Allah.",
                "أبدأ بسم الله"
            ),
            gradingNote = LocalizedText(
                "সূত্র: সুনানে আবু দাউদ ১০১, জামে তিরমিযী ২৫, সুনানে ইবনে মাজাহ ৩৯৭। মান: একাধিক সনদের সমষ্টিতে হাসান লি-গাইরিহি (ইমাম আহমাদ একক সনদের দুর্বলতা উল্লেখ করেছেন)। মাজহাবে সুন্নত।",
                "Source: Sunan Abi Dawud 101, Tirmidhi 25, Ibn Majah 397. Grade: Hasan li-ghayrihi via combined chains (Imam Ahmad noted single-chain weakness). Sunnah in Hanafi & Shafi'i Fiqh.",
                "أبو داود ١٠١، الترمذي ٢٥، ابن ماجه ٣٩٧ (حسن بمجموع طرقه، وسنة عند الحنفية والشافعية)."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুনানে আবু দাউদ, হাদিস ১০১; জামে তিরমিযী, হাদিস ২৫",
                    "Sunan Abi Dawud 101; Jami' at-Tirmidhi 25",
                    "سنن أبي داود ١٠١؛ جامع الترمذي ٢٥"
                ),
                verificationStatus = ReligiousVerificationStatus.HASAN_HADITH_WITH_NOTE
            )
        ),
        WuduDuaItem(
            id = "dua_wudu_end_muslim",
            timingLabel = LocalizedText("অজু শেষে (প্রধান সহিহ দোয়া)", "After Completing Wudu (Primary Sahih)", "بعد الفراغ من الوضوء (صحيح مسلم)"),
            title = LocalizedText(
                "অজু শেষের শাহাদাত দোয়া",
                "Testimony of Faith After Wudu",
                "دعاء الشهادة بعد الوضوء"
            ),
            arabic = "أَشْهَدُ أَنْ لَا إِلَٰهَ إِلَّا اللَّهُ وَحْدَهُ لَا شَرِيكَ لَهُ، وَأَشْهَدُ أَنَّ مُحَمَّدًا عَبْدُهُ وَرَسُولُهُ",
            pronunciationBn = "আশহাদু আল্লা ইলাহা ইল্লাল্লাহু ওয়াহদাহু লা শারীকা লাহু, ওয়া আশহাদু আন্না মুহাম্মাদান আবদুহু ওয়া রাসূলুহু।",
            pronunciationEn = "Ashhadu alla ilaha illAllahu wahdahu la sharika lahu, wa ashhadu anna Muhammadan 'abduhu wa rasuluh.",
            meaning = LocalizedText(
                "আমি সাক্ষ্য দিচ্ছি যে, আল্লাহ ছাড়া কোনো সত্য ইলাহ নেই। তিনি এক, তাঁর কোনো শরিক নেই। এবং আমি সাক্ষ্য দিচ্ছি যে, মুহাম্মদ (সা.) তাঁর বান্দা ও রাসূল।",
                "I bear witness that there is no deity worthy of worship except Allah alone without partner, and I bear witness that Muhammad is His servant and Messenger.",
                "أشهد أن لا إله إلا الله وحده لا شريك له، وأشهد أن محمداً عبده ورسوله."
            ),
            gradingNote = LocalizedText(
                "হাদিসের মান: সহিহ। হাদিসে এসেছে, যে ব্যক্তি উত্তমরূপে অজু করে এই দোয়া পড়বে, তার জন্য জান্নাতের আটটি দরজাই খুলে দেওয়া হবে, সে যেকোনো দরজা দিয়ে প্রবেশ করতে পারবে।",
                "Hadith Grade: Sahih. Whoever completes Wudu well and recites this will have all eight gates of Paradise opened for them.",
                "درجة الحديث: صحيح (صحيح مسلم ٢٣٤) — تُفتح له أبواب الجنة الثمانية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ মুসলিম, হাদিস ২৩৪",
                    "Sahih Muslim, Hadith 234",
                    "صحيح مسلم، حديث ٢٣٤"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduDuaItem(
            id = "dua_wudu_end_tirmidhi",
            timingLabel = LocalizedText("অজু শেষে (অতিরিক্ত অংশ — সনদ তথ্যসহ)", "After Wudu (Additional Phrase — With Grading Note)", "زيادة الترمذي (مع بيان الدرجة)"),
            title = LocalizedText(
                "তাওবা ও পবিত্রতার দোয়া",
                "Dua for Repentance & Purity",
                "دعاء التوبة والتطهر"
            ),
            arabic = "اللَّهُمَّ اجْعَلْنِي مِنَ التَّوَّابِينَ وَاجْعَلْنِي مِنَ الْمُتَطَهِّرِينَ",
            pronunciationBn = "আল্লাহুম্মাজ-আলনী মিনাত-তাউওয়াবীনা ওয়াজ-আলনী মিনাল-মুতাতাহহিরীন।",
            pronunciationEn = "Allahummaj-'alni minat-tawwabina waj-'alni minal-mutatahhirin.",
            meaning = LocalizedText(
                "হে আল্লাহ! আমাকে তাওবাকারীদের অন্তর্ভুক্ত করুন এবং পবিত্রতা অর্জনকারীদের অন্তর্ভুক্ত করুন।",
                "O Allah, make me among those who repent and make me among those who purify themselves.",
                "اللهم اجعلني من التوابين واجعلني من المتطهرين."
            ),
            gradingNote = LocalizedText(
                "হাদিসের মান: জামে তিরমিযী ৫৫-এ সহিহ মুসলিমের শাহাদাতের পর এই অংশটি এসেছে। ইমাম তিরমিযী নিজেই এর সনদে কিছুটা ইদতিরাবের (অস্পষ্টতার) কথা উল্লেখ করেছেন; তবে শাওয়াহিদের কারণে শায়খ আলবানি ও অন্যান্য মুহাদ্দিস এটিকে হাসান/সহিহ বলেছেন। তাই মুসলিম ২৩৪-এর পর এটি পড়া জায়েয ও উত্তম।",
                "Hadith Grade: Appears in Jami' at-Tirmidhi 55 following the Muslim 234 testimony. Imam al-Tirmidhi noted an irregularity (Idtirab) in its chain, while al-Albani and others authenticated it via supporting chains.",
                "جامع الترمذي ٥٥: ذكر الترمذي في إسناده اضطراباً، وصححه الألباني وغيره بشواهده."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "জামে তিরমিযী, হাদিস ৫৫",
                    "Jami' at-Tirmidhi, Hadith 55",
                    "جامع الترمذي، حديث ٥٥"
                ),
                verificationStatus = ReligiousVerificationStatus.SCHOLARLY_DISCUSSION_NOTED
            )
        )
    )

    val noLimbDuasWarning = LocalizedText(
        "বিশেষ সতর্কতা (Rule of Authenticity): অজুর প্রতিটি অঙ্গ (যেমন—হাত, মুখ, পা) ধোয়ার জন্য আলাদা আলাদা নির্দিষ্ট দোয়া পড়া সহিহ হাদিসে প্রমাণিত নয়। তাই নির্ভরযোগ্য সুন্নাহ অনুযায়ী কোনো ভিত্তিহীন অঙ্গভিত্তিক দোয়া এখানে যুক্ত করা হয়নি।",
        "Authenticity Notice: There are no authentic, proven Duas specific to washing each individual limb (face, arms, feet, etc.) in Sahih Sunnah. Therefore, none are included here.",
        "تنبيه مهم: لم يثبت في السنة الصحيحة أدعية مخصوصة لكل عضو من أعضاء الوضوء، ولذلك لم تُدرج أي أدعية غير ثابتة."
    )

    val rulings: List<WuduRulingItem> = listOf(
        WuduRulingItem(
            id = "fard_1",
            isFard = true,
            categoryLabel = LocalizedText("ফরজ ১", "Fard 1", "الفرض ١"),
            title = LocalizedText("সম্পূর্ণ মুখমণ্ডল ধোয়া", "Washing the Entire Face", "غسل الوجه كاملاً"),
            detail = LocalizedText(
                "কপালের চুলের গোড়া থেকে থুতনির নিচ এবং এক কানের লতি থেকে অন্য কানের লতি পর্যন্ত অন্তত একবার পানি পৌঁছানো।",
                "Washing from the hairline to below the chin, and from earlobe to earlobe at least once.",
                "من منابت شعر الرأس إلى أسفل الذقن ومن الأذن إلى الأذن مرة على الأقل."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সুরা আল-মায়িদাহ ৫:৬; আল-হিদায়াহ", "Quran 5:6; Al-Hidayah", "المائدة ٦؛ الهداية"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "fard_2",
            isFard = true,
            categoryLabel = LocalizedText("ফরজ ২", "Fard 2", "الفرض ٢"),
            title = LocalizedText("দুই হাত কনুইসহ ধোয়া", "Washing Both Arms Including Elbows", "غسل اليدين مع المرفقين"),
            detail = LocalizedText(
                "আঙুলের অগ্রভাগ থেকে শুরু করে দুই হাতের কনুইসহ সম্পূর্ণ অংশ অন্তত একবার ভালোভাবে ধোয়া।",
                "Washing both arms from fingertips up to and including the elbows at least once.",
                "غسل اليدين من أطراف الأصابع مع إدخال المرفقين مرة على الأقل."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সুরা আল-মায়িদাহ ৫:৬; আল-হিদায়াহ", "Quran 5:6; Al-Hidayah", "المائدة ٦؛ الهداية"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "fard_3",
            isFard = true,
            categoryLabel = LocalizedText("ফরজ ৩", "Fard 3", "الفرض ٣"),
            title = LocalizedText(
                "মাথার অন্তত এক-চতুর্থাংশ মাসেহ করা",
                "Wiping at Least 1/4 of the Head (Hanafi)",
                "مسح ربع الرأس على الأقل (عند الحنفية)"
            ),
            detail = LocalizedText(
                "হানাফি ফিকহ অনুযায়ী ভেজা হাত দিয়ে মাথার অন্তত চার ভাগের এক ভাগ (প্রায় হাতের তালু ও তিন আঙুল পরিমাণ) মাসেহ করা ফরজ; সম্পূর্ণ মাথা মাসেহ করা সুন্নত।",
                "Under Hanafi Fiqh, wiping at least one-fourth of the head with wet hands is Fard, while wiping the entire head is Sunnah.",
                "الفرض في المذهب الحنفي مسح ربع الرأس، واستيعاب الرأس بالمسح سنة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; আল-হিদায়াহ, নুরুল ইযাহ (হানাফি ফিকহ)",
                    "Quran 5:6; Al-Hidayah, Nur al-Idah (Hanafi Fiqh)",
                    "المائدة ٦؛ الهداية؛ نور الإيضاح"
                ),
                verificationStatus = ReligiousVerificationStatus.HANAFI_FIQH_CONSENSUS
            )
        ),
        WuduRulingItem(
            id = "fard_4",
            isFard = true,
            categoryLabel = LocalizedText("ফরজ ৪", "Fard 4", "الفرض ٤"),
            title = LocalizedText("দুই পা টাখনুসহ ধোয়া", "Washing Both Feet Including Ankles", "غسل الرجلين مع الكعبين"),
            detail = LocalizedText(
                "উভয় পায়ের আঙুল, তালু, গোড়ালি এবং উঁচু হাড়সহ (টাখনু) অন্তত একবার পানি দিয়ে ধৌত করা।",
                "Washing both feet including toes, heels, and ankle bones at least once.",
                "غسل الرجلين مع الكعبين والعقبين مرة على الأقل."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ৬০", "Quran 5:6; Sahih al-Bukhari 60", "المائدة ٦؛ البخاري ٦٠"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "sunnah_1",
            isFard = false,
            categoryLabel = LocalizedText("সুন্নত", "Sunnah", "سنة"),
            title = LocalizedText("অজুর শুরুতে বিসমিল্লাহ ও নিয়ত", "Saying Bismillah & Making Intention", "التسمية والنية في البداية"),
            detail = LocalizedText(
                "অন্তরে পবিত্রতার নিয়ত রাখা (হানাফি মতে সুন্নত) এবং শুরুতে “বিসমিল্লাহ” বলা।",
                "Making intention in the heart (Sunnah in Hanafi Fiqh) and saying 'Bismillah' at the start.",
                "النية في القلب والتسمية في أول الوضوء سنة عند الحنفية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("আবু দাউদ ১০১; আল-হিদায়াহ", "Abu Dawud 101; Al-Hidayah", "أبو داود ١٠١؛ الهداية"),
                verificationStatus = ReligiousVerificationStatus.HASAN_HADITH_WITH_NOTE
            )
        ),
        WuduRulingItem(
            id = "sunnah_2",
            isFard = false,
            categoryLabel = LocalizedText("সুন্নত", "Sunnah", "سنة"),
            title = LocalizedText("কবজি পর্যন্ত হাত ধোয়া, কুলি ও নাকে পানি", "Washing Hands to Wrists, Rinsing Mouth & Nose", "غسل الكفين والمضمضة والاستنشاق"),
            detail = LocalizedText(
                "অজুর শুরুতে কবজি পর্যন্ত দুই হাত ৩ বার ধোয়া, ৩ বার কুলি করা এবং ৩ বার নাকে পানি দিয়ে পরিষ্কার করা। (গোসলে কুলি ও নাকে পানি ফরজ, অজুতে সুন্নতে মুয়াক্কাদাহ — হানাফি ফিকহ)।",
                "Washing hands to wrists 3x, rinsing mouth 3x, and rinsing nose 3x (Sunnah Mu'akkadah in Wudu per Hanafi Fiqh).",
                "غسل الكفين للرسغين ثلاثاً والمضمضة والاستنشاق ثلاثاً من السنن المؤكدة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সহিহ বুখারি ১৫৯, ১৮৫; সহিহ মুসলিম ২২৬", "Sahih al-Bukhari 159, 185; Muslim 226", "البخاري ١٥٩؛ مسلم ٢٢٦"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "sunnah_3",
            isFard = false,
            categoryLabel = LocalizedText("সুন্নত", "Sunnah", "سنة"),
            title = LocalizedText("প্রতিটি অঙ্গ তিনবার ধোয়া ও ডান দিক থেকে শুরু", "Washing 3 Times & Starting on the Right", "التثليث والتيامن"),
            detail = LocalizedText(
                "মুখ, হাত ও পা তিনবার করে ধোয়া এবং হাত-পা ধোয়ার সময় ডান দিক থেকে শুরু করা সুন্নত। তিনবারের বেশি ধোয়া অনুত্তম ও অপচয়।",
                "Washing each washed limb 3 times and starting with the right hand/foot is Sunnah. Exceeding 3 times is discouraged.",
                "غسل الأعضاء ثلاثاً والتيامن في اليدين والرجلين سنة، والزيادة على الثلاث إسراف."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সহিহ বুখারি ১৫৯, ১৬৮; নাসাঈ ১৪০ (সহিহ)", "Sahih al-Bukhari 159, 168; Nasa'i 140", "البخاري ١٥٩، ١٦٨؛ النسائي ١٤٠"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "sunnah_4",
            isFard = false,
            categoryLabel = LocalizedText("সুন্নত", "Sunnah", "سنة"),
            title = LocalizedText("দাড়ি ও আঙুল খিলাল এবং কান মাসেহ", "Interlacing Beard/Fingers & Wiping Ears", "تخليل اللحية والأصابع ومسح الأذنين"),
            detail = LocalizedText(
                "ঘন দাড়ি খিলাল করা, হাত-পায়ের আঙুল খিলাল করা, সম্পূর্ণ মাথা মাসেহ এবং কান মাসেহ করা সুন্নত।",
                "Running wet fingers through a thick beard, interlacing fingers/toes, wiping the full head, and wiping the ears.",
                "تخليل اللحية والأصابع واستيعاب الرأس ومسح الأذنين من السنن."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("আবু দাউদ ১৩৫, ১৪৫, ১৪৮; তিরমিযী ৩৬", "Abu Dawud 135, 145, 148; Tirmidhi 36", "أبو داود ١٣٥، ١٤٥، ١٤٨؛ الترمذي ٣٦"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduRulingItem(
            id = "sunnah_5",
            isFard = false,
            categoryLabel = LocalizedText("সুন্নত", "Sunnah", "سنة"),
            title = LocalizedText("ধারাবাহিকতা (তারতীব) ও বিরতিহীনতা (মুওয়ালাত)", "Proper Sequence (Tartib) & Continuity (Muwalah)", "الترتيب والموالاة"),
            detail = LocalizedText(
                "কুরআনে বর্ণিত ক্রম অনুযায়ী অজু করা এবং এক অঙ্গ শুকানোর আগেই পরের অঙ্গ ধোয়া হানাফি ফিকহে সুন্নত (শাফেয়ি মতে তারতীব ফরজ)।",
                "Following the Quranic order without long pauses is Sunnah in Hanafi Fiqh (Tartib is Fard in Shafi'i Fiqh).",
                "الترتيب والموالاة سنة عند الحنفية، والترتيب فرض عند الشافعية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("রদ্দুল মুহতার, আল-হিদায়াহ (হানাফি ফিকহ)", "Radd al-Muhtar, Al-Hidayah (Hanafi Fiqh)", "رد المحتار؛ الهداية"),
                verificationStatus = ReligiousVerificationStatus.HANAFI_FIQH_CONSENSUS
            )
        )
    )

    val madhabDifferences: List<WuduMadhabDifference> = listOf(
        WuduMadhabDifference(
            topic = LocalizedText("নিয়ত (Niyyah)", "Intention (Niyyah)", "النية"),
            hanafiView = LocalizedText("অজুর নিয়ত করা সুন্নত (সওয়াবের জন্য); নিয়ত ছাড়া ধুলেও অজু শুদ্ধ হয়ে যায়।", "Sunnah (Wudu is valid even without intention, though rewarded with it).", "سنة (يصح الوضوء بدونها ويُثاب عليها)."),
            shafiiView = LocalizedText("মুখমণ্ডল ধোয়ার শুরুতে অন্তরে নিয়ত করা ফরজ; নিয়ত ছাড়া অজু শুদ্ধ হয় না।", "Fard when starting to wash the face; Wudu is invalid without it.", "فرض عند أول غسل الوجه لا يصح الوضوء بدونه."),
            sourceNote = LocalizedText("আল-হিদায়াহ (হানাফি); আল-মাজমু (শাফেয়ি)", "Al-Hidayah (Hanafi); Al-Majmu' (Shafi'i)", "الهداية؛ المجموع للنووي")
        ),
        WuduMadhabDifference(
            topic = LocalizedText("মাথা মাসেহের পরিমাণ", "Extent of Head Masah", "قدر مسح الرأس"),
            hanafiView = LocalizedText("মাথার অন্তত এক-চতুর্থাংশ (১/৪ অংশ) মাসেহ করা ফরজ; সম্পূর্ণ মাথা সুন্নত।", "At least 1/4 of the head is Fard; full head is Sunnah.", "فرضه ربع الرأس، ومسح جميعه سنة."),
            shafiiView = LocalizedText("মাথার সামান্য অংশ (কয়েকটি চুলও) মাসেহ করলে ফরজ আদায় হয়; পূর্ণ মাথা সুন্নত।", "Even a minimal part of the head/hair is Fard; full head is Sunnah.", "يكفي مسح أقل ما يقع عليه الاسم، واستيعابه سنة."),
            sourceNote = LocalizedText("সুরা মায়িদাহ ৫:৬-এর তাফসির ও ফিকহি ব্যাখ্যা", "Fiqh interpretation of Quran 5:6", "تفسير آية المائدة ٦ في المذهبين")
        ),
        WuduMadhabDifference(
            topic = LocalizedText("ধারাবাহিকতা (তারতীব)", "Sequence (Tartib)", "الترتيب"),
            hanafiView = LocalizedText("অঙ্গগুলোর ক্রম বজায় রাখা সুন্নত; কেউ আগে-পরে করলে অজু হয়ে যাবে (যদিও সুন্নতের খেলাফ)।", "Sunnah (recommended order; if reversed, Wudu remains valid).", "سنة (لو نكّس صح الوضوء مع مخالفة السنة)."),
            shafiiView = LocalizedText("কুরআনের ক্রম অনুযায়ী মুখ -> হাত -> মাথা -> পা ধোয়া ফরজ।", "Fard (obligatory sequence: face -> arms -> head -> feet).", "فرض لا يصح الوضوء إلا به."),
            sourceNote = LocalizedText("আল-হিদায়াহ (হানাফি); মিনহাজুত তালিবিন (শাফেয়ি)", "Al-Hidayah (Hanafi); Minhaj al-Talibin (Shafi'i)", "الهداية؛ منهاج الطالبين")
        )
    )

    val commonMistakes: List<WuduMistakeItem> = listOf(
        WuduMistakeItem(
            id = "mistake_dry_spots",
            title = LocalizedText("অঙ্গের কোনো অংশ বিশেষত গোড়ালি শুকনো রাখা", "Leaving Dry Spots (Especially Heels)", "ترك لمعة جافة وخاصة في العقبين"),
            detail = LocalizedText(
                "তাড়াহুড়ো করে অজু করলে পায়ের গোড়ালি বা টাখনুর পেছন দিকে পানি না পৌঁছানো মারাত্মক ভুল। হাদিসে শুকনো গোড়ালির জন্য জাহান্নামের শাস্তির সতর্কতা এসেছে।",
                "Rushing often leaves parts of the heels or ankles dry. Sahih Hadith strictly warns against leaving heels unwashed.",
                "العجلة قد تترك العقب أو ظاهر القدم جافاً، وقد ورد الوعيد الشديد للأعقاب من النار."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সহিহ বুখারি ৬০, ১৬৫; সহিহ মুসলিম ২৪১", "Sahih al-Bukhari 60, 165; Muslim 241", "البخاري ٦٠، ١٦٥؛ مسلم ٢٤١"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduMistakeItem(
            id = "mistake_elbows_ankles",
            title = LocalizedText("কনুই বা টাখনু ভালোভাবে না ধোয়া", "Not Fully Washing Elbows or Ankles", "عدم إتمام غسل المرفقين والكعبين"),
            detail = LocalizedText(
                "আস্তিন বা প্যান্ট পুরোপুরি না গোটানোর কারণে কনুই ও টাখনু বাদ পড়ে গেলে অজু সম্পূর্ণ হয় না—কারণ এগুলো অজুর ফরজ অঙ্গের অন্তর্ভুক্ত।",
                "Failing to roll up sleeves or trousers completely often leaves elbows or ankles dry, invalidating Wudu since both are Fard.",
                "ترك المرفقين أو الكعبين دون غسل يبطل الوضوء لأنهما من الفروض."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সুরা আল-মায়িদাহ ৫:৬; সহিহ মুসলিম ২৪৬", "Quran 5:6; Sahih Muslim 246", "المائدة ٦؛ صحيح مسلم ٢٤٦"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduMistakeItem(
            id = "mistake_between_fingers",
            title = LocalizedText("আঙুলের ফাঁকে ও আংটির নিচে পানি না পৌঁছানো", "Skipping Between Fingers/Toes & Under Rings", "عدم تخليل الأصابع وتحريك الخاتم"),
            detail = LocalizedText(
                "হাত ও পায়ের আঙুলের ফাঁকে খিলাল না করলে বা আঁটসাঁট আংটি/ঘড়ি না সরালে নিচের চামড়া শুকনো থেকে যেতে পারে।",
                "Without interlacing fingers and toes or adjusting tight rings, skin underneath may remain dry.",
                "عدم تخليل ما بين الأصابع قد يمنع وصول الماء إلى البشرة."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("সুনানে আবু দাউদ ১৪২, ১৪৮ (সহিহ)", "Sunan Abi Dawud 142, 148 (Sahih)", "سنن أبي داود ١٤٢، ١٤٨"),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduMistakeItem(
            id = "mistake_water_waste",
            title = LocalizedText("অপচয় করে অতিরিক্ত পানি ব্যবহার করা", "Wasting Excessive Water", "الإسراف في استعمال الماء"),
            detail = LocalizedText(
                "ট্যাপ পূর্ণ গতিতে ছেড়ে রেখে বেশি পানি খরচ করা ইসলামের শিক্ষার পরিপন্থী। নবী (সা.) প্রবহমান নদীর তীরে হলেও অজুতে পানি অপচয় করতে নিষেধ করেছেন এবং তিনি মাত্র এক মুদ (প্রায় আধা লিটারের কাছাকাছি) পানিতে অজু করতেন।",
                "Leaving the tap running wastefully goes against Sunnah. The Prophet (peace be upon him) performed Wudu with very little water (approx. one Mudd) and forbade waste even by a flowing river.",
                "الإسراف في الماء منهي عنه؛ فقد توضأ النبي ﷺ بالمدّ ونهى عن السرف ولو على نهر جارٍ."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সহিহ বুখারি ২০১; সুনানে ইবনে মাজাহ ৪২৫; সুরা আল-আ'রাফ ৭:৩১",
                    "Sahih al-Bukhari 201; Ibn Majah 425; Quran 7:31",
                    "البخاري ٢٠١؛ ابن ماجه ٤٢٥؛ الأعراف ٣١"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduMistakeItem(
            id = "mistake_fard_vs_sunnah",
            title = LocalizedText("অজুর ফরজ ও সুন্নতের পার্থক্য না জানা", "Confusing Fard with Sunnah Rulings", "عدم التمييز بين فروض الوضوء وسننه"),
            detail = LocalizedText(
                "যেমন কেউ যদি ভুলক্রমে কুলি না করে শুধু ফরজ অঙ্গ ধোয় তবে অজু হয়ে যাবে (যদিও সুন্নত ছুটেছে), কিন্তু ফরজ অঙ্গের সামান্য অংশও শুকনো থাকলে অজু হবে না। এই পার্থক্য জানা অজু শুদ্ধ রাখার জন্য অপরিহার্য।",
                "Missing a Sunnah like rinsing the mouth reduces reward without invalidating Wudu, whereas missing any part of a Fard limb invalidates Wudu completely.",
                "ترك السنة يُنقص الأجر ولا يبطل الوضوء، أما ترك جزء من الفرض فيبطل الوضوء."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText("আল-হিদায়াহ, নুরুল ইযাহ (হানাফি ফিকহ)", "Al-Hidayah, Nur al-Idah (Hanafi Fiqh)", "الهداية؛ نور الإيضاح"),
                verificationStatus = ReligiousVerificationStatus.HANAFI_FIQH_CONSENSUS
            )
        )
    )

    val wuduBreakers: List<WuduBreakerItem> = listOf(
        WuduBreakerItem(
            id = "break_natural_excretion",
            title = LocalizedText(
                "১. প্রাকৃতিক দুই রাস্তা দিয়ে কিছু নির্গত হওয়া",
                "1. Anything Exiting from the Two Private Passages",
                "١. كل ما خرج من السبيلين"
            ),
            detail = LocalizedText(
                "পায়খানা, প্রস্রাব, বায়ু, মযি, ওদি বা রক্ত—যেকোনো কিছু প্রাকৃতিক দুই রাস্তা দিয়ে বের হলে অজু ভেঙে যায়।",
                "Urine, stool, passing wind, madhi, wadi, or anything exiting from either private passage breaks Wudu.",
                "البول والغائط والريح والمذي والودي ينقض الوضوء بالإجماع."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুরা আল-মায়িদাহ ৫:৬; সহিহ বুখারি ১৩৫, ১৭৭; সহিহ মুসলিম ২২৫, ৩০৩",
                    "Quran 5:6; Sahih al-Bukhari 135, 177; Muslim 225, 303",
                    "المائدة ٦؛ البخاري ١٣٥، ١٧٧؛ مسلم ٢٢٥"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduBreakerItem(
            id = "break_flowing_blood",
            title = LocalizedText(
                "২. শরীর থেকে রক্ত বা পুঁজ বের হয়ে গড়িয়ে পড়া (হানাফি)",
                "2. Flowing Blood or Pus from a Wound (Hanafi Fiqh)",
                "٢. خروج الدم أو القيح السائل (عند الحنفية)"
            ),
            detail = LocalizedText(
                "হানাফি মাজহাব অনুযায়ী শরীরের কোনো স্থান কেটে রক্ত, পুঁজ বা হলুদ পানি বের হয়ে ক্ষতস্থান থেকে গড়িয়ে পড়লে (অর্থাৎ এমন স্থানে পৌঁছালে যা পবিত্র করা ওজু/গোসলে আবশ্যক) অজু ভেঙে যায়। ক্ষতস্থানের মুখে শুধু ভেসে থাকলে অজু ভাঙে না।",
                "In Hanafi Fiqh, if blood or pus exits a wound and flows past the edge onto clean skin, Wudu breaks. If it stays confined on the wound itself without flowing, Wudu remains valid.",
                "عند الحنفية: خروج النجاسة من غير السبيلين كالدم والقيح ينقض الوضوء إذا سال وتجاوز موضع الخروج."
            ),
            madhabComparison = LocalizedText(
                "মাজহাব পার্থক্য: শাফেয়ি মাজহাবে শরীরের অন্য স্থান থেকে প্রবাহিত রক্তে অজু ভাঙে না।",
                "Madhab Note: In Shafi'i Fiqh, blood from a cut outside the two passages does not break Wudu.",
                "عند الشافعية: خروج الدم من غير السبيلين لا ينقض الوضوء."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "আল-হিদায়াহ, রদ্দুল মুহতার (হানাফি ফিকহ); সুনানে দারাকুতনি ও মুসান্নাফ ইবনে আবী শায়বাহর দলিলভিত্তিক",
                    "Al-Hidayah, Radd al-Muhtar (Hanafi Fiqh)",
                    "الهداية؛ رد المحتار في الفقه الحنفي"
                ),
                verificationStatus = ReligiousVerificationStatus.HANAFI_FIQH_CONSENSUS
            )
        ),
        WuduBreakerItem(
            id = "break_mouthful_vomit",
            title = LocalizedText(
                "৩. মুখ ভরে বমি হওয়া (হানাফি)",
                "3. A Mouthful of Vomit (Hanafi Fiqh)",
                "٣. القيء ملء الفم (عند الحنفية)"
            ),
            detail = LocalizedText(
                "হানাফি ফিকহ অনুযায়ী খাদ্য, পানি বা পিত্তসহ বমি মুখ ভরে (যা কষ্ট ছাড়া মুখের ভেতরে আটকে রাখা যায় না) হলে অজু ভেঙে যায়। সামান্য থুথু বা অল্প ঢেকুর/বমিতে অজু ভাঙে না।",
                "In Hanafi Fiqh, vomiting a mouthful (so full it cannot easily be held inside without effort) breaks Wudu. Lesser amounts do not.",
                "القيء ملء الفم (طعاماً أو ماءً أو مرةً) ينقض الوضوء عند الحنفية."
            ),
            madhabComparison = LocalizedText(
                "হাদিস ও মাজহাব নোট: এ সংক্রান্ত হাদিসগুলোর (তিরমিযী ৮৭, ইবনে মাজাহ ১২২১) সনদ নিয়ে মুহাদ্দিসদের মধ্যে আলোচনা রয়েছে; শাফেয়ি মাজহাবে বমিতে অজু ভাঙে না।",
                "Grading & Madhab Note: Scholars discuss the chain strength of related Hadiths (Tirmidhi 87, Ibn Majah 1221); in Shafi'i Fiqh, vomiting does not break Wudu.",
                "تنبيه: اختلف المحدثون في أسانيد أحاديث القيء، ولا ينقض عند الشافعية."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "আল-হিদায়াহ (হানাফি); জামে তিরমিযী ৮৭, ইবনে মাজাহ ১২২১ প্রসঙ্গ",
                    "Al-Hidayah (Hanafi); Tirmidhi 87 & Ibn Majah 1221 discussion",
                    "الهداية؛ الترمذي ٨٧؛ ابن ماجه ١٢٢١"
                ),
                verificationStatus = ReligiousVerificationStatus.SCHOLARLY_DISCUSSION_NOTED
            )
        ),
        WuduBreakerItem(
            id = "break_deep_sleep",
            title = LocalizedText(
                "৪. চিৎ, কাত হয়ে বা হেলান দিয়ে ঘুমানো",
                "4. Deep Sleep Lying Down or Leaning",
                "٤. النوم مضجعاً أو متكئاً"
            ),
            detail = LocalizedText(
                "শরীর সম্পূর্ণ ঢিলে হয়ে যাওয়ার মতো ঘুম—যেমন চিৎ হয়ে, কাত হয়ে বা এমনভাবে হেলান দিয়ে ঘুমানো যে হেলান সরিয়ে নিলে পড়ে যাওয়ার অবস্থা হয়—তাতে অজু ভেঙে যায়। মাটিতে দৃঢ়ভাবে বসে সামান্য তন্দ্রাচ্ছন্ন হলে অজু ভাঙে না।",
                "Sleeping lying down or leaning so heavily that one would fall if support is removed breaks Wudu because control of the joints is lost. Lightly dozing while firmly seated does not break Wudu.",
                "النوم مضجعاً أو متكئاً على وجه تزول معه المقعدة عن الأرض ينقض الوضوء، بخلاف نعاس الجالس المتمكن."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "সুনানে আবু দাউদ ২০৩; সহিহ মুসলিম ৩৭৬; আল-হিদায়াহ",
                    "Sunan Abi Dawud 203; Sahih Muslim 376; Al-Hidayah",
                    "أبو داود ٢٠٣؛ صحيح مسلم ٣٧٦؛ الهداية"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduBreakerItem(
            id = "break_unconscious",
            title = LocalizedText(
                "৫. বেহুঁশ, অজ্ঞান বা মানসিক ভারসাম্য হারানো",
                "5. Loss of Consciousness, Fainting, or Insanity",
                "٥. الإغماء والجنون وزوال العقل"
            ),
            detail = LocalizedText(
                "অজ্ঞান হওয়া, বেহুঁশ হওয়া, নেশাগ্রস্ত হওয়া বা পাগল হয়ে যাওয়ার মাধ্যমে বোধশক্তি লোপ পেলে সর্বসম্মতিক্রমে অজু ভেঙে যায়।",
                "Fainting, anesthesia/unconsciousness, intoxication, or loss of sanity breaks Wudu by scholarly consensus.",
                "زوال العقل بالإغماء أو الجنون أو السكر ينقض الوضوء إجماعاً."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "ফিকহি ইজমা; সহিহ বুখারি ৬৮৭ (অজ্ঞান অবস্থার বিবরণ)",
                    "Scholarly Consensus (Ijma); Sahih al-Bukhari 687",
                    "الإجماع الفقهي؛ صحيح البخاري ٦٨٧"
                ),
                verificationStatus = ReligiousVerificationStatus.PRIMARY_SOURCE_QURAN_SAHIH
            )
        ),
        WuduBreakerItem(
            id = "break_qahqaha",
            title = LocalizedText(
                "৬. রুকু-সিজদাবিশিষ্ট নামাজে সশব্দে অট্টহাসি (হানাফি)",
                "6. Loud Laughter Inside Prayer (Hanafi Fiqh)",
                "٦. القهقهة في الصلاة ذات الركوع والسجود (عند الحنفية)"
            ),
            detail = LocalizedText(
                "হানাফি মাজহাব অনুযায়ী রুকু ও সিজদাযুক্ত নামাজের ভেতর প্রাপ্তবয়স্ক ব্যক্তি নিজে ও পাশের কেউ শুনতে পায় এমন শব্দে হাসলে (কাহকাহা) নামাজ ও অজু উভয়ই ভেঙে যায়। মুচকি হাসলে বা নামাজের বাইরে হাসলে অজু ভাঙে না।",
                "In Hanafi Fiqh, laughing aloud (so neighbors can hear) during a prayer with Ruku and Sujud breaks both prayer and Wudu. Smiling or laughing outside prayer does not break Wudu.",
                "القهقهة (الضحك المسموع للغير) من البالغ في صلاة ذات ركوع وسجود تنقض الصلاة والوضوء عند الحنفية، ولا تنقض خارج الصلاة."
            ),
            madhabComparison = LocalizedText(
                "মাজহাব পার্থক্য: শাফেয়ি মাজহাবে নামাজের মধ্যে হাসলে নামাজ ভেঙে যায়, কিন্তু অজু ভাঙে না। এ সংক্রান্ত হাদিসটি মুরসাল হিসেবে হানাফি ফিকহে দলিল হিসেবে গৃহীত।",
                "Madhab Note: In Shafi'i Fiqh, laughing breaks prayer but NOT Wudu; Hanafi Fiqh relies on a Mursal narration recorded by al-Daraqutni.",
                "عند الشافعية: القهقهة تبطل الصلاة ولا تنقض الوضوء."
            ),
            meta = ReligiousMeta(
                sourceReference = LocalizedText(
                    "আল-হিদায়াহ, রদ্দুল মুহতার (হানাফি ফিকহ); সুনানে দারাকুতনি (মুরসাল বর্ণনা)",
                    "Al-Hidayah, Radd al-Muhtar (Hanafi Fiqh); Al-Daraqutni (Mursal)",
                    "الهداية؛ رد المحتار؛ سنن الدارقطني"
                ),
                verificationStatus = ReligiousVerificationStatus.SCHOLARLY_DISCUSSION_NOTED
            )
        )
    )

    fun text(lt: LocalizedText, lang: AppLanguage): String = lt.get(lang)
}
