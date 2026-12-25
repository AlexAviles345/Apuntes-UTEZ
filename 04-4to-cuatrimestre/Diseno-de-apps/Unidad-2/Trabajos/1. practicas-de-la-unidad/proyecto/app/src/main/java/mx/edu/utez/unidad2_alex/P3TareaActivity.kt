package mx.edu.utez.unidad2_alex

import android.app.*
import android.os.*
import android.widget.*
import android.view.View
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity

class P3TareaActivity : AppCompatActivity() {
    // Declaración de variables para los componentes de la interfaz.
    // Se usa 'lateinit' para inicializarlas más tarde.
    private lateinit var progressBar: ProgressBar
    private lateinit var seekBar: SeekBar
    private lateinit var ratingBar: RatingBar
    private lateinit var textViewPriority: TextView
    private lateinit var textViewDate: TextView
    private lateinit var textViewTime: TextView

    // Variables para almacenar la fecha y la hora seleccionadas.
    private var selectedDate = ""
    private var selectedTime = ""

    // Método 'onCreate' que se ejecuta cuando se crea la actividad.
    override fun onCreate(savedInstanceState: Bundle?) {
        // Llama al metodo del padre para inicializar la actividad
        super.onCreate(savedInstanceState)
        // Asocia la interfaz grafica con el archivo XML 'activity_p3_tarea'
        setContentView(R.layout.activity_p3_tarea)

        // Inicialización de los elementos de la interfaz a través de sus IDs.
        progressBar = findViewById(R.id.progressBar)
        seekBar = findViewById(R.id.seekBar)
        ratingBar = findViewById(R.id.ratingBar)
        textViewPriority = findViewById(R.id.textViewPriority)
        textViewDate = findViewById(R.id.textViewDate)
        textViewTime = findViewById(R.id.textViewTime)
        val buttonSave = findViewById<Button>(R.id.buttonSave)
        val buttonDatePicker = findViewById<Button>(R.id.buttonDatePicker)
        val buttonTimePicker = findViewById<Button>(R.id.buttonTimePicker)

        // Inicialmente, el ProgressBar se oculta para que noi sea visible
        // hasta que se inicie la accion de guardar.
        progressBar.visibility = View.INVISIBLE

        // Configuración del 'SeekBar' para ajustar la prioridad
        seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
            // Metodo que se ejecuta cuando cambia el progreso del 'SeekBar'
            override fun onProgressChanged(seekBar: SeekBar?, progress: Int, fromUser: Boolean){
                // Actualiza el 'TextView' para mostrar el valor de la prioridad seleccionada.
                textViewPriority.text = "Prioridad: $progress"
            }

            // Metodos vacios para cuando se empieza y se detiene el movimiento del 'SeekBar'
            override fun onStartTrackingTouch(seekBar: SeekBar?) {}
            override fun onStopTrackingTouch(seekBar: SeekBar?) {}
        })

        // Configuracion del boton para abrir el DatePickerDialog
        buttonDatePicker.setOnClickListener {
            // Muestra un dialogo para seleccionar una fecha
            // Al seleccionar la fecha, acualiza la variable y el 'TextView'
            val datePickerDialog = DatePickerDialog(this, { _, year, month, dayOfMonth ->
                selectedDate = "$dayOfMonth/${month + 1}/$year"
                textViewDate.text = "Fecha: $selectedDate"
            }, 2024, 0, 1) // Se inicia el dialogo con la fecha: 1 de enero de 2024
            datePickerDialog.show()
        }

        // Configuracion del boton para abrir el TimePickerDialog
        buttonTimePicker.setOnClickListener {
            // Muestra un dialog para seleccionar una hora.
            // Al seleccionar la hora, actualiza la variable y el 'TextView'.
            val timePickerDialog = TimePickerDialog(this, { _, hourOfDay, minute ->
                selectedTime = "$hourOfDay:$minute"
                textViewTime.text = "Hora: $selectedTime"
            }, 12, 0, true) // Se inicia el dialogo con la hora: 12:00 (en formato de 24 hrs)
            timePickerDialog.show()
        }

        // Configuracion del boton para guardar la tarea
        buttonSave.setOnClickListener {
            // Muestra el 'ProgressBar' como visible para indicar que se está realizando una accion
            progressBar.visibility = View.VISIBLE
            // Usa un 'Handler' para simular un proceso de guardado que dura 3 segundos
            Handler(Looper.getMainLooper()).postDelayed({
                // Despues de 3 segundos, oculta el 'ProgressBar' y muestra  un mensaje de confirmacion
                progressBar.visibility = View.INVISIBLE
                Toast.makeText(this, "Tarea guardada", Toast.LENGTH_SHORT).show()
            }, 3000) // 3000 milisegundos (3 segundos)

            // Configuracion del 'RatingBar' para mostrar un mensaje cuando cambia la calificacion
            ratingBar.setOnRatingBarChangeListener { _,rating, _ ->
                // Muestra un mensaje con la calificacion seleccionada
                Toast.makeText(this, "Calificacion: $rating estrellas", Toast.LENGTH_SHORT).show()
            }
        }
    }
}