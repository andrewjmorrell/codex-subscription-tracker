package com.example.subscriptioncostanalyzer.reminder

import android.app.NotificationChannel
import android.app.NotificationManager
import android.content.Context
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat
import com.example.subscriptioncostanalyzer.R
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class NotificationHelper @Inject constructor(
    @ApplicationContext private val context: Context,
) {

    fun createChannel() {
        val manager = context.getSystemService(Context.NOTIFICATION_SERVICE) as NotificationManager
        val channel = NotificationChannel(
            CHANNEL_ID,
            "Billing reminders",
            NotificationManager.IMPORTANCE_DEFAULT,
        ).apply {
            description = "Subscription billing reminder notifications"
        }
        manager.createNotificationChannel(channel)
    }

    fun showBillingReminder(subscriptionId: Long, title: String, body: String) {
        val notification = NotificationCompat.Builder(context, CHANNEL_ID)
            .setSmallIcon(R.drawable.ic_launcher_foreground)
            .setContentTitle(title)
            .setContentText(body)
            .setPriority(NotificationCompat.PRIORITY_DEFAULT)
            .setAutoCancel(true)
            .build()
        NotificationManagerCompat.from(context).notify(subscriptionId.toInt(), notification)
    }

    companion object {
        const val CHANNEL_ID = "billing_reminders"
    }
}
