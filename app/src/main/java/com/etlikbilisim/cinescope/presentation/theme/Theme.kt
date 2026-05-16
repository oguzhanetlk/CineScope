package com.etlikbilisim.cinescope.presentation.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext

// ── Colors ──────────────────────────────────────────────────
val md_theme_dark_primary = Color(0xFFE50914)
val md_theme_dark_onPrimary = Color(0xFFFFFFFF)
val md_theme_dark_primaryContainer = Color(0xFF93000A)
val md_theme_dark_secondary = Color(0xFFFFB74D)
val md_theme_dark_onSecondary = Color(0xFF1C1B1F)
val md_theme_dark_background = Color(0xFF0D0D0D)
val md_theme_dark_surface = Color(0xFF1A1A1A)
val md_theme_dark_surfaceVariant = Color(0xFF252525)
val md_theme_dark_onBackground = Color(0xFFE6E1E5)
val md_theme_dark_onSurface = Color(0xFFE6E1E5)
val md_theme_dark_onSurfaceVariant = Color(0xFFCAC4D0)
val md_theme_dark_outline = Color(0xFF49454F)
val md_theme_dark_error = Color(0xFFCF6679)

val md_theme_light_primary = Color(0xFFE50914)
val md_theme_light_onPrimary = Color(0xFFFFFFFF)
val md_theme_light_primaryContainer = Color(0xFFFFDAD6)
val md_theme_light_secondary = Color(0xFFFF9800)
val md_theme_light_background = Color(0xFFFFFBFE)
val md_theme_light_surface = Color(0xFFF5F5F5)
val md_theme_light_surfaceVariant = Color(0xFFE7E0EC)
val md_theme_light_onBackground = Color(0xFF1C1B1F)
val md_theme_light_onSurface = Color(0xFF1C1B1F)

private val DarkColorScheme = darkColorScheme(
    primary = md_theme_dark_primary,
    onPrimary = md_theme_dark_onPrimary,
    primaryContainer = md_theme_dark_primaryContainer,
    secondary = md_theme_dark_secondary,
    onSecondary = md_theme_dark_onSecondary,
    background = md_theme_dark_background,
    surface = md_theme_dark_surface,
    surfaceVariant = md_theme_dark_surfaceVariant,
    onBackground = md_theme_dark_onBackground,
    onSurface = md_theme_dark_onSurface,
    onSurfaceVariant = md_theme_dark_onSurfaceVariant,
    outline = md_theme_dark_outline,
    error = md_theme_dark_error
)

private val LightColorScheme = lightColorScheme(
    primary = md_theme_light_primary,
    onPrimary = md_theme_light_onPrimary,
    primaryContainer = md_theme_light_primaryContainer,
    secondary = md_theme_light_secondary,
    background = md_theme_light_background,
    surface = md_theme_light_surface,
    surfaceVariant = md_theme_light_surfaceVariant,
    onBackground = md_theme_light_onBackground,
    onSurface = md_theme_light_onSurface
)

@Composable
fun CineScopeTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = false,
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography(),
        content = content
    )
}
