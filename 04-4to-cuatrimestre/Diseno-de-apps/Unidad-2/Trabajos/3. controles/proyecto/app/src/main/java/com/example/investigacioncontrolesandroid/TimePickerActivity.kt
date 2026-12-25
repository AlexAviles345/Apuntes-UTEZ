package com.example.investigacioncontrolesandroid

import android.app.TimePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.time.LocalTime
import java.util.Calendar

class TimePickerActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_time_picker)

        val btnSelectTime = findViewById<Button>(R.id.btnSelectTime)
        val tvSelectedTime = findViewById<TextView>(R.id.tvSelectedTime)

        btnSelectTime.setOnClickListener {
            // Obtenemos la hora actual
            val calendar = Calendar.getInstance()
            val hour = calendar.get(Calendar.HOUR_OF_DAY)
            val minute = calendar.get(Calendar.MINUTE)

            // Creamos el TimePickerDialog
            val timePickerDialog = TimePickerDialog(this,
                { _, selectedHour, selectedMinute ->
                    // Actualizamos el TextView con la hora seleccionada
                    val formattedTime = String.format("%02d:%02d", selectedHour, selectedMinute)
                    tvSelectedTime.text = "Hora seleccionada: $formattedTime"
                }, hour, minute, true
            ) // true para formato de 24 horas

            // Mostramos el TimePickerDialog
            timePickerDialog.show()
        }
    }
}