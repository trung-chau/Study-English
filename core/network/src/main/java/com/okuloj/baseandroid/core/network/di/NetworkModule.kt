package com.okuloj.baseandroid.core.network.di

import com.okuloj.baseandroid.core.network.BuildConfig
import com.okuloj.baseandroid.core.network.NetworkConfig
import com.okuloj.baseandroid.core.network.OkHttpClientFactory
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory

@Module
@InstallIn(SingletonComponent::class)
object NetworkModule {
    @Provides
    @Singleton
    fun provideNetworkConfig(): NetworkConfig = NetworkConfig(enableHttpLogging = BuildConfig.DEBUG)

    @Provides
    @Singleton
    fun provideOkHttpClient(config: NetworkConfig): OkHttpClient =
        OkHttpClientFactory.create(config)

    @Provides
    @Singleton
    fun provideRetrofit(config: NetworkConfig, okHttpClient: OkHttpClient): Retrofit = Retrofit
        .Builder()
        .baseUrl(config.baseUrl)
        .client(okHttpClient)
        .addConverterFactory(GsonConverterFactory.create())
        .build()
}
