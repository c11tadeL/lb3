package com.example.navigationlab2

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Settings
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.ui.graphics.vector.ImageVector

enum class AppDestinations(
    val title: String,
    val icon: ImageVector,
    val route: String
) {
    HOME("Головна", Icons.Filled.Home, "home"),
    PRODUCTS("Продукти", Icons.Filled.ShoppingCart, "products"),
    SETTINGS("Налаштування", Icons.Filled.Settings, "settings")
}

object HomeDestinations {
    const val MAIN = "home_main"
    const val DETAILS = "home_details"
}