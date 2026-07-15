package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = ZafirGold,
    secondary = ZafirGold,
    background = ObsidianDark,
    surface = DarkSurface,
    onBackground = Color.White,
    onSurface = Color.White
)

private val LightColorScheme = lightColorScheme(
    primary = ZafirGold,
    secondary = ZafirGold,
    background = ChampagneLight,
    surface = LightSurface,
    onBackground = MidnightBlue,
    onSurface = MidnightBlue
)

@Composable
fun ZafirTheme(
    darkTheme: Boolean = true,
    accentColor: Color = ZafirGold,
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) {
        darkColorScheme(
            primary = accentColor,
            secondary = accentColor,
            background = ObsidianDark,
            surface = DarkSurface,
            onBackground = Color.White,
            onSurface = Color(0xFFE2E8F0),
            outline = DarkBorder,
            surfaceVariant = BentoSecondaryBgDark,
            onSurfaceVariant = Color(0xFFE8DEF8)
        )
    } else {
        lightColorScheme(
            primary = accentColor,
            secondary = accentColor,
            background = ChampagneLight,
            surface = LightSurface,
            onBackground = MidnightBlue,
            onSurface = Color(0xFF1E293B),
            outline = LightBorder,
            surfaceVariant = BentoSecondaryBgLight,
            onSurfaceVariant = Color(0xFF1D192B)
        )
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

// Retained for compatibility with pre-generated previews if any
@Composable
fun MyApplicationTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    ZafirTheme(darkTheme = darkTheme, content = content)
}

