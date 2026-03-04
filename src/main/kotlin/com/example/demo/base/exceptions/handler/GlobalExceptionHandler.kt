package com.example.demo.base.exceptions.handler

import com.example.demo.base.common.response.ApiResponse
import com.example.demo.base.exceptions.ServiceException
import com.fasterxml.jackson.databind.exc.InvalidFormatException
import com.fasterxml.jackson.databind.exc.ValueInstantiationException
import jakarta.validation.ConstraintViolationException
import org.springframework.web.bind.annotation.RestControllerAdvice
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.http.converter.HttpMessageNotReadableException
import org.springframework.web.bind.MethodArgumentNotValidException
import org.springframework.web.bind.annotation.ExceptionHandler

@RestControllerAdvice
class GlobalExceptionHandler {

    private val logger: Logger = LoggerFactory.getLogger(this::class.java)

    @ExceptionHandler(ConstraintViolationException::class)
    fun handleConstraintViolationException(exception: ConstraintViolationException): ResponseEntity<ApiResponse<String>> {
        val errorMessage = exception.constraintViolations.joinToString(", ") { it.message }
        logger.error("Constraint violation: $errorMessage")

        val apiResponse = ApiResponse.failure<String>(systemMessage = "Constraint violation: $errorMessage")

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse)
    }

    @ExceptionHandler(IllegalStateException::class)
    fun handleIllegalStateException(exception: IllegalStateException): ResponseEntity<ApiResponse<String>> {
        val errorMessage = exception.localizedMessage
        logger.error("Illegal state exception: $errorMessage")

        val apiResponse = ApiResponse.failure<String>(systemMessage = "Failed to save entity: $errorMessage")

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse)
    }

    @ExceptionHandler(MethodArgumentNotValidException::class)
    fun handleMethodArgumentNotValidException(exception: MethodArgumentNotValidException): ResponseEntity<ApiResponse<String>> {
        val errorMessage = exception.bindingResult.fieldErrors.joinToString(", ") {
            "${it.field}: ${it.defaultMessage}"
        }
        logger.error("Validation error: $errorMessage")

        val apiResponse = ApiResponse.failure<String>(
            systemMessage = errorMessage,
            statusCode = HttpStatus.BAD_REQUEST.value()
        )

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse)
    }

    @ExceptionHandler(HttpMessageNotReadableException::class)
    fun handleHttpMessageNotReadableException(exception: HttpMessageNotReadableException): ResponseEntity<ApiResponse<String>> {
        logger.error("Message not readable: ${exception.cause}")
        val errorMessage = when (val cause = exception.cause) {
            is InvalidFormatException -> {
                val fieldName = cause.path.joinToString(".") { it.fieldName ?: "" }
                val invalidValue = cause.value
                val expectedType = cause.targetType.simpleName
                "Invalid value '$invalidValue' for field '$fieldName'. Expected type: $expectedType"
            }
            is ValueInstantiationException -> {
                cause.message ?: "Invalid value provided"
            }
            else -> {
                val message = exception.message
                val problemMessage = if (message?.contains("problem:") == true) {
                    message.substringAfter("problem:").trim()
                } else {
                    message
                }
                problemMessage
            }
        }

        logger.error("Message not readable: $errorMessage.")

        val apiResponse = ApiResponse.failure<String>(
            statusCode = HttpStatus.BAD_REQUEST.value(),
            systemMessage = errorMessage,
            detailedMessage = exception.message
        )

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(apiResponse)
    }

    @ExceptionHandler(ServiceException::class)
    fun handleServiceException(exception: ServiceException): ResponseEntity<ApiResponse<String>> {
        val httpStatusCode = exception.httpStatusCode ?: HttpStatus.INTERNAL_SERVER_ERROR
        val systemCode = exception.systemCode
        val errorMessage = exception.message ?: "Unknown Error"
        logger.error("A service error occurred: $errorMessage")

        val apiResponse = ApiResponse.failure<String>(
            systemCode = systemCode,
            systemMessage = errorMessage
        )

        return ResponseEntity.status(httpStatusCode).body(apiResponse)
    }

    @ExceptionHandler(Throwable::class)
    fun handleGenericException(exception: Throwable): ResponseEntity<ApiResponse<String>> {
        val errorMessage = "An unexpected error occurred: ${exception.localizedMessage}"
        logger.error(errorMessage)

        val apiResponse = ApiResponse.failure<String>(systemMessage = errorMessage)

        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(apiResponse)
    }
}