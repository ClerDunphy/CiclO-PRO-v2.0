package com.clara.ciclo.presentation.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.clara.ciclo.presentation.edit.EditScreen
import com.clara.ciclo.presentation.home.HomeScreen
import com.clara.ciclo.presentation.login.LoginScreen

/**
 * Navigation routes for the app.
 */
object Routes {
    const val LOGIN = "login"
    const val HOME = "home"
    const val EDIT = "edit?itemId={itemId}"

    fun editRoute(itemId: String? = null): String {
        return if (itemId != null) "edit?itemId=$itemId" else "edit"
    }
}

/**
 * Main navigation graph for the application.
 */
@Composable
fun NavGraph(startDestination: String = Routes.LOGIN) {
    val navController = rememberNavController()

    NavHost(
        navController = navController,
        startDestination = startDestination
    ) {
        composable(Routes.LOGIN) {
            LoginScreen(
                onLoginSuccess = {
                    navController.navigate(Routes.HOME) {
                        popUpTo(Routes.LOGIN) { inclusive = true }
                    }
                }
            )
        }

        composable(Routes.HOME) {
            HomeScreen(
                onNavigateToEdit = { itemId ->
                    navController.navigate(Routes.editRoute(itemId))
                },
                onLogout = {
                    navController.navigate(Routes.LOGIN) {
                        popUpTo(Routes.HOME) { inclusive = true }
                    }
                }
            )
        }

        composable(
            route = Routes.EDIT,
            arguments = listOf(
                navArgument("itemId") {
                    type = NavType.StringType
                    nullable = true
                    defaultValue = null
                }
            )
        ) {
            EditScreen(
                onNavigateBack = { navController.popBackStack() }
            )
        }
    }
}
