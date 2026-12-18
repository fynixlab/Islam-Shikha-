package com.example.core.i18n

data class LocalizedText(
    val bn: String,
    val en: String,
    val ar: String,
    val ur: String = en,
    val id: String = en,
    val hi: String = en,
    val tr: String = en,
    val fa: String = en,
    val ms: String = en,
    val fr: String = en,
    val de: String = en,
    val ru: String = en,
    val zh: String = en
) {
    fun get(language: AppLanguage): String = when (language) {
        AppLanguage.BENGALI -> bn
        AppLanguage.ENGLISH -> en
        AppLanguage.ARABIC -> ar
        AppLanguage.URDU -> ur
        AppLanguage.INDONESIAN -> id
        AppLanguage.HINDI -> hi
        AppLanguage.TURKISH -> tr
        AppLanguage.PERSIAN -> fa
        AppLanguage.MALAY -> ms
        AppLanguage.FRENCH -> fr
        AppLanguage.GERMAN -> de
        AppLanguage.RUSSIAN -> ru
        AppLanguage.CHINESE -> zh
    }
}

object NoorStrings {
    val appTitle = LocalizedText(
        bn = "ইসলাম শিক্ষা",
        en = "Islam Shikkha",
        ar = "تعليم الإسلام",
        ur = "اسلام شکشا",
        id = "Islam Shikkha",
        hi = "इस्लाम शिक्षा",
        tr = "İslam Eğitimi",
        fa = "آموزش اسلام",
        ms = "Islam Shikkha",
        fr = "Islam Shikkha",
        de = "Islam Shikkha",
        ru = "Ислам Шикха",
        zh = "伊斯兰学习"
    )
    val appSubtitle = LocalizedText(
        bn = "সহিহ দ্বীনি শিক্ষা ও ইবাদতের বিশ্বস্ত সঙ্গী",
        en = "Your Trusted Companion for Islamic Learning & Worship",
        ar = "رفيقك الموثوق لتعلّم الإسلام والعبادة",
        ur = "مستند اسلامی تعلیم اور عبادت کا قابلِ اعتماد ساتھی",
        id = "Pendamping Tepercaya Belajar Islam & Ibadah",
        hi = "सही इस्लामी तालीम और इबादत का भरोसेमंद साथी",
        tr = "Güvenilir İslami Eğitim ve İbadet Rehberiniz",
        fa = "همراه مطمئن برای آموزش اسلامی و عبادت",
        ms = "Rakan Dipercayai Pembelajaran Islam & Ibadah",
        fr = "Votre compagnon fiable pour l'apprentissage et le culte",
        de = "Ihr verlässlicher Begleiter für Islamisches Wissen & Gebet",
        ru = "Надёжный спутник для изучения ислама и поклонения",
        zh = "您值得信赖的伊斯兰学习与功修伙伴"
    )
    val selectLanguageTitle = LocalizedText(
        bn = "ভাষা নির্বাচন করুন",
        en = "Select Language",
        ar = "اختر اللغة",
        ur = "زبان منتخب کریں",
        id = "Pilih Bahasa",
        hi = "भाषा चुनें",
        tr = "Dil Seçin",
        fa = "انتخاب زبان",
        ms = "Pilih Bahasa",
        fr = "Choisir la langue",
        de = "Sprache wählen",
        ru = "Выберите язык",
        zh = "选择语言"
    )
    val selectLanguageHint = LocalizedText(
        bn = "১৩টি ভাষার মধ্য থেকে আপনার পছন্দের ভাষা বেছে নিন। যেকোনো সময় সেটিংস থেকে পরিবর্তন করতে পারবেন।",
        en = "Choose from 13 languages. You can change it anytime in Settings.",
        ar = "اختر من بين ١٣ لغة. يمكنك التغيير في أي وقت من الإعدادات.",
        ur = "۱۳ زبانوں میں سے اپنی پسندیدہ زبان منتخب کریں۔ آپ کسی بھی وقت تبدیل کر سکتے ہیں۔",
        id = "Pilih dari 13 bahasa. Anda dapat mengubahnya kapan saja di Pengaturan.",
        hi = "13 भाषाओं में से अपनी भाषा चुनें। आप इसे सेटिंग्स से कभी भी बदल सकते हैं।",
        tr = "13 dilden birini seçin. İstediğiniz zaman Ayarlar'dan değiştirebilirsiniz.",
        fa = "از میان ۱۳ زبان انتخاب کنید. هر زمان می‌توانید در تنظیمات تغییر دهید.",
        ms = "Pilih daripada 13 bahasa. Anda boleh menukarnya bila-bila masa di Tetapan.",
        fr = "Choisissez parmi 13 langues. Modifiable à tout moment dans Paramètres.",
        de = "Wählen Sie aus 13 Sprachen. Jederzeit in den Einstellungen änderbar.",
        ru = "Выберите один из 13 языков. Можно изменить в любое время в Настройках.",
        zh = "从13种语言中选择，随时可在设置中更改。"
    )
    val continueBtn = LocalizedText(
        bn = "এগিয়ে যান", en = "Continue", ar = "متابعة",
        ur = "آگے بڑھیں", id = "Lanjutkan", hi = "आगे बढ़ें",
        tr = "Devam Et", fa = "ادامه", ms = "Teruskan",
        fr = "Continuer", de = "Weiter", ru = "Продолжить", zh = "继续"
    )

