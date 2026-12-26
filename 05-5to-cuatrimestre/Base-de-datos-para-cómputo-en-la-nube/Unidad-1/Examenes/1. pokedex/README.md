# Examen: Pokédex

Examen de la unidad. Se carga una colección de Pokémon y se responde con consultas de MongoDB.

## Objetivo

| Requisito | Estado |
|---|---|
| 1 a 3. Crear la base, la colección y cargar los datos | Cumple |
| 4a. Cuántas especies distintas hay | Cumple |
| 4b. Cuántos tienen *mercy* en su descripción | Cumple |
| 4c. Nombre de los que son *Egg Pokémon* | Cumple |
| 4d. Segundo más pesado | No cumple |
| 4e. Ataque especial entre 50 y 100 | Cumple parcialmente |
| 4f. Misma cantidad de ataque y defensa | Cumple parcialmente |
| 4g. Mayor cantidad de habilidades | Cumple parcialmente |
| 5. Agregar `region` a los *Dragon Pokémon* | Cumple |
| 6. Quitar el tipo *Dark* a Greninja | Cumple |
| 7. Agregar un Pokémon | Cumple |
| 8. Eliminarlo por su identificador | Cumple |
| 9. Eliminar los *Sword Pokémon* | Cumple |

## Cómo funciona

Así se ve un documento, resumido:

```text
name     → english, japanese, chinese, french
type     → [ "Grass", "Poison" ]
base     → HP, Attack, Defense, "Sp. Attack", "Sp. Defense", Speed
species  → "Seed Pokémon"
profile  → height, weight: "6.9 kg", ability: [ [ nombre, oculta ] ]
```

| Pregunta | Respuesta |
|---|---|
| 4a | 645 especies |
| 4b | 2: Pidgeotto y Frosmoth |
| 4c | Exeggcute y Chansey |
| 4d | Cosmoem y Celesteela empatan en 999.9 kg. Después siguen Groudon y Eternatus, con 950 kg |
| 4g | 3 habilidades. Las tienen 479 Pokémon |
| 5 | Actualiza 8 |
| 6 | Greninja queda con `["Water"]` |
| 9 | Elimina 4 |

## Ejecución

Los datos no se incluyen porque son de un proyecto público. Se descargan de [pokemon-data.json](https://github.com/Purukitto/pokemon-data.json), archivo `pokedex.json`.

```bash
mongoimport --db pokedex --collection pokemon --jsonArray --file pokedex.json
```

Después, copia las consultas de [examen.js](examen.js) en `mongosh`. El nombre `cursor` se declara varias veces: usa uno distinto en cada pregunta.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Los cambios y la mayoría de las consultas son correctos. Una respuesta está mal y tres no consideran todos los casos.
**Comprobado con:** ejecución en MongoDB 8.0.17 con los datos del examen y con la versión pública actual.

### Lo que está bien

- Usa `distinct` para contar las especies.
- Revisa que `base` exista antes de leerlo en la pregunta 4e.
- `$pull` quita el tipo por su valor, sin importar en qué posición está.

### Errores y cómo corregirlos

> **El segundo más pesado no es el correcto.** [examen.js](examen.js), líneas 21 a 28.
> **Por qué está mal:** el peso es un texto, como `"999.9 kg"`. Al ordenar textos se compara letra por letra, y `"99.5 kg"` queda antes que `"950 kg"`. Además, los dos primeros están empatados.
> **Cómo mejorarlo:** separar el número, convertirlo y agrupar los que pesan lo mismo:
>
> ```javascript
> db.pokemon.aggregate([
>     { $match: { "profile.weight": { $exists: true } } },
>     { $set: { kilos: { $toDouble: { $arrayElemAt: [{ $split: ["$profile.weight", " "] }, 0] } } } },
>     { $group: { _id: "$kilos", nombres: { $push: "$name.english" } } },
>     { $sort: { _id: -1 } },
>     { $skip: 1 },
>     { $limit: 1 }
> ])
> ```
>
> ```text
> [ { _id: 950, nombres: [ 'Groudon', 'Eternatus' ] } ]
> ```
>
> La agregación se explica en la [Unidad 2](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

> **Los que no tienen datos cuentan como iguales.** [examen.js](examen.js), línea 37.
> **Por qué está mal:** 89 Pokémon del archivo del examen no tenían `base`. Al comparar dos campos que no existen, `$eq` da verdadero. La consulta devolvía 169 y solo 80 eran correctos.
> **Cómo mejorarlo:** pedir que el campo exista. En la versión pública actual todos lo tienen y el resultado es 91:
>
> ```javascript
> db.pokemon.find(
>     { base: { $exists: true }, $expr: { $eq: ["$base.Attack", "$base.Defense"] } },
>     { "name.english": 1, _id: 0 }
> )
> ```

> **El rango de ataque especial deja fuera los extremos.** [examen.js](examen.js), línea 32.
> **Por qué está mal:** usa `> 50` y `< 100`, así que no cuenta los que tienen justo 50 o 100. También trae toda la colección para filtrarla fuera de MongoDB.
> **Cómo mejorarlo:** el nombre del campo tiene un punto y la notación `"base.Sp. Attack"` no lo encuentra. Se lee con `$getField`:
>
> ```javascript
> const ataqueEspecial = { $getField: { field: "Sp. Attack", input: "$base" } }
>
> db.pokemon.find(
>     { $expr: { $and: [{ $gte: [ataqueEspecial, 50] }, { $lte: [ataqueEspecial, 100] }] } },
>     { "name.english": 1, _id: 0 }
> )
> ```

> **Muestra un solo Pokémon cuando hay empate.** [examen.js](examen.js), líneas 41 a 66.
> **Por qué está mal:** se queda con el primero que tiene 3 habilidades. Otros 478 tienen la misma cantidad.
> **Cómo mejorarlo:** ya con el máximo, buscar a todos: `db.pokemon.find({ "profile.ability": { $size: 3 } })`.

### Mejoras opcionales

- En la pregunta 8 el identificador es el que generó aquella ejecución. En otra base hay que copiar el que devuelve `insertOne`.
- `countDocuments()` reemplaza a `find().count()`.

## Conceptos para repasar

- [Cursores](../../Guia%20de%20estudio%20-%20Teoria.md#9-cursores)
- [Comparar dos campos con $expr](../../Guia%20de%20estudio%20-%20Teoria.md#8-comparar-dos-campos-con-expr)

[Volver a los exámenes](../README.md)
