package com.example.anvay.ui.screens

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.anvay.data.prefs.UserPreferences
import com.example.anvay.data.repository.MemoryRepository
import com.example.anvay.theme.*
import com.example.anvay.ui.components.BottomNavBar
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class ProfileViewModel @Inject constructor(
    private val memoryRepo: MemoryRepository,
    private val userPrefs: UserPreferences
) : ViewModel() {

    val userName: StateFlow<String> = userPrefs.userName
        .stateIn(viewModelScope, SharingStarted.Eagerly, "")

    // Real stats would be queried from Room
    val totalMemories = 12
    val streakDays = 3
    val topTags = listOf("ideas", "journal", "project")
}

@Composable
fun ProfileScreen(
    onNavigateHome: () -> Unit,
    onNavigateToChecklist: () -> Unit,
    onNavigateToRecall: () -> Unit,
    viewModel: ProfileViewModel = hiltViewModel()
) {
    val userName by viewModel.userName.collectAsState()

    Scaffold(
        bottomBar = {
            BottomNavBar(
                currentRoute = "profile",
                onDestinationClick = { route ->
                    when (route) {
                        "home" -> onNavigateHome()
                        "checklist" -> onNavigateToChecklist()
                        "recall" -> onNavigateToRecall()
                        "profile" -> {}
                    }
                }
            )
        }
    ) { padding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(WarmIvory)
                .padding(padding)
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Spacer(modifier = Modifier.height(24.dp))
            
            // Avatar
            Box(
                modifier = Modifier
                    .size(80.dp)
                    .clip(CircleShape)
                    .background(DeepTeal),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    text = userName.take(1).uppercase(),
                    style = DisplayStyle,
                    color = WarmIvory
                )
            }
            
            Spacer(modifier = Modifier.height(16.dp))
            
            Text(
                text = userName,
                style = H1Style,
                color = DeepMaroon
            )
            
            Text(
                text = "Member since 2026",
                style = BodySmStyle,
                color = ForegroundMuted
            )
            
            Spacer(modifier = Modifier.height(40.dp))
            
            // Stats Strip
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceEvenly
            ) {
                StatItem(value = viewModel.totalMemories.toString(), label = "Memories")
                StatItem(value = viewModel.streakDays.toString(), label = "Day Streak")
            }
            
            Spacer(modifier = Modifier.height(48.dp))
            
            // Settings Rows
            Column(
                modifier = Modifier.fillMaxWidth(),
                verticalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                Text("SETTINGS", style = EyebrowStyle, color = ForegroundMuted)
                
                SettingsRow(title = "Export Data")
                SettingsRow(title = "Notifications")
                SettingsRow(title = "Privacy & Security")
            }
        }
    }
}

@Composable
fun StatItem(value: String, label: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = value, style = H2Style, color = DeepMaroon)
        Text(text = label, style = BodySmStyle, color = ForegroundMuted)
    }
}

@Composable
fun SettingsRow(title: String) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { /* TODO */ }
            .padding(vertical = 12.dp),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically
    ) {
        Text(text = title, style = BodyStyle, color = DeepMaroon)
        Icon(androidx.compose.material.icons.Icons.Default.KeyboardArrowRight, contentDescription = null, tint = ForegroundMuted)
    }
}
