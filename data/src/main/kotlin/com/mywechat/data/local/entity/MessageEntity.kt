package com.mywechat.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

/**
 * Room entity for caching chat messages locally.
 */
@Entity(
    tableName = "messages",
    indices = [Index(value = ["conversationId"])]
)
data class MessageEntity(
    @PrimaryKey
    val messageId: String,
    val conversationId: String,
    val senderUserId: String,
    val recipientUserId: String,
    val text: String,
    val createdAt: String
)
