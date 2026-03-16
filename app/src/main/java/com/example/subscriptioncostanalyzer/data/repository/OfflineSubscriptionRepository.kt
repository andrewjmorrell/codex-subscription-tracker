package com.example.subscriptioncostanalyzer.data.repository

import com.example.subscriptioncostanalyzer.data.local.SubscriptionDao
import com.example.subscriptioncostanalyzer.data.local.toDomain
import com.example.subscriptioncostanalyzer.data.local.toEntity
import com.example.subscriptioncostanalyzer.domain.model.BillingDueItem
import com.example.subscriptioncostanalyzer.domain.model.CategoryTotal
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.model.SubscriptionSortOption
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import com.example.subscriptioncostanalyzer.util.SubscriptionCalculations
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class OfflineSubscriptionRepository @Inject constructor(
    private val subscriptionDao: SubscriptionDao,
) : SubscriptionRepository {

    override fun observeSubscriptions(): Flow<List<Subscription>> =
        subscriptionDao.observeSubscriptions().map { entities -> entities.map { it.toDomain() } }

    override fun observeSubscription(id: Long): Flow<Subscription?> =
        subscriptionDao.observeSubscription(id).map { it?.toDomain() }

    override fun observeFilteredSubscriptions(
        searchQuery: String,
        categoryFilter: String?,
        sortOption: SubscriptionSortOption,
    ): Flow<List<Subscription>> = observeSubscriptions().map { subscriptions ->
        SubscriptionCalculations.filterAndSort(subscriptions, searchQuery, categoryFilter, sortOption)
    }

    override fun observeMonthlyTotal(): Flow<Double> =
        observeSubscriptions().map(SubscriptionCalculations::monthlyTotal)

    override fun observeYearlyTotal(): Flow<Double> =
        observeSubscriptions().map(SubscriptionCalculations::yearlyTotal)

    override fun observeCategoryTotals(): Flow<List<CategoryTotal>> =
        observeSubscriptions().map(SubscriptionCalculations::categoryTotals)

    override fun observeUpcomingBills(daysAhead: Long): Flow<List<BillingDueItem>> =
        observeSubscriptions().map { SubscriptionCalculations.upcomingBills(it, daysAhead = daysAhead) }

    override suspend fun upsertSubscription(subscription: Subscription): Long =
        subscriptionDao.upsert(subscription.toEntity())

    override suspend fun deleteSubscription(subscription: Subscription) {
        subscriptionDao.delete(subscription.toEntity())
    }

    override suspend fun deleteSubscriptionById(id: Long) {
        subscriptionDao.deleteById(id)
    }
}
