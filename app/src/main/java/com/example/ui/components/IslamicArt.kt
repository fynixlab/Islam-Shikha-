package com.example.ui.components

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Check
import androidx.compose.material.icons.filled.LocationOn
import androidx.compose.material.icons.filled.MyLocation
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.core.i18n.NoorStrings
import com.example.data.model.CityLocation
import com.example.data.verified.LocationCatalog
import com.example.ui.theme.LocalNoorPalette
import kotlin.math.cos
import kotlin.math.sin

@Composable
fun IslamicGeometricPattern(
    modifier: Modifier = Modifier,
    lineColor: Color = LocalNoorPalette.current.gold.copy(alpha = 0.14f)
) {
    Canvas(modifier = modifier) {
        val step = 72.dp.toPx()
        val radius = step * 0.36f
        val cols = (size.width / step).toInt() + 2
        val rows = (size.height / step).toInt() + 2

        for (r in 0..rows) {
            for (c in 0..cols) {
                val cx = c * step + if (r % 2 == 1) step / 2f else 0f
                val cy = r * step * 0.85f
                val path = Path()
                for (i in 0 until 8) {
                    val angle = Math.toRadians(i * 45.0)
                    val px = cx + (radius * cos(angle)).toFloat()
                    val py = cy + (radius * sin(angle)).toFloat()
                    if (i == 0) path.moveTo(px, py) else path.lineTo(px, py)
                }
                path.close()
                drawPath(path = path, color = lineColor, style = Stroke(width = 1.dp.toPx()))
                drawCircle(
                    color = lineColor.copy(alpha = lineColor.alpha * 0.7f),
                    radius = radius * 0.42f,
                    center = Offset(cx, cy),
                    style = Stroke(width = 0.8.dp.toPx())
                )
            }
        }
    }
}

@Composable
fun CrescentAndMosqueArt(
    modifier: Modifier = Modifier,
    goldColor: Color = LocalNoorPalette.current.goldBright,
    silhouetteColor: Color = Color(0xFF0A241E)
) {
    Canvas(modifier = modifier) {
        val w = size.width
        val h = size.height

        // Crescent Moon in upper right/center
        val moonCx = w * 0.50f
        val moonCy = h * 0.34f
        val moonR = minOf(w, h) * 0.22f
        drawCircle(
            brush = Brush.radialGradient(
                colors = listOf(goldColor.copy(alpha = 0.26f), Color.Transparent),
                center = Offset(moonCx, moonCy),
                radius = moonR * 2.2f
            ),
            radius = moonR * 2.2f,
            center = Offset(moonCx, moonCy)
        )
        drawCircle(color = goldColor, radius = moonR, center = Offset(moonCx, moonCy))
        drawCircle(
            color = silhouetteColor,
            radius = moonR * 0.84f,
            center = Offset(moonCx + moonR * 0.36f, moonCy - moonR * 0.14f)
        )

        // Mosque Dome & Minarets silhouette at bottom
        val baseY = h
        val centerX = w * 0.5f
        val domeW = w * 0.36f
        val domeTop = h * 0.56f

        val mosquePath = Path().apply {
            moveTo(0f, baseY)
            lineTo(w * 0.14f, baseY)
            lineTo(w * 0.14f, h * 0.68f)
            lineTo(w * 0.17f, h * 0.52f)
            lineTo(w * 0.20f, h * 0.68f)
            lineTo(w * 0.20f, h * 0.82f)
            lineTo(centerX - domeW / 2f, h * 0.82f)
            cubicTo(
                centerX - domeW / 2f, domeTop + 18f,
                centerX - domeW * 0.15f, domeTop,
                centerX, domeTop - 12f
            )
            cubicTo(
                centerX + domeW * 0.15f, domeTop,
                centerX + domeW / 2f, domeTop + 18f,
                centerX + domeW / 2f, h * 0.82f
            )
            lineTo(w * 0.80f, h * 0.82f)
            lineTo(w * 0.80f, h * 0.68f)
            lineTo(w * 0.83f, h * 0.52f)
            lineTo(w * 0.86f, h * 0.68f)
            lineTo(w * 0.86f, baseY)
            lineTo(w, baseY)
            close()
        }
        drawPath(mosquePath, color = silhouetteColor.copy(alpha = 0.85f))
        drawPath(
            mosquePath,
            color = goldColor.copy(alpha = 0.45f),
            style = Stroke(width = 1.2.dp.toPx())
        )
    }
}

