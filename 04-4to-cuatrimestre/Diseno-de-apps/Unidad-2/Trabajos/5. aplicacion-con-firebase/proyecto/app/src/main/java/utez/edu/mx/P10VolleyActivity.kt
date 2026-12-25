package utez.edu.mx

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.android.volley.Request
import com.android.volley.toolbox.JsonArrayRequest
import com.android.volley.toolbox.Volley
import utez.edu.mx.adapters.UserAdapter
import utez.edu.mx.models.User

class P10VolleyActivity : AppCompatActivity() {
    // Declaracion de variables para el RecyclerView y su adaptador
    private lateinit var recyclerView: RecyclerView
    private lateinit var userAdapter: UserAdapter
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContentView(R.layout.activity_p10_volley)

        // Inicializacion del Recycler y asignacion de un LayoutManager
        recyclerView = findViewById(R.id.recyclerView)
        recyclerView.layoutManager = LinearLayoutManager(this)

        // Llamada al metodo para obtener los datos de los usuarios
        fetchUsers()
    }

    // Metodo ppara obtener una lista de usuarios desde una API REST usando volley
    private fun fetchUsers() {
        // URL de la API desde donde se obtendran los datos
        val url = "https://jsonplaceholder.typicode.com/users"

        // Configuracion de la solicitud JSON para obtener un arreglo de datos
        val request = JsonArrayRequest(
            Request.Method.GET, // Metodo HTTP ( GET en este caso )
            url, // URL de la API
            null, // No se envia un cuerpo en la solicitud
            { response ->
                // Manejo de la respuesta exitosa
                val users = ArrayList<User>() //Lista para almacenar los usuarios
                for (i in 0 until response.length()){
                    val userJson = response.getJSONObject(i)
                    val name = userJson.getString("name") // Obtiene el nombre del usuario
                    val email = userJson.getString("email") // Obtiene el email del usuario
                    users.add(User(name, email)) // Agrega el usuario a la lista
                } // Asignacion del adaptador con la lista de usuarios
                    userAdapter = UserAdapter(users)
                    recyclerView.adapter = userAdapter

            }, { error ->
                // Manejo de errores en caso de que la solicitud falle
                Log.e("Volley", "Error: ${error.message}") //Registro de errores en el log
                Toast.makeText(this, "Error al cargar los datos", Toast.LENGTH_SHORT).show()
            }

        )
        // Añade la solicitud a la cola de volley para ejecutarla
        Volley.newRequestQueue(this).add(request)

    }
}