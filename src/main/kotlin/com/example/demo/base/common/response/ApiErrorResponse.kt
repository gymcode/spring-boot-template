package com.example.demo.base.common.response

import io.swagger.v3.oas.annotations.media.Schema

@Schema(description = "Error details returned when a request fails")
data class ApiErrorResponse(
    @Schema(description = "Application-specific error code", example = "TXN_ERR_001")
    val code: String?,

    @Schema(description = "Detailed error message", example = "Insufficient funds")
    val details: String?
)