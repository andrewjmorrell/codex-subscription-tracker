package com.example.subscriptioncostanalyzer.data.repository

import android.content.Context
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.subscriptioncostanalyzer.domain.model.ReminderType
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SettingsState
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.settingsDataStore by preferencesDataStore(name = "settings")

@Singleton
class OfflineSettingsRepository @Inject constructor(
    @ApplicationContext private val context: Context,
) : SettingsRepository {

    override val settings: Flow<SettingsState> = context.settingsDataStore.data.map { preferences ->
        SettingsState(
            currencySymbol = preferences[CURRENCY_SYMBOL] ?: "$",
            reminderType = preferences[REMINDER_TYPE]?.let(ReminderType::valueOf) ?: ReminderType.ONE_DAY_BEFORE,
            defaultCategories = preferences[DEFAULT_CATEGORIES]
                ?.split("|")
                ?.filter { it.isNotBlank() }
                ?.takeIf { it.isNotEmpty() }
                ?: SettingsState().defaultCategories,
            themeMode = preferences[THEME_MODE] ?: "System",
        )
    }

    override suspend fun updateCurrencySymbol(value: String) {
        context.settingsDataStore.edit { it[CURRENCY_SYMBOL] = value }
    }

    override suspend fun updateReminderType(value: ReminderType) {
        context.settingsDataStore.edit { it[REMINDER_TYPE] = value.name }
    }

    override suspend fun updateDefaultCategories(value: List<String>) {
        context.settingsDataStore.edit { it[DEFAULT_CATEGORIES] = value.joinToString("|") }
    }

    override suspend fun updateThemeMode(value: String) {
        context.settingsDataStore.edit { it[THEME_MODE] = value }
    }

    private companion object {
        val CURRENCY_SYMBOL = stringPreferencesKey("currency_symbol")
        val REMINDER_TYPE = stringPreferencesKey("reminder_type")
        val DEFAULT_CATEGORIES = stringPreferencesKey("default_categories")
        val THEME_MODE = stringPreferencesKey("theme_mode")
    }
}
