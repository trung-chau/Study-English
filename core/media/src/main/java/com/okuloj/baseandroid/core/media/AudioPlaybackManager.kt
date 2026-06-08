package com.okuloj.baseandroid.core.media

import android.content.ComponentName
import android.content.Context
import androidx.core.content.ContextCompat
import androidx.media3.common.MediaItem
import androidx.media3.common.MediaMetadata
import androidx.media3.common.PlaybackException
import androidx.media3.common.Player
import androidx.media3.session.MediaController
import androidx.media3.session.SessionToken
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.Job
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.isActive
import kotlinx.coroutines.launch
import kotlinx.coroutines.suspendCancellableCoroutine
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

@Singleton
class AudioPlaybackManager
@Inject
constructor(
    @param:ApplicationContext private val context: Context
) {
    private val scope = CoroutineScope(SupervisorJob() + Dispatchers.Main.immediate)
    private val _playbackState = MutableStateFlow<AudioPlaybackState>(AudioPlaybackState.Idle)
    val playbackState: StateFlow<AudioPlaybackState> = _playbackState.asStateFlow()

    private var controllerFuture: com.google.common.util.concurrent.ListenableFuture<MediaController>? = null
    private var controller: MediaController? = null
    private var progressJob: Job? = null

    private val listener =
        object : Player.Listener {
            override fun onPlaybackStateChanged(playbackState: Int) {
                updatePlaybackState()
            }

            override fun onIsPlayingChanged(isPlaying: Boolean) {
                updatePlaybackState()
            }

            override fun onPlayerError(error: PlaybackException) {
                stopProgressUpdates()
                _playbackState.value =
                    AudioPlaybackState.Error(error.message ?: "Audio playback failed")
            }
        }

    suspend fun play(
        audioUrl: String,
        title: String
    ) {
        val mediaController = awaitController()
        val currentUri = mediaController.currentMediaItem?.localConfiguration?.uri?.toString()

        if (currentUri != audioUrl) {
            mediaController.setMediaItem(
                MediaItem
                    .Builder()
                    .setUri(audioUrl)
                    .setMediaMetadata(
                        MediaMetadata
                            .Builder()
                            .setTitle(title)
                            .build()
                    ).build()
            )
            mediaController.prepare()
        }

        mediaController.play()
        updatePlaybackState()
    }

    suspend fun togglePlayPause(
        audioUrl: String,
        title: String
    ) {
        val mediaController = awaitController()
        val currentUri = mediaController.currentMediaItem?.localConfiguration?.uri?.toString()

        if (currentUri != audioUrl) {
            play(audioUrl = audioUrl, title = title)
            return
        }

        if (mediaController.isPlaying) {
            mediaController.pause()
        } else {
            mediaController.play()
        }
        updatePlaybackState()
    }

    suspend fun seekTo(positionMs: Long) {
        awaitController().seekTo(positionMs)
        updatePlaybackState()
    }

    fun releaseController() {
        stopProgressUpdates()
        controller?.removeListener(listener)
        controller = null
        controllerFuture?.let { future ->
            MediaController.releaseFuture(future)
        }
        controllerFuture = null
        _playbackState.value = AudioPlaybackState.Idle
    }

    private suspend fun awaitController(): MediaController {
        controller?.let { return it }

        _playbackState.value = AudioPlaybackState.Connecting
        val token = SessionToken(context, ComponentName(context, AudioPlayerService::class.java))
        val future = MediaController.Builder(context, token).buildAsync()
        controllerFuture = future

        return suspendCancellableCoroutine { continuation ->
            future.addListener(
                {
                    runCatching { future.get() }
                        .onSuccess { mediaController ->
                            controller = mediaController
                            mediaController.addListener(listener)
                            updatePlaybackState()
                            continuation.resume(mediaController)
                        }.onFailure { throwable ->
                            _playbackState.value =
                                AudioPlaybackState.Error(
                                    throwable.message ?: "Unable to connect audio controller"
                                )
                            continuation.resumeWithException(throwable)
                        }
                },
                ContextCompat.getMainExecutor(context)
            )

            continuation.invokeOnCancellation {
                MediaController.releaseFuture(future)
            }
        }
    }

    private fun updatePlaybackState() {
        val mediaController = controller ?: return
        val positionMs = mediaController.currentPosition.coerceAtLeast(0L)
        val durationMs = mediaController.duration.takeIf { it > 0 } ?: 0L

        _playbackState.value =
            when {
                mediaController.playbackState == Player.STATE_BUFFERING ->
                    AudioPlaybackState.Buffering(positionMs = positionMs, durationMs = durationMs)

                mediaController.isPlaying ->
                    AudioPlaybackState.Playing(positionMs = positionMs, durationMs = durationMs)

                else ->
                    AudioPlaybackState.Paused(positionMs = positionMs, durationMs = durationMs)
            }

        if (mediaController.isPlaying) {
            startProgressUpdates()
        } else {
            stopProgressUpdates()
        }
    }

    private fun startProgressUpdates() {
        if (progressJob?.isActive == true) return

        progressJob =
            scope.launch {
                while (isActive) {
                    delay(1_000L)
                    updatePlaybackState()
                }
            }
    }

    private fun stopProgressUpdates() {
        progressJob?.cancel()
        progressJob = null
    }
}
