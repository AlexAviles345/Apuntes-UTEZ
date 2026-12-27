# Códigos HTTP, errores de SQL y auditoría

Investigación sobre qué debe responder una API, cómo se atrapan los errores de la base y cómo guardar el historial de cambios.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Explicar los códigos de estado HTTP | [Códigos de estado](#códigos-de-estado) | Cumple parcialmente |
| Explicar el manejo de excepciones de SQL | [Errores de SQL](#errores-de-sql) | Cumple parcialmente |
| Describir los datos de una tabla auditable | [Auditoría](#auditoría) | No cumple |
| Describir tablas genéricas de auditoría | [Auditoría](#auditoría), [auditoria.sql](auditoria.sql) | Cumple |

`auditoria.sql` no formaba parte de la entrega. Se agregó para poder probar la idea.

## Contenido de la investigación

### Códigos de estado

| Familia | Significado |
|---|---|
| 1xx | Información |
| 2xx | Salió bien |
| 3xx | Hay que ir a otra dirección |
| 4xx | El error es de quien pide |
| 5xx | El error es del servidor |

La investigación describe 200, 204, 400, 403, 404, 405, 409, 412, 413, 415, 500, 501, 503 y 505. La [tabla corregida](../../Guia%20de%20estudio%20-%20Teoria.md#6-responder-errores-sin-dar-pistas) está en la guía.

### Errores de SQL

En Java, casi todos los métodos de JDBC pueden lanzar `SQLException`. Es una excepción **comprobada**: el compilador obliga a atraparla o declararla.

### Auditoría

Un registro genérico usa dos tablas:

| Tabla | Qué guarda |
|---|---|
| **Encabezado** | Fecha, tabla, fila, usuario y operación |
| **Detalle** | Columna, valor anterior y valor nuevo |

## Ejecución

El archivo crea la base `ejemplo_auditoria`. **Si ya existe una con ese nombre, la borra.**

```bash
mysql -u root -p -t < auditoria.sql
```

En PowerShell no funciona `<`. Usa `cmd /c "mysql -u root -p -t < auditoria.sql"` o ábrelo en MySQL Workbench.

Resultado esperado:

```text
| fecha                   | usuario | operacion | tabla    | fila | columna | valor_anterior | valor_nuevo |
| 2026-12-26 16:19:53.532 | luis    | UPDATE    | producto | 1    | precio  | 450.00         | 399.00      |
```

Solo hay una fila aunque se hicieron dos cambios: el segundo guardó el mismo precio y el disparador no lo registra.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La parte de tablas genéricas es correcta; la de tabla auditable responde otra pregunta.
**Comprobado con:** lectura completa, `auditoria.sql` en MySQL 8.0 y un programa de Java que provocó cada error de SQL.

### Lo que está bien

- Incluye códigos poco conocidos y útiles, como 409, 412 y 415.
- Explica bien la separación entre encabezado y detalle.
- Cita de dónde sale cada parte.

### Errores y cómo corregirlos

> **Confunde 403 con 401.**
> **Por qué está mal:** dice que 403 se usa cuando falta autenticarse. Ese caso es **401**. La descripción venía de un producto específico que no sigue la regla general.
> **Cómo mejorarlo:** 401 si no se sabe quién eres; 403 si se sabe, pero no tienes permiso.

> **Describe reglas de un servicio en la nube en lugar de una tabla auditable.**
> **Por qué está mal:** `Op_result` y los comodines son opciones de un complemento de auditoría para MySQL administrado. No son columnas de una tabla. Además, la referencia aparece con el nombre de otra empresa.
> **Cómo mejorarlo:** describir las columnas de control: `creado_en`, `creado_por`, `modificado_en`, `modificado_por` y `eliminado_en`. Están en [auditoria.sql](auditoria.sql#L9-L18), líneas 9 a 18.

> **La parte de excepciones se queda en la definición.**
> **Por qué está mal:** no dice cómo distinguir un error de otro ni qué responder.
> **Cómo mejorarlo:** explicar `getSQLState()`, `getErrorCode()` y `getNextException()`, con su [relación con HTTP](../../Guia%20de%20estudio%20-%20Teoria.md#de-un-error-de-la-base-a-una-respuesta).

Un detalle que se encontró al probar: `SQLIntegrityConstraintViolationException` atrapa valores repetidos, nulos y llaves foráneas, pero **no** un `CHECK`. MySQL lo envía como `SQLException` con código 3819, así que hay que revisarlo aparte.

### Mejoras opcionales

- Agregar disparadores para `INSERT` y `DELETE`.
- Quitar a la cuenta de la aplicación el permiso de `UPDATE` y `DELETE` sobre las tablas de auditoría.

## Conceptos para repasar

- [Responder errores sin dar pistas](../../Guia%20de%20estudio%20-%20Teoria.md#6-responder-errores-sin-dar-pistas)
- [Tablas que se pueden auditar](../../Guia%20de%20estudio%20-%20Teoria.md#7-tablas-que-se-pueden-auditar)

[Volver a los trabajos](../README.md)
