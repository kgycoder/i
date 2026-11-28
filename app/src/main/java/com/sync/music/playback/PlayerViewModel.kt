package com.sync.music.playback

import androidx.lifecycle.ViewModel
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update

/**
 * Stage 1: 정적 샘플 상태만 제공한다. 단방향 데이터 흐름(State 아래로, Event 위로)의 틀이며,
 * Stage 2 에서 Media3 세션의 실제 재생 상태로 교체한다.
 */
@HiltViewModel
class PlayerViewModel @Inject constructor() : ViewModel() {

    private val _uiState = MutableStateFlow(
        PlayerUiState(
            currentTrack = TrackUi(id = "sample", title = "샘플 트랙", artist = "SYNC"),
            isPlaying = false,
        ),
    )
    val uiState: StateFlow<PlayerUiState> = _uiState.asStateFlow()

    fun onEvent(event: PlayerEvent) {
        when (event) {
            PlayerEvent.TogglePlayPause -> _uiState.update { it.copy(isPlaying = !it.isPlaying) }
            PlayerEvent.SkipNext -> Unit // Stage 2
        }
    }
}
