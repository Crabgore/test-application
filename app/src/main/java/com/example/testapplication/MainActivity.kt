package com.example.testapplication

import android.annotation.SuppressLint
import android.app.Activity
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.SharedTransitionLayout
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavDestination.Companion.hasRoute
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.rememberNavController
import com.example.navigation.routes.graphs.StartGraphRoute
import com.example.testapplication.ui.graphs.startNavGraph
import com.example.navigation.routes.screens.StartScreenRoute
import com.example.navigation.utils.OverlayNavigator
import com.example.testapplication.ui.theme.TestApplicationTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TestApplicationTheme {
                val overlayNavigator = remember { OverlayNavigator() }
                val navController = rememberNavController(overlayNavigator)

                Content(
                    navController = navController,
                )
            }
        }
    }
}

@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@Composable
private fun Activity.Content(
    navController: NavHostController,
) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = MaterialTheme.colorScheme.background,
    ) {

        CommonBackHandler(navController)

        Scaffold { _ ->
            Box(contentAlignment = Alignment.BottomCenter) {
                SharedTransitionLayout {
                    NavHost(
                        modifier = Modifier.fillMaxSize(),
                        navController = navController,
                        startDestination = StartGraphRoute,
                        enterTransition = { EnterTransition.None },
                        exitTransition = { ExitTransition.None },
                    ) {
                        startNavGraph(navController)
                    }
                }
            }
        }
    }
}

@Composable
private fun Activity.CommonBackHandler(
    navController: NavHostController,
) {
    BackHandler {
        val currentDestination = navController.currentDestination
        val isStartScreen = currentDestination?.hasRoute<StartScreenRoute>() == true
        if (isStartScreen) {
            moveTaskToBack(true)
            return@BackHandler
        }

        navController.popBackStack()
    }
}