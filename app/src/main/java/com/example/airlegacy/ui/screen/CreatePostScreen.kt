package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import com.example.airlegacy.ui.components.AirLegacyBottomBar

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun CreatePostScreen(navController: NavHostController) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Publicar Zapatilla") }) },
        bottomBar = { AirLegacyBottomBar(navController = navController) }
    ) { paddingValues ->
        Box(modifier = Modifier
            .padding(paddingValues)
            .fillMaxSize(),
            contentAlignment = Alignment.Center) {
            Text(text = "Formulario para subir una nueva foto al foro.")
        }
    }
}