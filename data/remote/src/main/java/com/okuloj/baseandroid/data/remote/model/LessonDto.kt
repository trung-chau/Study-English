package com.okuloj.baseandroid.data.remote.model

import com.google.gson.annotations.SerializedName

data class LessonDto(
    @SerializedName("id")
    val id: Int,
    @SerializedName("title")
    val title: String,
    @SerializedName("level")
    val level: String,
    @SerializedName("audio_file")
    val audioFile: String,
    @SerializedName("full_text")
    val fullText: String,
    @SerializedName("grammar_analysis")
    val grammarAnalysis: List<GrammarAnalysisDto>
)

