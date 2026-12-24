# Requisitos de instalación de CentOS y Debian

Investigación individual sobre lo que necesita un equipo para instalar dos distribuciones de Linux, y qué ofrece cada una.

## Objetivo

El objetivo se deduce del contenido.

| Requisito | Estado |
|---|---|
| Requisitos mínimos y recomendados de CentOS 8 | Cumple |
| Requisitos mínimos y recomendados de Debian 11 | Cumple parcialmente, incluye requisitos de otro programa |
| Características de cada sistema | Cumple parcialmente |

## Requisitos

| | CentOS 8 | Debian 11 |
|---|---|---|
| Procesador | x86 de 64 bits, 2 GHz | 64 bits, 1 GHz. Recomendado: varios núcleos a 2 GHz |
| RAM mínima | 2 GB | 1 GB |
| RAM recomendada | 4 GB | De 2 a 4 GB |
| Disco mínimo | 15 GB | 10 GB |
| Disco recomendado | 25 GB | 20 GB |
| Pantalla | No la indica | 1024 × 768 |

## Características

| CentOS 8 | Debian 11 |
|---|---|
| Se construye a partir de RHEL, un sistema comercial para servidores | Muy usada en servidores por su estabilidad |
| Instala pocos paquetes, así que es ligera | Gestiona programas con APT |
| Compatible con paneles de hospedaje, como cPanel | Amplio soporte de hardware |
| Sirve gran parte de la documentación de RHEL | Se puede usar con escritorio, GNOME por defecto |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cifras son razonables, pero mezcla los requisitos de Docker con los de Debian y da un tiempo de soporte falso para CentOS 8.
**Comprobado con:** la guía de instalación de Debian 12 y el aviso oficial del fin de CentOS Linux. Las cifras de CentOS no se compararon con una fuente oficial.

### Lo que está bien

- Separa lo mínimo de lo recomendado.
- Los valores de Debian coinciden con los oficiales **para una instalación con escritorio**: 1 GB de RAM y 10 GB de disco.

### Errores y cómo corregirlos

> **Los requisitos de Debian incluyen los de Docker.**
> **Por qué está mal:** pide «kernel 4.19 o superior, con cgroup, Namespaces y Overlay» y conexión «para descargar imágenes y paquetes Docker». Nada de eso se necesita para instalar Debian: el instalador ya trae su propio kernel.
> **Cómo mejorarlo:** quitar esos dos puntos y tomar los datos de la guía de instalación de Debian.

> **Da a CentOS 8 diez años de actualizaciones.**
> **Por qué está mal:** ese era el plan. En la práctica terminó el **31 de diciembre de 2021**, dos años después de publicarse. Cuando se hizo este trabajo ya no tenía soporte.
> **Cómo mejorarlo:** señalarlo y proponer AlmaLinux o Rocky Linux, que cumplen la misma función.

> **«Debian solamente incluye software gratuito».**
> **Por qué está mal:** confunde **libre** con **gratuito**. El sistema principal solo contiene software libre. Además existen secciones aparte con componentes que no lo son.
> **Cómo mejorarlo:** «Su sección principal solo incluye software libre».

### Mejoras opcionales

- Indicar los requisitos sin escritorio. Debian funciona con mucha menos memoria así.
- No indica las fuentes que se consultaron.

## Conceptos para repasar

- [Distribuciones de Linux](../../Guia%20de%20estudio%20-%20Teoria.md#3-distribuciones-de-linux)
- [Requisitos de instalación](../../Guia%20de%20estudio%20-%20Teoria.md#9-requisitos-de-instalación)

[Volver a los trabajos](../README.md)
