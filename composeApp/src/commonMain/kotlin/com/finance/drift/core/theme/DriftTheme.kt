package com.finance.drift.core.theme
import DriftTypography
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DriftLightColorScheme = lightColorScheme(
    // Core backgrounds
    background          = LightBackground,
    surface             = LightSurface,
    surfaceVariant      = LightBackground2,
    surfaceContainer    = LightBackground2,
    surfaceContainerLow = LightBackground,
    surfaceContainerHigh= LightSurface,

    // Primary — lime accent
    primary             = AccentLime,
    onPrimary           = LightInk,
    primaryContainer    = AccentLime,
    onPrimaryContainer  = LightInk,

    // Secondary — violet (insights)
    secondary           = AccentViolet,
    onSecondary         = Color.White,
    secondaryContainer  = Color(0xFFEDE8FF),
    onSecondaryContainer= AccentViolet,

    // Tertiary — orange (alerts)
    tertiary            = AccentOrange,
    onTertiary          = Color.White,
    tertiaryContainer   = Color(0xFFFFE8E0),
    onTertiaryContainer = AccentOrange,

    // Error
    error               = AccentOrange,
    onError             = Color.White,
    errorContainer      = Color(0xFFFFE8E0),
    onErrorContainer    = AccentOrange,

    // Text / ink
    onBackground        = LightInk,
    onSurface           = LightInk,
    onSurfaceVariant    = LightMuted,

    // Outlines
    outline             = LightSoftLine,
    outlineVariant      = LightSoftLine,

    // Scrim
    scrim               = Scrim,
    inverseSurface      = LightInk,
    inverseOnSurface    = LightBackground,
    inversePrimary      = AccentLime,
)

// ── Dark Color Scheme ─────────────────────────
private val DriftDarkColorScheme = darkColorScheme(
    // Core backgrounds
    background          = DarkBackground,
    surface             = DarkSurface,
    surfaceVariant      = DarkBackground2,
    surfaceContainer    = DarkBackground2,
    surfaceContainerLow = DarkBackground,
    surfaceContainerHigh= DarkSurface,

    // Primary — lime stays the same in dark
    primary             = AccentLime,
    onPrimary           = DarkInk,             // near-black on lime
    primaryContainer    = Color(0xFF2A3A00),
    onPrimaryContainer  = AccentLime,

    // Secondary — violet (brighter in dark)
    secondary           = AccentVioletDark,
    onSecondary         = DarkBackground,
    secondaryContainer  = Color(0xFF2A2050),
    onSecondaryContainer= AccentVioletDark,

    // Tertiary — orange (softer in dark)
    tertiary            = AccentOrangeDark,
    onTertiary          = DarkBackground,
    tertiaryContainer   = Color(0xFF3A1A0A),
    onTertiaryContainer = AccentOrangeDark,

    // Error
    error               = AccentOrangeDark,
    onError             = DarkBackground,
    errorContainer      = Color(0xFF3A1A0A),
    onErrorContainer    = AccentOrangeDark,

    // Text / ink
    onBackground        = DarkInk,
    onSurface           = DarkInk,
    onSurfaceVariant    = DarkMuted,

    // Outlines
    outline             = DarkSoftLine,
    outlineVariant      = DarkSoftLine,

    // Scrim
    scrim               = Scrim,
    inverseSurface      = DarkInk,
    inverseOnSurface    = DarkBackground,
    inversePrimary      = AccentLime,
)


// ── Theme Composable ──────────────────────────
@Composable
fun DriftTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DriftDarkColorScheme else DriftLightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = DriftTypography,
        content = content,
        shapes = DriftShapes
    )
}
