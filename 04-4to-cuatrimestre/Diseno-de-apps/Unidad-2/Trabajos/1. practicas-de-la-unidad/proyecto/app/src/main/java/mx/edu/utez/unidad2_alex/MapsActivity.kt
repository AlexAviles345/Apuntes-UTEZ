package mx.edu.utez.unidad2_alex

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Button

import com.google.android.gms.maps.CameraUpdateFactory
import com.google.android.gms.maps.GoogleMap
import com.google.android.gms.maps.OnMapReadyCallback
import com.google.android.gms.maps.SupportMapFragment
import com.google.android.gms.maps.model.LatLng
import com.google.android.gms.maps.model.MarkerOptions
import mx.edu.utez.unidad2_alex.databinding.ActivityMapsBinding

class MapsActivity : AppCompatActivity(), OnMapReadyCallback {

    private var mapTypeIndex = 0; // Indice para alternar entre los tipos de mapa
    private lateinit var map: GoogleMap
    private lateinit var binding: ActivityMapsBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMapsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Obtener el fragmento del mapa
        val mapFragment = supportFragmentManager
            .findFragmentById(R.id.map) as SupportMapFragment
        mapFragment.getMapAsync(this)

        // Configurar el boton para cambiar el tipo de mapa
        findViewById<Button>(R.id.btnChangeMapType).setOnClickListener{
            changeMapType()
        }
    }

    /**
     * Manipulates the map once available.
     * This callback is triggered when the map is ready to be used.
     * This is where we can add markers or lines, add listeners or move the camera. In this case,
     * we just add a marker near Sydney, Australia.
     * If Google Play services is not installed on the device, the user will be prompted to install
     * it inside the SupportMapFragment. This method will only be triggered once the user has
     * installed Google Play services and returned to the app.
     */
    override fun onMapReady(googleMap: GoogleMap) {
        map = googleMap

        // Habilitar controles de zoom
        map.uiSettings.isZoomControlsEnabled = true
        map.isBuildingsEnabled = true
        map.isTrafficEnabled = true

        // Configurar una ubicacion inicial (Ejemplo: Ciudad de Mexico)
        val mexicoCity = LatLng(19.432608, -99.133209)
        map.moveCamera(CameraUpdateFactory.newLatLngZoom(mexicoCity, 15f))

        // Agregar un marcador en la ubicacion inicial
        map.addMarker(
            MarkerOptions()
                .position(mexicoCity)
                .title("Ciudad de Mexico")
        )

        // Agregar otro marcador  con una descripcion personalizada
        val guadalajara = LatLng(20.659698, -103.349609)
        map.addMarker(
            MarkerOptions()
                .position(guadalajara)
                .title("Guadalajara")
                .snippet("Capital de Jalisco")
        )

        // Otro nuevo marcador 18.78, -99.23
        val xochitepec = LatLng(18.78, -99.23)
        map.addMarker(
            MarkerOptions()
                .position(xochitepec)
                .title("Xochitepec")
                .snippet("Pueblo magico")
        )

    }

    private fun changeMapType() {
        // Lista de tipos de mapa
        val mapTypes = listOf(
            GoogleMap.MAP_TYPE_NORMAL,
            GoogleMap.MAP_TYPE_SATELLITE,
            GoogleMap.MAP_TYPE_TERRAIN,
            GoogleMap.MAP_TYPE_HYBRID
        )

        // Alternar el tipo de mapa
        mapTypeIndex = (mapTypeIndex + 1) % mapTypes.size
        map.mapType = mapTypes[mapTypeIndex]
    }
}