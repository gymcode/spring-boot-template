package com.example.demo.base.common.response

data class PagedData<T>(
    val content: List<T>,
    val pagination: PaginationMeta
)