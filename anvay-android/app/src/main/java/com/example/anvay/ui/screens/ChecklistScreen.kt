package com.example.anvay.ui.screens

import androidx.compose.animation.animateColorAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.style.TextDecoration
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.db.TaskEntity
import com.example.anvay.data.repository.TaskRepository
import com.example.anvay.theme.*
import com.example.anvay.ui.components.AnvayInput
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class ChecklistViewModel @Inject constructor(
    private val taskRepo: TaskRepository
) : ViewModel() {

    val autoRecalledTasks: StateFlow<List<TaskEntity>> = taskRepo.getAutoRecalledTasks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    val manualTasks: StateFlow<List<TaskEntity>> = taskRepo.getManualTasks()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    fun toggleTask(id: String, isDone: Boolean) {
        viewModelScope.launch {
            taskRepo.toggleTask(id, isDone)
        }
    }

    fun addManualTask(text: String) {
        if (text.isBlank()) return
        viewModelScope.launch {
            taskRepo.addManualTask(text)
        }
    }

    fun deleteTask(id: String) {
        viewModelScope.launch {
            taskRepo.deleteTask(id)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ChecklistScreen(
    onNavigateBack: () -> Unit,
    viewModel: ChecklistViewModel = hiltViewModel()
) {
    val autoRecalled by viewModel.autoRecalledTasks.collectAsState()
    val manual by viewModel.manualTasks.collectAsState()
    var newTaskText by remember { mutableStateOf("") }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Checklist", style = H2Style, color = DeepMaroon) },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmIvory)
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmIvory)
                .padding(padding)
                .padding(horizontal = 24.dp)
        ) {
            LazyColumn(
                modifier = Modifier.weight(1f),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                if (autoRecalled.isNotEmpty()) {
                    item {
                        Text(
                            text = "SURFACED FROM MEMORIES",
                            style = EyebrowStyle,
                            color = DeepTeal
                        )
                        Spacer(modifier = Modifier.height(8.dp))
                    }
                    items(autoRecalled, key = { it.id }) { task ->
                        TaskRow(
                            task = task,
                            onToggle = { isDone -> viewModel.toggleTask(task.id, isDone) },
                            onDelete = { viewModel.deleteTask(task.id) }
                        )
                    }
                    item {
                        Spacer(modifier = Modifier.height(16.dp))
                        Divider(color = BorderColor)
                        Spacer(modifier = Modifier.height(16.dp))
                    }
                }

                item {
                    Text(
                        text = "MANUAL TASKS",
                        style = EyebrowStyle,
                        color = ForegroundMuted
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                }
                
                items(manual, key = { it.id }) { task ->
                    TaskRow(
                        task = task,
                        onToggle = { isDone -> viewModel.toggleTask(task.id, isDone) },
                        onDelete = { viewModel.deleteTask(task.id) }
                    )
                }
                
                item {
                    Spacer(modifier = Modifier.height(16.dp))
                    AnvayInput(
                        value = newTaskText,
                        onValueChange = { newTaskText = it },
                        placeholder = "Add a task...",
                        modifier = Modifier.fillMaxWidth(),
                        trailingIcon = {
                            IconButton(
                                onClick = {
                                    viewModel.addManualTask(newTaskText)
                                    newTaskText = ""
                                },
                                enabled = newTaskText.isNotBlank()
                            ) {
                                Icon(Icons.Default.Add, contentDescription = "Add Task", tint = DeepTeal)
                            }
                        }
                    )
                }
            }
        }
    }
}

@Composable
fun TaskRow(
    task: TaskEntity,
    onToggle: (Boolean) -> Unit,
    onDelete: () -> Unit
) {
    val textColor by animateColorAsState(if (task.isDone) ForegroundMuted else DeepMaroon)
    val textDecoration = if (task.isDone) TextDecoration.LineThrough else TextDecoration.None

    Row(
        verticalAlignment = Alignment.CenterVertically,
        modifier = Modifier
            .fillMaxWidth()
            .clickable { onToggle(!task.isDone) }
            .padding(vertical = 8.dp)
    ) {
        Checkbox(
            checked = task.isDone,
            onCheckedChange = { onToggle(it) },
            colors = CheckboxDefaults.colors(checkedColor = DeepTeal, uncheckedColor = ForegroundMuted)
        )
        Spacer(modifier = Modifier.width(12.dp))
        Text(
            text = task.text,
            style = BodyStyle.copy(textDecoration = textDecoration),
            color = textColor,
            modifier = Modifier.weight(1f)
        )
        IconButton(onClick = onDelete) {
            Icon(Icons.Default.Delete, contentDescription = "Delete", tint = ForegroundMuted, modifier = Modifier.size(20.dp))
        }
    }
}
