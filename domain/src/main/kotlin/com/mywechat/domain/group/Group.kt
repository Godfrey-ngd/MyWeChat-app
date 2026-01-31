package com.mywechat.domain.group

/**
 * Represents a group chat.
 */
data class Group(
    val groupId: String,
    val name: String,
    val ownerUserId: String,
    val notice: String? = null,
    val createdAt: String,
    val updatedAt: String,
    val lastMessageAt: String? = null,
    val lastMessageBody: String? = null,
    val lastMessageFrom: String? = null,
)