    // Bottom Navigation (Strictly 5 tabs)
    val navHome = LocalizedText(
        bn = "হোম", en = "Home", ar = "الرئيسية",
        ur = "ہوم", id = "Beranda", hi = "होम",
        tr = "Ana Sayfa", fa = "خانه", ms = "Utama",
        fr = "Accueil", de = "Start", ru = "Главная", zh = "首页"
    )
    val navQuran = LocalizedText(
        bn = "কুরআন", en = "Quran", ar = "القرآن",
        ur = "قرآن", id = "Al-Qur'an", hi = "क़ुरआन",
        tr = "Kur'an", fa = "قرآن", ms = "Al-Quran",
        fr = "Coran", de = "Koran", ru = "Коран", zh = "古兰经"
    )
    val navCalendar = LocalizedText(
        bn = "ক্যালেন্ডার", en = "Calendar", ar = "التقويم",
        ur = "کیلنڈر", id = "Kalender", hi = "कैलेंडर",
        tr = "Takvim", fa = "تقویم", ms = "Kalendar",
        fr = "Calendrier", de = "Kalender", ru = "Календарь", zh = "日历"
    )
    val navDua = LocalizedText(
        bn = "দোয়া", en = "Dua", ar = "الأدعية",
        ur = "دعائیں", id = "Doa", hi = "दुआ",
        tr = "Dua", fa = "دعا", ms = "Doa",
        fr = "Douas", de = "Duas", ru = "Дуа", zh = "祈祷"
    )
    val navPrayerGuide = LocalizedText(
        bn = "নামাজ গাইড", en = "Prayers", ar = "الصلاة",
        ur = "نماز", id = "Shalat", hi = "नमाज़",
        tr = "Namaz", fa = "نماز", ms = "Solat",
        fr = "Prière", de = "Gebet", ru = "Намаз", zh = "礼拜"
    )
    val navMore = LocalizedText(
        bn = "আরও", en = "More", ar = "المزيد",
        ur = "مزید", id = "Lainnya", hi = "और",
        tr = "Diğer", fa = "بیشتر", ms = "Lagi",
        fr = "Plus", de = "Mehr", ru = "Ещё", zh = "更多"
    )

    // Home Dashboard
    val ramadanDay = LocalizedText(
        bn = "রমজান দিন", en = "Ramadan Day", ar = "يوم رمضان",
        ur = "رمضان کا دن", id = "Hari Ramadan", hi = "रमज़ान दिन",
        tr = "Ramazan Günü", fa = "روز رمضان", ms = "Hari Ramadan",
        fr = "Jour du Ramadan", de = "Ramadan-Tag", ru = "День Рамадана", zh = "斋月第几天"
    )
    val ramadanCountdownLabel = LocalizedText(
        bn = "রমজান পর্যন্ত বাকি", en = "Countdown to Ramadan", ar = "العد التنازلي لرمضان",
        ur = "رمضان تک باقی", id = "Hitung Mundur Ramadan", hi = "रमज़ान तक शेष",
        tr = "Ramazan'a Kalan", fa = "شمارش معکوس رمضان", ms = "Kiraan Ramadan",
        fr = "Compte à rebours Ramadan", de = "Ramadan-Countdown", ru = "До Рамадана", zh = "距斋月还有"
    )
    val sehriEnds = LocalizedText(
        bn = "সেহরির শেষ সময়", en = "Sehri Ends", ar = "نهاية السحور",
        ur = "اختتامِ سحری", id = "Batas Sahur", hi = "सहरी समाप्ति",
        tr = "İmsak / Sahur", fa = "پایان سحر", ms = "Tamat Sahur",
        fr = "Fin du Sahur", de = "Sahur-Ende", ru = "Конец сухура", zh = "封斋结束"
    )
    val iftarTime = LocalizedText(
        bn = "ইফতারের সময়", en = "Iftar Time", ar = "وقت الإفطار",
        ur = "وقتِ افطار", id = "Waktu Berbuka", hi = "इफ़्तार समय",
        tr = "İftar Vakti", fa = "وقت افطار", ms = "Waktu Berbuka",
        fr = "Heure de l'Iftar", de = "Iftar-Zeit", ru = "Время ифтара", zh = "开斋时间"
    )
    val prayerTimes = LocalizedText(
        bn = "নামাজের সময়সূচি", en = "Prayer Times", ar = "أوقات الصلاة",
        ur = "اوقاتِ نماز", id = "Jadwal Shalat", hi = "नमाज़ का समय",
        tr = "Namaz Vakitleri", fa = "اوقات شرعی", ms = "Waktu Solat",
        fr = "Heures de prière", de = "Gebetszeiten", ru = "Время намаза", zh = "礼拜时间"
    )
    val nextPrayer = LocalizedText(
        bn = "পরবর্তী নামাজ", en = "Next Prayer", ar = "الصلاة القادمة",
        ur = "اگلی نماز", id = "Shalat Berikutnya", hi = "अगली नमाज़",
        tr = "Sonraki Vakit", fa = "نماز بعدی", ms = "Solat Seterusnya",
        fr = "Prochaine prière", de = "Nächstes Gebet", ru = "Следующий намаз", zh = "下次礼拜"
    )
    val todaysVerse = LocalizedText(
        bn = "আজকের কুরআন আয়াত", en = "Today's Quran Verse", ar = "آية اليوم",
        ur = "آج کی قرآنی آیت", id = "Ayat Hari Ini", hi = "आज की आयत",
        tr = "Günün Ayeti", fa = "آیه امروز", ms = "Ayat Hari Ini",
        fr = "Verset du jour", de = "Vers des Tages", ru = "Аят дня", zh = "今日经文"
    )
    val dailyHadith = LocalizedText(
        bn = "দৈনিক হাদিস", en = "Daily Hadith", ar = "حديث اليوم",
        ur = "آج کی حدیث", id = "Hadis Harian", hi = "दैनिक हदीस",
        tr = "Günün Hadisi", fa = "حدیث روز", ms = "Hadis Harian",
        fr = "Hadith du jour", de = "Hadith des Tages", ru = "Хадис дня", zh = "每日圣训"
    )
    val dailyWorshipProgress = LocalizedText(
        bn = "দৈনিক ইবাদতের অগ্রগতি", en = "Daily Worship Progress", ar = "تقدم العبادة اليومي",
        ur = "روزانہ عبادت کی پیش رفت", id = "Progres Ibadah Harian", hi = "दैनिक इबादत प्रगति",
        tr = "Günlük İbadet Takibi", fa = "پیشرفت عبادت روزانه", ms = "Kemajuan Ibadah Harian",
        fr = "Progrès quotidien", de = "Täglicher Fortschritt", ru = "Прогресс поклонения", zh = "每日功修进度"
    )
    val readMore = LocalizedText(
        bn = "আরও পড়ুন", en = "Read More", ar = "اقرأ المزيد",
        ur = "مزید پڑھیں", id = "Baca Selengkapnya", hi = "और पढ़ें",
        tr = "Devamını Oku", fa = "بیشتر بخوانید", ms = "Baca Lagi",
        fr = "Lire plus", de = "Mehr lesen", ru = "Читать далее", zh = "阅读更多"
    )
    val viewAll = LocalizedText(
        bn = "সব দেখুন", en = "View All", ar = "عرض الكل",
        ur = "سب دیکھیں", id = "Lihat Semua", hi = "सभी देखें",
        tr = "Tümünü Gör", fa = "مشاهده همه", ms = "Lihat Semua",
        fr = "Tout voir", de = "Alle ansehen", ru = "Смотреть все", zh = "查看全部"
    )
    val quickActions = LocalizedText(
        bn = "দ্রুত সেবা", en = "Quick Access", ar = "وصول سريع",
        ur = "فوری رسائی", id = "Akses Cepat", hi = "त्वरित सेवाएं",
        tr = "Hızlı Erişim", fa = "دسترسی سریع", ms = "Akses Pantas",
        fr = "Accès rapide", de = "Schnellzugriff", ru = "Быстрый доступ", zh = "快捷入口"
    )

