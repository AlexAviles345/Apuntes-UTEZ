package com.example.login4d

import android.os.Bundle
import android.provider.MediaStore.Audio.Radio
import android.widget.ArrayAdapter
import android.widget.Button
import android.widget.CheckBox
import android.widget.EditText
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Spinner
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

class Formulario : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_formulario)

        val editTextName = findViewById<EditText>(R.id.editTextName)
        val editTextEmail = findViewById<EditText>(R.id.editTextEmail)
        val editTextPassword = findViewById<EditText>(R.id.editTexPassword)
        val spinnerCountry = findViewById<Spinner>(R.id.spinnerCountry)
        val radioGroupGender = findViewById<RadioGroup>(R.id.radioGroupGender)
        val checkBoxTerms = findViewById<CheckBox>(R.id.checkBoxTerms)
        val buttonRegister = findViewById<Button>(R.id.buttonRegister)

        // Configuracion de los valores para el Spinner
        val countries = arrayOf("Selecciona tu pais", "Mexico", "Estados Unidos", "Canadá", "España")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_item, countries)
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        spinnerCountry.adapter = adapter

        buttonRegister.setOnClickListener {
            val name = editTextName.text.toString().trim()
            val email = editTextEmail.text.toString().trim()
            val password = editTextPassword.text.toString().trim()
            val country = spinnerCountry.selectedItem.toString()
            val genderId = radioGroupGender.checkedRadioButtonId
            val gender = if (genderId != -1) findViewById<RadioButton>(genderId).text.toString() else ""
            val termsAccepted = checkBoxTerms.isChecked

            if(validateInputs(name, email, password, country, gender, termsAccepted)){
                // Proceso de registro exitoso
                Toast.makeText(this, "Registro exitoso", Toast.LENGTH_SHORT).show()
            }

        }

    }

    private fun validateInputs(name: String, email: String, password: String, country: String, gender: String, termsAccepted: Boolean): Boolean {
        if (name.isEmpty()) {
            showToast("El nombre no puede estar vacío")
            return false
        }
        if (email.isEmpty() || !android.util.Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            showToast("Por favor, ingresa un correo electrónico válido")
            return false
        }
        if (password.length < 6) {
            showToast("La contraseña debe tener al menos 6 caracteres")
            return false
        }
        if (country == "Selecciona tu país") {
            showToast("Por favor, selecciona tu país")
            return false
        }
        if (gender.isEmpty()) {
            showToast("Por favor, selecciona tu género")
            return false
        }
        if (!termsAccepted) {
            showToast("Debes aceptar los términos y condiciones")
            return false
        }
        return true
    }


    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}