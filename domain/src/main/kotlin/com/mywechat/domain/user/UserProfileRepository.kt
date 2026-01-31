package com.mywechat.domain.user

import kotlinx.coroutines.flow.StateFlow

/** Provides a reactive view of the authenticated user profile. */
interface UserProfileRepository {
    val currentProfile: StateFlow<UserProfile>
}
