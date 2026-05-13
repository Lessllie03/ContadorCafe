package com.example.contadorcafe

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
// --- NUEVOS IMPORTS PARA ANIMACIÓN Y VIEWMODEL ---
import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.slideInVertically
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewmodel.compose.viewModel
// --------------------------------------------------
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.* // Aún usamos esto para el ViewModel
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.contadorcafe.ui.theme.ContadorCafeTheme
import androidx.compose.foundation.background
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ButtonDefaults

// --- MEJORA 1: VIEWMODEL (Tema 4 de tu presentación) ---
// Sacamos la lógica y la "memoria" de la pantalla visual y la metemos en este "gerente".
// El ViewModel sobrevive si rotas la pantalla de tu teléfono y mantiene el código mucho más ordenado.
class ContadorViewModel : ViewModel() {
    // La memoria ahora vive aquí. Usamos private set para que nadie desde afuera lo modifique sin usar las funciones oficiales.
    var contadorTazas by mutableStateOf(0)
        private set

    fun incrementar() {
        contadorTazas++
    }

    fun resetear() {
        contadorTazas = 0
    }
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ContadorCafeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    // Arrancamos nuestra aplicación llamando al componente Padre
                    AppContadorCafe()
                }
            }
        }
    }
}

// State Hoisting
// Este es mi componente Padre. Ahora, en lugar de recordar el número él mismo, le pide los datos al ViewModel.
@Composable
fun AppContadorCafe(miViewModel: ContadorViewModel = viewModel()) {

    // Aquí llamo a la pantalla "el Hijo" y le paso el valor actual y las acciones conectadas directamente a las funciones de mi ViewModel.
    PantallaContador(
        tazas = miViewModel.contadorTazas,
        alSumarTaza = { miViewModel.incrementar() }, // Lógica: delega la acción al ViewModel
        alReiniciar = { miViewModel.resetear() } // Lógica: delega la acción al ViewModel
    )
}

// Componente Hijo Stateless, este componente solo dibuja. No tiene memoria propia, obedece a lo que el Padre le manda.
@Composable
fun PantallaContador(
    tazas: Int,
    alSumarTaza: () -> Unit,
    alReiniciar: () -> Unit
) {

    val colorFondo = Color(0xFFF3F4F6) // Gris muy claro, da aspecto de limpieza
    val colorPrimario = Color(0xFF5D4037) // Café oscuro elegante
    val colorTarjeta = Color(0xFFFFFFFF) // Blanco puro

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(colorFondo)
            .padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Text(
            text = "Contador de café:",
            fontSize = 20.sp,
            fontWeight = FontWeight.Medium,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(32.dp))

        Box(
            contentAlignment = Alignment.Center,
            modifier = Modifier
                .size(180.dp) // Hacemos un cuadro grande
                .background(colorTarjeta, shape = RoundedCornerShape(32.dp)) // Bordes redondeados
        ) {
            Text(
                text = "$tazas",
                fontSize = 80.sp, // Número gigante para que parezca contador
                fontWeight = FontWeight.Bold,
                color = colorPrimario
            )
        }

        Spacer(modifier = Modifier.height(48.dp))

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            // Botón de añadir
            Button(
                onClick = alSumarTaza,
                colors = ButtonDefaults.buttonColors(containerColor = colorPrimario),
                modifier = Modifier.height(54.dp), // Botones un poco más altos y fáciles de tocar
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Añadir taza", fontSize = 16.sp, fontWeight = FontWeight.Bold)
            }

            // Botón de reinicio
            Button(
                onClick = alReiniciar,
                colors = ButtonDefaults.buttonColors(containerColor = Color.LightGray),
                modifier = Modifier.height(54.dp),
                shape = RoundedCornerShape(12.dp)
            ) {
                Text("Reiniciar", fontSize = 16.sp, color = Color.DarkGray)
            }
        }

        Spacer(modifier = Modifier.height(40.dp))

        // --- MEJORA 2: ANIMATED VISIBILITY (Tema 3 de tu presentación) ---
        // Reemplazamos el 'if' seco por una animación que aparece automáticamente cuando la condición se cumple.
        AnimatedVisibility(
            visible = tazas >= 10,
            enter = slideInVertically(
                initialOffsetY = { 50 }, // Entra deslizando ligeramente desde abajo
                animationSpec = tween(durationMillis = 400) // Tarda menos de medio segundo
            ) + fadeIn(tween(400)) // Aparece de forma suave
        ) {
            // Tu advertencia intacta, pero ahora animada
            Text(
                text = "¡Demasiada cafeína!",
                color = Color(0xFFD32F2F), // Un rojo de alerta de sistema (más serio)
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}