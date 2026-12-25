package mx.edu.utez.unidad2_alex

import android.content.Intent //Importa la clase Intent parar iniciar nuevas actividades
import android.os.Bundle // Importa Bundle para manejar los datos de la actividad
import android.view.* // Importa las clases necesarias para las vistas
import android.widget.* // Importa las clases necesarias para los widgets
import androidx.appcompat.app.AppCompatActivity // Importa la clase base para las actividades con compatibilidad
import androidx.appcompat.view.menu.MenuView.ItemView
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView //Importa la clase RecyclerView para mostrar listas
import com.google.android.material.floatingactionbutton.FloatingActionButton // Importa el boton flotante de Material Design

class P4MenuActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_p4_menu)

        // Inicializa el RecyclerView
        val recyclerView = findViewById<RecyclerView>(R.id.recyclerView)
        // Registra el RecyclerView para el menu contextual
        registerForContextMenu(recyclerView)
        // Crea una lista de elementos
        val itemList = listOf(
            MyItem(name = "Item 1"),
            MyItem(name = "Item 2"),
            MyItem(name = "Item 3")
        )
        // Crea un adaptador para el RecyclerView con la lista de elementos
        val adapter = MyAdapter(itemList, this)
        // Establece el diseño lineal para RecyclerView
        recyclerView.layoutManager = LinearLayoutManager(this)
        // Asigna el adaptador al RecyclerView
        recyclerView.adapter = adapter
        // Inicializa el boton flotante (FAB)
        val fab = findViewById<FloatingActionButton>(R.id.fab)
        // Configura un listener para el clic del FAB
        fab.setOnClickListener{
            Toast.makeText(this, "FAB clicked", Toast.LENGTH_SHORT).show()
            // Inicia la actividad P3TareaActivity al hacer clic
            val intent = Intent(this, P3TareaActivity::class.java)
            startActivity(intent)
        }
    }

    // Metodo para crear el menu contextual al hacer clic derecho
    override fun onCreateContextMenu(
        menu: ContextMenu?,
        v: View?,
        menuInfo: ContextMenu.ContextMenuInfo
    ) {
        super.onCreateContextMenu(menu, v, menuInfo)
        // Infla el menu contextual desde los recursos
        menuInflater.inflate(R.menu.menu_contextual, menu)
    }

    // Maneja la seleccion de los elementos del menu contextual
    override fun onContextItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_edit -> {
                Toast.makeText(this, "Edit selected", Toast.LENGTH_SHORT)
                    .show() // Mensaje para edicion
                true
            }

            R.id.action_delete -> {
                Toast.makeText(this, "Delete selected", Toast.LENGTH_SHORT)
                    .show() // Mensaje para eliminacion
                true
            }

            else -> super.onContextItemSelected(item) // Maneja otras selecciones
        }
    }

    // Crea el menu de opciones en la parte superior
    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_main, menu) // Infla el menu principal
        return true
    }

    // Maneja la seleccion de los elementos del menu de opciones
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.action_search -> {
                Toast.makeText(this, "Search selected", Toast.LENGTH_SHORT)
                    .show() // Mensaje para busqueda
                true
            }

            R.id.action_settings -> {
                Toast.makeText(this, "Settings selected", Toast.LENGTH_SHORT)
                    .show() // Mensaje para configuracion
                true
            }

            else -> super.onContextItemSelected(item) // Maneja otras selecciones
        }
    }

    // Callback para el modo de accion
    val actionModeCallBack = object : ActionMode.Callback {
        override fun onCreateActionMode(mode: ActionMode, menu: Menu): Boolean {
            mode.menuInflater.inflate(
                R.menu.menu_contextual_action_mode,
                menu
            ) // Infla el menu para el modo de accion
            return true
        }

        override fun onPrepareActionMode(mode: ActionMode, menu: Menu): Boolean = false
        // Preparar el modo de accion (no hace nada en este caso)

        override fun onActionItemClicked(mode: ActionMode, item: MenuItem): Boolean {
            return when (item.itemId) {
                R.id.action_delete -> {
                    Toast.makeText(this@P4MenuActivity, "Items deleted", Toast.LENGTH_SHORT)
                        .show() // Mensaje para la eliminacion
                    mode.finish()
                    true
                }

                else -> false // Maneja otras selecciones
            }
        }

        override fun onDestroyActionMode(mode: ActionMode) {
            // Limpia la seleccion (opcionañl)
        }
    }

    // Clase de datos para representar un elemento
    data class MyItem(
        val name: String // Propiedad para el nombre del elemento
    )

    // Adaptador para el RecyclerView
    class MyAdapter(private val itemList: List<MyItem>, private val activity: P4MenuActivity) :
        RecyclerView.Adapter<MyAdapter.MyViewHolder>() {
        // ViewHolder para representar cada elemento en el ReyclerView
        inner class MyViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
            private val textView: TextView =
                itemView.findViewById(R.id.text_item) // Referencia al TextView
            private val optionButton: ImageButton =
                itemView.findViewById(R.id.options_button) // Referencia al boton

            // Metodo de enlazar un elemento con el ViewHolder
            fun bind(item: MyItem) {
                textView.text = item.name // Asigna el nombre al TextView
                // Configura el boton de opciones para mostrar el PopupMenu
                optionButton.setOnClickListener { view ->
                    showPopupMenu(view) // Muestra el menu emergente
                }
                // Configura el clic largo para iniciar el ActionMode
                itemView.setOnClickListener {
                    activity.startActionMode(activity.actionModeCallBack) // Inicia el modo de accion
                    true
                }
            }

            // Metodo para mostrar el menu emergente
            private fun showPopupMenu(view: View) {
                val popup = PopupMenu(view.context, view) // Crea el PopupMenu
                popup.inflate(R.menu.menu_popup) //Infla el menu del popup
                popup.setOnMenuItemClickListener { item ->
                    when (item.itemId) {
                        R.id.action_view -> {
                            Toast.makeText(view.context, "View deleted", Toast.LENGTH_SHORT)
                                .show() // Mensaje para la vista
                            true
                        }

                        R.id.action_share -> {
                            Toast.makeText(view.context, "Share deleted", Toast.LENGTH_SHORT)
                                .show() // Mensaje para la compartir
                            true
                        }

                        else -> false // Maneja otras selecciones
                    }
                }
                popup.show() // Muestra el menu emergente
            }
        }

        // Crea el ViewHolder
        override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): MyViewHolder {
            val view =
                LayoutInflater.from(parent.context)
                    .inflate(R.layout.item_list, parent, false) // Infla el diseño del elemento
            return MyViewHolder(view)
        }

        // Enlaza el ViewHolder con los datos
        override fun onBindViewHolder(holder: MyViewHolder, position: Int) {
            val item = itemList[position] // Obtiene el elemento de la lista
            holder.bind(item) // Llama al metodo bind del ViewHolder
        }

        // Devuelve el numero de elementos en la lista
        override fun getItemCount(): Int = itemList.size

    }

}