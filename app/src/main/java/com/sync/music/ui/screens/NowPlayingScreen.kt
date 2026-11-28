package com.sync.music.ui.screens

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.slideInVertically
import androidx.compose.animation.slideOutVertically
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.sync.music.R
import com.sync.music.playback.PlayerEvent
import com.sync.music.playback.PlayerUiState
import com.sync.music.ui.components.ArtworkPlaceholder
import com.sync.music.ui.components.IconTapTarget
import com.sync.music.ui.components.SyncIcon
import com.sync.music.ui.components.SyncIcons
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.ui.draw.clip

/**
 * Stage 1: NP UI 의 진입/닫힘 틀만 둔다. 앨범 카드, 시스템 Play UI, 가사, 대기열,
 * Fluid Gradient 는 Stage 3~4 에서 구현한다.
 */
@Composable
fun NowPlayingOverlay(
    visible: Boolean,
    state: PlayerUiState,
    onClose: () -> Unit,
    onEvent: (PlayerEvent) -> Unit,
) {
    BackHandler(enabled = visible, onBack = onClose)
    AnimatedVisibility(
        visible = visible,
        enter = slideInVertically(tween(350)) { it },
        exit = slideOutVertically(tween(300)) { it },
    ) {
        val track = state.currentTrack
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Brush.verticalGradient(listOf(Color(0xFF5B2A86), Color(0xFF1B1030), Color.Black))),
        ) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .statusBarsPadding()
                    .navigationBarsPadding()
                    .padding(horizontal = 28.dp),
                horizontalAlignment = Alignment.CenterHorizontally,
            ) {
                Row(Modifier.fillMaxWidth(), verticalAlignment = Alignment.CenterVertically) {
                    IconTapTarget(SyncIcons.ChevronDown, stringResource(R.string.action_close), onClose)
                    Text(
                        text = stringResource(R.string.now_playing),
                        style = MaterialTheme.typography.bodyMedium,
                        color = Color.White.copy(alpha = 0.7f),
                        modifier = Modifier.padding(start = 8.dp),
                    )
                }
                Spacer(Modifier.height(24.dp))
                ArtworkPlaceholder(
                    seed = track?.id.hashCode(),
                    modifier = Modifier.fillMaxWidth().aspectRatio(1f),
                    cornerRadius = 16.dp,
                )
                Spacer(Modifier.height(32.dp))
                Column(Modifier.fillMaxWidth()) {
                    Text(
                        text = track?.title.orEmpty(),
                        style = MaterialTheme.typography.titleLarge,
                        color = Color.White,
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                    Text(
                        text = track?.artist.orEmpty(),
                        style = MaterialTheme.typography.bodyLarge,
                        color = Color.White.copy(alpha = 0.7f),
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                    )
                }
                Spacer(Modifier.height(32.dp))
                Row(
                    horizontalArrangement = Arrangement.spacedBy(36.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    SyncIcon(
                        icon = SyncIcons.Forward,
                        contentDescription = null,
                        tint = Color.White,
                        size = 32.dp,
                        modifier = Modifier.scale(scaleX = -1f, scaleY = 1f),
                    )
                    Box(
                        modifier = Modifier
                            .size(72.dp)
                            .clip(CircleShape)
                            .clickable { onEvent(PlayerEvent.TogglePlayPause) },
                        contentAlignment = Alignment.Center,
                    ) {
                        SyncIcon(
                            icon = if (state.isPlaying) SyncIcons.Pause else SyncIcons.Play,
                            contentDescription = stringResource(if (state.isPlaying) R.string.action_pause else R.string.action_play),
                            tint = Color.White,
                            size = 48.dp,
                        )
                    }
                    SyncIcon(
                        icon = SyncIcons.Forward,
                        contentDescription = stringResource(R.string.action_next),
                        tint = Color.White,
                        size = 32.dp,
                        modifier = Modifier.clickable { onEvent(PlayerEvent.SkipNext) },
                    )
                }
            }
        }
    }
}
