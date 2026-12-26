# Kata: conferencias

Diagrama de contexto de un sistema para organizar conferencias.

## Objetivo

Mostrar el sistema, las personas que lo usan y los sistemas externos con los que se comunica.

**Lo que pide el cliente**

| Tema | Necesidad |
|---|---|
| Usuarios | Cientos de ponentes, miles de asistentes y un equipo organizador pequeño |
| Ponentes | Registrar y cambiar sus charlas, y subir sus diapositivas |
| Asistentes | Ver la agenda y las salas, votar por las charlas y descargar las diapositivas |
| Organizadores | Avisar cambios de último minuto a quienes estén suscritos |
| Votos | Por página web, correo, mensaje de texto o teléfono |
| Contexto | Conferencias en toda Latinoamérica, cada una con su imagen, y mucho tráfico mientras ocurren |

| Requisito del diagrama | Estado |
|---|---|
| Mostrar el sistema y su frontera | Cumple |
| Mostrar a los tres tipos de usuario | Cumple |
| Mostrar los sistemas externos | Cumple |
| Describir cada relación | Cumple parcialmente: faltan los avisos y la agenda |

## Resultado

![Diagrama de contexto: ponente, organizador y asistente usan el sistema de conferencias, y un sistema de mensajería externo le envía los votos](imagenes/contexto.webp)

Archivo editable: [contexto.drawio](diagramas/contexto.drawio)

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** comparación del diagrama con cada necesidad del cliente.

### Lo que está bien

- El sistema de mensajería está fuera de la frontera: es un proveedor, no parte del proyecto.
- No incluye tecnologías. En un diagrama de contexto no hacen falta.

### Errores y cómo corregirlos

> **Los avisos no llegan a nadie.** Relación entre el sistema de conferencias y el de mensajería.
> **Por qué está mal:** la flecha solo va de la mensajería al sistema, con los votos. Falta el otro sentido: el organizador publica un cambio y los asistentes suscritos lo reciben.
> **Cómo mejorarlo:** agregar dos flechas: `Sistema de conferencias → Sistema de mensajería: envía avisos` y `Sistema de mensajería → Asistente: entrega avisos`.

> **Faltan acciones del asistente.** Flecha «Inscribirse a charlas».
> **Por qué está mal:** el cliente no pide inscribirse a charlas. Pide consultar la agenda, votar, descargar diapositivas y suscribirse a los avisos.
> **Cómo mejorarlo:** cambiar el texto por «Consulta la agenda, vota y descarga diapositivas».

> **Una descripción es incorrecta.** Persona «Ponente».
> **Por qué está mal:** dice «presenta tarifas». Debe decir «presenta charlas».

### Mejoras opcionales

- Anotar junto al diagrama los atributos de calidad que piden el contexto y los usuarios: escalabilidad, por los picos de tráfico, y disponibilidad durante el evento.

## Conceptos para repasar

- Persona, sistema propio y sistema externo
- Frontera del negocio
- Dirección y texto de una relación

[Volver a los trabajos](../README.md)
