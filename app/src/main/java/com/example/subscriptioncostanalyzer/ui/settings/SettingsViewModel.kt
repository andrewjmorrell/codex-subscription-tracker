package com.example.subscriptioncostanalyzer.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.model.ReminderType
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SettingsScreenUiState(
    val currencySymbol: String = "$",
    val reminderType: ReminderType = ReminderType.ONE_DAY_BEFORE,
    val defaultCategoriesInput: String = "",
    val themeMode: String = "System",
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<SettingsScreenUiState> = settingsRepository.settings.map { settings ->
        SettingsScreenUiState(
            currencySymbol = settings.currencySymbol,
            reminderType = settings.reminderType,
            defaultCategoriesInput = settings.defaultCategories.joinToString(", "),
            themeMode = settings.themeMode,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        SettingsScreenUiState(),
    )

    fun updateCurrencySymbol(value: String) {
        viewModelScope.launch { settingsRepository.updateCurrencySymbol(value.ifBlank { "$" }) }
    }

    fun updateReminderType(value: ReminderType) {
        viewModelScope.launch { settingsRepository.updateReminderType(value) }
    }

    fun updateDefaultCategories(value: String) {
        viewModelScope.launch {
            settingsRepository.updateDefaultCategories(value.split(",").map { it.trim() }.filter { it.isNotBlank() })
        }
    }

    fun updateThemeMode(value: String) {
        viewModelScope.launch { settingsRepository.updateThemeMode(value) }
    }
}
