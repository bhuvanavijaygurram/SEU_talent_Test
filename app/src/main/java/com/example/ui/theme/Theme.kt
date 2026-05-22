package com.example.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColorScheme = lightColorScheme(
    primary = SEUBentoBlue,
    onPrimary = Color.White,
    primaryContainer = SEUBentoLightBlue,
    onPrimaryContainer = SEUBentoDarkBlue,
    secondary = SEUBentoBlue,
    onSecondary = Color.White,
    background = SEUBentoBackground,
    onBackground = SEUBentoTextDark,
    surface = Color.White,
    onSurface = SEUBentoTextDark,
    surfaceVariant = SEUBentoGrayCard,
    onSurfaceVariant = SEUBentoTextGray,
    outline = SEUBentoBorder
)

@Composable
fun MyApplicationTheme(
    content: @Composable () -> Unit
) {
    // Forcing the bright minimalist theme as requested for the admissions exam context.
    MaterialTheme(
        colorScheme = LightColorScheme,
        typography = Typography,
        content = content
    )
}
