package com.example.to_do.viewmodel

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.to_do.data.repository.TaskRepository
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

sealed class TaskListUiEvent {
    data class ShowMessage(val message: String): TaskListUiEvent()
}

data class TaskListUiState(
    val tasks: List<com.example.to_do.data.model.Task> = emptyList(),
    val filter: Filter = Filter.ALL,
    val remainingCount: Int = 0
)

enum class Filter { ALL, ACTIVE, COMPLETED }

class TaskListViewModel(private val repository: TaskRepository): ViewModel() {
    private val _uiState = MutableStateFlow(TaskListUiState())
    val uiState: StateFlow<TaskListUiState> = _uiState.asStateFlow()

    private val _events = MutableSharedFlow<TaskListUiEvent>()
    val events = _events.asSharedFlow()

    private val tasksFlow = repository.observeAll()

    init {
        viewModelScope.launch {
            tasksFlow.collect { tasks ->
                val remaining = tasks.count { !it.isCompleted }
                _uiState.update { it.copy(tasks = tasks, remainingCount = remaining) }
            }
        }
    }

    fun setFilter(filter: Filter) {
        _uiState.update { it.copy(filter = filter) }
        // For simplicity, repository.observeAll() is used; UI will filter locally.
    }

    fun toggleComplete(task: com.example.to_do.data.model.Task) {
        viewModelScope.launch {
            repository.update(task.copy(isCompleted = !task.isCompleted, updatedAt = System.currentTimeMillis()))
        }
    }

    fun deleteTask(task: com.example.to_do.data.model.Task) {
        viewModelScope.launch {
            repository.delete(task)
            _events.emit(TaskListUiEvent.ShowMessage("Task deleted"))
        }
    }

    fun clearCompleted() {
        viewModelScope.launch {
            repository.clearCompleted()
            _events.emit(TaskListUiEvent.ShowMessage("Completed cleared"))
        }
    }
}
