package dev.andyalv.jetpackcompose_firststeps.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import dev.andyalv.jetpackcompose_firststeps.screens.MainScreen
import dev.andyalv.jetpackcompose_firststeps.screens.SecondScreen

@Composable
fun AppNavigation() {
    val navController = rememberNavController()
    NavHost(navController = navController, startDestination = AppScreens.MainScreen.route) {
        composable(route = AppScreens.MainScreen.route) {
            MainScreen(navController)
        }

        composable(route = AppScreens.SecondScreen.route) {
            SecondScreen(navController)
        }
    }
}