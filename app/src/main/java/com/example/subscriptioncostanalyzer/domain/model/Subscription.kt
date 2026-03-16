package com.example.subscriptioncostanalyzer.domain.model

import java.time.LocalDate

data class Subscription(
    val id: Long = 0,
    val name: String = "",
    val amount: Double = 0.0,
    val billingCycle: BillingCycle = BillingCycle.MONTHLY,
    val category: String = "",
    val nextBillingDate: LocalDate = LocalDate.now(),
    val notes: String = "",
    val trialEndDate: LocalDate? = null,
    val isActive: Boolean = true,
    val createdAt: Long = System.currentTimeMillis(),
    val updatedAt: Long = System.currentTimeMillis(),
)
