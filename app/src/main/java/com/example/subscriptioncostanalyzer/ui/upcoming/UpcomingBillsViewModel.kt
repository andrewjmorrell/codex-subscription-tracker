package com.example.subscriptioncostanalyzer.ui.upcoming

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.model.BillingDueItem
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn

data class UpcomingBillsUiState(
    val bills: List<BillingDueItem> = emptyList(),
    val currencySymbol: String = "$",
)

@HiltViewModel
class UpcomingBillsViewModel @Inject constructor(
    subscriptionRepository: SubscriptionRepository,
    settingsRepository: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<UpcomingBillsUiState> = combine(
        subscriptionRepository.observeUpcomingBills(30),
        settingsRepository.settings,
    ) { bills, settings ->
        UpcomingBillsUiState(
            bills = bills,
            currencySymbol = settings.currencySymbol,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        UpcomingBillsUiState(),
    )

    fun labelForDate(date: LocalDate): String = when (date) {
        LocalDate.now() -> "Today"
        LocalDate.now().plusDays(1) -> "Tomorrow"
        else -> "Soon"
    }
}
