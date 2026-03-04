package com.example.demo.base.common.entityListener

import com.example.demo.base.common.dto.CacheDto
import com.example.demo.base.config.EntityListenerBeanFactory
import com.example.demo.cache.redis.service.RedisService
import com.fasterxml.jackson.databind.ObjectMapper
import jakarta.annotation.PreDestroy
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Autowired
import java.time.LocalDate
import java.util.concurrent.CompletableFuture
import java.util.concurrent.Executors
import kotlin.reflect.full.memberProperties
import kotlin.reflect.jvm.javaField
import jakarta.persistence.Id
import org.slf4j.MDC


abstract class BaseCacheEntityListener {

    private val logger = LoggerFactory.getLogger(this::class.java)
    private val executor = Executors.newCachedThreadPool()

    @Autowired
    private lateinit var objectMapper: ObjectMapper

    @Autowired
    private lateinit var redisService: RedisService

    private fun ensureAutowired() {
        if (!::objectMapper.isInitialized) {
            EntityListenerBeanFactory.autowire(this)
        }
    }

    protected fun <T : Any> createAndUpdateCache(entity: T) {
        val requestId = MDC.get("requestId")

        ensureAutowired()
        CompletableFuture.runAsync({
            logger.info("[$requestId] -- About to initiate caching for the entity :: $entity")
            val entityId = extractId(entity)
            val entityName = entity::class.simpleName

            try {
                Thread.sleep(1)

                val cacheDto = CacheDto()
                cacheDto.createdOn = LocalDate.now().toString()
                cacheDto.key = "$entityName:$entityId"
                cacheDto.value = objectMapper.writeValueAsString(entity)

                logger.info("[$requestId] -- About to persist the cache data :: $cacheDto into redis :: entity id $entityId}")
                redisService.set(cacheDto)
                logger.info("[$requestId] -- Done caching the entity in redis :: entity id $entityId")
            } catch (ex: Exception) {
                ex.printStackTrace()
                logger.error("[$requestId] -- Failed to cache entity $entityName with id $entityId.", ex)
            }
        }, executor)
    }

    private fun <T : Any> extractId(entity: T): Any? {
        val requestId = MDC.get("requestId")

        return try {
            val field = entity::class.memberProperties.firstOrNull { prop ->
                prop.javaField?.isAnnotationPresent(Id::class.java) == true
            }
            field?.getter?.call(entity)
        } catch (ex: Exception) {
            logger.error("[$requestId] -- Failed to extract id from entity ${entity::class.simpleName}", ex)
            null
        }
    }

    @PreDestroy
    fun shutdownExecutor() {
        logger.info("Shutting down executor service...")
        executor.shutdown()
    }
}