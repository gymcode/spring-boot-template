package com.example.demo.base.common.response

import io.swagger.v3.oas.annotations.media.Schema
import org.slf4j.MDC

@Schema(description = "Standard API response wrapper")
data class ApiResponse<T>(
    @Schema(description = "Whether the request was successful", example = "true")
    val success: Boolean,

    @Schema(description = "Application-specific status code", example = "TXN_001")
    val systemCode: String?,

    @Schema(description = "HTTP status code", example = "200")
    val statusCode: Int?,

    @Schema(description = "Human readable message", example = "Todo created successfully")
    val message: String?,

    @Schema(description = "Unique request identifier for tracing", example = "476bcd3b-4d68-4253-b8df-2d70d4cc3b9a")
    val requestId: String? = MDC.get("requestId"),

    @Schema(description = "Response payload")
    val data: T?,

    @Schema(description = "Error details, null if request was successful")
    val error: ApiErrorResponse?
) {
    companion object {
        fun <T> success(
            systemCode: String? = null,
            statusCode: Int = 200,
            message: String? = null,
            data: T? = null
        ): ApiResponse<T> {
            return ApiResponse(
                success = true,
                systemCode = systemCode,
                statusCode = statusCode,
                message = message,
                data = data,
                error = null
            )
        }

        fun <T> failure(
            systemCode: String? = null,
            statusCode: Int = 500,
            systemMessage: String? = null,
            detailedMessage: String? = null
        ): ApiResponse<T> {
            return ApiResponse(
                success = false,
                systemCode = systemCode,
                statusCode = statusCode,
                message = systemMessage,
                data = null,
                error = ApiErrorResponse(
                    code = systemCode,
                    details = detailedMessage ?: systemMessage,
                )
            )
        }
    }
}