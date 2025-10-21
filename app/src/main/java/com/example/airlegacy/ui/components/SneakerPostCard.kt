package com.example.airlegacy.ui.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

/**
 * Tarjeta para mostrar un post de zapatillas en un formato visual de rejilla.
 * Prioriza la imagen.
 */
@Composable
fun SneakerPostCard(
    sneakerName: String,
    author: String,
    imageUrl: String, // Aunque no la usemos aún, la preparamos para el futuro
    onClick: () -> Unit, // Callback para cuando se presione la tarjeta
    modifier: Modifier = Modifier
) {
    Card(
        modifier = modifier.clickable(onClick = onClick), // Hacemos la tarjeta clickable
        elevation = CardDefaults.cardElevation(defaultElevation = 4.dp),
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surface
        )
    ) {
        Column {
            // 1. Placeholder para la imagen de la zapatilla
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .aspectRatio(1f) // Proporción cuadrada como en las tiendas
                    .background(MaterialTheme.colorScheme.secondary.copy(alpha = 0.1f))
            ) {
                // Aquí iría la imagen cargada desde la URL (imageUrl)
                // Por ahora, es solo un cuadro de color.
            }

            // 2. Contenido de texto debajo de la imagen
            Column(modifier = Modifier.padding(12.dp)) {
                Text(
                    text = sneakerName,
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.Bold,
                    maxLines = 1 // Evita que el texto ocupe demasiado espacio
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "@$author",
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.secondary
                )
            }
        }
    }
}
