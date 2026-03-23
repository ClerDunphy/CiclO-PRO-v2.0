package com.clara.ciclo.core.utils

/**
 * Maps exceptions to user-friendly error messages.
 * Centralized error handling for consistent UX.
 */
object ErrorMapper {

    fun mapToMessage(throwable: Throwable): String {
        return when (throwable) {
            is java.net.UnknownHostException -> "No internet connection. Please try again."
            is java.net.SocketTimeoutException -> "Connection timed out. Please try again."
            is IllegalArgumentException -> "Invalid input: ${throwable.message}"
            else -> throwable.message ?: "An unexpected error occurred."
        }
    }
}
