package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.navigation.NavHostController
import com.example.airlegacy.navigation.Route
import com.example.airlegacy.ui.components.AirLegacyBottomBar
import com.example.airlegacy.ui.components.SneakerPostCard

// 1. Modelo de datos actualizado con imageUrl
data class SneakerPost(val id: Int, val name: String, val author: String, val imageUrl: String)

// 2. Datos de ejemplo con URLs (placeholders por ahora)
val zapaPosts = listOf(
    SneakerPost(1, "Air Jordan 1 'Chicago'", "michael", "url1"),
    SneakerPost(2, "Yeezy Boost 350 'Zebra'", "kanye", "url2"),
    SneakerPost(3, "Nike Air Force 1 'White'", "bruce_kilgore", "url3"),
    SneakerPost(4, "Converse Chuck 70", "marquis_mills", "url4"),
    SneakerPost(5, "New Balance 550", "steven_smith", "url5"),
    SneakerPost(6, "Adidas Forum Low", "j.chassaing", "url6")
)

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun HomeScreen(navController: NavHostController) {
    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Novedades y Lanzamientos") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.surface,
                    titleContentColor = MaterialTheme.colorScheme.onSurface
                )
            )
        },
        bottomBar = { AirLegacyBottomBar(navController = navController) },
        floatingActionButton = {
            FloatingActionButton(
                onClick = { navController.navigate(Route.CreatePost.path) },
                containerColor = MaterialTheme.colorScheme.primary
            ) {
                Icon(Icons.Filled.Add, contentDescription = "Crear Post")
            }
        }
    ) { paddingValues ->
        // 3. Rejilla vertical para el diseño tipo grid
        LazyVerticalGrid(
            columns = GridCells.Fixed(2), // Dos columnas
            modifier = Modifier.padding(paddingValues),
            contentPadding = PaddingValues(8.dp), // Espaciado exterior
            horizontalArrangement = Arrangement.spacedBy(8.dp), // Espacio entre columnas
            verticalArrangement = Arrangement.spacedBy(8.dp) // Espacio entre filas
        ) {
            items(zapaPosts) { post ->
                SneakerPostCard(
                    sneakerName = post.name,
                    author = post.author,
                    imageUrl = post.imageUrl,
                    onClick = {
                        // Navega al detalle usando la ruta y el ID del post
                        navController.navigate(Route.PostDetail().createRoute(post.id))
                    }
                )
            }
        }
    }
}
