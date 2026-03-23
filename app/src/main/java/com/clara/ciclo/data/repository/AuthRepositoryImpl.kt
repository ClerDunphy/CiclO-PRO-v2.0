package com.clara.ciclo.data.repository

import com.clara.ciclo.core.utils.Result
import com.clara.ciclo.data.auth.SupabaseAuthService
import com.clara.ciclo.domain.model.User
import com.clara.ciclo.domain.repository.AuthRepository
import javax.inject.Inject

/**
 * Implementation of [AuthRepository] using Supabase Auth.
 */
class AuthRepositoryImpl @Inject constructor(
    private val authService: SupabaseAuthService
) : AuthRepository {

    override suspend fun loginWithGoogle(): Result<User> {
        return try {
            val user = authService.signInWithGoogle()
            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun logout(): Result<Unit> {
        return try {
            authService.signOut()
            Result.Success(Unit)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun getCurrentUser(): Result<User?> {
        return try {
            val user = authService.getCurrentUser()
            Result.Success(user)
        } catch (e: Exception) {
            Result.Error(e)
        }
    }

    override suspend fun isLoggedIn(): Boolean {
        return authService.isAuthenticated()
    }
}
