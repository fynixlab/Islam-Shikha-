package com.example.ui.screens

import android.content.Context
import android.content.Intent
import android.hardware.Sensor
import android.hardware.SensorEvent
import android.hardware.SensorEventListener
import android.hardware.SensorManager
import android.net.Uri
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.AccountBalanceWallet
import androidx.compose.material.icons.filled.CalendarMonth
import androidx.compose.material.icons.filled.CheckCircle
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.EventNote
import androidx.compose.material.icons.filled.Explore
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.Mosque
import androidx.compose.material.icons.filled.PlaylistAddCheck
import androidx.compose.material.icons.filled.RadioButtonChecked
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.core.astro.HijriCalendarHelper
import com.example.core.astro.PrayerTimeCalculator
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.model.CityLocation
import com.example.data.preferences.UserSettings
import com.example.ui.MosqueFinderUiState
import com.example.ui.components.CityPickerSheet
import com.example.ui.components.NoorCard
import com.example.ui.components.NoorSubScreenHeader
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalNoorPalette
import com.example.ui.theme.StatusSuccess
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.cos
import kotlin.math.roundToInt
import kotlin.math.sin

@Composable
fun IslamicToolsHubScreen(
    settings: UserSettings,
    onBack: () -> Unit,
    onOpenQibla: () -> Unit,
    onOpenTasbih: () -> Unit,
    onOpenQazaTracker: () -> Unit,
    onOpenZakat: () -> Unit,
    onOpenHijriCalendar: () -> Unit,
    onOpenMosqueFinder: () -> Unit,
    onOpenMahfelTracker: () -> Unit,
    onOpenUmrahTracker: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.islamicTools.get(lang),
            subtitle = when (lang) {
                AppLanguage.BENGALI -> "দৈনন্দিন প্রয়ােজনীয় ৮টি ইসলামিক টুলস"
                AppLanguage.ENGLISH -> "Qibla, Tasbih, Qaza, Zakat, Mosques & Umrah"
                AppLanguage.ARABIC -> "القبلة، المسبحة، القضاء، الزكاة والعمرة"
                else -> "Qibla, Tasbih, Qaza, Zakat, Mosques & Umrah"
            },
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                ToolRowCard(
                    title = NoorStrings.qiblaCompass.get(lang),
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "সেন্সর ও জিপিএস ভিত্তিক সঠিক কাবার দিকনির্দেশনা"
                        AppLanguage.ENGLISH -> "Real compass sensor & great-circle bearing to Kaaba"
                        AppLanguage.ARABIC -> "اتجاه القبلة الدقيق بالبوصلة"
                        else -> "Real compass sensor & great-circle bearing to Kaaba"
                    },
                    icon = Icons.Default.Explore,
                    onClick = onOpenQibla,
                    tag = "tool_qibla"
                )
            }
            item {
                ToolRowCard(
                    title = NoorStrings.digitalTasbih.get(lang),
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "তাসবিহ, ইস্তিগফার ও কাস্টম যিকির কাউন্টার"
                        AppLanguage.ENGLISH -> "SubhanAllah, Alhamdulillah & Custom Dhikr Counter"
                        AppLanguage.ARABIC -> "عداد الأذكار والتسبيح"
                        else -> "SubhanAllah, Alhamdulillah & Custom Dhikr Counter"
                    },
                    icon = Icons.Default.RadioButtonChecked,
                    onClick = onOpenTasbih,
                    tag = "tool_tasbih"
                )
            }
            item {
                ToolRowCard(
                    title = if (lang == AppLanguage.BENGALI) "কাজা নামাজ ট্র্যাকার" else "Qaza Salah Tracker",
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "বাকি ও আদায়কৃত কাজা সালাতের পূর্ণ হিসাব"
                        AppLanguage.ENGLISH -> "Track pending and completed Qaza prayers"
                        AppLanguage.ARABIC -> "حساب الصلوات الفائتة والمقضية"
                        else -> "Track pending and completed Qaza prayers"
                    },
                    icon = Icons.Default.PlaylistAddCheck,
                    onClick = onOpenQazaTracker,
                    tag = "tool_qaza"
                )
            }
            item {
                ToolRowCard(
                    title = NoorStrings.zakatCalculator.get(lang),
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "নিসাব ও ২.৫% যাকাত হিসাব করুন (BDT / USD)"
                        AppLanguage.ENGLISH -> "Calculate 2.5% Zakat with Gold & Silver Nisab"
                        AppLanguage.ARABIC -> "احسب زكاة مالك بسهولة"
                        else -> "Calculate 2.5% Zakat with Gold & Silver Nisab"
                    },
                    icon = Icons.Default.AccountBalanceWallet,
                    onClick = onOpenZakat,
                    tag = "tool_zakat"
                )
            }
            item {
                ToolRowCard(
                    title = NoorStrings.islamicCalendar.get(lang),
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "হিজরি তারিখ ও গুরুত্বপূর্ণ ইসলামিক দিবস"
                        AppLanguage.ENGLISH -> "Hijri dates & key Islamic events"
                        AppLanguage.ARABIC -> "التقويم الهجري والمناسبات الإسلامية"
                        else -> "Hijri dates & key Islamic events"
                    },
                    icon = Icons.Default.CalendarMonth,
                    onClick = onOpenHijriCalendar,
                    tag = "tool_hijri"
                )
            }
            item {
                ToolRowCard(
                    title = NoorStrings.mosqueFinder.get(lang),
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "নিকটস্থ মসজিদ খুঁজুন (OpenStreetMap ও Maps)"
                        AppLanguage.ENGLISH -> "Find nearby mosques via OpenStreetMap & Maps"
                        AppLanguage.ARABIC -> "البحث عن المساجد القريبة"
                        else -> "Find nearby mosques via OpenStreetMap & Maps"
                    },
                    icon = Icons.Default.Mosque,
                    onClick = onOpenMosqueFinder,
                    tag = "tool_mosques"
                )
            }
            item {
                ToolRowCard(
                    title = if (lang == AppLanguage.BENGALI) "মাহফিল ও তালিম ট্র্যাকার" else "Mahfel & Knowledge Tracker",
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "ওয়াজ মাহফিল ও তালিমের সময়সূচি এবং নোট"
                        AppLanguage.ENGLISH -> "Log Islamic lectures, dates, and takeaways"
                        AppLanguage.ARABIC -> "مواعيد وفوائد مجالس العلم"
                        else -> "Log Islamic lectures, dates, and takeaways"
                    },
                    icon = Icons.Default.EventNote,
                    onClick = onOpenMahfelTracker,
                    tag = "tool_mahfel"
                )
            }
            item {
                ToolRowCard(
                    title = if (lang == AppLanguage.BENGALI) "উমরাহ গাইড ও ট্র্যাকার" else "Umrah Guide & Tracker",
                    subtitle = when (lang) {
                        AppLanguage.BENGALI -> "ইহরাম, তাওয়াফ (৭) ও সাঈ (৭) লাইভ কাউন্টার"
                        AppLanguage.ENGLISH -> "Step-by-step Umrah checklist with live counters"
                        AppLanguage.ARABIC -> "دليل العمرة وعداد الطواف والسعي"
                        else -> "Step-by-step Umrah checklist with live counters"
                    },
                    icon = Icons.Default.CheckCircle,
                    onClick = onOpenUmrahTracker,
                    tag = "tool_umrah"
                )
            }
        }
    }
}

