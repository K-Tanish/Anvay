package com.example.anvay.data.db

import androidx.room.Entity
import androidx.room.PrimaryKey

// ─────────────────────────────────────────────────────────────
//  TaskEntity — checklist items
//
//  Two origins:
//    isAutoRecalled = true  → surfaced from a memory with isTask=true
//    isAutoRecalled = false → added manually by the user
// ─────────────────────────────────────────────────────────────

@Entity(tableName = "tasks")
data class TaskEntity(
    @PrimaryKey val id: String,             // UUID
    val text: String,                       // Task description
    val isDone: Boolean = false,            // Checked/unchecked state
    val isAutoRecalled: Boolean = false,    // True = surfaced from a memory
    val sourceMemoryId: String? = null,     // Links back to the originating memory
    val originDate: Long? = null,           // Epoch ms of the source memory
    val createdAt: Long                     // Epoch ms when task was created
)
