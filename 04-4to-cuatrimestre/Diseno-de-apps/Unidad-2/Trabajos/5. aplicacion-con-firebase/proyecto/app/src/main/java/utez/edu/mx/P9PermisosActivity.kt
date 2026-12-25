package utez.edu.mx

import android.Manifest
import android.content.pm.PackageManager
import android.os.Bundle
import android.widget.Button
import android.widget.TextView
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.app.ActivityCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.gms.location.FusedLocationProviderClient
import com.google.android.gms.location.LocationServices

class P9PermisosActivity : AppCompatActivity() {
    // Cliente para obtener la ubicacion usando Google Play Services
    private lateinit var fusedLocationClient: FusedLocationProviderClient

    // TextView para mostrar las coordenadas en pantalla
    private lateinit var tvCoordenadas: TextView

    // Codigo para identificar la solicitud de permisos de ubicacion
    private val LOCATION_PERMISSION_REQUEST_CODE = 1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_p9_permisos)
        //Obtiene el boton desde el XML para iniciar la obtencion de ubicacion cuando se presiona
        val btnObtenerUbicacion: Button = findViewById(R.id.btn_obtener_ubicacion)

        // Inicializa el TextView para mostrar las coordenadas
        tvCoordenadas = findViewById(R.id.tv_coordenadas)

        // Inicializa el cliente de ubicacion para acceder a la ultima ubicacion conocida
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this)

        // Configura un listener para el boton que llamara a la funcion obtenerUbicacion()
        btnObtenerUbicacion.setOnClickListener {
            obtenerUbicacion()
        }

    }

    // Funcion para obtener la ubicacion del dispositivo
    private fun obtenerUbicacion() {
        // Verifica si los permisos de ubicacion han sido concebidos
        if(
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_FINE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED &&
            ActivityCompat.checkSelfPermission(
                this,
                Manifest.permission.ACCESS_COARSE_LOCATION
            ) != PackageManager.PERMISSION_GRANTED
        ) {
            // Si no se han concedido, solicita los permisos de ubicacion
            ActivityCompat.requestPermissions(
                this,
                arrayOf(
                    Manifest.permission.ACCESS_FINE_LOCATION,
                    Manifest.permission.ACCESS_COARSE_LOCATION
                ),
                LOCATION_PERMISSION_REQUEST_CODE
            )
        } else {
            // Si los obtiene la ubicacion, extrae latitu y longitud
            fusedLocationClient.lastLocation
                .addOnSuccessListener { location ->
                    if(location != null){
                        // Si se obtiene la ubicacion, extrae latitud y longitud
                        val latitud = location.latitude
                        val longitud = location.latitude
                        // Muestra las coordenadas en el TextVIew
                        tvCoordenadas.text = "Coordenadas: $latitud, $longitud"
                    } else {
                        // Muestra un mensaje si no se pudo obtener la ubicacion
                        Toast.makeText(this, "No se pudo obtener la ubicacion", Toast.LENGTH_SHORT)
                            .show()
                    }
                }
        }
    }

    override fun onRequestPermissionsResult(
        requestCode: Int,
        permissions: Array<out String>,
        grantResults: IntArray
    ) {
        super.onRequestPermissionsResult(requestCode, permissions, grantResults)
        // Verifica si el codigo de solicitud coincide con LOCATION_PERMISSION_REQUEST_CODE
        if (requestCode == LOCATION_PERMISSION_REQUEST_CODE){
            // Si el permiso fue concedido, llama a obtenerUbicacion() nuevamente
            if(grantResults.isNotEmpty() && grantResults[0] == PackageManager.PERMISSION_GRANTED){
                obtenerUbicacion()
            } else {
                // Si el permiso fue denegado, muestra un mensaje de advertencia
                Toast.makeText(this, "Permiso de ubicacion denegado", Toast.LENGTH_SHORT).show()
            }
        }
    }
}