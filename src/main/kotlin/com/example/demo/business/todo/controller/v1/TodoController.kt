package com.example.demo.business.todo.controller.v1

import com.example.demo.base.common.response.ApiResponse
import com.example.demo.base.common.response.PagedData
import com.example.demo.business.todo.dto.CreateTodoRequest
import com.example.demo.business.todo.dto.TodoFilterRequest
import com.example.demo.business.todo.dto.ViewTodoPayload
import io.swagger.v3.oas.annotations.Operation
import io.swagger.v3.oas.annotations.Parameter
import io.swagger.v3.oas.annotations.tags.Tag
import jakarta.validation.Valid
import org.springdoc.core.annotations.ParameterObject
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.DeleteMapping
import org.springframework.web.bind.annotation.GetMapping
import org.springframework.web.bind.annotation.ModelAttribute
import org.springframework.web.bind.annotation.PatchMapping
import org.springframework.web.bind.annotation.PathVariable
import org.springframework.web.bind.annotation.PostMapping
import org.springframework.web.bind.annotation.RequestBody
import org.springframework.web.bind.annotation.RequestMapping
import io.swagger.v3.oas.annotations.responses.ApiResponse as SwaggerApiResponse

@RequestMapping("/api/v1/todos")
@Tag(name = "Todo", description = "Todo management endpoints")
interface TodoController {

    @PostMapping
    @Operation(
        summary = "Create a todo",
        description = "Creates a new todo item",
        responses = [
            SwaggerApiResponse(responseCode = "201", description = "Todo created successfully"),
            SwaggerApiResponse(responseCode = "400", description = "Invalid request body"),
            SwaggerApiResponse(responseCode = "500", description = "Internal server error")
        ]
    )
    fun createTodo(
        @Valid
        @RequestBody
        @io.swagger.v3.oas.annotations.parameters.RequestBody(
            description = "Todo creation request",
            required = true
        )
        createTodoRequest: CreateTodoRequest
    ): ResponseEntity<ApiResponse<ViewTodoPayload>>

    @GetMapping("/{todoId}")
    @Operation(
        summary = "Get a todo",
        description = "Retrieves a todo item by its ID",
        responses = [
            SwaggerApiResponse(responseCode = "200", description = "Todo retrieved successfully"),
            SwaggerApiResponse(responseCode = "404", description = "Todo not found"),
            SwaggerApiResponse(responseCode = "500", description = "Internal server error")
        ]
    )
    fun getTodo(
        @Parameter(description = "ID of the todo to retrieve", required = true)
        @PathVariable todoId: String
    ): ResponseEntity<ApiResponse<ViewTodoPayload>>

    @GetMapping
    @Operation(
        summary = "List todos",
        description = "Retrieves a paginated list of todos with optional filters",
        responses = [
            SwaggerApiResponse(responseCode = "200", description = "Todos retrieved successfully"),
            SwaggerApiResponse(responseCode = "500", description = "Internal server error")
        ]
    )
    fun listTodo(
        @ParameterObject
        @ModelAttribute filterRequest: TodoFilterRequest
    ): ResponseEntity<ApiResponse<PagedData<ViewTodoPayload>>>

    @PatchMapping("/{id}")
    @Operation(
        summary = "Update a todo",
        description = "Partially updates a todo item",
        responses = [
            SwaggerApiResponse(responseCode = "200", description = "Todo updated successfully"),
            SwaggerApiResponse(responseCode = "404", description = "Todo not found"),
            SwaggerApiResponse(responseCode = "400", description = "Invalid request body"),
            SwaggerApiResponse(responseCode = "500", description = "Internal server error")
        ]
    )
    fun patchTodo(
        @Parameter(description = "ID of the todo to update", required = true)
        @PathVariable id: String
    )

    @DeleteMapping("/{id}")
    @Operation(
        summary = "Delete a todo",
        description = "Deletes a todo item by its ID",
        responses = [
            SwaggerApiResponse(responseCode = "204", description = "Todo deleted successfully"),
            SwaggerApiResponse(responseCode = "404", description = "Todo not found"),
            SwaggerApiResponse(responseCode = "500", description = "Internal server error")
        ]
    )
    fun deleteTodo(
        @Parameter(description = "ID of the todo to delete", required = true)
        @PathVariable id: String
    )
}