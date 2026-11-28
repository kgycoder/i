package com.sync.music.ui

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxScope
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBars
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.sync.music.playback.PlayerEvent
import com.sync.music.playback.PlayerUiState
import com.sync.music.playback.PlayerViewModel
import com.sync.music.ui.components.MiniPlayer
import com.sync.music.ui.components.SyncBottomBar
import com.sync.music.ui.navigation.Routes
import com.sync.music.ui.navigation.SyncNavHost
import com.sync.music.ui.screens.NowPlayingOverlay
import com.sync.music.ui.theme.SyncDimens

@Composable
fun SyncApp(viewModel: PlayerViewModel = hiltViewModel()) {
    val navController = rememberNavController()
    val player by viewModel.uiState.collectAsStateWithLifecycle()
    var nowPlayingVisible by rememberSaveable { mutableStateOf(false) }
    val currentRoute = navController.currentBackStackEntryAsState().value?.destination?.route
    val showChrome = currentRoute != Routes.SETTINGS

    // 하단 플로팅 UI(바 + 미니 플레이어) 높이만큼 스크롤 콘텐츠 아래쪽 여백을 확보한다.
    val navInset = WindowInsets.navigationBars.asPaddingValues().calculateBottomPadding()
    val miniPlayerExtra = if (player.currentTrack != null) SyncDimens.MiniPlayerHeight + SyncDimens.BarSpacing else 0.dp
    val contentPadding = PaddingValues(
        bottom = navInset + SyncDimens.ChromeBottomMargin + SyncDimens.BottomBarHeight +
            miniPlayerExtra + SyncDimens.ChromeContentGap,
    )

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        SyncNavHost(
            navController = navController,
            contentPadding = contentPadding,
            onOpenSettings = { navController.navigate(Routes.SETTINGS) { launchSingleTop = true } },
            onOpenSearch = { navController.navigateTopLevel(Routes.SEARCH) },
        )

        AnimatedVisibility(
            visible = showChrome,
            modifier = Modifier.align(Alignment.BottomCenter),
            enter = fadeIn() + slideInVertically { it / 2 },
            exit = fadeOut() + slideOutVertically { it / 2 },
        ) {
            BottomChrome(
                selectedRoute = currentRoute,
                player = player,
                onTabClick = { navController.navigateTopLevel(it.route) },
                onSearchClick = { navController.navigateTopLevel(Routes.SEARCH) },
                onMiniPlayerClick = { nowPlayingVisible = true },
                onEvent = viewModel::onEvent,
            )
        }

        NowPlayingOverlay(
            visible = nowPlayingVisible,
            state = player,
            onClose = { nowPlayingVisible = false },
            onEvent = viewModel::onEvent,
        )
    }
}

@Composable
private fun BottomChrome(
    selectedRoute: String?,
    player: PlayerUiState,
    onTabClick: (com.sync.music.ui.navigation.MainTab) -> Unit,
    onSearchClick: () -> Unit,
    onMiniPlayerClick: () -> Unit,
    onEvent: (PlayerEvent) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .navigationBarsPadding()
            .padding(horizontal = SyncDimens.ChromeHorizontal)
            .padding(bottom = SyncDimens.ChromeBottomMargin),
        verticalArrangement = Arrangement.spacedBy(SyncDimens.BarSpacing),
    ) {
        if (player.currentTrack != null) {
            MiniPlayer(
                state = player,
                onClick = onMiniPlayerClick,
                onPlayPause = { onEvent(PlayerEvent.TogglePlayPause) },
                onNext = { onEvent(PlayerEvent.SkipNext) },
            )
        }
        SyncBottomBar(
            selectedRoute = selectedRoute,
            onTabClick = onTabClick,
            onSearchClick = onSearchClick,
        )
    }
}

private fun NavHostController.navigateTopLevel(route: String) {
    navigate(route) {
        popUpTo(graph.findStartDestination().id) { saveState = true }
        launchSingleTop = true
        restoreState = true
    }
}
