package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.PathEffect
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.data.verified.PrayerPoseType
import com.example.ui.theme.GoldBright
import com.example.ui.theme.LocalNoorPalette

/**
 * Modest geometric prayer pose illustrations with zero facial details (no eyes, nose, or mouth)
 * and respectful Islamic attire on a prayer mat.
 */
@Composable
fun PrayerPoseIllustration(
    pose: PrayerPoseType,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val palette = LocalNoorPalette.current
    val goldAccent = if (palette.isDark) GoldBright else Color(0xFF9C7622)
    val garmentFill = if (palette.isDark) Color(0xFF1B5A4A) else Color(0xFFCDE2D6)
    val garmentStroke = if (palette.isDark) Color(0xFFAAD8C8) else Color(0xFF144237)
    val matColor = if (palette.isDark) Color(0xFF143C32) else Color(0xFF1B4D3E)

    val poseLabel = when (pose) {
        PrayerPoseType.STANDING -> when (language) {
            AppLanguage.BENGALI -> "কিয়াম (দাঁড়ানো)"
            AppLanguage.ENGLISH -> "Qiyam (Standing)"
            AppLanguage.ARABIC -> "القيام"
            else -> "Qiyam (Standing)"
        }
        PrayerPoseType.TAKBIR -> when (language) {
            AppLanguage.BENGALI -> "তাকবিরে তাহরিমা"
            AppLanguage.ENGLISH -> "Takbir"
            AppLanguage.ARABIC -> "تكبيرة الإحرام"
            else -> "Takbir"
        }
        PrayerPoseType.HANDS_FOLDED -> when (language) {
            AppLanguage.BENGALI -> "হাত বাঁধা"
            AppLanguage.ENGLISH -> "Hands Folded"
            AppLanguage.ARABIC -> "وضع اليدين"
            else -> "Hands Folded"
        }
        PrayerPoseType.RUKU -> when (language) {
            AppLanguage.BENGALI -> "রুকু"
            AppLanguage.ENGLISH -> "Ruku (Bowing)"
            AppLanguage.ARABIC -> "الركوع"
            else -> "Ruku (Bowing)"
        }
        PrayerPoseType.QAWMAH -> when (language) {
            AppLanguage.BENGALI -> "রুকু থেকে ওঠা (কওমা)"
            AppLanguage.ENGLISH -> "Qawmah (Rising)"
            AppLanguage.ARABIC -> "الاعتدال من الركوع"
            else -> "Qawmah (Rising)"
        }
        PrayerPoseType.SUJUD -> when (language) {
            AppLanguage.BENGALI -> "সিজদা"
            AppLanguage.ENGLISH -> "Sujud (Prostration)"
            AppLanguage.ARABIC -> "السجود"
            else -> "Sujud (Prostration)"
        }
        PrayerPoseType.JALSA -> when (language) {
            AppLanguage.BENGALI -> "দুই সিজদার মাঝে বসা"
            AppLanguage.ENGLISH -> "Sitting Between Sujuds"
            AppLanguage.ARABIC -> "الجلوس بين السجدتين"
            else -> "Sitting Between Sujuds"
        }
        PrayerPoseType.TASHAHHUD -> when (language) {
            AppLanguage.BENGALI -> "আত্তাহিয়্যাতু বসা"
            AppLanguage.ENGLISH -> "Tashahhud Sitting"
            AppLanguage.ARABIC -> "الجلوس للتشهد"
            else -> "Tashahhud Sitting"
        }
        PrayerPoseType.SALAM -> when (language) {
            AppLanguage.BENGALI -> "সালাম ফেরানো"
            AppLanguage.ENGLISH -> "Salam (Ending)"
            AppLanguage.ARABIC -> "التسليم"
            else -> "Salam (Ending)"
        }
        PrayerPoseType.EID_EXTRA_TAKBIR -> when (language) {
            AppLanguage.BENGALI -> "ঈদের অতিরিক্ত তাকবির"
            AppLanguage.ENGLISH -> "Eid Extra Takbirs"
            AppLanguage.ARABIC -> "تكبيرات العيد الزوائد"
            else -> "Eid Extra Takbirs"
        }
        PrayerPoseType.JANAZAH_STANDING -> when (language) {
            AppLanguage.BENGALI -> "দাঁড়িয়ে জানাজা (রুকু-সিজদা নেই)"
            AppLanguage.ENGLISH -> "Janazah Standing (No Ruku/Sujud)"
            AppLanguage.ARABIC -> "صلاة الجنازة (قيام بلا ركوع)"
            else -> "Janazah Standing (No Ruku/Sujud)"
        }
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp),
        shape = RoundedCornerShape(20.dp),
        color = if (palette.isDark) Color(0xFF0B231D) else Color(0xFFF2F7F3),
        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.4f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(14.dp)
            ) {
                val w = size.width
                val h = size.height
                val cx = w / 2f

                // Soft radial halo
                drawRoundRect(
                    brush = Brush.radialGradient(
                        colors = listOf(goldAccent.copy(alpha = 0.14f), Color.Transparent),
                        center = Offset(cx, h * 0.45f),
                        radius = minOf(w, h) * 0.72f
                    ),
                    cornerRadius = CornerRadius(24f, 24f)
                )

                // Prayer mat (Sajjadah) along bottom
                val matY = h * 0.86f
                drawRoundRect(
                    color = matColor,
                    topLeft = Offset(cx - w * 0.34f, matY),
                    size = Size(w * 0.68f, 16f),
                    cornerRadius = CornerRadius(8f, 8f)
                )
                drawLine(
                    color = goldAccent.copy(alpha = 0.7f),
                    start = Offset(cx - w * 0.32f, matY + 8f),
                    end = Offset(cx + w * 0.32f, matY + 8f),
                    strokeWidth = 2f
                )

                when (pose) {
                    PrayerPoseType.STANDING -> drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = false, handsFolded = false)
                    PrayerPoseType.TAKBIR -> drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = true, handsFolded = false)
                    PrayerPoseType.HANDS_FOLDED -> drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = false, handsFolded = true)
                    PrayerPoseType.QAWMAH -> drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = false, handsFolded = false, uprightGuide = true)
                    PrayerPoseType.RUKU -> drawRukuPose(cx, h, matY, goldAccent, garmentFill, garmentStroke)
                    PrayerPoseType.SUJUD -> drawSujudPose(cx, h, matY, goldAccent, garmentFill, garmentStroke)
                    PrayerPoseType.JALSA -> drawSittingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, raiseFinger = false, salamTurns = false)
                    PrayerPoseType.TASHAHHUD -> drawSittingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, raiseFinger = true, salamTurns = false)
                    PrayerPoseType.SALAM -> drawSittingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, raiseFinger = false, salamTurns = true)
                    PrayerPoseType.EID_EXTRA_TAKBIR -> {
                        drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = true, handsFolded = false)
                        // Extra Takbir wave arcs above raised hands
                        drawArc(
                            color = goldAccent,
                            startAngle = 210f,
                            sweepAngle = 120f,
                            useCenter = false,
                            topLeft = Offset(cx - 58f, h * 0.08f),
                            size = Size(116f, 52f),
                            style = Stroke(width = 3f, pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f)))
                        )
                    }
                    PrayerPoseType.JANAZAH_STANDING -> {
                        drawStandingPose(cx, h, matY, goldAccent, garmentFill, garmentStroke, handsRaised = false, handsFolded = true)
                        // 4 Takbir standing pillars on the side (no Ruku / no Sujud)
                        for (i in 0 until 4) {
                            drawCircle(
                                color = goldAccent.copy(alpha = 0.85f),
                                radius = 7f,
                                center = Offset(cx + 84f, h * 0.25f + i * 26f)
                            )
                        }
                    }
                }
            }

            Surface(
                modifier = Modifier
                    .align(Alignment.TopEnd)
                    .padding(12.dp),
                shape = RoundedCornerShape(12.dp),
                color = palette.goldContainer,
                border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
            ) {
                Text(
                    text = poseLabel,
                    style = MaterialTheme.typography.labelMedium,
                    color = palette.goldBright,
                    fontWeight = FontWeight.Bold,
                    modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                )
            }
        }
    }
}

