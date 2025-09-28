package com.example.logginapp.navigation

import kotlinx.serialization.Serializable

@Serializable
sealed class Screen(val route: String) {
    object Login : Screen("login")
    object Register : Screen("register")
}



