# Diseño de Apps

La materia enseña a crear aplicaciones para Android con Kotlin: de la primera pantalla a una aplicación con cuentas, mapas y datos en la nube.

**Cuatrimestre:** 4to
**Tecnologías:** Kotlin, Android Studio, XML, Jetpack Compose, Firebase, Google Maps, Volley y Glide

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Fundamentos de Android y diseño de interfaces | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Interacción, datos y servicios | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Instalación y ejecución](Unidad-1/Trabajos/1.%20instalacion-y-ejecucion/README.md) | Android Studio, dispositivo virtual y teléfono por USB | Cumple parcialmente |
| 1 | [Fundamentos de Android](Unidad-1/Trabajos/2.%20fundamentos-de-android/README.md) | Conceptos, arquitectura, Kotlin y recursos gráficos | Cumple parcialmente |
| 1 | [Tarjeta con Compose](Unidad-1/Trabajos/3.%20tarjeta-con-compose/README.md) | Primera pantalla con Jetpack Compose | Cumple |
| 1 | [Layouts y formulario](Unidad-1/Trabajos/4.%20layouts-y-formulario/README.md) | Tres tipos de layout y un registro con validaciones | Cumple parcialmente |
| 1 | [Conversor de divisas](Unidad-1/Trabajos/5.%20conversor-de-divisas/README.md) | Spinner, lectura de datos y cálculo | Cumple |
| 2 | [Prácticas de la unidad](Unidad-2/Trabajos/1.%20practicas-de-la-unidad/README.md) | Mensajes, navegación, menús, listas, menú lateral y mapas | Cumple parcialmente |
| 2 | [Encuesta](Unidad-2/Trabajos/2.%20encuesta/README.md) | Enviar respuestas de una pantalla a otra | Cumple parcialmente |
| 2 | [Controles de Android](Unidad-2/Trabajos/3.%20controles/README.md) | Barras, fecha, hora y calificación | Cumple parcialmente |
| 2 | [Investigación de Firebase](Unidad-2/Trabajos/4.%20investigacion-firebase/README.md) | Authentication y Realtime Database | Cumple parcialmente |
| 2 | [Aplicación con Firebase](Unidad-2/Trabajos/5.%20aplicacion-con-firebase/README.md) | Cuentas, tareas en la nube, ubicación, red y notificaciones | Cumple parcialmente |
| 2 | [Cafetería con MVC](Unidad-2/Trabajos/6.%20cafeteria-mvc/README.md) | Catálogo, detalle y carrito por capas | Cumple parcialmente |

## Cómo ejecutar los programas

1. Instala [Android Studio](https://developer.android.com/studio). La [guía de la unidad 1](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#5-preparar-android-studio) explica cómo prepararlo.
2. Abre la carpeta `proyecto` del trabajo. La primera vez, Android Studio descarga Gradle y las bibliotecas, y puede tardar varios minutos.
3. Elige un emulador o un teléfono y presiona **Run**.

| Proyecto | Android mínimo | Qué necesita aparte |
|---|---|---|
| Unidad 1, encuesta y controles | 5.0 | Nada |
| Prácticas de la unidad | 5.0 | Una clave de Google Maps en `local.properties`, solo para el mapa |
| Aplicación con Firebase | 6.0 | `google-services.json` propio y una clave de Google Maps |
| Cafetería con MVC | 7.0 | `google-services.json` propio, o quitar el complemento de Firebase |

La revisión de las aplicaciones se hizo leyendo el código. Cada trabajo indica qué partes se ejecutaron por separado.
