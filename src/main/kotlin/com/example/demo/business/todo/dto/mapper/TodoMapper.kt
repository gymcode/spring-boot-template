package com.example.demo.business.todo.dto.mapper

import com.example.demo.business.todo.dto.CreateTodoRequest
import com.example.demo.business.todo.dto.ViewTodoPayload
import com.example.demo.business.todo.repository.model.Todo

fun Todo.toTodoDto(): ViewTodoPayload = ViewTodoPayload(
    id = this.id,
    name = this.name,
    description = this.description,
    type = this.type,
    createdAt = this.createdAt,
    updatedAt = this.updatedAt
)

fun CreateTodoRequest.toTodo(): Todo = Todo().apply {
    name = this@toTodo.name
    description = this@toTodo.description
    type = this@toTodo.type!!
}