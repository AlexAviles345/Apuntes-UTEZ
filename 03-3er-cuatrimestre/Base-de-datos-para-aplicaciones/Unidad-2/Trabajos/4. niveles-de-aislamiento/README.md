# Niveles de aislamiento

Práctica con dos usuarios conectados al mismo tiempo para provocar los tres problemas de concurrencia y ver qué nivel evita cada uno.

## Objetivo

| Requisito | Estado |
|---|---|
| Provocar una lectura sucia | Cumple parcialmente |
| Provocar una lectura no repetible | No cumple |
| Provocar una lectura fantasma | No cumple |
| Evitarlas con `READ COMMITTED`, `REPEATABLE READ` y `SERIALIZABLE` | Cumple parcialmente |
| Resolver los cinco ejercicios de repaso | Cumple parcialmente |

## Cómo funciona

Cada prueba tiene dos archivos: uno para `root`, que modifica, y otro para un usuario que solo puede leer.

| Carpeta | Contenido |
|---|---|
| [1-primeras-pruebas](1-primeras-pruebas) | Lectura no repetible y sucia |
| [2-sucia-y-fantasma](2-sucia-y-fantasma) | Lectura sucia y fantasma |
| [3-niveles](3-niveles) | Un nivel para evitar cada problema |
| [4-ejercicios-de-repaso](4-ejercicios-de-repaso) | Cinco ejercicios con otras tablas |

**Lectura sucia, paso a paso**

| Paso | root | usuario2 |
|---|---|---|
| 1 | | `SET SESSION TRANSACTION ISOLATION LEVEL READ UNCOMMITTED;` |
| 2 | `START TRANSACTION;` | `START TRANSACTION;` |
| 3 | `UPDATE payment SET amount = 20 WHERE payment_id = 1;` | |
| 4 | | `SELECT amount FROM payment WHERE payment_id = 1;` → **20.00** |
| 5 | `ROLLBACK;` | |
| 6 | | El mismo `SELECT` → **2.99** |

El usuario leyó un 20.00 que nunca se guardó.

**Resultados de cada nivel**

| Nivel de quien lee | Sucia | No repetible | Fantasma |
|---|---|---|---|
| `READ UNCOMMITTED` | Sí | Sí | Sí |
| `READ COMMITTED` | No | Sí | Sí |
| `REPEATABLE READ` | No | No | No, en una consulta común |
| `SERIALIZABLE` | No | No | No. La otra sesión espera |

## Ejecución

1. Crea el usuario de lectura como administrador:

   ```sql
   CREATE USER 'usuario2'@'localhost' IDENTIFIED BY '<escribe-una-contraseña>';
   GRANT SELECT ON sakila.* TO 'usuario2'@'localhost';
   ```

2. Abre dos conexiones en MySQL Workbench, una por usuario.
3. Ejecuta **línea por línea**, alternando las ventanas. Si se ejecuta un archivo completo no se ve nada.

Los ejercicios de repaso están divididos por **transacción** y no por usuario. El comentario de cada paso indica quién lo ejecuta: 🤖 es `root` y 🙍 es el usuario de lectura.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las instrucciones son las adecuadas, pero en varias pruebas el nivel configurado impide ver el problema que se busca.
**Comprobado con:** dos sesiones simultáneas en MySQL 8.0.36, con los cuatro niveles.

### Lo que está bien

- El segundo usuario solo tiene permiso de lectura, lo que evita cambios por accidente.
- Regresa los datos a su valor original después de cada prueba.
- Practica con tablas distintas en los ejercicios de repaso.

### Errores y cómo corregirlos

> **La lectura no repetible y la fantasma no aparecen.** Archivos `lectura-no-repetible` de [1-primeras-pruebas](1-primeras-pruebas) y `lectura-fantasma` de [2-sucia-y-fantasma](2-sucia-y-fantasma) y [3-niveles](3-niveles).
> **Por qué está mal:** no cambian el nivel. MySQL usa `REPEATABLE READ`, que ya las evita. La segunda lectura da lo mismo que la primera. Solo se verían si antes quedó activo el `SET GLOBAL` de otro archivo.
> **Cómo mejorarlo:** ejecutar en la sesión que lee: `SET SESSION TRANSACTION ISOLATION LEVEL READ COMMITTED;`

> **El cambio de nivel llega tarde.** [lectura-sucia-root.sql](1-primeras-pruebas/lectura-sucia-root.sql), línea 11, y [lectura-sucia-root.sql](2-sucia-y-fantasma/lectura-sucia-root.sql), línea 12.
> **Por qué está mal:** `SET GLOBAL` solo afecta a las conexiones nuevas. El usuario que ya estaba conectado sigue con el nivel anterior y no ve la lectura sucia. Además, queda activo para todo el servidor.
> **Cómo mejorarlo:** `SET SESSION`, en la ventana del usuario que lee.

> **Confirma antes de tiempo.** [lectura-sucia-root.sql](1-primeras-pruebas/lectura-sucia-root.sql), línea 6.
> **Por qué está mal:** con `COMMIT` el dato queda guardado y leerlo es normal. Una lectura sucia ocurre **antes** de confirmar. El `ROLLBACK` de la línea 9 ya no deshace nada.
> **Cómo mejorarlo:** quitar el `COMMIT` y usar la versión de la segunda carpeta.

> **La prueba de `SERIALIZABLE` consulta otras filas.** [serializable-usuario2.sql](3-niveles/serializable-usuario2.sql), línea 5.
> **Por qué está mal:** cuenta por `inventory_id = 1` y la otra prueba cuenta por `customer_id = 1`. No se pueden comparar los dos resultados.
> **Cómo mejorarlo:** usar la misma consulta en ambas.

> **Los ejercicios 1, 2 y 3 no muestran el problema.** [ejercicios-root.sql](4-ejercicios-de-repaso/ejercicios-root.sql), líneas 10, 27 y 42.
> **Por qué está mal:** es el mismo motivo: usan el nivel normal de MySQL.
> **Cómo mejorarlo:** `READ UNCOMMITTED` en el primero y `READ COMMITTED` en los otros dos.

### Mejoras opcionales

- Anotar el resultado de cada paso como comentario. Solo tres archivos lo hacen, y sin eso no se sabe si la prueba funcionó.
- En el conteo de ciudades, `HAVING country_id = 1` puede ser `WHERE`, y no hace falta el `JOIN`.

## Conceptos para repasar

- [Concurrencia y sus problemas](../../Guia%20de%20estudio%20-%20Teoria.md#5-concurrencia-y-sus-problemas)
- [Niveles de aislamiento](../../Guia%20de%20estudio%20-%20Teoria.md#6-niveles-de-aislamiento)
- [Bloqueos](../../Guia%20de%20estudio%20-%20Teoria.md#7-bloqueos)

[Volver a los trabajos](../README.md)
