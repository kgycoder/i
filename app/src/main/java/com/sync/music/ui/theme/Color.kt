package com.sync.music.ui.theme

import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

@Immutable
data class SyncColors(
    val accent: Color,
    val labelPrimary: Color,
    val labelSecondary: Color,
    val labelTertiary: Color,
    val fill: Color,
    val separator: Color,
    val glassContainer: Color,
    val glassBorder: Color,
)

val DarkSyncColors = SyncColors(
    accent = Color(0xFFFA2D48),
    labelPrimary = Color.White,
    labelSecondary = Color(0x99EBEBF5),
    labelTertiary = Color(0x4DEBEBF5),
    fill = Color(0x33FFFFFF),
    separator = Color(0x26FFFFFF),
    glassContainer = Color(0xB31C1C1E),
    glassBorder = Color(0x26FFFFFF),
)

val LightSyncColors = SyncColors(
    accent = Color(0xFFFA2D48),
    labelPrimary = Color.Black,
    labelSecondary = Color(0x993C3C43),
    labelTertiary = Color(0x4D3C3C43),
    fill = Color(0x1F787880),
    separator = Color(0x1F000000),
    glassContainer = Color(0xB3F2F2F7),
    glassBorder = Color(0x1F000000),
)

val LocalSyncColors = staticCompositionLocalOf { DarkSyncColors }
