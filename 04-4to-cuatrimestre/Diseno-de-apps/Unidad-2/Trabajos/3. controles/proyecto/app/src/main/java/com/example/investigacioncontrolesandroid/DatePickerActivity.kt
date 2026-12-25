package com.example.investigacioncontrolesandroid

import android.app.DatePickerDialog
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import java.util.*

class DatePickerActivity : AppCompatActivity() {


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_date_picker)

        var selectedDateText = findViewById<TextView>(R.id.selected_date_text)
        var selectDateButton = findViewById<Button>(R.id.select_date_button)

        selectDateButton.setOnClickListener {

            // Se define la fecha y hora
            val calendar = Calendar.getInstance()
            val year = calendar.get(Calendar.YEAR)
            val month = calendar.get(Calendar.MONTH)
            val day = calendar.get(Calendar.DAY_OF_MONTH)

            val datePickerDialog = DatePickerDialog(this, { _, selectedYear, selectedMonth, selectedDay ->
                // Se añade 1 al mes porque los meses son de 0 a 11
                val monthString = selectedMonth + 1
                val selectedDate = "$selectedDay/$monthString/$selectedYear"
                selectedDateText.text = selectedDate
            }, year, month, day)

            datePickerDialog.show()
        }
    }


}