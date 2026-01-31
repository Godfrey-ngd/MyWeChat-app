package com.mywechat.domain.chat

/**
 * Represents a single chat message.
 */
data class ChatMessage(
    val messageId: String,
    val conversationId: String,
    val fromUserId: String,
    val toUserId: String,
    val body: String,
    val createdAt: String,
    val seq: Long,
)
