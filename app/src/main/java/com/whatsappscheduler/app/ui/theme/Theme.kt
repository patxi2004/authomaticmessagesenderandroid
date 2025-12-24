package com.whatsappscheduler.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val DarkColorScheme = darkColorScheme(
    primary = Color(0xFF25D366),
    secondary = Color(0xFF128C7E),
    tertiary = Color(0xFF34B7F1),
    background = Color(0xFF0D1418),
    surface = Color(0xFF1F2C34),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFFE9EDEF),
    onSurface = Color(0xFFE9EDEF)
)

private val LightColorScheme = lightColorScheme(
    primary = Color(0xFF25D366),
    secondary = Color(0xFF075E54),
    tertiary = Color(0xFF34B7F1),
    background = Color(0xFFFFFFFF),
    surface = Color(0xFFF0F2F5),
    onPrimary = Color.White,
    onSecondary = Color.White,
    onBackground = Color(0xFF000000),
    onSurface = Color(0xFF000000)
)

@Composable
fun WhatsAppSchedulerTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
