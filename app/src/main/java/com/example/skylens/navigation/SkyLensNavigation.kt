package com.example.skylens.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.skylens.ui.screens.DashboardScreen
import com.example.skylens.ui.viewmodel.WeatherViewModel
import androidx.lifecycle.viewmodel.compose.viewModel

@Composable
fun SkyLensNavigation(
    navController: NavHostController = rememberNavController()
) {
    NavHost(
        navController = navController,
        startDestination = "dashboard"
    ) {
        composable("dashboard") {
            DashboardScreen(
                viewModel = viewModel(),
                onNavigateBack = {
                    // Handle back navigation if needed
                },
                onNavigateToMenu = {
                    // TODO: Implement menu navigation
                }
            )
        }
        
        // Add more destinations here as needed
        // composable("settings") { SettingsScreen() }
        // composable("about") { AboutScreen() }
    }
}
