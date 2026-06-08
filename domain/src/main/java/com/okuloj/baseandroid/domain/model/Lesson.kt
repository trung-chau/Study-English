package com.okuloj.baseandroid.domain.model

data class Lesson(
    val id: Int,
    val title: String,
    val level: String,
    val audioFile: String,
    val fullAudioUrl: String,
    val fullText: String,
    val grammarAnalysis: List<GrammarAnalysis>
)

