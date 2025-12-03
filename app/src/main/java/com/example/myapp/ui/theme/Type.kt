package com.example.myapp.ui.theme

import androidx.compose.material3.Typography
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import com.example.myapp.R

// Definición de la fuente personalizada
val SchoolbellFontFamily = FontFamily(
    Font(R.font.schoolbell) // Asegúrate que el nombre del archivo .ttf coincida
)

// Definición de los estilos tipográficos personalizados
val Typography = Typography(
    // Ejemplo: Aplicando la fuente personalizada a un estilo existente
    displayLarge = TextStyle(
        fontFamily = SchoolbellFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 57.sp,
        lineHeight = 64.sp,
        letterSpacing = (-0.25).sp,
    ),
    headlineLarge = TextStyle(
        fontFamily = SchoolbellFontFamily,
        fontWeight = FontWeight.Normal,
        fontSize = 32.sp, // Tamaño ajustado
        lineHeight = 40.sp,
        letterSpacing = 0.sp,
    ),
    // Puedes personalizar otros estilos también
    bodyLarge = TextStyle(
        fontFamily = FontFamily.Default, // Vuelve a la fuente predeterminada para el cuerpo
        fontWeight = FontWeight.Normal,
        fontSize = 16.sp,
        lineHeight = 24.sp,
        letterSpacing = 0.5.sp
    )
    // ... otros estilos ...
)