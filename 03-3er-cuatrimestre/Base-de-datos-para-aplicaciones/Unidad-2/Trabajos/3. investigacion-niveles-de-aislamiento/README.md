# Investigación: consistencia y niveles de aislamiento

Investigación individual sobre qué ve una transacción cuando otra cambia los mismos datos.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Concepto de consistencia | Cumple |
| Niveles de aislamiento | Cumple |
| Ejemplo de un nivel | Cumple parcialmente |

## Consistencia

Una transacción debe llevar la base de un estado válido a otro válido. Se respetan todas las reglas definidas. Por ejemplo, si una columna es llave primaria, ninguna transacción puede dejar dos filas con el mismo valor.

## Niveles

De menor a mayor protección:

| Nivel | Qué permite o evita | Costo |
|---|---|---|
| **Read uncommitted** | Lee cambios sin confirmar. Puede haber lecturas sucias, no repetibles y fantasma | El más rápido |
| **Read committed** | Solo lee lo confirmado. Evita las sucias. Es el normal en SQL Server | Bajo |
| **Read committed snapshot** | Como el anterior, pero en vez de esperar lee la versión previa de la fila | Guarda versiones |
| **Repeatable read** | Lo que ya se leyó no cambia. Puede haber fantasmas | Más bloqueos |
| **Snapshot** | Lee los datos como estaban al inicio | Guarda versiones. Dos escrituras pueden chocar |
| **Serializable** | Evita los tres problemas | El más lento, con más esperas |

## Ejemplo

En SQL Server:

```sql
SET TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;
BEGIN TRANSACTION;
SELECT * FROM cuentas;
COMMIT;
```

En MySQL se escribe `START TRANSACTION` en lugar de `BEGIN TRANSACTION`.

## Revisión del trabajo

**Resultado:** Cumple. Los conceptos son correctos para SQL Server.
**Comprobado con:** comparación con la documentación de SQL Server y de MySQL, y prueba de los cuatro niveles de MySQL con dos sesiones.

### Lo que está bien

- Explica la consistencia con una regla concreta.
- Incluye los niveles basados en versiones, que muchas explicaciones omiten.

### Errores y cómo corregirlos

> **El ejemplo no muestra el problema.**
> **Por qué está mal:** contiene una sola sesión. Una lectura sucia necesita dos: una que cambie sin confirmar y otra que lea.
> **Cómo mejorarlo:** escribir los pasos de ambas. Están en la práctica de [Niveles de aislamiento](../4.%20niveles-de-aislamiento/README.md).

### Mejoras opcionales

- La materia usa MySQL, donde cambia lo siguiente: el nivel normal es `REPEATABLE READ`, y ese nivel tampoco muestra filas fantasma en una consulta común.
- Una frase habla de una «pasarela de objetos predeterminada», que pertenece a otro producto y no aplica aquí.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Concurrencia y sus problemas](../../Guia%20de%20estudio%20-%20Teoria.md#5-concurrencia-y-sus-problemas)
- [Niveles de aislamiento](../../Guia%20de%20estudio%20-%20Teoria.md#6-niveles-de-aislamiento)

[Volver a los trabajos](../README.md)
