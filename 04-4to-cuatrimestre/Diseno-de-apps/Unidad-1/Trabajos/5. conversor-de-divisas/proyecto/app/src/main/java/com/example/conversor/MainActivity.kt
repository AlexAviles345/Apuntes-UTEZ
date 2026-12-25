package com.example.conversor

import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity


class MainActivity : AppCompatActivity() {
    /* lateinit es una palabra clave en Kotlin que indica que una propiedad
    se inicializará más adelante, pero que no será nula. Esto es útil para
    evitar la necesidad de trabajar con variables nullable (?), que requieren
    comprobaciones de nulabilidad en el código.

    Al usar lateinit, le dices al compilador que confías en que esa propiedad
    será inicializada antes de que se use, y que no debería permitir que sea null.
    */
    private lateinit var spinnerFromCurrency: Spinner
    private lateinit var spinnerToCurrency: Spinner
    private lateinit var etAmount: EditText
    private lateinit var btnConverter: Button
    private lateinit var btnClear: Button
    private lateinit var tvResult: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar los elementos del layout

        spinnerToCurrency = findViewById(R.id.spinnerToCurrency)
        spinnerFromCurrency = findViewById(R.id.spinnerFromCurrency)
        etAmount = findViewById(R.id.etAmount)
        btnConverter = findViewById(R.id.btnConvert)
        btnClear = findViewById(R.id.btnClear)
        tvResult = findViewById(R.id.tvResult)

        // Crear los elementos para los Spinners

        val currencies = arrayOf("EUR", "GTQ", "JPY", "CAD", "RUB")
        val adapter = ArrayAdapter(this, android.R.layout.simple_spinner_dropdown_item, currencies)
        spinnerFromCurrency.adapter = adapter
        spinnerToCurrency.adapter = adapter

        // Función para convertir (quetzales a euros)

        fun convertCurrency(amount: Double, fromCurrency: String, toCurrency: String): Double {
            return when (fromCurrency) {
                "GTQ" -> when (toCurrency) {
                    "EUR" -> amount / 8.53
                    "JPY" -> amount * 18.99
                    "CAD" -> amount * 0.18
                    "RUB" -> amount * 12.25

                    else -> amount // Si es la misma divisa
                }

                "EUR" -> when (toCurrency) {
                    "GTQ" -> amount * 8.53
                    "JPY" -> amount * 161.95
                    "CAD" -> amount * 1.49
                    "RUB" -> amount * 104.46

                    else -> amount
                }

                "JPY" -> when (toCurrency) {
                    "EUR" -> amount * 0.0062
                    "GTQ" -> amount * 0.053
                    "CAD" -> amount * 0.0092
                    "RUB" -> amount * 0.65

                    else -> amount
                }

                "CAD" -> when (toCurrency) {
                    "EUR" -> amount * 0.67
                    "GTQ" -> amount * 5.71
                    "JPY" -> amount * 108.33
                    "RUB" -> amount * 69.93

                    else -> amount
                }

                "RUB" -> when (toCurrency) {
                    "EUR" -> amount * 0.0096
                    "GTQ" -> amount * 0.082
                    "JPY" -> amount * 1.55
                    "CAD" -> amount * 0.014

                    else -> amount
                }


                else -> amount
            }

        }
// Acción del botón de conversión
        btnConverter.setOnClickListener {
            val amount = etAmount.text.toString().toDoubleOrNull()
            val fromCurrency = spinnerFromCurrency.selectedItem.toString()
            val toCurrency = spinnerToCurrency.selectedItem.toString()

            if (amount != null) {
                val result = convertCurrency(amount, fromCurrency, toCurrency)
                val formattedResult = String.format("%.2f", result) // Formatear a dos decimales
                tvResult.text = "Resultado: $formattedResult  $toCurrency"
            } else {
                Toast.makeText(this, "Introduce una cantidad válida", Toast.LENGTH_SHORT).show()
            }
        }
        // Acción del botón de limpiar
        btnClear.setOnClickListener {
            etAmount.text.clear() // Limpiar el campo de texto
            tvResult.text = "Resultado: " // Restablecer el resultado
        }
    }
}