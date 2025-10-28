package com.example.todolistapp.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = HalloweenOrange,
    onPrimary = Color.White,
    secondary = HalloweenGreen,
    onSecondary = Color.White,
    background = HalloweenBeige,
    onBackground = HalloweenBlack,
    surface = Color.White,
    onSurface = HalloweenBlack
)

private val DarkColors = darkColorScheme(
    primary = HalloweenOrange,
    onPrimary = Color.White,
    secondary = HalloweenGreen,
    onSecondary = Color.Black,
    background = Color(0xFF1C1C1C),
    onBackground = Color.White,
    surface = Color(0xFF2E2E2E),
    onSurface = Color.White
)

@Composable
fun ToDoListAppTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    dynamicColor: Boolean = true,
    content: @Composable () -> Unit
) {
    val colors = when {
        Build.VERSION.SDK_INT >= Build.VERSION_CODES.S && dynamicColor -> {
            val ctx = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(ctx) else dynamicLightColorScheme(ctx)
        }
        darkTheme -> DarkColors
        else -> LightColors
    }

    MaterialTheme(
        colorScheme = colors,
        typography = Typography,
        content = content
    )
}
