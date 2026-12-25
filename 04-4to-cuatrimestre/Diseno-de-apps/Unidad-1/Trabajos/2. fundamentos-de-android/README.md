# Fundamentos de Android

Tres trabajos escritos: un diagnóstico, un repaso de la unidad y una investigación sobre recursos gráficos.

## Objetivo

Objetivo inferido del contenido.

| Requisito | Estado |
|---|---|
| Explicar conceptos básicos del desarrollo móvil | Cumple parcialmente: la definición de aplicación nativa es incorrecta |
| Mencionar al menos dos patrones de diseño | No cumple: describe solo uno |
| Contestar el repaso de la unidad | Cumple parcialmente: falta una respuesta y hay cuatro imprecisas |
| Explicar qué es un drawable y sus tipos | Cumple parcialmente: faltan los vectores |
| Crear un ícono y usarlo en la aplicación | Cumple |

## Contenido

### Diagnóstico

| Pregunta | Respuesta entregada | Revisión |
|---|---|---|
| ¿Cómo influye la arquitectura del dispositivo? | En cómo se maneja la información y en la rapidez | Correcta, pero corta: faltan memoria, batería, sensores y pantalla |
| ¿Qué es una aplicación nativa? | La que solo funciona en un sistema, "como los scripts de Linux" | El ejemplo no es de una aplicación móvil |
| ¿Diferencia con una no nativa? | La no nativa necesita un emulador | Incorrecta |
| Dos patrones de diseño | MVC | Falta uno |
| ¿Por qué usar patrones? | Ayudan a la calidad y a cumplir los objetivos | Correcta |
| ¿Por qué usar controles en un formulario? | Son más fáciles que hacerlo con código | Incompleta: también dan el teclado adecuado, accesibilidad y una apariencia conocida |
| ¿Qué cuidar en distintas pantallas? | El tamaño y la posición de los elementos | Correcta |

### Repaso de la unidad

| Tema | Ideas principales |
|---|---|
| Historia | Android Inc. nació en 2003 y Google la compró en 2005. El primer teléfono fue el T-Mobile G1, en 2008. Android 10 dejó los nombres de postres en 2019. |
| Arquitectura | Seis capas: aplicaciones, framework, bibliotecas, ART, HAL y kernel de Linux. |
| Lenguajes | Kotlin es oficial desde 2017, es más corto que Java, evita errores con valores nulos y puede convivir con código Java. |
| Actividades | Una actividad es una pantalla. Se registra en `AndroidManifest.xml`, y la inicial se marca con un `intent-filter`. |
| Formularios | `EditText`, `Button`, `CheckBox`, `RadioButton`, `Spinner` y `Switch`. |
| Layouts | `ConstraintLayout`, `RelativeLayout` y `LinearLayout`. |
| Recursos | Textos, colores, medidas, estilos e imágenes, separados del código en `res/`. |
| Listas | `ListView` muestra los datos que le entrega un `ArrayAdapter`. |

### Recursos gráficos

Un **drawable** es cualquier cosa que se puede dibujar en la pantalla.

| Tipo | Qué es | Ejemplo de uso |
|---|---|---|
| `BitmapDrawable` | Una imagen PNG, WebP o JPG | Foto de perfil |
| `ShapeDrawable` y `GradientDrawable` | Figuras y degradados | Fondo de un botón |
| `LayerDrawable` | Varias capas, una sobre otra | Imagen con sombra |
| `TransitionDrawable` | Pasa suavemente entre dos capas | Cambio de foto en una galería |

Para crear el ícono de la aplicación:

1. Clic derecho en `res` → **New → Image Asset**.
2. En **Path**, elige la imagen y revisa cómo queda en cada forma.
3. **Next** y **Finish**. Android Studio genera `ic_launcher` en varios tamaños dentro de `res/mipmap-*`.
4. Úsalo en el manifiesto con `android:icon="@mipmap/ic_launcher"`, o en un botón con `android:drawableStart="@mipmap/ic_launcher"`.

![Ícono dentro de un botón, y como ícono de la aplicación en el menú](imagenes/icono-en-boton-y-menu.webp)

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura de los tres documentos y comparación con la documentación de Android.

### Lo que está bien

- El repaso cubre todos los temas de la unidad, con ejemplos en casi todas las respuestas.
- La investigación da un uso concreto para cada tipo de gráfico.
- El ícono se probó en los dos lugares que explica: un botón y el menú del teléfono.

### Errores y cómo corregirlos

