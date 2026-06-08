package com.okuloj.baseandroid.data.repository

import com.okuloj.baseandroid.domain.model.Session
import com.okuloj.baseandroid.domain.repository.SessionRepository
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf

@Singleton
class DefaultSessionRepository
@Inject
constructor() : SessionRepository {
    override fun observeSession(): Flow<Session?> = flowOf(null)
}
