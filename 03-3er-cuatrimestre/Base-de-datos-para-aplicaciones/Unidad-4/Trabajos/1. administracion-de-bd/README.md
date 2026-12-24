# Investigación: administración de bases de datos

Investigación individual sobre las tareas que mantienen una base disponible y las funciones de quien la administra.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Definición y tareas | Cumple |
| Funciones de un DBA | Cumple |
| Cuadro sinóptico | Cumple parcialmente |

## Qué es

Es el conjunto de actividades que garantizan que una base de datos esté disponible cuando se necesita.

| Tarea | En qué consiste |
|---|---|
| Seguridad | Solo entran los usuarios autorizados |
| Respaldo y recuperación | Copias periódicas y un procedimiento para restaurarlas |
| Ajuste | Revisar memoria, disco y fragmentación para mantener la velocidad |
| Informes y consultas | Obtener datos para quienes no saben consultarlos |

**Funciones de un DBA** (*Database Administrator*)

- Definir qué información guardarán las bases de la organización.
- Asesorar a analistas y programadores.
- Diseñar las estructuras de almacenamiento y la forma de acceso.
- Asegurar que la información de los usuarios esté protegida.

![Cuadro sinóptico de administración de bases de datos: definición, cómo mantener la integridad, DBA y sus funciones](capturas/cuadro-sinoptico-administracion.webp)

*Cuadro sinóptico del trabajo.*

## Revisión del trabajo

**Resultado:** Cumple. El contenido es correcto. El cuadro tiene dos imprecisiones.
**Comprobado con:** lectura del contenido y de las fuentes. Los comandos de respaldo de la guía se probaron en MySQL 8.0.36.

### Lo que está bien

- Reúne las tareas principales y las explica en pocas palabras.
- Indica las fuentes consultadas.

### Errores y cómo corregirlos

> **Un título no corresponde a su contenido.**
> **Por qué está mal:** bajo «¿Cómo mantener la integridad?» aparecen control de usuarios, respaldos e informes. La integridad es que los datos sean correctos, y se cuida con llaves, restricciones y transacciones. Hacer informes no la mantiene.
> **Cómo mejorarlo:** usar el título «Tareas de administración» y agregar el ajuste, que está en el texto y falta en el cuadro.

> **La definición de DBA es demasiado limitada.**
> **Por qué está mal:** el cuadro dice que aplica una política de seguridad «para un sitio web». Un DBA administra bases de cualquier sistema, y la seguridad es solo una de sus tareas.
> **Cómo mejorarlo:** «Persona responsable de que la base esté disponible, segura y funcione con rapidez».

### Mejoras opcionales

- Un ejemplo de cada tarea. En la guía hay comandos de [respaldo](../../Guia%20de%20estudio%20-%20Teoria.md#3-respaldar-y-restaurar) y [monitoreo](../../Guia%20de%20estudio%20-%20Teoria.md#4-monitorear-y-ajustar).

## Fuentes consultadas

[Administración de bases de datos](https://www.grupoalnus.com.mx/administracion-de-bases-de-datos/) · [Qué es la administración de base de datos](https://www.euroinnova.com/blog/administracion-base-de-datos) · [Administración de bases de datos, UNAM](https://repositorio-uapa.cuaieed.unam.mx/repositorio/moodle/pluginfile.php/2792/mod_resource/content/1/UAPA-Administracion-Bases-Datos/index.html) · [Gobierno de datos](https://cloud.google.com/learn/what-is-data-governance?hl=es-419)

## Conceptos para repasar

- [Qué hace un DBA](../../Guia%20de%20estudio%20-%20Teoria.md#1-qué-hace-un-dba)

[Volver a los trabajos](../README.md)
