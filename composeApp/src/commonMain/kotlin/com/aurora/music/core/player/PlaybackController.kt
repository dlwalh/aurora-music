package com.aurora.music.core.player

import com.aurora.music.core.model.Song
import kotlinx.coroutines.flow.StateFlow

/** Provider-neutral contract. Platform/provider implementations live outside common UI. */
interface PlaybackController {
    val state: StateFlow<PlaybackState>
    suspend fun play(song: Song)
    suspend fun pause()
    suspend fun resume()
    suspend fun seekTo(positionMs: Long)
    suspend fun stop()
}

data class PlaybackState(
    val currentSong: Song? = null,
    val isPlaying: Boolean = false,
    val positionMs: Long = 0L,
    val durationMs: Long = 0L,
    val queue: List<Song> = emptyList(),
)