private fun DrawScope.drawFeaturelessHeadWithKufi(
    center: Offset,
    radius: Float,
    gold: Color,
    fill: Color,
    stroke: Color
) {
    // Plain rounded featureless head (strictly NO eyes, nose, or mouth)
    drawCircle(color = fill, radius = radius, center = center)
    drawCircle(color = stroke, radius = radius, center = center, style = Stroke(3f))
    // Modest Islamic kufi / cap on crown
    drawArc(
        color = gold,
        startAngle = 190f,
        sweepAngle = 160f,
        useCenter = true,
        topLeft = Offset(center.x - radius * 0.92f, center.y - radius * 1.04f),
        size = Size(radius * 1.84f, radius * 1.1f)
    )
}

private fun DrawScope.drawStandingPose(
    cx: Float,
    h: Float,
    matY: Float,
    gold: Color,
    fill: Color,
    stroke: Color,
    handsRaised: Boolean,
    handsFolded: Boolean,
    uprightGuide: Boolean = false
) {
    val headCenter = Offset(cx, h * 0.22f)
    drawFeaturelessHeadWithKufi(headCenter, 19f, gold, fill, stroke)

    // Long modest thobe/jubbah silhouette
    val robe = Path().apply {
        moveTo(cx - 24f, h * 0.34f)
        lineTo(cx + 24f, h * 0.34f)
        lineTo(cx + 30f, matY - 6f)
        lineTo(cx - 30f, matY - 6f)
        close()
    }
    drawPath(robe, color = fill)
    drawPath(robe, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    when {
        handsRaised -> {
            // Arms raised to ear/shoulder level for Takbir
            drawLine(stroke, Offset(cx - 24f, h * 0.38f), Offset(cx - 46f, h * 0.23f), strokeWidth = 7f, cap = StrokeCap.Round)
            drawLine(stroke, Offset(cx + 24f, h * 0.38f), Offset(cx + 46f, h * 0.23f), strokeWidth = 7f, cap = StrokeCap.Round)
            drawCircle(gold, 6f, Offset(cx - 46f, h * 0.21f))
            drawCircle(gold, 6f, Offset(cx + 46f, h * 0.21f))
        }
        handsFolded -> {
            // Arms folded modestly across torso
            drawLine(stroke, Offset(cx - 24f, h * 0.38f), Offset(cx - 28f, h * 0.50f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(stroke, Offset(cx + 24f, h * 0.38f), Offset(cx + 28f, h * 0.50f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(gold, Offset(cx - 26f, h * 0.50f), Offset(cx + 26f, h * 0.50f), strokeWidth = 7f, cap = StrokeCap.Round)
        }
        else -> {
            // Arms resting straight by sides
            drawLine(stroke, Offset(cx - 24f, h * 0.38f), Offset(cx - 32f, h * 0.58f), strokeWidth = 6f, cap = StrokeCap.Round)
            drawLine(stroke, Offset(cx + 24f, h * 0.38f), Offset(cx + 32f, h * 0.58f), strokeWidth = 6f, cap = StrokeCap.Round)
        }
    }

    if (uprightGuide) {
        drawLine(
            color = gold.copy(alpha = 0.7f),
            start = Offset(cx + 52f, matY - 12f),
            end = Offset(cx + 52f, h * 0.22f),
            strokeWidth = 3f,
            pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
        )
    }
}

private fun DrawScope.drawRukuPose(
    cx: Float,
    h: Float,
    matY: Float,
    gold: Color,
    fill: Color,
    stroke: Color
) {
    // Profile bending 90 degrees with flat back
    val legX = cx - 32f
    val hipY = h * 0.44f
    val headPos = Offset(cx + 56f, hipY)

    // Lower robe/legs upright
    val lower = Path().apply {
        moveTo(legX - 18f, hipY)
        lineTo(legX + 16f, hipY)
        lineTo(legX + 14f, matY - 6f)
        lineTo(legX - 16f, matY - 6f)
        close()
    }
    drawPath(lower, color = fill)
    drawPath(lower, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Flat torso horizontal
    val torso = Path().apply {
        moveTo(legX - 10f, hipY - 14f)
        lineTo(cx + 38f, hipY - 12f)
        lineTo(cx + 38f, hipY + 14f)
        lineTo(legX - 10f, hipY + 14f)
        close()
    }
    drawPath(torso, color = fill)
    drawPath(torso, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Arms gripping knees
    drawLine(stroke, Offset(cx + 22f, hipY + 12f), Offset(legX + 10f, h * 0.62f), strokeWidth = 6f, cap = StrokeCap.Round)
    drawCircle(gold, 5f, Offset(legX + 10f, h * 0.62f))

    // Flat-back level guide
    drawLine(
        color = gold,
        start = Offset(legX - 14f, hipY - 22f),
        end = Offset(cx + 42f, hipY - 22f),
        strokeWidth = 2.5f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )

    drawFeaturelessHeadWithKufi(headPos, 17f, gold, fill, stroke)
}

private fun DrawScope.drawSujudPose(
    cx: Float,
    h: Float,
    matY: Float,
    gold: Color,
    fill: Color,
    stroke: Color
) {
    // Side profile in prostration (forehead, hands, knees, toes on mat)
    val body = Path().apply {
        moveTo(cx - 72f, matY - 8f)
        lineTo(cx - 32f, matY - 8f)
        lineTo(cx - 24f, h * 0.56f)
        cubicTo(cx - 6f, h * 0.44f, cx + 22f, h * 0.56f, cx + 44f, matY - 16f)
        lineTo(cx + 26f, matY - 6f)
        lineTo(cx - 72f, matY - 6f)
        close()
    }
    drawPath(body, color = fill)
    drawPath(body, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Head bowed to mat
    drawFeaturelessHeadWithKufi(Offset(cx + 52f, matY - 20f), 16f, gold, fill, stroke)
    // Forearm & palm placed beside head
    drawLine(gold, Offset(cx + 12f, matY - 8f), Offset(cx + 46f, matY - 8f), strokeWidth = 6f, cap = StrokeCap.Round)
}

private fun DrawScope.drawSittingPose(
    cx: Float,
    h: Float,
    matY: Float,
    gold: Color,
    fill: Color,
    stroke: Color,
    raiseFinger: Boolean,
    salamTurns: Boolean
) {
    val headCenter = Offset(cx - 10f, h * 0.30f)
    drawFeaturelessHeadWithKufi(headCenter, 18f, gold, fill, stroke)

    // Seated torso + folded knees profile
    val body = Path().apply {
        moveTo(cx - 30f, h * 0.42f)
        lineTo(cx + 10f, h * 0.42f)
        lineTo(cx + 18f, matY - 26f)
        lineTo(cx + 54f, matY - 22f)
        lineTo(cx + 54f, matY - 6f)
        lineTo(cx - 42f, matY - 6f)
        close()
    }
    drawPath(body, color = fill)
    drawPath(body, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Hands resting on thighs/knees
    drawLine(stroke, Offset(cx + 4f, h * 0.50f), Offset(cx + 42f, matY - 26f), strokeWidth = 6f, cap = StrokeCap.Round)

    if (raiseFinger) {
        // Subtle index finger raised for Shahadah in Tashahhud
        drawLine(gold, Offset(cx + 42f, matY - 26f), Offset(cx + 56f, matY - 38f), strokeWidth = 4f, cap = StrokeCap.Round)
        drawCircle(gold, 5f, Offset(cx + 56f, matY - 38f))
    }

    if (salamTurns) {
        // Right & Left Salam turn arrows around head
        drawArc(
            color = gold,
            startAngle = 150f,
            sweepAngle = 70f,
            useCenter = false,
            topLeft = Offset(headCenter.x - 42f, headCenter.y - 22f),
            size = Size(84f, 44f),
            style = Stroke(width = 3.5f, cap = StrokeCap.Round)
        )
        drawArc(
            color = gold,
            startAngle = -40f,
            sweepAngle = 70f,
            useCenter = false,
            topLeft = Offset(headCenter.x - 42f, headCenter.y - 22f),
            size = Size(84f, 44f),
            style = Stroke(width = 3.5f, cap = StrokeCap.Round)
        )
    }
}
