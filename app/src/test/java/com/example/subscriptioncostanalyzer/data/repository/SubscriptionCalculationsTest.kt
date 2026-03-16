package com.example.subscriptioncostanalyzer.data.repository

import com.example.subscriptioncostanalyzer.domain.model.BillingCycle
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.util.SubscriptionCalculations
import java.time.LocalDate
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
import org.junit.Test

class SubscriptionCalculationsTest {

    private val sampleSubscriptions = listOf(
        Subscription(
            id = 1,
            name = "Netflix",
            amount = 15.0,
            billingCycle = BillingCycle.MONTHLY,
            category = "Streaming",
            nextBillingDate = LocalDate.of(2026, 3, 20),
        ),
        Subscription(
            id = 2,
            name = "Gym",
            amount = 120.0,
            billingCycle = BillingCycle.YEARLY,
            category = "Fitness",
            nextBillingDate = LocalDate.of(2026, 4, 1),
        ),
        Subscription(
            id = 3,
            name = "Cloud",
            amount = 10.0,
            billingCycle = BillingCycle.MONTHLY,
            category = "Cloud",
            nextBillingDate = LocalDate.of(2026, 5, 25),
            isActive = false,
        ),
    )

    @Test
    fun monthlyTotal_convertsBillingCyclesAndIgnoresInactive() {
        val total = SubscriptionCalculations.monthlyTotal(sampleSubscriptions)
        assertEquals(25.0, total, 0.001)
    }

    @Test
    fun yearlyTotal_convertsBillingCyclesAndIgnoresInactive() {
        val total = SubscriptionCalculations.yearlyTotal(sampleSubscriptions)
        assertEquals(300.0, total, 0.001)
    }

    @Test
    fun upcomingBills_filtersToDateWindow() {
        val upcoming = SubscriptionCalculations.upcomingBills(
            subscriptions = sampleSubscriptions,
            today = LocalDate.of(2026, 3, 14),
            daysAhead = 30,
        )
        assertEquals(2, upcoming.size)
        assertTrue(upcoming.all { it.subscription.id != 3L })
    }

    @Test
    fun categoryTotals_groupsByCategory() {
        val totals = SubscriptionCalculations.categoryTotals(sampleSubscriptions)
        assertEquals("Streaming", totals.first().category)
        assertEquals(15.0, totals.first().monthlyAmount, 0.001)
    }
}
