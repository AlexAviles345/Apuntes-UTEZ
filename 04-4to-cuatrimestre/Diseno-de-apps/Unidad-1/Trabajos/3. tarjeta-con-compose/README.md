# Tarjeta con Compose

Primera aplicación con Jetpack Compose: un saludo con borde blanco sobre un fondo degradado.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Mostrar un saludo con el nombre recibido | [MainActivity.kt](proyecto/app/src/main/java/mx/edu/utez/greetingcard4d/MainActivity.kt#L63-L72), líneas 63 a 72 | Cumple |
| Personalizar colores, letra y bordes | [MainActivity.kt](proyecto/app/src/main/java/mx/edu/utez/greetingcard4d/MainActivity.kt#L53-L70), líneas 53 a 70 | Cumple |
| Ver el diseño sin ejecutar la aplicación | [MainActivity.kt](proyecto/app/src/main/java/mx/edu/utez/greetingcard4d/MainActivity.kt#L77-L83), líneas 77 a 83 | Cumple |

## Cómo funciona

En Compose no hay archivos XML para la pantalla. Se describe con funciones marcadas con `@Composable`, una dentro de otra:

```mermaid
flowchart TD
    A[MainActivity] --> B[Theme]
    B --> C[Scaffold]
    C --> D[Greeting]
    D --> E["Surface: ocupa toda la pantalla"]
    E --> F["Box: degradado y contenido al centro"]
    F --> G["Text: saludo con borde blanco"]
```

![Aplicación en un teléfono, con el degradado y el saludo al centro](imagenes/tarjeta.webp)

El orden de los modificadores importa. En el texto, `border` va antes que `padding`: primero dibuja el marco y después deja 16 dp libres por dentro. Al revés, el marco quedaría pegado a las letras.

## Ejecución

1. Abre la carpeta `proyecto` en Android Studio y espera a que termine la sincronización de Gradle.
2. Elige un dispositivo con Android 5.0 o superior y presiona **Run**.

Para ver solo el diseño, abre `MainActivity.kt` y usa el panel **Split**.

## Revisión del trabajo

**Resultado:** Cumple

**Comprobado con:** lectura del código. La captura es del teléfono en el que se probó al hacerlo. Para esta revisión no se volvió a compilar.

### Lo que está bien

- El nombre llega como parámetro, así que la misma función sirve para cualquier persona.
- Incluye `@Preview`, que muestra los cambios sin instalar la aplicación.
- Usa `dp` para las medidas y `sp` para el texto.

### Errores y cómo corregirlos

> **El parámetro `modifier` se recibe y no se usa.** [MainActivity.kt](proyecto/app/src/main/java/mx/edu/utez/greetingcard4d/MainActivity.kt#L45-L47), líneas 45 a 47.
>
> **Por qué está mal:** la línea 47 usa `Modifier`, con mayúscula, que es uno nuevo y vacío. El margen que se envía en la línea 36 se pierde, y con él el espacio de las barras del sistema. Aquí no se nota porque el texto está al centro, pero un texto en la parte de arriba quedaría debajo de la hora.
>
> **Cómo mejorarlo:** usar el que llega, con minúscula:
>
> ```kotlin
> Surface(
>     modifier = modifier.fillMaxSize(),
> ```

> **Tres propiedades no se ven.** [MainActivity.kt](proyecto/app/src/main/java/mx/edu/utez/greetingcard4d/MainActivity.kt#L48-L50), líneas 48 a 50.
>
> **Por qué está mal:** el degradado cubre el color púrpura, y la sombra y las esquinas redondeadas no se distinguen cuando la superficie ocupa toda la pantalla.
>
> **Cómo mejorarlo:** quitar las tres líneas, o reducir la superficie a una tarjeta de verdad con `Modifier.padding(24.dp)` y `wrapContentHeight()`.

### Mejoras opcionales

- El texto blanco sobre magenta tiene un contraste de 3.1 a 1. Apenas alcanza el mínimo de 3 a 1 para letra grande. Un tono más oscuro se leería mejor.
- Mover el saludo a `strings.xml` con un espacio para el nombre: `Hola, mi nombre es %1$s`.
- Dar valores propios a `Theme.kt`, que conserva los colores de la plantilla.

## Conceptos para repasar

- [Jetpack Compose](../../Guia%20de%20estudio%20-%20Teoria.md#15-jetpack-compose)
- [Medidas: dp y sp](../../Guia%20de%20estudio%20-%20Teoria.md#medidas-dp-y-sp)

[Volver a los trabajos](../README.md)
