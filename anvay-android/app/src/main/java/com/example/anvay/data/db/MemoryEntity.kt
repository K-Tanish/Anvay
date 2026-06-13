package com.example.anvay.data.db

import androidx.room.Entity
import androidx.room.Fts4
import androidx.room.PrimaryKey

// ─────────────────────────────────────────────────────────────
//  MemoryEntity — core memory table
//
//  type: TEXT | VOICE | PHOTO | LINK
//  tags / people: comma-separated strings (stored flat for FTS)
//  isTask: true if auto-tag extraction found action language
// ─────────────────────────────────────────────────────────────

@Entity(tableName = "memories")
data class MemoryEntity(
    @PrimaryKey val id: String,             // UUID
    val type: String,                       // MemoryType enum name
    val title: String,                      // Short display title
    val body: String,                       // Full text / transcription
    val mediaPath: String?,                 // Local file path (photo / audio)
    val linkUrl: String?,                   // URL for LINK type
    val linkTitle: String?,                 // Fetched or manual link title
    val tags: String,                       // "#People,#Places" etc.
    val people: String,                     // "Priya,Rohan" etc.
    val place: String?,                     // Optional location label
    val createdAt: Long,                    // Epoch ms
    val isTask: Boolean = false,            // Auto-extracted action item
    val isFavourite: Boolean = false        // Bookmarked
)

// ─────────────────────────────────────────────────────────────
//  MemoryType — capture surface variants
// ─────────────────────────────────────────────────────────────

enum class MemoryType { TEXT, VOICE, PHOTO, LINK }

// ─────────────────────────────────────────────────────────────
//  MemoryFtsEntity — FTS4 virtual table for full-text search
//
//  Mirrors title + body + tags + people for fast keyword search.
//  The rowid column links back to MemoryEntity.id via contentRowId.
// ─────────────────────────────────────────────────────────────

@Fts4(contentEntity = MemoryEntity::class)
@Entity(tableName = "memories_fts")
data class MemoryFtsEntity(
    val title: String,
    val body: String,
    val tags: String,
    val people: String
)
