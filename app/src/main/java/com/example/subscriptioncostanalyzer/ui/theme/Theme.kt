package com.example.subscriptioncostanalyzer.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = Teal500,
    onPrimary = Sand100,
    secondary = Gold500,
    tertiary = Coral500,
    background = Sand100,
    surface = Color(0xFFFFFFFF),
    onSurface = Slate900,
    onBackground = Slate900,
)

private val DarkColors = darkColorScheme(
    primary = Teal300,
    secondary = Gold500,
    tertiary = Coral500,
    background = Slate900,
    surface = Slate700,
    onSurface = Sand100,
    onBackground = Sand100,
)

@Composable
fun SubscriptionCostAnalyzerTheme(
    darkTheme: Boolean = false,
    content: @Composable () -> Unit,
) {
    MaterialTheme(
        colorScheme = if (darkTheme) DarkColors else LightColors,
        typography = Typography,
        content = content,
    )
}
