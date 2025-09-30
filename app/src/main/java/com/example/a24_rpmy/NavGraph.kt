package com.example.a24_rpmy

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument

@Composable
fun AppNavGraph(navController: NavHostController, modifier: Modifier = Modifier) {
    NavHost(
        navController = navController,
        startDestination = AppScreen.Main.route,
        modifier = modifier
    ) {
        composable(AppScreen.Main.route) {
            MainScreen(navController)
        }

        composable(AppScreen.DishesList.route) {
            DishesListScreen(navController)
        }

        composable(
            route = AppScreen.DishDetails.route,
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("description") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val description = backStackEntry.arguments?.getString("description") ?: ""
            DishDetailsScreen(navController, name, description)
        }

        composable(AppScreen.CoffeeList.route) {
            CoffeeListScreen(navController)
        }

        composable(
            route = AppScreen.CoffeeDetails.route,
            arguments = listOf(
                navArgument("name") { type = NavType.StringType },
                navArgument("space") { type = NavType.StringType },
                navArgument("timeWork") { type = NavType.StringType }
            )
        ) { backStackEntry ->
            val name = backStackEntry.arguments?.getString("name") ?: ""
            val space = backStackEntry.arguments?.getString("space") ?: ""
            val timeWork = backStackEntry.arguments?.getString("timeWork") ?: ""
            CoffeeDetailsScreen(navController, name, space, timeWork)
        }
    }
}
