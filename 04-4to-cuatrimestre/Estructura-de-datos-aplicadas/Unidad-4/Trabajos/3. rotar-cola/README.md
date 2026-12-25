# Rotar una cola

Agrega a la cola circular un método que pasa los primeros elementos al final.

## Objetivo

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Rotar la cola `n` posiciones | [`rotar`](RotarElementosQueue/src/Queue.java#L58) | Cumple parcialmente |

## Cómo funciona

Rotar 2 posiciones es sacar los dos primeros y volver a formarlos al final:

| | Orden de salida |
|---|---|
| Antes | 10, 20, 30, 40, 50 |
| Después de `rotar(2)` | 30, 40, 50, 10, 20 |

El método mueve `head` dentro del arreglo circular en lugar de mover los datos. Cuando la cola está llena y se vacía enseguida, el resultado es el esperado.

## Ejecución

Desde esta carpeta:

```bash
javac -encoding UTF-8 -d out RotarElementosQueue/src/*.java
java -cp out App
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El ejemplo es correcto, pero falla si la cola no está llena o si se sigue usando después.
**Comprobado con:** cola llena, cola a la mitad y nuevas inserciones después de rotar.

### Lo que está bien

- Aprovecha el arreglo circular: con la cola llena no hace falta copiar datos.

### Errores y cómo corregirlos

> **`head` avanza `n` lugares y `tail` solo uno.** [Queue.java](RotarElementosQueue/src/Queue.java#L58), líneas 58 a 61.
> **Por qué está mal:** las dos posiciones dejan de coincidir. Además, si hay lugares vacíos, `head` puede quedar en uno de ellos.
>
> | Caso | Debe salir | Sale |
> |---|---|---|
> | 10, 20, 30 con capacidad 5 y `rotar(1)` | 20, 30, 10 | 20, 30, null |
> | Llena, `rotar(2)`, sale 30 y entra 60 | 40, 50, 10, 20, 60 | 40, 50, 10, 60, 30 |
>
> En el segundo caso se pierde el 20 y se repite el 30.
> **Cómo mejorarlo:** usar las operaciones que ya son correctas.
>
> ```java
> public void rotar(int n) {
>     if (isEmpty()) {
>         return;
>     }
>     for (int i = 0; i < n % itemsNumber; i++) {
>         offer(poll());
>     }
> }
> ```

### Mejoras opcionales

- `@SuppressWarnings("unchecked")` no hace falta en este método, porque no convierte tipos.

## Conceptos para repasar

- [Cola circular](../../Guia%20de%20estudio%20-%20Teoria.md#4-cola-circular)

[Volver a los trabajos](../README.md)
