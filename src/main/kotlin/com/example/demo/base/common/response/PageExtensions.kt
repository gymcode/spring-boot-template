package com.example.demo.base.common.response

import org.springframework.data.domain.Page

fun <T : Any> Page<T>.toPagedData(): PagedData<T> {
    return PagedData(
        content = this.content,
        pagination = PaginationMeta(
            currentPage = this.number,
            pageSize = this.size,
            totalElements = this.totalElements,
            totalPages = this.totalPages,
            isFirst = this.isFirst,
            isLast = this.isLast,
            hasNext = this.hasNext(),
            hasPrevious = this.hasPrevious()
        )
    )
}