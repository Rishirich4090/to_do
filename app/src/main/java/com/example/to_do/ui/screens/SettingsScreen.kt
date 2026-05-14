package com.example.to_do.ui.screens

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.example.to_do.data.settings.ThemeMode
import com.example.to_do.viewmodel.SettingsViewModel
import androidx.compose.ui.platform.LocalContext
import com.example.to_do.di.ServiceLocator

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(onBack: () -> Unit = {}) {
    val context = LocalContext.current
    val repo = remember { ServiceLocator.provideSettingsRepository(context) }
    val vm: SettingsViewModel = remember { SettingsViewModel(repo) }

    val theme by vm.theme.collectAsState()

    Scaffold(topBar = { TopAppBar(title = { Text("Settings") }) }, modifier = Modifier.fillMaxSize()) { innerPadding ->
        Column(modifier = Modifier.padding(innerPadding).padding(16.dp)) {
            Text("Theme", style = MaterialTheme.typography.titleLarge)
            Spacer(modifier = Modifier.height(12.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column {
                    Text("System")
                }
                RadioButton(selected = theme == ThemeMode.SYSTEM, onClick = { vm.setTheme(ThemeMode.SYSTEM) })
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column { Text("Light") }
                RadioButton(selected = theme == ThemeMode.LIGHT, onClick = { vm.setTheme(ThemeMode.LIGHT) })
            }
            Spacer(modifier = Modifier.height(8.dp))
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                Column { Text("Dark") }
                RadioButton(selected = theme == ThemeMode.DARK, onClick = { vm.setTheme(ThemeMode.DARK) })
            }
        }
    }
}
