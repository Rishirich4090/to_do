package com.example.to_do.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.to_do.data.repository.TaskRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

data class TaskEditUiState(
    val id: Long? = null,
    val title: String = "",
    val description: String = "",
    val isCompleted: Boolean = false
)

class TaskEditViewModel(private val repository: TaskRepository): ViewModel() {
    private val _uiState = MutableStateFlow(TaskEditUiState())
    val uiState: StateFlow<TaskEditUiState> = _uiState

    fun load(taskId: Long?) {
        if (taskId == null || taskId <= 0) return
        viewModelScope.launch {
            val task = repository.getById(taskId)
            task?.let {
                _uiState.value = TaskEditUiState(
                    id = it.id,
                    title = it.title,
                    description = it.description ?: "",
                    isCompleted = it.isCompleted
                )
            }
        }
    }

    fun setTitle(title: String) {
        _uiState.value = _uiState.value.copy(title = title)
    }

    fun setDescription(description: String) {
        _uiState.value = _uiState.value.copy(description = description)
    }

    fun save(onSaved: (Long) -> Unit = {}) {
        val state = _uiState.value
        if (state.title.isBlank()) return
        viewModelScope.launch {
            val now = System.currentTimeMillis()
            val task = com.example.to_do.data.model.Task(
                id = state.id ?: 0L,
                title = state.title,
                description = state.description.ifBlank { null },
                createdAt = now,
                updatedAt = now,
                isCompleted = state.isCompleted
            )
            val newId = repository.insert(task)
            onSaved(newId)
        }
    }
}
