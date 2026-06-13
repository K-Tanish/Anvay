package com.example.anvay.data.repository

import com.example.anvay.data.db.MemoryDao
import com.example.anvay.data.db.MemoryEntity
import com.example.anvay.data.db.MemoryType
import com.example.anvay.data.db.TaskDao
import com.example.anvay.data.db.TaskEntity
import kotlinx.coroutines.flow.Flow
import java.util.Calendar
import java.util.UUID
import javax.inject.Inject
import javax.inject.Singleton

// ─────────────────────────────────────────────────────────────
//  MemoryRepository — single source of truth for all memories
// ─────────────────────────────────────────────────────────────

@Singleton
class MemoryRepository @Inject constructor(
    private val memoryDao: MemoryDao,
    private val taskDao: TaskDao
) {

    // ── Reads ──────────────────────────────────────────────────

    fun getAllMemories(): Flow<List<MemoryEntity>> =
        memoryDao.getAllMemories()

    fun getMemoryCount(): Flow<Int> =
        memoryDao.getMemoryCount()

    suspend fun getMemoryById(id: String): MemoryEntity? =
        memoryDao.getMemoryById(id)

    suspend fun getOnThisDayMemories(): List<MemoryEntity> {
        val cal = Calendar.getInstance()
        val dayOfYear = cal.get(Calendar.DAY_OF_YEAR)
        val year = cal.get(Calendar.YEAR)
        return memoryDao.getOnThisDayMemories(dayOfYear, year)
    }

    // ── Search ─────────────────────────────────────────────────

    /**
     * Full-text search with optional date range.
     * Sanitises the raw query into an FTS MATCH expression.
     * afterMs / beforeMs = 0 means unbounded.
     */
    fun searchMemories(
        rawQuery: String,
        afterMs: Long = 0L,
        beforeMs: Long = 0L
    ): Flow<List<MemoryEntity>> {
        val ftsQuery = buildFtsQuery(rawQuery)
        return if (afterMs == 0L && beforeMs == 0L) {
            memoryDao.searchMemories(ftsQuery)
        } else {
            memoryDao.searchMemoriesFiltered(ftsQuery, afterMs, beforeMs)
        }
    }

    /**
     * Converts a natural-language query into FTS4 MATCH syntax.
     * Each word gets a trailing * for prefix matching.
     * e.g. "priya berlin" → "priya* berlin*"
     */
    private fun buildFtsQuery(raw: String): String =
        raw.trim()
            .split("\\s+".toRegex())
            .filter { it.isNotEmpty() }
            .joinToString(" ") { "${it.lowercase()}*" }

    // ── Write ──────────────────────────────────────────────────

    /**
     * Insert a new memory. Automatically:
     *   1. Extracts auto-tags (#People, #Places, #Ideas, #Things, #Food, #Work)
     *   2. Extracts people names (simple capitalised-word heuristic)
     *   3. Flags isTask if action language is detected
     *   4. If isTask, creates an auto-recalled TaskEntity
     */
    suspend fun saveMemory(
        type: MemoryType,
        body: String,
        mediaPath: String? = null,
        linkUrl: String? = null,
        linkTitle: String? = null,
        place: String? = null,
        manualTags: List<String> = emptyList()
    ): MemoryEntity {
        val id = UUID.randomUUID().toString()
        val now = System.currentTimeMillis()

        val autoTags  = extractTags(body)
        val allTags   = (manualTags + autoTags).distinct()
        val people    = extractPeople(body)
        val isTask    = detectsActionLanguage(body)
        val title     = buildTitle(type, body, linkTitle)

        val entity = MemoryEntity(
            id          = id,
            type        = type.name,
            title       = title,
            body        = body,
            mediaPath   = mediaPath,
            linkUrl     = linkUrl,
            linkTitle   = linkTitle,
            tags        = allTags.joinToString(","),
            people      = people.joinToString(","),
            place       = place,
            createdAt   = now,
            isTask      = isTask
        )

        memoryDao.insertMemory(entity)

        // Auto-surface as a task if action language detected
        if (isTask) {
            val existing = taskDao.autoRecallTaskExistsForMemory(id)
            if (existing == 0) {
                taskDao.insertTask(
                    TaskEntity(
                        id              = UUID.randomUUID().toString(),
                        text            = title,
                        isDone          = false,
                        isAutoRecalled  = true,
                        sourceMemoryId  = id,
                        originDate      = now,
                        createdAt       = now
                    )
                )
            }
        }

        return entity
    }

    suspend fun deleteMemory(id: String) {
        memoryDao.deleteMemoryById(id)
    }

    // ── Auto-tagging ───────────────────────────────────────────

    private val tagKeywords = mapOf(
        "#People"  to listOf("met", "with", "priya", "rohan", "arjun", "neha", "meera",
                              "siddharth", "aditya", "call", "intro", "introduce", "friend",
                              "colleague", "coffee", "dinner", "lunch", "catch up"),
        "#Places"  to listOf("restaurant", "cafe", "hotel", "airport", "station", "garden",
                              "park", "street", "market", "city", "town", "bangalore",
                              "delhi", "mumbai", "hyderabad", "lodhi", "church st"),
        "#Food"    to listOf("food", "eat", "restaurant", "cafe", "bread", "coffee", "dish",
                              "menu", "recipe", "taste", "meal", "lunch", "dinner", "breakfast",
                              "sourdough", "croissant"),
        "#Ideas"   to listOf("idea", "think", "concept", "project", "startup", "build",
                              "create", "design", "explore", "possibility", "maybe", "what if"),
        "#Work"    to listOf("work", "meeting", "project", "client", "deadline", "task",
                              "presentation", "report", "team", "sprint", "launch"),
        "#Things"  to listOf("buy", "price", "cost", "product", "item", "purchase",
                              "recommend", "suggested", "wishlist")
    )

    private fun extractTags(text: String): List<String> {
        val lower = text.lowercase()
        return tagKeywords.entries
            .filter { (_, keywords) -> keywords.any { kw -> lower.contains(kw) } }
            .map { (tag, _) -> tag }
    }

    // Simple heuristic: words starting with capital letter not at sentence start
    private fun extractPeople(text: String): List<String> {
        val words = text.split("\\s+".toRegex())
        val people = mutableListOf<String>()
        words.forEachIndexed { i, word ->
            val clean = word.trimEnd('.', ',', '!', '?')
            if (i > 0 && clean.length > 2 && clean[0].isUpperCase() && clean.all { it.isLetter() }) {
                // Exclude common sentence-start words and place names already tagged
                val exclude = setOf("I", "The", "A", "An", "It", "We", "She", "He", "They",
                    "My", "His", "Her", "Our", "This", "That", "What", "How", "When",
                    "Berlin", "Bangalore", "Delhi", "Mumbai", "Hyderabad")
                if (clean !in exclude) people.add(clean)
            }
        }
        return people.distinct().take(5)
    }

    /**
     * Detects action / task language to flag isTask.
     * Triggers on common follow-up / to-do patterns.
     */
    private fun detectsActionLanguage(text: String): Boolean {
        val lower = text.lowercase()
        val triggers = listOf(
            "follow up", "follow-up", "remind me", "need to", "have to",
            "must", "should", "don't forget", "to-do", "todo",
            "pick up", "book", "call", "reply to", "email", "send",
            "schedule", "plan", "look into", "check", "try", "reach out"
        )
        return triggers.any { lower.contains(it) }
    }

    private fun buildTitle(type: MemoryType, body: String, linkTitle: String?): String {
        return when (type) {
            MemoryType.LINK -> linkTitle ?: body.take(80)
            else -> {
                // Take the first sentence or first 80 chars
                val firstSentence = body.split(Regex("[.!?]")).firstOrNull()?.trim() ?: ""
                if (firstSentence.length in 5..80) firstSentence else body.take(80).trim()
            }
        }
    }
}
