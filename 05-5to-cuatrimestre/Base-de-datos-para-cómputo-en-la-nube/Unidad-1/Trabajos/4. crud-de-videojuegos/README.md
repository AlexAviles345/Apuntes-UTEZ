# CRUD de videojuegos

Segunda práctica de operaciones básicas, con calificaciones guardadas en un arreglo. Se entregó sin terminar.

## Objetivo

| Requisito | Estado |
|---|---|
| Crear la base, la colección y los datos iniciales | Cumple |
| Consultar todos los juegos | Cumple |
| Encontrar los que tienen promedio de 9.5 o más | No cumple |
| Filtrar por género y elegir los campos | Cumple |
| Agregar «Elden Ring» y «Hollow Knight» | Cumple parcialmente |
| Subir 10 % a los juegos en línea y 5 % a todos | Cumple |
| Agregar «Steam Deck» a Minecraft si no la tiene | Cumple |
| Eliminar el más caro que no sea en línea | No cumple |
| Eliminar los que tienen promedio menor a 8.5 | No cumple |

## Cómo funciona

```mermaid
flowchart LR
    A["Leer el arreglo<br/>calificaciones"] --> B["Calcular el promedio<br/>$avg"]
    B --> C["Comparar<br/>$gte o $lt"]
    C --> D["Mostrar o borrar"]
```

El promedio no está guardado: hay que calcularlo en la consulta. Para eso se usa `$expr`, que permite poner una operación donde iría un valor.

## Ejecución

Copia los ejercicios de [crud-videojuegos.js](crud-videojuegos.js) en `mongosh`. Dos pasos deben cambiarse antes: el de la línea 111 borra el juego equivocado y el de la 121 marca error.

## Revisión del trabajo

**Resultado:** Incompleto. Insertar, filtrar y cambiar precios funciona. Falta resolver todo lo que depende del promedio.
**Comprobado con:** ejecución en MongoDB 8.0.17, junto con las soluciones corregidas.

### Lo que está bien

- Agrega la plataforma solo si no existe, con `$nin` en el filtro.
- Filtra por un campo sencillo y uno que es arreglo en la misma consulta.
- El código señala la parte que no funcionaba.

### Errores y cómo corregirlos

> **Compara la suma, no el promedio.** [crud-videojuegos.js](crud-videojuegos.js), líneas 52 a 62.
> **Por qué está mal:** suma las calificaciones y nunca las divide. Con 37 o 29 puntos, todos pasan de 9.5. Además, de los `find` que están dentro del ciclo solo se muestra el último.
> **Cómo mejorarlo:** pedirle el promedio a MongoDB. Devuelve «God of War» (9.67) y «Elden Ring» (9.75):
>
> ```javascript
> db.juegos.find(
>     { $expr: { $gte: [{ $avg: "$calificaciones" }, 9.5] } },
>     { titulo: 1, promedio: { $avg: "$calificaciones" }, _id: 0 }
> )
> ```

> **Borra el primer juego que encuentra.** [crud-videojuegos.js](crud-videojuegos.js), línea 111.
> **Por qué está mal:** `deleteOne({})` tiene el filtro vacío. Elimina cualquier documento, sin revisar precio ni si es en línea. En la prueba acertó por casualidad.
> **Cómo mejorarlo:** ordenar por precio y borrar ese:
>
> ```javascript
> db.juegos.findOneAndDelete({ online: false }, { sort: { precio: -1 } })
> ```

> **Falta la condición para borrar.** [crud-videojuegos.js](crud-videojuegos.js), línea 121.
> **Por qué está mal:** `deleteMany()` sin filtro marca `Missing required argument`. Es una protección: con `{}` habría borrado todo.
> **Cómo mejorarlo:**
>
> ```javascript
> db.juegos.deleteMany({ $expr: { $lt: [{ $avg: "$calificaciones" }, 8.5] } })
> ```

> **Dos fechas se guardaron como texto.** [crud-videojuegos.js](crud-videojuegos.js), líneas 89 y 139.
> **Por qué está mal:** los tres juegos iniciales usan `ISODate`. Al buscar los lanzados desde 2018, «Elden Ring» no aparece porque un texto no se compara con una fecha.
> **Cómo mejorarlo:** `fecha_lanzamiento: ISODate("2022-02-25")`.

### Mejoras opcionales

- `$addToSet` agrega un valor solo si no existe, y evita escribir `$nin`.
- Antes de borrar, ejecutar el mismo filtro con `find` para ver qué se va a eliminar.

## Conceptos para repasar

- [Comparar dos campos con $expr](../../Guia%20de%20estudio%20-%20Teoria.md#8-comparar-dos-campos-con-expr)
- [Agregar, cambiar y borrar](../../Guia%20de%20estudio%20-%20Teoria.md#10-agregar-cambiar-y-borrar)

[Volver a los trabajos](../README.md)
