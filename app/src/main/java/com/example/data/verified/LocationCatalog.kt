package com.example.data.verified

import com.example.data.model.CityLocation

object LocationCatalog {
    val allCities: List<CityLocation> = listOf(
        // Bangladesh Districts & Major Cities (Default: Dhaka)
        CityLocation("dhaka", "Dhaka", "ঢাকা", "دكا", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 23.8103, 90.4125, 6.0, true),
        CityLocation("chattogram", "Chattogram", "চট্টগ্রাম", "شيتاغونغ", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 22.3569, 91.7832, 6.0, true),
        CityLocation("sylhet", "Sylhet", "সিলেট", "سيلهيت", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 24.8949, 91.8687, 6.0, true),
        CityLocation("rajshahi", "Rajshahi", "রাজশাহী", "راجشاهي", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 24.3745, 88.6042, 6.0, true),
        CityLocation("khulna", "Khulna", "খুলনা", "خولنا", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 22.8456, 89.5403, 6.0, true),
        CityLocation("barishal", "Barishal", "বরিশাল", "باريسال", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 22.7010, 90.3535, 6.0, true),
        CityLocation("rangpur", "Rangpur", "রংপুর", "رانغبور", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 25.7439, 89.2752, 6.0, true),
        CityLocation("mymensingh", "Mymensingh", "ময়মনসিংহ", "ميمنسينغ", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 24.7471, 90.4203, 6.0, true),
        CityLocation("cumilla", "Cumilla", "কুমিল্লা", "كوميلا", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 23.4607, 91.1809, 6.0, true),
        CityLocation("coxsbazar", "Cox's Bazar", "কক্সবাজার", "كوكس بازار", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 21.4272, 92.0058, 6.0, true),
        CityLocation("bogura", "Bogura", "বগুড়া", "بوغرا", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 24.8465, 89.3776, 6.0, true),
        CityLocation("gazipur", "Gazipur", "গাজীপুর", "غازيبور", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 23.9999, 90.4203, 6.0, true),
        CityLocation("narayanganj", "Narayanganj", "নারায়ণগঞ্জ", "نارايانغانج", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 23.6238, 90.5000, 6.0, true),
        CityLocation("jashore", "Jashore", "যশোর", "جيسور", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 23.1634, 89.2182, 6.0, true),
        CityLocation("dinajpur", "Dinajpur", "দিনাজপুর", "ديناجبور", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 25.6217, 88.6354, 6.0, true),
        CityLocation("tangail", "Tangail", "টাঙ্গাইল", "تانغيل", "Bangladesh", "বাংলাদেশ", "بنغلاديش", 24.2513, 89.9167, 6.0, true),

        // Global Islamic & Diaspora Cities
        CityLocation("makkah", "Makkah", "মক্কা", "مكة المكرمة", "Saudi Arabia", "সৌদি আরব", "السعودية", 21.4225, 39.8262, 3.0, false),
        CityLocation("madinah", "Madinah", "মদিনা", "المدينة المنورة", "Saudi Arabia", "সৌদি আরব", "السعودية", 24.4672, 39.6111, 3.0, false),
        CityLocation("london", "London", "লন্ডন", "لندن", "UK", "যুক্তরাজ্য", "المملكة المتحدة", 51.5074, -0.1278, 0.0, false),
        CityLocation("newyork", "New York", "নিউ ইয়র্ক", "نيويورك", "USA", "যুক্তরাষ্ট্র", "الولايات المتحدة", 40.7128, -74.0060, -5.0, false),
        CityLocation("toronto", "Toronto", "টরন্টো", "تورونتو", "Canada", "কানাডা", "كندا", 43.6532, -79.3832, -5.0, false),
        CityLocation("kualalumpur", "Kuala Lumpur", "কুয়ালালামপুর", "كوالالمبور", "Malaysia", "মালয়েশিয়া", "ماليزيا", 3.1390, 101.6869, 8.0, false),
        CityLocation("jakarta", "Jakarta", "জাকার্তা", "جاكرتا", "Indonesia", "ইন্দোনেশিয়া", "إندونيسيا", -6.2088, 106.8456, 7.0, false),
        CityLocation("cairo", "Cairo", "কায়রো", "القاهرة", "Egypt", "মিশর", "مصر", 30.0444, 31.2357, 2.0, false),
        CityLocation("dubai", "Dubai", "দুবাই", "دبي", "UAE", "সংযুক্ত আরব আমিরাত", "الإمارات", 25.2048, 55.2708, 4.0, false),
        CityLocation("istanbul", "Istanbul", "ইস্তাম্বুল", "إسطنبول", "Turkey", "তুরস্ক", "تركيا", 41.0082, 28.9784, 3.0, false)
    )

    val defaultCity: CityLocation = allCities.first()

    fun findById(id: String?): CityLocation =
        allCities.firstOrNull { it.id == id } ?: defaultCity

    fun findNearest(lat: Double, lon: Double): CityLocation {
        return allCities.minByOrNull {
            com.example.core.astro.PrayerTimeCalculator.haversineKm(lat, lon, it.latitude, it.longitude)
        } ?: defaultCity
    }
}
