package com.example.anvay.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.staggeredgrid.LazyVerticalStaggeredGrid
import androidx.compose.foundation.lazy.staggeredgrid.StaggeredGridCells
import androidx.compose.foundation.lazy.staggeredgrid.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.db.MemoryEntity
import com.example.anvay.data.prefs.UserPreferences
import com.example.anvay.data.repository.MemoryRepository
import com.example.anvay.theme.*
import com.example.anvay.ui.components.*
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import java.text.SimpleDateFormat
import java.util.*
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(
    private val memoryRepo: MemoryRepository,
    private val userPrefs: UserPreferences
) : ViewModel() {

    val userName: StateFlow<String> = userPrefs.userName
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    val memories: StateFlow<List<MemoryEntity>> = memoryRepo.getAllMemories()
        .stateIn(viewModelScope, SharingStarted.Lazily, emptyList())

    // On This Day logic (stubbed for MVP if empty)
    var onThisDayMemories by mutableStateOf<List<MemoryEntity>>(emptyList())
        private set

    init {
        // Load on this day
    }

    fun saveMemory(type: String, body: String, title: String?) {
        viewModelScope.launch {
            val memoryType = com.example.anvay.data.db.MemoryType.valueOf(type)
            val linkUrl = if (memoryType == com.example.anvay.data.db.MemoryType.LINK) body else null
            val actualBody = if (memoryType == com.example.anvay.data.db.MemoryType.LINK) title ?: body else body
            
            memoryRepo.saveMemory(
                type = memoryType,
                body = actualBody,
                linkUrl = linkUrl,
                linkTitle = title
            )
        }
    }
}

@Composable
fun HomeScreen(
    onNavigateToProfile: () -> Unit,
    onNavigateToCapture: () -> Unit,
    onNavigateToRecall: () -> Unit,
    onNavigateToChecklist: () -> Unit,
    onNavigateToMemoryDetail: (String) -> Unit,
    viewModel: HomeViewModel = hiltViewModel()
) {
    val userName by viewModel.userName.collectAsState()
    val memories by viewModel.memories.collectAsState()
    
    var showCaptureSheet by remember { mutableStateOf(false) }
    
    val currentDateTime = remember {
        SimpleDateFormat("MMM dd, yyyy · hh:mm a", Locale.getDefault()).format(Date()).uppercase()
    }

    if (showCaptureSheet) {
        CaptureSheet(
            onDismiss = { showCaptureSheet = false },
            onSaveMemory = { type, body, title ->
                viewModel.saveMemory(type, body, title)
                showCaptureSheet = false
            }
        )
    }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(
                onClick = { showCaptureSheet = true },
                containerColor = DeepTeal,
                contentColor = WarmIvory,
                shape = CircleShape
            ) {
                Icon(imageVector = Icons.Default.Add, contentDescription = "Capture")
            }
        },
        bottomBar = {
            BottomNavBar(
                currentRoute = "home",
                onDestinationClick = { route ->
                    when (route) {
                        "home" -> {}
                        "checklist" -> onNavigateToChecklist()
                        "recall" -> onNavigateToRecall()
                        "profile" -> onNavigateToProfile()
                    }
                }
            )
        }
    ) { padding ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmIvory)
                .padding(padding)
        ) {
            GridBackground()

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(horizontal = 24.dp)
            ) {
                Spacer(modifier = Modifier.height(32.dp))
                
                // Top Bar
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.SpaceBetween,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Text(
                            text  = "Anvay",
                            style = DisplayStyle,
                            color = DeepMaroon
                        )
                        Spacer(modifier = Modifier.width(8.dp))
                        SparkGlyph(size = 14.dp, color = TerracottaGold)
                    }
                    
                    Box(
                        modifier = Modifier
                            .size(40.dp)
                            .clip(CircleShape)
                            .background(DeepTeal)
                            .clickable(onClick = onNavigateToProfile),
                        contentAlignment = Alignment.Center
                    ) {
                        Text(
                            text = userName.take(1).uppercase(),
                            style = BodySmMediumStyle,
                            color = WarmIvory
                        )
                    }
                }

                Spacer(modifier = Modifier.height(24.dp))
                
                Text(
                    text = currentDateTime,
                    style = MonoStyle,
                    color = ForegroundMuted
                )
                
                Spacer(modifier = Modifier.height(8.dp))
                
                Text(
                    text = "What do you want to remember?",
                    style = DisplayStyle.copy(lineHeight = 48.sp),
                    color = DeepMaroon
                )

                Spacer(modifier = Modifier.height(24.dp))

                // Compact Recall Bar (Placeholder for Stage 6)
                Box(
                    modifier = Modifier
                        .fillMaxWidth()
                        .clip(AnvayShapes.pill)
                        .background(SurfaceRaised)
                        .clickable(onClick = onNavigateToRecall)
                        .padding(horizontal = 16.dp, vertical = 12.dp)
                ) {
                    Text(
                        text = "Recall a memory...",
                        style = BodySmStyle,
                        color = ForegroundMuted
                    )
                }

                Spacer(modifier = Modifier.height(32.dp))

                Text(
                    text = "RECENT MEMORIES",
                    style = EyebrowStyle,
                    color = ForegroundMuted
                )
                
                Spacer(modifier = Modifier.height(16.dp))

                // Masonry Grid
                LazyVerticalStaggeredGrid(
                    columns = StaggeredGridCells.Fixed(2),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                    verticalItemSpacing = 12.dp,
                    modifier = Modifier.fillMaxSize()
                ) {
                    items(memories) { memory ->
                        when (memory.type) {
                            "TEXT" -> {
                                MemoryCardText(
                                    title = memory.title,
                                    meta = SimpleDateFormat("MMM dd", Locale.getDefault()).format(Date(memory.createdAt)),
                                    onClick = { onNavigateToMemoryDetail(memory.id) }
                                )
                            }
                            "LINK" -> {
                                MemoryCardQuote(
                                    quote = memory.body,
                                    meta = "Link",
                                    onClick = { onNavigateToMemoryDetail(memory.id) }
                                )
                            }
                            "PHOTO" -> {
                                MemoryCardPhoto(
                                    title = memory.title,
                                    meta = "Photo",
                                    label = memory.place ?: "",
                                    onClick = { onNavigateToMemoryDetail(memory.id) }
                                )
                            }
                            else -> {
                                MemoryCardText(
                                    title = memory.title,
                                    meta = "Voice",
                                    onClick = { onNavigateToMemoryDetail(memory.id) }
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}
