package com.example.subscriptioncostanalyzer.domain.model

enum class ReminderType(val daysBefore: Long, val label: String) {
    SAME_DAY(daysBefore = 0, label = "Same day"),
    ONE_DAY_BEFORE(daysBefore = 1, label = "1 day before"),
    THREE_DAYS_BEFORE(daysBefore = 3, label = "3 days before"),
}
