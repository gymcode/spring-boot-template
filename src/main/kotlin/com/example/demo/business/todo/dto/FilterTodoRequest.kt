package com.example.demo.business.todo.dto

data class TodoFilterRequest(
    val name: String? = null,
    val description: String? = null,
    val search: String? = null,
    val page: Int = 0,
    val size: Int = 10,
    val sortBy: String = "createdAt",
    val sortDirection: String = "desc"
)