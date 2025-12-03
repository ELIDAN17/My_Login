package com.example.myapp.ui.theme

import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.ColorScheme
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.darkColorScheme
import androidx.compose.material3.lightColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.graphics.Color // Importante para usar Color.Black, etc.

// Definición del esquema de color para modo claro
private val LightColorScheme = lightColorScheme(
    primary = Purple40,
    onPrimary = Color.White, // Texto sobre el color primario
    secondary = PurpleGrey40,
    onSecondary = Color.White,
    tertiary = Pink40,
    onTertiary = Color.White,
    background = Color(0xFFFFFBFE), // Fondo principal
    onBackground = Color(0xFF1C1B1F), // Texto sobre el fondo principal
    surface = Color(0xFFFFFBFE), // Fondo de tarjetas, etc.
    onSurface = Color(0xFF1C1B1F), // Texto sobre superficies
    surfaceVariant = PurpleGrey80, // Variante de superficie
    onSurfaceVariant = Color(0xFF49454F), // Texto sobre superficie variante
    outline = Color(0xFF79747E), // Color para bordes
    error = Color.Red, // Color para errores
    onError = Color.White, // Texto sobre error
    // Puedes añadir más colores si es necesario
)

// Definición del esquema de color para modo oscuro
private val DarkColorScheme = darkColorScheme(
    primary = Purple80,
    onPrimary = Color.Black,
    secondary = PurpleGrey80,
    onSecondary = Color.Black,
    tertiary = Pink80,
    onTertiary = Color.Black,
    background = Color(0xFF1C1B1F),
    onBackground = Color(0xFFE6E1E5),
    surface = Color(0xFF1C1B1F),
    onSurface = Color(0xFFE6E1E5),
    surfaceVariant = PurpleGrey40,
    onSurfaceVariant = Color(0xFFCAC4D0),
    outline = Color(0xFF938F99),
    error = Color.Red, // Puedes mantener el mismo o cambiarlo
    onError = Color.Black,
    // Puedes añadir más colores si es necesario
)

@Composable
fun GuiaLaboratorio5Theme(
    darkTheme: Boolean = isSystemInDarkTheme(),
    // dynamicColor: Boolean = true, // Opcional: para usar colores dinámicos de Material You (requiere API 31+)
    content: @Composable () -> Unit
) {
    val colorScheme = when {
        // if (dynamicColor && Build.VERSION.SDK_INT >= Build.VERSION_CODES.S) {
        //     val context = LocalContext.current
        //     if (darkTheme) dynamicDarkColorScheme(context) else dynamicLightColorScheme(context)
        // } else
        darkTheme -> DarkColorScheme
        else -> LightColorScheme
    }

    MaterialTheme(
        colorScheme = colorScheme,
        typography = Typography, // Lo definiremos en el siguiente paso
        shapes = Shapes,         // Lo definiremos en el paso posterior
        content = content
    )
}