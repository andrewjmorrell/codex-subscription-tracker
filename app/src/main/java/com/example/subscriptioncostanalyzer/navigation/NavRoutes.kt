package com.example.subscriptioncostanalyzer.navigation

sealed class NavRoutes(val route: String) {
    data object Dashboard : NavRoutes("dashboard")
    data object SubscriptionList : NavRoutes("subscriptions")
    data object AddSubscription : NavRoutes("subscription/add")
    data object EditSubscription : NavRoutes("subscription/edit/{subscriptionId}") {
        fun createRoute(subscriptionId: Long): String = "subscription/edit/$subscriptionId"
    }
    data object UpcomingBills : NavRoutes("upcoming")
    data object Analytics : NavRoutes("analytics")
    data object Settings : NavRoutes("settings")
}
