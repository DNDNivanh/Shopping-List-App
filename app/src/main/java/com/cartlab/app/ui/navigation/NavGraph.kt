package com.cartlab.app.ui.navigation

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.cartlab.app.ui.screens.HomeScreen
import com.cartlab.app.ui.screens.ListDetailScreen
import com.cartlab.app.viewmodel.HomeViewModel
import com.cartlab.app.viewmodel.ListDetailViewModel

sealed class Screen(val route: String) {
    data object Home : Screen("home")
    data object ListDetail : Screen("list/{listId}") {
        fun createRoute(listId: Long) = "list/$listId"
    }
}

@Composable
fun CartLabNavGraph() {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = Screen.Home.route
    ) {
        composable(Screen.Home.route) {
            val viewModel: HomeViewModel = viewModel()
            HomeScreen(
                viewModel = viewModel,
                onListClick = { listId ->
                    navController.navigate(Screen.ListDetail.createRoute(listId))
                }
            )
        }

        composable(
            route = Screen.ListDetail.route,
            arguments = listOf(
                navArgument("listId") { type = NavType.LongType }
            )
        ) { backStackEntry ->
            val listId = backStackEntry.arguments?.getLong("listId") ?: return@composable
            val viewModel: ListDetailViewModel = viewModel()
            ListDetailScreen(
                listId = listId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
