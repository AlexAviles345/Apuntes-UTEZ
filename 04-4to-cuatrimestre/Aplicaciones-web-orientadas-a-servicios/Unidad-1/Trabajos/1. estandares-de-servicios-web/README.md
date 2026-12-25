# Estándares de los servicios web

Investigación individual sobre los estándares que permiten que dos aplicaciones distintas se comuniquen.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar qué es un estándar | Cumple |
| Explicar para qué sirve | Cumple |
| Describir ejemplos aplicados a servicios web | Cumple parcialmente |

## Contenido

Un **estándar** es una especificación técnica que indica cómo debe funcionar algo para que sea compatible con lo que hacen otros. En los servicios web aporta tres ventajas:

- **Interoperabilidad:** un servicio en Java puede responder a un cliente en JavaScript.
- **Consistencia:** todos siguen las mismas reglas para enviar y recibir datos.
- **Trabajo útil:** el equipo se dedica al problema del negocio y no a inventar una forma de comunicarse.

| Nombre | Qué es | Situación actual |
|---|---|---|
| **REST** | Estilo de arquitectura que usa HTTP para trabajar con recursos | Muy usado |
| **SOAP** | Protocolo que intercambia mensajes en XML | Vigente en bancos, gobierno y sistemas empresariales |
| **WSDL** | Archivo XML que describe las operaciones de un servicio SOAP | Vigente junto con SOAP |
| **UDDI** | Directorio para publicar y encontrar servicios | En desuso; los directorios públicos cerraron en 2006 |
| **WSIL** | Alternativa a UDDI: se pregunta directamente al proveedor | En desuso |
| **JAX-RPC** (JSR 101) | API de Java para llamar procedimientos remotos con XML | Reemplazada por JAX-WS |
| **JSR 109** | Reglas para desplegar servicios web en Java EE | Propia de servidores Java empresariales |
| **WS-I** | Organización que publicó perfiles de compatibilidad | Se integró a OASIS |

Así se relacionan los tres primeros en un servicio SOAP clásico:

```mermaid
sequenceDiagram
    participant C as Cliente
    participant D as Directorio UDDI
    participant S as Servicio
    S->>D: Publica su descripción WSDL
    C->>D: Busca un servicio
    D-->>C: Entrega el WSDL
    C->>S: Mensaje SOAP
    S-->>C: Respuesta SOAP
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las definiciones son correctas, pero la lista mezcla elementos distintos y deja fuera los más usados hoy.
**Comprobado con:** comparación de cada definición con la documentación del W3C, OASIS y Java.

### Lo que está bien

- Explica la utilidad de los estándares antes de enumerarlos.
- Incluye las fuentes consultadas.

### Errores y cómo corregirlos

> **REST aparece como estándar.**
> **Por qué está mal:** es un estilo de arquitectura, un conjunto de principios. No hay una especificación oficial que diga cómo debe ser un mensaje REST. Lo que sí está estandarizado es HTTP.
> **Cómo mejorarlo:** separar la lista en estilos, protocolos, formatos y organizaciones.

> **Faltan los estándares que más se usan.**
> **Por qué está mal:** cinco de los ocho ejemplos pertenecen a tecnologías antiguas. No aparecen HTTP, JSON, XML, OAuth ni OpenAPI.
> **Cómo mejorarlo:** agregarlos y anotar cuáles siguen vigentes, como en la tabla de arriba.

## Conceptos para repasar

- [Estándares y protocolos](../../Guia%20de%20estudio%20-%20Teoria.md#4-estándares-y-protocolos)

[Volver a los trabajos](../README.md)
