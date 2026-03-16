package com.example.subscriptioncostanalyzer.util

import java.text.DecimalFormat

fun Double.formatCurrency(symbol: String): String {
    val formatter = DecimalFormat("#,##0.00")
    return "$symbol${formatter.format(this)}"
}
