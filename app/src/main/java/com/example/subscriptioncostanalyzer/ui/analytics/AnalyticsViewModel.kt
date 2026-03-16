package com.example.subscriptioncostanalyzer.ui.analytics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.model.CategoryTotal
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import com.example.subscriptioncostanalyzer.util.SubscriptionCalculations
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class AnalyticsUiState(
    val monthlyTotal: Double = 0.0,
    val yearlyTotal: Double = 0.0,
    val categoryTotals: List<CategoryTotal> = emptyList(),
    val mostExpensive: List<Subscription> = emptyList(),
    val activeCount: Int = 0,
    val inactiveCount: Int = 0,
    val currencySymbol: String = "$",
)

@HiltViewModel
class AnalyticsViewModel @Inject constructor(
    subscriptionRepository: SubscriptionRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<AnalyticsUiState> = combine(
        subscriptionRepository.observeSubscriptions(),
        settingsRepository.settings,
    ) { subscriptions, settings ->
        AnalyticsUiState(
            monthlyTotal = SubscriptionCalculations.monthlyTotal(subscriptions),
            yearlyTotal = SubscriptionCalculations.yearlyTotal(subscriptions),
            categoryTotals = SubscriptionCalculations.categoryTotals(subscriptions),
            mostExpensive = subscriptions.sortedByDescending { it.amount }.take(5),
            activeCount = subscriptions.count { it.isActive },
            inactiveCount = subscriptions.count { !it.isActive },
            currencySymbol = settings.currencySymbol,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        AnalyticsUiState(),
    )
}
