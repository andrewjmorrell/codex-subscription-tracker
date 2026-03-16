package com.example.subscriptioncostanalyzer.ui.dashboard

import com.example.subscriptioncostanalyzer.domain.model.BillingDueItem
import com.example.subscriptioncostanalyzer.domain.model.CategoryTotal
import com.example.subscriptioncostanalyzer.domain.model.Subscription

data class DashboardUiState(
    val monthlyTotal: Double = 0.0,
    val yearlyTotal: Double = 0.0,
    val activeSubscriptionCount: Int = 0,
    val topSubscriptions: List<Subscription> = emptyList(),
    val categoryTotals: List<CategoryTotal> = emptyList(),
    val upcomingBills: List<BillingDueItem> = emptyList(),
    val currencySymbol: String = "$",
)
