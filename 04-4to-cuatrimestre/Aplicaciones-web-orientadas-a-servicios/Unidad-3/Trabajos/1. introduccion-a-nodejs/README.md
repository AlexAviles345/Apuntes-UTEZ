# Introducción a Node.js

Investigación individual sobre Node.js y las herramientas con las que se construye una API.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar Node.js y npm | Cumple |
| Explicar Express | Cumple |
| Explicar Morgan, Nodemon y Dotenv con sus características | Cumple parcialmente |

## Contenido

**Node.js** es un entorno para ejecutar JavaScript fuera del navegador, por ejemplo en un servidor. Es de código abierto y funciona en Windows, macOS y Linux.

- Atiende muchas conexiones a la vez con un solo hilo, porque no se detiene a esperar las operaciones lentas.
- Permite usar el mismo lenguaje en el cliente y en el servidor.
- Tiene más de un millón de paquetes disponibles.

**npm** es su administrador de paquetes. Descarga las dependencias de un proyecto, las actualiza y ejecuta los comandos definidos en `package.json`.

**Express** es un *framework* pequeño para crear aplicaciones web y API. Define qué función atiende cada ruta y permite agregar pasos intermedios, llamados *middleware*, como revisar la sesión o leer el JSON recibido.

| Herramienta | Para qué sirve | Dónde se usa |
|---|---|---|
| **Morgan** | Muestra en la consola cada petición HTTP que llega | Desarrollo y producción |
| **Nodemon** | Reinicia el servidor cuando cambia un archivo | Solo desarrollo |
| **Dotenv** | Carga en `process.env` las variables de un archivo `.env` | Configuración |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Explica para qué sirve cada herramienta, pero las características de Morgan son de Node.js.
**Comprobado con:** la documentación de Node.js, Express y Morgan, y la [API de la tienda](../2.%20api-tienda-express/README.md), que usa las seis.

### Lo que está bien

- Presenta las herramientas en el orden en que se usan al crear un proyecto.
- Explica la diferencia entre el entorno, el administrador de paquetes y el *framework*.

### Errores y cómo corregirlos

> **Las características de Morgan no son de Morgan.**
> **Por qué está mal:** decía que usa el motor V8, que es un proceso único y que sus operaciones no bloquean. Eso describe a Node.js. Morgan solo registra peticiones.
> **Cómo mejorarlo:** describir lo que muestra y sus formatos. Con `morgan("dev")`, cada línea tiene método, ruta, código, tiempo y tamaño:
>
> ```text
> GET /shop/api/v1/product 200 4.127 ms - 187
> ```

> **Compara a Morgan con Nodemon.**
> **Por qué está mal:** los presenta como herramientas similares. Una registra peticiones y la otra reinicia el servidor.
> **Cómo mejorarlo:** la tabla de arriba separa la función de cada una.

> **Dice que las funciones de red vienen de C y C++.**
> **Por qué está mal:** el lenguaje en que está escrito Node.js no le da esa función. Las conexiones las administra una biblioteca llamada **libuv**.
> **Cómo mejorarlo:** explicar las partes: V8 ejecuta el JavaScript y libuv atiende la red, los archivos y los temporizadores.

## Conceptos para repasar

- [Node.js](../../Guia%20de%20estudio%20-%20Teoria.md#1-nodejs) y [npm](../../Guia%20de%20estudio%20-%20Teoria.md#2-npm)
- [Middleware](../../Guia%20de%20estudio%20-%20Teoria.md#5-middleware)

[Volver a los trabajos](../README.md)
