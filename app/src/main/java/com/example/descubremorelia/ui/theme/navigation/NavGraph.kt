package com.example.descubremorelia.ui.theme.navigation

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.descubremorelia.model.Category
import com.example.descubremorelia.ui.theme.screens.CategoryScreen
import com.example.descubremorelia.ui.theme.screens.DetailScreen
import com.example.descubremorelia.ui.theme.screens.HomeScreen
import com.example.descubremorelia.viewmodel.PlaceViewModel

sealed class Destinations(val route: String) {
    object Home : Destinations("home")
    object Category : Destinations("category/{category}") {
        fun createRoute(category: String) = "category/$category"
    }
    object Detail : Destinations("detail/{placeId}") {
        fun createRoute(placeId: Int) = "detail/$placeId"
    }
}

@Composable
fun NavGraph(
    navController: NavHostController,
    viewModel: PlaceViewModel,
    modifier: Modifier = Modifier
) {
    NavHost(
        navController = navController,
        startDestination = Destinations.Home.route,
        modifier = modifier
    ) {
        composable(Destinations.Home.route) {
            HomeScreen(
                viewModel = viewModel,
                onCategoryClick = { category ->
                    navController.navigate(Destinations.Category.createRoute(category.name))
                }
            )
        }

        composable(
            route = Destinations.Category.route,
            arguments = listOf(navArgument("category") { type = NavType.StringType })
        ) { backStackEntry ->
            val categoryName = backStackEntry.arguments?.getString("category") ?: Category.CAFETERIAS.name
            val category = Category.valueOf(categoryName)
            CategoryScreen(
                category = category,
                viewModel = viewModel,
                onPlaceClick = { placeId ->
                    navController.navigate(Destinations.Detail.createRoute(placeId))
                },
                onBack = { navController.popBackStack() }
            )
        }

        composable(
            route = Destinations.Detail.route,
            arguments = listOf(navArgument("placeId") { type = NavType.IntType })
        ) { backStackEntry ->
            val placeId = backStackEntry.arguments?.getInt("placeId") ?: -1
            DetailScreen(
                placeId = placeId,
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
