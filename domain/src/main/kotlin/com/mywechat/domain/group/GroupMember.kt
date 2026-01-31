package com.mywechat.domain.group

/**
 * Represents a group member.
 */
data class GroupMember(
    val userId: String,
    val role: GroupRole,
    val createdAt: String,
)

enum class GroupRole {
    OWNER,
    MEMBER,
}