    // Prayers
    val fajr = LocalizedText("ফজর", "Fajr", "الفجر", "فجر", "Subuh", "फ़ज्र", "İmsak/Sabah", "صبح", "Subuh", "Fajr", "Fadschr", "Фаджр", "晨礼")
    val sunrise = LocalizedText("সূর্যোদয়", "Sunrise", "الشروق", "طلوعِ آفتاب", "Terbit", "सूर्योदय", "Güneş", "طلوع آفتاب", "Syuruk", "Lever du soleil", "Sonnenaufgang", "Восход", "日出")
    val sunset = LocalizedText("সূর্যাস্ত", "Sunset", "الغروب", "غروبِ آفتاب", "Terbenam", "सूर्यास्त", "Gün Batımı", "غروب آفتاب", "Terbenam", "Coucher du soleil", "Sonnenuntergang", "Закат", "日落")
    val dhuhr = LocalizedText("যোহর", "Dhuhr", "الظهر", "ظہر", "Dzuhur", "ज़ुहर", "Öğle", "ظهر", "Zohor", "Dhuhr", "Dhuhr", "Зухр", "晌礼")
    val asr = LocalizedText("আসর", "Asr", "العصر", "عصر", "Ashar", "अस्र", "İkindi", "عصر", "Asar", "Asr", "Asr", "Аср", "晡礼")
    val maghrib = LocalizedText("মাগরিব", "Maghrib", "المغرب", "مغرب", "Maghrib", "मग़रिब", "Akşam", "مغرب", "Maghrib", "Maghrib", "Maghrib", "Магриб", "昏礼")
    val isha = LocalizedText("ইশা", "Isha", "العشاء", "عشاء", "Isya", "इशा", "Yatsı", "عشاء", "Isyak", "Isha", "Ischa", "Иша", "宵礼")
    val sehri = LocalizedText("সেহরি", "Sehri", "السحور", "سحری", "Sahur", "सहरी", "Sahur", "سحر", "Sahur", "Sahur", "Sahur", "Сухур", "封斋")
    val iftar = LocalizedText("ইফতার", "Iftar", "الإفطار", "افطار", "Berbuka", "इफ़्तार", "İftar", "افطار", "Berbuka", "Iftar", "Iftar", "Ифтар", "开斋")

