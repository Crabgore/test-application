package com.example.testapplication.ui.screens

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import com.example.navigation.routes.screens.StartScreenRoute
import com.example.navigation.utils.composable

fun NavGraphBuilder.startScreen(navController: NavHostController) {
    composable(
        route = StartScreenRoute::class,
    ) {
//        StartScreen(navController)
    }
}