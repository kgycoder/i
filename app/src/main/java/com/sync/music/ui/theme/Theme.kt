package com.sync.music.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.graphics.Color

@Composable
fun SyncTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val sync = if (darkTheme) DarkSyncColors else LightSyncColors
    val scheme = if (darkTheme) {
        darkColorScheme(
            primary = sync.accent,
            background = Color.Black,
            surface = Color(0xFF1C1C1E),
            onBackground = Color.White,
            onSurface = Color.White,
        )
    } else {
        lightColorScheme(
            primary = sync.accent,
            background = Color.White,
            surface = Color(0xFFF2F2F7),
            onBackground = Color.Black,
            onSurface = Color.Black,
        )
    }
    CompositionLocalProvider(LocalSyncColors provides sync) {
        MaterialTheme(colorScheme = scheme, typography = SyncTypography, content = content)
    }
}

object SyncTheme {
    val colors: SyncColors
        @Composable @ReadOnlyComposable get() = LocalSyncColors.current
}
