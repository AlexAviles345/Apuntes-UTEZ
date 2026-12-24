# Investigación: transacciones

Investigación individual sobre qué es una transacción, sus propiedades y los comandos que la controlan.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Concepto de transacción | Cumple parcialmente, está incompleto |
| Propiedades ACID | Cumple |
| Comandos de control | Cumple |

## Qué es una transacción

Es una unidad de trabajo que se ejecuta de forma ordenada y separada de las demás. Normalmente representa un cambio en la base de datos y busca dos cosas:

1. Que la base se recupere sin datos a medias si algo falla.
2. Que varios programas la usen al mismo tiempo sin estorbarse.

| Propiedad | Qué asegura |
|---|---|
| Atomicidad | Se completan todas las operaciones o ninguna |
| Consistencia | La base pasa de un estado válido a otro válido |
| Aislamiento | Las transacciones no se afectan entre sí |
| Durabilidad | Lo confirmado permanece aunque falle el sistema |

| Comando | Qué hace |
|---|---|
| `COMMIT` | Guarda los cambios |
| `ROLLBACK` | Deshace los cambios |
| `SAVEPOINT` | Marca un punto al que se puede regresar |

Aplican a `INSERT`, `UPDATE` y `DELETE`. En MySQL, crear o vaciar una tabla se guarda solo y no se puede deshacer.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las propiedades y los comandos son correctos. La definición quedó sin terminar.
**Comprobado con:** lectura del contenido, y prueba de `SAVEPOINT` y de la confirmación automática de `CREATE TABLE` en MySQL 8.0.36.

### Lo que está bien

- Advierte que las instrucciones que crean o vacían tablas se guardan solas. Es un detalle que causa muchos errores.

### Errores y cómo corregirlos

> **Anuncia dos objetivos y no los escribe.**
> **Por qué está mal:** el texto dice «tienen dos objetivos principales:» y sigue un espacio vacío.
> **Cómo mejorarlo:** agregar la recuperación ante fallos y el trabajo simultáneo, como arriba.

> **La consistencia está definida de forma vaga.**
> **Por qué está mal:** «que la base cambie estados en una transacción exitosa» no dice qué se protege.
> **Cómo mejorarlo:** explicar que se respetan las reglas definidas, como llaves foráneas y valores únicos.

### Mejoras opcionales

- Falta `START TRANSACTION`, el comando con el que empieza todo, y un ejemplo.
- La confirmación automática depende del gestor. En SQL Server, `CREATE TABLE` sí se puede deshacer.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Propiedades ACID](../../Guia%20de%20estudio%20-%20Teoria.md#2-propiedades-acid)
- [Instrucciones](../../Guia%20de%20estudio%20-%20Teoria.md#3-instrucciones)

[Volver a los trabajos](../README.md)
