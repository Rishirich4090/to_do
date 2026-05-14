package com.example.to_do.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import com.example.to_do.di.ServiceLocator
import com.example.to_do.viewmodel.Filter
import com.example.to_do.viewmodel.TaskListViewModel
import com.example.to_do.ui.components.TaskItem
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Settings

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskListScreen(onAddTask: () -> Unit = {}, onEditTask: (Long) -> Unit = {}, onSettings: () -> Unit = {}) {
    val context = LocalContext.current
    val repo = remember { ServiceLocator.provideTaskRepository(context) }
    val vm: TaskListViewModel = remember { TaskListViewModel(repo) }

    val state by vm.uiState.collectAsState()
    val snackbarHostState = remember { SnackbarHostState() }

    LaunchedEffect(Unit) {
        vm.events.collect { event ->
            when (event) {
                is com.example.to_do.viewmodel.TaskListUiEvent.ShowMessage -> snackbarHostState.showSnackbar(event.message)
            }
        }
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("To‑Do", style = MaterialTheme.typography.titleLarge) },
                actions = {
                    IconButton(onClick = onSettings) { Icon(Icons.Default.Settings, contentDescription = "Settings") }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = MaterialTheme.colorScheme.surface)
            )
        },
        floatingActionButton = {
            ExtendedFloatingActionButton(
                onClick = onAddTask,
                shape = MaterialTheme.shapes.large,
                containerColor = MaterialTheme.colorScheme.primary,
                content = { Text("New", color = MaterialTheme.colorScheme.onPrimary) },
                elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 10.dp)
            )
        },
        snackbarHost = { SnackbarHost(hostState = snackbarHostState) },
        containerColor = MaterialTheme.colorScheme.background
    ) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize()) {
            // Header with remaining count and filters in a card
            Card(modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp), shape = MaterialTheme.shapes.medium, elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Row(modifier = Modifier.padding(14.dp), verticalAlignment = Alignment.CenterVertically) {
                    Column(modifier = Modifier.weight(1f)) {
                        Text(text = "Remaining: ${state.remainingCount}", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface)
                        Text(text = "${state.tasks.size} total", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                    }
                    Row {
                        TextButton(onClick = { vm.setFilter(Filter.ALL) }) { Text("All") }
                        TextButton(onClick = { vm.setFilter(Filter.ACTIVE) }) { Text("Active") }
                        TextButton(onClick = { vm.setFilter(Filter.COMPLETED) }) { Text("Completed") }
                    }
                }
            }

            val tasksToShow = when (state.filter) {
                Filter.ALL -> state.tasks
                Filter.ACTIVE -> state.tasks.filter { !it.isCompleted }
                Filter.COMPLETED -> state.tasks.filter { it.isCompleted }
            }

            if (tasksToShow.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text("No tasks yet", style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurface.copy(alpha = 0.7f))
                }
            } else {
                LazyColumn(modifier = Modifier.fillMaxSize(), contentPadding = PaddingValues(bottom = 80.dp)) {
                    items(tasksToShow, key = { it.id }) { task ->
                        TaskItem(task = task, onToggle = { vm.toggleComplete(task) }, onClick = { onEditTask(task.id) }, onDelete = { vm.deleteTask(task) })
                    }
                }
            }
        }
    }
}
