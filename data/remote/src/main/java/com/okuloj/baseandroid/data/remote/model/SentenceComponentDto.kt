package com.okuloj.baseandroid.data.remote.model

import com.google.gson.annotations.SerializedName

data class SentenceComponentDto(
    @SerializedName("word")
    val word: String,
    @SerializedName("type")
    val type: String,
    @SerializedName("role")
    val role: String
)
