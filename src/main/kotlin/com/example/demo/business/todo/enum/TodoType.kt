package com.example.demo.business.todo.enum

import com.fasterxml.jackson.annotation.JsonCreator
import com.fasterxml.jackson.databind.exc.InvalidFormatException

enum class TodoType {
    school,
    work;

    companion object {
        const val ACCEPTED_VALUES = "school, work"

        @JsonCreator
        @JvmStatic
        fun fromValue(value: String): TodoType {
            return entries.firstOrNull {
                it.name.equals(value, ignoreCase = true)
            } ?: throw InvalidFormatException(null, "Invalid todo type: $value. Accepted values are: $ACCEPTED_VALUES", value, TodoType::class.java)
        }
    }
}