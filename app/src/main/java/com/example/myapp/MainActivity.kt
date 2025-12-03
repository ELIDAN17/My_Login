package com.example.myapp // Reemplaza con tu paquete real

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import com.example.myapp.ui.theme.GuiaLaboratorio5Theme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            GuiaLaboratorio5Theme {
                // Asegúrate de que Surface use el colorScheme del tema
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background // Este color ahora viene del tema
                ) {
                    LoginScreen() // Reemplaza con tu composable principal
                }
            }
        }
    }
}

// No necesitas el GreetingScreen ni su Preview si ya tienes LoginScreen