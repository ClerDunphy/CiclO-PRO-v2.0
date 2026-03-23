package com.clara.ciclo.domain.repository

import com.clara.ciclo.domain.model.User
import com.clara.ciclo.core.utils.Result

/**
 * Repository interface for authentication operations.
 * Implementations should connect to the auth provider (Supabase Auth).
 */
interface AuthRepository {
    suspend fun loginWithGoogle(): Result<User>
    suspend fun logout(): Result<Unit>
    suspend fun getCurrentUser(): Result<User?>
    suspend fun isLoggedIn(): Boolean
}
