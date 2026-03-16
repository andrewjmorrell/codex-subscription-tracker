package com.example.subscriptioncostanalyzer.reminder

import android.content.Context
import androidx.hilt.work.HiltWorker
import androidx.work.CoroutineWorker
import androidx.work.WorkerParameters
import dagger.assisted.Assisted
import dagger.assisted.AssistedInject

@HiltWorker
class ReminderWorker @AssistedInject constructor(
    @Assisted appContext: Context,
    @Assisted workerParams: WorkerParameters,
    private val notificationHelper: NotificationHelper,
) : CoroutineWorker(appContext, workerParams) {

    override suspend fun doWork(): Result {
        notificationHelper.createChannel()
        val subscriptionId = inputData.getLong(KEY_SUBSCRIPTION_ID, 0L)
        val subscriptionName = inputData.getString(KEY_SUBSCRIPTION_NAME) ?: return Result.failure()
        val amount = inputData.getDouble(KEY_AMOUNT, 0.0)
        val billingDate = inputData.getString(KEY_BILLING_DATE).orEmpty()
        notificationHelper.showBillingReminder(
            subscriptionId = subscriptionId,
            title = "Billing reminder",
            body = "$subscriptionName renews on $billingDate for $amount",
        )
        return Result.success()
    }

    companion object {
        const val KEY_SUBSCRIPTION_ID = "subscription_id"
        const val KEY_SUBSCRIPTION_NAME = "subscription_name"
        const val KEY_AMOUNT = "amount"
        const val KEY_BILLING_DATE = "billing_date"
    }
}
