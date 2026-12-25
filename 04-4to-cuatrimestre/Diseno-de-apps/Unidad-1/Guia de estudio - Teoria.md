# Unidad 1 — Fundamentos de Android y diseño de interfaces

Esta guía explica cómo está hecho Android y cómo se construye una pantalla: dónde va cada archivo, cómo acomodar los elementos y cómo leer lo que escribe una persona.

## Tabla de Contenidos

1. [Qué es Android](#1-qué-es-android)
2. [Arquitectura en capas](#2-arquitectura-en-capas)
3. [Tipos de aplicaciones](#3-tipos-de-aplicaciones)
4. [Java y Kotlin](#4-java-y-kotlin)
5. [Preparar Android Studio](#5-preparar-android-studio)
6. [Probar en un teléfono](#6-probar-en-un-teléfono)
7. [Cómo se organiza un proyecto](#7-cómo-se-organiza-un-proyecto)
8. [Actividades y manifiesto](#8-actividades-y-manifiesto)
9. [Layouts](#9-layouts)
10. [Recursos](#10-recursos)
11. [Recursos según el dispositivo](#11-recursos-según-el-dispositivo)
12. [Formularios y controles](#12-formularios-y-controles)
13. [Eventos y validación](#13-eventos-y-validación)
14. [Listas, adaptadores y Spinner](#14-listas-adaptadores-y-spinner)
15. [Jetpack Compose](#15-jetpack-compose)
16. [Preguntas de repaso](#16-preguntas-de-repaso)
17. [Para profundizar](#17-para-profundizar)

---

## 1. Qué es Android

Android es un sistema operativo para dispositivos móviles basado en el kernel de Linux.

| Año | Qué pasó |
|---|---|
| 2003 | Andy Rubin, Rich Miner, Nick Sears y Chris White fundan Android Inc. |
| 2005 | Google compra la empresa |
| 2007 | Se presenta Android al público |
| 2008 | Sale el primer teléfono: T-Mobile G1 |
| 2009 a 2018 | Las versiones llevan nombre de postre: Cupcake, Donut, Eclair… |
| 2017 | Kotlin se vuelve lenguaje oficial |
| 2019 | Android 10 deja de usar postres en el nombre |

Lo usan muchos fabricantes, y eso tiene dos caras. Hay equipos de todos los precios, pero también muchas pantallas y versiones distintas. A eso se le llama **fragmentación**, y es la razón de varias decisiones que verás en esta guía.

**Versión y nivel de API.** Cada versión tiene un número para programadores: Android 12 es la API 31 y Android 14 es la API 34. En un proyecto se usan tres:

| Dato | Qué significa |
|---|---|
| `minSdk` | La versión más antigua en la que se puede instalar |
| `targetSdk` | La versión para la que se probó |
| `compileSdk` | La versión con la que se compila |

## 2. Arquitectura en capas

```mermaid
flowchart TB
    A["1. Aplicaciones: teléfono, mensajes, las tuyas"] --> B["2. Framework: servicios que usa tu código"]
    B --> C["3. Bibliotecas nativas en C y C++"]
    B --> D["4. Android Runtime (ART)"]
    C --> E["5. Capa de abstracción de hardware (HAL)"]
    D --> E
    E --> F["6. Kernel de Linux"]
```

| Capa | Qué hace | Ejemplos |
|---|---|---|
| Aplicaciones | Lo que ve la persona | Contactos, navegador, tu aplicación |
| Framework | Servicios listos para usar desde Kotlin o Java | Activity Manager, Resource Manager, Location Manager, Notification Manager, Content Providers |
| Bibliotecas nativas | Funciones rápidas en C y C++ | SQLite (datos), OpenGL ES (gráficos 3D), Skia (gráficos 2D), WebKit (web), multimedia |
| ART | Ejecuta las aplicaciones | Compilación y limpieza de memoria |
| HAL | Traduce entre el sistema y cada componente físico | Cámara, GPS, sensores |
| Kernel de Linux | Memoria, procesos, controladores, red, seguridad y energía | Controlador de pantalla |

**Por qué importa el HAL.** Cada fabricante usa una cámara distinta. Solo tiene que escribir la pieza que la conecta con el HAL, y tu código es el mismo en todos.

**Cómo ejecuta ART una aplicación.** Antes existía Dalvik, que compilaba mientras la aplicación se usaba. ART lo reemplazó en Android 5 y al principio compilaba todo al instalar. Desde Android 7 combina las dos formas: compila mientras se usa (JIT) y después, con el teléfono en reposo, compila por adelantado (AOT) solo las partes más usadas.

## 3. Tipos de aplicaciones

| Tipo | Cómo se hace | Ventaja | Desventaja |
|---|---|---|---|
| **Nativa** | Con el lenguaje y las herramientas de cada sistema: Kotlin en Android, Swift en iOS | Rapidez y acceso a todo el teléfono | Un proyecto por sistema |
| **Multiplataforma** | Un código para varios sistemas: Flutter, React Native | Se mantiene un solo proyecto | Las funciones nuevas tardan en llegar |
| **Híbrida** | Una página web dentro de una aplicación: Ionic, Capacitor | Aprovecha lo que sabes de web | Se siente menos fluida |
| **Web progresiva** | Un sitio que se instala desde el navegador | Sin tienda ni descarga pesada | Acceso limitado al teléfono |

Una aplicación no nativa **no** necesita un emulador: se instala en el teléfono como cualquier otra. El emulador es una herramienta para probar.

## 4. Java y Kotlin

Los dos funcionan en Android y pueden convivir en el mismo proyecto. Google recomienda Kotlin para lo nuevo.

La misma función en Java:

```java
public class Suma {
    public static int sumar(int numero1, int numero2) {
        return numero1 + numero2;
    }

    public static void main(String[] args) {
        System.out.println("La suma es: " + sumar(5, 10));
    }
}
```

Y en Kotlin:

```kotlin
fun sumar(numero1: Int, numero2: Int): Int {
    return numero1 + numero2
}

fun main() {
    println("La suma es: ${sumar(5, 10)}")
}
```

| Tema | Java | Kotlin |
|---|---|---|
| Funciones | Siempre dentro de una clase | Pueden estar solas |
| Punto y coma | Obligatorio | No se usa |
| Tipos | Se escriben casi siempre | Se deducen: `val edad = 20` |
| Valores nulos | Cualquier objeto puede ser `null` | Solo si el tipo lleva `?` |
| Texto con variables | `"Hola " + nombre` | `"Hola $nombre"` |
| Tareas en segundo plano | Hilos | Corrutinas |

### Lo mínimo de Kotlin para leer los trabajos

```kotlin
val pi = 3.14              // no cambia
var contador = 0           // sí cambia

val texto: String? = null  // puede ser nulo
val largo = texto?.length ?: 0   // si es nulo, usa 0

// when es como switch, y devuelve un valor
val tipo = when (contador) {
    0 -> "vacío"
    in 1..9 -> "pocos"
    else -> "muchos"
}

// lateinit: se le dará valor después, antes de usarla
lateinit var boton: Button
```

Si se usa una variable `lateinit` antes de darle valor, la aplicación se cierra con `UninitializedPropertyAccessException`.

## 5. Preparar Android Studio

1. Descarga el instalador de la [página oficial](https://developer.android.com/studio) y deja marcado **Android Virtual Device**.
2. En **Tools → SDK Manager** revisa que esté instalada una plataforma de Android y **Platform-Tools**.
3. En **Tools → Device Manager**, crea un dispositivo virtual: modelo, imagen del sistema y **Finish**.

El [primer trabajo](Trabajos/1.%20instalacion-y-ejecucion/README.md) tiene las capturas de cada paso.

**Si el emulador va lento,** falta la aceleración por hardware. En Windows, activa la característica **Plataforma del hipervisor de Windows** y revisa que la virtualización esté encendida en el BIOS. HAXM, que aparece en manuales viejos, ya no se usa.

## 6. Probar en un teléfono

1. Toca siete veces **Número de compilación**, dentro de la información del teléfono.
2. En **Opciones de desarrollador**, activa **Depuración por USB**.
3. Conecta el cable y acepta el aviso de depuración en el teléfono.
4. Elige el dispositivo en Android Studio y presiona **Run**.

Si no aparece, escribe `adb devices` en una terminal:

| Respuesta | Qué significa |
|---|---|
| Lista vacía | El cable solo carga, o falta el controlador USB de la marca |
| `unauthorized` | Falta aceptar el aviso en el teléfono |
| `device` | Todo listo |

## 7. Cómo se organiza un proyecto

```text
proyecto/
├── settings.gradle.kts        módulos del proyecto
├── gradle/libs.versions.toml  versiones de las bibliotecas
└── app/
    ├── build.gradle.kts       minSdk, targetSdk y dependencias
    └── src/main/
        ├── AndroidManifest.xml   pantallas y permisos
        ├── java/…                código Kotlin
        └── res/                  recursos
            ├── layout/           pantallas en XML
            ├── drawable/         imágenes y figuras
            ├── mipmap-*/         ícono de la aplicación
            └── values/           textos, colores, medidas y temas
```

**Gradle** compila el proyecto y descarga las bibliotecas. La primera vez tarda varios minutos y necesita internet.

El archivo `local.properties` guarda la ruta del SDK en tu computadora, y ahí también se ponen las claves. No se sube al repositorio.

## 8. Actividades y manifiesto

Una **actividad** es una pantalla. Dibuja la interfaz y recibe los toques:

```kotlin
class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)   // qué diseño mostrar
    }
}
```

El **manifiesto** es la ficha de la aplicación. Android lo lee para saber qué pantallas existen y qué permisos necesita:

```xml
<application android:icon="@mipmap/ic_launcher" android:theme="@style/Theme.MiApp">

    <activity android:name=".MainActivity" android:exported="true">
        <intent-filter>
            <action android:name="android.intent.action.MAIN" />
            <category android:name="android.intent.category.LAUNCHER" />
        </intent-filter>
    </activity>

    <activity android:name=".DetalleActivity" android:exported="false" />

</application>
```

| Parte | Para qué sirve |
|---|---|
| `intent-filter` con `MAIN` y `LAUNCHER` | Marca la pantalla que se abre desde el ícono |
| `android:exported="true"` | Otras aplicaciones pueden abrirla. La inicial lo necesita |
| `android:exported="false"` | Solo tu aplicación puede abrirla. Es lo normal para las demás |

Si una actividad no está en el manifiesto, al abrirla la aplicación se cierra con `ActivityNotFoundException`.

## 9. Layouts

Un **layout** decide cómo se acomodan los elementos. Se escribe en XML o se crea desde el código al ejecutar.

| Layout | Cómo acomoda | Cuándo usarlo |
|---|---|---|
| `LinearLayout` | En fila o en columna | Pantallas sencillas, formularios |
| `RelativeLayout` | Respecto a otro elemento o al borde | Proyectos antiguos |
| `ConstraintLayout` | Con restricciones hacia cualquier lado | Pantallas con más elementos |
| `FrameLayout` | Uno encima de otro | Contenedor de fragmentos |
| `ScrollView` | Permite desplazarse. Acepta un solo hijo | Contenido más largo que la pantalla |

La misma idea, "el texto 2 debajo del texto 1", en los tres principales:

```xml
<!-- LinearLayout: basta con el orden -->
<LinearLayout android:orientation="vertical" … >
    <TextView android:text="Texto 1" … />
    <TextView android:text="Texto 2" … />
</LinearLayout>

<!-- RelativeLayout: se dice respecto a quién -->
<TextView
    android:layout_below="@id/textView1"
    android:text="Texto 2" … />

<!-- ConstraintLayout: se sujeta un lado a otro -->
<TextView
    app:layout_constraintTop_toBottomOf="@id/textView1"
    app:layout_constraintStart_toStartOf="parent"
    android:text="Texto 2" … />
```

### Tamaños

| Valor | Significado |
|---|---|
| `match_parent` | Todo el espacio del contenedor |
| `wrap_content` | Lo que ocupa el contenido |
| `0dp` en `ConstraintLayout` | Lo que haya entre sus restricciones |
| `0dp` con `layout_weight` en `LinearLayout` | Una parte del espacio sobrante |

### Tres errores comunes

- **`LinearLayout` no se desplaza solo.** Lo que no cabe queda fuera. Hay que ponerlo dentro de un `ScrollView`.
- **En `ConstraintLayout`, un margen solo cuenta si ese lado está sujeto.** `layout_marginBottom` no hace nada sin una restricción abajo.
- **`gravity` y `layout_gravity` son distintos.** El primero mueve el contenido dentro del elemento. El segundo mueve el elemento dentro de su contenedor.

### Medidas: dp y sp

**PPI** es cuántos píxeles hay en una pulgada de pantalla, y **DPI** es el término de las impresoras. Android usa "dpi" para la densidad de la pantalla.

Un botón de 100 píxeles se ve grande en un teléfono viejo y diminuto en uno nuevo. Por eso se usan medidas que no dependen de la densidad:

| Unidad | Para qué | Por qué |
|---|---|---|
| `dp` | Tamaños y márgenes | Ocupa casi lo mismo en cualquier pantalla |
| `sp` | Texto | Es como `dp`, y además respeta el tamaño de letra que eligió la persona |
| `px` | Casi nunca | Cambia de tamaño según la pantalla |

```math
\text{px} = \text{dp} \times \frac{\text{dpi}}{160}
```

Un botón de 48 dp mide 48 px en una pantalla de 160 dpi y 144 px en una de 480 dpi.

## 10. Recursos

Todo lo que no es código va en `res/`. Así se traduce o cambia de apariencia sin tocar el programa.

**Textos**, en `res/values/strings.xml`:

```xml
<string name="saludo">Hola, %1$s</string>
```

**Colores**, en `res/values/colors.xml`:

```xml
<color name="cafe">#795548</color>
```

**Medidas**, en `res/values/dimens.xml`:

```xml
<dimen name="margen">16dp</dimen>
```

| Recurso | En XML | En Kotlin |
|---|---|---|
| Texto | `@string/saludo` | `getString(R.string.saludo, "Ana")` |
| Color | `@color/cafe` | `ContextCompat.getColor(this, R.color.cafe)` |
| Medida | `@dimen/margen` | `resources.getDimension(R.dimen.margen)` |
| Imagen | `@drawable/foto` | `imageView.setImageResource(R.drawable.foto)` |

### Imágenes y figuras

Un **drawable** es cualquier cosa que se puede dibujar.

| Tipo | Qué es | Uso recomendado |
|---|---|---|
| Mapa de bits | PNG, WebP o JPG. Se ve borroso al agrandarlo | Fotos |
| Vector | Se dibuja con trazos y no pierde calidad | Íconos |
| Forma (`<shape>`) | Rectángulos, óvalos, degradados y bordes | Fondos |
| Selector (`<selector>`) | Cambia según el estado | Botón presionado o deshabilitado |
| Capas (`<layer-list>`) | Varios dibujos encimados | Sombras y marcos |

Un fondo que cambia al presionar:

```xml
<selector xmlns:android="http://schemas.android.com/apk/res/android">
    <item android:state_pressed="true">
        <shape><solid android:color="@color/teal_700" /><corners android:radius="16dp" /></shape>
    </item>
    <item>
        <shape><solid android:color="@color/teal_500" /><corners android:radius="16dp" /></shape>
    </item>
</selector>
```

### Estilos y temas

Un **estilo** agrupa propiedades para un elemento. Un **tema** se aplica a toda la aplicación o a una pantalla.

```xml
<style name="TituloGrande">
    <item name="android:textSize">24sp</item>
    <item name="android:textStyle">bold</item>
</style>
```

```xml
<TextView style="@style/TituloGrande" … />
```

El tema se declara en el manifiesto con `android:theme`. Si existe `res/values-night/themes.xml`, se usa en modo oscuro. Hay que revisar los dos: un color que se lee bien de día puede perderse de noche.

### Diseños reutilizables

`<include layout="@layout/encabezado" />` inserta un diseño dentro de otro. `<merge>` evita un contenedor de más, y `<ViewStub>` carga una parte solo cuando se necesita.

### Animaciones

Se guardan en `res/anim/`:

```xml
<alpha xmlns:android="http://schemas.android.com/apk/res/android"
    android:duration="500"
    android:fromAlpha="0.0"
    android:toAlpha="1.0" />
```

```kotlin
imagen.startAnimation(AnimationUtils.loadAnimation(this, R.anim.aparecer))
```

## 11. Recursos según el dispositivo

Una carpeta puede llevar **calificadores** que dicen cuándo usarla:

| Carpeta | Cuándo se usa |
|---|---|
| `values-en/` | Teléfono en inglés |
| `layout-land/` | Pantalla horizontal |
| `drawable-hdpi/` | Pantalla de densidad alta |
| `values-night/` | Modo oscuro |
| `layout-sw600dp/` | Tabletas: el lado corto mide 600 dp o más |

Si hay varios, van en el orden de la [tabla oficial](https://developer.android.com/guide/topics/resources/providing-resources#table2): el idioma va antes que la orientación, y la orientación antes que la densidad.

### Cómo elige Android

```mermaid
flowchart TD
    A["Descartar las carpetas que contradicen al dispositivo"] --> B["Tomar el siguiente calificador de la tabla"]
    B --> C{"¿Alguna carpeta lo usa?"}
    C -- No --> B
    C -- Sí --> D["Descartar las que no lo tienen"]
    D --> E{"¿Queda una sola?"}
    E -- No --> B
    E -- Sí --> F["Usar esa carpeta"]
```

La densidad es la excepción: no descarta carpetas, porque Android puede cambiar el tamaño de una imagen.

### Ejemplo resuelto

Un teléfono en inglés británico (`en-rGB`), vertical (`port`), con densidad `hdpi`, sin pantalla táctil (`notouch`) y con teclado numérico (`12key`). ¿Qué carpeta usa?

| Carpeta | Paso 1: ¿contradice? | Paso 2: idioma | Paso 3: orientación |
|---|---|---|---|
| `drawable/` | No | Fuera, no indica idioma | |
| `drawable-en/` | No | Sigue | Fuera, no indica orientación |
| `drawable-fr-rCA/` | **Fuera, es francés** | | |
| `drawable-en-port/` | No | Sigue | **Elegida** |
| `drawable-en-notouch-12key/` | No | Sigue | Fuera, no indica orientación |
| `drawable-port-ldpi/` | No, la densidad no descarta | Fuera, no indica idioma | |
| `drawable-port-notouch-12key/` | No | Fuera, no indica idioma | |

**Respuesta:** `drawable-en-port/`. Gana aunque otra coincida en más datos, porque la orientación va antes en la tabla que la pantalla táctil y el teclado.

## 12. Formularios y controles

| Control | Para qué sirve | Lo que más se usa |
|---|---|---|
| `TextView` | Mostrar texto | `text`, `setTextColor()` |
| `EditText` | Escribir texto | `text.toString()`, `error` |
| `Button` | Ejecutar una acción | `setOnClickListener` |
| `ImageButton` | Igual, con una imagen en lugar de texto | `contentDescription` |
| `ImageView` | Mostrar una imagen | `setImageResource()` |
| `CheckBox` | Marcar varias opciones | `isChecked` |
| `RadioButton` en un `RadioGroup` | Elegir solo una | `checkedRadioButtonId` |
| `Switch` | Activar o desactivar | `isChecked` |
| `Spinner` | Elegir de una lista desplegable | `selectedItem`, `selectedItemPosition` |

`inputType` cambia el teclado y oculta lo que se escribe:

| Valor | Efecto |
|---|---|
| `textEmailAddress` | Teclado con arroba |
| `textPassword` | Muestra puntos |
| `numberDecimal` | Solo números y punto |
| `phone` | Teclado de teléfono |

**Accesibilidad.** Las imágenes necesitan `android:contentDescription` para que el lector de pantalla las describa. Lo que se toca debe medir al menos 48 dp.

## 13. Eventos y validación

Un **evento** es algo que pasa: un toque, un cambio de texto, una selección. Un **listener** es el código que responde.

```kotlin
val nombre = findViewById<EditText>(R.id.nombre)
val pais = findViewById<Spinner>(R.id.pais)
val enviar = findViewById<Button>(R.id.enviar)

enviar.setOnClickListener {
    if (nombre.text.isBlank()) {
        nombre.error = "Escribe tu nombre"
        nombre.requestFocus()
        return@setOnClickListener
    }
    if (pais.selectedItemPosition == 0) {
        Toast.makeText(this, "Elige un país", Toast.LENGTH_SHORT).show()
        return@setOnClickListener
    }
    // aquí los datos ya son válidos
}
```

Reglas prácticas:

- **Muestra el error junto al campo.** Un `Toast` desaparece en segundos.
- **No compares con textos visibles.** Un acento de más rompe la validación. Compara la posición o el identificador.
- **Convierte números con `toDoubleOrNull()`.** `toDouble()` cierra la aplicación si el campo está vacío.
- **No recortes la contraseña.** Un espacio puede ser parte de ella.
- **Valida también en el servidor.** Lo que revisa la aplicación se puede saltar.
- **Prueba cada campo vacío, uno por uno.** Es la forma más rápida de encontrar una validación que falta.

## 14. Listas, adaptadores y Spinner

Un **adaptador** convierte una lista de datos en elementos de pantalla.

```kotlin
val datos = arrayListOf("Uno", "Dos", "Tres")
val adaptador = ArrayAdapter(this, android.R.layout.simple_list_item_1, datos)
listView.adapter = adaptador

datos.add("Cuatro")
datos.remove("Uno")
adaptador.notifyDataSetChanged()   // avisa que la lista cambió
```

| Diseño incluido en Android | Cómo se ve |
|---|---|
| `simple_list_item_1` | Una línea de texto |
| `simple_list_item_2` | Dos líneas |
| `simple_list_item_activated_1` | Cambia el fondo al seleccionar |
| `simple_list_item_checked` | Con marca de selección |
| `simple_spinner_item` | Texto de un `Spinner` cerrado |
| `simple_spinner_dropdown_item` | Opciones de un `Spinner` abierto |

Un `Spinner` se llena igual:

```kotlin
val divisas = arrayOf("EUR", "MXN", "USD")
val adaptador = ArrayAdapter(this, android.R.layout.simple_spinner_item, divisas)
adaptador.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
spinner.adapter = adaptador

spinner.onItemSelectedListener = object : AdapterView.OnItemSelectedListener {
    override fun onItemSelected(p: AdapterView<*>?, v: View?, posicion: Int, id: Long) {
        // responder a la selección
    }
    override fun onNothingSelected(p: AdapterView<*>?) {}
}
```

Para listas largas o con imágenes se usa [`RecyclerView`](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#6-listas-con-recyclerview).

## 15. Jetpack Compose

Es la forma moderna de hacer pantallas: se describen en Kotlin, sin XML.

```kotlin
@Composable
fun Saludo(nombre: String, modifier: Modifier = Modifier) {
    Text(
        text = "Hola, $nombre",
        modifier = modifier
            .border(2.dp, Color.White, RoundedCornerShape(8.dp))
            .padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun SaludoPreview() {
    Saludo("Ana")
}
```

| Con XML | Con Compose |
|---|---|
| `LinearLayout` vertical | `Column` |
| `LinearLayout` horizontal | `Row` |
| `FrameLayout` | `Box` |
| `RecyclerView` | `LazyColumn` |
| `EditText` | `TextField` |
| Atributos como `padding` | `Modifier.padding(…)` |

- **El orden de los modificadores importa.** `border` y luego `padding` deja espacio dentro del marco. Al revés, lo deja fuera.
- **Usa el `modifier` que recibes.** Escribir `Modifier`, con mayúscula, crea uno nuevo y pierde lo que te enviaron.
- **La pantalla se redibuja cuando cambia el estado**, que se guarda con `var x by remember { mutableStateOf(0) }`.

## 16. Preguntas de repaso

<details>
<summary>1. ¿Qué hace el HAL?</summary>

Es el intermediario entre el sistema y el hardware. Cada fabricante conecta sus componentes al HAL, y así el mismo código funciona en teléfonos distintos.
</details>

<details>
<summary>2. ¿Una aplicación hecha en Flutter necesita un emulador para funcionar en un teléfono?</summary>

No. Se instala como cualquier otra. El emulador solo sirve para probar en la computadora.
</details>

<details>
<summary>3. ¿Qué pasa si una actividad no está en el manifiesto?</summary>

Android no sabe que existe. Al intentar abrirla, la aplicación se cierra con `ActivityNotFoundException`.
</details>

<details>
<summary>4. ¿Por qué los textos se miden en sp y no en dp?</summary>

Porque `sp` respeta el tamaño de letra que la persona eligió en su teléfono. Con `dp`, quien necesita letra grande no la obtiene.
</details>

<details>
<summary>5. Un elemento en ConstraintLayout tiene layout_marginBottom y no se separa. ¿Por qué?</summary>

Porque su lado inferior no tiene una restricción. Hay que agregarla, o usar un margen en el lado que sí está sujeto.
</details>

<details>
<summary>6. Un teléfono en español, horizontal. Hay drawable-es/, drawable-land/ y drawable/. ¿Cuál usa?</summary>

`drawable-es/`, porque el idioma va antes que la orientación en la tabla de calificadores.
</details>

<details>
<summary>7. ¿Qué diferencia hay entre CheckBox y RadioButton?</summary>

`CheckBox` permite marcar varias opciones. `RadioButton`, dentro de un `RadioGroup`, permite solo una.
</details>

<details>
<summary>8. ¿Qué devuelve "".toDoubleOrNull()?</summary>

`null`. Con `toDouble()` la aplicación se cerraría.
</details>

## 17. Para profundizar

- [Arquitectura de la plataforma](https://developer.android.com/guide/platform)
- [Diseños en vistas](https://developer.android.com/develop/ui/views/layout/declaring-layout)
- [Recursos alternativos](https://developer.android.com/guide/topics/resources/providing-resources)
- [Compatibilidad con densidades de pantalla](https://developer.android.com/training/multiscreen/screendensities)
- [Kotlin para Android](https://developer.android.com/kotlin)
- [Tutorial de Jetpack Compose](https://developer.android.com/develop/ui/compose/tutorial)

Siguiente tema: [Interacción, datos y servicios](../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)

[Trabajos de la unidad](Trabajos/README.md) · [Volver a la materia](../README.md)
