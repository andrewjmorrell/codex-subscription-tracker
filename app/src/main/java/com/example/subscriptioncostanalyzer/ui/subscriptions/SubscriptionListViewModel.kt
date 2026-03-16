package com.example.subscriptioncostanalyzer.ui.subscriptions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.model.SubscriptionSortOption
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import com.example.subscriptioncostanalyzer.reminder.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

data class SubscriptionListUiState(
    val subscriptions: List<Subscription> = emptyList(),
    val searchQuery: String = "",
    val categoryFilter: String? = null,
    val sortOption: SubscriptionSortOption = SubscriptionSortOption.NEXT_BILLING_DATE,
    val categories: List<String> = emptyList(),
    val currencySymbol: String = "$",
)

@HiltViewModel
class SubscriptionListViewModel @Inject constructor(
    private val subscriptionRepository: SubscriptionRepository,
    settingsRepository: SettingsRepository,
    private val reminderScheduler: ReminderScheduler,
) : ViewModel() {

    private val searchQuery = MutableStateFlow("")
    private val categoryFilter = MutableStateFlow<String?>(null)
    private val sortOption = MutableStateFlow(SubscriptionSortOption.NEXT_BILLING_DATE)

    val uiState: StateFlow<SubscriptionListUiState> = combine(
        subscriptionRepository.observeSubscriptions(),
        settingsRepository.settings,
        searchQuery,
        categoryFilter,
        sortOption,
    ) { subscriptions, settings, query, category, sort ->
        val filtered = com.example.subscriptioncostanalyzer.util.SubscriptionCalculations.filterAndSort(
            subscriptions = subscriptions,
            searchQuery = query,
            categoryFilter = category,
            sortOption = sort,
        )
        SubscriptionListUiState(
            subscriptions = filtered,
            searchQuery = query,
            categoryFilter = category,
            sortOption = sort,
            categories = subscriptions.map { it.category }.distinct().sorted(),
            currencySymbol = settings.currencySymbol,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        SubscriptionListUiState(),
    )

    fun updateSearchQuery(value: String) {
        searchQuery.value = value
    }

    fun updateCategoryFilter(value: String?) {
        categoryFilter.value = value
    }

    fun updateSortOption(value: SubscriptionSortOption) {
        sortOption.value = value
    }

    fun deleteSubscription(subscription: Subscription) {
        viewModelScope.launch {
            subscriptionRepository.deleteSubscription(subscription)
            reminderScheduler.cancelReminder(subscription.id)
        }
    }
}
