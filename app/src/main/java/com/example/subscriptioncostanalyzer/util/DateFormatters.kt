package com.example.subscriptioncostanalyzer.util

import java.time.LocalDate
import java.time.format.DateTimeFormatter

val appDateFormatter: DateTimeFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy")

fun LocalDate.toDisplayDate(): String = format(appDateFormatter)
