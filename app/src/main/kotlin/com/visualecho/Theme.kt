package com.visualecho.app.ui.theme

import androidx.compose.material3.*
import androidx.compose.ui.graphics.Color

val BluePrimary = Color(0xFF2563EB)
val SurfaceLight = Color(0xFFF8FAFC)

@Composable
fun VisualEchoTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = BluePrimary,
            background = SurfaceLight,
            surface = Color.White
        ),
        content = content
    )
}