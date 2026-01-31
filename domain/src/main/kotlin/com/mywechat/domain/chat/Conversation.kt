package com.mywechat.domain.chat

/**
 * Represents a single chat conversation (1:1).
 */
data class Conversation(
    val conversationId: String,
    val peerUserId: String,
    val lastMessageAt: String? = null,
    val lastMessageBody: String? = null,
    val lastMessageFrom: String? = null,
)
