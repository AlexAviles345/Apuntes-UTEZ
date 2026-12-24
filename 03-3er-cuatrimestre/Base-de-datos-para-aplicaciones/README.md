# Base de datos para aplicaciones

Continúa lo visto en [Base de datos](../../02-2do-cuatrimestre/Base-de-datos/README.md): consultas que resumen información, código guardado dentro de la base, varios usuarios al mismo tiempo, permisos y administración.

**Cuatrimestre:** 3ro
**Tecnologías:** MySQL 8.0, SQL Server, MySQL Workbench y Power BI

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Índices, vistas, subconsultas, procedimientos y triggers | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) · [Examen](Unidad-1/Examenes/1.%20consultas-y-procedimientos/README.md) |
| 2 | Transacciones y niveles de aislamiento | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Seguridad, usuarios y permisos | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajo](Unidad-3/Trabajos/1.%20permisos/README.md) |
| 4 | Administración, respaldos y tableros | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-4/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Consultas de repaso](Unidad-1/Trabajos/1.%20consultas-de-repaso/README.md) | Agregación, filtros y `JOIN` | Cumple parcialmente |
| 1 | [Cursos: del modelo a las tablas](Unidad-1/Trabajos/2.%20cursos-modelado/README.md) | Relación de muchos a muchos | Cumple parcialmente |
| 1 | [Mascotas y dueños](Unidad-1/Trabajos/3.%20mascotas/README.md) | Tipos de `JOIN` | Cumple parcialmente |
| 1 | [Investigación: índices y vistas](Unidad-1/Trabajos/4.%20investigacion-indices-y-vistas/README.md) | Conceptos y tipos | Cumple |
| 1 | [Índices](Unidad-1/Trabajos/5.%20indices/README.md) | Simples y compuestos | Cumple |
| 1 | [Vistas](Unidad-1/Trabajos/6.%20vistas/README.md) | Crear, cambiar y borrar | Cumple parcialmente |
| 1 | [Subconsultas](Unidad-1/Trabajos/7.%20subconsultas/README.md) | Diez preguntas sobre Sakila | Cumple parcialmente |
| 1 | [Procedimientos almacenados](Unidad-1/Trabajos/8.%20procedimientos-almacenados/README.md) | Parámetros `IN` y `OUT` | Cumple parcialmente |
| 1 | [Procedimientos con condiciones](Unidad-1/Trabajos/9.%20procedimientos-con-condiciones/README.md) | `IF` y `ELSE` | Cumple parcialmente |
| 1 | [Procedimientos con fechas](Unidad-1/Trabajos/10.%20procedimientos-con-fechas/README.md) | `DATEDIFF` | Cumple parcialmente |
| 1 | [Investigación: triggers](Unidad-1/Trabajos/11.%20investigacion-triggers/README.md) | Definición, usos y sintaxis | Cumple parcialmente |
| 1 | [Triggers de auditoría](Unidad-1/Trabajos/12.%20triggers/README.md) | `OLD` y `NEW` | Cumple parcialmente |
| 1 | [Ejercicios de repaso](Unidad-1/Trabajos/13.%20ejercicios-de-repaso/README.md) | Todo lo de la unidad | Cumple parcialmente |
| 1 | [Examen](Unidad-1/Examenes/1.%20consultas-y-procedimientos/README.md) | Vista, consultas y procedimiento | Cumple |
| 2 | [Investigación: transacciones](Unidad-2/Trabajos/1.%20investigacion-transacciones/README.md) | Concepto y ACID | Cumple parcialmente |
| 2 | [Transacciones](Unidad-2/Trabajos/2.%20transacciones/README.md) | `COMMIT` y `ROLLBACK` | Cumple parcialmente |
| 2 | [Investigación: niveles de aislamiento](Unidad-2/Trabajos/3.%20investigacion-niveles-de-aislamiento/README.md) | Consistencia y concurrencia | Cumple |
| 2 | [Niveles de aislamiento](Unidad-2/Trabajos/4.%20niveles-de-aislamiento/README.md) | Dos sesiones a la vez | Cumple parcialmente |
| 3 | [Permisos con GRANT](Unidad-3/Trabajos/1.%20permisos/README.md) | Usuarios y permisos | Cumple parcialmente |
| 4 | [Administración de bases de datos](Unidad-4/Trabajos/1.%20administracion-de-bd/README.md) | Tareas de un DBA | Cumple |
| 4 | [Tablero de Sakila en Power BI](Unidad-4/Trabajos/2.%20tablero-sakila/README.md) | Visualizar datos | Cumple parcialmente |

## Cómo ejecutar los scripts

**1. Instala Sakila.** Es la base de ejemplo de MySQL y la usan casi todos los trabajos. Descárgala de la [página oficial](https://dev.mysql.com/doc/index-other.html) y ejecuta sus dos archivos, en este orden:

```sql
SOURCE sakila-schema.sql;
SOURCE sakila-data.sql;
```

**2. Selecciona la base.** Algunos scripts no lo hacen. Antes de ejecutarlos escribe `USE sakila;`.

**3. Vuelve a instalarla entre un trabajo y otro.** Varios borran filas, agregan triggers o repiten nombres de procedimientos. Con una copia nueva se obtienen los resultados descritos.

| Archivos | Se probaron con |
|---|---|
| MySQL | MySQL 8.0.36 |
| Los que terminan en `sqlserver.sql` | Solo se revisó el código. Hace falta SQL Server y su versión de Sakila |

Los nombres, las direcciones y las contraseñas de los scripts son inventados.
