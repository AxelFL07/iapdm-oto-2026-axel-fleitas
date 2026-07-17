package com.example.empleados.ui.theme

import android.app.Activity
import android.os.Build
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

private val LightColorScheme = lightColorScheme(
    primary = EmployeeBlue,
    onPrimary = Color.White,
    primaryContainer = EmployeeMist,
    onPrimaryContainer = EmployeeInk,
    secondary = EmployeeGold,
    onSecondary = EmployeeInk,
    background = Color(0xFFFAFCFF),
    onBackground = EmployeeInk,
    surface = Color.White,
    onSurface = EmployeeInk,
    surfaceVariant = EmployeeMist,
    onSurfaceVariant = Color(0xFF415166)
)

private val DarkColorScheme = darkColorScheme(
    primary = EmployeeGold,
    onPrimary = EmployeeInk,
    primaryContainer = EmployeeBlueDark,
    onPrimaryContainer = Color.White,
    secondary = EmployeeBlue,
    onSecondary = Color.White,
    background = EmployeeSurfaceDark,
    onBackground = Color(0xFFEAF1F8),
    surface = EmployeeCardDark,
    onSurface = Color(0xFFEAF1F8),
    surfaceVariant = Color(0xFF243246),
    onSurfaceVariant = Color(0xFFC8D4E3)
)

@Composable
fun EmpleadosTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit
) {
    val colorScheme = if (darkTheme) DarkColorScheme else LightColorScheme
    val view = LocalView.current

    if (!view.isInEditMode) {
        SideEffect {
            val window = (view.context as Activity).window
            window.statusBarColor = colorScheme.background.toArgb()
            window.navigationBarColor = colorScheme.background.toArgb()
            WindowCompat.getInsetsController(window, view).isAppearanceLightStatusBars = !darkTheme
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
                WindowCompat.getInsetsController(window, view).isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
