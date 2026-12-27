# Strategy: pagos

Una tienda cobra con Oxxo, tarjeta o transferencia, y cambia de método sin modificar el resto del programa.

## Objetivo

Practicar el patrón [Strategy](../../Guia%20de%20estudio%20-%20Teoria.md#strategy). El objetivo se deduce del código.

| Requisito | Dónde | Estado |
|---|---|---|
| Interfaz común de pago | `StrategyMetodoPago` | Cumple |
| Tres métodos de pago | `StrategyOxxo`, `StrategyTarjeta`, `StrategyTransferencia` | Cumple |
| Cambiar de método al ejecutar | `ContextoPago.cambiarMetodoPago()` | Cumple |

## Cómo funciona

```mermaid
classDiagram
    class StrategyMetodoPago {
        <<interface>>
        +pagar(Double cantidad) boolean
    }
    ContextoPago o-- StrategyMetodoPago
    StrategyMetodoPago <|.. StrategyOxxo
    StrategyMetodoPago <|.. StrategyTarjeta
    StrategyMetodoPago <|.. StrategyTransferencia
    Tienda ..> ContextoPago
```

`ContextoPago` guarda el método elegido y le pasa el cobro. No sabe cuál es ni cómo funciona. Sin el patrón habría un `if` por cada método.

## Ejecución

```bash
cd StrategyPagos/src
javac -encoding UTF-8 -d ../out *.java
java -cp ../out Tienda
```

```text
Se ha pagado $30.0 a traves de Oxxo
Numero aleatorio 1: 57
Numero aleatorio 2: 93
Se ha pagado $200.0 con tarjeta de credito
Se ha pagado $500.0 por medio de transferencia bancaria
```

Los números aleatorios representan la referencia de pago y cambian cada vez. El programa no cobra: solo muestra mensajes.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** Java 21, con los tres métodos, una cantidad negativa y un método nulo.

### Lo que está bien

- Para agregar otro método de pago basta una clase nueva. `ContextoPago` no se toca.
- El método se puede cambiar en cualquier momento, como cuando un cliente elige otra opción.

### Errores y cómo corregirlos

> **Acepta cobrar cantidades negativas.** [ContextoPago.java](StrategyPagos/src/ContextoPago.java#L13-L15), líneas 13 a 15.
> **Por qué está mal:** `pagar(-50.0)` muestra que se pagó y devuelve `true`. Un cobro negativo equivale a dar dinero.
> **Cómo mejorarlo:** revisar la cantidad en `ContextoPago`, para que valga con cualquier método:
>
> ```java
> public boolean pagar(Double cantidad) {
>     if (cantidad == null || cantidad <= 0) {
>         return false;
>     }
>     return estrategia.pagar(cantidad);
> }
> ```

> **Se puede quedar sin método de pago.** [ContextoPago.java](StrategyPagos/src/ContextoPago.java#L4-L11), líneas 4 a 11.
> **Por qué está mal:** acepta `null` y falla después, al cobrar, con `NullPointerException`.
> **Cómo mejorarlo:** rechazarlo desde el principio con `Objects.requireNonNull(estrategia, "Elige un método de pago")`.

### Mejoras opcionales

- Usar el resultado de `pagar()`. Ahora siempre es `true` y `Tienda` no lo revisa.
- Usar `BigDecimal` para el dinero: `double` tiene errores de redondeo.
- Declarar `estrategia` como `private`.
- Generar una referencia real para Oxxo con un texto que la explique, en lugar de «Numero aleatorio».

## Conceptos para repasar

- Contexto y estrategia
- Composición en lugar de herencia
- `BigDecimal` para cantidades de dinero

[Volver a los trabajos](../README.md)
