package com.clara.ciclo.domain.usecase

import com.clara.ciclo.domain.repository.AuthRepository
import com.clara.ciclo.core.utils.Result
import javax.inject.Inject

/**
 * Use case for logging out the current user.
 */
class LogoutUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Result<Unit> {
        return authRepository.logout()
    }
}
