package com.example.subscriptioncostanalyzer.data.local

import androidx.room.Entity
import androidx.room.PrimaryKey
import com.example.subscriptioncostanalyzer.domain.model.BillingCycle
import java.time.LocalDate

@Entity(tableName = "subscriptions")
data class SubscriptionEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val name: String,
    val amount: Double,
    val billingCycle: BillingCycle,
    val category: String,
    val nextBillingDate: LocalDate,
    val notes: String,
    val trialEndDate: LocalDate?,
    val isActive: Boolean,
    val createdAt: Long,
    val updatedAt: Long,
)
