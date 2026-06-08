package com.okuloj.baseandroid.data.repository

import com.okuloj.baseandroid.core.network.NetworkConfig
import com.okuloj.baseandroid.data.remote.ApiService
import com.okuloj.baseandroid.data.remote.model.GrammarAnalysisDto
import com.okuloj.baseandroid.data.remote.model.LessonDto
import com.okuloj.baseandroid.data.remote.model.SentenceComponentDto
import com.okuloj.baseandroid.domain.model.GrammarAnalysis
import com.okuloj.baseandroid.domain.model.Lesson
import com.okuloj.baseandroid.domain.model.SentenceComponent
import com.okuloj.baseandroid.domain.repository.LessonRepository
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class DefaultLessonRepository
@Inject
constructor(
    private val apiService: ApiService,
    private val networkConfig: NetworkConfig
) : LessonRepository {
    override suspend fun getLessons(): List<Lesson> =
        apiService.getLessons().map { lesson ->
            lesson.toDomain(baseUrl = networkConfig.baseUrl)
        }

    private fun LessonDto.toDomain(baseUrl: String): Lesson =
        Lesson(
            id = id,
            title = title,
            level = level,
            audioFile = audioFile,
            fullAudioUrl = buildFullAudioUrl(baseUrl = baseUrl, audioFile = audioFile),
            fullText = fullText,
            grammarAnalysis = grammarAnalysis.map { it.toDomain() }
        )

    private fun GrammarAnalysisDto.toDomain(): GrammarAnalysis =
        GrammarAnalysis(
            sentence = sentence,
            components = components.map { it.toDomain() }
        )

    private fun SentenceComponentDto.toDomain(): SentenceComponent =
        SentenceComponent(
            word = word,
            type = type,
            role = role
        )

    private fun buildFullAudioUrl(
        baseUrl: String,
        audioFile: String
    ): String = "${baseUrl.trimEnd('/')}/audio/${audioFile.trimStart('/')}"
}

