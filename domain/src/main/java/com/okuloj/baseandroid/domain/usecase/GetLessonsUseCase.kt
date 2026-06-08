package com.okuloj.baseandroid.domain.usecase

import com.okuloj.baseandroid.domain.repository.LessonRepository

class GetLessonsUseCase(private val repository: LessonRepository) {
    suspend operator fun invoke() = repository.getLessons()
}
