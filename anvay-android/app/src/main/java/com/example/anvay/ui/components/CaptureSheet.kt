package com.example.anvay.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.unit.dp
import com.example.anvay.theme.*

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CaptureSheet(
    onDismiss: () -> Unit,
    onSaveMemory: (type: String, body: String, title: String?) -> Unit
) {
    val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
    var selectedTab by remember { mutableStateOf(0) }
    var textInput by remember { mutableStateOf("") }
    
    val tabs = listOf(
        Pair("Text", Icons.Outlined.Edit),
        Pair("Voice", Icons.Outlined.Phone),
        Pair("Photo", Icons.Outlined.AccountBox),
        Pair("Link", Icons.Outlined.Share)
    )

    ModalBottomSheet(
        onDismissRequest = onDismiss,
        sheetState = sheetState,
        containerColor = WarmIvory,
        shape = RoundedCornerShape(topStart = 16.dp, topEnd = 16.dp),
        dragHandle = { BottomSheetDefaults.DragHandle(color = BorderColor) }
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(horizontal = 24.dp)
                .padding(bottom = 32.dp)
        ) {
            Text(
                text = "Capture Memory",
                style = H2Style,
                color = DeepMaroon
            )
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Tabs
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                tabs.forEachIndexed { index, (label, icon) ->
                    val isSelected = selectedTab == index
                    Box(
                        modifier = Modifier
                            .weight(1f)
                            .clip(AnvayShapes.pill)
                            .background(if (isSelected) DeepTeal else SurfaceRaised)
                            .clickable { selectedTab = index }
                            .padding(vertical = 12.dp),
                        contentAlignment = Alignment.Center
                    ) {
                        Icon(
                            imageVector = icon,
                            contentDescription = label,
                            tint = if (isSelected) WarmIvory else DeepMaroon,
                            modifier = Modifier.size(20.dp)
                        )
                    }
                }
            }
            
            Spacer(modifier = Modifier.height(24.dp))
            
            // Content
            when (selectedTab) {
                0 -> {
                    // Text
                    AnvayInput(
                        value = textInput,
                        onValueChange = { textInput = it },
                        placeholder = "What's on your mind?",
                        modifier = Modifier
                            .fillMaxWidth()
                            .heightIn(min = 120.dp)
                    )
                }
                1 -> {
                    // Voice (stub)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clip(AnvayShapes.md)
                            .background(SurfaceRaised),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Voice recording stub...", style = BodyStyle, color = ForegroundMuted)
                    }
                }
                2 -> {
                    // Photo (stub)
                    Box(
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(120.dp)
                            .clip(AnvayShapes.md)
                            .background(SurfaceRaised),
                        contentAlignment = Alignment.Center
                    ) {
                        Text("Photo picker stub...", style = BodyStyle, color = ForegroundMuted)
                    }
                }
                3 -> {
                    // Link
                    AnvayInput(
                        value = textInput,
                        onValueChange = { textInput = it },
                        placeholder = "Paste a URL here...",
                        modifier = Modifier.fillMaxWidth()
                    )
                }
            }
            
            Spacer(modifier = Modifier.height(32.dp))
            
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(16.dp)
            ) {
                AnvayButtonSecondary(
                    label = "Cancel",
                    onClick = onDismiss,
                    modifier = Modifier.weight(1f)
                )
                AnvayButtonPrimary(
                    label = "Save",
                    onClick = {
                        val type = when (selectedTab) {
                            0 -> "TEXT"
                            1 -> "VOICE"
                            2 -> "PHOTO"
                            else -> "LINK"
                        }
                        onSaveMemory(type, textInput, null)
                        onDismiss()
                    },
                    modifier = Modifier.weight(1f),
                    enabled = textInput.isNotBlank() || selectedTab in 1..2
                )
            }
        }
    }
}
