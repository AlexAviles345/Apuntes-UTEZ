# Mapas

Practica `HashMap` y `TreeMap`, que guardan parejas de clave y valor.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Agregar, obtener, recorrer y eliminar en un `HashMap` | [ExampleHashMap.java](Maps/src/ExampleHashMap.java) | Cumple |
| Las mismas operaciones en un `TreeMap` | [ExampleTreeMap.java](Maps/src/ExampleTreeMap.java) | Cumple |

## Cómo funciona

Las **claves** no se repiten, pero los **valores** sí. Por eso `Pera` puede estar en las claves 1 y 5:

```text
{1=Pera, 2=kiwi, 3=mango, 4=fresa, 5=Pera}
```

`TreeMap` ordena por clave. Aunque se agregan en el orden 3, 1, 2, se imprimen así:

```text
{1=arandano, 2=durazno, 3=coco}
```

Para recorrerlos se usa `forEach` con una expresión lambda, que recibe la clave y el valor de cada pareja:

```java
frutas.forEach((key, value) -> {
    System.out.println("El key es: " + key + " value es: " + value);
});
```

| | `HashMap` | `LinkedHashMap` | `TreeMap` |
|---|---|---|---|
| Orden | Ninguno garantizado | El de inserción | Por clave |
| Buscar por clave | O(1) en promedio | O(1) en promedio | O(log n) |
| Clave `null` | Una | Una | No, con el orden natural |

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out Maps/src/*.java
java -cp out ExampleHashMap
java -cp out ExampleTreeMap
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** ejecución de los dos programas y comparación de la salida con el orden esperado.

### Lo que está bien

- Declara las variables como `Map`, así que se puede cambiar de implementación sin tocar lo demás.
- Los datos desordenados del `TreeMap` permiten ver que ordena las claves.
- Repite un valor para mostrar que solo las claves son únicas.

### Mejoras opcionales

- Falta el caso de una clave repetida. `put(1, "Uva")` **reemplaza** a `Pera` y devuelve el valor anterior.
- `get` devuelve `null` si la clave no existe. `getOrDefault(9, "Sin fruta")` permite indicar otro valor.
- `LinkedHashMap` solo se menciona en un comentario; un tercer ejemplo completaría la comparación. `TreeMap` tiene además métodos propios, como `firstKey()` y `headMap()`, que solo aparecen si la variable se declara como `TreeMap`.

## Conceptos para repasar

- [Mapas](../../Guia%20de%20estudio%20-%20Teoria.md#5-mapas)

[Volver a los trabajos](../README.md)
