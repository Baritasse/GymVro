package com.fittrack.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

// ── Palette ──────────────────────────────────────────────────────────────────
val BackgroundBlack   = Color(0xFF0A0A0A)
val SurfaceDark       = Color(0xFF141414)
val CardDark          = Color(0xFF1C1C1C)
val CardDarker        = Color(0xFF252525)
val VioletAccent      = Color(0xFF7C3AED)
val VioletLight       = Color(0xFF9D5CF7)
val VioletDim         = Color(0xFF4C1D95)
val BlueAccent        = Color(0xFF3B82F6)
val RedMuscle         = Color(0xFFEF4444)
val TextPrimary       = Color(0xFFFFFFFF)
val TextSecondary     = Color(0xFF9CA3AF)
val TextTertiary      = Color(0xFF6B7280)
val Divider           = Color(0xFF2A2A2A)
val GreenPositive     = Color(0xFF22C55E)
val OrangeWarning     = Color(0xFFF59E0B)

// ── Custom colors wrapper ─────────────────────────────────────────────────────
@Immutable
data class FitTrackColors(
    val background: Color,
    val surface: Color,
    val card: Color,
    val cardAlt: Color,
    val accent: Color,
    val accentLight: Color,
    val accentDim: Color,
    val blue: Color,
    val muscle: Color,
    val textPrimary: Color,
    val textSecondary: Color,
    val textTertiary: Color,
    val divider: Color,
    val positive: Color,
    val warning: Color
)

val LocalFitTrackColors = staticCompositionLocalOf {
    FitTrackColors(
        background = BackgroundBlack,
        surface = SurfaceDark,
        card = CardDark,
        cardAlt = CardDarker,
        accent = VioletAccent,
        accentLight = VioletLight,
        accentDim = VioletDim,
        blue = BlueAccent,
        muscle = RedMuscle,
        textPrimary = TextPrimary,
        textSecondary = TextSecondary,
        textTertiary = TextTertiary,
        divider = Divider,
        positive = GreenPositive,
        warning = OrangeWarning
    )
}

private val DarkColorScheme = darkColorScheme(
    primary          = VioletAccent,
    secondary        = BlueAccent,
    background       = BackgroundBlack,
    surface          = SurfaceDark,
    onPrimary        = TextPrimary,
    onSecondary      = TextPrimary,
    onBackground     = TextPrimary,
    onSurface        = TextPrimary,
    primaryContainer = VioletDim,
    surfaceVariant   = CardDark,
    outline          = Divider
)

object FitTrackTheme {
    val colors: FitTrackColors
        @Composable get() = LocalFitTrackColors.current
}

@Composable
fun FitTrackTheme(content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalFitTrackColors provides LocalFitTrackColors.current) {
        MaterialTheme(
            colorScheme = DarkColorScheme,
            content = content
        )
    }
}
