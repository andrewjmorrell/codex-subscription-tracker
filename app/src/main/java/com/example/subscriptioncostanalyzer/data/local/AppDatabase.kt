package com.example.subscriptioncostanalyzer.data.local

import androidx.room.Database
import androidx.room.RoomDatabase
import androidx.room.TypeConverters

@Database(
    entities = [SubscriptionEntity::class],
    version = 1,
    exportSchema = false,
)
@TypeConverters(com.example.subscriptioncostanalyzer.data.local.TypeConverters::class)
abstract class AppDatabase : RoomDatabase() {
    abstract fun subscriptionDao(): SubscriptionDao
}
