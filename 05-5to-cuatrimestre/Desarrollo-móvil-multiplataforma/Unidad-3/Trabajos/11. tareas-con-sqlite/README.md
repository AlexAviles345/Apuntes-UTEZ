# Tareas con SQLite

Lista de tareas guardada en una base de datos dentro del teléfono. Los datos siguen ahí al cerrar la app.

![Lista con dos tareas agregadas](imagenes/tareas.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Crear una tabla en el teléfono | Cumple |
| Agregar y borrar tareas | Cumple |
| Conservar las tareas al cerrar | Cumple |

## Cómo funciona

[App.js](App.js) hace todo el proceso:

| Función | Sentencia |
|---|---|
| `initDB` | `CREATE TABLE IF NOT EXISTS tareas` |
| `cargarTareas` | `SELECT * FROM tareas` |
| `agregarTarea` | `INSERT INTO tareas (titulo) VALUES (?)` |
| `eliminarTarea` | `DELETE FROM tareas WHERE id = ?` |

Después de cada cambio se vuelve a leer la tabla para actualizar la pantalla.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. El proyecto no incluye la versión web, así que hace falta un teléfono o emulador:

```bash
npm install
npx expo start
```

En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para Android y ejecución en Chrome con una base de datos simulada, que responde a las mismas sentencias. Se agregaron dos tareas y se borró una. No se probó en un teléfono.

### Lo que está bien

- Usa `?` en las consultas. El texto nunca se interpreta como SQL, lo que evita la inyección.
- No guarda tareas vacías.
- `IF NOT EXISTS` permite abrir la app varias veces sin error.

### Mejoras opcionales

- Desactivar el botón hasta que la base esté lista. Si se toca antes, `db` todavía no existe.
- Mostrar un mensaje si una consulta falla.
- Agregar una columna para marcar las tareas terminadas.
- Separar las consultas en su propio archivo.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Guardar datos en el teléfono](../../Guia%20de%20estudio%20-%20Teoria.md#9-guardar-datos-en-el-teléfono)
- Consultas con parámetros

[Volver a los trabajos](../README.md)
