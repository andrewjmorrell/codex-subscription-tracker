package com.example.subscriptioncostanalyzer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import dagger.hilt.android.AndroidEntryPoint
import com.example.subscriptioncostanalyzer.navigation.SubscriptionCostAnalyzerApp
import com.example.subscriptioncostanalyzer.ui.theme.SubscriptionCostAnalyzerTheme

@AndroidEntryPoint
class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            SubscriptionCostAnalyzerTheme {
                SubscriptionCostAnalyzerApp()
            }
        }
    }
}
