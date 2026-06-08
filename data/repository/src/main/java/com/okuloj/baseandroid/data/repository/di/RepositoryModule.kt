package com.okuloj.baseandroid.data.repository.di

import com.okuloj.baseandroid.data.repository.DefaultLessonRepository
import com.okuloj.baseandroid.data.repository.DefaultSessionRepository
import com.okuloj.baseandroid.domain.repository.LessonRepository
import com.okuloj.baseandroid.domain.repository.SessionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
interface RepositoryModule {
    @Binds
    @Singleton
    fun bindLessonRepository(repository: DefaultLessonRepository): LessonRepository

    @Binds
    @Singleton
    fun bindSessionRepository(repository: DefaultSessionRepository): SessionRepository
}
