package com.example.demo.cache.redis.service

import com.example.demo.base.common.dto.CacheDto

interface RedisService {
    /**
     * Stores a single key-value pair in the Redis cache.
     *
     * @param cacheDto The data transfer object containing the key and value to be cached.
     */
    fun set(cacheDto: CacheDto)

    /**
     * Stores multiple key-value pairs in the Redis cache in bulk.
     *
     * @param request A list of CacheDto objects, each containing a key-value pair to be cached.
     */
    fun setBulk(request: List<CacheDto>)

    /**
     * Retrieves the value associated with a given key from the Redis cache.
     *
     * @param key The key whose corresponding value needs to be fetched.
     * @return The cached value as a string if the key exists; otherwise, an empty or null string.
     */
    fun get(key: String): String

    /**
     * Deletes a specific key from the Redis cache.
     *
     * @param key The key to be removed from the cache.
     * @return A Uni that emits an integer indicating the number of keys removed (1 if successful, 0 if the key was not found).
     */
    fun delete(key: String): Boolean

    /**
     * Retrieves all values stored in the Redis cache.
     *
     * @return A Uni that emits a list of all cached values as strings.
     */
    fun getAll(): List<String>
}
