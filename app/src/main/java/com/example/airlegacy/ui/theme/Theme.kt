package com.example.airlegacy.ui.theme

import android.os.Build
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.dynamicDarkColorScheme
import androidx.compose.material3.dynamicLightColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.platform.LocalContext

// Paleta para el modo oscuro, usando los nuevos colores
private val DarkColorScheme = darkColorScheme(
    primary = Red, // El rojo como color principal de acento
    onPrimary = White,
    secondary = MidGrey, // Gris medio para elementos secundarios
    onSecondary = White,
    background = Black, // Fondo negro
    onBackground = White,
    surface = DarkGrey, // Superficies como tarjetas en gris oscuro
    onSurface = White
)

// Paleta para el modo claro
private val LightColorScheme = lightColorScheme(
    primary = Red, // El rojo como color principal de acento
    onPrimary = White,
    secondary = MidGrey, // Gris medio para elementos secundarios
    onSecondary = Black,
    background = White, // Fondo blanco
    onBackground = Black,
    surface = LightGrey, // Superficies como tarjetas en gris claro
    onSurface = Black
)

@Composable
fun AirlegacyTheme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // El color dinámico no es ideal para una estética de marca fuerte
    dynamicColor: Boolean = false, // Lo desactivamos para usar nuestra paleta personalizada
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S -> {
            val context = LocalContext.current
            if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        }

        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography,
        content = content
    )
}
