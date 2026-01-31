package com.mywechat.domain.moments

/**
 * Represents a comment on a moment.
 */
data class MomentComment(
    val commentId: String,
    val momentId: String,
    val authorUserId: String,
    val text: String,
    val createdAt: String,
)
