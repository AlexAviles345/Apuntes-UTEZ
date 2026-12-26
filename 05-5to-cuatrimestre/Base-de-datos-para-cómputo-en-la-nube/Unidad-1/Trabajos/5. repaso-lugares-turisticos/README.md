# Repaso: lugares turísticos

Ejercicios para preparar el examen de la unidad, con 20 lugares turísticos. Cada uno tiene ubicación, categorías, valoraciones y costo.

## Objetivo

| Requisito | Estado |
|---|---|
| 1. Cargar los 20 lugares | Cumple |
| 2.1 Promedio mayor a 4.5 | Cumple |
| 2.2 Lugares con la actividad «Fotografía» | Cumple |
| 2.3 Ciudad que empieza con «P» | No cumple |
| 2.4 Categorías «Histórico» y «Cultural» | Cumple |
| 2.5 Cantidad máxima de valoraciones | No cumple |
| 2.6 Costo en dólares | Cumple |
| 2.7 Latitud entre 30 y 35 | Cumple |
| 2.8 Promedio de cada lugar | Cumple |
| 2.9 Palabra «mundo» en la descripción | Cumple |
| 3.1 Subir 10 % el precio | Cumple |
| 3.2 Agregar «Familiar» a los que no la tengan | Cumple |
| 3.3 Quitar la última valoración si hay más de 5 | No cumple |
| 4.1 Eliminar los que cuestan más de 100 | Cumple |
| 4.2 Eliminar los que no tienen descripción | Cumple |
| Desafío 1. Agregar reseñas | Cumple parcialmente |
| Desafío 2. Buscar reseñas por fecha | Sin resolver |

## Cómo funciona

Cada lugar guarda objetos y arreglos dentro del mismo documento:

```text
nombre
ubicacion      → ciudad, coordenadas → lat, lng
categorias     → [ ... ]
valoraciones   → [ 5, 4, 5, 5, 4 ]
informacion    → horario, costo → moneda, precio
```

Para llegar a un dato anidado se usa la notación de punto, por ejemplo `"informacion.costo.precio"`.

| Consulta | Resultado |
|---|---|
| 2.1 | 14 lugares |
| 2.2 | 12 lugares |
| 2.4 | 6 lugares |
| 2.6 | 4 lugares |
| 2.7 | Petra y el santuario de Fushimi Inari |
| 2.9 | 4 lugares |
| 4.1 | Elimina 4 después de subir los precios |

## Ejecución

Copia [repaso.js](repaso.js) en `mongosh`, en orden. Crea la base `turismo` con sus datos. El nombre `cursor` se declara dos veces: en la segunda usa otro.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La mayoría de las consultas es correcta. Tres dan una respuesta equivocada y falta un desafío.
**Comprobado con:** ejecución completa en MongoDB 8.0.17, con las soluciones corregidas.

### Lo que está bien

- Calcula promedios con `$avg` en el filtro y en la proyección.
- Agrega la categoría solo donde falta, con `$ne` sobre el arreglo.
- Para los lugares sin descripción considera dos casos: vacía y que no exista.

### Errores y cómo corregirlos

> **Filtra por el nombre del lugar, no por la ciudad.** [repaso.js](repaso.js), línea 227.
> **Por qué está mal:** devuelve «Pirámides de Giza» y «Petra». Los correctos son la Gran Muralla China (Pekín) y la Torre Eiffel (París).
> **Cómo mejorarlo:**
>
> ```javascript
> db.lugares.find({ "ubicacion.ciudad": { $regex: "^P" } }, { _id: 0, nombre: 1 })
> ```

> **Solo cuenta las valoraciones de un lugar.** [repaso.js](repaso.js), línea 239.
> **Por qué está mal:** revisa la Torre Eiffel y supone que tiene el máximo. El resultado, 5, coincide porque todos tienen 5.
> **Cómo mejorarlo:** contar en todos y ordenar:
>
> ```javascript
> db.lugares.find({}, { _id: 0, nombre: 1, total: { $size: "$valoraciones" } })
>     .sort({ total: -1 }).limit(1)
> ```

> **Intenta borrar el lugar en vez de la valoración.** [repaso.js](repaso.js), líneas 273 a 279.
> **Por qué está mal:** usa `deleteOne`, que elimina el documento completo, y `>= 5` en lugar de más de 5. No borró nada por otro error: la proyección oculta `_id`, así que busca un identificador vacío. Con el `_id` visible habría eliminado los 20 lugares.
> **Cómo mejorarlo:** `"valoraciones.5"` es la sexta posición. Si existe, hay más de 5:
>
> ```javascript
> db.lugares.updateMany(
>     { "valoraciones.5": { $exists: true } },
>     { $pop: { valoraciones: 1 } }
> )
> ```

> **Las reseñas quedan vacías y falta la consulta por fecha.** [repaso.js](repaso.js), líneas 297 a 304.
> **Por qué está mal:** `fecha: ""` es un texto vacío. No se puede comparar con una fecha.
> **Cómo mejorarlo:**
>
> ```javascript
> db.lugares.updateOne(
>     { nombre: "Petra" },
>     { $set: { reseñas: [{ autor: "Visitante", comentario: "Muy recomendable", fecha: ISODate("2025-02-10") }] } }
> )
>
> db.lugares.find({ "reseñas.fecha": { $gt: ISODate("2025-01-01") } }, { _id: 0, nombre: 1 })
> ```

### Mejoras opcionales

- `$options: "i"` reemplaza a `[Mm][Uu][Nn][Dd][Oo]`.
- Los precios están en monedas distintas. «Más de 100» compara rupias con dólares; convendría guardar también el precio en una sola moneda.
- `reseñas` funciona, pero un nombre sin `ñ` evita problemas en otros programas.

## Conceptos para repasar

- [Buscar en arreglos y objetos](../../Guia%20de%20estudio%20-%20Teoria.md#7-buscar-en-arreglos-y-objetos)
- [Cursores](../../Guia%20de%20estudio%20-%20Teoria.md#9-cursores)

[Volver a los trabajos](../README.md)
