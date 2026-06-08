package com.okuloj.baseandroid.domain.repository

import com.okuloj.baseandroid.domain.model.Session
import kotlinx.coroutines.flow.Flow

interface SessionRepository {
    fun observeSession(): Flow<Session?>
}
