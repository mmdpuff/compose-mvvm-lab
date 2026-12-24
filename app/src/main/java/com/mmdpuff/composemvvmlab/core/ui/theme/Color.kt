package io.github.kotlib.ui.theme

import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// Light theme colors (Figma)
val lightBackground = Color(0xFFF7F8FC)
val lightSurface = Color(0xFFFFFFFF)
val lightElevated = Color(0xFFEEEFF6)
val lightText = Color(0xFF181923)
val lightMuted = Color(0xFF626679)
val lightBorder = Color(0xFFDADDE8)
val lightAccent = Color(0xFF7250C6)
val lightMint = Color(0xFF147D64)

// Dark theme colors (Figma)
val darkBackground = Color(0xFF101116)
val darkSurface = Color(0xFF191B23)
val darkElevated = Color(0xFF242630)
val darkText = Color(0xFFF7F8FC)
val darkMuted = Color(0xFFA2A5B8)
val darkBorder = Color(0xFF30333F)
val darkAccent = Color(0xFFA78BFA)
val darkMint = Color(0xFF67E8C4)

val LightColorScheme = lightColorScheme(
    primary = lightAccent,
    onPrimary = Color.White,
    primaryContainer = lightElevated,
    onPrimaryContainer = lightAccent,
    secondary = lightMint,
    onSecondary = Color.White,
    secondaryContainer = lightElevated,
    onSecondaryContainer = lightMint,
    tertiary = lightMint,
    onTertiary = Color.White,
    tertiaryContainer = lightElevated,
    onTertiaryContainer = lightMint,
    background = lightBackground,
    onBackground = lightText,
    surface = lightSurface,
    onSurface = lightText,
    surfaceVariant = lightElevated,
    onSurfaceVariant = lightMuted,
    outline = lightBorder,
    outlineVariant = lightBorder,
    scrim = Color.Black
)

val DarkColorScheme = darkColorScheme(
    primary = darkAccent,
    onPrimary = darkBackground,
    primaryContainer = darkElevated,
    onPrimaryContainer = darkAccent,
    secondary = darkMint,
    onSecondary = darkBackground,
    secondaryContainer = darkElevated,
    onSecondaryContainer = darkMint,
    tertiary = darkMint,
    onTertiary = darkBackground,
    tertiaryContainer = darkElevated,
    onTertiaryContainer = darkMint,
    background = darkBackground,
    onBackground = darkText,
    surface = darkSurface,
    onSurface = darkText,
    surfaceVariant = darkElevated,
    onSurfaceVariant = darkMuted,
    outline = darkBorder,
    outlineVariant = darkBorder,
    scrim = Color.Black
)
