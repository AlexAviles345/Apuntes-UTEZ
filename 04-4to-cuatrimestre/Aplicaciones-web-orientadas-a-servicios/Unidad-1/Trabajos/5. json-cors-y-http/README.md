# JSON, CORS y HTTP

Investigación individual sobre tres conceptos necesarios para construir y consumir una API.

## Objetivo

| Requisito | Estado |
|---|---|
| Explicar JSON con un ejemplo | Cumple parcialmente |
| Explicar CORS | Cumple |
| Explicar HTTP y sus métodos | Cumple parcialmente |

## Contenido

**JSON** es un formato de texto ligero para intercambiar datos. Se forma con dos estructuras: objetos con pares de clave y valor, y listas ordenadas.

**CORS** significa *Cross-Origin Resource Sharing*, compartir recursos entre orígenes. El navegador solo deja que una página lea la respuesta de otro origen si el servidor lo permite con encabezados HTTP. El origen cambia si es distinto alguno de estos datos:

| Cambia | Ejemplo desde `https://example.com` |
|---|---|
| El dominio | `https://example.org` |
| El subdominio | `https://api.example.com` |
| El puerto | `https://example.com:8080` |
| El protocolo | `http://example.com` |

**HTTP** es el protocolo que usan los navegadores y los servidores web. Funciona con peticiones y respuestas. El método indica qué se quiere hacer:

| Método | Para qué sirve |
|---|---|
| `GET` | Obtener un recurso |
| `HEAD` | Obtener solo los encabezados de esa misma respuesta |
| `POST` | Enviar datos; normalmente crea un recurso |
| `PUT` | Reemplazar un recurso completo |
| `PATCH` | Modificar una parte |
| `DELETE` | Borrar un recurso |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las explicaciones son correctas, pero el ejemplo de JSON no es válido y falta el método principal de HTTP.
**Comprobado con:** `JSON.parse` en Node.js y la documentación de HTTP.

### Lo que está bien

- Explica CORS a partir de lo que cambia entre dos direcciones.
- Distingue `PUT`, que reemplaza, de `PATCH`, que modifica una parte.

### Errores y cómo corregirlos

> **El ejemplo no es JSON válido.**
> **Por qué está mal:** usaba comillas simples: `{ 'nombre': 'Facundo', 'edad': 30 }`. JSON exige comillas dobles. Al leerlo, `JSON.parse` lanza `SyntaxError`.
> **Cómo mejorarlo:**
>
> ```json
> {
>   "nombre": "Facundo",
>   "edad": 30,
>   "ciudad": "Madrid"
> }
> ```

> **`GET` no está en la lista de métodos.**
> **Por qué está mal:** se menciona solo al explicar `HEAD`, aunque es el que más se usa.
> **Cómo mejorarlo:** la tabla de arriba ya lo incluye.

> **Faltan los códigos de respuesta.**
> **Por qué está mal:** la petición es la mitad de la comunicación. Sin el código de respuesta no se sabe si funcionó.
> **Cómo mejorarlo:** agregar las cinco familias, explicadas en la [guía](../../Guia%20de%20estudio%20-%20Teoria.md#8-http).

## Conceptos para repasar

- [HTTP](../../Guia%20de%20estudio%20-%20Teoria.md#8-http)
- [JSON](../../Guia%20de%20estudio%20-%20Teoria.md#9-json)
- [CORS](../../Guia%20de%20estudio%20-%20Teoria.md#10-cors)

[Volver a los trabajos](../README.md)
