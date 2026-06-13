package com.example.anvay.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.db.MemoryEntity
import com.example.anvay.data.repository.MemoryRepository
import com.example.anvay.theme.*
import com.example.anvay.ui.components.ContextChip
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class MemoryDetailViewModel @Inject constructor(
    private val memoryRepo: MemoryRepository
) : ViewModel() {

    private val _memory = MutableStateFlow<MemoryEntity?>(null)
    val memory: StateFlow<MemoryEntity?> = _memory

    fun loadMemory(id: String) {
        viewModelScope.launch {
            _memory.value = memoryRepo.getMemoryById(id)
        }
    }

    fun deleteMemory(id: String, onDeleted: () -> Unit) {
        viewModelScope.launch {
            memoryRepo.deleteMemory(id)
            onDeleted()
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun MemoryDetailScreen(
    memoryId: String,
    onNavigateBack: () -> Unit,
    viewModel: MemoryDetailViewModel = hiltViewModel()
) {
    val memory by viewModel.memory.collectAsState()
    var showDeleteDialog by remember { mutableStateOf(false) }

    LaunchedEffect(memoryId) {
        viewModel.loadMemory(memoryId)
    }

    if (showDeleteDialog && memory != null) {
        AlertDialog(
            onDismissRequest = { showDeleteDialog = false },
            containerColor = WarmIvory,
            title = { Text("Delete Memory", style = H2Style, color = DeepMaroon) },
            text = { Text("Are you sure you want to delete this memory? This cannot be undone.", style = BodyStyle, color = ForegroundMuted) },
            confirmButton = {
                TextButton(onClick = {
                    viewModel.deleteMemory(memoryId, onNavigateBack)
                    showDeleteDialog = false
                }) {
                    Text("Delete", color = DeepMaroon)
                }
            },
            dismissButton = {
                TextButton(onClick = { showDeleteDialog = false }) {
                    Text("Cancel", color = DeepTeal)
                }
            }
        )
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("", style = BodySmMediumStyle) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepMaroon)
                    }
                },
                actions = {
                    IconButton(onClick = { showDeleteDialog = true }) {
                        Icon(Icons.Default.Delete, contentDescription = "Delete", tint = DeepMaroon)
                    }
                },
                colors = TopAppBarDefaults.topAppBarColors(containerColor = WarmIvory)
            )
        }
    ) { padding ->
        if (memory == null) {
            Box(modifier = Modifier.fillMaxSize().background(WarmIvory), contentAlignment = androidx.compose.ui.Alignment.Center) {
                CircularProgressIndicator(color = DeepTeal)
            }
        } else {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(WarmIvory)
                    .padding(padding)
                    .verticalScroll(rememberScrollState())
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = SimpleDateFormat("MMM dd, yyyy · hh:mm a", Locale.getDefault()).format(Date(memory!!.createdAt)).uppercase(),
                    style = MonoStyle,
                    color = ForegroundMuted
                )
                
                Spacer(modifier = Modifier.height(16.dp))
                
                Text(
                    text = memory!!.title,
                    style = if (memory!!.type == "LINK") GambarinoQuoteStyle else H1Style,
                    color = DeepMaroon
                )
                
                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = memory!!.body,
                    style = BodyStyle,
                    color = ForegroundMuted
                )
                
                Spacer(modifier = Modifier.height(32.dp))
                
                // Tags & People
                val tags = memory!!.tags.split(",").filter { it.isNotBlank() }
                val people = memory!!.people.split(",").filter { it.isNotBlank() }
                
                if (tags.isNotEmpty() || people.isNotEmpty()) {
                    Row(
                        horizontalArrangement = Arrangement.spacedBy(8.dp),
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        tags.forEach { tag ->
                            ContextChip(label = tag, selected = false, onClick = {})
                        }
                        people.forEach { person ->
                            ContextChip(label = person, selected = true, onClick = {})
                        }
                    }
                }
                
                Spacer(modifier = Modifier.height(40.dp))
            }
        }
    }
}
