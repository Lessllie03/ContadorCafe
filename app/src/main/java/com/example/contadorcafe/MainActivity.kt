package com.example.contadorcafe
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.* // Esto es crucial para poder usar 'remember' y 'mutableStateOf'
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
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontFamily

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

//State Hoisting
// Este es mi componente Padre. Aquí elevo el estado.Su única responsabilidad es recordar el número de tazas y pasarle esa información a la interfaz
@Composable
fun AppContadorCafe() {
    // Uso 'remember' para que la app no olvide el número cuando la pantalla se actualice, y 'mutableStateOf(0)' para decirle que es un valor que va a cambiar y que inicia en 0.
    var contadorTazas by remember { mutableStateOf(0) }

    // Aquí llamo a la pantalla "el Hijo" y le paso el valor actual y las acciones para los botones
    PantallaContador(
        tazas = contadorTazas,
        alSumarTaza = { contadorTazas++ }, // Lógica: incrementa en 1
        alReiniciar = { contadorTazas = 0 } // Lógica: regresa a 0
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

        // Advertencia
        if (tazas >= 10) {
            Text(
                text = "¡Demasiada cafeína!",
                color = Color(0xFFD32F2F), // Un rojo de alerta de sistema (más serio)
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
        }
    }
}