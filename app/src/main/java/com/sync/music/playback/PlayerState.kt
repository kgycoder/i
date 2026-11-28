package com.sync.music.playback

import androidx.compose.runtime.Immutable

@Immutable
data class TrackUi(
    val id: String,
    val title: String,
    val artist: String,
    val artworkUrl: String? = null,
)

@Immutable
data class PlayerUiState(
    val currentTrack: TrackUi? = null,
    val isPlaying: Boolean = false,
)

sealed interface PlayerEvent {
    data object TogglePlayPause : PlayerEvent
    data object SkipNext : PlayerEvent
}
