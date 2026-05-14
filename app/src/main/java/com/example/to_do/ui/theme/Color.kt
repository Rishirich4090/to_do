package com.example.to_do.ui.theme

import androidx.compose.material3.ColorScheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.ui.graphics.Color

// 3-color palette (primary, secondary, tertiary) with dark-first design
val md_theme_dark_primary = Color(0xFF4DD0C8) // teal accent
val md_theme_dark_onPrimary = Color(0xFF00201F)
val md_theme_dark_secondary = Color(0xFFFFB86B) // warm amber
val md_theme_dark_onSecondary = Color(0xFF2E1600)
val md_theme_dark_tertiary = Color(0xFF90CAF9) // light blue
val md_theme_dark_onTertiary = Color(0xFF001E2F)

val md_theme_dark_background = Color(0xFF0B0B0C)
val md_theme_dark_surface = Color(0xFF121213)
val md_theme_dark_onBackground = Color(0xFFECECEC)
val md_theme_dark_onSurface = Color(0xFFE1E1E1)

val md_theme_light_primary = Color(0xFF00675B)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_secondary = Color(0xFFB36B00)
val md_theme_light_onSecondary = Color(0xFFFFFFFF)
val md_theme_light_tertiary = Color(0xFF0066CC)
val md_theme_light_onTertiary = Color(0xFFFFFFFF)

val md_theme_light_background = Color(0xFFFFFFFF)
val md_theme_light_surface = Color(0xFFF6F6F6)
val md_theme_light_onBackground = Color(0xFF101010)
val md_theme_light_onSurface = Color(0xFF101010)

val DarkColorScheme: ColorScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    tertiary = md_theme_dark_tertiary,
    onTertiary = md_theme_dark_onTertiary,
    background = md_theme_dark_background,
    onBackground = md_theme_dark_onBackground,
    surface = md_theme_dark_surface,
    onSurface = md_theme_dark_onSurface
)

val LightColorScheme: ColorScheme = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    secondary = md_theme_light_secondary,
    onSecondary = md_theme_light_onSecondary,
    tertiary = md_theme_light_tertiary,
    onTertiary = md_theme_light_onTertiary,
    background = md_theme_light_background,
    onBackground = md_theme_light_onBackground,
    surface = md_theme_light_surface,
    onSurface = md_theme_light_onSurface
)
