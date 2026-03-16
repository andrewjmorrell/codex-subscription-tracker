package com.example.subscriptioncostanalyzer.data.local

import androidx.room.TypeConverter
import com.example.subscriptioncostanalyzer.domain.model.BillingCycle
import java.time.LocalDate

class TypeConverters {

    @TypeConverter
    fun fromLocalDate(value: LocalDate?): String? = value?.toString()

    @TypeConverter
    fun toLocalDate(value: String?): LocalDate? = value?.let(LocalDate::parse)

    @TypeConverter
    fun fromBillingCycle(value: BillingCycle): String = value.name

    @TypeConverter
    fun toBillingCycle(value: String): BillingCycle = BillingCycle.valueOf(value)
}
