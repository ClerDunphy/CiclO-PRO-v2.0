package com.clara.ciclo.domain.usecase

import com.clara.ciclo.domain.model.User
import com.clara.ciclo.domain.repository.AuthRepository
import com.clara.ciclo.core.utils.Result
import javax.inject.Inject

/**
 * Use case for Google login.
 */
class LoginWithGoogleUseCase @Inject constructor(
    private val authRepository: AuthRepository
) {
    suspend operator fun invoke(): Result<User> {
        return authRepository.loginWithGoogle()
    }
}
