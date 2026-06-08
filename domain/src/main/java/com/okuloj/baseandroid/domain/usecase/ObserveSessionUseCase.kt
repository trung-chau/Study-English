package com.okuloj.baseandroid.domain.usecase

import com.okuloj.baseandroid.domain.repository.SessionRepository

class ObserveSessionUseCase(private val repository: SessionRepository) {
    operator fun invoke() = repository.observeSession()
}
