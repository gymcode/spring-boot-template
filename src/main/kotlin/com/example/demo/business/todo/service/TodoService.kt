package com.example.demo.business.todo.service

import com.example.demo.base.common.response.ApiResponse
import com.example.demo.base.common.response.PagedData
import com.example.demo.business.todo.dto.CreateTodoRequest
import com.example.demo.business.todo.dto.TodoFilterRequest
import com.example.demo.business.todo.dto.ViewTodoPayload

interface TodoService {

    fun createTodo(createTodoRequest: CreateTodoRequest): ApiResponse<ViewTodoPayload>

    fun getTodo(todoId: String): ApiResponse<ViewTodoPayload>

    fun listTodo(filterRequest: TodoFilterRequest): ApiResponse<PagedData<ViewTodoPayload>>

    fun patchTodo(todoId: String)

    fun deleteTodo(todoId: String)
}