    // Quran
    val alQuran = LocalizedText(
        "আল-কুরআন", "Al-Quran", "القرآن الكريم",
        "القرآن الکریم", "Al-Qur'an", "अल-क़ुरआन", "Kur'an-ı Kerim",
        "قرآن کریم", "Al-Quran", "Le Saint Coran", "Der edle Koran", "Священный Коран", "尊贵的古兰经"
    )
    val searchSurah = LocalizedText(
        "সূরা খুঁজুন...", "Search Surah...", "ابحث عن سورة...",
        "سورت تلاش کریں...", "Cari Surah...", "सूरा खोजें...", "Sure Ara...",
        "جستجوی سوره...", "Cari Surah...", "Rechercher une sourate...", "Sure suchen...", "Поиск суры...", "搜索苏拉..."
    )
    val surahsTab = LocalizedText(
        "সূরা সমূহ (১১৪)", "Surahs (114)", "السور (١١٤)",
        "سورتیں (۱۱۴)", "Surah (114)", "सूरा (114)", "Sureler (114)",
        "سوره‌ها (۱۱۴)", "Surah (114)", "Sourates (114)", "Suren (114)", "Суры (114)", "章节 (114)"
    )
    val bookmarksTab = LocalizedText(
        "বুকমার্ক", "Bookmarks", "المفضلة",
        "بک مارکس", "Penanda", "बुकमार्क", "Yer İmleri",
        "نشانک‌ها", "Penanda", "Signets", "Lesezeichen", "Закладки", "书签"
    )
    val historyTab = LocalizedText(
        "ইতিহাস", "History", "السجل",
        "تاریخچہ", "Riwayat", "इतिहास", "Geçmiş",
        "تاریخچه", "Sejarah", "Historique", "Verlauf", "История", "历史"
    )
    val recentlyRead = LocalizedText(
        "সম্প্রতি পঠিত", "Recently Read", "قرئت مؤخراً",
        "حالیہ پڑھی ہوئی", "Terakhir Dibaca", "हाल में पढ़ा", "Son Okunanlar",
        "اخیراً خوانده شده", "Baru Dibaca", "Lus récemment", "Zuletzt gelesen", "Недавно прочитано", "最近阅读"
    )
    val ayahsLabel = LocalizedText(
        "আয়াত", "Ayahs", "آية",
        "آیات", "Ayat", "आयतें", "Ayet",
        "آیه", "Ayat", "Versets", "Verse", "Аяты", "节"
    )
    val makki = LocalizedText("মাক্কী", "Makki", "مكية", "مکی", "Makkiyah", "मक्की", "Mekki", "مکی", "Makki", "Mecquoise", "Mekkanisch", "Мекканская", "麦加")
    val madani = LocalizedText("মাদানী", "Madani", "مدنية", "مدنی", "Madaniyah", "मदनी", "Medeni", "مدنی", "Madani", "Médinoise", "Medinensisch", "Мединская", "麦地那")
    val fontSizeSettings = LocalizedText(
        "ফন্টের আকার", "Font Size", "حجم الخط",
        "فونٹ سائز", "Ukuran Font", "फ़ॉन्ट आकार", "Yazı Boyutu",
        "اندازه فونت", "Saiz Fon", "Taille de police", "Schriftgröße", "Размер шрифта", "字体大小"
    )
    val audioRecitation = LocalizedText(
        "তিলাওয়াত শুনুন", "Audio Recitation", "التلاوة الصوتية",
        "تلاوت سنیں", "Audio Tilawah", "तिलावत सुनें", "Sesli Tilavet",
        "تلاوت صوتی", "Bacaan Audio", "Récitation audio", "Audio-Rezitation", "Аудио чтение", "音频诵读"
    )
    val loadFullSurahOnline = LocalizedText(
        "অফলাইনের জন্য ডাউনলোড করুন", "Download for Offline Use", "تحميل للاستخدام دون إنترنت",
        "آف لائن پڑھنے کے لیے ڈاؤن لوڈ کریں", "Unduh untuk Offline", "ऑफ़लाइन पढ़ने के लिए डाउनलोड करें", "Çevrimdışı için İndir",
        "دانلود برای استفاده آفلاین", "Muat Turun untuk Luar Talian", "Télécharger hors ligne", "Offline herunterladen", "Скачать офлайн", "离线下载"
    )
    val downloadedOfflineReady = LocalizedText(
        "অফলাইনে পড়া ও শোনার জন্য সংরক্ষিত", "Downloaded for Offline Reading & Audio", "تم التحميل للقراءة والاستماع دون إنترنت",
        "آف لائن پڑھنے اور سننے کے لیے محفوظ", "Tersimpan untuk Mode Offline", "ऑफ़लाइन पढ़ने व सुनने के लिए सुरक्षित", "Çevrimdışı okuma ve ses için kaydedildi",
        "برای مطالعه و شنیدن آفلاین ذخیره شد", "Disimpan untuk Luar Talian", "Enregistré hors ligne", "Für Offline gespeichert", "Сохранено офлайн", "已保存供离线阅读与收听"
    )
    val offlineBundleNote = LocalizedText(
        "অফলাইন যাচাইকৃত আয়াত সংকলন", "Verified Offline Verses", "آيات موثقة متاحة بدون إنترنت",
        "تصدیق شدہ آف لائن آیات", "Ayat Terverifikasi Offline", "सत्यापित ऑफ़लाइन आयतें", "Doğrulanmış Çevrimdışı Ayetler",
        "آیات تاییدشده آفلاین", "Ayat Disahkan Luar Talian", "Versets hors ligne vérifiés", "Verifizierte Offline-Verse", "Проверенные офлайн-аяты", "已验证离线经文"
    )
    val aboutOptionTitle = LocalizedText(
        "অ্যাপ সম্পর্কে", "About App", "عن التطبيق",
        "ایپ کے بارے میں", "Tentang Aplikasi", "ऐप के बारे में", "Uygulama Hakkında",
        "درباره برنامه", "Tentang Aplikasi", "À propos", "Über die App", "О приложении", "关于应用"
    )
    val aboutOptionSubtitle = LocalizedText(
        "অ্যাপ ও ডেভেলপার সম্পর্কে জানুন।", "Learn about the app & developer.", "تعرّف على التطبيق والمطوّر.",
        "ایپ اور ڈویلپر کے بارے میں جانیں۔", "Pelajari tentang aplikasi & pengembang.", "ऐप और डेवलपर के बारे में जानें।", "Uygulama ve geliştirici hakkında bilgi.",
        "درباره برنامه و توسعه‌دهنده بدانید.", "Ketahui tentang aplikasi & pembangun.", "Découvrir l'application et le développeur.", "Über App & Entwickler.", "О приложении и разработчике.", "了解应用和开发者。"
    )

