package com.example.subscriptioncostanalyzer.ui.subscriptions

import com.example.subscriptioncostanalyzer.domain.model.BillingCycle

data class AddEditSubscriptionUiState(
    val id: Long = 0,
    val name: String = "",
    val amount: String = "",
    val billingCycle: BillingCycle = BillingCycle.MONTHLY,
    val category: String = "",
    val nextBillingDate: String = "",
    val notes: String = "",
    val trialEndDate: String = "",
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val availableCategories: List<String> = emptyList(),
    val validationError: String? = null,
    val isSaving: Boolean = false,
)
