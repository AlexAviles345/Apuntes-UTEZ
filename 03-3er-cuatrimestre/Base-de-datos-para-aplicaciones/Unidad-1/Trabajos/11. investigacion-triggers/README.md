# Investigación: triggers

Investigación individual sobre qué es un trigger, para qué sirve y cómo se escribe en MySQL.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Definición | Cumple |
| Usos | Cumple |
| Sintaxis | Cumple parcialmente |

## Qué es

Un trigger, o disparador, es una regla asociada a una tabla. Ejecuta una serie de instrucciones cuando ocurre un evento en ella: `INSERT`, `UPDATE` o `DELETE`.

**Para qué se usa**

- Validar lo que una restricción no puede revisar.
- Aplicar reglas del negocio.
- Registrar los cambios de una tabla en otra, llamada bitácora o *log*.

## Sintaxis

```sql
CREATE
    [DEFINER = usuario]
    TRIGGER nombre
    {BEFORE | AFTER} {INSERT | UPDATE | DELETE}
    ON tabla FOR EACH ROW
    [{FOLLOWS | PRECEDES} otro_trigger]
    instrucciones
```

| Parte | Significado |
|---|---|
| `DEFINER` | Cuenta con cuyos permisos se ejecuta. Si no se indica, la de quien lo crea |
| `BEFORE` o `AFTER` | Antes o después del cambio |
| `FOR EACH ROW` | Se ejecuta una vez por cada fila afectada |
| `FOLLOWS` o `PRECEDES` | Orden respecto a otro trigger de la misma tabla y evento. Sin esto, se ejecutan en el orden en que se crearon |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Explica bien el concepto y los usos. La sintaxis tiene una palabra equivocada y le falta un ejemplo.
**Comprobado con:** comparación con la documentación de MySQL 8.0.

### Lo que está bien

- Menciona la bitácora de cambios, que es el uso más común.
- Explica cada parte de la sintaxis por separado.

### Errores y cómo corregirlos

> **La palabra para ejecutar antes no existe.**
> **Por qué está mal:** escribe `PRECEDE`. MySQL marca error de sintaxis.
> **Cómo mejorarlo:** `PRECEDES`. Va seguida del nombre del **otro** trigger.

> **Faltan `OLD` y `NEW`.**
> **Por qué está mal:** sin ellos no se puede leer el valor anterior ni el nuevo, que es la base de cualquier auditoría.
> **Cómo mejorarlo:** agregar qué contiene cada uno en cada evento. La tabla está en [Triggers](../../Guia%20de%20estudio%20-%20Teoria.md#8-triggers).

### Mejoras opcionales

- Un ejemplo completo. Hay tres en la práctica de [Triggers](../12.%20triggers/README.md).
- Mencionar la desventaja: se ejecutan sin que se note, y un error puede ser difícil de localizar.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Triggers](../../Guia%20de%20estudio%20-%20Teoria.md#8-triggers)

[Volver a los trabajos](../README.md)
