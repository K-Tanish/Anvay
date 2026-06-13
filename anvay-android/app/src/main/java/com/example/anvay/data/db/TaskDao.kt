package com.example.anvay.data.db

import androidx.room.*
import kotlinx.coroutines.flow.Flow

// ─────────────────────────────────────────────────────────────
//  TaskDao — all database operations for checklist tasks
// ─────────────────────────────────────────────────────────────

@Dao
interface TaskDao {

    // ── Write ─────────────────────────────────────────────────

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertTask(task: TaskEntity)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertTasks(tasks: List<TaskEntity>)

    @Delete
    suspend fun deleteTask(task: TaskEntity)

    @Query("DELETE FROM tasks WHERE id = :id")
    suspend fun deleteTaskById(id: String)

    @Query("UPDATE tasks SET isDone = :isDone WHERE id = :id")
    suspend fun setTaskDone(id: String, isDone: Boolean)

    // ── Read ──────────────────────────────────────────────────

    /** All auto-recalled tasks (from memory extraction) newest-first. */
    @Query("SELECT * FROM tasks WHERE isAutoRecalled = 1 ORDER BY createdAt DESC")
    fun getAutoRecalledTasks(): Flow<List<TaskEntity>>

    /** All manually-added tasks newest-first. */
    @Query("SELECT * FROM tasks WHERE isAutoRecalled = 0 ORDER BY createdAt DESC")
    fun getManualTasks(): Flow<List<TaskEntity>>

    /** Count of all pending (not done) tasks. */
    @Query("SELECT COUNT(*) FROM tasks WHERE isDone = 0")
    fun getPendingTaskCount(): Flow<Int>

    /** Check if an auto-recalled task already exists for a given memory. */
    @Query("SELECT COUNT(*) FROM tasks WHERE sourceMemoryId = :memoryId AND isAutoRecalled = 1")
    suspend fun autoRecallTaskExistsForMemory(memoryId: String): Int
}
