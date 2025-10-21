package com.example.airlegacy.navigation

import androidx.compose.runtime.Composable
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.airlegacy.ui.screen.*

@Composable
fun NavGraph(navController: NavHostController) {
    NavHost(
        navController = navController,
        startDestination = Route.Login.path // Inicia en Login
    ) {
        // --- Bloque de Autenticación (con lambdas) ---
        composable(Route.Login.path) {
            LoginScreen(
                onLoginSuccess = { navController.navigate(Route.Home.path) },
                onGoRegister = { navController.navigate(Route.Register.path) }
            )
        }

        composable(Route.Register.path) {
            RegisterScreen(
                onRegisterSuccess = { navController.navigate(Route.Home.path) },
                onGoLogin = { navController.navigate(Route.Login.path) }
            )
        }

        // --- Bloque de Contenido Principal ---
        composable(Route.Home.path) {
            HomeScreen(navController = navController)
        }
        composable(Route.Feed.path) {
            FeedScreen(navController = navController)
        }
        composable(Route.Profile.path) {
            ProfileScreen(navController = navController)
        }
        composable(Route.CreatePost.path) {
            CreatePostScreen(navController = navController)
        }

        // --- Bloque de Detalle (Manejo de Argumentos) ---
        composable(
            route = Route.PostDetail().path,
            arguments = listOf(

                navArgument(Route.PostDetail.KEY_POST_ID) {
                    type = NavType.StringType // Se usa StringType para mayor robustez
                }
            )
        ) { backStackEntry ->

            val postId = backStackEntry.arguments?.getString(Route.PostDetail.KEY_POST_ID) ?: "N/A"


            PostDetailScreen(navController = navController, postId = postId)
        }
    }
}
