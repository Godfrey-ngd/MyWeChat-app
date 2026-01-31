package com.mywechat.domain.user

/** Domain-level representation of the signed-in user. */
data class UserProfile(
    val id: String,
    val displayName: String,
    val avatarUrl: String? = null,
)
