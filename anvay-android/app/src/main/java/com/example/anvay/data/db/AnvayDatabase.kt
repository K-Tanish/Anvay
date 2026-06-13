package com.example.anvay.data.db

import androidx.room.Database
import androidx.room.RoomDatabase

// ─────────────────────────────────────────────────────────────
//  AnvayDatabase — Room database
//
//  Version 1 — MVP schema
//  FTS4 virtual table (memories_fts) is created automatically
//  by Room when MemoryFtsEntity is listed as an entity.
// ─────────────────────────────────────────────────────────────

@Database(
    entities = [
        MemoryEntity::class,
        MemoryFtsEntity::class,
        TaskEntity::class
    ],
    version = 1,
    exportSchema = true
)
abstract class AnvayDatabase : RoomDatabase() {
    abstract fun memoryDao(): MemoryDao
    abstract fun taskDao(): TaskDao
}
