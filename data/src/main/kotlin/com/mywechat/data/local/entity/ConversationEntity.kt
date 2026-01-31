package com.mywechat.data.local.entity

import androidx.room.Entity
import androidx.room.PrimaryKey

/**
 * Room entity for caching conversations locally.
 */
@Entity(tableName = "conversations")
data class ConversationEntity(
    @PrimaryKey
    val conversationId: String,
    val recipientUserId: String,
    val recipientNickname: String?,
    val lastMessageText: String?,
    val lastMessageAt: String?,
    val unreadCount: Int = 0,
    val updatedAt: String
)
