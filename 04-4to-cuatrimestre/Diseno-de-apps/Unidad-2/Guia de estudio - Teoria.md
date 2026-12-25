# Unidad 2 — Interacción, datos y servicios

Esta guía va de una pantalla a una aplicación completa: navegar, mostrar listas, pedir permisos, guardar datos en la nube y avisar con notificaciones.

## Tabla de Contenidos

1. [Mensajes para la persona y para ti](#1-mensajes-para-la-persona-y-para-ti)
2. [Navegar entre pantallas](#2-navegar-entre-pantallas)
3. [Ciclo de vida](#3-ciclo-de-vida)
4. [Controles de selección y avance](#4-controles-de-selección-y-avance)
5. [Menús](#5-menús)
6. [Listas con RecyclerView](#6-listas-con-recyclerview)
7. [Fragmentos y menú lateral](#7-fragmentos-y-menú-lateral)
8. [Permisos](#8-permisos)
9. [Ubicación y mapas](#9-ubicación-y-mapas)
10. [Firebase](#10-firebase)
11. [Cuentas con Authentication](#11-cuentas-con-authentication)
12. [Datos con Realtime Database](#12-datos-con-realtime-database)
13. [Notificaciones y mensajes](#13-notificaciones-y-mensajes)
14. [Consumir una API](#14-consumir-una-api)
15. [Imágenes desde internet](#15-imágenes-desde-internet)
16. [Organizar el código](#16-organizar-el-código)
17. [Claves y datos sensibles](#17-claves-y-datos-sensibles)
18. [Publicar la aplicación](#18-publicar-la-aplicación)
19. [Preguntas de repaso](#19-preguntas-de-repaso)
20. [Para profundizar](#20-para-profundizar)

---

## 1. Mensajes para la persona y para ti

| Herramienta | Quién lo ve | Cuándo usarla |
|---|---|---|
| `Toast` | La persona, unos segundos | Confirmar algo sin importancia |
| `Snackbar` | La persona, con un botón | Confirmar y permitir deshacer |
| `AlertDialog` | La persona, hasta que responde | Decisiones: borrar, salir |
| `Log` | Tú, en la ventana Logcat | Saber qué pasa por dentro |

```kotlin
AlertDialog.Builder(this)
    .setTitle("Eliminar tarea")
    .setMessage("Esta acción no se puede deshacer.")
    .setPositiveButton("Eliminar") { _, _ -> eliminar() }
    .setNegativeButton("Cancelar", null)
    .show()
```

Los niveles de `Log`, de menor a mayor importancia:

| Método | Nivel | Uso |
|---|---|---|
| `Log.v` | Verbose | Detalle extremo |
| `Log.d` | Debug | Pruebas durante el desarrollo |
| `Log.i` | Info | Algo normal que vale la pena anotar |
| `Log.w` | Warning | Algo raro que no detiene la aplicación |
| `Log.e` | Error | Una falla |
| `Log.wtf` | Assert | Algo que nunca debería pasar |

Nunca escribas contraseñas ni datos personales en `Log`.

## 2. Navegar entre pantallas

Un **Intent** es un mensaje que pide abrir algo.

```kotlin
// Pantalla de origen
val intent = Intent(this, DetalleActivity::class.java)
intent.putExtra("nombre", "Latte")
intent.putExtra("precio", 50.0)
startActivity(intent)
```

```kotlin
// Pantalla de destino
val nombre = intent.getStringExtra("nombre") ?: "Sin nombre"
val precio = intent.getDoubleExtra("precio", 0.0)
```

| Tipo | Qué indica | Ejemplo |
|---|---|---|
| Explícito | La pantalla exacta | `Intent(this, DetalleActivity::class.java)` |
| Implícito | La acción, y Android elige quién la hace | `Intent(Intent.ACTION_VIEW, Uri.parse("https://…"))` |

- El nombre del dato debe ser idéntico en las dos pantallas. Conviene guardarlo en una constante.
- `finish()` cierra la pantalla actual y regresa a la anterior.
- Las pantallas nuevas se apilan. Después de iniciar sesión se usa `finish()`, para que **Atrás** no regrese al acceso.
- No envíes contraseñas. Valida antes y manda solo lo que la otra pantalla necesita.

## 3. Ciclo de vida

```mermaid
stateDiagram-v2
    [*] --> onCreate
    onCreate --> onStart
    onStart --> onResume
    onResume --> onPause: otra ventana encima
    onPause --> onResume
    onPause --> onStop: ya no se ve
    onStop --> onStart: regresa
    onStop --> onDestroy
    onDestroy --> [*]
```

| Método | Qué hacer ahí |
|---|---|
| `onCreate` | Preparar la pantalla |
| `onStart` y `onStop` | Empezar y dejar de escuchar datos |
| `onDestroy` | Soltar lo que quede abierto |

**Girar el teléfono destruye y crea la actividad.** Se pierden las variables. Tres formas de resolverlo:

| Qué conservar | Cómo |
|---|---|
| Un dato pequeño | `onSaveInstanceState` |
| Los datos de la pantalla | `ViewModel` |
| Algo permanente | Base de datos o preferencias |

`savedInstanceState` es `null` solo la primera vez. Sirve para no repetir la carga inicial.

## 4. Controles de selección y avance

**Fecha y hora** se eligen en un diálogo:

```kotlin
val hoy = Calendar.getInstance()
DatePickerDialog(this, { _, anio, mes, dia ->
    texto.text = "%02d/%02d/%d".format(dia, mes + 1, anio)   // los meses van de 0 a 11
}, hoy.get(Calendar.YEAR), hoy.get(Calendar.MONTH), hoy.get(Calendar.DAY_OF_MONTH)).show()

TimePickerDialog(this, { _, hora, minuto ->
    texto.text = "%02d:%02d".format(hora, minuto)            // 09:05, no 9:5
}, hoy.get(Calendar.HOUR_OF_DAY), hoy.get(Calendar.MINUTE), true).show()
```

| Control | Para qué | Atributos clave |
|---|---|---|
| `ProgressBar` | Mostrar avance o espera | `max`, `progress`, `indeterminate` |
| `SeekBar` | Elegir un valor deslizando | `max`, `min` (desde Android 8), `progress` |
| `RatingBar` | Calificar | `numStars`, `stepSize`, `isIndicator` |

**`SeekBar` con un mínimo distinto de 0** en versiones viejas: se resta al escribir y se suma al leer.

```kotlin
seekBar.max = maximo - minimo
seekBar.progress = valorInicial - minimo
// al leer:
val valor = seekBar.progress + minimo
```

**El trabajo pesado no va en el hilo principal.** Ese hilo dibuja la pantalla. Si se ocupa, la aplicación se congela. Una corrutina espera sin bloquear, y `lifecycleScope` la cancela al cerrar la pantalla:

```kotlin
lifecycleScope.launch {
    progressBar.visibility = View.VISIBLE
    delay(3000)
    progressBar.visibility = View.INVISIBLE
}
```

## 5. Menús

| Menú | Cómo se abre | Para qué |
|---|---|---|
| De opciones | Íconos y tres puntos de la barra superior | Acciones de toda la pantalla |
| Contextual | Mantener presionado un elemento | Acciones de ese elemento |
| Emergente (`PopupMenu`) | Tocar un botón | Pocas acciones junto al botón |
| Modo de acción (`ActionMode`) | Seleccionar elementos | Acciones sobre varios a la vez |

Los cuatro se describen en `res/menu/`:

```xml
<menu xmlns:android="http://schemas.android.com/apk/res/android"
      xmlns:app="http://schemas.android.com/apk/res-auto">
    <item android:id="@+id/buscar" android:title="Buscar"
          android:icon="@drawable/ic_buscar" app:showAsAction="ifRoom" />
    <item android:id="@+id/ajustes" android:title="Ajustes" app:showAsAction="never" />
</menu>
```

```kotlin
// Menú de opciones
override fun onCreateOptionsMenu(menu: Menu): Boolean {
    menuInflater.inflate(R.menu.principal, menu)
    return true
}

override fun onOptionsItemSelected(item: MenuItem): Boolean = when (item.itemId) {
    R.id.buscar -> { buscar(); true }
    else -> super.onOptionsItemSelected(item)
}
```

Cuidados:

- **El menú de opciones necesita una barra.** Si el tema es `NoActionBar`, agrega un `MaterialToolbar` y llama a `setSupportActionBar`.
- **`setOnClickListener` es un toque.** Para mantener presionado se usa `setOnLongClickListener`, que devuelve `true` cuando ya atendió el evento.
- **En `RecyclerView`, el menú contextual se registra en cada elemento**, no en la lista.

## 6. Listas con RecyclerView

`RecyclerView` crea solo los elementos que caben en pantalla y los reutiliza al desplazarse.

```mermaid
flowchart LR
    D["Lista de datos"] --> A["Adapter: une dato y diseño"]
    X["item.xml: diseño de un elemento"] --> A
    A --> R["RecyclerView"]
    L["LayoutManager: columna o cuadrícula"] --> R
```

```kotlin
data class Destino(val nombre: String, val descripcion: String, val imagen: Int)

class DestinoAdapter(
    private val destinos: List<Destino>,
    private val alTocar: (Destino) -> Unit
) : RecyclerView.Adapter<DestinoAdapter.Holder>() {

    class Holder(vista: View) : RecyclerView.ViewHolder(vista) {
        val nombre: TextView = vista.findViewById(R.id.nombre)
        val imagen: ImageView = vista.findViewById(R.id.imagen)
    }

    // 1. Crea un elemento vacío
    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int) = Holder(
        LayoutInflater.from(parent.context).inflate(R.layout.item_destino, parent, false)
    )

    // 2. Lo llena con los datos de una posición
    override fun onBindViewHolder(holder: Holder, position: Int) {
        val destino = destinos[position]
        holder.nombre.text = destino.nombre
        holder.imagen.setImageResource(destino.imagen)
        holder.itemView.setOnClickListener { alTocar(destino) }
    }

    // 3. Dice cuántos hay
    override fun getItemCount() = destinos.size
}
```

```kotlin
recyclerView.layoutManager = LinearLayoutManager(this)
recyclerView.adapter = DestinoAdapter(lista) { destino -> abrirDetalle(destino) }
```

- Sin `layoutManager` o sin `adapter`, la lista se ve vacía.
- Al cambiar los datos hay que avisar: `notifyDataSetChanged()` una vez, al final. `ListAdapter` con `DiffUtil` actualiza solo lo que cambió.

## 7. Fragmentos y menú lateral

Un **fragmento** es una parte de pantalla con su propio diseño. Varios comparten la misma actividad:

```kotlin
class PerfilFragment : Fragment(R.layout.fragment_perfil)
```

```kotlin
supportFragmentManager.beginTransaction()
    .replace(R.id.contenedor, PerfilFragment())
    .addToBackStack(null)      // Atrás regresa al anterior
    .commit()
```

El **menú lateral** usa `DrawerLayout`, que acepta un contenido y un menú:

```xml
<androidx.drawerlayout.widget.DrawerLayout … >

    <!-- 1. Un solo contenido, con todo dentro -->
    <LinearLayout android:orientation="vertical" … >
        <com.google.android.material.appbar.MaterialToolbar … />
        <FrameLayout
            android:id="@+id/contenedor"
            android:layout_width="match_parent"
            android:layout_height="0dp"
            android:layout_weight="1" />
    </LinearLayout>

    <!-- 2. El menú, al lado -->
    <com.google.android.material.navigation.NavigationView
        android:layout_gravity="start"
        app:menu="@menu/lateral" … />

</androidx.drawerlayout.widget.DrawerLayout>
```

Si la barra y el contenedor son hijos directos, los dos ocupan la pantalla completa y se enciman.

## 8. Permisos

| Tipo | Cómo se obtiene | Ejemplos |
|---|---|---|
| Normal | Basta con declararlo en el manifiesto | Internet, vibración |
| En ejecución | Se declara y además se pregunta | Ubicación, cámara, notificaciones |

```xml
<uses-permission android:name="android.permission.INTERNET" />
<uses-permission android:name="android.permission.ACCESS_FINE_LOCATION" />
<uses-permission android:name="android.permission.ACCESS_COARSE_LOCATION" />
```

```mermaid
flowchart TD
    A["La persona usa la función"] --> B{"¿Ya hay permiso?"}
    B -- Sí --> C["Hacer la acción"]
    B -- No --> D["Pedirlo"]
    D --> E{"¿Aceptó?"}
    E -- Sí --> C
    E -- No --> F["Explicar y seguir sin esa función"]
```

```kotlin
// Se declara como propiedad, no dentro de un botón
private val pedirUbicacion = registerForActivityResult(
    ActivityResultContracts.RequestMultiplePermissions()
) { permisos ->
    if (permisos.values.any { it }) obtenerUbicacion()   // precisa o aproximada
    else avisarSinPermiso()
}

pedirUbicacion.launch(arrayOf(
    Manifest.permission.ACCESS_FINE_LOCATION,
    Manifest.permission.ACCESS_COARSE_LOCATION
))
```

| Desde | Cambio |
|---|---|
| Android 6 | Los permisos delicados se piden al usar la aplicación |
| Android 12 | La persona puede dar solo la ubicación aproximada, y se piden las dos juntas |
| Android 13 | Las notificaciones también necesitan permiso |

Sin el permiso de internet, una petición falla aunque el código sea correcto. Algunas bibliotecas, como las de Firebase, lo agregan por su cuenta.

## 9. Ubicación y mapas

**Coordenadas.** La latitud va de −90 a 90, de sur a norte. La longitud va de −180 a 180, de oeste a este. En México, la latitud es positiva y la longitud negativa: 19.43, −99.13.

```kotlin
val cliente = LocationServices.getFusedLocationProviderClient(this)
cliente.lastLocation.addOnSuccessListener { ubicacion ->
    if (ubicacion != null) {
        texto.text = "${ubicacion.latitude}, ${ubicacion.longitude}"
    }
}
```

`lastLocation` puede ser `null` si el teléfono acaba de encender o la ubicación está apagada.

**Mapas.** Se necesita una clave de Google Maps en el manifiesto. El mapa tarda en cargar, y por eso llega en un método aparte:

```kotlin
class MapaActivity : AppCompatActivity(), OnMapReadyCallback {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_mapa)
        val fragmento = supportFragmentManager.findFragmentById(R.id.map) as SupportMapFragment
        fragmento.getMapAsync(this)
    }

    override fun onMapReady(mapa: GoogleMap) {
        val centro = LatLng(19.432608, -99.133209)
        mapa.addMarker(MarkerOptions().position(centro).title("Ciudad de México"))
        mapa.moveCamera(CameraUpdateFactory.newLatLngZoom(centro, 15f))
        // aquí van los botones y los datos que usan el mapa
    }
}
```

**Regla:** nada que use el mapa debe ejecutarse antes de `onMapReady`.

## 10. Firebase

Es una plataforma de Google con servicios listos para usar:

| Servicio | Para qué |
|---|---|
| Authentication | Cuentas y sesiones |
| Realtime Database y Firestore | Bases de datos que se sincronizan |
| Cloud Storage | Archivos |
| Cloud Messaging | Notificaciones enviadas desde internet |
| Crashlytics | Reportes de fallas |
| Hosting | Publicar páginas web |

**Conectar un proyecto:**

1. Crea el proyecto en la [consola](https://console.firebase.google.com/).
2. Agrega una aplicación de Android con el mismo `applicationId`.
3. Descarga `google-services.json` y cópialo en la carpeta `app/`.
4. Agrega el complemento y las bibliotecas:

```kotlin
// app/build.gradle.kts
plugins {
    id("com.google.gms.google-services")
}

dependencies {
    implementation(platform("com.google.firebase:firebase-bom:33.5.1"))
    implementation("com.google.firebase:firebase-auth")
    implementation("com.google.firebase:firebase-database")
}
```

El **BoM** fija versiones que funcionan juntas, y por eso las bibliotecas no llevan número.

La **clave de una cuenta de servicio** es otra cosa: es para servidores y da acceso total. Nunca va dentro de una aplicación.

## 11. Cuentas con Authentication

```kotlin
val auth = FirebaseAuth.getInstance()

// Registrar
auth.createUserWithEmailAndPassword(correo, clave)
    .addOnCompleteListener { tarea ->
        if (tarea.isSuccessful) irAlInicio() else mostrarError(tarea.exception)
    }

// Entrar
auth.signInWithEmailAndPassword(correo, clave)

// ¿Hay sesión?
if (auth.currentUser == null) irAlAcceso()

// Salir
auth.signOut()
```

- La sesión sigue abierta al cerrar la aplicación. Por eso se revisa `currentUser` al iniciar.
- Firebase entrega un token que dura una hora y otro para renovarlo. La biblioteca lo hace sola.
- La contraseña necesita 6 caracteres como mínimo.
- En los errores, no digas si falló el correo o la contraseña: esa pista ayuda a quien intenta entrar a la fuerza.

## 12. Datos con Realtime Database

Los datos forman un árbol JSON:

```json
{
  "tasks": {
    "-Nxy1": { "title": "Estudiar", "description": "Unidad 2" },
    "-Nxy2": { "title": "Comprar", "description": "Café" }
  }
}
```

```kotlin
data class Tarea(val title: String = "", val description: String = "")

val tareas = FirebaseDatabase.getInstance().reference.child("tasks")

// Crear, con una clave única
tareas.push().setValue(Tarea("Estudiar", "Unidad 2"))

// Actualizar un campo
tareas.child(id).child("title").setValue("Repasar")

// Borrar
tareas.child(id).removeValue()

// Escuchar cambios
val oyente = object : ValueEventListener {
    override fun onDataChange(snapshot: DataSnapshot) {
        lista.clear()
        for (hijo in snapshot.children) {
            hijo.getValue(Tarea::class.java)?.let { lista.add(it) }
        }
        adaptador.notifyDataSetChanged()      // una vez, fuera del ciclo
    }
    override fun onCancelled(error: DatabaseError) { avisar(error.message) }
}
tareas.addValueEventListener(oyente)
```

- Los valores iniciales de `Tarea` son necesarios: Firebase crea el objeto vacío y luego lo llena.
- `onDataChange` se ejecuta al conectar y con cada cambio. Trae **todos** los datos de esa rama.
- Usa `getValue(Tipo::class.java)` en lugar de `value as Tipo`. Si el dato falta o tiene otro tipo, `as` cierra la aplicación.
- Quita el oyente con `removeEventListener(oyente)` al salir.

### Reglas de seguridad

Las reglas viven en el servidor y deciden quién puede leer y escribir. Son la protección real, porque la aplicación se puede modificar.

```json
{
  "rules": {
    "tasks": {
      ".read": "auth != null",
      ".write": "auth != null",
      "$id": {
        ".validate": "newData.hasChildren(['title', 'description'])"
      }
    }
  }
}
```

| Regla | Qué controla |
|---|---|
| `.read` | Quién puede leer |
| `.write` | Quién puede escribir |
| `.validate` | Qué forma deben tener los datos |
| `.indexOn` | Qué campos se indexan para buscar más rápido |

El **modo de prueba** deja leer y escribir a cualquiera durante 30 días. Cámbialo antes de compartir la aplicación.

### Cuál base elegir

| Pregunta | Realtime Database | Firestore |
|---|---|---|
| ¿Cómo guarda? | Un árbol | Colecciones de documentos |
| ¿Consultas con varios filtros? | No | Sí |
| ¿Cómo cobra? | Por datos guardados y descargados | Por operación |
| ¿Cuándo conviene? | Datos sencillos que cambian mucho | Casi todo lo demás |

## 13. Notificaciones y mensajes

Mostrar una notificación tiene tres partes:

```kotlin
// 1. El canal, obligatorio desde Android 8
if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.O) {
    val canal = NotificationChannel("avisos", "Avisos", NotificationManager.IMPORTANCE_HIGH)
    getSystemService(NotificationManager::class.java).createNotificationChannel(canal)
}

// 2. Qué se abre al tocarla
val abrir = PendingIntent.getActivity(
    this, 0, Intent(this, MainActivity::class.java),
    PendingIntent.FLAG_UPDATE_CURRENT or PendingIntent.FLAG_IMMUTABLE
)

// 3. El contenido
val aviso = NotificationCompat.Builder(this, "avisos")
    .setSmallIcon(R.drawable.ic_aviso)
    .setContentTitle("Tarea pendiente")
    .setContentText("Vence hoy")
    .setContentIntent(abrir)
    .setAutoCancel(true)
    .build()

if (NotificationManagerCompat.from(this).areNotificationsEnabled()) {
    NotificationManagerCompat.from(this).notify(1, aviso)
}
```

- El número de `notify` identifica el aviso. Si se repite, reemplaza al anterior.
- `BigTextStyle` muestra texto largo y `BigPictureStyle` una imagen.
- Desde Android 13 se necesita permiso. Sin él, `notify` no muestra nada y no da error.

**Mensajes desde internet.** Firebase Cloud Messaging los entrega a un servicio, que debe declarar el evento que atiende:

```xml
<service android:name=".MiServicio" android:exported="false">
    <intent-filter>
        <action android:name="com.google.firebase.MESSAGING_EVENT" />
    </intent-filter>
</service>
```

| Situación | Quién muestra el mensaje |
|---|---|
| La aplicación está cerrada o en segundo plano | El sistema, si el mensaje trae una notificación |
| La aplicación está abierta | Tu código, en `onMessageReceived` |

## 14. Consumir una API

Una petición tarda, así que la respuesta llega después, en una función. Con **Volley**:

```kotlin
val peticion = JsonArrayRequest(
    Request.Method.GET, "https://jsonplaceholder.typicode.com/users", null,
    { respuesta ->
        val nombres = (0 until respuesta.length()).map { respuesta.getJSONObject(it).getString("name") }
        mostrar(nombres)
    },
    { error -> avisar("No se pudieron cargar los datos") }
)
Volley.newRequestQueue(this).add(peticion)
```

| Biblioteca | Característica |
|---|---|
| Volley | Sencilla, con cola de peticiones |
| Retrofit | Convierte el JSON en objetos y funciona con corrutinas. Es la más usada |

Toda petición necesita el permiso de internet, un aviso si falla y una señal de espera. Desde Android 9 solo se permiten direcciones `https`, salvo que se configure lo contrario.

## 15. Imágenes desde internet

Bibliotecas como **Glide** o **Coil** descargan, ajustan el tamaño y guardan una copia:

```kotlin
Glide.with(this)
    .load(producto.imageUrl)
    .placeholder(R.drawable.cargando)
    .error(R.drawable.sin_imagen)
    .into(imagen)
```

Si solo aparece la imagen provisional, revisa en este orden: el permiso de internet, que la dirección abra en un navegador y que use `https`.

## 16. Organizar el código

| Parte | MVC | MVVM |
|---|---|---|
| Datos | Modelo | Modelo |
| Pantalla | Vista | Vista, que observa los datos |
| Quien decide | Controlador | `ViewModel` |
| Al girar el teléfono | Se pierde lo que tenga la actividad | El `ViewModel` se conserva |

```mermaid
flowchart LR
    V["Vista: muestra y recibe toques"] -->|"pide"| VM["ViewModel: decide y guarda el estado"]
    VM -->|"avisa cambios"| V
    VM --> R["Repositorio: obtiene los datos"]
    R --> L[(Base local)]
    R --> N[(Servicio en la nube)]
```

```kotlin
class CarritoViewModel : ViewModel() {
    private val _articulos = MutableLiveData<List<Articulo>>(emptyList())
    val articulos: LiveData<List<Articulo>> = _articulos

    fun agregar(articulo: Articulo) {
        _articulos.value = _articulos.value.orEmpty() + articulo
    }
}
```

La señal de que está bien separado: puedes cambiar de dónde vienen los datos sin tocar la pantalla. Si la lista de productos está escrita dentro de la actividad, todavía no lo está.

## 17. Claves y datos sensibles

| Dato | Dónde va | ¿Se sube al repositorio? |
|---|---|---|
| Clave de Google Maps | `local.properties` | No |
| `google-services.json` | `app/` | Mejor no: en su lugar, un ejemplo |
| Clave de cuenta de servicio | Solo en un servidor | Nunca |
| Contraseña de la firma | `keystore.properties` | Nunca |

Para leer la clave en el manifiesto se usa el complemento *Secrets Gradle Plugin*:

```properties
# local.properties
MAPS_API_KEY=tu_clave
```

```xml
<meta-data
    android:name="com.google.android.geo.API_KEY"
    android:value="${MAPS_API_KEY}" />
```

Las claves de Maps y Firebase terminan dentro de la aplicación, y alguien puede extraerlas. Lo que las protege es **restringirlas** en la consola de Google al paquete y a la firma de tu aplicación, junto con las reglas de la base de datos.

Si una clave ya se publicó, borrarla del archivo no basta. Hay que eliminarla en la consola y crear otra.

## 18. Publicar la aplicación

1. Sube `versionCode` y `versionName`.
2. Quita datos de prueba y revisa las reglas de Firebase.
3. En **Build → Generate Signed App Bundle**, crea la firma. Guárdala bien, porque identifica tus actualizaciones.
4. Prueba la versión final en un teléfono.
5. Sube el archivo `.aab` a Google Play Console, con descripción, capturas y política de privacidad.

| Archivo | Para qué |
|---|---|
| `.apk` | Instalar directo en un teléfono |
| `.aab` | Subir a la tienda, que genera un APK para cada modelo |

## 19. Preguntas de repaso

<details>
<summary>1. ¿Por qué la aplicación pierde sus datos al girar el teléfono?</summary>

Porque Android destruye la actividad y la crea de nuevo. Se conservan con un `ViewModel` o con `onSaveInstanceState`.
</details>

<details>
<summary>2. Un RecyclerView se ve vacío, aunque la lista tiene datos. ¿Qué revisas?</summary>

Que tenga `layoutManager` y `adapter`, que `getItemCount()` devuelva el tamaño real y que se avise al adaptador cuando cambian los datos.
</details>

<details>
<summary>3. ¿Qué pasa si se usa el mapa antes de onMapReady?</summary>

La variable `lateinit` todavía no tiene valor y la aplicación se cierra.
</details>

<details>
<summary>4. ¿Por qué ocultar un botón no protege los datos de Firebase?</summary>

Porque la aplicación se puede modificar y la base se puede consultar por otros medios. La protección real son las reglas, que se revisan en el servidor.
</details>

<details>
<summary>5. La persona eligió "ubicación aproximada". ¿Qué permiso tiene la aplicación?</summary>

`ACCESS_COARSE_LOCATION`. El de ubicación precisa aparece como negado, y la aplicación debe funcionar con el que sí recibió.
</details>

<details>
<summary>6. ¿Qué diferencia hay entre setValue() y push()?</summary>

`setValue()` escribe en una ruta y reemplaza lo que había. `push()` crea una clave única, para agregar sin reemplazar.
</details>

<details>
<summary>7. La notificación no aparece y no hay error. ¿Qué puede ser?</summary>

Falta el permiso de Android 13, o el canal no existe, está desactivado o su nombre no coincide con el del aviso.
</details>

<details>
<summary>8. ¿Cuándo se usa un AlertDialog en lugar de un Toast?</summary>

Cuando se necesita una respuesta. El `Toast` desaparece solo y no permite decidir.
</details>

## 20. Para profundizar

- [Ciclo de vida de una actividad](https://developer.android.com/guide/components/activities/activity-lifecycle)
- [Listas con RecyclerView](https://developer.android.com/develop/ui/views/layout/recyclerview)
- [Permisos en ejecución](https://developer.android.com/training/permissions/requesting)
- [Notificaciones](https://developer.android.com/develop/ui/views/notifications/build-notification)
- [Guía de arquitectura](https://developer.android.com/topic/architecture)
- [Realtime Database en Android](https://firebase.google.com/docs/database/android/start)
- [Reglas de seguridad de Firebase](https://firebase.google.com/docs/rules)
- [Secrets Gradle Plugin](https://developers.google.com/maps/documentation/android-sdk/secrets-gradle-plugin)

Tema anterior: [Fundamentos de Android y diseño de interfaces](../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
