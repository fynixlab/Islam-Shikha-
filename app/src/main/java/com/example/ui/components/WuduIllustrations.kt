package com.example.ui.components

import androidx.compose.animation.core.LinearEasing
import androidx.compose.animation.core.RepeatMode
import androidx.compose.animation.core.animateFloat
import androidx.compose.animation.core.infiniteRepeatable
import androidx.compose.animation.core.rememberInfiniteTransition
import androidx.compose.animation.core.tween
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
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
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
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
import com.example.ui.theme.AmiriFontFamily
import com.example.ui.theme.GoldBright
import com.example.ui.theme.GoldPrimary
import com.example.ui.theme.LocalNoorPalette

/**
 * Clean, respectful geometric Islamic Canvas illustrations for each of the 9 Wudu steps.
 */
@Composable
fun WuduStepIllustration(
    stepNumber: Int,
    language: AppLanguage,
    modifier: Modifier = Modifier
) {
    val palette = LocalNoorPalette.current
    val pulseTransition = rememberInfiniteTransition(label = "wudu_water")
    val waterPhase by pulseTransition.animateFloat(
        initialValue = 0f,
        targetValue = 1f,
        animationSpec = infiniteRepeatable(
            animation = tween(durationMillis = 2200, easing = LinearEasing),
            repeatMode = RepeatMode.Restart
        ),
        label = "water_phase"
    )

    val waterColor = Color(0xFF4FC3F7)
    val waterSoft = Color(0xFF81D4FA)
    val goldAccent = if (palette.isDark) GoldBright else Color(0xFF9C7622)
    val silhouetteFill = if (palette.isDark) Color(0xFF1A5244) else Color(0xFFD0E3D7)
    val silhouetteStroke = if (palette.isDark) Color(0xFF9ED4C2) else Color(0xFF144237)
    val highlightZone = goldAccent.copy(alpha = 0.28f)

    val badgeLabel = when (stepNumber) {
        1 -> "بِسْمِ اللَّهِ"
        2, 3, 4 -> "3×"
        5, 6, 9 -> when (language) {
            AppLanguage.BENGALI -> "ফরজ • ৩×"
            AppLanguage.ENGLISH -> "Fard • 3×"
            AppLanguage.ARABIC -> "فرض • ٣×"
            else -> "Fard • 3×"
        }
        7 -> when (language) {
            AppLanguage.BENGALI -> "১/৪ ফরজ • পূর্ণ সুন্নত"
            AppLanguage.ENGLISH -> "1/4 Fard • Full Sunnah"
            AppLanguage.ARABIC -> "ربع الرأس فرض"
            else -> "1/4 Fard • Full Sunnah"
        }
        8 -> when (language) {
            AppLanguage.BENGALI -> "সুন্নত • ১×"
            AppLanguage.ENGLISH -> "Sunnah • 1×"
            AppLanguage.ARABIC -> "سنة • ١×"
            else -> "Sunnah • 1×"
        }
        else -> ""
    }

    Surface(
        modifier = modifier
            .fillMaxWidth()
            .height(210.dp),
        shape = RoundedCornerShape(20.dp),
        color = if (palette.isDark) Color(0xFF0C2620) else Color(0xFFF0F6F2),
        border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.4f))
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Canvas(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(12.dp)
            ) {
                val w = size.width
                val h = size.height
                val cx = w / 2f
                val cy = h / 2f

                // Subtle Islamic arch background frame
                drawRoundRect(
                    brush = Brush.radialGradient(
                        colors = listOf(goldAccent.copy(alpha = 0.12f), Color.Transparent),
                        center = Offset(cx, cy),
                        radius = minOf(w, h) * 0.72f
                    ),
                    cornerRadius = CornerRadius(24f, 24f)
                )

                when (stepNumber) {
                    1 -> drawStep1Bismillah(cx, cy, w, h, waterPhase, goldAccent, waterColor, silhouetteFill, silhouetteStroke)
                    2 -> drawStep2Hands(cx, cy, w, h, waterPhase, goldAccent, waterColor, waterSoft, silhouetteFill, silhouetteStroke)
                    3 -> drawStep3Mouth(cx, cy, w, h, waterPhase, goldAccent, waterColor, silhouetteFill, silhouetteStroke)
                    4 -> drawStep4Nose(cx, cy, w, h, waterPhase, goldAccent, waterColor, silhouetteFill, silhouetteStroke)
                    5 -> drawStep5Face(cx, cy, w, h, waterPhase, goldAccent, waterColor, highlightZone, silhouetteFill, silhouetteStroke)
                    6 -> drawStep6ArmsElbows(cx, cy, w, h, waterPhase, goldAccent, waterColor, highlightZone, silhouetteFill, silhouetteStroke)
                    7 -> drawStep7HeadMasah(cx, cy, w, h, waterPhase, goldAccent, waterColor, highlightZone, silhouetteFill, silhouetteStroke)
                    8 -> drawStep8EarsMasah(cx, cy, w, h, waterPhase, goldAccent, waterColor, highlightZone, silhouetteFill, silhouetteStroke)
                    9 -> drawStep9FeetAnkles(cx, cy, w, h, waterPhase, goldAccent, waterColor, highlightZone, silhouetteFill, silhouetteStroke)
                }
            }

            if (badgeLabel.isNotEmpty()) {
                Surface(
                    modifier = Modifier
                        .align(Alignment.TopEnd)
                        .padding(12.dp),
                    shape = RoundedCornerShape(12.dp),
                    color = palette.goldContainer,
                    border = BorderStroke(1.dp, palette.gold.copy(alpha = 0.55f))
                ) {
                    Text(
                        text = badgeLabel,
                        fontFamily = if (stepNumber == 1) AmiriFontFamily else MaterialTheme.typography.labelMedium.fontFamily,
                        style = MaterialTheme.typography.labelMedium,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(horizontal = 10.dp, vertical = 4.dp)
                    )
                }
            }
        }
    }
}

