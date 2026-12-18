package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Shapes
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import com.example.core.i18n.AppLanguage
import com.example.data.model.ThemeMode

@Immutable
data class NoorPalette(
    val isDark: Boolean,
    val background: Color,
    val surface: Color,
    val card: Color,
    val elevatedCard: Color,
    val heroTop: Color,
    val heroBottom: Color,
    val gold: Color,
    val goldBright: Color,
    val goldContainer: Color,
    val emeraldAccent: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val border: Color,
    val parchmentBg: Color,
    val parchmentText: Color,
    val navBarBg: Color
)

val DarkNoorPalette = NoorPalette(
    isDark = true,
    background = NightEmerald,
    surface = DeepEmerald,
    card = EmeraldSurface,
    elevatedCard = EmeraldCard,
    heroTop = Color(0xFF144237),
    heroBottom = Color(0xFF081A15),
    gold = GoldPrimary,
    goldBright = GoldBright,
    goldContainer = Color(0xFF2E3A26),
    emeraldAccent = Color(0xFF287A61),
    textPrimary = TextCream,
    textSecondary = TextSoftMint,
    border = EmeraldBorder,
    parchmentBg = CreamBackground,
    parchmentText = TextDarkEmerald,
    navBarBg = Color(0xFF0A211C)
)

val LightNoorPalette = NoorPalette(
    isDark = false,
    background = CreamBackground,
    surface = CreamCard,
    card = Color.White,
    elevatedCard = SoftGreenCard,
    heroTop = DeepEmerald,
    heroBottom = Color(0xFF18493D),
    gold = Color(0xFFB58E3D),
    goldBright = GoldPrimary,
    goldContainer = Color(0xFFF6EBD0),
    emeraldAccent = DeepEmerald,
    textPrimary = TextDarkEmerald,
    textSecondary = TextMutedEmerald,
    border = Color(0xFFD2DDD5),
    parchmentBg = CreamCard,
    parchmentText = TextDarkEmerald,
    navBarBg = Color(0xFF102F28)
)

val MadinahGreenNoorPalette = NoorPalette(
    isDark = true,
    background = Color(0xFF071910),
    surface = Color(0xFF0D2A1C),
    card = Color(0xFF123825),
    elevatedCard = Color(0xFF174730),
    heroTop = Color(0xFF195236),
    heroBottom = Color(0xFF06160E),
    gold = Color(0xFFD8B663),
    goldBright = Color(0xFFEDD188),
    goldContainer = Color(0xFF283C23),
    emeraldAccent = Color(0xFF268254),
    textPrimary = Color(0xFFF4F3EA),
    textSecondary = Color(0xFFB5D6C1),
    border = Color(0xFF236645),
    parchmentBg = CreamBackground,
    parchmentText = TextDarkEmerald,
    navBarBg = Color(0xFF091F14)
)

val MakkahRoyalNoorPalette = NoorPalette(
    isDark = true,
    background = Color(0xFF0D0C0A),
    surface = Color(0xFF171511),
    card = Color(0xFF201C16),
    elevatedCard = Color(0xFF2A241B),
    heroTop = Color(0xFF2F281C),
    heroBottom = Color(0xFF0B0A08),
    gold = Color(0xFFE4BE67),
    goldBright = Color(0xFFF6D98E),
    goldContainer = Color(0xFF3A301D),
    emeraldAccent = Color(0xFFB8923E),
    textPrimary = Color(0xFFFAF5E8),
    textSecondary = Color(0xFFD2C5AA),
    border = Color(0xFF4B3F28),
    parchmentBg = CreamBackground,
    parchmentText = TextDarkEmerald,
    navBarBg = Color(0xFF12100C)
)

val AndalusSapphireNoorPalette = NoorPalette(
    isDark = true,
    background = Color(0xFF081122),
    surface = Color(0xFF0F1D36),
    card = Color(0xFF152748),
    elevatedCard = Color(0xFF1B335E),
    heroTop = Color(0xFF1E3A6B),
    heroBottom = Color(0xFF070F1E),
    gold = Color(0xFFDFBD69),
    goldBright = Color(0xFFF1D78E),
    goldContainer = Color(0xFF2B3548),
    emeraldAccent = Color(0xFF3969B0),
    textPrimary = Color(0xFFF2F5FB),
    textSecondary = Color(0xFFB7C8E4),
    border = Color(0xFF2B4B80),
    parchmentBg = CreamBackground,
    parchmentText = TextDarkEmerald,
    navBarBg = Color(0xFF0B152A)
)