    // Calendar & Prayer
    val ramadanCalendar = LocalizedText(
        "রমজান ক্যালেন্ডার", "Ramadan Calendar", "تقويم رمضان",
        "رمضان کیلنڈر", "Kalender Ramadan", "रमज़ान कैलेंडर", "Ramazan Takvimi",
        "تقویم رمضان", "Kalendar Ramadan", "Calendrier du Ramadan", "Ramadan-Kalender", "Календарь Рамадана", "斋月日历"
    )
    val selectCity = LocalizedText(
        "জেলা / শহর নির্বাচন", "Select District / City", "اختر المدينة",
        "شہر منتخب کریں", "Pilih Kota", "शहर चुनें", "Şehir Seç",
        "انتخاب شهر", "Pilih Bandar", "Choisir la ville", "Stadt wählen", "Выбрать город", "选择城市"
    )
    val astronomicalSource = LocalizedText(
        "জ্যোতির্বিজ্ঞান ভিত্তিক সঠিক সময়সূচি", "Verified Astronomical Calculation", "حساب فلكي دقيق",
        "فلکیاتی حسابات پر مبنی", "Perhitungan Astronomi Terverifikasi", "सटीक खगोलीय गणना", "Doğrulanmış Astronomik Hesaplama",
        "محاسبه دقیق نجومی", "Pengiraan Astronomi Disahkan", "Calcul astronomique vérifié", "Verifizierte astronomische Berechnung", "Точный астрономический расчёт", "天文精确计算"
    )
    val prayerNotifications = LocalizedText(
        "নামাজের নোটিফিকেশন", "Prayer Notifications", "إشعارات الصلاة",
        "نماز کے نوٹیفکیشن", "Notifikasi Shalat", "नमाज़ सूचनाएं", "Namaz Bildirimleri",
        "اعلان‌های نماز", "Notifikasi Solat", "Notifications de prière", "Gebetsbenachrichtigungen", "Уведомления о намазе", "礼拜提醒"
    )
    val sendTestNotification = LocalizedText(
        "টেস্ট নোটিফিকেশন পাঠান", "Send Test Alert", "إرسال تنبيه تجريبي",
        "ٹیسٹ الرٹ بھیجیں", "Kirim Tes Notifikasi", "टेस्ट अलर्ट भेजें", "Test Bildirimi Gönder",
        "ارسال هشدار آزمایشی", "Hantar Ujian Notifikasi", "Envoyer une alerte test", "Testbenachrichtigung senden", "Отправить тест", "发送测试提醒"
    )
    val allPrayerGuide = LocalizedText(
        "সকল নামাজের নিয়ম", "All Prayer Guide", "دليل جميع الصلوات",
        "تمام نمازوں کا مکمل طریقہ", "Panduan Semua Shalat", "सभी नमाज़ों की गाइड", "Tüm Namazlar Rehberi",
        "راهنمای کامل نمازها", "Panduan Semua Solat", "Guide de toutes les prières", "Gebetsleitfaden", "Руководство по намазу", "礼拜完整指南"
    )
    val allPrayerGuideSubtitle = LocalizedText(
        "সহজভাবে শিখুন সকল নামাজের নিয়ম ও পদ্ধতি।", "Learn all prayer rules and methods easily.", "تعلّم أحكام جميع الصلوات وخطواتها بسهولة.",
        "تمام نمازوں کے اصول اور طریقے آسانی سے سیکھیں۔", "Pelajari aturan dan tata cara shalat dengan mudah.", "सभी नमाज़ के नियम आसानी से सीखें।", "Tüm namaz kurallarını kolayca öğrenin.",
        "احکام و روش تمام نمازها را به سادگی بیاموزید.", "Pelajari hukum dan cara solat dengan mudah.", "Apprenez facilement toutes les prières.", "Lernen Sie alle Gebetsregeln einfach.", "Изучайте правила всех намазов.", "轻松学习所有礼拜规则与方式。"
    )
    val wuduGuideTitle = LocalizedText(
        "অজুর নিয়ম (Wudu Guide)", "Wudu Guide", "دليل الوضوء الكامل",
        "وضو کا مکمل طریقہ", "Panduan Wudhu", "वज़ू गाइड", "Abdest Rehberi",
        "راهنمای وضو", "Panduan Wudhu", "Guide des ablutions", "Wudu-Leitfaden", "Руководство по омовению", "小净指南"
    )
    val wuduGuideSubtitle = LocalizedText(
        "পবিত্রতা অর্জনের সঠিক নিয়ম ও প্রয়োজনীয় দোয়া।", "Complete purification rules, steps & essential duas.", "الطريقة الصحيحة للوضوء والأدعية المأثورة.",
        "پاکیزگی حاصل کرنے کا درست طریقہ اور دعائیں۔", "Tata cara bersuci & doa lengkap.", "पाकी हासिल करने के सही नियम और दुआएं।", "Tam abdest kuralları ve duaları.",
        "احکام و مراحل کامل وضو و دعاها.", "Panduan lengkap bersuci & doa.", "Règles et invocations des ablutions.", "Vollständige Reinigungsregeln & Duas.", "Полные правила омовения и дуа.", "完整的小净步骤与祈祷词。"
    )

