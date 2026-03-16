package com.example.subscriptioncostanalyzer.ui.subscriptions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.subscriptioncostanalyzer.domain.model.BillingCycle
import com.example.subscriptioncostanalyzer.ui.components.ScreenContainer

@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun AddEditSubscriptionScreen(
    onBack: () -> Unit,
    viewModel: AddEditSubscriptionViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isSaved by viewModel.isSaved.collectAsStateWithLifecycle()
    var billingMenuExpanded by remember { mutableStateOf(false) }

    LaunchedEffect(isSaved) {
        if (isSaved) onBack()
    }

    ScreenContainer {
        Text(
            text = if (uiState.id == 0L) "Add subscription" else "Edit subscription",
            style = MaterialTheme.typography.headlineMedium,
        )
        uiState.validationError?.let { Text(it, color = MaterialTheme.colorScheme.error) }
        OutlinedTextField(
            value = uiState.name,
            onValueChange = viewModel::updateName,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Name") },
        )
        OutlinedTextField(
            value = uiState.amount,
            onValueChange = viewModel::updateAmount,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Amount") },
        )
        ExposedDropdownMenuBox(
            expanded = billingMenuExpanded,
            onExpandedChange = { billingMenuExpanded = !billingMenuExpanded },
        ) {
            OutlinedTextField(
                modifier = Modifier
                    .menuAnchor()
                    .fillMaxWidth(),
                readOnly = true,
                value = uiState.billingCycle.label,
                onValueChange = {},
                label = { Text("Billing cycle") },
                trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = billingMenuExpanded) },
            )
            DropdownMenu(expanded = billingMenuExpanded, onDismissRequest = { billingMenuExpanded = false }) {
                BillingCycle.entries.forEach { cycle ->
                    DropdownMenuItem(
                        text = { Text(cycle.label) },
                        onClick = {
                            viewModel.updateBillingCycle(cycle)
                            billingMenuExpanded = false
                        },
                    )
                }
            }
        }
        OutlinedTextField(
            value = uiState.category,
            onValueChange = viewModel::updateCategory,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Category") },
            supportingText = { Text("Suggested: ${uiState.availableCategories.joinToString()}") },
        )
        OutlinedTextField(
            value = uiState.nextBillingDate,
            onValueChange = viewModel::updateNextBillingDate,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Next billing date") },
            supportingText = { Text("Use YYYY-MM-DD") },
        )
        OutlinedTextField(
            value = uiState.trialEndDate,
            onValueChange = viewModel::updateTrialEndDate,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Trial end date") },
            supportingText = { Text("Optional, YYYY-MM-DD") },
        )
        OutlinedTextField(
            value = uiState.notes,
            onValueChange = viewModel::updateNotes,
            modifier = Modifier.fillMaxWidth(),
            label = { Text("Notes") },
            minLines = 3,
        )
        Column(modifier = Modifier.padding(vertical = 8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
            Text("Active subscription")
            Switch(checked = uiState.isActive, onCheckedChange = viewModel::updateActive)
        }
        Button(
            modifier = Modifier.fillMaxWidth(),
            onClick = viewModel::saveSubscription,
            enabled = !uiState.isSaving,
        ) {
            Text(if (uiState.isSaving) "Saving..." else "Save subscription")
        }
        TextButton(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Cancel")
        }
    }
}
