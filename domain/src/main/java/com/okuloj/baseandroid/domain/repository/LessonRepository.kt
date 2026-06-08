package com.okuloj.baseandroid.domain.repository

import com.okuloj.baseandroid.domain.model.Lesson

interface LessonRepository {
    suspend fun getLessons(): List<Lesson>
}

