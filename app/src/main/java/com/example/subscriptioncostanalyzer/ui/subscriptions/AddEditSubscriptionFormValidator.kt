package com.example.subscriptioncostanalyzer.ui.subscriptions

object AddEditSubscriptionFormValidator {

    fun validate(name: String, amount: String): String? {
        if (name.isBlank()) return "Name is required."
        val amountValue = amount.toDoubleOrNull() ?: return "Amount must be a valid number."
        if (amountValue <= 0.0) return "Amount must be positive."
        return null
    }
}
