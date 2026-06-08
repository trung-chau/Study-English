package com.okuloj.baseandroid.core.network

data class NetworkConfig(val baseUrl: String = BASE_URL, val enableHttpLogging: Boolean) {
    companion object {
        const val BASE_URL = "https://example.com/"
    }
}
