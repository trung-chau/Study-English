package com.okuloj.baseandroid.core.media

sealed interface AudioPlaybackState {
    data object Idle : AudioPlaybackState

    data object Connecting : AudioPlaybackState

    data class Buffering(
        val positionMs: Long,
        val durationMs: Long
    ) : AudioPlaybackState

    data class Playing(
        val positionMs: Long,
        val durationMs: Long
    ) : AudioPlaybackState

    data class Paused(
        val positionMs: Long,
        val durationMs: Long
    ) : AudioPlaybackState

    data class Error(val message: String) : AudioPlaybackState
}

