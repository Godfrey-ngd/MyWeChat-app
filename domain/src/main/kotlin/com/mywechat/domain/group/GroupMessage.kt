package com.mywechat.domain.group

/**
 * Represents a group message.
 */
data class GroupMessage(
    val messageId: String,
    val groupId: String,
    val fromUserId: String,
    val body: String,
    val createdAt: String,
    val seq: Long,
)
