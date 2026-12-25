# Controles de Android

Investigación de cinco controles, con una aplicación que muestra cada uno: barra de progreso, barra deslizante, fecha, hora y calificación.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Explicar para qué sirve cada control y sus atributos | Sección "Contenido" | Cumple parcialmente: algunos atributos no existen |
| Barra de progreso | [ProgressBar.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/ProgressBar.kt#L22-L31), líneas 22 a 31 | Cumple |
| Barra deslizante con rango de 20 a 80 | [SeekBarActivity.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/SeekBarActivity.kt#L17-L26), líneas 17 a 26 | No cumple: el rango queda de 0 a 60 |
| Selector de fecha | [DatePickerActivity.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/DatePickerActivity.kt#L20-L36), líneas 20 a 36 | Cumple |
| Selector de hora | [TimePickerActivity.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/TimePickerActivity.kt#L22-L39), líneas 22 a 39 | Cumple |
| Calificación con estrellas | [RatingBarActivity.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/RatingBarActivity.kt#L20-L23), líneas 20 a 23 | Cumple |

## Contenido

![Selector de fecha, selector de hora, calificación con estrellas y barra deslizante](imagenes/controles.webp)

La tabla ya usa los nombres correctos de los atributos.

| Control | Para qué sirve | Atributos principales |
|---|---|---|
| `ProgressBar` | Mostrar el avance de una tarea | `max`, `progress`, `indeterminate`, `progressTint`, `progressBackgroundTint` |
| `SeekBar` | Elegir un valor deslizando: volumen o brillo | `max`, `min`, `progress`, `thumb`, `thumbTint` |
| `DatePicker` | Elegir una fecha | `datePickerMode`: calendario o ruedas |
| `TimePicker` | Elegir una hora | `timePickerMode`: reloj o ruedas |
| `RatingBar` | Calificar con estrellas | `numStars`, `rating`, `stepSize`, `isIndicator` |

- **Dos estilos de progreso.** Con `indeterminate`, la barra gira sin fin porque no se sabe cuánto falta. Con `max` y `progress`, avanza.
- **`SeekBar` es una `ProgressBar`** a la que se le agregó un botón para deslizar.
- **La fecha y la hora se abren en un diálogo**, con `DatePickerDialog` y `TimePickerDialog`, porque ocupan mucho espacio.
- **`isIndicator="true"`** hace que las estrellas solo se vean, sin poder cambiarlas.

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo con Android 5.0 o superior y presiona **Run**. Se abre la calificación con estrellas.
3. Para ver otro control, mueve el `intent-filter` del [manifiesto](proyecto/app/src/main/AndroidManifest.xml) a su actividad.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura del documento y del código, y comparación de los atributos con la documentación oficial. Las capturas son del emulador, de cuando se hizo el trabajo.

### Lo que está bien

- Cada control tiene explicación, código y captura funcionando.
- La hora se muestra siempre con dos cifras.
- El avance se actualiza con un `Handler`, porque un hilo no debe tocar la pantalla directamente.

### Errores y cómo corregirlos

> **La barra deslizante no respeta el mínimo.** [SeekBarActivity.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/SeekBarActivity.kt#L19-L26), líneas 19 a 26.
>
> **Por qué está mal:** la idea es buena: si la barra empieza en 0, se usa un rango de 60 y se suma 20 al leer. Pero la suma nunca se hace. Al poner 50, el valor real sería 70, y no hay ningún texto que lo muestre.
>
> **Cómo mejorarlo:** restar al escribir y sumar al leer:
>
> ```kotlin
> val min = 20
> val max = 80
> seekBar.max = max - min
> seekBar.progress = 50 - min
>
> seekBar.setOnSeekBarChangeListener(object : SeekBar.OnSeekBarChangeListener {
>     override fun onProgressChanged(barra: SeekBar?, progreso: Int, usuario: Boolean) {
>         texto.text = "Valor: ${progreso + min}"
>     }
>     override fun onStartTrackingTouch(barra: SeekBar?) {}
>     override fun onStopTrackingTouch(barra: SeekBar?) {}
> })
> ```
>
> Desde Android 8 también se puede usar `android:min="20"`.

> **Atributos que no existen o están mal descritos.** Documento, listas de atributos.
>
> **Por qué está mal:** al copiarlos, el proyecto no compila.
>
> **Cómo mejorarlo:**
>
> | Dice | Debe decir |
> |---|---|
> | `android:progressBarTint` | `android:progressTint` |
> | `android:progressBarBackgroundTint`, "color del progreso completado" | `android:progressBackgroundTint`, color de la parte que falta |
> | `android:timePickerMode`, "colores del calendario" | Elige entre reloj (`clock`) y ruedas (`spinner`) |
> | `android:hour`, `android:minute`, `android:is24HourView` | No son atributos. Se asignan en Kotlin: `hour`, `minute` y `setIs24HourView(true)` |
> | `android:progress`, "los pasos en que se incrementa" | Es el avance actual |

> **Los títulos están recorridos.** Documento, últimas tres secciones.
>
> **Por qué está mal:** la explicación de la hora está bajo "DatePicker", y la de las estrellas bajo "TimePicker". "RatingBar" no aparece como título.
>
> **Cómo mejorarlo:** renombrar las dos secciones a "TimePicker" y "RatingBar".

> **El avance sigue aunque se cierre la pantalla.** [ProgressBar.kt](proyecto/app/src/main/java/com/example/investigacioncontrolesandroid/ProgressBar.kt#L23-L31), líneas 23 a 31.
>
> **Por qué está mal:** nadie detiene el hilo. Aquí dura 5 segundos, pero en una descarga larga gastaría batería y memoria. Al girar el teléfono habría dos a la vez.
>
> **Cómo mejorarlo:** usar una corrutina ligada a la pantalla, que se cancela sola al cerrarla. Necesita la biblioteca `androidx.lifecycle:lifecycle-runtime-ktx`:
>
> ```kotlin
> lifecycleScope.launch {
>     for (avance in 1..100) {
>         progressBar.progress = avance
>         delay(50)
>     }
> }
> ```

### Mejoras opcionales

- Agregar referencias al documento, porque no incluye ninguna.
- Cambiar el nombre de la clase `ProgressBar`, que es igual al del control y confunde.
- Usar `wrap_content` en la altura de la [barra deslizante](proyecto/app/src/main/res/layout/activity_seek_bar.xml#L14): ahora ocupa toda la pantalla.
- Sustituir el margen negativo de [activity_time_picker.xml](proyecto/app/src/main/res/layout/activity_time_picker.xml#L31-L32) por una restricción debajo del botón.

## Conceptos para repasar

- [Controles de selección y avance](../../Guia%20de%20estudio%20-%20Teoria.md#4-controles-de-selección-y-avance)

[Volver a los trabajos](../README.md)