> **Una aplicación no nativa no necesita un emulador.** Diagnóstico, preguntas 2 y 3.
>
> **Por qué está mal:** un emulador imita otro aparato. Las aplicaciones no nativas se instalan y funcionan en el teléfono real. Lo que cambia es cómo están hechas.
>
> **Cómo mejorarlo:**
>
> | Tipo | Cómo se hace | Ejemplo de tecnología |
> |---|---|---|
> | Nativa | Con el lenguaje y el SDK de cada sistema | Kotlin en Android, Swift en iOS |
> | Multiplataforma | Un solo código para varios sistemas | Flutter, React Native |
> | Híbrida | Una página web dentro de una aplicación | Ionic, Capacitor |
> | Web progresiva | Un sitio que se puede instalar desde el navegador | HTML, CSS y JavaScript |

> **Falta el segundo patrón.** Diagnóstico, pregunta 4.
>
> **Por qué está mal:** la pregunta pide dos y solo explica MVC.
>
> **Cómo mejorarlo:** agregar **MVVM**, el más usado en Android: la vista observa a un `ViewModel`, que guarda los datos y sobrevive al giro de la pantalla. Otra opción es **Repository**, que reúne en un lugar el acceso a los datos.

> **Una pregunta quedó sin contestar.** Repaso, "diferencia de sintaxis entre Kotlin y Java".
>
> **Por qué está mal:** está en blanco.
>
> **Cómo mejorarlo:** "Kotlin es más corto: no necesita punto y coma, deduce el tipo de las variables, permite funciones fuera de una clase y distingue entre tipos que aceptan `null` (`String?`) y los que no (`String`)".

> **`LinearLayout` no se desplaza solo.** Repaso, pregunta de los layouts.
>
> **Por qué está mal:** dice que agrega una barra de desplazamiento si el contenido no cabe. En realidad, lo que sobra queda fuera de la pantalla.
>
> **Cómo mejorarlo:** poner el `LinearLayout` dentro de un `ScrollView`, como hace el [formulario de registro](../4.%20layouts-y-formulario/proyecto/app/src/main/res/layout/activity_formulario.xml#L2-L11).

> **ART ya no compila todo al instalar.** Repaso, pregunta sobre ART.
>
> **Por qué está mal:** eso pasaba en Android 5 y 6. Desde Android 7 combina tres formas: interpreta, compila mientras se usa (JIT) y después compila por adelantado (AOT) solo las partes más usadas.
>
> **Cómo mejorarlo:** agregar ese cambio y su motivo: las instalaciones son más rápidas y ocupan menos espacio.

> **La razón para registrar una actividad no explica nada.** Repaso, pregunta del manifiesto.
>
> **Por qué está mal:** responde "porque es un bloque de construcción". Falta la consecuencia.
>
> **Cómo mejorarlo:** "Android lee el manifiesto para saber qué pantallas existen. Si una actividad no está registrada, al abrirla la aplicación se cierra con `ActivityNotFoundException`".

> **DPI y PPI, sin lo que se usa en Android.** Repaso, pregunta de densidad.
>
> **Por qué está mal:** la respuesta habla de impresoras y monitores. No dice cómo se diseña para teléfonos.
>
> **Cómo mejorarlo:** agregar que las medidas se escriben en **dp**, que ocupan lo mismo en cualquier densidad, y los textos en **sp**, que además respetan el tamaño de letra que eligió la persona.

> **Un mapa de bits sí pierde calidad.** Investigación, "Usos y por qué es importante".
>
> **Por qué está mal:** dice que se puede mostrar en distintos tamaños sin perder calidad. Al agrandar una foto PNG o JPG se ve borrosa.
>
> **Cómo mejorarlo:** esa ventaja es de `VectorDrawable`, que falta en la lista de tipos. Se crea con **New → Vector Asset** y es lo recomendado para íconos. Tampoco aparece `StateListDrawable`, que cambia el fondo cuando se presiona un botón.

### Mejoras opcionales

- Agregar referencias a la investigación, porque no incluye ninguna.
- Usar `drawableStart` en lugar de `drawableLeft`: se acomoda solo en idiomas que se leen de derecha a izquierda.

## Conceptos para repasar

- [Arquitectura en capas](../../Guia%20de%20estudio%20-%20Teoria.md#2-arquitectura-en-capas)
- [Tipos de aplicaciones](../../Guia%20de%20estudio%20-%20Teoria.md#3-tipos-de-aplicaciones)
- [Recursos](../../Guia%20de%20estudio%20-%20Teoria.md#10-recursos)

[Volver a los trabajos](../README.md)
