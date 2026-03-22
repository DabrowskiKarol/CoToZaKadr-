package com.cotozakadr.app.ui.theme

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
import com.cotozakadr.app.core.model.ThemeMode

private val ColorWhite = Color(0xFFF8F6F1)

private val DarkScheme = darkColorScheme(
    primary = GoldGlow,
    secondary = Ocean,
    tertiary = Ember,
    background = MidnightBlack,
    surface = Charcoal,
    surfaceVariant = Slate,
    onPrimary = MidnightBlack,
    onBackground = Mist,
    onSurface = Mist,
)

private val LightScheme = lightColorScheme(
    primary = Ember,
    secondary = Ocean,
    tertiary = GoldGlow,
    background = Mist,
    surface = ColorWhite,
    surfaceVariant = ColorWhite,
    onPrimary = Mist,
    onBackground = MidnightBlack,
    onSurface = MidnightBlack,
)

@Composable
fun CotoZaKadrTheme(
    themeMode: ThemeMode,
    content: @Composable () -> Unit,
) {
    val darkTheme = when (themeMode) {
        ThemeMode.DARK -> true
        ThemeMode.LIGHT -> false
        ThemeMode.SYSTEM -> isSystemInDarkTheme()
    }
    val colors = if (darkTheme) DarkScheme else LightScheme
    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colors.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
        }
    }

    MaterialTheme(
        colorScheme = colors,
        typography = CotoTypography,
        content = content,
    )
}
