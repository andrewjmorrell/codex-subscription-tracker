package com.example.subscriptioncostanalyzer.ui.dashboard

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.example.subscriptioncostanalyzer.ui.components.AppCard
import com.example.subscriptioncostanalyzer.ui.components.SubscriptionRow
import com.example.subscriptioncostanalyzer.util.formatCurrency
import com.example.subscriptioncostanalyzer.util.toDisplayDate

@Composable
fun DashboardScreen(
    onViewAllSubscriptions: () -> Unit,
    onOpenUpcomingBills: () -> Unit,
    viewModel: DashboardViewModel = hiltViewModel(),
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    LazyColumn(
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        item {
            AppCard(title = "Overview") {
                Text("Monthly spend: ${uiState.monthlyTotal.formatCurrency(uiState.currencySymbol)}")
                Text("Yearly spend: ${uiState.yearlyTotal.formatCurrency(uiState.currencySymbol)}")
                Text("Active subscriptions: ${uiState.activeSubscriptionCount}")
            }
        }
        item {
            AppCard(title = "Top subscriptions") {
                if (uiState.topSubscriptions.isEmpty()) {
                    Text("No active subscriptions yet.")
                } else {
                    uiState.topSubscriptions.forEach { subscription ->
                        SubscriptionRow(
                            subscription = subscription,
                            currencySymbol = uiState.currencySymbol,
                        )
                    }
                }
                Button(onClick = onViewAllSubscriptions) {
                    Text("Manage subscriptions")
                }
            }
        }
        item {
            AppCard(title = "Category totals") {
                if (uiState.categoryTotals.isEmpty()) {
                    Text("Add subscriptions to see category totals.")
                } else {
                    uiState.categoryTotals.forEach { total ->
                        Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
                            Text(total.category)
                            Text(total.monthlyAmount.formatCurrency(uiState.currencySymbol))
                        }
                    }
                }
            }
        }
        item {
            AppCard(title = "Upcoming billing") {
                if (uiState.upcomingBills.isEmpty()) {
                    Text("No bills due in the next 30 days.")
                } else {
                    uiState.upcomingBills.forEach { item ->
                        Text("${item.subscription.name} • ${item.dueDate.toDisplayDate()}")
                    }
                }
                Button(onClick = onOpenUpcomingBills) {
                    Text("View all upcoming bills")
                }
            }
        }
    }
}
