package com.example.subscriptioncostanalyzer.ui.settings

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.subscriptioncostanalyzer.domain.model.ReminderType
import com.example.subscriptioncostanalyzer.ui.components.ScreenContainer

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SettingsScreen(
    viewModel: SettingsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var reminderExpanded by remember { mutableStateOf(false) }
    var themeExpanded by remember { mutableStateOf(false) }

    ScreenContainer {
        Text("Settings", style = MaterialTheme.typography.headlineMedium)
        OutlinedTextField(
            value = uiState.currencySymbol,
            onValueChange = viewModel::updateCurrencySymbol,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Currency symbol") },
        )
        ExposedDropdownMenuBox(
            expanded = reminderExpanded,
            onExpandedChange = { reminderExpanded = !reminderExpanded },
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                readOnly = true,
                value = uiState.reminderType.label,
                onValueChange = {},
                label = { Text("Reminder timing") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = reminderExpanded) },
            )
            DropdownMenu(expanded = reminderExpanded, onDismissRequest = { reminderExpanded = false }) {
                ReminderType.entries.forEach { type ->
                    DropdownMenuItem(
                        text = { Text(type.label) },
                        onClick = {
                            viewModel.updateReminderType(type)
                            reminderExpanded = false
                        },
                    )
                }
            }
        }
        OutlinedTextField(
            value = uiState.defaultCategoriesInput,
            onValueChange = viewModel::updateDefaultCategories,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Default categories") },
            supportingText = { Text("Comma-separated values") },
        )
        ExposedDropdownMenuBox(
            expanded = themeExpanded,
            onExpandedChange = { themeExpanded = !themeExpanded },
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                readOnly = true,
                value = uiState.themeMode,
                onValueChange = {},
                label = { Text("Theme placeholder") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = themeExpanded) },
            )
            DropdownMenu(expanded = themeExpanded, onDismissRequest = { themeExpanded = false }) {
                listOf("System", "Light", "Dark").forEach { theme ->
                    DropdownMenuItem(
                        text = { Text(theme) },
                        onClick = {
                            viewModel.updateThemeMode(theme)
                            themeExpanded = false
                        },
                    )
                }
            }
        }
    }
}
