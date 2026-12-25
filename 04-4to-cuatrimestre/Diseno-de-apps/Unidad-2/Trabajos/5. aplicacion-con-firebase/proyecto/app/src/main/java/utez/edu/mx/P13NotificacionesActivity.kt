package utez.edu.mx

import android.Manifest
import android.app.NotificationChannel
import android.app.NotificationManager
import android.app.PendingIntent
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Bitmap
import android.graphics.BitmapFactory
import android.os.Build
import android.os.Bundle
import android.util.Log
import android.widget.Button
import androidx.activity.result.contract.ActivityResultContracts
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.app.NotificationCompat
import androidx.core.app.NotificationManagerCompat


class P13NotificacionesActivity : AppCompatActivity() {


    // Identificador único del canal de notificaciones
    private val channelId = "test_id"


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_p13_notificaciones)


        Log.d("Depuración", "Actividad creada correctamente")


        // Crear el canal de notificaciones si es necesario (solo para Android 8.0+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
            val channelName = "Test Channel" // Nombre visible del canal
            val importance = NotificationManager.IMPORTANCE_HIGH // Nivel de importancia para la notificación
            val channel = NotificationChannel(channelId, channelName, importance).apply {
                description = "Canal para notificaciones de prueba" // Descripción para el canal
            }
            val manager = getSystemService(NotificationManager::class.java)
            manager?.createNotificationChannel(channel) // Creación del canal
            Log.d("Depuración", "Canal de notificación creado")
        }


        // Verificar y solicitar permiso de notificaciones (requerido en Android 13+)
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            if (ActivityCompat.checkSelfPermission(
                    this,
                    Manifest.permission.POST_NOTIFICATIONS
                ) != PackageManager.PERMISSION_GRANTED
            ) {
                // Solicitar el permiso si no está concedido
                requestNotificationPermission()
            } else {
                // Mostrar una notificación con retraso si el permiso ya está concedido
                mostrarNotificacionConRetraso()
            }
        } else {
            // En versiones anteriores a Android 13 no es necesario pedir permiso
            mostrarNotificacionConRetraso()
        }


        // Configuración del botón para enviar una notificación avanzada
        val btnNotificar = findViewById<Button>(R.id.btnNotificar)
        btnNotificar.setOnClickListener {
            try {
                mostrarNotificacionAvanzada() // Enviar la notificación avanzada
                Log.d("Depuración", "Notificación enviada correctamente")
            } catch (e: Exception) {
                Log.e("Error", "Error al mostrar la notificación: ${e.message}")
            }
        }


        // Configuración del botón para enviar una notificación con texto largo
        val btnNotificacionLarga = findViewById<Button>(R.id.btnNotificacionLarga)
        btnNotificacionLarga.setOnClickListener {
            mostrarNotificacionConTextoLargo()
        }
    }


    // Solicita permiso de notificaciones para Android 13+
    private fun requestNotificationPermission() {
        val requestPermissionLauncher = registerForActivityResult(
            ActivityResultContracts.RequestPermission()
        ) { isGranted: Boolean ->
            if (isGranted) {
                Log.d("Permisos", "Permiso concedido")
                mostrarNotificacionConRetraso()
            } else {
                Log.e("Permisos", "Permiso denegado")
            }
        }


        // Lanza la solicitud del permiso
        requestPermissionLauncher.launch(Manifest.permission.POST_NOTIFICATIONS)
    }


    // Muestra una notificación después de un retraso de 2 segundos
    private fun mostrarNotificacionConRetraso() {
        window.decorView.postDelayed({
            try {
                mostrarNotificacion() // Enviar notificación básica
                Log.d("Depuración", "Notificación enviada correctamente")
            } catch (e: Exception) {
                Log.e("Error", "Error al mostrar la notificación: ${e.message}")
            }
        }, 2000)
    }


    // Construye y envía una notificación básica
    private fun mostrarNotificacion() {
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(android.R.drawable.ic_dialog_info) // Ícono de la notificación
            .setContentTitle("Notificación de prueba") // Título de la notificación
            .setContentText("Esto es una notificación de prueba.") // Texto de la notificación
            .setPriority(NotificationCompat.PRIORITY_HIGH) // Nivel de prioridad
            .setAutoCancel(true) // La notificación desaparece al tocarla
            .build()


        // Enviar la notificación
        NotificationManagerCompat.from(this).notify(1001, notification)
        Log.d("Depuración", "Notificación construida y enviada")
    }


    // Construye y envía una notificación avanzada con imagen grande
    private fun mostrarNotificacionAvanzada() {
        // Carga una imagen para mostrarla en la notificación
        val bitmap = BitmapFactory.decodeResource(resources, R.drawable.ic_notification)
        if (bitmap == null) {
            Log.e("Depuración", "El recurso ic_notification no pudo ser decodificado")
            return // Salir si no se puede cargar la imagen
        }


        // Acción que ocurre al hacer clic en la notificación (reabrir esta actividad)
        val intent = Intent(this, P13NotificacionesActivity::class.java)
        val pendingIntent = PendingIntent.getActivity(
            this,
            0,
            intent,
            PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
        )


        // Construir la notificación avanzada
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_accept) // Ícono de la notificación
            .setContentTitle("Notificación Avanzada") // Título
            .setContentText("Texto inicial de la notificación.") // Texto principal
            .setStyle(
                NotificationCompat.BigPictureStyle() // Estilo con imagen grande
                    .bigPicture(bitmap) // Imagen grande
                    .bigLargeIcon(null as Bitmap?) // Sin ícono adicional
            )
            .setContentIntent(pendingIntent) // Acción al tocar
            .setAutoCancel(true) // La notificación desaparece al tocarla
            .setPriority(NotificationCompat.PRIORITY_HIGH) // Prioridad alta
            .build()


        // Enviar la notificación
        NotificationManagerCompat.from(this).notify(1003, notification)
        Log.d("Depuración", "Notificación avanzada enviada")
    }


    // Construye y envía una notificación con texto largo
    private fun mostrarNotificacionConTextoLargo() {
        val notification = NotificationCompat.Builder(this, channelId)
            .setSmallIcon(R.drawable.ic_accept) // Ícono de la notificación
            .setContentTitle("Notificación con Texto Largo") // Título
            .setContentText("Texto inicial de la notificación.") // Texto corto visible sin expandir
            .setStyle(
                NotificationCompat.BigTextStyle() // Estilo con texto largo
                    .bigText(
                        "Este es un ejemplo de notificación con texto largo. " +
                                "Puedes añadir información adicional para el usuario en este espacio."
                    )
            )
            .setAutoCancel(true) // Desaparece al tocarla
            .setPriority(NotificationCompat.PRIORITY_HIGH) // Prioridad alta
            .build()


        // Enviar la notificación
        NotificationManagerCompat.from(this).notify(1004, notification)
        Log.d("Depuración", "Notificación con texto largo enviada")
    }
}
