# Base de datos

La materia recorre el diseño de una base de datos completa: entender el problema, modelarlo, normalizarlo y construirlo con SQL.

**Cuatrimestre:** 2do
**Tecnologías:** SQL, Oracle Database y MySQL Workbench

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Conceptos básicos y modelo entidad-relación | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Normalización y paso a tablas | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | SQL, transacciones y álgebra relacional | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 1 a 3 | Proyecto integrador | [Tienda de béisbol OBL](Proyecto-integrador/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Conceptos básicos](Unidad-1/Trabajos/1.%20conceptos-basicos/README.md) | Vocabulario de bases de datos | Cumple parcialmente |
| 1 | [Requisitos de negocio](Unidad-1/Trabajos/2.%20requisitos-de-negocio/README.md) | Separar reglas, restricciones, problemas y suposiciones | Cumple parcialmente |
| 1 | [Modelado de una empresa](Unidad-1/Trabajos/3.%20empresa-modelado/README.md) | Del enunciado al modelo lógico | Cumple parcialmente |
| 1 | [Modelado de una tienda de béisbol](Unidad-1/Trabajos/4.%20liga-beisbol-modelado/README.md) | Entidades, atributos, relaciones y diagrama | Cumple parcialmente |
| 2 | [Normalización](Unidad-2/Trabajos/1.%20normalizacion/README.md) | Definición de las tres primeras formas normales | Cumple parcialmente |
| 2 | [Normalización de una base escolar](Unidad-2/Trabajos/2.%20normalizacion-en-equipo/README.md) | Revisar tabla por tabla si cumple hasta 3FN | Cumple parcialmente |
| 2 | [Normalización de una tienda de béisbol](Unidad-2/Trabajos/3.%20liga-beisbol-normalizacion/README.md) | Relaciones, historial, formas normales y paso a tablas | Cumple parcialmente |
| 3 | [Investigación sobre SQL](Unidad-3/Trabajos/1.%20investigacion-sql/README.md) | SGBD, DDL, DML y primeras consultas | Cumple parcialmente |
| 3 | [Empresa: DDL y DML](Unidad-3/Trabajos/2.%20empresa-ddl-dml/README.md) | Crear tablas, restricciones y datos | Cumple parcialmente |
| 3 | [Tienda de béisbol: DDL y DML](Unidad-3/Trabajos/3.%20liga-beisbol-ddl-dml/README.md) | Insertar, actualizar y borrar | Cumple parcialmente |
| 3 | [Investigación de SELECT](Unidad-3/Trabajos/4.%20investigacion-select/README.md) | Cláusulas y operadores de consulta | Cumple parcialmente |
| 3 | [Álgebra relacional](Unidad-3/Trabajos/5.%20algebra-relacional/README.md) | Consultas con `JOIN` | Cumple parcialmente |
| 1 a 3 | [Tienda de béisbol OBL](Proyecto-integrador/README.md) | Estructura, datos y 34 consultas | Cumple parcialmente |

## Cómo ejecutar los scripts

Los scripts usan el dialecto de Oracle: `VARCHAR2`, `NUMBER`, `SYSDATE`. No funcionan en MySQL sin cambios.

1. Abre una conexión a Oracle Database en [SQL Developer](https://www.oracle.com/database/sqldeveloper/), en su versión web o en SQL*Plus.
2. Pon la sesión en español. Las fechas de los datos usan meses abreviados, como `ENE` y `AGO`:

   ```sql
   ALTER SESSION SET NLS_DATE_FORMAT = 'DD/MON/YYYY' NLS_DATE_LANGUAGE = 'SPANISH';
   ```

3. Ejecuta el archivo como script. Cada README indica el orden y qué errores son normales.

Los scripts principales empiezan borrando sus propias tablas. Usa un esquema de pruebas.
