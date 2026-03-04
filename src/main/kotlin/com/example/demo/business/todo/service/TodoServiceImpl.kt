package com.example.demo.business.todo.service

import com.example.demo.base.common.response.ApiResponse
import com.example.demo.base.common.response.PagedData
import com.example.demo.base.common.response.toPagedData
import com.example.demo.base.utils.Texts
import com.example.demo.business.todo.dto.CreateTodoRequest
import com.example.demo.business.todo.dto.TodoFilterRequest
import com.example.demo.business.todo.dto.ViewTodoPayload
import com.example.demo.business.todo.dto.mapper.toTodo
import com.example.demo.business.todo.dto.mapper.toTodoDto
import com.example.demo.business.todo.repository.TodoRepository
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.slf4j.MDC
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.data.domain.PageRequest
import org.springframework.data.domain.Sort
import org.springframework.http.HttpStatus
import org.springframework.stereotype.Service

@Service
class TodoServiceImpl: TodoService {
    private val logger: Logger = LoggerFactory.getLogger(this.javaClass)

    @Autowired
    private lateinit var todoRepository: TodoRepository

    override fun createTodo(createTodoRequest: CreateTodoRequest): ApiResponse<ViewTodoPayload> {
        val requestId = MDC.get("requestId")
        logger.info("[$requestId] -- about to create todo with payload :: $createTodoRequest")

        val todoPayload = createTodoRequest.toTodo()
        val savedTodo = todoRepository.saveAndFlush(todoPayload)

        logger.info("[$requestId] -- Successfully created todo with id {}", savedTodo.id)

        return ApiResponse.success(
            message = Texts.SUCCESS_MESSAGE,
            data = savedTodo.toTodoDto(),
            statusCode = HttpStatus.CREATED.value(),
            systemCode = Texts.SYSTEM_CODE_SUCCESS
        )
    }

    override fun getTodo(todoId: String): ApiResponse<ViewTodoPayload> {
        val requestId = MDC.get("requestId")
        logger.info("[$requestId] -- about to get todo with id {}", todoId)

        var statusCode = HttpStatus.OK.value()

        val existingTodo = todoRepository.findById(todoId).orElse(null)
        if (existingTodo == null) {
            statusCode = HttpStatus.NOT_FOUND.value()
            return ApiResponse.failure(
                statusCode = statusCode,
                systemCode = Texts.SYSTEM_CODE_NOT_FOUND,
                systemMessage = "Todo with id $todoId not found"
            )
        }

        return ApiResponse.success(
            message = Texts.SUCCESS_MESSAGE,
            data = existingTodo.toTodoDto(),
            statusCode = statusCode,
            systemCode = Texts.SYSTEM_CODE_SUCCESS,
        )
    }

    override fun listTodo(filterRequest: TodoFilterRequest): ApiResponse<PagedData<ViewTodoPayload>> {
        var message = Texts.SUCCESS_MESSAGE
        logger.info("About to fetch todos with filter {}", filterRequest)

        val sort = Sort.by(
            if (filterRequest.sortDirection == "asc") Sort.Direction.ASC else Sort.Direction.DESC,
            filterRequest.sortBy
        )
        val pageable = PageRequest.of(filterRequest.page, filterRequest.size, sort)
        val spec = TodoRepository.TodoSpecification.filter(filterRequest.name, filterRequest.description, filterRequest.search)
        val result = todoRepository.findAll(spec, pageable)

        if (result.isEmpty) {
            message = Texts.SUCCESS_MESSAGE_RESULT_NOT_FOUND
        }

        return ApiResponse.success(
            message = message,
            data = result.map { it.toTodoDto() }.toPagedData()
        )

    }

    override fun patchTodo(todoId: String) {
        TODO("Not yet implemented")
    }

    override fun deleteTodo(todoId: String) {
        TODO("Not yet implemented")
    }

}