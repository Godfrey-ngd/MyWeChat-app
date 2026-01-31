package com.mywechat.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color

private val LightColors = lightColorScheme(
    primary = JadePrimary,
    onPrimary = Color.White,
    secondary = JadePrimaryDark,
    onSecondary = Color.White,
    surface = Mist,
    onSurface = Coal,
    background = Mist,
    onBackground = Coal,
)

private val DarkColors = darkColorScheme(
    primary = JadePrimary,
    onPrimary = Color.White,
    secondary = JadePrimaryDark,
    surface = Coal,
    onSurface = Color.White,
    background = Coal,
    onBackground = Color.White,
)

@Composable
fun MyWeChatTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val colorScheme = if (darkTheme) DarkColors else LightColors

    MaterialTheme(
        colorScheme = colorScheme,
        typography = MyWeChatTypography,
        content = content,
    )
}
