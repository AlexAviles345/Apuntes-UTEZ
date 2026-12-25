package com.example.u2_p2encuestasencilla

import android.os.Bundle
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity

class P2DestinoEncuesta : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_p2_destino_encuesta)

        // Se buscan los botones
        val textViewCine = findViewById<TextView>(R.id.textViewR1Cine)
        val textViewViajar = findViewById<TextView>(R.id.textViewR2Viajar)
        val textViewLeer = findViewById<TextView>(R.id.textViewR3Leer)
        val textViewHobbies = findViewById<TextView>(R.id.textViewR4Hobbies)
        val textViewMacota = findViewById<TextView>(R.id.textViewR5Mascota)

        // Se recolectan las respuestas mandadas en el filter
        val cineRespuesta = intent.getStringExtra("cine")
        val viajarRespuesta = intent.getStringExtra("viajar")
        val leerRespuesta = intent.getStringExtra("leer")
        val videojuegosBoolean = intent.getBooleanExtra("videojuegos", false)
        val pelisBoolean = intent.getBooleanExtra("pelis", false)
        val cocinarBoolean = intent.getBooleanExtra("cocinar", false)
        val deporteBoolean = intent.getBooleanExtra("deporte", false)
        val mascotaBoolean = intent.getBooleanExtra("mascota", false)

        // Se llenan los textView con las respuestas del usuario
        textViewCine.setText("¿Le gusta el ciner?: " + cineRespuesta)
        textViewViajar.setText("¿Prefiere viajas en verano?: " + viajarRespuesta)
        textViewLeer.setText("¿Le gusta leer libros?: " + leerRespuesta)

        var textHobbies = "Hobbies: \n"
        if(videojuegosBoolean){
            textHobbies += " • Jugar videojuegos\n"
        }
        if(pelisBoolean){
            textHobbies += " • Ver peliculas y series\n"
        }
        if(cocinarBoolean){
            textHobbies += " • Cocinar\n"
        }
        if(deporteBoolean){
            textHobbies += " • Practicar un deporte\n"
        }
        textViewHobbies.setText(textHobbies)

        textViewMacota.setText( if (mascotaBoolean) "¿Tiene mascota?: Si" else "¿Tiene mascota?: No")

    }
}