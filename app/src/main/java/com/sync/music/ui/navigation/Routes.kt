package com.sync.music.ui.navigation

import androidx.annotation.StringRes
import androidx.compose.ui.graphics.vector.ImageVector
import com.sync.music.R
import com.sync.music.ui.components.SyncIcons

object Routes {
    const val HOME = "home"
    const val NEW_MUSIC = "new_music"
    const val RADIO = "radio"
    const val LIBRARY = "library"
    const val SEARCH = "search"
    const val SETTINGS = "settings"
}

/** 내비게이션 캡슐에 들어가는 4개 탭 (검색은 별도 버튼) */
enum class MainTab(
    val route: String,
    @StringRes val label: Int,
    val icon: ImageVector,
) {
    Home(Routes.HOME, R.string.tab_home, SyncIcons.Home),
    NewMusic(Routes.NEW_MUSIC, R.string.tab_new_music, SyncIcons.Grid),
    Radio(Routes.RADIO, R.string.tab_radio, SyncIcons.Radio),
    Library(Routes.LIBRARY, R.string.tab_library, SyncIcons.Library),
}
