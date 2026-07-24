package com.example.android109_jetpackcompose.bottomnavbar

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navDeepLink
import com.example.android109_jetpackcompose.ui.screen.ExploreScreen
import com.example.android109_jetpackcompose.ui.screen.HomeScreen
import com.example.android109_jetpackcompose.ui.screen.LoginScreen
import com.example.android109_jetpackcompose.ui.screen.MovieDetailsScreen
import com.example.android109_jetpackcompose.ui.screen.ProfileScreen
import com.example.android109_jetpackcompose.ui.screen.RegisterScreen
import com.example.android109_jetpackcompose.ui.screen.SavedScreen
import com.example.android109_jetpackcompose.ui.screen.WelcomeScreen

@Composable
fun NavGraph(
    navHostController: NavHostController, startDestination: String
) {
    NavHost(navController = navHostController, startDestination = startDestination) {
        composable(route = "welcome") {
            WelcomeScreen(onGetStartedClick = { navHostController.navigate("login") })
        }
        composable(route = "login") {
            LoginScreen(
                onSignUpClick = { navHostController.navigate("register") },
                onLoginClick = {
                    navHostController.navigate("home")
                },
                onForgotPasswordClick = {},
                onGoogleSignInClick = {},
                onAppleSignInClick = {}
            )
        }
        composable("register") {
            RegisterScreen(
                onRegisterClick = {
                    navHostController.navigate("home") {
                        popUpTo("register") {
                            inclusive = true
                        }
                    }
                },
                onSignInClick = {
                    navHostController.popBackStack()
                },
                onForgotPasswordClick = {}
            )
        }
        composable(route = "home") { HomeScreen(navController = navHostController) }
        composable(route = "explore") { ExploreScreen(navController = navHostController) }
        composable(route = "saved") { SavedScreen(
            onMovieClick = { movieId ->
                navHostController.navigate("details/$movieId")
            }
        ) }
        composable("profile") {
            ProfileScreen(
                onLogout = {
                    navHostController.navigate("login") {
                        popUpTo(0) {
                            inclusive = true
                        }
                    }
                }
            )
        }
        composable(
            route = "details/{movieId}"
        ) { backStackEntry ->
            val movieId =
                backStackEntry.arguments?.getString("movieId")?.toInt() ?: 0
            MovieDetailsScreen(movieId)
        }
    }
}
