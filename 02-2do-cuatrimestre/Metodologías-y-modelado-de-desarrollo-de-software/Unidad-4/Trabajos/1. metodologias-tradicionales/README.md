# Metodologías tradicionales

Comparación entre cascada, V y espiral, y descripción del Proceso Unificado. Trabajo individual.

## Objetivo

Comparar tres modelos tradicionales y explicar el Proceso Unificado y su relación con UML.

| Requisito | Estado |
|---|---|
| Características, ventajas y desventajas | Cumple |
| Etapas de cada modelo | Cumple parcialmente, faltan las pruebas del modelo en V |
| Características del Proceso Unificado | Cumple |
| Relación con UML | Cumple parcialmente |

## Resumen

| Modelo | Características | Ventajas | Desventajas |
|---|---|---|---|
| Cascada | Requisitos, diseño, implementación, pruebas y mantenimiento, en orden | Simple. Funciona con requisitos claros y proyectos pequeños | El resultado se ve tarde y los cambios cuestan mucho |
| En V | Relaciona cada etapa con una prueba | Las pruebas se planean desde el inicio | Poco flexible ante los cambios |
| Espiral | Ciclos que analizan riesgos y generan prototipos | Detecta riesgos pronto. Útil en proyectos grandes | Costoso y complejo para proyectos pequeños |

El **Proceso Unificado** se basa en tres ideas:

- **Dirigido por casos de uso:** guían los requisitos, el diseño y las pruebas.
- **Centrado en la arquitectura:** la estructura principal se define y comprueba pronto.
- **Iterativo e incremental:** cada ciclo entrega una parte que funciona.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** comparación de cada etapa con la definición de los modelos.

### Lo que está bien

- La tabla usa los mismos criterios para los tres modelos.
- Explica las tres características del Proceso Unificado.
- Aclara que la espiral no conviene en proyectos pequeños.

### Errores y cómo corregirlos

> **El modelo en V aparece sin pruebas.** Sus cinco etapas son requisitos, análisis, arquitectura, módulos y programación.
> **Por qué está mal:** es solo la mitad izquierda. Lo que distingue a este modelo es que cada etapa tiene su prueba.
> **Cómo mejorarlo:** agregar las pruebas del lado derecho.

```mermaid
flowchart TD
    A["Requisitos"] --> B["Análisis del sistema"] --> C["Arquitectura"] --> D["Diseño de módulos"] --> E["Programación"]
    E --> F["Pruebas unitarias"] --> G["Pruebas de integración"] --> H["Pruebas de sistema"] --> I["Pruebas de aceptación"]
    A -.->|se comprueba con| I
    B -.-> H
    C -.-> G
    D -.-> F
```

> **«Planificación» aparece dos veces en la espiral.** Las etapas escritas son planificación, análisis de riesgo, implementación y planificación.
> **Por qué está mal:** falta la evaluación del cliente, que decide si se hace otra vuelta.
> **Cómo mejorarlo:** objetivos, análisis de riesgos, desarrollo y pruebas, y evaluación con planeación del siguiente ciclo.

> **Se afirma que en la espiral es fácil estimar el costo.**
> **Por qué está mal:** al inicio no se sabe cuántas vueltas habrá. Se puede estimar el siguiente ciclo, no todo el proyecto.
> **Cómo mejorarlo:** «El costo total es difícil de estimar al principio».

> **El Proceso Unificado es «el proceso que utilizan los lenguajes modernos».**
> **Por qué está mal:** un lenguaje no usa una metodología. La usan los **equipos**.
> **Cómo mejorarlo:** «Se diseñó para proyectos orientados a objetos y usa UML para sus modelos».

### Mejoras opcionales

- Agregar las cuatro fases del Proceso Unificado: inicio, elaboración, construcción y transición.
- Explicar la relación con UML mediante ejemplos: casos de uso para los requisitos y clases para el diseño.
- Aclarar que hay variantes de la cascada que sí permiten regresar a la etapa anterior.

## Conceptos para repasar

- [Modelos tradicionales](../../Guia%20de%20estudio%20-%20Teoria.md#2-modelos-tradicionales)
- [Proceso Unificado](../../Guia%20de%20estudio%20-%20Teoria.md#3-proceso-unificado)

[Volver a la materia](../../../README.md)
