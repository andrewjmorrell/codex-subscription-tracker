package com.example.subscriptioncostanalyzer.util

import com.example.subscriptioncostanalyzer.domain.model.BillingDueItem
import com.example.subscriptioncostanalyzer.domain.model.CategoryTotal
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.model.SubscriptionSortOption
import java.time.LocalDate
import java.time.temporal.ChronoUnit

object SubscriptionCalculations {

    fun monthlyTotal(subscriptions: List<Subscription>): Double =
        subscriptions.filter { it.isActive }.sumOf { it.amount * it.billingCycle.monthlyFactor }

    fun yearlyTotal(subscriptions: List<Subscription>): Double =
        subscriptions.filter { it.isActive }.sumOf { it.amount * it.billingCycle.yearlyFactor }

    fun categoryTotals(subscriptions: List<Subscription>): List<CategoryTotal> =
        subscriptions
            .filter { it.isActive }
            .groupBy { it.category.ifBlank { "Uncategorized" } }
            .map { (category, items) ->
                CategoryTotal(
                    category = category,
                    monthlyAmount = monthlyTotal(items),
                )
            }
            .sortedByDescending { it.monthlyAmount }

    fun upcomingBills(
        subscriptions: List<Subscription>,
        today: LocalDate = LocalDate.now(),
        daysAhead: Long = 30,
    ): List<BillingDueItem> = subscriptions
        .filter { it.isActive }
        .map {
            BillingDueItem(
                subscription = it,
                dueDate = it.nextBillingDate,
                daysUntilDue = ChronoUnit.DAYS.between(today, it.nextBillingDate),
            )
        }
        .filter { it.daysUntilDue in 0..daysAhead }
        .sortedBy { it.dueDate }

    fun filterAndSort(
        subscriptions: List<Subscription>,
        searchQuery: String,
        categoryFilter: String?,
        sortOption: SubscriptionSortOption,
    ): List<Subscription> {
        val filtered = subscriptions.filter { subscription ->
            val matchesSearch = searchQuery.isBlank() || subscription.name.contains(searchQuery, ignoreCase = true)
            val matchesCategory = categoryFilter.isNullOrBlank() || subscription.category.equals(categoryFilter, ignoreCase = true)
            matchesSearch && matchesCategory
        }
        return when (sortOption) {
            SubscriptionSortOption.NAME -> filtered.sortedBy { it.name.lowercase() }
            SubscriptionSortOption.AMOUNT -> filtered.sortedByDescending { it.amount }
            SubscriptionSortOption.NEXT_BILLING_DATE -> filtered.sortedBy { it.nextBillingDate }
        }
    }
}
