package com.okuloj.baseandroid.domain.model

data class GrammarAnalysis(
    val sentence: String,
    val components: List<SentenceComponent>
)

