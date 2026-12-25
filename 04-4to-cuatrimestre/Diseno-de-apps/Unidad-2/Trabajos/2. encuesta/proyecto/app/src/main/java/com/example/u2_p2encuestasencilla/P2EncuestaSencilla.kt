package com.example.u2_p2encuestasencilla

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import android.widget.CheckBox
import android.widget.RadioButton
import android.widget.RadioGroup
import android.widget.Switch
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity

class P2EncuestaSencilla : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_p2_encuesta_sencilla)

        // Se recolectan los botones
        val radioGroupP1Cine = findViewById<RadioGroup>(R.id.radioGroupP1Cine)
        val radioGroupP2Viajar = findViewById<RadioGroup>(R.id.radioGroupP2Viajar)
        val radioGroupP3Leer = findViewById<RadioGroup>(R.id.radioGroupP3Leer)

        val checkBoxP4Videojuegos = findViewById<CheckBox>(R.id.checkBoxP4Videojuegos)
        val checkBoxP4Pelis = findViewById<CheckBox>(R.id.checkBoxP4Pelis)
        val checkBoxP4Cocinar = findViewById<CheckBox>(R.id.checkBoxP4Cocinar)
        val checkBoxP4Deporte = findViewById<CheckBox>(R.id.checkBoxP4Deporte)

        val switchP5Mascota = findViewById<Switch>(R.id.switchP5Mascota)

        val buttonEnviar = findViewById<Button>(R.id.buttonEnviar)


        // Al momento de presionar el boton
        buttonEnviar.setOnClickListener {

            val P1CineId = radioGroupP1Cine.checkedRadioButtonId
            val cineRespuesta = if (P1CineId != -1) findViewById<RadioButton>(P1CineId).text.toString() else ""

            val P2ViajarId = radioGroupP2Viajar.checkedRadioButtonId
            val viajarRespuesta = if (P2ViajarId != -1) findViewById<RadioButton>(P2ViajarId).text.toString() else ""

            val P3LeerId = radioGroupP3Leer.checkedRadioButtonId
            val leerRespuesta = if (P3LeerId != -1) findViewById<RadioButton>(P3LeerId).text.toString() else ""

            val videojuegosBoolean = checkBoxP4Videojuegos.isChecked
            val pelisBoolean = checkBoxP4Pelis.isChecked
            val cocinarBoolean = checkBoxP4Cocinar.isChecked
            val deporteBoolean = checkBoxP4Deporte.isChecked

            val mascotaBoolean = switchP5Mascota.isChecked

            // Si las respuestas obligatorias estan marcadas, se mandan las respuestas
            if(validateInputs(cineRespuesta, viajarRespuesta, leerRespuesta)){

                // Creamos el intent para navegar el segundo activity
                val intent = Intent(this, P2DestinoEncuesta::class.java)

                intent.putExtra("cine", cineRespuesta)
                intent.putExtra("viajar", viajarRespuesta)
                intent.putExtra("leer", leerRespuesta)
                intent.putExtra("videojuegos", videojuegosBoolean)
                intent.putExtra("pelis", pelisBoolean)
                intent.putExtra("cocinar", cocinarBoolean)
                intent.putExtra("deporte", deporteBoolean)
                intent.putExtra("mascota", mascotaBoolean)

                // Iniciamos el segundo activity
                startActivity(intent)
            }


        }

    }


    private fun validateInputs(cineRespuesta: String, viajarRespuesta: String, leerRespuesta: String): Boolean {
        if (cineRespuesta.isEmpty()) {
            showToast("Por favor, indique si le gusta el cine")
            return false
        }
        if (viajarRespuesta.isEmpty()) {
            showToast("Por favor, indique si prefiere viajar en verano")
            return false
        }
        if (viajarRespuesta.isEmpty()) {
            showToast("Por favor, indique si le gusta leer libros")
            return false
        }
        return true
    }


    private fun showToast(message: String) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show()
    }

}