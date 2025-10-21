package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.ExperimentalMaterial3Api // 🚨 NUEVO IMPORT NECESARIO
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.airlegacy.ui.components.AirLegacyBottomBar

@OptIn(ExperimentalMaterial3Api::class) // 🚨 CORRECCIÓN: Indica que usas APIs experimentales
@Composable
fun FeedScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Feed de Zapatillas") }) },
        bottomBar = { AirLegacyBottomBar(navController = navController) }
    ) { paddingValues ->
        Box(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
            contentAlignment = Alignment.Center) {
            Text(text = "Aquí se listarán todos los posts del foro")
        }
    }
}