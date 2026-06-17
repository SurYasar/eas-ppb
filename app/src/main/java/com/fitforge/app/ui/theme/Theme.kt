package com.fitforge.app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val FitForgeDarkColorScheme = darkColorScheme(
    primary = OrangePrimary,
    onPrimary = TextWhite,
    primaryContainer = OrangeDark,
    onPrimaryContainer = TextWhite,
    secondary = AmberAccent,
    onSecondary = DarkBackground,
    secondaryContainer = DarkSurfaceVariant,
    onSecondaryContainer = TextWhite,
    tertiary = BlueInfo,
    onTertiary = TextWhite,
    background = DarkBackground,
    onBackground = TextWhite,
    surface = DarkSurface,
    onSurface = TextWhite,
    surfaceVariant = DarkSurfaceVariant,
    onSurfaceVariant = TextGray,
    outline = DividerColor,
    error = RedError,
    onError = TextWhite
)

@Composable
fun FitForgeTheme(
    content: @Composable () -> Unit
) {
    MaterialTheme(
        colorScheme = FitForgeDarkColorScheme,
        typography = FitForgeTypography,
        content = content
    )
}
