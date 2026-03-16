package com.example.subscriptioncostanalyzer.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.outlined.Analytics
import androidx.compose.material.icons.outlined.Dashboard
import androidx.compose.material.icons.outlined.Notifications
import androidx.compose.material.icons.outlined.Settings
import androidx.compose.material.icons.outlined.Subscriptions
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hierarchy
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import com.example.subscriptioncostanalyzer.ui.analytics.AnalyticsScreen
import com.example.subscriptioncostanalyzer.ui.dashboard.DashboardScreen
import com.example.subscriptioncostanalyzer.ui.settings.SettingsScreen
import com.example.subscriptioncostanalyzer.ui.subscriptions.AddEditSubscriptionScreen
import com.example.subscriptioncostanalyzer.ui.subscriptions.SubscriptionListScreen
import com.example.subscriptioncostanalyzer.ui.upcoming.UpcomingBillsScreen

private data class TopLevelDestination(
    val route: NavRoutes,
    val label: String,
    val icon: androidx.compose.ui.graphics.vector.ImageVector,
)

@Composable
fun SubscriptionCostAnalyzerApp() {
    val navController = rememberNavController()
    val destinations = listOf(
        TopLevelDestination(NavRoutes.Dashboard, "Dashboard", Icons.Outlined.Dashboard),
        TopLevelDestination(NavRoutes.SubscriptionList, "Subscriptions", Icons.Outlined.Subscriptions),
        TopLevelDestination(NavRoutes.UpcomingBills, "Upcoming", Icons.Outlined.Notifications),
        TopLevelDestination(NavRoutes.Analytics, "Analytics", Icons.Outlined.Analytics),
        TopLevelDestination(NavRoutes.Settings, "Settings", Icons.Outlined.Settings),
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentDestination = navBackStackEntry?.destination
    val showBottomBar = destinations.any { destination ->
        currentDestination?.hierarchy?.any { it.route == destination.route.route } == true
    }

    Scaffold(
        bottomBar = {
            if (showBottomBar) {
                NavigationBar {
                    destinations.forEach { destination ->
                        val selected = currentDestination?.hierarchy?.any { it.route == destination.route.route } == true
                        NavigationBarItem(
                            selected = selected,
                            onClick = {
                                navController.navigate(destination.route.route) {
                                    popUpTo(navController.graph.startDestinationId) {
                                        saveState = true
                                    }
                                    launchSingleTop = true
                                    restoreState = true
                                }
                            },
                            icon = { Icon(destination.icon, contentDescription = destination.label) },
                            label = { Text(destination.label) },
                        )
                    }
                }
            }
        },
    ) { innerPadding ->
        NavHost(
            navController = navController,
            startDestination = NavRoutes.Dashboard.route,
            modifier = Modifier.padding(innerPadding),
        ) {
            composable(NavRoutes.Dashboard.route) {
                DashboardScreen(
                    onViewAllSubscriptions = { navController.navigate(NavRoutes.SubscriptionList.route) },
                    onOpenUpcomingBills = { navController.navigate(NavRoutes.UpcomingBills.route) },
                )
            }
            composable(NavRoutes.SubscriptionList.route) {
                SubscriptionListScreen(
                    onAddSubscription = { navController.navigate(NavRoutes.AddSubscription.route) },
                    onEditSubscription = { navController.navigate(NavRoutes.EditSubscription.createRoute(it)) },
                )
            }
            composable(NavRoutes.AddSubscription.route) {
                AddEditSubscriptionScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(NavRoutes.EditSubscription.route) {
                AddEditSubscriptionScreen(
                    onBack = { navController.popBackStack() },
                )
            }
            composable(NavRoutes.UpcomingBills.route) {
                UpcomingBillsScreen()
            }
            composable(NavRoutes.Analytics.route) {
                AnalyticsScreen()
            }
            composable(NavRoutes.Settings.route) {
                SettingsScreen()
            }
        }
    }
}
