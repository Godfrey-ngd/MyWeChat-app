package com.mywechat.domain.common

/**
 * Generic paginated response wrapper.
 */
data class PaginatedResult<T>(
    val items: List<T>,
    val nextCursor: String? = null,
)
