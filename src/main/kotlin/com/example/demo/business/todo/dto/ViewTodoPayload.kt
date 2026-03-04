package com.example.demo.business.todo.dto

import com.example.demo.business.todo.enum.TodoType
import java.time.LocalDateTime

data class ViewTodoPayload (
    val id: String? = null,
    val name: String? = null,
    val description: String? = null,
    val type: TodoType? = null,
    val createdAt: LocalDateTime? = null,
    val updatedAt: LocalDateTime? = null
)