@Composable
private fun ToolRowCard(
    title: String,
    subtitle: String,
    icon: ImageVector,
    onClick: () -> Unit,
    tag: String
) {
    val palette = LocalNoorPalette.current
    NoorCard(onClick = onClick, modifier = Modifier.testTag(tag)) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(48.dp)
                    .clip(RoundedCornerShape(14.dp))
                    .background(palette.goldContainer),
                contentAlignment = Alignment.Center
            ) {
                Icon(icon, contentDescription = null, tint = palette.gold, modifier = Modifier.size(26.dp))
            }
            Spacer(modifier = Modifier.width(14.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = title,
                    style = MaterialTheme.typography.titleMedium,
                    color = palette.textPrimary,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary
                )
            }
            Icon(Icons.AutoMirrored.Filled.KeyboardArrowRight, contentDescription = null, tint = palette.gold)
        }
    }
}

@Composable
fun QiblaCompassScreen(
    settings: UserSettings,
    location: CityLocation,
    onBack: () -> Unit,
    onSelectCity: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    var showCityPicker by remember { mutableStateOf(false) }

    val qiblaBearing = remember(location) {
        PrayerTimeCalculator.calculateQiblaBearing(location.latitude, location.longitude).toFloat()
    }
    val distanceKm = remember(location) {
        PrayerTimeCalculator.distanceToKaabaKm(location.latitude, location.longitude)
    }

    var deviceAzimuth by remember { mutableFloatStateOf(0f) }
    var sensorAvailable by remember { mutableStateOf(false) }

    DisposableEffect(context) {
        val sensorManager = context.getSystemService(Context.SENSOR_SERVICE) as SensorManager
        val rotationSensor = sensorManager.getDefaultSensor(Sensor.TYPE_ROTATION_VECTOR)
        val listener = object : SensorEventListener {
            override fun onSensorChanged(event: SensorEvent) {
                val rotMatrix = FloatArray(9)
                SensorManager.getRotationMatrixFromVector(rotMatrix, event.values)
                val orientation = FloatArray(3)
                SensorManager.getOrientation(rotMatrix, orientation)
                val deg = (Math.toDegrees(orientation[0].toDouble()).toFloat() + 360f) % 360f
                deviceAzimuth = deg
            }

            override fun onAccuracyChanged(sensor: Sensor?, accuracy: Int) = Unit
        }
        if (rotationSensor != null) {
            sensorAvailable = true
            sensorManager.registerListener(listener, rotationSensor, SensorManager.SENSOR_DELAY_UI)
        }
        onDispose {
            if (rotationSensor != null) sensorManager.unregisterListener(listener)
        }
    }

    val dialRotation by animateFloatAsState(
        targetValue = if (sensorAvailable) -deviceAzimuth else 0f,
        animationSpec = spring(),
        label = "compass_dial"
    )
    val qiblaNeedleRotation by animateFloatAsState(
        targetValue = if (sensorAvailable) qiblaBearing - deviceAzimuth else qiblaBearing,
        animationSpec = spring(),
        label = "qibla_needle"
    )

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.qiblaCompass.get(lang),
            subtitle = location.displayName(lang),
            onBack = onBack,
            trailingAction = {
                IconButton(onClick = { showCityPicker = true }) {
                    Icon(Icons.Default.LocationOn, contentDescription = "City", tint = palette.gold)
                }
            }
        )

        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxWidth()
                .padding(20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.SpaceBetween
        ) {
            Surface(
                shape = RoundedCornerShape(16.dp),
                color = palette.card,
                border = BorderStroke(1.dp, palette.border)
            ) {
                Text(
                    text = if (sensorAvailable) {
                        "Live Compass Sensor Active • Hold device flat"
                    } else {
                        "Compass Sensor Unavailable on Device • Showing Calculated Qibla Bearing"
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = if (sensorAvailable) StatusSuccess else palette.gold,
                    textAlign = TextAlign.Center,
                    modifier = Modifier.padding(horizontal = 14.dp, vertical = 8.dp)
                )
            }

            // Custom Canvas Qibla Compass with Kaaba Center
            Box(
                modifier = Modifier.size(290.dp),
                contentAlignment = Alignment.Center
            ) {
                Canvas(modifier = Modifier.fillMaxSize()) {
                    val center = Offset(size.width / 2f, size.height / 2f)
                    val outerR = size.minDimension / 2f - 10.dp.toPx()

                    // Soft radial glow
                    drawCircle(
                        brush = Brush.radialGradient(
                            colors = listOf(GoldPrimary.copy(alpha = 0.22f), Color.Transparent),
                            center = center,
                            radius = outerR
                        ),
                        radius = outerR,
                        center = center
                    )

                    // Outer rings
                    drawCircle(
                        color = GoldPrimary.copy(alpha = 0.7f),
                        radius = outerR,
                        center = center,
                        style = Stroke(width = 2.dp.toPx())
                    )
                    drawCircle(
                        color = GoldPrimary.copy(alpha = 0.3f),
                        radius = outerR * 0.78f,
                        center = center,
                        style = Stroke(width = 1.dp.toPx())
                    )

                    // Degree ticks rotated with dial
                    rotate(dialRotation, pivot = center) {
                        for (deg in 0 until 360 step 15) {
                            val rad = Math.toRadians(deg.toDouble() - 90.0)
                            val inner = if (deg % 90 == 0) outerR * 0.84f else outerR * 0.90f
                            val p1 = Offset(
                                center.x + (inner * cos(rad)).toFloat(),
                                center.y + (inner * sin(rad)).toFloat()
                            )
                            val p2 = Offset(
                                center.x + (outerR * 0.97f * cos(rad)).toFloat(),
                                center.y + (outerR * 0.97f * sin(rad)).toFloat()
                            )
                            drawLine(
                                color = if (deg == 0) Color(0xFFE5534B) else GoldBright.copy(alpha = 0.65f),
                                start = p1,
                                end = p2,
                                strokeWidth = if (deg % 90 == 0) 3.dp.toPx() else 1.2.dp.toPx()
                            )
                        }
                    }

                    // Qibla pointer needle
                    rotate(qiblaNeedleRotation, pivot = center) {
                        val needlePath = Path().apply {
                            moveTo(center.x, center.y - outerR * 0.74f)
                            lineTo(center.x - 10.dp.toPx(), center.y - 12.dp.toPx())
                            lineTo(center.x + 10.dp.toPx(), center.y - 12.dp.toPx())
                            close()
                        }
                        drawPath(needlePath, color = GoldBright)
                        drawCircle(
                            color = GoldBright,
                            radius = 7.dp.toPx(),
                            center = Offset(center.x, center.y - outerR * 0.74f)
                        )
                    }

                    // Kaaba stylized emblem at center
                    val kaabaSize = 36.dp.toPx()
                    val topLeft = Offset(center.x - kaabaSize / 2f, center.y - kaabaSize / 2f)
                    drawRect(
                        color = Color(0xFF141414),
                        topLeft = topLeft,
                        size = Size(kaabaSize, kaabaSize)
                    )
                    drawRect(
                        color = GoldPrimary,
                        topLeft = topLeft,
                        size = Size(kaabaSize, kaabaSize),
                        style = Stroke(width = 1.5.dp.toPx())
                    )
                    drawLine(
                        color = GoldBright,
                        start = Offset(topLeft.x, topLeft.y + kaabaSize * 0.28f),
                        end = Offset(topLeft.x + kaabaSize, topLeft.y + kaabaSize * 0.28f),
                        strokeWidth = 3.dp.toPx()
                    )
                }
            }

            NoorCard {
                Column(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalAlignment = Alignment.CenterHorizontally
                ) {
                    Text(
                        text = "${qiblaBearing.roundToInt()}° ${cardinalDirection(qiblaBearing)}",
                        style = MaterialTheme.typography.displaySmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Distance to Kaaba: $distanceKm km • ${location.displayName(lang)}",
                        style = MaterialTheme.typography.bodyMedium,
                        color = palette.textSecondary,
                        textAlign = TextAlign.Center
                    )
                }
            }
        }
    }
}

