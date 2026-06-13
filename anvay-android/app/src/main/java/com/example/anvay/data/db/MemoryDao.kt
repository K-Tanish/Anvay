package com.example.anvay.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ─────────────────────────────────────────────────────────────
//  MemoryDao — all database operations for memories
// ─────────────────────────────────────────────────────────────

@Dao
interface MemoryDao {

    // ── Write ─────────────────────────────────────────────────

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertMemory(memory: MemoryEntity)

    @Delete
    suspend fun deleteMemory(memory: MemoryEntity)

    @Query("DELETE FROM memories WHERE id = :id")
    suspend fun deleteMemoryById(id: String)

    // ── Read — all ────────────────────────────────────────────

    /** All memories newest-first. Used for home feed. */
    @Query("SELECT * FROM memories ORDER BY createdAt DESC")
    fun getAllMemories(): Flow<List<MemoryEntity>>

    /** Memories from today only. */
    @Query("SELECT * FROM memories WHERE createdAt >= :startOfDay ORDER BY createdAt DESC")
    fun getTodayMemories(startOfDay: Long): Flow<List<MemoryEntity>>

    /** Single memory by ID. */
    @Query("SELECT * FROM memories WHERE id = :id LIMIT 1")
    suspend fun getMemoryById(id: String): MemoryEntity?

    // ── Read — search ─────────────────────────────────────────

    /**
     * FTS4 full-text search across title, body, tags, people.
     * Returns matching memory entities joined via rowid.
     * Query supports prefix wildcards: "priya*"
     */
    @Query("""
        SELECT memories.* FROM memories
        INNER JOIN memories_fts ON memories.rowid = memories_fts.rowid
        WHERE memories_fts MATCH :query
        ORDER BY memories.createdAt DESC
    """)
    fun searchMemories(query: String): Flow<List<MemoryEntity>>

    /**
     * Date-filtered FTS search.
     * afterMs / beforeMs are epoch timestamps (0 = unbounded).
     */
    @Query("""
        SELECT memories.* FROM memories
        INNER JOIN memories_fts ON memories.rowid = memories_fts.rowid
        WHERE memories_fts MATCH :query
          AND (:afterMs  = 0 OR memories.createdAt >= :afterMs)
          AND (:beforeMs = 0 OR memories.createdAt <= :beforeMs)
        ORDER BY memories.createdAt DESC
    """)
    fun searchMemoriesFiltered(
        query: String,
        afterMs: Long,
        beforeMs: Long
    ): Flow<List<MemoryEntity>>

    // ── Read — tasks ──────────────────────────────────────────

    /** Memories flagged as containing action items — for Checklist auto-recall. */
    @Query("SELECT * FROM memories WHERE isTask = 1 ORDER BY createdAt DESC")
    suspend fun getTaskMemories(): List<MemoryEntity>

    // ── Stats ─────────────────────────────────────────────────

    @Query("SELECT COUNT(*) FROM memories")
    fun getMemoryCount(): Flow<Int>

    // ── "On this day" ─────────────────────────────────────────

    /**
     * Memories from the same day-of-year in prior years.
     * dayOfYear: e.g. 145 for May 25.
     * currentYear: used to exclude this year.
     */
    @Query("""
        SELECT * FROM memories
        WHERE CAST(strftime('%j', datetime(createdAt / 1000, 'unixepoch')) AS INTEGER) = :dayOfYear
          AND CAST(strftime('%Y', datetime(createdAt / 1000, 'unixepoch')) AS INTEGER) < :currentYear
        ORDER BY createdAt DESC
        LIMIT 5
    """)
    suspend fun getOnThisDayMemories(dayOfYear: Int, currentYear: Int): List<MemoryEntity>
}
