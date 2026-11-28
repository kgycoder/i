package com.sync.music.ui.components

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.sync.music.R
import com.sync.music.playback.PlayerUiState
import com.sync.music.ui.theme.SyncDimens
import com.sync.music.ui.theme.SyncTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.ui.graphics.vector.ImageVector

/** 하단 내비게이션 바 위에 놓이는 요약 플레이어. Stage 1 에서는 정적 UI 이다. */
@Composable
fun MiniPlayer(
    state: PlayerUiState,
    onClick: () -> Unit,
    onPlayPause: () -> Unit,
    onNext: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val track = state.currentTrack ?: return
    val colors = SyncTheme.colors
    GlassSurface(
        modifier = modifier.fillMaxWidth().height(SyncDimens.MiniPlayerHeight),
        shape = RoundedCornerShape(32.dp),
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .height(SyncDimens.MiniPlayerHeight)
                .clickable(role = Role.Button, onClick = onClick)
                .padding(start = 10.dp, end = 6.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            ArtworkPlaceholder(seed = track.id.hashCode(), modifier = Modifier.size(44.dp), cornerRadius = 22.dp)
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = track.title,
                    style = MaterialTheme.typography.bodyMedium,
                    color = colors.labelPrimary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
                Text(
                    text = track.artist,
                    style = MaterialTheme.typography.bodySmall,
                    color = colors.labelSecondary,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis,
                )
            }
            MiniPlayerButton(
                onClick = onPlayPause,
                icon = if (state.isPlaying) SyncIcons.Pause else SyncIcons.Play,
                description = stringResource(if (state.isPlaying) R.string.action_pause else R.string.action_play),
            )
            MiniPlayerButton(
                onClick = onNext,
                icon = SyncIcons.Forward,
                description = stringResource(R.string.action_next),
            )
        }
    }
}

@Composable
private fun MiniPlayerButton(onClick: () -> Unit, icon: ImageVector, description: String) {
    Box(
        modifier = Modifier.size(44.dp).clickable(role = Role.Button, onClick = onClick),
        contentAlignment = Alignment.Center,
    ) {
        SyncIcon(icon = icon, contentDescription = description, size = 26.dp)
    }
}
