package com.example.airlegacy.ui.screen

// ... (imports) ...
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun LoginScreen(
    onLoginSuccess: () -> Unit, // Navega a Home
    onGoRegister: () -> Unit    // Navega a Register
) {
    Scaffold { paddingValues ->
        // ... (Tu diseño de LoginScreen con OutlinedTextFields) ...
        Column(
            modifier = Modifier.fillMaxSize().padding(paddingValues).padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(text = "AirLegacy Login", style = MaterialTheme.typography.headlineLarge)
            Spacer(Modifier.height(32.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Usuario") })
            Spacer(Modifier.height(16.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Contraseña") })
            Spacer(Modifier.height(32.dp))

            Button(onClick = onLoginSuccess) { Text("Iniciar Sesión") }
            TextButton(onClick = onGoRegister) { Text("¿No tienes cuenta? Regístrate") }
        }
    }
}