# Arquitecturas y patrones de diseño

Investigación sobre las formas de organizar una aplicación y las soluciones conocidas a problemas de código.

## Objetivo

| Requisito | Dónde | Estado |
|---|---|---|
| Definir arquitectura de software y sus tipos | [Arquitecturas](#arquitecturas) | Cumple |
| Definir patrón de diseño y sus categorías | [Patrones](#patrones) | Cumple parcialmente |
| Explicar la diferencia entre ambos | [Diferencia](#diferencia) | Cumple |
| Dar ejemplos de uso | [Ejemplos](#ejemplos) | Cumple parcialmente |

## Contenido de la investigación

### Arquitecturas

| Arquitectura | Idea | Conviene cuando |
|---|---|---|
| **Monolítica** | Todo se publica junto | El equipo y el sistema son pequeños |
| **Cliente-servidor** | Uno pide y otro responde | Casi cualquier aplicación web |
| **Microservicios** | Servicios pequeños e independientes | Hay varios equipos y partes que crecen distinto |
| **En capas** | Presentación, negocio y datos separados | Se busca orden sin complicarse |
| **Hexagonal** | El negocio no depende de la base ni de la web | Las reglas son complejas y se quieren probar solas |
| **SOA** | Servicios que comparte toda una empresa | Hay que conectar sistemas que ya existen |

### Patrones

| Categoría | Qué resuelve | Ejemplos |
|---|---|---|
| **De creación** | Cómo crear objetos | Singleton, Factory Method |
| **Estructurales** | Cómo unir clases y objetos | Adapter, Facade |
| **De comportamiento** | Cómo se comunican | Observer, Strategy |

### Diferencia

La **arquitectura** decide la forma de todo el sistema y es cara de cambiar. Un **patrón de diseño** resuelve un problema en una parte del código. Un sistema en capas puede usar Strategy en su capa de negocio: no se excluyen.

### Ejemplos

- **Monolítica:** el sistema de una escuela pequeña, con usuarios, calificaciones y pagos en una sola aplicación.
- **Microservicios:** una plataforma de video, donde el catálogo y las recomendaciones crecen por separado.
- **Observer:** avisar a los seguidores cuando alguien publica.
- **Strategy:** elegir entre tarjeta, transferencia o pago en tienda.

Las explicaciones completas y el código están en [Arquitecturas de software](../../../../../07-7mo-cuatrimestre/Arquitecturas-de-software/README.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son correctas, pero hay errores en la clasificación y en un ejemplo.
**Comprobado con:** lectura completa y comparación con las guías de 7mo.

### Lo que está bien

- Cubre seis arquitecturas y explica ventajas y desventajas.
- Distingue bien el alcance de una arquitectura y el de un patrón.
- Da un ejemplo cotidiano de cada concepto.

### Errores y cómo corregirlos

> **MVC aparece como patrón estructural.**
> **Por qué está mal:** los patrones estructurales del catálogo clásico son siete y MVC no está entre ellos. MVC organiza toda la interfaz de una aplicación, así que se considera un patrón de arquitectura.
> **Cómo mejorarlo:** usar Adapter, Facade o Decorator como ejemplo estructural y explicar MVC aparte.

> **Singleton para "una única conexión a la base de datos".**
> **Por qué está mal:** es un ejemplo muy repetido, pero en una aplicación web provoca fallas. Si dos usuarios comparten una conexión, se mezclan sus transacciones y uno espera al otro.
> **Cómo mejorarlo:** usar un **grupo de conexiones** (*pool*). Lo que sí puede existir una sola vez es el grupo, no la conexión.

> **Dice "cuatro categorías principales" y enumera tres.**
> **Por qué está mal:** el mismo párrafo menciona tres primero. Quien lee no sabe cuál falta.
> **Cómo mejorarlo:** dejar tres. En total suman 23 patrones: 5 de creación, 7 estructurales y 11 de comportamiento.

> **El índice es de otro documento.**
> **Por qué está mal:** enumera códigos HTTP y auditoría, que no aparecen en esta investigación.
> **Cómo mejorarlo:** usar el índice automático del procesador de textos y actualizarlo antes de entregar.

> **No relaciona el tema con la seguridad.**
> **Por qué está mal:** la materia es de desarrollo seguro y cada arquitectura cambia los riesgos.
> **Cómo mejorarlo:** agregar una columna como esta:
>
> | Arquitectura | Qué cuidar |
> |---|---|
> | Monolítica | Una falla expone todo, porque comparte base y permisos |
> | Microservicios | Muchas API por proteger y servicios que deben comprobar quién los llama |
> | En capas | Validar en la capa de negocio y no solo en la pantalla |

## Conceptos para repasar

- [Buenas prácticas al programar](../../Guia%20de%20estudio%20-%20Teoria.md#5-buenas-prácticas-al-programar)
- [Superficie de ataque](../../Guia%20de%20estudio%20-%20Teoria.md#4-superficie-de-ataque)

[Volver a los trabajos](../README.md)
