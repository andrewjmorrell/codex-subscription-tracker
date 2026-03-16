package com.example.subscriptioncostanalyzer.ui.analytics

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.subscriptioncostanalyzer.ui.components.AppCard
import com.example.subscriptioncostanalyzer.util.formatCurrency

@Composable
fun AnalyticsScreen(
    viewModel: AnalyticsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Text("Analytics", style = MaterialTheme.typography.headlineMedium)
        }
        item {
            AppCard(title = "Spend summary") {
                Text("Monthly: ${uiState.monthlyTotal.formatCurrency(uiState.currencySymbol)}")
                Text("Yearly: ${uiState.yearlyTotal.formatCurrency(uiState.currencySymbol)}")
                Text("Active vs inactive: ${uiState.activeCount} / ${uiState.inactiveCount}")
            }
        }
        item {
            AppCard(title = "Category totals") {
                uiState.categoryTotals.forEach { total ->
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(total.category)
                        Text(total.monthlyAmount.formatCurrency(uiState.currencySymbol))
                    }
                }
            }
        }
        item {
            AppCard(title = "Most expensive") {
                if (uiState.mostExpensive.isEmpty()) {
                    Text("No subscriptions yet.")
                } else {
                    uiState.mostExpensive.forEach { subscription ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(subscription.name)
                            Text(subscription.amount.formatCurrency(uiState.currencySymbol))
                        }
                    }
                }
            }
        }
    }
}
