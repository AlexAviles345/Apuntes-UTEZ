# Desarrollo web integral

La materia recorre un proyecto web completo: planearlo y elegir su arquitectura, escribir código que se pueda mantener, construir la interfaz y la API, y publicarlo en la nube.

**Cuatrimestre:** 9no
**Tecnologías:** Next.js, React, TypeScript, Tailwind CSS, NestJS, PostgreSQL, Redis, Docker y AWS

## Contenido

| Unidad | Tema | Material |
|---|---|---|
| 1 | Metodologías, arquitectura de referencia y organización del código | [Teoría](Unidad-1/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-1/Trabajos/README.md) |
| 2 | Patrones de diseño, Git avanzado, diagramas de AWS y costos | [Teoría](Unidad-2/Guia%20de%20estudio%20-%20Teoria.md) · [Trabajos](Unidad-2/Trabajos/README.md) |
| 3 | Interfaces con Next.js, microfrontends y microservicios | [Teoría](Unidad-3/Guia%20de%20estudio%20-%20Teoria.md) · [Microservicios con NestJS](Unidad-3/Guia%20complementaria%20-%20Microservicios%20con%20NestJS.md) · [Trabajos](Unidad-3/Trabajos/README.md) |
| 4 | Publicar en AWS: Lambda, DynamoDB, balanceador y Auto Scaling | [Teoría](Unidad-4/Guia%20de%20estudio%20-%20Teoria.md) |

## Trabajos

| Unidad | Trabajo | Qué se practica | Resultado |
|---|---|---|---|
| 1 | [Recetario del arquitecto](Unidad-1/Trabajos/1.%20recetario-del-arquitecto/README.md) | Resumir servicios de AWS en una infografía | Cumple parcialmente |
| 2 | [Arquitecturas en AWS](Unidad-2/Trabajos/1.%20arquitecturas-en-aws/README.md) | Elegir servicios para tres casos | Cumple parcialmente |
| 2 | [Atínale al precio](Unidad-2/Trabajos/2.%20atinale-al-precio/README.md) | Calcular el costo de seis arquitecturas | Cumple parcialmente |
| 3 | [Tienda de productos](Unidad-3/Trabajos/1.%20tienda-de-productos/README.md) | Consultar una API y ordenar | Cumple parcialmente |
| 3 | [PokeAPI](Unidad-3/Trabajos/2.%20pokeapi/README.md) | Componentes de servidor | Cumple |
| 3 | [PokeAPI con Atomic Design](Unidad-3/Trabajos/3.%20pokeapi-atomico/README.md) | Dividir la interfaz en piezas | No arranca: importaciones incorrectas |
| 3 | [Taller mecánico](Unidad-3/Trabajos/4.%20taller-mecanico/README.md) | Altas, cambios y bajas con Context | No arranca: dos líneas por corregir |
| 3 | [API de libros](Unidad-3/Trabajos/5.%20api-de-libros/README.md) | Microservicio con caché y documentación | Cumple parcialmente |

Los que no arrancan se conservan como se entregaron. Su README explica cada corrección, ya probada.

## Para empezar

| Necesitas | Para qué |
|---|---|
| [Node.js](https://nodejs.org/) 22.12 o posterior | Todos los proyectos |
| [Docker Desktop](https://docs.docker.com/desktop/) | PostgreSQL y Redis de la API de libros |
| Una cuenta de [AWS](https://aws.amazon.com/es/free/) con alerta de presupuesto | La Unidad 4 |

Conviene leer antes [React](../../05-5to-cuatrimestre/Aplicaciones-web-para-I4.0/README.md), de 5to, y [Arquitecturas de software](../../07-7mo-cuatrimestre/Arquitecturas-de-software/README.md), de 7mo.
