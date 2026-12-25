# Prácticas de la unidad

Una aplicación que reúne siete prácticas, cada una en su pantalla: mensajes, inicio de sesión, tarea, menús, destinos turísticos, menú lateral y mapa.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Mostrar un diálogo, un aviso y registros | [P1MensajesActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P1MensajesActivity.kt#L23-L64), líneas 23 a 64 | Cumple |
| Pasar datos a otra pantalla | [P2OrigenActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P2OrigenActivity.kt#L22-L33), líneas 22 a 33 | Cumple |
| Elegir fecha, hora, prioridad y calificación | [P3TareaActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P3TareaActivity.kt#L46-L97), líneas 46 a 97 | Cumple parcialmente: la calificación no responde al inicio y no se guarda nada |
| Cuatro tipos de menú | [P4MenuActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L45-L183), líneas 45 a 183 | Cumple parcialmente: dos no llegan a verse |
| Lista de destinos con imagen | [P5DestinosRVActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P5DestinosRVActivity.kt#L20-L30), líneas 20 a 30 | Cumple |
| Menú lateral con tres secciones | [P6DrawerActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P6DrawerActivity.kt#L31-L67), líneas 31 a 67 | Cumple parcialmente: la barra y el contenido se enciman |
| Mapa con marcadores | [MapsActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/MapsActivity.kt#L47-L98), líneas 47 a 98 | Cumple, si se espera a que cargue |

## Cómo funciona

| Pantalla | Qué hace |
|---|---|
| `P1MensajesActivity` | Pide confirmación. Al aceptar, muestra un aviso y escribe mensajes de seis niveles en Logcat |
| `P2OrigenActivity` → `DestinoActivity` | Envía correo y contraseña a la segunda pantalla, que responde si son correctos |
| `P3TareaActivity` | Simula guardar una tarea: muestra el avance durante 3 segundos |
| `P4MenuActivity` | Menú de opciones, contextual, emergente y modo de acción. El botón flotante abre la tarea |
| `P5DestinosRVActivity` | Tres destinos con foto, nombre y descripción |
| `P6DrawerActivity` | Menú lateral que cambia entre Inicio, Perfil y Ajustes |
| `MapsActivity` | Marcadores en tres ciudades y un botón que alterna entre cuatro tipos de mapa |
| `MapsFBActivity` | Marcadores guardados en Firebase. Se terminó en la [aplicación con Firebase](../5.%20aplicacion-con-firebase/README.md) |

La lista de destinos usa tres piezas: el modelo `DestinoTuristico`, el `DestinoAdapter` que llena cada tarjeta y el `RecyclerView` que las muestra.

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio.
2. Crea el archivo `local.properties` a partir de [local.properties.example](proyecto/local.properties.example). La clave de mapas se obtiene en [Google Cloud](https://developers.google.com/maps/documentation/android-sdk/get-api-key). Para ver las demás pantallas basta con dejar el texto de ejemplo.
3. Elige un dispositivo con Android 5.0 o superior y presiona **Run**. Se abre el menú lateral.
4. Para ver otra práctica, mueve el `intent-filter` del [manifiesto](proyecto/app/src/main/AndroidManifest.xml#L56-L64) a su actividad.

En la práctica 2 entran `admin@gmail.com` y `1234`, que son datos de prueba escritos en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura del código, de los diseños y del tema. No se volvió a compilar ni a ejecutar.

### Lo que está bien

- Cada práctica está en su propia pantalla, y se puede estudiar sin leer las demás.
- Los comentarios explican para qué sirve cada parte, incluidos los niveles de `Log`.
- La fecha suma 1 al mes, porque Android los cuenta desde 0.
- La lista de destinos separa bien el modelo, el adaptador y la pantalla.

### Errores y cómo corregirlos

> **El menú contextual no se abre.** [P4MenuActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L18-L21), líneas 18 a 21.
>
> **Por qué está mal:** se registra la lista completa, pero quien recibe el toque es cada elemento, y ninguno responde a mantenerlo presionado. Además, la [línea 49](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L49) dice que `menuInfo` nunca es nulo. `RecyclerView` sí envía `null`, así que la aplicación se cerraría al abrir el menú.
>
> **Cómo mejorarlo:** registrar cada elemento dentro de `bind` y aceptar el valor nulo:
>
> ```kotlin
> activity.registerForContextMenu(itemView)
> ```
>
> ```kotlin
> override fun onCreateContextMenu(menu: ContextMenu, v: View, menuInfo: ContextMenu.ContextMenuInfo?) {
> ```

> **El menú de opciones no se ve.** [P4MenuActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L75-L79), líneas 75 a 79.
>
> **Por qué está mal:** ese menú aparece en la barra superior. El [tema](proyecto/app/src/main/res/values/themes.xml#L15-L16) la quita de toda la aplicación, porque el menú lateral usa la suya, y esta pantalla no agrega otra.
>
> **Cómo mejorarlo:** poner un `MaterialToolbar` en el diseño y conectarlo con `setSupportActionBar(findViewById(R.id.toolbar))`.

> **"Clic largo" que es un clic normal.** [P4MenuActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L153-L157), líneas 153 a 157.
>
> **Por qué está mal:** el comentario dice clic largo, pero usa `setOnClickListener`. Cualquier toque activa el modo de acción.
>
> **Cómo mejorarlo:** usar `setOnLongClickListener`, que sí espera el `true` del final. Como el menú contextual también usa el toque largo, conviene dejar solo uno de los dos en cada lista.

> **La calificación no responde hasta guardar.** [P3TareaActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P3TareaActivity.kt#L92-L96), líneas 92 a 96.
>
> **Por qué está mal:** el listener de las estrellas se crea dentro del botón **Guardar**. Antes de presionarlo, tocar las estrellas no muestra nada.
>
> **Cómo mejorarlo:** mover ese bloque fuera de `buttonSave.setOnClickListener`, junto a los demás.

> **La hora pierde el cero.** [P3TareaActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P3TareaActivity.kt#L75), línea 75.
>
> **Por qué está mal:** las 9:05 aparecen como `9:5`.
>
> **Cómo mejorarlo:** `String.format("%02d:%02d", hourOfDay, minute)`, como en el [trabajo de controles](../3.%20controles/README.md).

> **La barra ocupa toda la pantalla y el contenido queda encima.** [activity_p6_drawer.xml](proyecto/app/src/main/res/layout/activity_p6_drawer.xml#L10-L25), líneas 10 a 25.
>
> **Por qué está mal:** `DrawerLayout` da el tamaño completo a cada hijo que no es el menú, y aquí hay dos. `layout_below` no funciona porque es de `RelativeLayout`. El margen superior de [fragment_home.xml](proyecto/app/src/main/res/layout/fragment_home.xml#L7) solo disimula el problema.
>
> **Cómo mejorarlo:** dejar un solo hijo de contenido:
>
> ```xml
> <LinearLayout
>     android:layout_width="match_parent"
>     android:layout_height="match_parent"
>     android:orientation="vertical">
>     <!-- MaterialToolbar -->
>     <!-- FrameLayout con layout_height="0dp" y layout_weight="1" -->
> </LinearLayout>
> <!-- NavigationView -->
> ```

> **Al girar el teléfono siempre regresa a Inicio.** [P6DrawerActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P6DrawerActivity.kt#L44-L46), líneas 44 a 46.
>
> **Por qué está mal:** `onCreate` se ejecuta otra vez con el giro y vuelve a cargar el primer fragmento.
>
> **Cómo mejorarlo:** cargarlo solo la primera vez, con `if (savedInstanceState == null) { … }`.

> **El mapa se puede usar antes de estar listo.** [MapsActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/MapsActivity.kt#L32-L35), líneas 32 a 35.
>
> **Por qué está mal:** el mapa llega después, en `onMapReady`. Si se toca el botón antes, `map` no tiene valor y la aplicación se cierra.
>
> **Cómo mejorarlo:** crear el listener del botón al final de `onMapReady`.

> **La contraseña viaja entre pantallas.** [P2OrigenActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P2OrigenActivity.kt#L27-L29), líneas 27 a 29.
>
> **Por qué está mal:** se manda a la segunda pantalla solo para compararla ahí, y los datos correctos están escritos en el código. Quien descargue la aplicación puede leerlos.
>
> **Cómo mejorarlo:** validar en la primera pantalla y enviar solo el correo. En una aplicación real, la validación la hace un servidor.

> **Hay código que no se usa.**
>
> **Por qué está mal:** la lista del [inicio](proyecto/app/src/main/res/layout/fragment_home.xml#L85-L94) queda vacía porque nadie le asigna el adaptador [MyAdapter.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/adapters/MyAdapter.kt). [MapsFBActivity.kt](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/MapsFBActivity.kt) se cerraría al abrirla, porque este proyecto no tiene la configuración de Firebase.
>
> **Cómo mejorarlo:** asignar el adaptador en `onViewCreated` de `HomeFragment`, y quitar la pantalla que ya vive en el otro proyecto.

### Mejoras opcionales

- Crear una pantalla inicial con un botón por práctica, en lugar de editar el manifiesto cada vez.
- Corregir los avisos "View deleted" y "Share deleted" ([líneas 167 y 173](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L165-L176)), que no eliminan nada.
- Abrir los selectores en la fecha y la hora actuales.
- Usar `super.onOptionsItemSelected(item)` en la [línea 96](proyecto/app/src/main/java/mx/edu/utez/unidad2_alex/P4MenuActivity.kt#L96), que llama al método de otro menú.

### Configuración modificada

- La clave de Google Maps del manifiesto se cambió por `${MAPS_API_KEY}`, que se lee de `local.properties`.
- Las tres fotos de destinos se convirtieron de JPG a WebP, y se quitó la copia grande del ícono que solo usa la tienda.
- El marcador de Xochitepec usa las coordenadas generales del municipio.

## Conceptos para repasar

- [Navegar entre pantallas](../../Guia%20de%20estudio%20-%20Teoria.md#2-navegar-entre-pantallas)
- [Menús](../../Guia%20de%20estudio%20-%20Teoria.md#5-menús)
- [Listas con RecyclerView](../../Guia%20de%20estudio%20-%20Teoria.md#6-listas-con-recyclerview)
- [Fragmentos y menú lateral](../../Guia%20de%20estudio%20-%20Teoria.md#7-fragmentos-y-menú-lateral)

[Volver a los trabajos](../README.md)
