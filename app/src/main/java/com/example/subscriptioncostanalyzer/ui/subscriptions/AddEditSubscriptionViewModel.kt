package com.example.subscriptioncostanalyzer.ui.subscriptions

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.subscriptioncostanalyzer.domain.model.BillingCycle
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import com.example.subscriptioncostanalyzer.reminder.ReminderScheduler
import dagger.hilt.android.lifecycle.HiltViewModel
import java.time.LocalDate
import javax.inject.Inject
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.filterNotNull
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch

@HiltViewModel
class AddEditSubscriptionViewModel @Inject constructor(
    private val subscriptionRepository: SubscriptionRepository,
    private val settingsRepository: SettingsRepository,
    private val reminderScheduler: ReminderScheduler,
    savedStateHandle: SavedStateHandle,
) : ViewModel() {

    private val editingId: Long? = savedStateHandle.get<String>("subscriptionId")?.toLongOrNull()
    private val formState = MutableStateFlow(AddEditSubscriptionUiState(nextBillingDate = LocalDate.now().toString()))
    private val saveCompleted = MutableStateFlow(false)

    val uiState: StateFlow<AddEditSubscriptionUiState> = combine(
        formState,
        settingsRepository.settings,
    ) { form, settings ->
        form.copy(
            category = form.category.ifBlank { settings.defaultCategories.firstOrNull().orEmpty() },
            availableCategories = settings.defaultCategories,
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5_000),
        AddEditSubscriptionUiState(nextBillingDate = LocalDate.now().toString()),
    )

    val isSaved: StateFlow<Boolean> = saveCompleted.asStateFlow()

    init {
        if (editingId != null) {
            viewModelScope.launch {
                subscriptionRepository.observeSubscription(editingId).filterNotNull().first().let { subscription ->
                    formState.value = AddEditSubscriptionUiState(
                        id = subscription.id,
                        name = subscription.name,
                        amount = subscription.amount.toString(),
                        billingCycle = subscription.billingCycle,
                        category = subscription.category,
                        nextBillingDate = subscription.nextBillingDate.toString(),
                        notes = subscription.notes,
                        trialEndDate = subscription.trialEndDate?.toString().orEmpty(),
                        isActive = subscription.isActive,
                        createdAt = subscription.createdAt,
                        availableCategories = settingsRepository.settings.first().defaultCategories,
                    )
                }
            }
        }
    }

    fun updateName(value: String) = update { copy(name = value, validationError = null) }
    fun updateAmount(value: String) = update { copy(amount = value, validationError = null) }
    fun updateBillingCycle(value: BillingCycle) = update { copy(billingCycle = value) }
    fun updateCategory(value: String) = update { copy(category = value) }
    fun updateNextBillingDate(value: String) = update { copy(nextBillingDate = value) }
    fun updateNotes(value: String) = update { copy(notes = value) }
    fun updateTrialEndDate(value: String) = update { copy(trialEndDate = value) }
    fun updateActive(value: Boolean) = update { copy(isActive = value) }

    fun saveSubscription() {
        val current = formState.value
        val validationError = AddEditSubscriptionFormValidator.validate(current.name, current.amount)
        if (validationError != null) {
            update { copy(validationError = validationError) }
            return
        }

        viewModelScope.launch {
            update { copy(isSaving = true, validationError = null) }
            val nextBillingDate = runCatching { LocalDate.parse(current.nextBillingDate) }.getOrElse {
                update { copy(isSaving = false, validationError = "Next billing date must use YYYY-MM-DD." ) }
                return@launch
            }
            val trialEndDate = current.trialEndDate.takeIf { it.isNotBlank() }?.let {
                runCatching { LocalDate.parse(it) }.getOrElse {
                    update { copy(isSaving = false, validationError = "Trial end date must use YYYY-MM-DD." ) }
                    return@launch
                }
            }
            val now = System.currentTimeMillis()
            val subscription = Subscription(
                id = current.id,
                name = current.name.trim(),
                amount = current.amount.toDouble(),
                billingCycle = current.billingCycle,
                category = current.category.ifBlank { "Uncategorized" },
                nextBillingDate = nextBillingDate,
                notes = current.notes.trim(),
                trialEndDate = trialEndDate,
                isActive = current.isActive,
                createdAt = if (current.id == 0L) now else current.createdAt,
                updatedAt = now,
            )
            val id = subscriptionRepository.upsertSubscription(subscription)
            val savedSubscription = subscription.copy(id = if (subscription.id == 0L) id else subscription.id)
            val reminderType = settingsRepository.settings.first().reminderType
            if (savedSubscription.isActive) {
                reminderScheduler.scheduleReminder(savedSubscription, reminderType)
            } else {
                reminderScheduler.cancelReminder(savedSubscription.id)
            }
            saveCompleted.value = true
            update { copy(isSaving = false) }
        }
    }

    private fun update(transform: AddEditSubscriptionUiState.() -> AddEditSubscriptionUiState) {
        formState.value = formState.value.transform()
    }
}
