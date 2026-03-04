package com.example.demo.business.todo.repository

import com.example.demo.business.todo.repository.model.Todo
import jakarta.persistence.criteria.Predicate
import org.springframework.data.jpa.domain.Specification
import org.springframework.data.jpa.repository.JpaRepository
import org.springframework.data.jpa.repository.JpaSpecificationExecutor
import org.springframework.stereotype.Repository

@Repository
interface TodoRepository: JpaRepository<Todo, String>, JpaSpecificationExecutor<Todo> {

    object TodoSpecification {
        fun filter(name: String?, description: String?, search: String?): Specification<Todo> {
            return Specification { root, _, cb ->
                val predicates = mutableListOf<Predicate>()

                name?.takeIf { it.isNotBlank() }?.let {
                    predicates.add(cb.like(cb.lower(root.get("name")), "%${it.lowercase()}%"))
                }

                description?.takeIf { it.isNotBlank() }?.let {
                    predicates.add(cb.like(cb.lower(root.get("description")), "%${it.lowercase()}%"))
                }

                search?.takeIf { it.isNotBlank() }?.let {
                    val searchTerm = "%${it.lowercase()}%"
                    val searchPredicate = cb.or(
                        cb.like(cb.lower(root.get("name")), searchTerm),
                        cb.like(cb.lower(root.get("description")), searchTerm)
                    )
                    predicates.add(searchPredicate)
                }

                cb.and(*predicates.toTypedArray())
            }
        }
    }


}