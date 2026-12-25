package mx.edu.utez.greetingcard4d

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import mx.edu.utez.greetingcard4d.ui.theme.GreEtingCard4DTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            GreEtingCard4DTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Greeting(
                        name = "Alex",
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Greeting(name: String, modifier: Modifier = Modifier) {
    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Color(0xFF6200EE), // Color púrpura
        shape = RoundedCornerShape(16.dp), // Bordes redondeados
        shadowElevation = 8.dp // Sombra
    ) {
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(
                    brush = Brush.linearGradient( // Gradiente de color
                        colors = listOf(Color.Cyan, Color.Magenta, Color.Red)
                    )
                )
                .padding(24.dp),
            contentAlignment = Alignment.Center // Centra el contenido
        ) {
            Text(
                text = "Hola, mi nombre es $name!",
                fontSize = 24.sp, // Tamaño del texto más grande
                color = Color.White, // Color del texto
                fontWeight = FontWeight.Bold, // Texto en negrita
                modifier = Modifier
                    .border(2.dp, Color.White, RoundedCornerShape(8.dp)) // Borde blanco y redondeado
                    .padding(16.dp)

            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    GreEtingCard4DTheme {
        Greeting("Alex")
    }
}