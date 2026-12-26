# Gestión de eventos

Diseño de una app para organizar eventos e inscribirse en ellos. Tiene un perfil de organizador y otro de participante.

![Estadísticas y eventos del organizador](imagenes/eventos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar pantallas según el rol | Cumple |
| Mostrar eventos, inscripciones y estadísticas | Cumple |
| Crear, editar y cancelar eventos | No cumple |
| Filtrar los eventos | No cumple |

## Cómo funciona

| Rol | Pestañas |
|---|---|
| Organizador | Perfil, eventos y estadísticas |
| Participante | Perfil, eventos e inscripciones |

La información está escrita en cada pantalla. No hay una base de datos ni una API.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Organizador | `organizer` | `organizer123` |
| Participante | `participant` | `participant123` |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El recorrido por las pantallas funciona, pero los botones de las acciones no hacen nada.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con cada rol.

### Lo que está bien

- Reutiliza la estructura de sesión por roles.
- Agrupa las pantallas en una carpeta por rol.
- Las listas usan `FlatList`.

### Errores y cómo corregirlos

> **Los botones no tienen función.** [OrganizerEventsScreen.js](screens/organizer/OrganizerEventsScreen.js#L22-L26), líneas 22 a 26 y [OrganizerEventsScreen.js](screens/organizer/OrganizerEventsScreen.js#L44-L54), líneas 44 a 54.
> **Por qué está mal:** les falta `onPress`. Crear, editar, cancelar y ver detalles se ven activos, pero no responden.
> **Cómo mejorarlo:** guardar los eventos en el estado y cambiarlos desde el botón:
>
> ```jsx
> const [eventos, setEventos] = useState(datos);
>
> const cancelar = (id) =>
>   setEventos((actuales) => actuales.filter((evento) => evento.id !== id));
> ```

> **La clave de las listas no existe.** [OrganizerEventsScreen.js](screens/organizer/OrganizerEventsScreen.js#L35), línea 35.
> **Por qué está mal:** `keyExtractor` usa `item.id`, pero los eventos solo tienen nombre y fecha. React avisa que cada elemento necesita una clave única.
> **Cómo mejorarlo:** agregar un `id` a cada evento.

> **El mensaje de lista vacía es de otro proyecto.** [ParticipantRegistrationsScreens.js](screens/participant/ParticipantRegistrationsScreens.js#L41), línea 41.
> **Por qué está mal:** dice que no hay prospectos para contratar. Aparecería al quedarse sin inscripciones.
> **Cómo mejorarlo:** escribir «No tienes inscripciones».

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Ocultar la contraseña también en la configuración del perfil.
- Cambiar el `slug` de `app.json`. Cinco trabajos de la unidad usan `Filtros`.
- Los márgenes escritos como `"20px"` se ignoran en un teléfono. Se explica en [estilos en React Native](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native).
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)
- `FlatList` y claves

[Volver a los trabajos](../README.md)
