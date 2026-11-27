package com.codenest.app.ui.theme

import android.app.Activity
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalView
import androidx.core.view.WindowCompat

val AppAccent = Color(0xFF2DD4BF)
val AppBlue = Color(0xFF8EA8FF)
val AppGreen = Color(0xFF69D69E)
val AppBackground = Color(0xFF0B0E14)
val AppSurface = Color(0xFF131821)
val AppSurfaceVariant = Color(0xFF1B222D)
val AppOutline = Color(0xFF2A3240)

private val DarkColors = darkColorScheme(
    primary = AppAccent,
    onPrimary = Color(0xFF04201C),
    primaryContainer = Color(0xFF11403A),
    onPrimaryContainer = Color(0xFFCCFBF1),
    secondary = AppBlue,
    onSecondary = Color(0xFF001F58),
    tertiary = AppGreen,
    onTertiary = Color(0xFF00391E),
    background = AppBackground,
    onBackground = Color(0xFFE6EDF3),
    surface = AppSurface,
    onSurface = Color(0xFFE6EDF3),
    surfaceVariant = AppSurfaceVariant,
    onSurfaceVariant = Color(0xFF9AA0A6),
    outline = AppOutline,
    outlineVariant = Color(0xFF333B4A),
)

private val LightColors = lightColorScheme(
    primary = Color(0xFF0F766E),
    onPrimary = Color(0xFFFFFFFF),
    primaryContainer = Color(0xFFCCFBF1),
    onPrimaryContainer = Color(0xFF042F2A),
    secondary = Color(0xFF3366CC),
    onSecondary = Color(0xFFFFFFFF),
    tertiary = Color(0xFF1B8A5A),
    onTertiary = Color(0xFFFFFFFF),
    background = Color(0xFFF6F8FA),
    onBackground = Color(0xFF1F2328),
    surface = Color(0xFFFFFFFF),
    onSurface = Color(0xFF1F2328),
    surfaceVariant = Color(0xFFEAEFF5),
    onSurfaceVariant = Color(0xFF57606A),
    outline = Color(0xFFD0D7DE),
    outlineVariant = Color(0xFFD8DEE4),
)

enum class AppThemeMode { SYSTEM, DARK, LIGHT }

@Composable
fun AppTheme(themeMode: AppThemeMode = AppThemeMode.SYSTEM, content: @Composable () -> Unit) {
    val isDark = when (themeMode) {
        AppThemeMode.DARK -> true
        AppThemeMode.LIGHT -> false
        AppThemeMode.SYSTEM -> isSystemInDarkTheme()
    }

    val view = LocalView.current
    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as? Activity)?.window ?: return@SideEffect
            val insetsController = WindowCompat.getInsetsController(window, view)
            insetsController.isAppearanceLightStatusBars = !isDark
            insetsController.isAppearanceLightNavigationBars = !isDark
        }
    }

    MaterialTheme(
        colorScheme = if (isDark) DarkColors else LightColors,
        content = content,
    )
}
