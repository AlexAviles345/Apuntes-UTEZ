# Tipos de arquitectura

Investigación sobre qué es la arquitectura de software y cuatro formas de organizar un sistema. Trabajo individual.

## Objetivo

Definir la arquitectura de software y explicar cliente-servidor, monolito, microservicios y capas, con tres fuentes para cada una.

| Requisito | Estado |
|---|---|
| Definir la arquitectura de software | Cumple |
| Explicar las cuatro arquitecturas | Cumple, con una contradicción |
| Usar tres fuentes por tema | Cumple |

## Resumen

La arquitectura define las partes principales de un sistema, cómo se relacionan y qué reglas siguen.

| Arquitectura | Idea | Ventaja | Desventaja |
|---|---|---|---|
| Cliente-servidor | Unos programas piden y otro responde | Los datos se administran en un solo lugar | Si el servidor cae, todos se quedan sin servicio |
| Monolítica | Toda la aplicación se publica junta | Sencilla de desarrollar y desplegar | Un cambio pequeño obliga a publicar todo |
| Microservicios | Servicios pequeños e independientes | Cada uno se actualiza y escala por separado | Más piezas que comunicar y vigilar |
| En capas | Cada capa tiene una responsabilidad | Los cambios quedan aislados | Una petición simple atraviesa todas las capas |

```mermaid
flowchart LR
    subgraph M["Monolito"]
        A["Ventas + Inventario + Usuarios"] --> B[("Una base")]
    end
    subgraph S["Microservicios"]
        V["Ventas"] --> VB[("Base")]
        I["Inventario"] --> IB[("Base")]
        U["Usuarios"] --> UB[("Base")]
        V <-->|API| I
        V <-->|API| U
    end
```

Se pueden combinar. Una tienda en línea puede ser cliente-servidor, monolítica y en capas al mismo tiempo.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** comparación entre las definiciones del trabajo y con guías de arquitectura de Microsoft y Martin Fowler.

### Lo que está bien

- Explica las cuatro con varias fuentes.
- Incluye ventajas y desventajas de cliente-servidor.
- Distingue el papel de cada capa: presentación, reglas y datos.

### Errores y cómo corregirlos

> **Cliente-servidor aparece como descentralizado y como centralizado.** Dos definiciones se contradicen.
> **Por qué está mal:** los datos y las reglas se concentran en el servidor. Lo que está repartido son los clientes.
> **Cómo mejorarlo:** «Centraliza los datos y permite muchos clientes».

> **El cliente se define como «persona o empresa».**
> **Por qué está mal:** en esta arquitectura, el cliente es un **programa**: el navegador o la aplicación del teléfono.
> **Cómo mejorarlo:** «Programa que solicita un servicio».

> **Los microservicios se presentan sin desventajas.** Se afirma que evitan la caída de la aplicación.
> **Por qué está mal:** un servicio puede fallar y afectar a los que dependen de él. Además, aumentan la complejidad de la red, los datos y el despliegue.
> **Cómo mejorarlo:** agregar esas desventajas y aclarar que el aislamiento de fallos hay que diseñarlo.

### Mejoras opcionales

- Cerrar con una tabla comparativa y una recomendación: para un equipo pequeño, suele convenir empezar con un monolito bien organizado.

## Conceptos para repasar

- [Arquitectura de software](../../Guia%20de%20estudio%20-%20Teoria.md#1-arquitectura-de-software)

[Volver a los trabajos](../README.md)
