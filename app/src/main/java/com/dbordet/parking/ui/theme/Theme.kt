package com.dbordet.parking.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val ParkingColorScheme = darkColorScheme(
    primary = Accent,
    onPrimary = Night,
    background = Night,
    onBackground = TextPrimary,
    surface = Slate,
    onSurface = TextPrimary,
    error = FullRed,
)

@Composable
fun ParkingTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = ParkingColorScheme,
        typography = Typography,
        content = content,
    )
}
