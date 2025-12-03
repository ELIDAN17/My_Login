package com.example.myapp // Reemplaza con tu nombre de paquete real

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.myapp.ui.theme.GuiaLaboratorio5Theme // Asegúrate de importar tu tema
// import com.yourpackage.name.R // Importa R si usas imágenes desde res/drawable

@OptIn(ExperimentalMaterial3Api::class) // Necesario para OutlinedTextField
@Composable
fun LoginScreen(modifier: Modifier = Modifier) {
    // Estados para almacenar los valores de los campos de texto
    var email by remember { mutableStateOf("") }
    var password by remember { mutableStateOf("") }

    // Contenido de la pantalla, envuelto en el tema
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Top // Alinea elementos hacia arriba
    ) {

        Spacer(modifier = Modifier.height(50.dp)) // Espacio desde arriba

        // Imagen de perfil o logo (opcional, puedes usar painterResource si tienes una imagen en res/drawable)
        // Image(
        //     painter = painterResource(id = R.drawable.your_logo), // Reemplaza con tu imagen
        //     contentDescription = "Logo",
        //     modifier = Modifier.size(100.dp) // Tamaño de la imagen
        // )

        Spacer(modifier = Modifier.height(30.dp)) // Espacio después del logo

        // Texto de Bienvenida (usando tipografía del tema)
        Text(
            text = "Welcome EliteSnow!",
            style = MaterialTheme.typography.headlineLarge, // Aplica el estilo headlineLarge del tema
            color = MaterialTheme.colorScheme.primary,      // Aplica color primario del tema
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Spacer(modifier = Modifier.height(20.dp))

        // Campo de texto para Email (aplicando colores y formas del tema)
        OutlinedTextField(
            value = email,
            onValueChange = { email = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium, // Aplica la forma del tema
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary, // Color del borde cuando está enfocado
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant, // Color del borde cuando no está enfocado
                // Puedes personalizar más colores aquí si es necesario
            ),
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Email,
                imeAction = ImeAction.Next
            )
        )

        Spacer(modifier = Modifier.height(16.dp)) // Espacio entre campos

        // Campo de texto para Password (aplicando colores y formas del tema)
        OutlinedTextField(
            value = password,
            onValueChange = { password = it },
            label = { Text("Password") },
            modifier = Modifier.fillMaxWidth(),
            shape = MaterialTheme.shapes.medium, // Aplica la forma del tema
            colors = OutlinedTextFieldDefaults.colors(
                focusedBorderColor = MaterialTheme.colorScheme.primary,
                unfocusedBorderColor = MaterialTheme.colorScheme.onSurfaceVariant,
                // Puedes personalizar más colores aquí si es necesario
            ),
            // visualTransformation = PasswordVisualTransformation(), // Descomenta para ocultar contraseña
            keyboardOptions = KeyboardOptions(
                keyboardType = KeyboardType.Password,
                imeAction = ImeAction.Done
            )
        )

        Spacer(modifier = Modifier.height(24.dp)) // Espacio antes del botón

        // Botón de Login (aplicando colores y formas del tema)
        Button(
            onClick = { /* Acción del botón */ },
            shape = MaterialTheme.shapes.large, // Aplica la forma del tema
            colors = ButtonDefaults.buttonColors(
                containerColor = MaterialTheme.colorScheme.primary,
                contentColor = MaterialTheme.colorScheme.onPrimary
            ),
            modifier = Modifier
                .fillMaxWidth()
                .height(48.dp) // Altura del botón
        ) {
            Text(
                text = "Login",
                style = MaterialTheme.typography.labelLarge // Aplica la tipografía del tema
            )
        }

        Spacer(modifier = Modifier.height(16.dp)) // Espacio antes de "Forgot Password"

        // Texto de "Forgot Password" (aplicando color y tipografía del tema)
        Text(
            text = "Forgot Password?",
            style = MaterialTheme.typography.bodyLarge, // Ejemplo: usando bodyLarge
            color = MaterialTheme.colorScheme.primary,  // Color primario
            textAlign = TextAlign.Center
        )

        Spacer(modifier = Modifier.height(24.dp)) // Espacio antes del footer

        // Footer (aplicando color y tipografía del tema)
        Text(
            text = "Don't have an account? Sign Up",
            style = MaterialTheme.typography.bodyLarge, // Ejemplo: usando bodyLarge
            color = MaterialTheme.colorScheme.onSurface, // Color sobre la superficie
            textAlign = TextAlign.Center
        )
    }
}

// Previsualización de la pantalla de login
@Preview(showBackground = true)
@Composable
fun LoginScreenPreview() {
    GuiaLaboratorio5Theme {
        Surface(
            modifier = Modifier.fillMaxSize(),
            color = MaterialTheme.colorScheme.background
        ) {
            LoginScreen()
        }
    }
}