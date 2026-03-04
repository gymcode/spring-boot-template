package com.example.demo.cache.redis.service

import com.example.demo.base.common.dto.CacheDto
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.beans.factory.annotation.Value
import org.springframework.data.redis.core.StringRedisTemplate
import org.springframework.stereotype.Service
import java.util.concurrent.TimeUnit

@Service
class RedisServiceImpl(
    private val redisTemplate: StringRedisTemplate
) : RedisService {

    @Value($$"${redis.cache.expiry}")
    private lateinit var expiry: String

    val logger: Logger = LoggerFactory.getLogger(this::class.java)

    override fun get(key: String): String {
        logger.info("Getting values for key: $key")
        return redisTemplate.opsForValue().get(key) ?: "NOT_FOUND"
    }

    override fun set(cacheDto: CacheDto) {
        logger.info("About to cache details for key :: ${cacheDto.key}")
        redisTemplate.opsForValue().set(cacheDto.key, cacheDto.value, expiry.toLong(), TimeUnit.SECONDS)
    }

    override fun setBulk(request: List<CacheDto>) {
        logger.info("Bulk insertions :: count ${request.size}")
        request.forEach {
            redisTemplate.opsForValue().set(it.key, it.value)
        }
    }

    override fun delete(key: String): Boolean {
        logger.info("Deleting key: $key")
        val result = redisTemplate.delete(key)
        logger.info("Response from deleting key $key :: $result")
        return result
    }

    override fun getAll(): List<String> {
        logger.info("Getting all values")
        return redisTemplate.keys("*").toList()
    }
}