# API con Firebase

API para registrar gatos. Usa Express y guarda los datos en Firebase Realtime Database.

## Rutas

| Método y ruta | Qué hace | Respuestas |
|---|---|---|
| `GET /gatos` | Lista todos | 200 |
| `GET /gatos/:id` | Muestra uno | 200, 404 |
| `POST /gatos` | Agrega uno | 201, 400 |
| `PUT /gatos/:id` | Cambia sus datos | 200, 400, 404 |
| `DELETE /gatos/:id` | Lo elimina | 204, 404 |

El cuerpo de `POST` y `PUT` lleva los tres campos:

```json
{ "nombre": "Michi", "raza": "Criollo", "edad": 3 }
```

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior y un proyecto de [Firebase](https://console.firebase.google.com/) con Realtime Database.

1. En la consola, registra una app web. Ahí aparece la configuración del SDK.
2. Copia [.env.example](.env.example) con el nombre `.env` y escribe esos valores.
3. Ejecuta:

   ```bash
   npm install
   npm start
   ```

**Comprobado con:** Node.js 24 y el emulador de Realtime Database. Se probaron las cinco rutas, con datos correctos, datos incompletos e identificadores que no existen.

## Qué observar

- La configuración está en variables de entorno. En clase estaba escrita en el código.
- `push` genera un identificador que respeta el orden de creación.
- Firebase devuelve un objeto con los identificadores como claves. La API lo convierte en una lista, que es más fácil de recorrer en una página.
- `app.param` busca el gato una sola vez para todas las rutas que llevan `:id`.
- La API escribe sin iniciar sesión. Con las [reglas](../../Guia%20de%20estudio%20-%20Teoria.md#9-firebase-realtime-database) recomendadas, Firebase la rechazaría. Un servidor usa el paquete `firebase-admin` con una cuenta de servicio.

[Teoría: Firebase](../../Guia%20de%20estudio%20-%20Teoria.md#9-firebase-realtime-database) · [Volver a los apuntes](../README.md)
