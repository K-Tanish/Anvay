package com.example.anvay.data.model

// ─────────────────────────────────────────────────────────────
//  DateFilter — recall screen time filter options
// ─────────────────────────────────────────────────────────────

enum class DateFilter(val label: String) {
    ALL_TIME("All time"),
    TODAY("Today"),
    YESTERDAY("Yesterday"),
    THIS_WEEK("This week");

    companion object {
        val allLabels = DateFilter.values().map { it.label }
    }
}

/**
 * Converts a DateFilter to epoch ms bounds for DAO queries.
 * Returns Pair(afterMs, beforeMs) — 0 means unbounded.
 */
fun DateFilter.toEpochRange(): Pair<Long, Long> {
    val now = System.currentTimeMillis()
    val day = 86_400_000L  // ms per day

    return when (this) {
        DateFilter.ALL_TIME  -> 0L to 0L
        DateFilter.TODAY     -> {
            val startOfDay = (now / day) * day
            startOfDay to 0L
        }
        DateFilter.YESTERDAY -> {
            val startOfToday = (now / day) * day
            (startOfToday - day) to startOfToday
        }
        DateFilter.THIS_WEEK -> {
            val startOfWeek = (now / day) * day - (6 * day)
            startOfWeek to 0L
        }
    }
}
