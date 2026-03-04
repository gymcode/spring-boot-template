package com.example.demo.business.todo.dto

import com.example.demo.business.todo.enum.TodoType
import com.example.demo.business.todo.validation.ValidTodoType
import jakarta.validation.constraints.NotEmpty

data class CreateTodoRequest (
    @field:NotEmpty( message = "Name must not be empty")
    var name: String = "",

    @field:NotEmpty(message = "Description must not be empty")
    var description: String = "",

    @field:ValidTodoType
    var type: TodoType? = null
)