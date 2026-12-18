package com.example.data.verified

import com.example.data.model.HadithCategory
import com.example.data.model.HadithItem

object HadithCatalog {
    val allHadiths: List<HadithItem> = listOf(
        HadithItem(
            id = "h_ramadan_1",
            category = HadithCategory.FASTING,
            arabic = "مَنْ صَامَ رَمَضَانَ إِيمَانًا وَاحْتِسَابًا غُفِرَ لَهُ مَا تَقَدَّمَ مِنْ ذَنْبِهِ",
            translationBn = "যে ব্যক্তি ঈমান ও সওয়াবের আশায় রমজানের রোজা রাখে, তার পূর্ববর্তী গুনাহসমূহ ক্ষমা করে দেওয়া হয়।",
            translationEn = "Whoever fasts Ramadan out of faith and in hope of reward, his previous sins will be forgiven.",
            narratorEn = "Narrated by Abu Hurairah (RA)",
            narratorBn = "বর্ণনায়: আবু হুরায়রা (রা.)",
            reference = "Sahih al-Bukhari 38, Sahih Muslim 760"
        ),
        HadithItem(
            id = "h_ramadan_2",
            category = HadithCategory.FASTING,
            arabic = "تَسَحَّرُوا فَإِنَّ فِي السَّحُورِ بَرَكَةً",
            translationBn = "তোমরা সেহরি খাও, কেননা সেহরিতে বরকত রয়েছে।",
            translationEn = "Take Suhoor (pre-dawn meal), for indeed there is blessing in Suhoor.",
            narratorEn = "Narrated by Anas bin Malik (RA)",
            narratorBn = "বর্ণনায়: আনাস ইবনে মালিক (রা.)",
            reference = "Sahih al-Bukhari 1923, Sahih Muslim 1095"
        ),
        HadithItem(
            id = "h_ramadan_3",
            category = HadithCategory.FASTING,
            arabic = "مَنْ قَامَ لَيْلَةَ الْقَدْرِ إِيمَانًا وَاحْتِسَابًا غُفِرَ لَهُ مَا تَقَدَّمَ مِنْ ذَنْبِهِ",
            translationBn = "যে ব্যক্তি ঈমান ও সওয়াবের আশায় লাইলাতুল কদরে কিয়াম (ইবাদত) করে, তার পূর্ববর্তী গুনাহসমূহ ক্ষমা করে দেওয়া হয়।",
            translationEn = "Whoever stands in prayer during Laylatul Qadr out of faith and hoping for reward will have his past sins forgiven.",
            narratorEn = "Narrated by Abu Hurairah (RA)",
            narratorBn = "বর্ণনায়: আবু হুরায়রা (রা.)",
            reference = "Sahih al-Bukhari 1901"
        ),
        HadithItem(
            id = "h_quran_1",
            category = HadithCategory.QURAN,
            arabic = "خَيْرُكُمْ مَنْ تَعَلَّمَ الْقُرْآنَ وَعَلَّمَهُ",
            translationBn = "তোমাদের মধ্যে সর্বোত্তম সেই ব্যক্তি, যে নিজে কুরআন শেখে এবং অন্যকে শেখায়।",
            translationEn = "The best among you are those who learn the Quran and teach it.",
            narratorEn = "Narrated by Uthman bin Affan (RA)",
            narratorBn = "বর্ণনায়: উসমান ইবনে আফফান (রা.)",
            reference = "Sahih al-Bukhari 5027"
        ),
        HadithItem(
            id = "h_quran_2",
            category = HadithCategory.QURAN,
            arabic = "اقْرَءُوا الْقُرْآنَ فَإِنَّهُ يَأْتِي يَوْمَ الْقِيَامَةِ شَفِيعًا لِأَصْحَابِهِ",
            translationBn = "তোমরা কুরআন তিলাওয়াত করো; কারণ কিয়ামতের দিন এটি তার পাঠকদের জন্য সুপারিশকারী হয়ে উপস্থিত হবে।",
            translationEn = "Read the Quran, for indeed it will come on the Day of Resurrection as an intercessor for its companions.",
            narratorEn = "Narrated by Abu Umamah (RA)",
            narratorBn = "বর্ণনায়: আবু উমামা (রা.)",
            reference = "Sahih Muslim 804"
        ),
        HadithItem(
            id = "h_prayer_1",
            category = HadithCategory.PRAYER,
            arabic = "أَقْرَبُ مَا يَكُونُ الْعَبْدُ مِنْ رَبِّهِ وَهُوَ سَاجِدٌ فَأَكْثِرُوا الدُّعَاءَ",
            translationBn = "বান্দা তার রবের সবচেয়ে নিকটবর্তী হয় যখন সে সিজদায় থাকে। অতএব তোমরা সে অবস্থায় বেশি বেশি দোয়া করো।",
            translationEn = "The closest a servant comes to his Lord is when he is prostrating, so make plenty of supplication therein.",
            narratorEn = "Narrated by Abu Hurairah (RA)",
            narratorBn = "বর্ণনায়: আবু হুরায়রা (রা.)",
            reference = "Sahih Muslim 482"
        ),
        HadithItem(
            id = "h_charity_1",
            category = HadithCategory.CHARITY,
            arabic = "مَا نَقَصَتْ صَدَقَةٌ مِنْ مَالٍ",
            translationBn = "দান-সদকা কখনো সম্পদকে কমিয়ে দেয় না।",
            translationEn = "Charity does not decrease wealth.",
            narratorEn = "Narrated by Abu Hurairah (RA)",
            narratorBn = "বর্ণনায়: আবু হুরায়রা (রা.)",
            reference = "Sahih Muslim 2588"
        ),
        HadithItem(
            id = "h_character_1",
            category = HadithCategory.CHARACTER,
            arabic = "إِنَّمَا بُعِثْتُ لِأُتَمِّمَ صَالِحَ الْأَخْلَاقِ",
            translationBn = "নিশ্চয়ই আমি উত্তম চরিত্রের পূর্ণতা সাধনের জন্যই প্রেরিত হয়েছি।",
            translationEn = "Indeed, I was only sent to perfect righteous character.",
            narratorEn = "Narrated by Abu Hurairah (RA)",
            narratorBn = "বর্ণনায়: আবু হুরায়রা (রা.)",
            reference = "Musnad Ahmad 8952, Al-Adab Al-Mufrad 273 (Sahih)"
        ),
        HadithItem(
            id = "h_character_2",
            category = HadithCategory.CHARACTER,
            arabic = "تَبَسُّمُكَ فِي وَجْهِ أَخِيكَ لَكَ صَدَقَةٌ",
            translationBn = "তোমার ভাইয়ের মুখে হাসি ফোটানো (হাসিমুখে কথা বলা) তোমার জন্য একটি সদকা।",
            translationEn = "Your smiling in the face of your brother is charity for you.",
            narratorEn = "Narrated by Abu Dharr (RA)",
            narratorBn = "বর্ণনায়: আবু যার (রা.)",
            reference = "Jami` at-Tirmidhi 1956 (Hasan)"
        )
    )
}