    // Dua & Hadith
    val duaAndAzkar = LocalizedText(
        "দোয়া ও যিকির", "Dua & Azkar", "الأدعية والأذكار",
        "دعائیں اور اذکار", "Doa & Dzikir", "दुआ और ज़िक्र", "Dualar ve Zikirler",
        "دعا و اذکار", "Doa & Zikir", "Douas & Adhkar", "Duas & Adhkar", "Дуа и зикры", "祈祷与赞念"
    )
    val hadithCollection = LocalizedText(
        "হাদিস সংকলন", "Hadith Collection", "مجموعة الأحاديث",
        "مجموعہ احادیث", "Kumpulan Hadis", "हदीस संग्रह", "Hadis Koleksiyonu",
        "مجموعه احادیث", "Koleksi Hadis", "Recueil de Hadiths", "Hadith-Sammlung", "Сборник хадисов", "圣训集"
    )
    val storiesAndHadithTitle = LocalizedText(
        "ইসলামিক গল্প ও হাদিস", "Islamic Stories & Hadith", "القصص الإسلامية والأحاديث",
        "اسلامی واقعات اور احادیث", "Kisah Islami & Hadis", "इस्लामी कहानियाँ व हदीस", "İslami Kıssalar ve Hadisler",
        "داستان‌های اسلامی و احادیث", "Kisah Islam & Hadis", "Histoires & Hadiths", "Islamische Geschichten & Hadithe", "Исламские истории и хадисы", "伊斯兰故事与圣训"
    )
    val storiesAndHadithSubtitle = LocalizedText(
        "নবী-রাসূল, সাহাবী ও সহিহ হাদিসের নির্ভরযোগ্য ভাণ্ডার", "Verified Prophets, Seerah, Sahaba & Sahih Hadith Library", "مكتبة موثقة للقصص النبوية والسيرة والأحاديث الصحيحة",
        "انبیاء، سیرت، صحابہ اور صحیح احادیث کا مستند خزانہ", "Kisah Nabi, Sirah, Sahabat & Hadis Shahih", "पैगंबरों, सहाबा और सहीह हदीस का संग्रह", "Peygamberler, Siyer, Sahabe ve Sahih Hadisler",
        "گنجینه موثق پیامبران، سیره، صحابه و احادیث", "Himpunan Kisah Nabi, Sirah, Sahabat & Hadis", "Récits des Prophètes, Sîra & Hadiths", "Propheten, Sira, Gefährten & Sahih-Hadithe", "Истории пророков, сира и достоверные хадисы", "先知故事、圣行传记与可靠圣训库"
    )
    val digitalTasbih = LocalizedText(
        "ডিজিটাল তাসবিহ", "Digital Tasbih", "المسبحة الرقمية",
        "ڈیجیٹل تسبیح", "Tasbih Digital", "डिजिटल तस्बीह", "Dijital Tesbih",
        "تسبیح دیجیتال", "Tasbih Digital", "Tasbih numérique", "Digitaler Tasbih", "Цифровой тасбих", "电子赞珠"
    )
    val worshipTracker = LocalizedText(
        "রমজান ট্র্যাকার", "Ramadan Tracker", "متتبع رمضان",
        "رمضان ٹریکر", "Pelacak Ramadan", "रमज़ान ट्रैकर", "Ramazan Takibi",
        "ردیاب رمضان", "Penjejak Ramadan", "Suivi du Ramadan", "Ramadan-Tracker", "Трекер Рамадана", "斋月追踪"
    )
    val islamicTools = LocalizedText(
        "ইসলামিক টুলস", "Islamic Tools", "الأدوات الإسلامية",
        "اسلامی ٹولز", "Alat Islami", "इस्लामी टूल्स", "İslami Araçlar",
        "ابزارهای اسلامی", "Alatan Islam", "Outils islamiques", "Islamische Werkzeuge", "Исламские инструменты", "伊斯兰工具"
    )
    val settings = LocalizedText(
        "সেটিংস", "Settings", "الإعدادات",
        "سیٹنگز", "Pengaturan", "सेटिंग्स", "Ayarlar",
        "تنظیمات", "Tetapan", "Paramètres", "Einstellungen", "Настройки", "设置"
    )

