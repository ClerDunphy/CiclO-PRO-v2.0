package com.clara.ciclo.data.auth

import com.clara.ciclo.domain.model.User
import javax.inject.Inject

/**
 * Service wrapper for Supabase Auth operations.
 * Handles direct communication with Supabase Auth SDK.
 */
class SupabaseAuthService @Inject constructor(
    // TODO: Inject SupabaseClient when configuring Supabase
) {

    /**
     * Initiates Google sign-in flow via Supabase Auth.
     */
    suspend fun signInWithGoogle(): User {
        // TODO: Implement Supabase Google OAuth sign-in
        throw NotImplementedError("Supabase Google sign-in not yet implemented")
    }

    /**
     * Signs out the current user.
     */
    suspend fun signOut() {
        // TODO: Implement Supabase sign-out
        throw NotImplementedError("Supabase sign-out not yet implemented")
    }

    /**
     * Retrieves the currently authenticated user, if any.
     */
    suspend fun getCurrentUser(): User? {
        // TODO: Implement current user retrieval from Supabase session
        return null
    }

    /**
     * Checks if a valid session exists.
     */
    suspend fun isAuthenticated(): Boolean {
        // TODO: Check Supabase session validity
        return false
    }
}
