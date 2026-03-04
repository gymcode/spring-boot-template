package com.example.demo.business.todo.validation

import com.example.demo.business.todo.enum.TodoType
import jakarta.validation.Constraint
import jakarta.validation.Payload
import kotlin.reflect.KClass

@Target(AnnotationTarget.FIELD)
@Retention(AnnotationRetention.RUNTIME)
@Constraint(validatedBy = [TodoTypeValidator::class])
annotation class ValidTodoType(
    val message: String = "Invalid todo type. Accepted values are: ${TodoType.ACCEPTED_VALUES}",
    val groups: Array<KClass<*>> = [],
    val payload: Array<KClass<out Payload>> = []
)