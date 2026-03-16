package com.example.subscriptioncostanalyzer.reminder

import androidx.work.ExistingWorkPolicy
import androidx.work.OneTimeWorkRequestBuilder
import androidx.work.WorkManager
import androidx.work.workDataOf
import com.example.subscriptioncostanalyzer.domain.model.ReminderType
import com.example.subscriptioncostanalyzer.domain.model.Subscription
import java.time.Duration
import java.time.LocalDate
import java.time.LocalDateTime
import java.time.LocalTime
import javax.inject.Inject
import javax.inject.Singleton
import kotlin.math.max

@Singleton
class ReminderScheduler @Inject constructor(
    private val workManager: WorkManager,
) {

    fun scheduleReminder(subscription: Subscription, reminderType: ReminderType) {
        val triggerDate = subscription.nextBillingDate.minusDays(reminderType.daysBefore)
        val triggerDateTime = LocalDateTime.of(triggerDate, LocalTime.of(9, 0))
        val now = LocalDateTime.now()
        if (triggerDate.isBefore(LocalDate.now())) {
            cancelReminder(subscription.id)
            return
        }

        val delayMillis = max(
            Duration.between(now, triggerDateTime)
                .toMillis(),
            0L,
        )

        val request = OneTimeWorkRequestBuilder<ReminderWorker>()
            .setInitialDelay(delayMillis, java.util.concurrent.TimeUnit.MILLISECONDS)
            .setInputData(
                workDataOf(
                    ReminderWorker.KEY_SUBSCRIPTION_ID to subscription.id,
                    ReminderWorker.KEY_SUBSCRIPTION_NAME to subscription.name,
                    ReminderWorker.KEY_AMOUNT to subscription.amount,
                    ReminderWorker.KEY_BILLING_DATE to subscription.nextBillingDate.toString(),
                ),
            )
            .addTag(workName(subscription.id))
            .build()

        workManager.enqueueUniqueWork(
            workName(subscription.id),
            ExistingWorkPolicy.REPLACE,
            request,
        )
    }

    fun cancelReminder(subscriptionId: Long) {
        workManager.cancelUniqueWork(workName(subscriptionId))
    }

    private fun workName(subscriptionId: Long): String = "subscription-reminder-$subscriptionId"
}
