# Colas

Usa la cola que trae Java, simula una fila de pacientes y construye una cola circular con un arreglo.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Usar `java.util.Queue` | [App.java](QUEUE/src/App.java) | Cumple |
| Simular los turnos de una clínica | [App.java](ClinicaCola/src/App.java) | Cumple |
| Construir una cola genérica con un arreglo | [Queue.java](CustomQueue/src/Queue.java) | Cumple |

## Cómo funciona

Una cola es **FIFO**: el primero en entrar es el primero en salir, como la fila de un banco.

En Java, `Queue` es una interfaz. Por eso se crea con una clase que la implementa: `Queue<String> cola = new LinkedList<>();`.

**Cola circular.** `CustomQueue` usa un arreglo con dos posiciones: `head`, el siguiente en salir, y `tail`, el último que entró. Al llegar al final del arreglo vuelven a 0 gracias al residuo:

```java
tail = (tail + 1) % arrLength;
```

Así se reutilizan los lugares que quedan libres. Con capacidad 5:

| Paso | Arreglo | `head` | `tail` |
|---|---|---|---|
| Entran 10, 20, 30, 40, 50 | `10 20 30 40 50` | 0 | 4 |
| Salen 10 y 20 | `– – 30 40 50` | 2 | 4 |
| Entran 60 y 70 | `60 70 30 40 50` | 2 | 1 |

El programa imprime `30` antes y después de agregar 60 y 70. Es correcto: siguen formados detrás.

## Ejecución

Desde esta carpeta, cambia el nombre por `ClinicaCola` o `QUEUE` para probar los otros:

```bash
javac -encoding UTF-8 -d out/CustomQueue CustomQueue/src/*.java
java -cp out/CustomQueue App
```

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** cola llena, cola vacía y reutilización de los lugares libres.

### Lo que está bien

- Usa un contador de elementos, así que distingue sin problemas una cola llena de una vacía.
- La simulación revisa si queda alguien antes de anunciar al siguiente.
- Avanza de forma circular en lugar de mover todos los elementos.

### Mejoras opcionales

- `peak` significa "cima". El nombre correcto del método es `peek`, "mirar", como en Java.
- Al sacar un elemento, su referencia se queda en el arreglo. `items[head] = null` antes de avanzar permite liberar la memoria.
- Los atributos pueden ser `private`, como en [Pila.java](../1.%20pilas/CustomStack/src/Pila.java#L3).

## Conceptos para repasar

- [Colas](../../Guia%20de%20estudio%20-%20Teoria.md#3-colas)
- [Cola circular](../../Guia%20de%20estudio%20-%20Teoria.md#4-cola-circular)

[Volver a los trabajos](../README.md)
