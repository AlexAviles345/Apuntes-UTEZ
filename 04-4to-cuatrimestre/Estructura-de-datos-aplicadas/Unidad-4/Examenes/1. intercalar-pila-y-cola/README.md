# Examen de la Unidad 4: intercalar una pila y una cola

Combina una pila y una cola en una lista, tomando un elemento de cada una por turno.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Intercalar empezando por la pila | [Utils.java](ExamenU4/src/Utils.java#L22), líneas 22 a 30 | Cumple |
| Aceptar tamaños distintos | [Utils.java](ExamenU4/src/Utils.java#L14), líneas 14 a 19 | Cumple parcialmente |
| Mostrar el resultado en una lista | [Utils.java](ExamenU4/src/Utils.java#L33), línea 33 | Cumple |

## Cómo funciona

La pila recibe 4, 3, 2, 1, así que entrega 1, 2, 3, 4. La cola recibe 10, 20, 30, 40 y los entrega en ese orden:

| Turno | Sale de la pila | Sale de la cola |
|---|---|---|
| 1 | 1 | 10 |
| 2 | 2 | 20 |
| 3 | 3 | 30 |
| 4 | 4 | 40 |

```text
Resultado: [1, 10, 2, 20, 3, 30, 4, 40]
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out ExamenU4/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El caso del examen es correcto. Falla cuando las estructuras no están llenas.
**Comprobado con:** los datos del programa, y una pila con 2 elementos y una cola con 3, las dos de capacidad mayor.

### Lo que está bien

- Contempla que una estructura tenga más elementos que la otra.
- Aprovecha el orden de salida de cada una sin mover datos.

### Errores y cómo corregirlos

> **Usa la capacidad como si fuera el número de elementos.** [Utils.java](ExamenU4/src/Utils.java#L10), línea 10.
> **Por qué está mal:** una pila con capacidad 5 puede tener solo dos elementos. Al pedirle más, `pop` devuelve `null` y ese `null` entra a la lista: `[1, 10, 2, 20, null, 30, null, null, null]`.
> **Cómo mejorarlo:** repetir mientras quede algo en alguna de las dos. Ya no hace falta calcular tamaños.
>
> ```java
> while (!pila.isEmpty() || !cola.isEmpty()) {
>     if (!pila.isEmpty()) {
>         lista.add(pila.pop());
>     }
>     if (!cola.isEmpty()) {
>         lista.add(cola.poll());
>     }
> }
> ```
>
> Con los mismos datos da `[1, 10, 2, 20, 30]`.

### Mejoras opcionales

- El método puede devolver la lista en lugar de imprimirla. Así el resultado se puede reutilizar.
- El comentario de la línea 24 dice "cola", pero ahí se toma de la pila.
- [App.java](ExamenU4/src/App.java#L6), líneas 6 y 7: conviene indicar el tipo, `Stack<Integer>` y `Queue<Integer>`.

## Conceptos para repasar

- [Problemas que se resuelven con pilas y colas](../../Guia%20de%20estudio%20-%20Teoria.md#6-problemas-que-se-resuelven-con-pilas-y-colas)

[Volver a los trabajos](../../Trabajos/README.md)
