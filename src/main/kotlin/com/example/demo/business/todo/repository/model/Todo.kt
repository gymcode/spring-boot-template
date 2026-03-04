package com.example.demo.business.todo.repository.model

import com.example.demo.base.common.model.BaseEntity
import com.example.demo.business.todo.enum.TodoType
import jakarta.persistence.Column
import jakarta.persistence.Entity
import jakarta.persistence.EntityListeners
import jakarta.persistence.EnumType
import jakarta.persistence.Enumerated
import jakarta.persistence.Index
import jakarta.persistence.Table
import org.springframework.data.jpa.domain.support.AuditingEntityListener
import java.io.Serializable

@Entity
@Table(name = "todos",
    indexes = [
        Index(name = "idx_todo_on_name", columnList = "name"),
        Index(name = "idx_todo_on_createdAt", columnList = "created_at")
    ])

@EntityListeners(TodoEntityListener::class)
class Todo: BaseEntity(), Serializable {

    @Column(name = "name", length = 30)
    var name: String? = null

    @Column(name = "description", length = 30)
    var description: String? = null

    @Enumerated(EnumType.STRING)
    var type: TodoType = TodoType.work

    override fun toString(): String {
        return "Todo(" +
                "name=$name, " +
                "description=$description" +
                ")"
    }

}