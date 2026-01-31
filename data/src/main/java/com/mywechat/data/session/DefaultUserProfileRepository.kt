package com.mywechat.data.session

import com.mywechat.domain.user.UserProfile
import com.mywechat.domain.user.UserProfileRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import java.util.UUID

/**
 * Temporary in-memory repository so the UI layer can be exercised before
 * networking/storage implementations are available.
 */
class DefaultUserProfileRepository(
    seedProfile: UserProfile = UserProfile(
        id = UUID.randomUUID().toString(),
        displayName = "WeChat Explorer",
        avatarUrl = null,
    ),
) : UserProfileRepository {

    private val profileState = MutableStateFlow(seedProfile)

    override val currentProfile: StateFlow<UserProfile> = profileState.asStateFlow()

    fun updateDisplayName(newName: String) {
        if (newName.isBlank()) return
        profileState.value = profileState.value.copy(displayName = newName.trim())
    }
}
