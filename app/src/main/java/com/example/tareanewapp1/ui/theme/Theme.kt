package com.example.tareanewapp1.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable

private val LightColorScheme = lightColorScheme(
    primary = primaryColor,
    secondary = primaryLight,

    background = backgroundColor,
    surface = white,

    onPrimary = white,
    onBackground = textPrimary,
    onSurface = textPrimary
)

private val DarkColorScheme = darkColorScheme(
    primary = primaryColor,
    secondary = primaryLight
)

@Composable
fun Tareanewapp1Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {

    val colors = if (darkTheme) {
        DarkColorScheme
    } else {
        LightColorScheme
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}