private fun DrawScope.drawDroplet(center: Offset, r: Float, color: Color) {
    val path = Path().apply {
        moveTo(center.x, center.y - r * 1.35f)
        cubicTo(
            center.x + r * 0.9f, center.y - r * 0.1f,
            center.x + r, center.y + r * 0.85f,
            center.x, center.y + r
        )
        cubicTo(
            center.x - r, center.y + r * 0.85f,
            center.x - r * 0.9f, center.y - r * 0.1f,
            center.x, center.y - r * 1.35f
        )
        close()
    }
    drawPath(path, color = color)
}

private fun DrawScope.drawWaterStream(
    startX: Float,
    startY: Float,
    endY: Float,
    phase: Float,
    waterColor: Color,
    waterSoft: Color
) {
    val dropCount = 3
    for (i in 0 until dropCount) {
        val t = ((phase + i / dropCount.toFloat()) % 1f)
        val y = startY + (endY - startY) * t
        val alpha = if (t < 0.85f) 0.9f else (1f - t) * 5f
        drawDroplet(
            center = Offset(startX + (i - 1) * 18f, y),
            r = 8f,
            color = if (i % 2 == 0) waterColor.copy(alpha = alpha) else waterSoft.copy(alpha = alpha)
        )
    }
}

private fun DrawScope.drawStep1Bismillah(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    fill: Color,
    stroke: Color
) {
    // Traditional ablution basin + crescent + rising water ripple
    val basinRect = Rect(cx - w * 0.22f, cy + h * 0.08f, cx + w * 0.22f, cy + h * 0.36f)
    val basinPath = Path().apply {
        moveTo(basinRect.left, basinRect.top)
        lineTo(basinRect.right, basinRect.top)
        cubicTo(
            basinRect.right - 14f, basinRect.bottom + 14f,
            basinRect.left + 14f, basinRect.bottom + 14f,
            basinRect.left, basinRect.top
        )
        close()
    }
    drawPath(basinPath, color = fill)
    drawPath(basinPath, color = gold, style = Stroke(width = 3f))

    // Expanding heart/niyyah calm rings above basin
    for (i in 0..2) {
        val r = 22f + ((phase + i * 0.33f) % 1f) * 38f
        val alpha = (1f - ((phase + i * 0.33f) % 1f)) * 0.6f
        drawCircle(
            color = gold.copy(alpha = alpha),
            radius = r,
            center = Offset(cx, cy - h * 0.14f),
            style = Stroke(width = 2.2f)
        )
    }
    drawDroplet(Offset(cx, cy - h * 0.14f), r = 13f, color = water)

    // Two gentle cupped hands beside basin
    val leftHand = Path().apply {
        moveTo(cx - w * 0.26f, cy - 6f)
        cubicTo(cx - w * 0.20f, cy + 28f, cx - w * 0.10f, cy + 28f, cx - w * 0.07f, cy + 8f)
    }
    val rightHand = Path().apply {
        moveTo(cx + w * 0.26f, cy - 6f)
        cubicTo(cx + w * 0.20f, cy + 28f, cx + w * 0.10f, cy + 28f, cx + w * 0.07f, cy + 8f)
    }
    drawPath(leftHand, color = stroke, style = Stroke(width = 5f, cap = StrokeCap.Round))
    drawPath(rightHand, color = stroke, style = Stroke(width = 5f, cap = StrokeCap.Round))
}

