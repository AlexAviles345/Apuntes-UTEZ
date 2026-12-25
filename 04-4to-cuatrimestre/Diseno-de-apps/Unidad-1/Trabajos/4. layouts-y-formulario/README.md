# Layouts y formulario de registro

Ocho pantallas para comparar tres formas de acomodar elementos, y un formulario que valida los datos antes de registrar.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| La misma pantalla con tres layouts | [activity_relative.xml](proyecto/app/src/main/res/layout/activity_relative.xml), [activity_constraint.xml](proyecto/app/src/main/res/layout/activity_constraint.xml) y [activity_linear.xml](proyecto/app/src/main/res/layout/activity_linear.xml) | Cumple |
| Un inicio de sesión con cada layout | [activity_login.xml](proyecto/app/src/main/res/layout/activity_login.xml), [activity_login_linear.xml](proyecto/app/src/main/res/layout/activity_login_linear.xml) y [activity_login_relative.xml](proyecto/app/src/main/res/layout/activity_login_relative.xml) | Cumple parcialmente: es solo el diseño, los botones no hacen nada |
| Formulario con varios controles | [activity_formulario.xml](proyecto/app/src/main/res/layout/activity_formulario.xml) | Cumple |
| Validar los datos | [Formulario.kt](proyecto/app/src/main/java/com/example/login4d/Formulario.kt#L55-L81), líneas 55 a 81 | Cumple parcialmente: acepta un registro sin país |

## Cómo funciona

Al presionar **Registrar**, la aplicación lee los campos y los revisa en orden. Se detiene en el primer problema y muestra un mensaje:

```mermaid
flowchart LR
    A[Registrar] --> B{Nombre}
    B --> C{Correo válido}
    C --> D{Contraseña de 6 o más}
    D --> E{País}
    E --> F{Género}
    F --> G{Términos}
    G --> H[Registro exitoso]
```

| Pantalla | Layout |
|---|---|
| `Formulario` (la que se abre) y `ControlesActivity` | `LinearLayout` dentro de `ScrollView` |
| `LinearActivity`, `ActivityLoginLinear` | `LinearLayout` |
| `RelativeActivity`, `ActivityLoginRelative` | `RelativeLayout` |
| `ConstraintActivity`, `LoginActivity` | `ConstraintLayout` |

El aspecto del formulario se ve en la [captura del trabajo anterior](../2.%20fundamentos-de-android/README.md#recursos-gráficos).

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo con Android 5.0 o superior y presiona **Run**. Se abre el formulario.
3. Para ver otra pantalla, mueve el `intent-filter` del [manifiesto](proyecto/app/src/main/AndroidManifest.xml#L18-L26) a su actividad y deja `android:exported="true"`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente

**Comprobado con:** lectura del código y de los diseños, y ejecución de la función de validación por separado con Kotlin. La aplicación completa no se volvió a ejecutar.

| Datos de prueba | Resultado esperado | Resultado |
|---|---|---|
| Nombre vacío | Rechaza | Rechaza |
| Todo correcto, sin elegir país | Rechaza | **Acepta** |

### Lo que está bien

- Cada mensaje dice qué falta, y se revisa un dato a la vez.
- Usa el teclado adecuado para el correo y oculta la contraseña.
- El formulario está dentro de un `ScrollView`, así que cabe en pantallas chicas.
- Comparar la misma pantalla con tres layouts deja ver la diferencia entre ellos.

### Errores y cómo corregirlos

> **El país nunca se valida.** [Formulario.kt](proyecto/app/src/main/java/com/example/login4d/Formulario.kt#L68-L71), líneas 68 a 71.
>
> **Por qué está mal:** la opción inicial de la lista dice "Selecciona tu **pais**" ([línea 32](proyecto/app/src/main/java/com/example/login4d/Formulario.kt#L32)) y la validación la compara con "Selecciona tu **país**". Por el acento, los textos nunca son iguales y el registro pasa con esa opción como país.
>
> **Cómo mejorarlo:** corregir el texto de la línea 32 y revisar la posición, que no depende de cómo está escrito. Va dentro de `setOnClickListener`, antes de `validateInputs`:
>
> ```kotlin
> if (spinnerCountry.selectedItemPosition == 0) {
>     showToast("Por favor, selecciona tu país")
>     return@setOnClickListener
> }
> ```

> **El registro no guarda nada.** [Formulario.kt](proyecto/app/src/main/java/com/example/login4d/Formulario.kt#L46-L49), líneas 46 a 49.
>
> **Por qué está mal:** muestra "Registro exitoso", pero los datos se pierden.
>
> **Cómo mejorarlo:** enviarlos a un servicio, como hace la [aplicación con Firebase](../../../Unidad-2/Trabajos/5.%20aplicacion-con-firebase/README.md), o cambiar el mensaje a "Datos válidos".

> **Los campos del inicio de sesión quedan pegados.** [activity_login.xml](proyecto/app/src/main/res/layout/activity_login.xml#L20-L38), líneas 20 a 38.
>
> **Por qué está mal:** cada elemento se acomoda debajo del anterior y deja el espacio con `layout_marginBottom`. En `ConstraintLayout` un margen solo cuenta si ese lado tiene una restricción, y aquí el lado de abajo no la tiene.
>
> **Cómo mejorarlo:** poner el espacio en el lado que sí está sujeto:
>
> ```xml
> app:layout_constraintTop_toBottomOf="@id/tvLoginTitle"
> android:layout_marginTop="24dp"
> ```

> **El título no se centra.** [activity_login_relative.xml](proyecto/app/src/main/res/layout/activity_login_relative.xml#L11-L20), líneas 11 a 20.
>
> **Por qué está mal:** `layout_centerHorizontal` centra el cuadro, pero este mide todo el ancho. El texto sigue a la izquierda dentro de él.
>
> **Cómo mejorarlo:** usar `android:gravity="center_horizontal"`, o cambiar el ancho a `wrap_content`.

> **El botón ignora su fondo.** [activity_formulario.xml](proyecto/app/src/main/res/layout/activity_formulario.xml#L84-L94), líneas 84 a 94.
>
> **Por qué está mal:** [button_background.xml](proyecto/app/src/main/res/drawable/button_background.xml) define un botón verde azulado que cambia al presionarlo. Con el tema de Material, el botón se pinta encima con el color principal, y por eso se ve morado en la captura.
>
> **Cómo mejorarlo:** desactivar ese color. En la etiqueta principal se agrega `xmlns:app="http://schemas.android.com/apk/res-auto"`, y en el botón:
>
> ```xml
> app:backgroundTint="@null"
> ```

> **Dos botones con el mismo identificador.** [activity_controles.xml](proyecto/app/src/main/res/layout/activity_controles.xml#L27-L28), líneas 27 a 28, y [activity_controles.xml](proyecto/app/src/main/res/layout/activity_controles.xml#L91-L92), líneas 91 a 92.
>
> **Por qué está mal:** `findViewById` devuelve el primero que encuentra. El segundo botón quedaría sin acción.
>
> **Cómo mejorarlo:** quitar el primero, que parece una copia, o darle otro nombre.

> **Una pantalla no está registrada.** [AndroidManifest.xml](proyecto/app/src/main/AndroidManifest.xml#L15-L41), líneas 15 a 41.
>
> **Por qué está mal:** falta `ConstraintActivity`. Si se intenta abrir, la aplicación se cierra.
>
> **Cómo mejorarlo:** agregar `<activity android:name=".ConstraintActivity" android:exported="false" />`.

### Mejoras opcionales

- No usar `.trim()` en la contraseña ([línea 40](proyecto/app/src/main/java/com/example/login4d/Formulario.kt#L40)): un espacio al inicio o al final puede ser parte de ella.
- Mostrar el error junto al campo con `editTextName.error = "…"`, en lugar de un mensaje que desaparece.
- Mover los textos a `strings.xml` para poder traducirlos.
- Agregar "Prefiero no decirlo" a las opciones de género, o hacerlo opcional.
- Quitar la línea 4, que importa algo que no se usa.

## Conceptos para repasar

- [Layouts](../../Guia%20de%20estudio%20-%20Teoria.md#9-layouts)
- [Formularios y controles](../../Guia%20de%20estudio%20-%20Teoria.md#12-formularios-y-controles)
- [Eventos y validación](../../Guia%20de%20estudio%20-%20Teoria.md#13-eventos-y-validación)

[Volver a los trabajos](../README.md)
