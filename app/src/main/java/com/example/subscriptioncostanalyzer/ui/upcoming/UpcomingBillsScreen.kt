package com.example.subscriptioncostanalyzer.ui.upcoming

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
import com.example.subscriptioncostanalyzer.util.toDisplayDate

@Composable
fun UpcomingBillsScreen(
    viewModel: UpcomingBillsViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(verticalArrangement = Arrangement.spacedBy(16.dp)) {
        item {
            Text("Upcoming bills", style = MaterialTheme.typography.headlineMedium)
        }
        if (uiState.bills.isEmpty()) {
            item {
                Text("No bills due in the next 30 days.")
            }
        } else {
            items(uiState.bills, key = { it.subscription.id }) { bill ->
                AppCard(title = "${bill.subscription.name} • ${viewModel.labelForDate(bill.dueDate)}") {
                    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                        Text(bill.dueDate.toDisplayDate())
                        Text(bill.subscription.amount.formatCurrency(uiState.currencySymbol))
                    }
                    Text("${bill.subscription.category} • ${bill.subscription.billingCycle.label}")
                }
            }
        }
    }
}