@Composable
fun NoorCard(
    modifier: Modifier = Modifier,
    containerColor: Color = LocalNoorPalette.current.card,
    borderColor: Color = LocalNoorPalette.current.border,
    onClick: (() -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit
) {
    val shape = RoundedCornerShape(20.dp)
    Surface(
        modifier = modifier
            .fillMaxWidth()
            .then(if (onClick != null) Modifier.clip(shape).clickable(onClick = onClick) else Modifier),
        shape = shape,
        color = containerColor,
        border = BorderStroke(1.dp, borderColor),
        tonalElevation = 2.dp
    ) {
        Column(modifier = Modifier.padding(16.dp), content = content)
    }
}

@Composable
fun NoorSubScreenHeader(
    title: String,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    trailingAction: (@Composable () -> Unit)? = null
) {
    val palette = LocalNoorPalette.current
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 12.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        if (onBack != null) {
            IconButton(
                onClick = onBack,
                modifier = Modifier.testTag("header_back_button")
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = "Back",
                    tint = palette.gold
                )
            }
            Spacer(modifier = Modifier.width(4.dp))
        }
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.headlineSmall,
                color = palette.textPrimary,
                fontWeight = FontWeight.Bold,
                maxLines = 1,
                overflow = TextOverflow.Ellipsis
            )
            if (!subtitle.isNullOrBlank()) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodySmall,
                    color = palette.textSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
        }
        if (trailingAction != null) {
            trailingAction()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CityPickerSheet(
    language: AppLanguage,
    selectedCityId: String,
    onSelectCity: (CityLocation) -> Unit,
    onDismiss: () -> Unit,
    onRequestAutoGps: (() -> Unit)? = null
) {
    val palette = LocalNoorPalette.current
    var query by remember { mutableStateOf("") }
    val filtered = remember(query) {
        if (query.isBlank()) LocationCatalog.allCities
        else LocationCatalog.allCities.filter {
            it.nameEn.contains(query, ignoreCase = true) ||
                it.nameBn.contains(query, ignoreCase = true) ||
                it.countryEn.contains(query, ignoreCase = true)
        }
    }

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        containerColor = palette.surface,
        contentColor = palette.textPrimary
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 20.dp)
                .padding(bottom = 24.dp)
        ) {
            Text(
                text = NoorStrings.selectCity.get(language),
                style = MaterialTheme.typography.titleLarge,
                color = palette.goldBright,
                fontWeight = FontWeight.Bold
            )
            if (onRequestAutoGps != null) {
                Spacer(modifier = Modifier.height(10.dp))
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(RoundedCornerShape(14.dp))
                        .background(palette.goldContainer)
                        .border(1.dp, palette.gold.copy(alpha = 0.65f), RoundedCornerShape(14.dp))
                        .clickable {
                            onRequestAutoGps()
                            onDismiss()
                        }
                        .padding(horizontal = 14.dp, vertical = 12.dp),
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Icon(
                        imageVector = Icons.Default.MyLocation,
                        contentDescription = null,
                        tint = palette.goldBright,
                        modifier = Modifier.size(20.dp)
                    )
                    Spacer(modifier = Modifier.width(10.dp))
                    Text(
                        text = when (language) {
                            AppLanguage.BENGALI -> "অটো জিপিএস দিয়ে বর্তমান অবস্থান নিন"
                            AppLanguage.ENGLISH -> "Detect Current Location (Auto GPS)"
                            AppLanguage.ARABIC -> "تحديد الموقع الحالي تلقائياً (GPS)"
                            else -> "Detect Current Location (Auto GPS)"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = palette.goldBright,
                        fontWeight = FontWeight.Bold
                    )
                }
            }
            Spacer(modifier = Modifier.height(12.dp))
            OutlinedTextField(
                value = query,
                onValueChange = { query = it },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text(NoorStrings.selectCity.get(language)) },
                leadingIcon = { Icon(Icons.Default.Search, contentDescription = null) },
                shape = RoundedCornerShape(14.dp),
                colors = OutlinedTextFieldDefaults.colors(
                    focusedBorderColor = palette.gold,
                    unfocusedBorderColor = palette.border,
                    focusedTextColor = palette.textPrimary,
                    unfocusedTextColor = palette.textPrimary
                )
            )
            Spacer(modifier = Modifier.height(12.dp))
            LazyColumn(
                modifier = Modifier
                    .fillMaxWidth()
                    .heightIn(max = 380.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                items(filtered, key = { it.id }) { city ->
                    val isSelected = city.id == selectedCityId
                    Row(
                        modifier = Modifier
                            .fillMaxWidth()
                            .clip(RoundedCornerShape(14.dp))
                            .background(if (isSelected) palette.goldContainer else palette.card)
                            .border(
                                1.dp,
                                if (isSelected) palette.gold else palette.border,
                                RoundedCornerShape(14.dp)
                            )
                            .clickable {
                                onSelectCity(city)
                                onDismiss()
                            }
                            .padding(horizontal = 14.dp, vertical = 12.dp),
                        verticalAlignment = Alignment.CenterVertically
                    ) {
                        Box(
                            modifier = Modifier
                                .size(34.dp)
                                .clip(CircleShape)
                                .background(palette.emeraldAccent.copy(alpha = 0.25f)),
                            contentAlignment = Alignment.Center
                        ) {
                            Icon(
                                imageVector = Icons.Default.LocationOn,
                                contentDescription = null,
                                tint = palette.gold,
                                modifier = Modifier.size(18.dp)
                            )
                        }
                        Spacer(modifier = Modifier.width(12.dp))
                        Column(modifier = Modifier.weight(1f)) {
                            Text(
                                text = city.displayName(language),
                                style = MaterialTheme.typography.titleSmall,
                                color = palette.textPrimary
                            )
                            Text(
                                text = if (city.isBangladesh) "Bangladesh District" else "Global City",
                                style = MaterialTheme.typography.labelSmall,
                                color = palette.textSecondary
                            )
                        }
                        if (isSelected) {
                            Icon(
                                imageVector = Icons.Default.Check,
                                contentDescription = "Selected",
                                tint = palette.gold
                            )
                        }
                    }
                }
            }
        }
    }
}
