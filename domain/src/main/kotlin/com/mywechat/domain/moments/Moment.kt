package com.mywechat.domain.moments

/**
 * Represents a moment (朋友圈动态).
 */
data class Moment(
    val momentId: String,
    val authorUserId: String,
    val text: String,
    val createdAt: String,
)
