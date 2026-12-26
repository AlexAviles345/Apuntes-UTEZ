# Mapa mental: HTTP y HTTPS

Resumen de los dos protocolos con los que se comunican el navegador y el servidor.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar qué son y cómo funcionan | Cumple |
| Comparar sus diferencias | Cumple parcialmente |
| Explicar cómo protege HTTPS la información | Cumple parcialmente |

## El mapa

```mermaid
mindmap
  root((HTTP y HTTPS))
    Significado
      HTTP: Hypertext Transfer Protocol
      HTTPS: Hypertext Transfer Protocol Secure
    Qué son
      Protocolos para transferir información en la web
    Cómo funcionan
      Solicitud del cliente
      Respuesta del servidor
    Desventaja de HTTP
      No cifra la información
    Seguridad de HTTPS
      Certificado del servidor
      Cifrado con TLS
    Ventajas de HTTPS
      Protege contraseñas y tarjetas
      Confirma la identidad del sitio
```

| | HTTP | HTTPS |
|---|---|---|
| Cifrado | No | Sí, con TLS |
| Puerto habitual | 80 | 443 |
| Se puede leer en el camino | Sí | No |
| Se puede modificar en el camino | Sí | No, el cambio se detecta |
| Confirma a qué servidor te conectas | No | Sí, con un certificado |
| Aviso del navegador | «No seguro» | Conexión segura |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las ideas principales son correctas y breves. Falta precisión en la parte de seguridad.
**Comprobado con:** revisión del contenido.

### Lo que está bien

- Cada rama explica una sola idea.
- Relaciona la seguridad con datos que se usan a diario, como contraseñas y tarjetas.

### Errores y cómo corregirlos

> **Dice que los certificados cifran los datos.** Rama «Seguridad de HTTPS».
> **Por qué está mal:** el certificado demuestra la identidad del servidor. Lo que cifra es el protocolo TLS. Además, SSL es la versión antigua y ya no se debe usar.
> **Cómo mejorarlo:** separar los dos conceptos: el certificado identifica y TLS cifra. Aunque se siga diciendo «certificado SSL», hoy se usa con TLS.

> **Faltan los puertos y la integridad.** Rama «Diferencias».
> **Por qué está mal:** solo menciona el cifrado, la credibilidad, el SEO y la autenticación.
> **Cómo mejorarlo:** agregar que HTTP usa el puerto 80 y HTTPS el 443, y que HTTPS también detecta si alguien modificó los datos.

## Conceptos para repasar

- [HTTP, HTTPS y TLS](../../Guia%20de%20estudio%20-%20Teoria.md)
- Cifrado, integridad y autenticación

[Volver a los trabajos](../README.md)
