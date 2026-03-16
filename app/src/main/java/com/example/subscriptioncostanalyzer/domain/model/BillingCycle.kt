package com.example.subscriptioncostanalyzer.domain.model

enum class BillingCycle(val monthlyFactor: Double, val label: String) {
    WEEKLY(monthlyFactor = 52.0 / 12.0, label = "Weekly"),
    MONTHLY(monthlyFactor = 1.0, label = "Monthly"),
    QUARTERLY(monthlyFactor = 1.0 / 3.0, label = "Quarterly"),
    YEARLY(monthlyFactor = 1.0 / 12.0, label = "Yearly");

    val yearlyFactor: Double
        get() = monthlyFactor * 12.0
}
