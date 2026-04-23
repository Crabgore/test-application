package com.example.testapplication.ui.graphs

import androidx.navigation.NavGraphBuilder
import androidx.navigation.NavHostController
import androidx.navigation.navigation
import com.example.navigation.routes.graphs.StartGraphRoute
import com.example.navigation.routes.screens.StartScreenRoute
import com.example.testapplication.ui.screens.startScreen

fun NavGraphBuilder.startNavGraph(navController: NavHostController) {
    navigation<StartGraphRoute>(startDestination = StartScreenRoute) {
        startScreen(navController)
    }
}