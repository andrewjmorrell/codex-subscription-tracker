package com.example.subscriptioncostanalyzer.di

import com.example.subscriptioncostanalyzer.data.repository.OfflineSettingsRepository
import com.example.subscriptioncostanalyzer.data.repository.OfflineSubscriptionRepository
import com.example.subscriptioncostanalyzer.domain.repository.SettingsRepository
import com.example.subscriptioncostanalyzer.domain.repository.SubscriptionRepository
import dagger.Binds
import dagger.Module
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
abstract class RepositoryModule {

    @Binds
    @Singleton
    abstract fun bindSubscriptionRepository(
        repository: OfflineSubscriptionRepository,
    ): SubscriptionRepository

    @Binds
    @Singleton
    abstract fun bindSettingsRepository(
        repository: OfflineSettingsRepository,
    ): SettingsRepository
}
