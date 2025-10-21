package com.example.airlegacy.ui.components

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.List
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.navigation.NavHostController
import androidx.navigation.compose.currentBackStackEntryAsState
import com.example.airlegacy.navigation.Route



// Define los ítems de la barra
sealed class BottomNavItem(val route: Route, val icon: ImageVector, val label: String) {
    data object Home : BottomNavItem(Route.Home, Icons.Default.Home, "Inicio")

    // Usamos Icons.Default.List, que está disponible.
    data object Feed : BottomNavItem(Route.Feed, Icons.AutoMirrored.Filled.List, "Feed")

    data object Create : BottomNavItem(Route.CreatePost, Icons.Default.AddCircle, "Publicar")
    data object Profile : BottomNavItem(Route.Profile, Icons.Default.Person, "Perfil")
}

@Composable
fun AirLegacyBottomBar(navController: NavHostController) {
    val items = listOf(BottomNavItem.Home, BottomNavItem.Feed, BottomNavItem.Create, BottomNavItem.Profile)

    // Rastreamos la ruta actual para resaltar el botón correcto
    val navBackStackEntry = navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry.value?.destination?.route

    NavigationBar {
        items.forEach { item ->
            NavigationBarItem(
                icon = { Icon(item.icon, contentDescription = item.label) },
                label = { Text(item.label) },
                selected = currentRoute == item.route.path,
                onClick = {
                    navController.navigate(item.route.path) {
                        // Evita construir una gran pila de destinos
                        popUpTo(navController.graph.startDestinationId) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}