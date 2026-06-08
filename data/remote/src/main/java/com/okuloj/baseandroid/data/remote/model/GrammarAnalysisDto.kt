package com.okuloj.baseandroid.data.remote.model

import com.google.gson.annotations.SerializedName

data class GrammarAnalysisDto(
    @SerializedName("sentence")
    val sentence: String,
    @SerializedName("components")
    val components: List<SentenceComponentDto>
)

