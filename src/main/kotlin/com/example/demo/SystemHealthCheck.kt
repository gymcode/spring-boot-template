package com.example.demo

import org.springframework.boot.health.contributor.Health
import org.springframework.boot.health.contributor.HealthIndicator
import org.springframework.stereotype.Component
import java.lang.management.ManagementFactory
import java.lang.management.OperatingSystemMXBean

@Component
class SystemHealthCheck : HealthIndicator {

	override fun health(): Health {
		val osBean: OperatingSystemMXBean = ManagementFactory.getPlatformMXBean(OperatingSystemMXBean::class.java)
		val osName: String = osBean.name
		val osVersion: String = osBean.version
		val architecture: String = osBean.arch
		val cpuUsage: Double = osBean.systemLoadAverage
		val freeMemory = Runtime.getRuntime().freeMemory()
		val totalMemory = Runtime.getRuntime().totalMemory()
		val maxMemory = Runtime.getRuntime().maxMemory()
		val availableProcessors = Runtime.getRuntime().availableProcessors()
		val memoryUsed = totalMemory - freeMemory

		return Health.up()
			.withDetail("OS Name", osName)
			.withDetail("OS Architecture", architecture)
			.withDetail("OS Version", osVersion)
			.withDetail("CPU Usage", cpuUsage)
			.withDetail("Free Memory", freeMemory)
			.withDetail("Total Memory", totalMemory)
			.withDetail("Memory Usage", memoryUsed)
			.withDetail("Maximum Memory", maxMemory)
			.withDetail("Available Processors", availableProcessors)
			.build()
	}
}