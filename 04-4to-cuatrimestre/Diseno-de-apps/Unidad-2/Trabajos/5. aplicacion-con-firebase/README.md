# Aplicación con Firebase

Una aplicación que reúne siete pantallas conectadas a servicios: cuentas, tareas en la nube, ubicación, mapas, una API y notificaciones.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Registrar cuentas, entrar y salir | [LoginActivity.kt](proyecto/app/src/main/java/utez/edu/mx/LoginActivity.kt#L30-L117), líneas 30 a 117 | Cumple parcialmente: la aplicación no empieza por aquí |
| Guardar y mostrar tareas en tiempo real | [P8RealtimeDatabaseActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P8RealtimeDatabaseActivity.kt#L53-L115), líneas 53 a 115 | Cumple parcialmente: acepta tareas vacías |
| Pedir permiso y mostrar la ubicación | [P9PermisosActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P9PermisosActivity.kt#L47-L104), líneas 47 a 104 | No cumple: la longitud es incorrecta |
| Mostrar usuarios de una API | [P10VolleyActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P10VolleyActivity.kt#L35-L67), líneas 35 a 67 | Cumple |
| Guardar marcadores del mapa | [MapsFBActivity.kt](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L74-L146), líneas 74 a 146 | Cumple parcialmente: los repite |
| Mostrar notificaciones | [P13NotificacionesActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P13NotificacionesActivity.kt#L108-L201), líneas 108 a 201 | Cumple |
| Recibir mensajes de Firebase | [MyFirebaseMessagingService.kt](proyecto/app/src/main/java/utez/edu/mx/MyFirebaseMessagingService.kt#L20-L38), líneas 20 a 38 | No cumple: el servicio no está conectado |

## Cómo funciona

```mermaid
flowchart LR
    L[LoginActivity] -->|entrar| A[Authentication]
    L --> T[Tareas]
    T <-->|rama tasks| D[(Realtime Database)]
    M[Mapa] <-->|rama markers| D
    V[Usuarios] -->|GET| J[API de prueba]
    P[Ubicación] --> G[Servicios de ubicación]
    N[Notificaciones] --> S[Sistema Android]
```

| Pantalla | Qué hace |
|---|---|
| `LoginActivity` | Registro, inicio y cierre de sesión con correo y contraseña |
| `P8RealtimeDatabaseActivity` | Agrega tareas y actualiza la lista cuando cambian en la nube |
| `P9PermisosActivity` | Pide permiso y muestra las coordenadas |
| `P10VolleyActivity` | Descarga nombres y correos ficticios de una API de prueba |
| `MapsActivity` | Mapa con tres ciudades y cuatro tipos de vista |
| `MapsFBActivity` | Guarda un marcador donde se toca el mapa |
| `P13NotificacionesActivity` | Notificación sencilla, con imagen y con texto largo |

## Ejecución

1. Crea un proyecto en la [consola de Firebase](https://console.firebase.google.com/) y agrega una aplicación de Android con el paquete `utez.edu.mx`.
2. Descarga `google-services.json` y cópialo en `proyecto/app/`. El archivo [google-services.example.json](proyecto/app/google-services.example.json) muestra su forma.
3. En la consola, activa **Authentication** con correo y contraseña, y crea una **Realtime Database**.
4. Para los mapas, escribe tu clave en el [manifiesto](proyecto/app/src/main/AndroidManifest.xml#L47-L49), línea 49. No la subas al repositorio.
5. Abre la carpeta `proyecto` en Android Studio y presiona **Run** en un dispositivo con Android 6.0 o superior. Se abre la lista de tareas.
6. Para ver otra pantalla, mueve el `intent-filter` del [manifiesto](proyecto/app/src/main/AndroidManifest.xml#L62-L70) a su actividad.

| Dato de `google-services.json` | Qué es |
|---|---|
| `project_number`, `project_id` | Identifican el proyecto de Firebase |
| `mobilesdk_app_id` | Identifica la aplicación dentro del proyecto |
| `package_name` | Debe ser igual al `applicationId` |
| `current_key` | Clave con la que la aplicación llama a Firebase |

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura del código, de los diseños y del manifiesto combinado que generó Android Studio al compilarlo en su momento. No se volvió a compilar ni a ejecutar.

### Lo que está bien

- El inicio de sesión marca el error en el campo que falta y avisa si Firebase rechaza los datos.
- Pide los permisos cuando se necesitan, no al abrir la aplicación.
- Crea el canal de notificaciones que exige Android 8 y pide el permiso de Android 13.
- La consulta a la API maneja la respuesta correcta y el error.

### Errores y cómo corregirlos

> **La longitud muestra la latitud.** [P9PermisosActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P9PermisosActivity.kt#L75-L78), líneas 75 a 78.
>
> **Por qué está mal:** la línea 76 dice `val longitud = location.latitude`. En la Ciudad de México mostraría `19.43, 19.43`, un punto en África, en lugar de `19.43, -99.13`.
>
> **Cómo mejorarlo:** `val longitud = location.longitude`.

> **Los mensajes de Firebase nunca llegan al servicio.** [AndroidManifest.xml](proyecto/app/src/main/AndroidManifest.xml#L26-L31), líneas 26 a 31.
>
> **Por qué está mal:** el servicio está registrado, pero no dice qué evento atiende. Los mensajes los recibe el servicio que trae la biblioteca, que no hace nada si la aplicación está abierta. Además, `exported="true"` lo deja al alcance de otras aplicaciones.
>
> **Cómo mejorarlo:**
>
> ```xml
> <service
>     android:name=".MyFirebaseMessagingService"
>     android:exported="false">
>     <intent-filter>
>         <action android:name="com.google.firebase.MESSAGING_EVENT" />
>     </intent-filter>
> </service>
> ```

> **Se puede entrar sin cuenta.** [AndroidManifest.xml](proyecto/app/src/main/AndroidManifest.xml#L62-L70), líneas 62 a 70.
>
> **Por qué está mal:** la aplicación abre directo las tareas, y esa pantalla no revisa si hay sesión. Todo depende de las reglas de la base. Si están en modo de prueba, cualquiera puede leer y borrar los datos.
>
> **Cómo mejorarlo:** iniciar en `LoginActivity`, revisar `FirebaseAuth.getInstance().currentUser` al abrir las tareas y proteger la base:
>
> ```json
> {
>   "rules": {
>     "tasks":   { ".read": "auth != null", ".write": "auth != null" },
>     "markers": { ".read": "auth != null", ".write": "auth != null" }
>   }
> }
> ```

> **El mapa se usa antes de estar listo y repite marcadores.** [MapsFBActivity.kt](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L81-L100), líneas 81 a 100.
>
> **Por qué está mal:** hay dos problemas en el mismo bloque:
>
> - Los datos pueden llegar antes que el mapa. En ese caso `map` no tiene valor y la aplicación se cierra.
> - Con cada cambio se vacía la lista, pero no el mapa. Los marcadores se dibujan otra vez sobre los anteriores. Al tocar el mapa se agrega uno más en las [líneas 136 a 143](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L136-L143).
>
> **Cómo mejorarlo:** empezar a escuchar la base dentro de `onMapReady`, llamar a `map.clear()` junto a `markersItem.clear()` y borrar las líneas 136 a 143: Firebase avisa del marcador nuevo por sí solo.

> **Un dato inesperado cierra la aplicación.** [MapsFBActivity.kt](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L85-L87), líneas 85 a 87.
>
> **Por qué está mal:** `value as Double` falla si falta el dato o si es un número entero, porque Firebase lo entrega como `Long`.
>
> **Cómo mejorarlo:** `val latitude = markerSnapshot.child("latitude").getValue(Double::class.java) ?: continue`, y lo mismo con los otros dos.

> **La ubicación aproximada se trata como un rechazo.** [P9PermisosActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P9PermisosActivity.kt#L95-L103), líneas 95 a 103.
>
> **Por qué está mal:** desde Android 12 se puede conceder solo la ubicación aproximada. El código revisa únicamente la precisa y responde "Permiso denegado". El [mapa](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L152-L160) tiene un problema parecido: pide solo la precisa, y Android 12 exige pedir las dos juntas.
>
> **Cómo mejorarlo:** aceptar cualquiera de las dos con `grantResults.any { it == PackageManager.PERMISSION_GRANTED }`, y pedir ambas en el mapa.

> **Al borrar la última tarea, la lista no cambia.** [P8RealtimeDatabaseActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P8RealtimeDatabaseActivity.kt#L84-L102), líneas 84 a 102.
>
> **Por qué está mal:** `notifyDataSetChanged()` está dentro del `for`. Con diez tareas redibuja diez veces, y con cero no redibuja: la tarea borrada sigue en pantalla.
>
> **Cómo mejorarlo:** ponerlo una vez, después del ciclo.

> **Se pueden guardar tareas vacías.** [P8RealtimeDatabaseActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P8RealtimeDatabaseActivity.kt#L54-L64), líneas 54 a 64.
>
> **Por qué está mal:** no revisa el título ni la descripción.
>
> **Cómo mejorarlo:** detenerse si `title.isBlank()` y marcar el error en el campo, como hace el inicio de sesión.

> **El registro dice que notificó aunque no haya permiso.** [P13NotificacionesActivity.kt](proyecto/app/src/main/java/utez/edu/mx/P13NotificacionesActivity.kt#L69-L85), líneas 69 a 85.
>
> **Por qué está mal:** si se niega el permiso, los botones siguen activos. Android descarta la notificación sin dar error, y Logcat dice "enviada correctamente".
>
> **Cómo mejorarlo:** antes de notificar, revisar `NotificationManagerCompat.from(this).areNotificationsEnabled()` y avisar en la pantalla.

### Mejoras opcionales

- Declarar el permiso de notificaciones como propiedad de la clase. Crearlo dentro de una función ([líneas 90 a 105](proyecto/app/src/main/java/utez/edu/mx/P13NotificacionesActivity.kt#L90-L105)) funciona aquí porque se llama desde `onCreate`, pero fallaría si se llamara desde un botón.
- Quitar los listeners de Firebase en `onDestroy`, con `removeEventListener`.
- Mover **Cerrar sesión** a la pantalla de tareas.
- Sustituir `setOnMyLocationChangeListener`, que está descontinuado, por el cliente de ubicación de la otra pantalla.
- Agregar una pantalla inicial con un botón por práctica.
- Implementar `onNewToken` en el servicio de mensajes, para saber a qué dispositivo enviar.
- Cerrar el paréntesis del título del marcador ([línea 95](proyecto/app/src/main/java/utez/edu/mx/MapsFBActivity.kt#L95)), que además repite las coordenadas.

### Configuración modificada

- La clave de Google Maps del manifiesto se cambió por `TU_CLAVE_DE_GOOGLE_MAPS`.
- `google-services.json` no se incluye. En su lugar está `google-services.example.json`.
- Las imágenes `ic_notification` e `ic_accept` se convirtieron de PNG a WebP. Entre las dos pasaron de 882 KB a 56 KB.
- El marcador de Xochitepec usa las coordenadas generales del municipio.

## Conceptos para repasar

- [Permisos](../../Guia%20de%20estudio%20-%20Teoria.md#8-permisos)
- [Ubicación y mapas](../../Guia%20de%20estudio%20-%20Teoria.md#9-ubicación-y-mapas)
- [Datos con Realtime Database](../../Guia%20de%20estudio%20-%20Teoria.md#12-datos-con-realtime-database)
- [Notificaciones y mensajes](../../Guia%20de%20estudio%20-%20Teoria.md#13-notificaciones-y-mensajes)

[Volver a los trabajos](../README.md)
