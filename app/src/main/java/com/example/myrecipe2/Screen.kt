package com.example.myrecipe2

sealed class Screen(val route: String) {
    object RecipeScreen : Screen(route = "RecipeScreen")
    object DetailScreen : Screen(route = "DetailScreen")
}