package com.example.anvay.data.repository

import com.example.anvay.data.db.TaskDao
import com.example.anvay.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

// ─────────────────────────────────────────────────────────────
//  TaskRepository — single source of truth for the Checklist
// ─────────────────────────────────────────────────────────────

@Singleton
class TaskRepository @Inject constructor(
    private val taskDao: TaskDao
) {

    // ── Reads ──────────────────────────────────────────────────

    fun getAutoRecalledTasks(): Flow<List<TaskEntity>> =
        taskDao.getAutoRecalledTasks()

    fun getManualTasks(): Flow<List<TaskEntity>> =
        taskDao.getManualTasks()

    fun getPendingTaskCount(): Flow<Int> =
        taskDao.getPendingTaskCount()

    // ── Write ──────────────────────────────────────────────────

    /**
     * Add a manual task (user-entered from the Checklist screen).
     */
    suspend fun addManualTask(text: String) {
        taskDao.insertTask(
            TaskEntity(
                id             = UUID.randomUUID().toString(),
                text           = text,
                isDone         = false,
                isAutoRecalled = false,
                sourceMemoryId = null,
                originDate     = null,
                createdAt      = System.currentTimeMillis()
            )
        )
    }

    suspend fun toggleTask(id: String, isDone: Boolean) {
        taskDao.setTaskDone(id, isDone)
    }

    suspend fun deleteTask(id: String) {
        taskDao.deleteTaskById(id)
    }
}
