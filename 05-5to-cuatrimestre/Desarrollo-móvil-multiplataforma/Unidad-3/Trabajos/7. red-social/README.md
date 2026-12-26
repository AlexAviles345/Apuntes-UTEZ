# Red social

App con publicaciones, solicitudes de amistad y un moderador que revisa reportes. Usa [ReqRes](https://reqres.in/), una API de prueba con personas inventadas.

![Publicaciones del usuario y detalle de un reporte](imagenes/red-social.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar publicaciones | Cumple |
| Mostrar el perfil y las solicitudes desde una API | Cumple |
| Permitir que el moderador borre publicaciones | Cumple |
| Abrir el perfil de una solicitud | No cumple |
| Cambiar entre tema claro y oscuro | Cumple |

## Cómo funciona

| Rol | Pantallas |
|---|---|
| Usuario | Publicaciones, perfil y solicitudes |
| Moderador | Reportes y detalle, con el botón para borrar |

Al abrir la app, [LoginScreen.js](screens/LoginScreen.js) pide un token de prueba a ReqRes y lo muestra en la consola. No se usa para entrar.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
cp .env.example .env
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Usuario | `u` | vacía |
| Moderador | `m` | vacía |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Falla al abrir el perfil de una solicitud.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con la API real y con cada rol. La versión corregida se probó igual.

### Lo que está bien

- El moderador borra la publicación y la lista se actualiza.
- El tema se comparte con un contexto.
- Las peticiones usan una sola configuración de Axios.

### Errores y cómo corregirlos

> **«Ver perfil» falla.** [UsuarioSolicitudesAmistadScreen.js](screens/usuario/UsuarioSolicitudesAmistadScreen.js#L12), línea 12 y [UsuarioSolicitudesAmistadScreen.js](screens/usuario/UsuarioSolicitudesAmistadScreen.js#L61), línea 61.
> **Por qué está mal:** la pantalla recibe `route`, pero usa `navigation`. En el navegador existe un objeto con ese nombre y abre una página que no existe. En un teléfono aparece un error, porque esa variable no existe. Tampoco hay una pantalla «Detalles».
> **Cómo mejorarlo:** recibir `navigation` y registrar la pantalla en [UsuarioNavigator.js](navigation/UsuarioNavigator.js):
>
> ```jsx
> const UsuarioSolicitudesAmistadScreen = ({ navigation }) => {
> ```
>
> ```jsx
> <Stack.Screen name="Detalles" component={UsuarioDetallesScreen} />
> ```
>
> Probado con una pantalla que muestra la foto, el nombre y el correo.

> **Marca un error al abrir la app.** [LoginScreen.js](screens/LoginScreen.js#L33), línea 33.
> **Por qué está mal:** usa `setLoading`, que no está definido en esta pantalla.
> **Cómo mejorarlo:** borrar el bloque `finally` o crear el estado `loading`.

> **Las tarjetas se salen de la pantalla.** [UsuarioSolicitudesAmistadScreen.js](screens/usuario/UsuarioSolicitudesAmistadScreen.js#L52), línea 52.
> **Por qué está mal:** miden 350 puntos más 30 de margen a cada lado. En un teléfono de 390 se cortan.
> **Cómo mejorarlo:** usar `width: "100%"` y solo margen vertical.

> **Envía una función como parámetro.** [ModeradorDetallesProductoScreen.js](screens/moderador/ModeradorDetallesProductoScreen.js#L11-L15), líneas 11 a 15.
> **Por qué está mal:** los parámetros de una ruta deben ser datos simples. React Navigation avisa que una función no se puede guardar ni restaurar.
> **Cómo mejorarlo:** poner las publicaciones en un contexto y llamar ahí a `eliminar(id)`.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Cambiar el icono de `app.json` por uno propio. El actual es el logo de una empresa.
- Cambiar el título «Publicaciones» de la pantalla de solicitudes.
- Dar función a los botones de reacción, comentario y compartir.
- Usar cuentas de práctica completas. Las actuales tienen una letra y contraseña vacía.
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- El archivo `.env` se cambió por [.env.example](.env.example).
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Consumir una API con Axios](../../Guia%20de%20estudio%20-%20Teoria.md#6-consumir-una-api-con-axios)
- [Sesiones y tokens](../../Guia%20de%20estudio%20-%20Teoria.md#8-sesiones-y-tokens)
- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)

[Volver a los trabajos](../README.md)
