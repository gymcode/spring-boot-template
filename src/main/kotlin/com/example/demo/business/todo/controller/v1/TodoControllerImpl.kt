package com.example.demo.business.todo.controller.v1

import com.example.demo.base.common.response.ApiResponse
import com.example.demo.base.common.response.PagedData
import com.example.demo.business.todo.dto.CreateTodoRequest
import com.example.demo.business.todo.dto.TodoFilterRequest
import com.example.demo.business.todo.dto.ViewTodoPayload
import com.example.demo.business.todo.service.TodoService
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.RestController

@RestController
class TodoControllerImpl: TodoController {

    @Autowired
    lateinit var todoService: TodoService

    override fun createTodo(createTodoRequest: CreateTodoRequest): ResponseEntity<ApiResponse<ViewTodoPayload>> {
        val todoResponse = this.todoService.createTodo(createTodoRequest)

        val httpStatus: Int = todoResponse.statusCode!!

        return ResponseEntity.status(HttpStatus.valueOf(httpStatus)).body(todoResponse)
    }

    override fun getTodo(todoId: String): ResponseEntity<ApiResponse<ViewTodoPayload>> {
        val todoResponse = this.todoService.getTodo(todoId)
        val httpStatus: Int = todoResponse.statusCode!!

        return ResponseEntity.status(HttpStatus.valueOf(httpStatus)).body(todoResponse)
    }

    override fun listTodo(filterRequest: TodoFilterRequest): ResponseEntity<ApiResponse<PagedData<ViewTodoPayload>>> {
        val todoResponse = this.todoService.listTodo(filterRequest)

        val httpStatus: Int = todoResponse.statusCode!!

        return ResponseEntity.status(HttpStatus.valueOf(httpStatus)).body(todoResponse)

    }

    override fun patchTodo(todoId: String) {
        TODO("Not yet implemented")
    }

    override fun deleteTodo(todoId: String) {
        TODO("Not yet implemented")
    }
}