package com.okuloj.baseandroid.core.network

import okhttp3.OkHttpClient
import okhttp3.logging.HttpLoggingInterceptor

object OkHttpClientFactory {
    fun create(config: NetworkConfig): OkHttpClient = OkHttpClient
        .Builder()
        .apply {
            if (config.enableHttpLogging) {
                addInterceptor(
                    HttpLoggingInterceptor().setLevel(HttpLoggingInterceptor.Level.BODY)
                )
            }
        }.build()
}
