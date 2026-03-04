package com.example.demo.base.config

import org.springframework.beans.factory.BeanFactory
import org.springframework.beans.factory.BeanFactoryAware
import org.springframework.beans.factory.config.AutowireCapableBeanFactory
import org.springframework.stereotype.Component

@Component
class EntityListenerBeanFactory : BeanFactoryAware {

    override fun setBeanFactory(beanFactory: BeanFactory) {
        Companion.beanFactory = beanFactory as AutowireCapableBeanFactory
    }

    companion object {
        private var beanFactory: AutowireCapableBeanFactory? = null

        fun autowire(target: Any) {
            beanFactory?.autowireBean(target)
                ?: throw IllegalStateException("BeanFactory not initialized yet. Ensure Spring context is fully loaded before using entity listeners.")
        }

        fun isInitialized(): Boolean = beanFactory != null
    }
}