package com.mywechat.domain.auth

/**
 * Represents the current authentication state.
 */
sealed interface AuthState {
    /** Not authenticated, should show login/register. */
    data object NotAuthenticated : AuthState

    /** Authentication check in progress (e.g., silent refresh). */
    data object Loading : AuthState

    /** Successfully authenticated with session info. */
    data class Authenticated(
        val userId: String,
        val sessionId: String,
        val accessToken: String,
    ) : AuthState
}
