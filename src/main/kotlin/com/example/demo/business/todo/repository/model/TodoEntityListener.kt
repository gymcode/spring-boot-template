package com.example.demo.business.todo.repository.model

import com.example.demo.base.common.entityListener.BaseCacheEntityListener
import com.example.demo.cache.redis.service.RedisService
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.persistence.PostPersist
import org.slf4j.LoggerFactory
import org.slf4j.MDC
import org.springframework.beans.factory.annotation.Autowired
import org.springframework.stereotype.Component

@Component
class TodoEntityListener: BaseCacheEntityListener() {

    private val logger = LoggerFactory.getLogger(this::class.java)

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var redisService: RedisService

    @PostPersist
    fun postPersist(todo: Todo) {
        val requestId = MDC.get("requestId")

        logger.info("[$requestId] -- @PostPersist --> ${todo.id} : {}", todo)
        createAndUpdateCache(todo)
        logger.info("[$requestId] <-- @PostPersist <-- ${todo.id} : {}", todo)
    }

}