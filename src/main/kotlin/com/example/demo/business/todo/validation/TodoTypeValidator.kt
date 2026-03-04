package com.example.demo.business.todo.validation

import com.example.demo.business.todo.enum.TodoType
import jakarta.validation.ConstraintValidator
import jakarta.validation.ConstraintValidatorContext

class TodoTypeValidator : ConstraintValidator<ValidTodoType, Any> {

    override fun isValid(value: Any?, context: ConstraintValidatorContext): Boolean {
        if (value == null) return false
        return try {
            TodoType.valueOf(value.toString())
            true
        } catch (ex: IllegalArgumentException) {
            false
        }
    }
}