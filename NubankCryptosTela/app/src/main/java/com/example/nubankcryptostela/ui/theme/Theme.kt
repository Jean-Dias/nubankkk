package com.example.nubankcryptostela.ui.theme

import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

// Define your colors first
val Purple500 = Color(0xFF820AD1)
val Purple200 = Color(0xFF9C4DFF)
val Teal200 = Color(0xFF03DAC5)

private val LightColors = lightColorScheme(
    primary = Purple500,
    secondary = Purple200,
    tertiary = Teal200
)

@Composable
fun NubankCryptoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = LightColors,
        typography = Typography(), // Assuming Typography() is defined elsewhere or you'll define it
        content = content
    )
}