private fun cardinalDirection(deg: Float): String {
    val dirs = listOf("N", "NE", "E", "SE", "S", "SW", "W", "NW")
    return dirs[((deg + 22.5f) / 45f).toInt() % 8]
}

@Composable
fun ZakatCalculatorScreen(
    settings: UserSettings,
    onBack: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language

    var currency by remember { mutableStateOf(if (settings.cityId in listOf("london")) "£" else if (settings.cityId in listOf("newyork", "toronto")) "$" else "৳") }
    var useSilverNisab by remember { mutableStateOf(true) }

    var cashText by remember { mutableStateOf("") }
    var bankText by remember { mutableStateOf("") }
    var goldSilverText by remember { mutableStateOf("") }
    var investmentsText by remember { mutableStateOf("") }
    var debtsText by remember { mutableStateOf("") }

    val totalAssets = (cashText.toDoubleOrNull() ?: 0.0) +
        (bankText.toDoubleOrNull() ?: 0.0) +
        (goldSilverText.toDoubleOrNull() ?: 0.0) +
        (investmentsText.toDoubleOrNull() ?: 0.0)
    val liabilities = debtsText.toDoubleOrNull() ?: 0.0
    val netWealth = (totalAssets - liabilities).coerceAtLeast(0.0)

    // Standard reference Nisab threshold (editable concept: 612.36g Silver vs 87.48g Gold approximate local values)
    val nisabThreshold = when (currency) {
        "৳" -> if (useSilverNisab) 105000.0 else 1150000.0
        "$" -> if (useSilverNisab) 620.0 else 7200.0
        "£" -> if (useSilverNisab) 490.0 else 5700.0
        else -> if (useSilverNisab) 2300.0 else 27000.0
    }
    val isEligible = netWealth >= nisabThreshold
    val zakatDue = if (isEligible) netWealth * 0.025 else 0.0
    val fmt = remember { NumberFormat.getNumberInstance(Locale.US).apply { maximumFractionDigits = 2 } }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.zakatCalculator.get(lang),
            subtitle = "2.5% Annual Obligatory Zakat",
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf("৳" to "BDT", "$" to "USD", "£" to "GBP", "﷼" to "SAR").forEach { (sym, code) ->
                        val active = currency == sym
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { currency = sym },
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) palette.gold else palette.card,
                            border = BorderStroke(1.dp, if (active) palette.gold else palette.border)
                        ) {
                            Text(
                                text = "$sym $code",
                                style = MaterialTheme.typography.labelLarge,
                                color = if (active) Color(0xFF0A211C) else palette.textPrimary,
                                fontWeight = FontWeight.Bold,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 10.dp)
                            )
                        }
                    }
                }
            }

            item {
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    listOf(true to "Silver Nisab (612.36g)", false to "Gold Nisab (87.48g)").forEach { (silver, label) ->
                        val active = useSilverNisab == silver
                        Surface(
                            modifier = Modifier
                                .weight(1f)
                                .clip(RoundedCornerShape(12.dp))
                                .clickable { useSilverNisab = silver },
                            shape = RoundedCornerShape(12.dp),
                            color = if (active) palette.goldContainer else palette.card,
                            border = BorderStroke(1.dp, if (active) palette.gold else palette.border)
                        ) {
                            Text(
                                text = label,
                                style = MaterialTheme.typography.labelMedium,
                                color = if (active) palette.gold else palette.textSecondary,
                                textAlign = TextAlign.Center,
                                modifier = Modifier.padding(vertical = 10.dp, horizontal = 6.dp)
                            )
                        }
                    }
                }
            }

            item {
                NoorCard {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        ZakatField("Cash on Hand ($currency)", cashText) { cashText = it }
                        ZakatField("Bank Savings ($currency)", bankText) { bankText = it }
                        ZakatField("Gold & Silver Value ($currency)", goldSilverText) { goldSilverText = it }
                        ZakatField("Investments & Business Stock ($currency)", investmentsText) { investmentsText = it }
                        ZakatField("Short-Term Debts / Liabilities ($currency)", debtsText) { debtsText = it }
                    }
                }
            }

            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold) {
                    Text(
                        text = "Net Zakatable Wealth: $currency ${fmt.format(netWealth)}",
                        style = MaterialTheme.typography.titleMedium,
                        color = palette.textPrimary
                    )
                    Text(
                        text = "Approx. Nisab Threshold: $currency ${fmt.format(nisabThreshold)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                    Spacer(modifier = Modifier.height(10.dp))
                    Text(
                        text = if (isEligible) "Zakat Payable (2.5%)" else "Below Nisab Threshold",
                        style = MaterialTheme.typography.labelLarge,
                        color = if (isEligible) palette.gold else palette.textSecondary
                    )
                    Text(
                        text = "$currency ${fmt.format(zakatDue)}",
                        style = MaterialTheme.typography.displaySmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
        }
    }
}

