package mx.edu.utez.unidad2_alex

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView

class P5DestinosRVActivity : AppCompatActivity() {
    private lateinit var recyclerView: RecyclerView
    private lateinit var destinoAdapter: DestinoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_p5_destinos_rvactivity)

        recyclerView = findViewById(R.id.recycler_view)
        recyclerView.layoutManager = LinearLayoutManager(this)

        val destinos = listOf(
            DestinoTuristico("Palacio de Bellas Artes", "Un hermoso palacio", R.drawable.palacio_bellas_artes),
            DestinoTuristico("Cabo San Lucas", "Un hermoso cabo", R.drawable.cabo_san_lucas),
            DestinoTuristico("Chichen Itza", "Una hermosa piramide", R.drawable.chichen_itza)
        )

        destinoAdapter = DestinoAdapter(this, destinos)
        recyclerView.adapter = destinoAdapter


    }
}