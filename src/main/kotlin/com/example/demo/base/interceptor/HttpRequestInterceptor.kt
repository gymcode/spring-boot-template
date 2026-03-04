package com.example.demo.base.interceptor

import jakarta.servlet.http.HttpServletRequest
import jakarta.servlet.http.HttpServletResponse
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.slf4j.MDC
import org.springframework.stereotype.Component
import org.springframework.web.servlet.HandlerInterceptor
import org.springframework.web.util.ContentCachingRequestWrapper
import java.nio.charset.StandardCharsets
import java.util.UUID

@Component
class HttpRequestInterceptor : HandlerInterceptor {

    private val logger: Logger = LoggerFactory.getLogger(this::class.java)

    override fun preHandle(request: HttpServletRequest, response: HttpServletResponse, handler: Any): Boolean {
        val method = request.method
        val path = request.requestURI
        val headers = getHeaders(request)
        val requestBody = getRequestBody(request)

        val requestId = UUID.randomUUID().toString()
        MDC.put("requestId", requestId)

        logger.info(
            "Incoming request: {} | Method - {} | Headers - {} | Body - {}",
            path, method, headers, requestBody
        )

        return true
    }

    override fun afterCompletion(
        request: HttpServletRequest,
        response: HttpServletResponse,
        handler: Any,
        ex: Exception?
    ) {
        val path = request.requestURI
        val status = response.status

        logger.info("Outgoing response: Status - {} | Body - {}", status, "[see response body note]")
        MDC.clear()
    }

    private fun getHeaders(request: HttpServletRequest): Map<String, String> {
        return request.headerNames.toList().associateWith { request.getHeader(it) }
    }

    private fun getRequestBody(request: HttpServletRequest): String {
        return when (request) {
            is ContentCachingRequestWrapper -> String(request.contentAsByteArray, StandardCharsets.UTF_8)
            else -> ""
        }
    }
}
