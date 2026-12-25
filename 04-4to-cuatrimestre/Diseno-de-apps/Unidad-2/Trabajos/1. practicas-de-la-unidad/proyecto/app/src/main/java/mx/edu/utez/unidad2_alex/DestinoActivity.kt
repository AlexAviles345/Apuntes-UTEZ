package mx.edu.utez.unidad2_alex

import android.os.Bundle
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class DestinoActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_destino)

        val tvMessage = findViewById<TextView>(R.id.tvMessage)

        // Recuperacion de los datos enviados desde el primer activity -> P2OrigenActivity

        val email = intent.getStringExtra("email")
        val password = intent.getStringExtra("password")

        // Validacion de datos de inicio de sesion
        if (email == "admin@gmail.com" && password == "1234") {
            tvMessage.text = "Bienvenido, $email"

        } else {
            tvMessage.text = "Error! email o contraseña incorrectos"
            Toast.makeText(this, "Intentalo de nuevo", Toast.LENGTH_SHORT).show()
        }
    }
}

// Para identar el codigo -> ctrl + alt + l