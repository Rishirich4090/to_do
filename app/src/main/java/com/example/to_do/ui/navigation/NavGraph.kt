package com.example.to_do.ui.navigation

import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.example.to_do.ui.screens.TaskEditScreen
import com.example.to_do.ui.screens.TaskListScreen
import com.example.to_do.ui.screens.SettingsScreen

sealed class Screen {
    object Tasks : Screen()
    data class Edit(val taskId: Long? = null) : Screen()
    object Settings : Screen()
}

@Composable
fun AppNavGraph(modifier: Modifier = Modifier) {
    var screen by remember { mutableStateOf<Screen>(Screen.Tasks) }

    when (val s = screen) {
        is Screen.Tasks -> TaskListScreen(onAddTask = { screen = Screen.Edit(null) }, onEditTask = { id -> screen = Screen.Edit(id) }, onSettings = { screen = Screen.Settings })
        is Screen.Edit -> TaskEditScreen(taskId = s.taskId, onSaved = { screen = Screen.Tasks })
        is Screen.Settings -> SettingsScreen(onBack = { screen = Screen.Tasks })
    }
}
