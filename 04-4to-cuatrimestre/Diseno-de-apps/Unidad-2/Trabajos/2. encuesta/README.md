# Encuesta

Aplicación de dos pantallas: una encuesta de cinco preguntas y un resumen con las respuestas.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Encuesta con distintos controles | [activity_p2_encuesta_sencilla.xml](proyecto/app/src/main/res/layout/activity_p2_encuesta_sencilla.xml#L26-L153), líneas 26 a 153 | Cumple |
| Obligar a contestar las tres primeras | [P2EncuestaSencilla.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2EncuestaSencilla.kt#L77-L91), líneas 77 a 91 | Cumple parcialmente: la tercera puede quedar vacía |
| Enviar las respuestas a otra pantalla | [P2EncuestaSencilla.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2EncuestaSencilla.kt#L56-L68), líneas 56 a 68 | Cumple |
| Mostrar el resumen | [P2DestinoEncuesta.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2DestinoEncuesta.kt#L19-L49), líneas 19 a 49 | Cumple |

## Cómo funciona

| Pregunta | Control | Cómo se envía |
|---|---|---|
| ¿Te gusta el cine? | `RadioGroup` | Texto |
| ¿Prefieres viajar en verano? | `RadioGroup` | Texto |
| ¿Te gusta leer libros? | `RadioGroup` | Texto |
| Hobbies | Cuatro `CheckBox` | Un verdadero o falso por opción |
| ¿Tienes mascota? | `Switch` | Verdadero o falso |

La primera pantalla guarda cada respuesta con `putExtra("cine", …)`. La segunda la recupera con el mismo nombre: `getStringExtra("cine")`.

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo con Android 5.0 o superior y presiona **Run**.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura del código y ejecución de la función de validación por separado con Kotlin. La aplicación completa no se volvió a ejecutar.

| Respuestas | Resultado esperado | Resultado |
|---|---|---|
| Falta la segunda | Rechaza | Rechaza |
| Falta la tercera | Rechaza | **Acepta** |

### Lo que está bien

- Usa el control adecuado para cada pregunta.
- La encuesta se desplaza, así que cabe en pantallas chicas.
- El resumen muestra solo los hobbies elegidos.

### Errores y cómo corregirlos

> **La pregunta de lectura puede quedar en blanco.** [P2EncuestaSencilla.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2EncuestaSencilla.kt#L86-L89), líneas 86 a 89.
>
> **Por qué está mal:** se copió el bloque anterior y se cambió el mensaje, pero no la variable. Revisa `viajarRespuesta` por segunda vez y nunca revisa `leerRespuesta`.
>
> **Cómo mejorarlo:** `if (leerRespuesta.isEmpty())`. Para no repetir el bloque:
>
> ```kotlin
> val obligatorias = mapOf(
>     "si le gusta el cine" to cineRespuesta,
>     "si prefiere viajar en verano" to viajarRespuesta,
>     "si le gusta leer libros" to leerRespuesta
> )
> val falta = obligatorias.entries.firstOrNull { it.value.isEmpty() }
> if (falta != null) showToast("Por favor, indique ${falta.key}")
> return falta == null
> ```

> **Dos preguntas salen mal escritas en el resumen.** [P2DestinoEncuesta.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2DestinoEncuesta.kt#L30-L31), líneas 30 a 31.
>
> **Por qué está mal:** dicen "¿Le gusta el ciner?" y "¿Prefiere viajas en verano?". Las mismas faltas están en el [diseño](proyecto/app/src/main/res/layout/activity_p2_destino_encuesta.xml#L24). Además, la encuesta habla de "tú" y el resumen de "usted".
>
> **Cómo mejorarlo:** escribir cada pregunta una sola vez en `strings.xml` y usarla en las dos pantallas.

> **Sin hobbies, el resumen queda incompleto.** [P2DestinoEncuesta.kt](proyecto/app/src/main/java/com/example/u2_p2encuestasencilla/P2DestinoEncuesta.kt#L34-L47), líneas 34 a 47.
>
> **Por qué está mal:** aparece "Hobbies:" sin nada debajo, y parece un error.
>
> **Cómo mejorarlo:** agregar "Ninguno" cuando no se marcó ninguna opción.

### Mejoras opcionales

- Usar `sp` en el título del resumen ([línea 16](proyecto/app/src/main/res/layout/activity_p2_destino_encuesta.xml#L16)), que está en `dp`.
- Cambiar "No / Si" del interruptor por un texto que muestre el estado actual.
- Agregar un botón para corregir las respuestas.
- Enviar los hobbies en una sola lista con `putStringArrayListExtra`.

## Conceptos para repasar

- [Navegar entre pantallas](../../Guia%20de%20estudio%20-%20Teoria.md#2-navegar-entre-pantallas)
- [Eventos y validación](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#13-eventos-y-validación)

[Volver a los trabajos](../README.md)
