# Transacciones

Dos operaciones que deben guardarse completas o no guardarse: un alquiler con su pago, y un cliente nuevo con su primer alquiler.

## Objetivo

| Requisito | Estado |
|---|---|
| Insertar un alquiler del cliente 1 y su pago de 4.00 en una transacción | No cumple |
| Usar el identificador generado para el pago | Cumple |
| Crear un cliente y provocar un error con una copia inexistente | Cumple |
| Deshacer los cambios después del error | Cumple |
| Repetir con una copia que existe y confirmar | Cumple parcialmente |

## Cómo funciona

```mermaid
sequenceDiagram
    participant S as Script
    participant D as Base de datos
    S->>D: START TRANSACTION
    S->>D: INSERT customer
    S->>D: INSERT rental con la copia 5000
    D-->>S: Error, no existe
    S->>D: ROLLBACK
    Note over D: El cliente tampoco se guarda
```

`LAST_INSERT_ID()` devuelve el número que la base generó en el `INSERT` anterior. Así, el pago queda unido al alquiler correcto.

## Ejecución

[transacciones.sql](transacciones.sql) se ejecuta **por partes**, no completo: contiene errores provocados a propósito y un `ROLLBACK` seguido de `COMMIT`. Usa una copia nueva de Sakila.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La idea de deshacer está bien aplicada. La primera transacción nunca se guarda y la última no está protegida.
**Comprobado con:** ejecución por partes en MySQL 8.0.36, revisando las tablas después de cada `ROLLBACK`.

### Lo que está bien

- Guarda el identificador en una variable antes del siguiente `INSERT`.
- Comprueba el caso de error y no solo el que funciona.

### Errores y cómo corregirlos

> **La segunda parte no es una transacción.** [transacciones.sql](transacciones.sql), líneas 57 a 65.
> **Por qué está mal:** después del `ROLLBACK` falta otro `START TRANSACTION`. Cada `INSERT` se guarda por separado y el `COMMIT` final no hace nada. Si el alquiler falla, el cliente se queda guardado sin él.
> **Cómo mejorarlo:** escribir `START TRANSACTION;` antes de la línea 57.

> **El pago usa otro cliente y otra cantidad.** [transacciones.sql](transacciones.sql), línea 16.
> **Por qué está mal:** se pidió el cliente 1 y 4.00. El script usa el 999, que no existe, y 5.99. Responde `ERROR 1452` por la llave foránea. Sirve para probar el error, pero falta la versión correcta.
> **Cómo mejorarlo:** `VALUES (1, 1, @rental_id, 4.00, NOW());` y terminar con `COMMIT`.

> **El nombre del trigger tiene una errata.** [transacciones.sql](transacciones.sql), línea 25.
> **Por qué está mal:** dice `after_rental_intsert` y responde `ERROR 1360`. El trigger `after_rental_insert` sigue activo. Si antes se ejecutó la práctica de [triggers](../../../Unidad-1/Trabajos/12.%20triggers/README.md), impide registrar cualquier alquiler.
> **Cómo mejorarlo:** `DROP TRIGGER IF EXISTS after_rental_insert;`

> **El `ROLLBACK` depende de que alguien lo ejecute.**
> **Por qué está mal:** en un programa nadie está mirando la pantalla. Si el script continúa después del error y llega a `COMMIT`, guarda la mitad.
> **Cómo mejorarlo:** un procedimiento que deshaga solo, como `registrar_alquiler`, en [Transacciones con control de errores](../../Guia%20de%20estudio%20-%20Teoria.md#4-transacciones-con-control-de-errores).

## Conceptos para repasar

- [Instrucciones](../../Guia%20de%20estudio%20-%20Teoria.md#3-instrucciones)
- [Transacciones con control de errores](../../Guia%20de%20estudio%20-%20Teoria.md#4-transacciones-con-control-de-errores)

[Volver a los trabajos](../README.md)
