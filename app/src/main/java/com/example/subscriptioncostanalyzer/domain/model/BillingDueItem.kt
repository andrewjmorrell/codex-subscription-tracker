package com.example.subscriptioncostanalyzer.domain.model

import java.time.LocalDate

data class BillingDueItem(
    val subscription: Subscription,
    val dueDate: LocalDate,
    val daysUntilDue: Long,
)
