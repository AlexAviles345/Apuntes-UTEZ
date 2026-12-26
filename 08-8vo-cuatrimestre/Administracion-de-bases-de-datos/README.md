# Administración de bases de datos

La materia enseña a cuidar una base de datos que ya está en uso: respaldarla, recuperarla, automatizar tareas, controlar el acceso, mantenerla rápida, vigilarla y revisar que sus datos sean correctos.

**Cuatrimestre:** 8vo
**Tecnologías:** MySQL, MongoDB, Node.js, archivos por lotes de Windows, Prometheus y Grafana

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Bases relacionales: copias, eventos, exportación, permisos, índices y monitoreo | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Lo mismo en bases no relacionales, con MongoDB | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Calidad de datos | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-3/Trabajos/README.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Base de datos de una biblioteca](Unidad-1/Trabajos/1.%20base-de-datos-biblioteca/README.md) | Tablas y relaciones | Cumple parcialmente |
| 1 | [Copias de seguridad](Unidad-1/Trabajos/2.%20copias-de-seguridad/README.md) | Completa, incremental y diferencial | Cumple parcialmente |
| 1 | [Respaldo de un restaurante](Unidad-1/Trabajos/3.%20respaldo-de-un-restaurante/README.md) | Estrategia de respaldo | Cumple parcialmente |
| 1 | [Tareas automáticas](Unidad-1/Trabajos/4.%20tareas-automaticas/README.md) | Archivos `.bat` y eventos | Cumple parcialmente |
| 1 | [Exportación e importación](Unidad-1/Trabajos/5.%20exportacion-e-importacion/README.md) | CSV y JSON | Cumple parcialmente |
| 1 | [Optimización de índices](Unidad-1/Trabajos/6.%20optimizacion-de-indices/README.md) | Cardinalidad y fragmentación | Cumple parcialmente |
| 1 | [Tablero de monitoreo](Unidad-1/Trabajos/7.%20tablero-de-monitoreo/README.md) | Grafana con MySQL | Cumple parcialmente |
| 2 | [Migración a MongoDB](Unidad-2/Trabajos/1.%20migracion-a-mongodb/README.md) | De MySQL a MongoDB | Cumple parcialmente |
| 2 | [Copias en MongoDB](Unidad-2/Trabajos/2.%20copias-de-seguridad-en-mongodb/README.md) | `mongodump` y oplog | Cumple parcialmente |
| 2 | [Tareas automáticas en MongoDB](Unidad-2/Trabajos/3.%20tareas-automaticas-en-mongodb/README.md) | Archivos `.bat` | Cumple parcialmente |
| 2 | [Exportación e importación en MongoDB](Unidad-2/Trabajos/4.%20exportacion-e-importacion-en-mongodb/README.md) | Compass y comandos | Cumple parcialmente |
| 2 | [Clínica](Unidad-2/Trabajos/5.%20clinica/README.md) | Toda la unidad | Cumple parcialmente |
| 2 | [Tableros de MongoDB](Unidad-2/Trabajos/6.%20tablero-de-monitoreo-de-mongodb/README.md) | Prometheus y Grafana | Cumple parcialmente |
| 3 | [Auditoría de una empresa](Unidad-3/Trabajos/1.%20auditoria-de-una-empresa/README.md) | Duplicados y reglas de negocio | Cumple parcialmente |
| 3 | [Auditoría de un hospital](Unidad-3/Trabajos/2.%20auditoria-de-un-hospital/README.md) | Criterios de calidad | Cumple parcialmente |

## Para empezar

| Necesitas | Para qué |
|---|---|
| [MySQL 8.0](https://dev.mysql.com/downloads/) y [MySQL Workbench](https://dev.mysql.com/downloads/workbench/) | Unidades 1 y 3 |
| [MongoDB](https://www.mongodb.com/try/download/community), [mongosh](https://www.mongodb.com/try/download/shell) y sus [herramientas](https://www.mongodb.com/try/download/database-tools) | Unidad 2 |
| [Node.js](https://nodejs.org/) 20.6 o posterior | Migración a MongoDB |

Practica siempre con una base de prueba. Varios ejercicios **borran bases completas** para después recuperarlas.