    // Tools
    val qiblaCompass = LocalizedText("কিবলা কম্পাস", "Qibla Compass", "بوصلة القبلة", "قبلہ کمپاس", "Kompas Kiblat", "क़िबला कम्पास", "Kıble Pusulası", "قبله‌نما", "Kompas Kiblat", "Boussole Qibla", "Qibla-Kompass", "Компас Киблы", "朝向指南针")
    val zakatCalculator = LocalizedText("যাকাত ক্যালকুলেটর", "Zakat Calculator", "حاسبة الزكاة", "زکوٰۃ کیلکولیٹر", "Kalkulator Zakat", "ज़कात कैलकुलेटर", "Zekat Hesaplayıcı", "محاسبه‌گر زکات", "Kalkulator Zakat", "Calculateur de Zakat", "Zakat-Rechner", "Калькулятор закята", "天课计算器")
    val islamicCalendar = LocalizedText("হিজরি ক্যালেন্ডার", "Islamic Calendar", "التقويم الهجري", "ہجری کیلنڈر", "Kalender Hijriah", "हिजरी कैलेंडर", "Hicri Takvim", "تقویم هجری", "Kalendar Hijrah", "Calendrier hégirien", "Islamischer Kalender", "Календарь хиджры", "伊斯兰历")
    val mosqueFinder = LocalizedText("মসজিদ খুঁজুন", "Mosque Finder", "البحث عن المساجد", "مسجد تلاش کریں", "Cari Masjid", "मस्जिद खोजें", "Cami Bul", "مسجد یاب", "Cari Masjid", "Trouver une mosquée", "Moschee finden", "Поиск мечети", "查找清真寺")

    // Tracker
    val fastingTracker = LocalizedText("রোজা ট্র্যাকার (৩০ দিন)", "Fasting Tracker (30 Days)", "متابعة الصيام", "روزہ ٹریکر", "Pelacak Puasa", "रोज़ा ट्रैकर", "Oruç Takibi", "ردیاب روزه", "Penjejak Puasa", "Suivi du jeûne", "Fasten-Tracker", "Трекер поста", "斋戒追踪")
    val dailySalah = LocalizedText("দৈনিক নামাজ", "Daily Salah", "الصلوات اليومية", "روزانہ نمازیں", "Shalat Harian", "दैनिक नमाज़", "Günlük Namaz", "نمازهای روزانه", "Solat Harian", "Prières quotidiennes", "Tägliche Gebete", "Ежедневный намаз", "每日礼拜")
    val quranGoal = LocalizedText("কুরআন পাঠের লক্ষ্য", "Quran Reading Goal", "هدف قراءة القرآن", "قرآن تلاوت کا ہدف", "Target Bacaan Al-Qur'an", "क़ुरआन पढ़ने का लक्ष्य", "Kur'an Okuma Hedefi", "هدف تلاوت قرآن", "Matlamat Bacaan Quran", "Objectif de lecture", "Koran-Leseziel", "Цель чтения Корана", "古兰经阅读目标")
    val worshipChecklist = LocalizedText("ইবাদত চেকলিস্ট", "Worship Checklist", "قائمة العبادات", "عبادات کی فہرست", "Daftar Ibadah", "इबादत चेकलिस्ट", "İbadet Listesi", "فهرست عبادات", "Senarai Ibadah", "Liste d'adoration", "Gebets-Checkliste", "Чек-лист поклонения", "功修清单")

    // More Menu & Themes
    val moreFeatures = LocalizedText("আরও ইসলামিক ফিচার", "More Islamic Features", "المزيد من المزايا", "مزید اسلامی فیچرز", "Fitur Islami Lainnya", "और इस्लामी फ़ीचर्स", "Diğer İslami Özellikler", "امکانات بیشتر", "Ciri Islam Lain", "Plus de fonctionnalités", "Weitere Funktionen", "Больше функций", "更多伊斯兰功能")
    val themeModeLabel = LocalizedText("থিম মোড", "Theme Mode", "المظهر", "تھیم موڈ", "Tema", "थीम मोड", "Tema Modu", "حالت پوسته", "Mod Tema", "Thème", "Design-Modus", "Тема", "主题模式")
    val darkMode = LocalizedText("ডার্ক মোড (পান্না)", "Dark (Emerald)", "الوضع الداكن", "ڈارک موڈ", "Gelap", "डार्क (एमरल्ड)", "Koyu Mod", "تاریک", "Mod Gelap", "Sombre", "Dunkel", "Тёмная", "深色模式")
    val lightMode = LocalizedText("লাইট মোড (ক্রিম)", "Light (Cream)", "الوضع الفاتح", "لائٹ موڈ", "Terang", "लाइट (क्रीम)", "Açık Mod", "روشن", "Mod Cerah", "Clair", "Hell", "Светлая", "浅色模式")
    val systemMode = LocalizedText("সিস্টেম", "System", "النظام", "سسٹم", "Sistem", "सिस्टम", "Sistem", "سیستم", "Sistem", "Système", "System", "Системная", "跟随系统")
    val themeMadinahGreen = LocalizedText("মদিনা সবুজ", "Madinah Green", "أخضر المدينة", "مدینہ سبز", "Hijau Madinah", "मदीना हरा", "Medine Yeşili", "سبز مدینه", "Hijau Madinah", "Vert Médine", "Medina-Grün", "Зелёный Медины", "麦地那绿")
    val themeMakkahRoyal = LocalizedText("মক্কা কিসওয়াহ", "Makkah Kiswah", "كسوة مكة", "مکہ کسوہ", "Kiswah Makkah", "मक्का किस्वा", "Mekke Kisvesi", "کسوه مکه", "Kiswah Makkah", "Kiswah La Mecque", "Mekka-Kiswa", "Кисва Мекки", "麦加黑金")
    val themeAndalusSapphire = LocalizedText("রাতের নীলকান্ত", "Night Sapphire", "ياقوت الليل", "رات کا نیلم", "Safir Malam", "नाइट सैफ़ायर", "Gece Safiri", "یاقوت شب", "Nilam Malam", "Saphir nocturne", "Nacht-Saphir", "Ночной сапфир", "夜蓝宝石")

