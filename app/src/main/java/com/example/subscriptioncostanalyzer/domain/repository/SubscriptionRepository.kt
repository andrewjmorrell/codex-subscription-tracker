package com.example.subscriptioncostanalyzer.domain.repository

import com.example.subscriptioncostanalyzer.domain.model.BillingDueItem
import com.example.subscriptioncostanalyzer.domain.model.CategoryTotal
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.model.SubscriptionSortOption
import kotlinx.coroutines.flow.Flow

interface SubscriptionRepository {
    fun observeSubscriptions(): Flow<List<Subscription>>
    fun observeSubscription(id: Long): Flow<Subscription?>
    fun observeFilteredSubscriptions(
        searchQuery: String,
        categoryFilter: String?,
        sortOption: SubscriptionSortOption,
    ): Flow<List<Subscription>>
    fun observeMonthlyTotal(): Flow<Double>
    fun observeYearlyTotal(): Flow<Double>
    fun observeCategoryTotals(): Flow<List<CategoryTotal>>
    fun observeUpcomingBills(daysAhead: Long = 30): Flow<List<BillingDueItem>>
    suspend fun upsertSubscription(subscription: Subscription): Long
    suspend fun deleteSubscription(subscription: Subscription)
    suspend fun deleteSubscriptionById(id: Long)
}
