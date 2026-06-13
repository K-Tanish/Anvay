package com.example.anvay.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.outlined.Search
import androidx.compose.material.icons.filled.ArrowBack
import androidx.compose.material.icons.Icons
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.db.MemoryEntity
import com.example.anvay.data.model.DateFilter
import com.example.anvay.data.model.toEpochRange
import com.example.anvay.data.repository.MemoryRepository
import com.example.anvay.theme.*
import com.example.anvay.ui.components.AnvayInput
import com.example.anvay.ui.components.DateFilterStrip
import com.example.anvay.ui.components.MemoryCardPhoto
import com.example.anvay.ui.components.MemoryCardQuote
import com.example.anvay.ui.components.MemoryCardText
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.Job
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

@HiltViewModel
class RecallViewModel @Inject constructor(
    private val memoryRepo: MemoryRepository
) : ViewModel() {

    private val _searchQuery = MutableStateFlow("")
    val searchQuery: StateFlow<String> = _searchQuery

    private val _dateFilter = MutableStateFlow(DateFilter.ALL_TIME)
    val dateFilter: StateFlow<DateFilter> = _dateFilter

    private val _searchResults = MutableStateFlow<List<MemoryEntity>>(emptyList())
    val searchResults: StateFlow<List<MemoryEntity>> = _searchResults

    private var searchJob: Job? = null

    init {
        // Observe query and filter changes
        viewModelScope.launch {
            combine(_searchQuery, _dateFilter) { query, filter ->
                Pair(query, filter)
            }.collect { (query, filter) ->
                executeSearch(query, filter)
            }
        }
    }

    fun onQueryChange(query: String) {
        _searchQuery.value = query
    }

    fun onDateFilterChange(filter: DateFilter) {
        _dateFilter.value = filter
    }

    private fun executeSearch(query: String, filter: DateFilter) {
        searchJob?.cancel()
        searchJob = viewModelScope.launch {
            // Debounce slightly if query is not empty
            if (query.isNotEmpty()) delay(300)
            
            val (afterMs, beforeMs) = filter.toEpochRange()
            
            if (query.isBlank()) {
                // If query is blank but filter is active, we could show filtered recent.
                // For now, if blank, just show empty or all filtered.
                if (filter == DateFilter.ALL_TIME) {
                    memoryRepo.getAllMemories().collect { _searchResults.value = it }
                } else {
                    memoryRepo.searchMemories("*", afterMs, beforeMs).collect { _searchResults.value = it }
                }
            } else {
                memoryRepo.searchMemories(query, afterMs, beforeMs).collect { _searchResults.value = it }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun RecallScreen(
    onNavigateBack: () -> Unit,
    onNavigateToMemoryDetail: (String) -> Unit,
    viewModel: RecallViewModel = hiltViewModel()
) {
    val query by viewModel.searchQuery.collectAsState()
    val currentFilter by viewModel.dateFilter.collectAsState()
    val results by viewModel.searchResults.collectAsState()

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Recall", style = H2Style, color = DeepMaroon) },
                navigationIcon = {
                    IconButton(onClick = onNavigateBack) {
                        Icon(Icons.Default.ArrowBack, contentDescription = "Back", tint = DeepMaroon)
                    }
                },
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
            Spacer(modifier = Modifier.height(8.dp))
            
            // Search Input with Mic icon
            AnvayInput(
                value = query,
                onValueChange = viewModel::onQueryChange,
                placeholder = "Search memories...",
                modifier = Modifier.fillMaxWidth(),
                trailingIcon = {
                    IconButton(onClick = { /* TODO: Voice search */ }) {
                        Icon(androidx.compose.material.icons.Icons.Outlined.Search, contentDescription = "Voice Search", tint = DeepTeal)
                    }
                }
            )
            
            Spacer(modifier = Modifier.height(16.dp))
            
            // Date Filter Strip
            val options = DateFilter.values().map { it.name }
            DateFilterStrip(
                options = options,
                selectedOption = currentFilter.name,
                onOptionSelect = { viewModel.onDateFilterChange(DateFilter.valueOf(it)) },
                modifier = Modifier.fillMaxWidth()
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Results List
            if (results.isEmpty()) {
                Box(modifier = Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Text(
                        text = "No memories found.",
                        style = BodyStyle,
                        color = ForegroundMuted
                    )
                }
            } else {
                LazyColumn(
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(results) { memory ->
                        when (memory.type) {
                            "TEXT" -> {
                                MemoryCardText(
                                    title = memory.title,
                                    meta = SimpleDateFormat("MMM dd, yyyy", Locale.getDefault()).format(Date(memory.createdAt)),
                                    onClick = { onNavigateToMemoryDetail(memory.id) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            "LINK" -> {
                                MemoryCardQuote(
                                    quote = memory.body,
                                    meta = "Link · " + SimpleDateFormat("MMM dd", Locale.getDefault()).format(Date(memory.createdAt)),
                                    onClick = { onNavigateToMemoryDetail(memory.id) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            "PHOTO" -> {
                                MemoryCardPhoto(
                                    title = memory.title,
                                    meta = "Photo",
                                    label = memory.place ?: "",
                                    onClick = { onNavigateToMemoryDetail(memory.id) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                            else -> {
                                MemoryCardText(
                                    title = memory.title,
                                    meta = "Voice",
                                    onClick = { onNavigateToMemoryDetail(memory.id) },
                                    modifier = Modifier.fillMaxWidth()
                                )
                            }
                        }
                    }
                    item {
                        Spacer(modifier = Modifier.height(32.dp))
                    }
                }
            }
        }
    }
}