@Composable
private fun ZakatField(label: String, value: String, onChange: (String) -> Unit) {
    OutlinedTextField(
        value = value,
        onValueChange = { input -> onChange(input.filter { it.isDigit() || it == '.' }) },
        label = { Text(label) },
        singleLine = true,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(12.dp)
    )
}

@Composable
fun IslamicCalendarScreen(
    settings: UserSettings,
    onBack: () -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val hijriToday = remember { HijriCalendarHelper.todayHijri() }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.islamicCalendar.get(lang),
            subtitle = hijriToday.formatted(lang),
            onBack = onBack
        )

        LazyColumn(
            contentPadding = PaddingValues(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            item {
                NoorCard(containerColor = palette.elevatedCard, borderColor = palette.gold) {
                    Text(
                        text = hijriToday.formatted(lang),
                        style = MaterialTheme.typography.headlineSmall,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = when (lang) {
                            AppLanguage.BENGALI -> "উম্মুল কুরা / চান্দ্র ক্যালেন্ডার গণনা"
                            AppLanguage.ENGLISH -> "Hijri Lunar Calendar • Key Islamic Dates"
                            AppLanguage.ARABIC -> "التقويم الهجري القمري"
                            else -> "Hijri Lunar Calendar • Key Islamic Dates"
                        },
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                }
            }

            items(HijriCalendarHelper.islamicEvents) { event ->
                val gregCal = remember(hijriToday.year, event) {
                    HijriCalendarHelper.hijriToGregorianCalendar(hijriToday.year, event.hijriMonth, event.hijriDay)
                }
                val gregLabel = remember(gregCal) {
                    java.text.SimpleDateFormat("d MMM yyyy", Locale.ENGLISH).format(gregCal.time)
                }
                NoorCard {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(50.dp)
                                .clip(RoundedCornerShape(14.dp))
                                .background(palette.goldContainer),
                            contentAlignment = Alignment.Center
                        ) {
                            Text(
                                text = "${event.hijriDay}/${event.hijriMonth}",
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.gold,
                                fontWeight = FontWeight.Bold
                            )
                        }
                        Spacer(modifier = Modifier.width(14.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = event.title(lang),
                                style = MaterialTheme.typography.titleMedium,
                                color = palette.textPrimary,
                                fontWeight = FontWeight.Bold
                            )
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> event.descriptionBn
                                    AppLanguage.ENGLISH -> event.descriptionEn
                                    AppLanguage.ARABIC -> event.descriptionAr
                                    else -> event.descriptionEn
                                },
                                style = MaterialTheme.typography.bodySmall,
                                color = palette.textSecondary
                            )
                        }
                        Text(
                            text = gregLabel,
                            style = MaterialTheme.typography.labelSmall,
                            color = palette.gold
                        )
                    }
                }
            }
        }
    }
}

