package com.example.navigationlab2

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController

@Composable
fun HomeNavigationHost() {
    val nestedNavController = rememberNavController()

    NavHost(
        navController = nestedNavController,
        startDestination = HomeDestinations.MAIN,
        modifier = Modifier.fillMaxSize()
    ) {
        composable(HomeDestinations.MAIN) {
            HomeMainScreen(
                onNavigateToDetails = {
                    nestedNavController.navigate(HomeDestinations.DETAILS)
                }
            )
        }
        composable(HomeDestinations.DETAILS) {
            HomeDetailsScreen(
                onNavigateBack = {
                    nestedNavController.navigateUp()
                }
            )
        }
    }
}