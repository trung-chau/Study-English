package com.okuloj.baseandroid.feature.home

import com.okuloj.baseandroid.domain.model.Lesson

sealed interface LessonListUiState {
    data object Loading : LessonListUiState

    data class Success(val lessons: List<Lesson>) : LessonListUiState

    data class Error(val message: String) : LessonListUiState
}

