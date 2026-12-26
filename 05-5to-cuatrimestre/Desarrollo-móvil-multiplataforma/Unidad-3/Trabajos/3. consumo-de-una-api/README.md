# Consumo de una API

Lista de los primeros 20 Pokémon pedidos a [PokéAPI](https://pokeapi.co/) con Axios.

![Lista de Pokémon con su imagen y nombre](imagenes/lista.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Pedir los datos con Axios | Cumple |
| Guardar la dirección en un archivo `.env` | Cumple |
| Mostrar un indicador de carga | Cumple |

## Cómo funciona

```mermaid
flowchart LR
    E[.env] --> A[api.js]
    A --> P[PokemonList.js]
    P -->|GET /pokemon?limit=20| W[PokéAPI]
    W --> P
```

[api.js](src/config/api.js) crea una instancia de Axios con la dirección base. Así cada pantalla solo escribe la ruta. [babel.config.js](babel.config.js) activa `react-native-dotenv`, que permite leer el `.env`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
cp .env.example .env
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con la API real. Se cargaron los 20 elementos con su imagen.

### Lo que está bien

- La dirección se configura en un solo lugar.
- `finally` quita el indicador de carga aunque la petición falle.
- Usa `FlatList`, adecuada para listas largas.

### Mejoras opcionales

- Mostrar un mensaje si no hay conexión. Hoy el error solo aparece en la consola y la pantalla queda vacía.
- Tomar el número de cada Pokémon de su `url`. La imagen depende de la posición en la lista y fallaría al empezar desde otra página.
- Cargar más elementos al llegar al final con `onEndReached`.

### Configuración modificada

- El archivo `.env` se cambió por [.env.example](.env.example).
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Consumir una API con Axios](../../Guia%20de%20estudio%20-%20Teoria.md#6-consumir-una-api-con-axios)
- [Variables de entorno](../../Guia%20de%20estudio%20-%20Teoria.md#7-variables-de-entorno)

[Volver a los trabajos](../README.md)
