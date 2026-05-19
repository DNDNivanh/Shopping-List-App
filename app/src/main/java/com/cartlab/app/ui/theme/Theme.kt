package com.cartlab.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

private val LightColorScheme = lightColorScheme(
    primary = IOSBlue,
    onPrimary = Color.White,
    primaryContainer = Color(0xFFD1E4FF),
    onPrimaryContainer = Color(0xFF001D36),
    secondary = IOSTeal,
    onSecondary = Color.White,
    tertiary = IOSPurple,
    onTertiary = Color.White,
    background = IOSBackground,
    onBackground = IOSLabel,
    surface = IOSSecondaryBackground,
    onSurface = IOSLabel,
    surfaceVariant = Color(0xFFF2F2F7),
    onSurfaceVariant = IOSSecondaryLabel,
    outline = IOSTertiaryLabel,
    error = IOSRed,
    onError = Color.White
)

@Composable
fun CartLabTheme(
    content: @Composable () -> Unit
) {
    val colorScheme = LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = Color.Transparent.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = true
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = CartLabTypography,
        content = content
    )
}
