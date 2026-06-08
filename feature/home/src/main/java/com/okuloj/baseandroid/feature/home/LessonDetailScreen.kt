package com.okuloj.baseandroid.feature.home

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.AssistChip
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.okuloj.baseandroid.core.media.AudioPlaybackState
import com.okuloj.baseandroid.domain.model.GrammarAnalysis
import com.okuloj.baseandroid.domain.model.Lesson
import com.okuloj.baseandroid.domain.model.SentenceComponent

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LessonDetailScreen(
    uiState: LessonListUiState,
    audioPlaybackState: AudioPlaybackState,
    lessonId: Int,
    onBackClick: () -> Unit,
    onRetryClick: () -> Unit,
    onPlayPauseClick: (Lesson) -> Unit,
    onSeekChanged: (Long) -> Unit
) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text(text = "Lesson detail") },
                navigationIcon = {
                    TextButton(onClick = onBackClick) {
                        Text(text = "Back")
                    }
                }
            )
        }
    ) { innerPadding ->
        when (uiState) {
            LessonListUiState.Loading -> LoadingContent(modifier = Modifier.padding(innerPadding))
            is LessonListUiState.Error ->
                ErrorContent(
                    message = uiState.message,
                    onRetryClick = onRetryClick,
                    modifier = Modifier.padding(innerPadding)
                )

            is LessonListUiState.Success -> {
                val lesson = uiState.lessons.firstOrNull { it.id == lessonId }
                if (lesson == null) {
                    ErrorContent(
                        message = "Lesson not found",
                        onRetryClick = onRetryClick,
                        modifier = Modifier.padding(innerPadding)
                    )
                } else {
                    LessonDetailContent(
                        lesson = lesson,
                        audioPlaybackState = audioPlaybackState,
                        onPlayPauseClick = onPlayPauseClick,
                        onSeekChanged = onSeekChanged,
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
private fun LessonDetailContent(
    lesson: Lesson,
    audioPlaybackState: AudioPlaybackState,
    onPlayPauseClick: (Lesson) -> Unit,
    onSeekChanged: (Long) -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier =
        modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {
        Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(
                text = lesson.title,
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.SemiBold
            )
            Text(
                text = lesson.level,
                style = MaterialTheme.typography.labelLarge,
                color = MaterialTheme.colorScheme.primary
            )
        }

        AudioControls(
            playbackState = audioPlaybackState,
            onPlayPauseClick = { onPlayPauseClick(lesson) },
            onSeekChanged = onSeekChanged
        )

        SectionCard(title = "Transcript") {
            Text(
                text = lesson.fullText,
                style = MaterialTheme.typography.bodyLarge
            )
        }

        lesson.grammarAnalysis.forEach { analysis ->
            GrammarAnalysisCard(analysis = analysis)
        }
    }
}

@Composable
private fun AudioControls(
    playbackState: AudioPlaybackState,
    onPlayPauseClick: () -> Unit,
    onSeekChanged: (Long) -> Unit
) {
    val canSeek =
        playbackState is AudioPlaybackState.Playing ||
            playbackState is AudioPlaybackState.Paused ||
            playbackState is AudioPlaybackState.Buffering
    val positionMs = playbackState.positionMs()
    val durationMs = playbackState.durationMs()
    val isBusy =
        playbackState is AudioPlaybackState.Connecting ||
            playbackState is AudioPlaybackState.Buffering
    val isPlaying = playbackState is AudioPlaybackState.Playing
    var sliderPosition by remember { mutableFloatStateOf(0f) }

    LaunchedEffect(positionMs, durationMs) {
        sliderPosition = positionMs.coerceIn(0L, durationMs).toFloat()
    }

    Card(
        colors =
        CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.secondaryContainer
        )
    ) {
        Column(
            modifier =
            Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Column {
                    Text(
                        text = "Audio",
                        style = MaterialTheme.typography.titleMedium
                    )
                    Text(
                        text = playbackState.label(),
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer
                    )
                }
                Button(
                    enabled = !isBusy,
                    onClick = onPlayPauseClick
                ) {
                    Text(text = if (isPlaying) "Pause" else "Play")
                }
            }

            Slider(
                enabled = canSeek && durationMs > 0L,
                value = sliderPosition.coerceIn(0f, durationMs.toFloat()),
                onValueChange = { value ->
                    sliderPosition = value
                },
                onValueChangeFinished = {
                    onSeekChanged(sliderPosition.toLong())
                },
                valueRange = 0f..durationMs.coerceAtLeast(1L).toFloat()
            )
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween
            ) {
                Text(text = positionMs.formatDuration())
                Text(text = durationMs.formatDuration())
            }
        }
    }
}

private fun AudioPlaybackState.positionMs(): Long = when (this) {
    is AudioPlaybackState.Buffering -> positionMs
    is AudioPlaybackState.Paused -> positionMs
    is AudioPlaybackState.Playing -> positionMs
    AudioPlaybackState.Connecting,
    is AudioPlaybackState.Error,
    AudioPlaybackState.Idle -> 0L
}

private fun AudioPlaybackState.durationMs(): Long = when (this) {
    is AudioPlaybackState.Buffering -> durationMs
    is AudioPlaybackState.Paused -> durationMs
    is AudioPlaybackState.Playing -> durationMs
    AudioPlaybackState.Connecting,
    is AudioPlaybackState.Error,
    AudioPlaybackState.Idle -> 0L
}

private fun AudioPlaybackState.label(): String = when (this) {
    is AudioPlaybackState.Buffering -> "Buffering"
    AudioPlaybackState.Connecting -> "Connecting"
    is AudioPlaybackState.Error -> message
    AudioPlaybackState.Idle -> "Ready"
    is AudioPlaybackState.Paused -> "Paused"
    is AudioPlaybackState.Playing -> "Playing"
}

private fun Long.formatDuration(): String {
    val totalSeconds = this / 1_000L
    val minutes = totalSeconds / 60L
    val seconds = totalSeconds % 60L
    return "$minutes:${seconds.toString().padStart(2, '0')}"
}

@Composable
private fun SectionCard(title: String, content: @Composable () -> Unit) {
    Card {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            content()
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GrammarAnalysisCard(analysis: GrammarAnalysis) {
    SectionCard(title = analysis.sentence) {
        FlowRow(
            horizontalArrangement = Arrangement.spacedBy(8.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            analysis.components.forEach { component ->
                SentenceComponentChip(component = component)
            }
        }
    }
}

@Composable
private fun SentenceComponentChip(component: SentenceComponent) {
    AssistChip(
        onClick = {},
        label = {
            Column {
                Text(
                    text = component.word,
                    fontWeight = FontWeight.SemiBold
                )
                Text(text = "${component.type} - ${component.role}")
            }
        }
    )
}
