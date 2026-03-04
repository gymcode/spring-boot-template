package com.example.demo.business.todo.dto

import com.example.demo.business.todo.enum.TodoType
import jakarta.validation.constraints.NotEmpty

data class UpdateTodoRequest (
    @field:NotEmpty( message = "Name must not be empty")
    var name: String = "",

    @field:NotEmpty(message = "Description must not be empty")
    var description: String = "",

    var todoType: TodoType? = null
)