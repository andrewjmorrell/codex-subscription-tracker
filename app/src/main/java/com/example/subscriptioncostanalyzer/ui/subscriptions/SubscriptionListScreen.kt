package com.example.subscriptioncostanalyzer.ui.subscriptions

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Add
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.subscriptioncostanalyzer.domain.model.SubscriptionSortOption
import com.example.subscriptioncostanalyzer.ui.components.SubscriptionRow

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun SubscriptionListScreen(
    onAddSubscription: () -> Unit,
    onEditSubscription: (Long) -> Unit,
    viewModel: SubscriptionListViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    var categoryExpanded by remember { mutableStateOf(false) }
    var sortExpanded by remember { mutableStateOf(false) }

    Scaffold(
        floatingActionButton = {
            FloatingActionButton(onClick = onAddSubscription) {
                Icon(Icons.Outlined.Add, contentDescription = "Add subscription")
            }
        },
    ) { padding ->
        LazyColumn(
            modifier = Modifier.fillMaxWidth(),
            contentPadding = padding,
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            item {
                Text(
                    text = "Subscriptions",
                    style = MaterialTheme.typography.headlineMedium,
                )
            }
            item {
                OutlinedTextField(
                    value = uiState.searchQuery,
                    onValueChange = viewModel::updateSearchQuery,
                    modifier = Modifier.fillMaxWidth(),
                    label = { Text("Search by name") },
                )
            }
            item {
                ExposedDropdownMenuBox(
                    expanded = categoryExpanded,
                    onExpandedChange = { categoryExpanded = !categoryExpanded },
                ) {
                    OutlinedTextField(
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        value = uiState.categoryFilter ?: "All categories",
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Category filter") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = categoryExpanded) },
                    )
                    DropdownMenu(expanded = categoryExpanded, onDismissRequest = { categoryExpanded = false }) {
                        DropdownMenuItem(text = { Text("All categories") }, onClick = {
                            viewModel.updateCategoryFilter(null)
                            categoryExpanded = false
                        })
                        uiState.categories.forEach { category ->
                            DropdownMenuItem(text = { Text(category) }, onClick = {
                                viewModel.updateCategoryFilter(category)
                                categoryExpanded = false
                            })
                        }
                    }
                }
            }
            item {
                ExposedDropdownMenuBox(
                    expanded = sortExpanded,
                    onExpandedChange = { sortExpanded = !sortExpanded },
                ) {
                    OutlinedTextField(
                        modifier = Modifier
                            .menuAnchor()
                            .fillMaxWidth(),
                        value = uiState.sortOption.label,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Sort by") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = sortExpanded) },
                    )
                    DropdownMenu(expanded = sortExpanded, onDismissRequest = { sortExpanded = false }) {
                        SubscriptionSortOption.entries.forEach { option ->
                            DropdownMenuItem(text = { Text(option.label) }, onClick = {
                                viewModel.updateSortOption(option)
                                sortExpanded = false
                            })
                        }
                    }
                }
            }
            if (uiState.subscriptions.isEmpty()) {
                item {
                    Text("No subscriptions match the current filters.")
                }
            } else {
                items(uiState.subscriptions, key = { it.id }) { subscription ->
                    SubscriptionRow(
                        subscription = subscription,
                        currencySymbol = uiState.currencySymbol,
                        onEdit = { onEditSubscription(subscription.id) },
                        onDelete = { viewModel.deleteSubscription(subscription) },
                    )
                }
            }
        }
    }
}