    // New 8 Professional Systems Strings
    val sourceCenterTitle = LocalizedText(
        bn = "ইসলামিক উৎস ও রেফারেন্স", en = "Islamic Sources & References", ar = "المصادر والمراجع الإسلامية",
        ur = "اسلامی ذرائع و حوالہ جات", id = "Pusat Sumber & Referensi", hi = "इस्लामी स्रोत व संदर्भ",
        tr = "İslami Kaynaklar ve Referanslar", fa = "مرکز منابع و مراجع اسلامی", ms = "Pusat Sumber & Rujukan",
        fr = "Sources et références", de = "Quellen & Referenzen", ru = "Исламские источники и ссылки", zh = "伊斯兰文献与来源中心"
    )
    val verificationAndReportsTitle = LocalizedText(
        bn = "যাচাই ও সংশোধন কেন্দ্র", en = "Verification & Reports", ar = "التوثيق والبلاغات والتصحيح",
        ur = "تصدیق و اصلاح مرکز", id = "Verifikasi & Laporan", hi = "सत्यापन व सुधार केंद्र",
        tr = "Doğrulama ve Raporlar", fa = "مرکز تایید و اصلاح محتوا", ms = "Pengesahan & Laporan",
        fr = "Vérification et signalements", de = "Prüfung & Meldungen", ru = "Проверка и исправления", zh = "内容审核与纠错中心"
    )
    val advancedPrayerSettingsTitle = LocalizedText(
        bn = "উন্নত নামাজের সময় সেটিংস", en = "Advanced Prayer Settings", ar = "إعدادات أوقات الصلاة المتقدمة",
        ur = "اوقاتِ نماز کی جدید سیٹنگز", id = "Pengaturan Waktu Shalat Lanjutan", hi = "उन्नत नमाज़ समय सेटिंग्स",
        tr = "Gelişmiş Namaz Vakti Ayarları", fa = "تنظیمات پیشرفته اوقات نماز", ms = "Tetapan Solat Lanjutan",
        fr = "Paramètres de prière avancés", de = "Erweiterte Gebetszeiten", ru = "Расширенные настройки намаза", zh = "高级礼拜时间设置"
    )
    val advancedReadingSettingsTitle = LocalizedText(
        bn = "উন্নত কুরআন ও পাঠ সেটিংস", en = "Advanced Reading Settings", ar = "إعدادات القراءة المتقدمة",
        ur = "پڑھنے اور تلاوت کی جدید سیٹنگز", id = "Pengaturan Membaca Lanjutan", hi = "उन्नत पठन सेटिंग्स",
        tr = "Gelişmiş Okuma Ayarları", fa = "تنظیمات پیشرفته قرائت", ms = "Tetapan Bacaan Lanjutan",
        fr = "Paramètres de lecture avancés", de = "Erweiterte Lese-Einstellungen", ru = "Расширенные настройки чтения", zh = "高级阅读设置"
    )
    val smartNotificationsTitle = LocalizedText(
        bn = "স্মার্ট রিমাইন্ডার ও নোটিফিকেশন", en = "Smart Notifications", ar = "التنبيهات والتذكيرات الذكية",
        ur = "سمارٹ یاددہانی اور اطلاعات", id = "Notifikasi & Pengingat Pintar", hi = "स्मार्ट रिमाइंडर और सूचनाएं",
        tr = "Akıllı Bildirimler", fa = "اعلان‌ها و یادآوری‌های هوشمند", ms = "Notifikasi Pintar",
        fr = "Notifications intelligentes", de = "Intelligente Erinnerungen", ru = "Умные уведомления", zh = "智能提醒与通知"
    )
    val backupRestoreTitle = LocalizedText(
        bn = "ব্যাকআপ ও রিস্টোর", en = "Backup & Restore", ar = "النسخ الاحتياطي والاستعادة",
        ur = "بیک اپ اور بحالی", id = "Cadangkan & Pulihkan", hi = "बैकअप और रीस्टोर",
        tr = "Yedekle ve Geri Yükle", fa = "پشتیبان‌گیری و بازیابی", ms = "Sandaran & Pulihkan",
        fr = "Sauvegarde et restauration", de = "Sicherung & Wiederherstellung", ru = "Резервная копия и восстановление", zh = "备份与恢复"
    )
    val reportContentAction = LocalizedText(
        bn = "তথ্য যাচাই / রিপোর্ট", en = "Source & Report", ar = "المصدر والإبلاغ",
        ur = "حوالہ اور رپورٹ", id = "Sumber & Lapor", hi = "स्रोत व रिपोर्ट",
        tr = "Kaynak ve Bildir", fa = "منبع و گزارش", ms = "Sumber & Lapor",
        fr = "Source & Signaler", de = "Quelle & Melden", ru = "Источник и жалоба", zh = "来源与纠错"
    )
}
