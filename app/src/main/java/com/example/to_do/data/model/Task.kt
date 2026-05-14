package com.example.to_do.data.model

// Lightweight Task model for file-backed storage (no Room annotations for MVP)
data class Task(
    val id: Long = 0L,
    val title: String = "",
    val description: String? = null,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
    val dueAt: Long? = null,
    val isCompleted: Boolean = false,
    val priority: Int = 0,
    val order: Int? = null
)
