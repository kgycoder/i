package com.sync.music.ui.navigation

import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInHorizontally
import androidx.compose.animation.slideOutHorizontally
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import com.sync.music.ui.screens.HomeScreen
import com.sync.music.ui.screens.LibraryScreen
import com.sync.music.ui.screens.NewMusicScreen
import com.sync.music.ui.screens.RadioScreen
import com.sync.music.ui.screens.SearchScreen
import com.sync.music.ui.screens.SettingsScreen

@Composable
fun SyncNavHost(
    navController: NavHostController,
    contentPadding: PaddingValues,
    onOpenSettings: () -> Unit,
    onOpenSearch: () -> Unit,
    modifier: Modifier = Modifier,
) {
    NavHost(
        navController = navController,
        startDestination = Routes.HOME,
        modifier = modifier,
        // 탭 전환은 가벼운 크로스페이드로 처리해 저사양 기기에서도 프레임 드롭을 줄인다.
        enterTransition = { fadeIn(tween(220)) },
        exitTransition = { fadeOut(tween(120)) },
        popEnterTransition = { fadeIn(tween(220)) },
        popExitTransition = { fadeOut(tween(120)) },
    ) {
        composable(Routes.HOME) { HomeScreen(contentPadding, onOpenSettings, onOpenSearch) }
        composable(Routes.NEW_MUSIC) { NewMusicScreen(contentPadding, onOpenSettings) }
        composable(Routes.RADIO) { RadioScreen(contentPadding, onOpenSettings) }
        composable(Routes.LIBRARY) { LibraryScreen(contentPadding, onOpenSettings) }
        composable(Routes.SEARCH) { SearchScreen(contentPadding, onOpenSettings) }
        composable(
            route = Routes.SETTINGS,
            enterTransition = { slideInHorizontally(tween(300)) { it } },
            popExitTransition = { slideOutHorizontally(tween(300)) { it } },
        ) {
            SettingsScreen(onBack = { navController.popBackStack() })
        }
    }
}
