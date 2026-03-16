package com.example.subscriptioncostanalyzer.domain.repository

import com.example.subscriptioncostanalyzer.domain.model.ReminderType
import kotlinx.coroutines.flow.Flow

data class SettingsState(
    val currencySymbol: String = "$",
    val reminderType: ReminderType = ReminderType.ONE_DAY_BEFORE,
    val defaultCategories: List<String> = listOf(
        "Streaming",
        "AI Tools",
        "Productivity",
        "Fitness",
        "Cloud",
        "Software",
    ),
    val themeMode: String = "System",
)

interface SettingsRepository {
    val settings: Flow<SettingsState>
    suspend fun updateCurrencySymbol(value: String)
    suspend fun updateReminderType(value: ReminderType)
    suspend fun updateDefaultCategories(value: List<String>)
    suspend fun updateThemeMode(value: String)
}
