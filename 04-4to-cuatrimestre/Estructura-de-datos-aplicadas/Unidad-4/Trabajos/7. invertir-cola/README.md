# Invertir una cola con una pila

Usa una pila como apoyo para cambiar el orden de los elementos de una cola.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Invertir el contenido de una cola | [`invertirCola`](InvertirContenidoCola/src/Utils.java#L3) | Cumple parcialmente |
| Usar una pila como apoyo | [Utils.java](InvertirContenidoCola/src/Utils.java#L4), líneas 4 a 14 | Cumple |

## Cómo funciona

Los elementos pasan de la cola a la pila y regresan a la cola. El que estaba al frente queda al fondo de la pila y vuelve al último:

```mermaid
flowchart LR
    A["Cola: 10, 20, 30"] --> B["Pila: 30 arriba, 10 abajo"] --> C["Cola: 30, 20, 10"]
```

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out InvertirContenidoCola/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Es correcto cuando la cola está llena.
**Comprobado con:** una cola llena y otra de capacidad 5 con tres elementos.

### Lo que está bien

- La idea es correcta y se hace con las operaciones de cada estructura.

### Errores y cómo corregirlos

> **Recorre la capacidad y no los elementos.** [Utils.java](InvertirContenidoCola/src/Utils.java#L7), línea 7.
> **Por qué está mal:** con capacidad 5 y tres elementos, intenta sacar dos que no existen. El resultado es `null, null, 30, 20, 10`.
> **Cómo mejorarlo:** repetir mientras haya elementos.
>
> ```java
> while (!cola.isEmpty()) {
>     pila.push(cola.poll());
> }
> ```

### Mejoras opcionales

- `invertirCola` también imprime, y para hacerlo vacía la cola. Si solo invierte, quien la llama puede seguir usando el resultado.
- [App.java](InvertirContenidoCola/src/App.java#L5), línea 5: `Queue cola` no indica el tipo. Con `Queue<Integer> cola` el compilador evita meter otro tipo de dato y desaparece el aviso.

## Conceptos para repasar

- [Problemas que se resuelven con pilas y colas](../../Guia%20de%20estudio%20-%20Teoria.md#6-problemas-que-se-resuelven-con-pilas-y-colas)

[Volver a los trabajos](../README.md)
