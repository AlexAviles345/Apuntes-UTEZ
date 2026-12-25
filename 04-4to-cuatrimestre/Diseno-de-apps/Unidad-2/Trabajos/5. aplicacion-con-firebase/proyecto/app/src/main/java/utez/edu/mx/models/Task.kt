package utez.edu.mx.models

// Modelo de datos para las tareas, que reprenta la estructura en Firebase
data class Task (
    val taskId: String = "",
    val title: String = "",
    val description: String = ""
)