@Composable
fun MosqueFinderScreen(
    settings: UserSettings,
    location: CityLocation,
    mosqueState: MosqueFinderUiState,
    onBack: () -> Unit,
    onSearchMosques: () -> Unit,
    onSelectCity: (String) -> Unit
) {
    val palette = LocalNoorPalette.current
    val lang = settings.language
    val context = LocalContext.current
    var showCityPicker by remember { mutableStateOf(false) }

    if (showCityPicker) {
        CityPickerSheet(
            language = lang,
            selectedCityId = location.id,
            onSelectCity = { onSelectCity(it.id) },
            onDismiss = { showCityPicker = false }
        )
    }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(palette.background)
    ) {
        NoorSubScreenHeader(
            title = NoorStrings.mosqueFinder.get(lang),
            subtitle = location.displayName(lang),
            onBack = onBack,
            trailingAction = {
                IconButton(onClick = { showCityPicker = true }) {
                    Icon(Icons.Default.LocationOn, contentDescription = "City", tint = palette.gold)
                }
            }
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Button(
                    onClick = onSearchMosques,
                    enabled = !mosqueState.isLoading,
                    modifier = Modifier.weight(1f).height(48.dp).testTag("search_mosques_btn"),
                    colors = ButtonDefaults.buttonColors(containerColor = palette.gold, contentColor = Color(0xFF0A211C)),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    if (mosqueState.isLoading) {
                        CircularProgressIndicator(modifier = Modifier.size(18.dp), strokeWidth = 2.dp)
                    } else {
                        Icon(Icons.Default.Search, contentDescription = null)
                    }
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Find Nearby", fontWeight = FontWeight.Bold)
                }

                OutlinedButton(
                    onClick = {
                        val uri = Uri.parse("geo:${location.latitude},${location.longitude}?q=mosque")
                        val intent = Intent(Intent.ACTION_VIEW, uri)
                        runCatching { context.startActivity(intent) }
                    },
                    modifier = Modifier.weight(1f).height(48.dp),
                    shape = RoundedCornerShape(14.dp)
                ) {
                    Icon(Icons.Default.Directions, contentDescription = null, tint = palette.gold)
                    Spacer(modifier = Modifier.width(6.dp))
                    Text("Open Maps", color = palette.gold)
                }
            }

            if (mosqueState.errorMessage != null) {
                NoorCard {
                    Text(
                        text = mosqueState.errorMessage,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                    Spacer(modifier = Modifier.height(4.dp))
                    Text(
                        text = "Tip: Tap 'Open Maps' above to search nearby mosques in your maps app even with limited connectivity.",
                        style = MaterialTheme.typography.bodySmall,
                        color = palette.textSecondary
                    )
                }
            }

            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                if (!mosqueState.hasSearched) {
                    item {
                        NoorCard {
                            Text(
                                text = when (lang) {
                                    AppLanguage.BENGALI -> "আপনার নির্বাচিত এলাকার (${location.shortName(lang)}) ৬ কিমি ব্যাসার্ধের মধ্যে অবস্থিত মসজিদ খুঁজতে 'Find Nearby' বাটনে চাপ দিন।"
                                    AppLanguage.ENGLISH -> "Tap 'Find Nearby' to query real OpenStreetMap mosque locations within 6 km of ${location.shortName(lang)}."
                                    AppLanguage.ARABIC -> "اضغط للبحث عن المساجد القريبة من ${location.shortName(lang)}."
                                    else -> "Tap 'Find Nearby' to query real OpenStreetMap mosque locations within 6 km of ${location.shortName(lang)}."
                                },
                                style = MaterialTheme.typography.bodyMedium,
                                color = palette.textSecondary
                            )
                        }
                    }
                }

                items(mosqueState.mosques, key = { it.id }) { mosque ->
                    NoorCard(onClick = {
                        val uri = Uri.parse("geo:${mosque.latitude},${mosque.longitude}?q=${Uri.encode(mosque.name)}")
                        runCatching { context.startActivity(Intent(Intent.ACTION_VIEW, uri)) }
                    }) {
                        Row(
                            modifier = Modifier.fillMaxWidth(),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            Icon(Icons.Default.Mosque, contentDescription = null, tint = palette.gold, modifier = Modifier.size(28.dp))
                            Spacer(modifier = Modifier.width(12.dp))
                            Column(modifier = Modifier.weight(1f)) {
                                Text(
                                    text = mosque.name,
                                    style = MaterialTheme.typography.titleSmall,
                                    color = palette.textPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                                Text(
                                    text = String.format(Locale.US, "%.2f km • %s", mosque.distanceKm, mosque.sourceLabel),
                                    style = MaterialTheme.typography.bodySmall,
                                    color = palette.textSecondary
                                )
                            }
                            Icon(Icons.Default.Directions, contentDescription = "Directions", tint = palette.gold)
                        }
                    }
                }
            }
        }
    }
}
