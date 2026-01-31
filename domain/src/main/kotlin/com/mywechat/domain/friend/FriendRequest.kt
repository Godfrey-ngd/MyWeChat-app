package com.mywechat.domain.friend

/**
 * Represents a pending friend request.
 */
data class FriendRequest(
    val requestId: String,
    val fromUserId: String,
    val toUserId: String,
    val status: FriendRequestStatus,
    val createdAt: String,
    val updatedAt: String,
)

enum class FriendRequestStatus {
    PENDING,
    ACCEPTED,
    REJECTED,
    CANCELED,
}
