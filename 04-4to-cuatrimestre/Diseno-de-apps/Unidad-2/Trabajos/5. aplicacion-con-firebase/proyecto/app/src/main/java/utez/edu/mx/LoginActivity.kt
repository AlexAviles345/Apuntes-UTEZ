package utez.edu.mx

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuth

class LoginActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_login)

        // Obtener referencias a los elementos de la interfaz de usuario
        val emailEditText = findViewById<EditText>(R.id.emailEditText)
        val passwordEditText = findViewById<EditText>(R.id.passwordEditText)
        val registerButton = findViewById<Button>(R.id.registerButton)
        val loginButton = findViewById<Button>(R.id.loginButton)
        val logoutButton = findViewById<Button>(R.id.logoutButton)

        // Inicializar la instancia de autenticacion de Firebase
        val auth = FirebaseAuth.getInstance()

        // Configurar el boton de registro
        registerButton.setOnClickListener{
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // Validar que el campo de correo no esté vacio
            if(email.isEmpty()){
                emailEditText.error = "El correo electronico es obligatorio"
                emailEditText.requestFocus()
                return@setOnClickListener
            }

            // Validar que el campo de contraseña no esté vacio
            if(password.isEmpty()){
                passwordEditText.error = "La contraseña es obligatoria"
                passwordEditText.requestFocus()
                return@setOnClickListener
            }

            // Verificar que la contraseña tenga al menos 6 caracteres
            if(password.length < 6){
                passwordEditText.error = "La contraseña debe tener al menos 6 caracteres"
                passwordEditText.requestFocus()
                return@setOnClickListener
            }

            // Intentar crear un usuario con el correo y la contraseña proporcionados
            auth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
                    } else {
                        Toast.makeText(this, "Error en el registro: ${task.exception?.message}",
                            Toast.LENGTH_SHORT).show()
                    }
                }
        }

        // Configurar el boton de inicio de sesion
        loginButton.setOnClickListener{
            val email = emailEditText.text.toString().trim()
            val password = passwordEditText.text.toString().trim()

            // Validar que el campo de correo no esté vacio
            if(email.isEmpty()){
                emailEditText.error = "El correo electronico es obligatorio"
                emailEditText.requestFocus()
                return@setOnClickListener
            }

            // Validar que el campo de contraseña no esté vacio
            if(password.isEmpty()){
                passwordEditText.error = "La contraseña es obligatoria"
                passwordEditText.requestFocus()
                return@setOnClickListener
            }

            // Intentar iniciar sesion con el correo y la contraseña roporcionada
            auth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener { task ->
                    if(task.isSuccessful){
                        Toast.makeText(this, "Inicio de sesion exitoso", Toast.LENGTH_SHORT).show()
                        val intent = Intent(this, P8RealtimeDatabaseActivity::class.java)

                        // Configurar el Intent para que cierre la actividad actual y evitar regresar a ella
                        intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_NEW_TASK)
                        startActivity(intent)

                        //Finalizar la actividad actual para que no quede en el stack
                        finish()
                    } else {
                        Toast.makeText(
                            this, "Error al iniciar sesion: ${task.exception?.message}",
                            Toast.LENGTH_SHORT
                        ).show()
                    }
                }

        }

        // Configurar el boton de cierre de sesion
        logoutButton.setOnClickListener{
            auth.signOut() // Cierra la sesion de Firebase
            Toast.makeText(this, "Sesion cerrada", Toast.LENGTH_SHORT).show()
            // Redirigir a la LoginActivity
            startActivity(Intent(this, LoginActivity::class.java))
            finish()
        }
    }
}