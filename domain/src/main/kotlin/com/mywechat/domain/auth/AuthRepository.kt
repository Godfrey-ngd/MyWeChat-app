package com.mywechat.domain.auth

import kotlinx.coroutines.flow.StateFlow

/**
 * Repository interface for authentication operations.
 * Implementations handle token storage, refresh, and API calls.
 */
interface AuthRepository {
    /** Observable authentication state. */
    val authState: StateFlow<AuthState>

    /** Register a new account. Returns userId on success. */
    suspend fun register(username: String, password: String): Result<String>

    /** Login with credentials. Returns session info on success. */
    suspend fun login(username: String, password: String, deviceId: String): Result<AuthState.Authenticated>

    /** Attempt silent refresh using stored refresh token. */
    suspend fun silentRefresh(): Result<AuthState.Authenticated>

    /** Logout and clear local session. */
    suspend fun logout()
}
