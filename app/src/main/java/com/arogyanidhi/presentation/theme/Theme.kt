package com.arogyanidhi.presentation.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

val ArogyaTeal = Color(0xFF006565)
val ArogyaGreen = Color(0xFF99F899)
val ArogyaCoral = Color(0xFFFF7F50)
val ArogyaBackground = Color(0xFFF9F9F9)

private val LightColors = lightColorScheme(
    primary = ArogyaTeal,
    onPrimary = Color.White,
    primaryContainer = Color(0xFF93F2F2),
    secondary = Color(0xFF016E21),
    secondaryContainer = ArogyaGreen,
    tertiary = ArogyaCoral,
    background = ArogyaBackground,
    surface = Color.White,
    surfaceVariant = Color(0xFFE2E2E2),
    outline = Color(0xFF6E7979),
    onSurface = Color(0xFF1A1C1C),
    onSurfaceVariant = Color(0xFF3E4949)
)

@Composable
fun ArogyaNidhiTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = MaterialTheme.typography,
        content = content
    )
}
