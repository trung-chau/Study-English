package com.okuloj.baseandroid.feature.home

import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel

@Composable
fun LessonListRoute(
    onLessonClick: (Int) -> Unit,
    viewModel: LessonViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()

    LessonListScreen(
        uiState = uiState,
        onLessonClick = onLessonClick,
        onRetryClick = viewModel::loadLessons
    )
}

@Composable
fun LessonDetailRoute(
    lessonId: Int,
    onBackClick: () -> Unit,
    viewModel: LessonViewModel = hiltViewModel()
) {
    val uiState by viewModel.uiState.collectAsState()
    val audioPlaybackState by viewModel.audioPlaybackState.collectAsState()

    LessonDetailScreen(
        uiState = uiState,
        audioPlaybackState = audioPlaybackState,
        lessonId = lessonId,
        onBackClick = onBackClick,
        onRetryClick = viewModel::loadLessons,
        onPlayPauseClick = viewModel::onPlayPauseClick,
        onSeekChanged = viewModel::onSeekChanged
    )
}
