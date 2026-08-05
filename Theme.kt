package com.example.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val DarkColorScheme = darkColorScheme(
    primary = PrimaryRedDark,
    onPrimary = Color(0xFF450A0A),
    primaryContainer = Color(0xFF7F1D1D),
    onPrimaryContainer = Color(0xFFFEE2E2),
    secondary = SecondaryGreenDark,
    onSecondary = Color(0xFF052E16),
    tertiary = TertiaryAmberDark,
    background = DarkBackground,
    surface = DarkSurface,
    surfaceVariant = Color(0xFF334155),
    onBackground = DarkOnSurface,
    onSurface = DarkOnSurface,
    outline = Color(0xFF475569)
)

private val LightColorScheme = lightColorScheme(
    primary = PrimaryRed,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFFEE2E2),
    onPrimaryContainer = Color(0xFF991B1B),
    secondary = SecondaryGreen,
    onSecondary = Color.White,
    tertiary = TertiaryAmber,
    background = LightBackground,
    surface = LightSurface,
    surfaceVariant = Color(0xFFF1F5F9),
    onBackground = LightOnSurface,
    onSurface = LightOnSurface,
    outline = Color(0xFFE2E8F0)
)

@Composable
fun RSBBTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}

