package com.example.earthquakemonitor.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.earthquakemonitor.presentation.detail.DetailRoute
import com.example.earthquakemonitor.presentation.summary.SummaryRoute

@Composable
fun AppNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = AppRoutes.Summary,
    ) {
        composable<AppRoutes.Summary> {
            SummaryRoute(
                onOpenDetail = { id, title ->
                    navController.navigate(AppRoutes.Detail(id = id, title = title))
                },
            )
        }
        composable<AppRoutes.Detail> {
            DetailRoute(
                onBack = { navController.popBackStack() },
            )
        }
    }
}
