package mx.edu.utez.unidad2_alex

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class P1MensajesActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_p1_mensajes)

        //Referencia al boton
        val buttonShowDialog = findViewById<Button>(R.id.buttonShowDialog)

        // Listener para el boton
        buttonShowDialog.setOnClickListener {
            //AlertDialog: El diálogo se muestra cuando el usuario
            // toca el botón "Mostrar Alerta". Tiene dos opciones,
            // "Aceptar" y "Cancelar". Si selecciona "Aceptar", muestra un Toast y registra un mensaje en el log.
            // Crear el AlertDialog
            val builder = AlertDialog.Builder(this)
            builder.setTitle("Confirmacion")
            builder.setMessage("¿Estas seguro de que quieres continuar?")
            builder.setPositiveButton("Aceptar") { dialog, wich ->
                // Mostrar un Toast al confirmar
                //Toast: Se muestra cuando el usuario
                // hace clic en "Aceptar" dentro del diálogo
                // de alerta.
                Toast.makeText(this, "Operacion confirmada", Toast.LENGTH_SHORT).show()

                // Registrar en el log
                // Log: Se registra un mensaje en el log para hacer seguimiento de la accion del usuario
                Log.d("MainActivity", "El usuario confirmó la operación")
                //   Verbose (v): Muy detallado, se usa raramente fuera de la depuración intensiva.
                //   Debug (d): Mensajes útiles durante el desarrollo para diagnóstico.
                //    Info (i): Información importante pero no crítica.
                //   Warning (w): Situaciones inesperadas que no causan fallos graves.
                //   Error (e): Fallos graves que afectan el funcionamiento de la app.
                //   WTF (wtf): Fallos catastróficos que nunca deberían ocurrir.

                Log.v("MainActivity", "Mensaje muy detallado (Verbose)")
                Log.d("MainActivity", "Mensaje de depuración (Debug)")
                Log.i("MainActivity", "Información general (Info)")
                Log.w("MainActivity", "Advertencia de posible problema (Warning)")
                Log.e("MainActivity", "Error critico (Error)")
                Log.wtf("MainActivity", "¡Falló algo que no debería haber fallado! (WTF)")
            }
            builder.setNegativeButton("Cancelar") { dialog, wich ->
                // Cerrar el dialogo sin hacer nada
                dialog.dismiss()
            }

            // Mostrar el AlertDialog
            val dialog: AlertDialog = builder.create()
            dialog.show()

        }
    }
}