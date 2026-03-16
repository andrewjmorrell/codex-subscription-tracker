package com.example.subscriptioncostanalyzer.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import com.example.subscriptioncostanalyzer.util.SubscriptionCalculations
import dagger.hilt.android.lifecycle.HiltViewModel
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

@HiltViewModel
class DashboardViewModel @Inject constructor(
    subscriptionRepository: SubscriptionRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<DashboardUiState> = combine(
        subscriptionRepository.observeSubscriptions(),
        settingsRepository.settings,
    ) { subscriptions, settings ->
        DashboardUiState(
            monthlyTotal = SubscriptionCalculations.monthlyTotal(subscriptions),
            yearlyTotal = SubscriptionCalculations.yearlyTotal(subscriptions),
            activeSubscriptionCount = subscriptions.count { it.isActive },
            topSubscriptions = subscriptions.filter { it.isActive }.sortedByDescending { it.amount }.take(3),
            categoryTotals = SubscriptionCalculations.categoryTotals(subscriptions),
            upcomingBills = SubscriptionCalculations.upcomingBills(subscriptions).take(5),
            currencySymbol = settings.currencySymbol,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5_000),
        initialValue = DashboardUiState(),
    )
}
