package dev.andyalv.jetpackcompose_firststeps.navigation

sealed class AppScreens(val route: String) {
    object MainScreen: AppScreens("main_screen")
    object SecondScreen: AppScreens("info")
}