private fun DrawScope.drawStep2Hands(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    waterSoft: Color,
    fill: Color,
    stroke: Color
) {
    // Flowing water from top faucet arc
    drawLine(
        color = stroke,
        start = Offset(cx - 32f, h * 0.10f),
        end = Offset(cx + 12f, h * 0.10f),
        strokeWidth = 6f,
        cap = StrokeCap.Round
    )
    drawWaterStream(cx, h * 0.14f, cy + 8f, phase, water, waterSoft)

    // Left and right hands meeting at wrists
    val handL = RoundRectLike(cx - 72f, cy - 4f, 58f, 68f, 24f)
    val handR = RoundRectLike(cx + 14f, cy - 4f, 58f, 68f, 24f)
    drawRoundRect(color = fill, topLeft = handL.topLeft, size = handL.size, cornerRadius = CornerRadius(24f, 24f))
    drawRoundRect(color = stroke, topLeft = handL.topLeft, size = handL.size, cornerRadius = CornerRadius(24f, 24f), style = Stroke(3f))
    drawRoundRect(color = fill, topLeft = handR.topLeft, size = handR.size, cornerRadius = CornerRadius(24f, 24f))
    drawRoundRect(color = stroke, topLeft = handR.topLeft, size = handR.size, cornerRadius = CornerRadius(24f, 24f), style = Stroke(3f))

    // Wrist dashed line indicator
    drawLine(
        color = gold,
        start = Offset(cx - 88f, cy + 62f),
        end = Offset(cx + 88f, cy + 62f),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
    )
}

private fun DrawScope.drawStep3Mouth(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    fill: Color,
    stroke: Color
) {
    // Side head silhouette
    drawCircle(color = fill, radius = h * 0.30f, center = Offset(cx - 28f, cy - 10f))
    drawCircle(color = stroke, radius = h * 0.30f, center = Offset(cx - 28f, cy - 10f), style = Stroke(3f))

    // Highlighted mouth zone
    drawArc(
        color = water,
        startAngle = -20f,
        sweepAngle = 55f,
        useCenter = false,
        topLeft = Offset(cx - 6f, cy - 14f),
        size = Size(38f, 34f),
        style = Stroke(width = 5f, cap = StrokeCap.Round)
    )

    // Cupped right hand bringing water to mouth
    val cupPath = Path().apply {
        moveTo(cx + 22f, cy + 22f)
        cubicTo(cx + 50f, cy + 44f, cx + 82f, cy + 28f, cx + 96f, cy + 8f)
    }
    drawPath(cupPath, color = stroke, style = Stroke(width = 5f, cap = StrokeCap.Round))
    val offset = phase * 18f
    drawDroplet(Offset(cx + 38f - offset * 0.5f, cy + 6f - offset * 0.3f), 8f, water)
    drawCircle(color = gold.copy(alpha = 0.6f), radius = 14f, center = Offset(cx + 12f, cy + 2f), style = Stroke(2f))
}

