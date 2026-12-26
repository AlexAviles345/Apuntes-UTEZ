# Archivos en MongoDB

API que guarda y devuelve archivos de dos maneras: dentro de un documento con **Binary** y partidos en trozos con **GridFS**.

## Cómo funciona

```mermaid
flowchart LR
    F["Formulario"] -->|"POST /binario"| A["Express"]
    F -->|"POST /gridfs"| A
    A -->|"Binary"| B[("archivos")]
    A -->|"GridFS"| C[("adjuntos.files<br/>adjuntos.chunks")]
```

| Ruta | Qué hace | Límite |
|---|---|---|
| `GET /` | Muestra un formulario para subir archivos | |
| `POST /binario` | Guarda el archivo en un documento y devuelve su identificador | 15 MB |
| `GET /binario/:id` | Lo descarga | |
| `POST /gridfs` | Lo guarda en trozos y devuelve su identificador | 100 MB |
| `GET /gridfs/:id` | Lo descarga por partes | |

Los límites están en [index.js](index.js). El de Binary es de 15 MB porque un documento completo no puede pasar de 16.

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior y MongoDB.

1. Copia [.env.example](.env.example) con el nombre `.env` y escribe tus datos.
2. Ejecuta:

   ```bash
   npm install
   npm start
   ```

3. Abre `http://localhost:3000`, sube un archivo y copia el `id` de la respuesta.
4. Descárgalo en `http://localhost:3000/binario/` o `http://localhost:3000/gridfs/`, seguido del `id`.

**Comprobado con:** Node.js 24 y MongoDB 8.0.17. El archivo descargado es idéntico al original en los dos casos.

| Prueba | Respuesta |
|---|---|
| Subir un archivo | 201 con el identificador |
| Subir 16 MB a `/binario` | 413 |
| Subir 16 MB a `/gridfs` | 201 |
| No enviar archivo | 400 |
| Identificador mal escrito | 400 |
| Identificador que no existe | 404 |

## Qué observar

- La conexión se abre **una sola vez**, al iniciar. Abrirla y cerrarla en cada petición es lento y falla cuando llegan dos al mismo tiempo.
- `ObjectId.isValid` revisa el identificador antes de usarlo. Sin esa revisión, un valor mal escrito provoca un error del servidor.
- `res.attachment` escribe el nombre del archivo en la respuesta y cuida los acentos.
- El archivo pasa completo por la memoria de la API al subirlo. Para archivos más grandes conviene recibirlo también por partes.

[Teoría: Binary y GridFS](../../Guia%20de%20estudio%20-%20Teoria.md#8-guardar-archivos-binary-y-gridfs) · [Volver a los apuntes](../README.md)
