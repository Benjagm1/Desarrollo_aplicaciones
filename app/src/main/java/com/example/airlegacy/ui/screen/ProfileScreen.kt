package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.airlegacy.ui.components.AirLegacyBottomBar

import androidx.compose.material3.ExperimentalMaterial3Api // Necesario para Scaffold/TopAppBar

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProfileScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Mi Perfil de AirLegacy") }) },
        bottomBar = { AirLegacyBottomBar(navController = navController) }
    ) { paddingValues ->
        Box(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
            contentAlignment = Alignment.Center) {
            Text(text = "Aquí estarán tus posts y zapatillas favoritas.")
        }
    }
}
