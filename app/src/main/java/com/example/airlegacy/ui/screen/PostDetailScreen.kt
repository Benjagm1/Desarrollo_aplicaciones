package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.navigation.NavHostController
import androidx.compose.ui.unit.dp

import androidx.compose.material3.ExperimentalMaterial3Api

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PostDetailScreen(navController: NavHostController, postId: String) {
    Scaffold(
        topBar = { TopAppBar(title = { Text("Detalle del Post #$postId") }) } // Muestra el ID recibido
    ) { paddingValues ->
        Column(
            modifier = Modifier
                .padding(paddingValues)
                .fillMaxSize(),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "Viendo el Post ID:", style = MaterialTheme.typography.headlineMedium)
            Text(text = postId, style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(32.dp))
            Text(text = "Aquí se cargará la zapatilla completa.")
        }
    }
}