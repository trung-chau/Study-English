package com.okuloj.baseandroid.feature.home

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.okuloj.baseandroid.domain.repository.LessonRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

@HiltViewModel
class LessonViewModel
@Inject
constructor(
    private val lessonRepository: LessonRepository
) : ViewModel() {
    private val _uiState = MutableStateFlow<LessonListUiState>(LessonListUiState.Loading)
    val uiState: StateFlow<LessonListUiState> = _uiState.asStateFlow()

    init {
        loadLessons()
    }

    fun loadLessons() {
        viewModelScope.launch {
            _uiState.value = LessonListUiState.Loading
            _uiState.value =
                runCatching { lessonRepository.getLessons() }
                    .fold(
                        onSuccess = { lessons -> LessonListUiState.Success(lessons) },
                        onFailure = { throwable ->
                            LessonListUiState.Error(
                                throwable.message ?: "Unable to load lessons"
                            )
                        }
                    )
        }
    }
}

