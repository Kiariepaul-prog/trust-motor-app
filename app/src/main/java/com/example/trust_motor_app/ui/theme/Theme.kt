package com.example.trust_motor_app.ui.theme

import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable

private val TrustMotorColorScheme = darkColorScheme(
    primary        = GreenAccent,
    onPrimary      = NavyPrimary,
    background     = NavyPrimary,
    onBackground   = TextPrimary,
    surface        = NavySurface,
    onSurface      = TextPrimary,
    surfaceVariant = CardSurface,
    outline        = GreenAccent,
    secondary      = GreenAccent,
    onSecondary    = NavyPrimary
)

@Composable
fun TrustMotorTheme(content: @Composable () -> Unit) {
    MaterialTheme(
        colorScheme = TrustMotorColorScheme,
        content = content
    )
}