package com.okuloj.baseandroid.data.remote

import com.okuloj.baseandroid.data.remote.model.LessonDto
import retrofit2.http.GET

interface ApiService {
    @GET("api/lessons.json")
    suspend fun getLessons(): List<LessonDto>
}