val LocalNoorPalette = staticCompositionLocalOf { MakkahRoyalNoorPalette }

private val DarkColorScheme = darkColorScheme(
    primary = GoldPrimary,
    onPrimary = NightEmerald,
    primaryContainer = EmeraldCard,
    onPrimaryContainer = GoldBright,
    secondary = SoftGreen,
    onSecondary = DeepEmerald,
    secondaryContainer = EmeraldSurface,
    onSecondaryContainer = TextCream,
    tertiary = GoldBright,
    onTertiary = NightEmerald,
    background = NightEmerald,
    onBackground = TextCream,
    surface = DeepEmerald,
    onSurface = TextCream,
    surfaceVariant = EmeraldSurface,
    onSurfaceVariant = TextSoftMint,
    outline = EmeraldBorder,
    error = StatusError,
    onError = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = DeepEmerald,
    onPrimary = Color.White,
    primaryContainer = SoftGreen,
    onPrimaryContainer = TextDarkEmerald,
    secondary = GoldDeep,
    onSecondary = Color.White,
    secondaryContainer = Color(0xFFF5EBD2),
    onSecondaryContainer = TextDarkEmerald,
    tertiary = EmeraldCard,
    onTertiary = Color.White,
    background = CreamBackground,
    onBackground = TextDarkEmerald,
    surface = CreamCard,
    onSurface = TextDarkEmerald,
    surfaceVariant = SoftGreenCard,
    onSurfaceVariant = TextMutedEmerald,
    outline = Color(0xFFC5D4C9),
    error = StatusError,
    onError = Color.White
)

private fun darkSchemeFromPalette(p: NoorPalette) = darkColorScheme(
    primary = p.gold,
    onPrimary = p.background,
    primaryContainer = p.elevatedCard,
    onPrimaryContainer = p.goldBright,
    secondary = p.textSecondary,
    onSecondary = p.surface,
    secondaryContainer = p.card,
    onSecondaryContainer = p.textPrimary,
    tertiary = p.goldBright,
    onTertiary = p.background,
    background = p.background,
    onBackground = p.textPrimary,
    surface = p.surface,
    onSurface = p.textPrimary,
    surfaceVariant = p.card,
    onSurfaceVariant = p.textSecondary,
    outline = p.border,
    error = StatusError,
    onError = Color.White
)

val NoorShapes = Shapes(
    small = RoundedCornerShape(10.dp),
    medium = RoundedCornerShape(16.dp),
    large = RoundedCornerShape(24.dp),
    extraLarge = RoundedCornerShape(28.dp)
)

@Composable
fun NoorRamadanTheme(
    themeMode: ThemeMode = ThemeMode.MAKKAH_ROYAL,
    language: AppLanguage = AppLanguage.BENGALI,
    content: @Composable () -> Unit
) {
    val systemDark = isSystemInDarkTheme()
    val palette = when (themeMode) {
        ThemeMode.DARK -> DarkNoorPalette
        ThemeMode.LIGHT -> LightNoorPalette
        ThemeMode.SYSTEM -> if (systemDark) DarkNoorPalette else LightNoorPalette
        ThemeMode.MADINAH_GREEN -> MadinahGreenNoorPalette
        ThemeMode.MAKKAH_ROYAL -> MakkahRoyalNoorPalette
        ThemeMode.ANDALUS_SAPPHIRE -> AndalusSapphireNoorPalette
    }
    val colorScheme = when (themeMode) {
        ThemeMode.DARK -> DarkColorScheme
        ThemeMode.LIGHT -> LightColorScheme
        ThemeMode.SYSTEM -> if (systemDark) DarkColorScheme else LightColorScheme
        ThemeMode.MADINAH_GREEN,
        ThemeMode.MAKKAH_ROYAL,
        ThemeMode.ANDALUS_SAPPHIRE -> darkSchemeFromPalette(palette)
    }
    val typography = buildNoorTypography(language = language)
    val layoutDirection = if (language.isRtl) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }

    CompositionLocalProvider(
        LocalNoorPalette provides palette,
        LocalLayoutDirection provides layoutDirection
    ) {
        MaterialTheme(
            colorScheme = colorScheme,
            typography = typography,
            shapes = NoorShapes,
            content = content
        )
    }
}
