package com.example.demo

import org.slf4j.LoggerFactory
import org.springframework.boot.context.event.ApplicationFailedEvent
import org.springframework.boot.context.event.ApplicationReadyEvent
import org.springframework.context.event.ContextClosedEvent
import org.springframework.context.event.EventListener
import org.springframework.stereotype.Component
import java.util.UUID

@Component
class ApplicationLifecycleBean {

    private val logger = LoggerFactory.getLogger(ApplicationLifecycleBean::class.java)

    @EventListener
    fun onApplicationReady(event: ApplicationReadyEvent) {
        logger.info("Application started successfully at ${java.time.Instant.now()}")
    }

    @EventListener
    fun onContextClosed(event: ContextClosedEvent) {
        logger.info("Application is shutting down")
    }

    @EventListener
    fun onApplicationFailed(event: ApplicationFailedEvent) {
        logger.error("Application failed to start", event.exception)
    }
}