# Base de datos en RDS

Práctica individual: crear en Amazon RDS la base del [proyecto integrador](../../../../Integradora-I/Proyecto-integrador/README.md), desde MySQL Workbench.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Crear la base en RDS y conectarse desde Workbench | Cumple |
| Crear las tablas | Cumple, son 13 |
| Crear los procedimientos y el trigger | Cumple parcialmente, el trigger falla |

## Resultado

Workbench muestra la conexión y las 13 tablas creadas en el servidor.

![Workbench conectado a RDS con las trece tablas y dos errores al crear el trigger](capturas/tablas-en-rds.webp)

La parte inferior registra lo que pasó con el trigger:

| Paso | Respuesta |
|---|---|
| `CREATE TRIGGER update_after_ventanilla …` | Error 1046. No hay una base seleccionada |
| `USE gestion_citas` | Correcto |
| `CREATE TRIGGER update_after_ventanilla …` | Error 1419. Falta el permiso `SUPER` |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las tablas existen, pero el trigger de auditoría no se creó.
**Comprobado con:** la captura de la práctica. El error 1419 y su solución se reprodujeron en MySQL 8.0.36 con un usuario sin `SUPER`. No se usó un servidor de Amazon.

### Lo que está bien

- Separa los scripts: primero las tablas, después los procedimientos y el trigger.
- Identifica el primer error y lo resuelve con `USE`.

### Errores y cómo corregirlos

> **El trigger no se crea.**
> **Por qué está mal:** RDS guarda un registro de cambios para sus respaldos y no da `SUPER` a nadie. Con esas dos condiciones, MySQL rechaza los triggers. Sin él, `ventanilla_audit` queda siempre vacía y nadie nota la falta.
> **Cómo mejorarlo:** crear un grupo de parámetros en RDS con `log_bin_trust_function_creators` en `1`, asignarlo a la base y volver a crear el trigger.

### Mejoras opcionales

- Empezar el script con `USE gestion_citas;` para evitar el error 1046.
- Comprobar al terminar: `SHOW TRIGGERS;` y `SHOW PROCEDURE STATUS WHERE Db = 'gestion_citas';`.
- Permitir la conexión solo desde tu IP y desde el servidor de la aplicación.
- Crear un usuario para la aplicación, en lugar de usar el maestro.

## Conceptos para repasar

- [Base de datos en RDS](../../Guia%20de%20estudio%20-%20Teoria.md#7-base-de-datos-en-rds)
- [Triggers y procedimientos en RDS](../../Guia%20de%20estudio%20-%20Teoria.md#8-triggers-y-procedimientos-en-rds)
- [Triggers](../../../../Base-de-datos-para-aplicaciones/Unidad-1/Guia%20de%20estudio%20-%20Teoria.md)

[Volver a los trabajos](../README.md)
