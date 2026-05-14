package com.example.to_do.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.to_do.di.ServiceLocator
import com.example.to_do.viewmodel.TaskEditViewModel
import androidx.compose.ui.platform.LocalContext

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TaskEditScreen(taskId: Long? = null, onSaved: () -> Unit = {}) {
    val context = LocalContext.current
    val repo = remember { ServiceLocator.provideTaskRepository(context) }
    val vm: TaskEditViewModel = remember { TaskEditViewModel(repo) }

    LaunchedEffect(taskId) { vm.load(taskId) }

    val state by vm.uiState.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text(if (taskId == null) "Add Task" else "Edit Task") }) },
        floatingActionButton = {
            ExtendedFloatingActionButton(onClick = { vm.save { onSaved() } }, shape = MaterialTheme.shapes.large, elevation = FloatingActionButtonDefaults.elevation(defaultElevation = 10.dp)) {
                Text("Save", color = MaterialTheme.colorScheme.onPrimary)
            }
        },
        containerColor = MaterialTheme.colorScheme.background) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).fillMaxSize().padding(16.dp)) {
            Card(modifier = Modifier.fillMaxWidth(), shape = MaterialTheme.shapes.medium, elevation = CardDefaults.cardElevation(defaultElevation = 8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    OutlinedTextField(value = state.title, onValueChange = { vm.setTitle(it) }, label = { Text("Title") }, modifier = Modifier.fillMaxWidth(), singleLine = true)
                    Spacer(modifier = Modifier.height(12.dp))
                    OutlinedTextField(value = state.description, onValueChange = { vm.setDescription(it) }, label = { Text("Description") }, modifier = Modifier.fillMaxWidth(), maxLines = 6)
                }
            }
        }
    }
}