private fun DrawScope.drawStep4Nose(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    fill: Color,
    stroke: Color
) {
    // Profile head & nose outline
    val profile = Path().apply {
        moveTo(cx - 56f, cy - 52f)
        cubicTo(cx + 4f, cy - 64f, cx + 14f, cy - 26f, cx + 12f, cy - 16f)
        lineTo(cx + 30f, cy + 2f)
        lineTo(cx + 12f, cy + 10f)
        lineTo(cx + 12f, cy + 38f)
        cubicTo(cx - 10f, cy + 54f, cx - 56f, cy + 44f, cx - 68f, cy + 12f)
        close()
    }
    drawPath(profile, color = fill)
    drawPath(profile, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Highlight nostrils / nose tip
    drawCircle(color = gold.copy(alpha = 0.45f), radius = 16f, center = Offset(cx + 18f, cy + 2f))
    drawDroplet(Offset(cx + 46f - phase * 18f, cy + 18f - phase * 12f), 8f, water)

    // Gently flowing water arc from cupped hand
    val cup = Path().apply {
        moveTo(cx + 32f, cy + 32f)
        cubicTo(cx + 58f, cy + 46f, cx + 82f, cy + 36f, cx + 92f, cy + 18f)
    }
    drawPath(cup, color = stroke, style = Stroke(5f, cap = StrokeCap.Round))
}

private fun DrawScope.drawStep5Face(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    highlightZone: Color,
    fill: Color,
    stroke: Color
) {
    // Oval face with clear Fard boundary from hairline to chin, ear-to-ear
    val faceW = h * 0.56f
    val faceH = h * 0.72f
    val topLeft = Offset(cx - faceW / 2f, cy - faceH / 2f)

    // Ears
    drawOval(color = fill, topLeft = Offset(topLeft.x - 10f, cy - 18f), size = Size(16f, 36f))
    drawOval(color = stroke, topLeft = Offset(topLeft.x - 10f, cy - 18f), size = Size(16f, 36f), style = Stroke(2.5f))
    drawOval(color = fill, topLeft = Offset(topLeft.x + faceW - 6f, cy - 18f), size = Size(16f, 36f))
    drawOval(color = stroke, topLeft = Offset(topLeft.x + faceW - 6f, cy - 18f), size = Size(16f, 36f), style = Stroke(2.5f))

    // Face
    drawOval(color = fill, topLeft = topLeft, size = Size(faceW, faceH))
    drawOval(color = highlightZone, topLeft = topLeft, size = Size(faceW, faceH))
    drawOval(color = gold, topLeft = topLeft, size = Size(faceW, faceH), style = Stroke(3.5f))

    // Hairline to chin vertical guide & ear-to-ear horizontal guide
    drawLine(
        color = water.copy(alpha = 0.75f),
        start = Offset(cx, topLeft.y + 8f),
        end = Offset(cx, topLeft.y + faceH - 8f),
        strokeWidth = 2.5f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )
    drawLine(
        color = water.copy(alpha = 0.75f),
        start = Offset(topLeft.x + 8f, cy),
        end = Offset(topLeft.x + faceW - 8f, cy),
        strokeWidth = 2.5f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )
    drawDroplet(Offset(cx - 26f, topLeft.y + 18f + phase * (faceH - 36f)), 7f, water)
    drawDroplet(Offset(cx + 26f, topLeft.y + 18f + phase * (faceH - 36f)), 7f, water)
}

private fun DrawScope.drawStep6ArmsElbows(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    highlightZone: Color,
    fill: Color,
    stroke: Color
) {
    // Forearm + Elbow L-shape
    val armPath = Path().apply {
        moveTo(cx - 90f, cy - 18f)
        lineTo(cx + 30f, cy - 18f)
        lineTo(cx + 58f, cy + 44f)
        lineTo(cx + 22f, cy + 56f)
        lineTo(cx + 2f, cy + 16f)
        lineTo(cx - 90f, cy + 16f)
        close()
    }
    drawPath(armPath, color = fill)
    drawPath(armPath, color = highlightZone)
    drawPath(armPath, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Elbow boundary circle + marker past elbow
    drawCircle(color = gold, radius = 20f, center = Offset(cx + 24f, cy + 6f), style = Stroke(3f))
    drawLine(
        color = gold,
        start = Offset(cx + 12f, cy + 40f),
        end = Offset(cx + 68f, cy + 20f),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(8f, 6f))
    )

    // Animated droplets flowing across arm to elbow
    drawDroplet(Offset(cx - 72f + phase * 100f, cy - 34f), 8f, water)
    drawDroplet(Offset(cx - 32f + phase * 70f, cy - 34f), 7f, water.copy(alpha = 0.75f))
}

private fun DrawScope.drawStep7HeadMasah(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    highlightZone: Color,
    fill: Color,
    stroke: Color
) {
    // Head dome
    val headR = h * 0.34f
    val headCenter = Offset(cx, cy + 10f)
    drawCircle(color = fill, radius = headR, center = headCenter)
    drawCircle(color = stroke, radius = headR, center = headCenter, style = Stroke(3f))

    // Highlight 1/4 Fard top crown arc in gold
    drawArc(
        color = gold.copy(alpha = 0.45f),
        startAngle = 215f,
        sweepAngle = 110f,
        useCenter = true,
        topLeft = Offset(headCenter.x - headR, headCenter.y - headR),
        size = Size(headR * 2f, headR * 2f)
    )
    // Full head Sunnah sweep arc above head
    drawArc(
        color = water,
        startAngle = 200f,
        sweepAngle = 140f,
        useCenter = false,
        topLeft = Offset(headCenter.x - headR - 14f, headCenter.y - headR - 14f),
        size = Size((headR + 14f) * 2f, (headR + 14f) * 2f),
        style = Stroke(width = 4f, cap = StrokeCap.Round, pathEffect = PathEffect.dashPathEffect(floatArrayOf(12f, 8f)))
    )

    // Moving hand indicator gliding front to back
    val angleRad = Math.toRadians(210.0 + phase * 120.0)
    val handX = headCenter.x + ((headR + 14f) * kotlin.math.cos(angleRad)).toFloat()
    val handY = headCenter.y + ((headR + 14f) * kotlin.math.sin(angleRad)).toFloat()
    drawCircle(color = gold, radius = 9f, center = Offset(handX, handY))
}

private fun DrawScope.drawStep8EarsMasah(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    highlightZone: Color,
    fill: Color,
    stroke: Color
) {
    // Stylized ear shape
    val earPath = Path().apply {
        moveTo(cx - 22f, cy - 42f)
        cubicTo(cx + 34f, cy - 62f, cx + 48f, cy - 6f, cx + 22f, cy + 28f)
        cubicTo(cx + 12f, cy + 56f, cx - 22f, cy + 54f, cx - 20f, cy + 22f)
    }
    drawPath(earPath, color = fill)
    drawPath(earPath, color = highlightZone)
    drawPath(earPath, color = stroke, style = Stroke(3.5f, cap = StrokeCap.Round))

    // Inner fold curve (index finger)
    drawArc(
        color = water,
        startAngle = -60f,
        sweepAngle = 180f,
        useCenter = false,
        topLeft = Offset(cx - 10f, cy - 24f),
        size = Size(34f, 46f),
        style = Stroke(width = 4f, cap = StrokeCap.Round)
    )
    // Outer behind-ear thumb trace
    drawCircle(
        color = gold.copy(alpha = 0.65f),
        radius = 8f + phase * 4f,
        center = Offset(cx - 26f, cy)
    )
}

private fun DrawScope.drawStep9FeetAnkles(
    cx: Float,
    cy: Float,
    w: Float,
    h: Float,
    phase: Float,
    gold: Color,
    water: Color,
    highlightZone: Color,
    fill: Color,
    stroke: Color
) {
    // Foot + Ankle profile
    val footPath = Path().apply {
        moveTo(cx - 24f, cy - 58f)
        lineTo(cx + 16f, cy - 58f)
        lineTo(cx + 16f, cy + 6f)
        cubicTo(cx + 22f, cy + 22f, cx + 54f, cy + 26f, cx + 78f, cy + 36f)
        cubicTo(cx + 90f, cy + 44f, cx + 82f, cy + 58f, cx + 62f, cy + 58f)
        lineTo(cx - 32f, cy + 58f)
        cubicTo(cx - 42f, cy + 58f, cx - 42f, cy + 36f, cx - 24f, cy + 22f)
        close()
    }
    drawPath(footPath, color = fill)
    drawPath(footPath, color = highlightZone)
    drawPath(footPath, color = stroke, style = Stroke(3f, join = StrokeJoin.Round))

    // Ankle bone highlight + above-ankle boundary line
    drawCircle(color = gold, radius = 9f, center = Offset(cx - 2f, cy + 12f), style = Stroke(2.5f))
    drawLine(
        color = gold,
        start = Offset(cx - 38f, cy - 16f),
        end = Offset(cx + 32f, cy - 16f),
        strokeWidth = 3f,
        pathEffect = PathEffect.dashPathEffect(floatArrayOf(10f, 8f))
    )

    // Water drops over heel & toes
    drawDroplet(Offset(cx - 34f, cy - 36f + phase * 76f), 7f, water)
    drawDroplet(Offset(cx + 58f, cy - 8f + phase * 42f), 7f, water)
}

private data class RoundRectLike(
    val left: Float,
    val top: Float,
    val width: Float,
    val height: Float,
    val radius: Float
) {
    val topLeft: Offset get() = Offset(left, top)
    val size: Size get() = Size(width, height)
}
