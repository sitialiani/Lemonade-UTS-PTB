package com.example.lemonade.navigation
sealed class Screen(val route: String) {
    object Home : Screen("home_screen")
    object ShoppingList : Screen("shopping_list_screen")
    object Profile : Screen("profile_screen")
    object Detail : Screen("detail_screen/{name}") {
        fun createRoute(name: String) = "detail_screen/$name"
    }
}