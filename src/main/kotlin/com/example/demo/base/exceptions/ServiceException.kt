package com.example.demo.base.exceptions

import org.springframework.http.HttpStatus

data class ServiceException(
    val systemCode: String,
    override val message: String?,
    val httpStatusCode: HttpStatus?
) : RuntimeException()