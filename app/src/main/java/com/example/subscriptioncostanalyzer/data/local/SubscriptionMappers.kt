package com.example.subscriptioncostanalyzer.data.local

import com.example.subscriptioncostanalyzer.domain.model.Subscription

fun SubscriptionEntity.toDomain(): Subscription = Subscription(
    id = id,
    name = name,
    amount = amount,
    billingCycle = billingCycle,
    category = category,
    nextBillingDate = nextBillingDate,
    notes = notes,
    trialEndDate = trialEndDate,
    isActive = isActive,
    createdAt = createdAt,
    updatedAt = updatedAt,
)

fun Subscription.toEntity(): SubscriptionEntity = SubscriptionEntity(
    id = id,
    name = name,
    amount = amount,
    billingCycle = billingCycle,
    category = category,
    nextBillingDate = nextBillingDate,
    notes = notes,
    trialEndDate = trialEndDate,
    isActive = isActive,
    createdAt = createdAt,
    updatedAt = updatedAt,
)
