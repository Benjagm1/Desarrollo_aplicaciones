package com.example.airlegacy.ui.screen

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun RegisterScreen(
    onRegisterSuccess: () -> Unit, // Acción para ir a Home después de registrar
    onGoLogin: () -> Unit          // Acción para volver a Login
) {
    Scaffold { paddingValues ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .padding(24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center
        ) {
            Text(
                text = "Crea tu AirLegacy",
                style = MaterialTheme.typography.headlineLarge,
                modifier = Modifier.padding(bottom = 32.dp)
            )

            // Campos de registro
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Usuario") })
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Email") })
            Spacer(modifier = Modifier.height(16.dp))
            OutlinedTextField(value = "", onValueChange = {}, label = { Text("Contraseña") })
            Spacer(modifier = Modifier.height(32.dp))

            // Botón de Registro
            Button(onClick = onRegisterSuccess) { // Llama a la lambda
                Text("Registrar y Entrar")
            }

            // Botón para volver a Login
            TextButton(onClick = onGoLogin) { // Llama a la lambda
                Text("¿Ya tienes cuenta? Inicia Sesión")
            }
        }
    }
}