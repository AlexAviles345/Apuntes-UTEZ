# Citas del Centro Pokémon

App de una clínica veterinaria imaginaria. El administrador ve las citas y el cliente consulta los servicios. Los pacientes salen de [PokéAPI](https://pokeapi.co/).

![Portada, citas del administrador y servicios del cliente](imagenes/citas.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Tener una portada antes del inicio de sesión | Cumple |
| Mostrar los pacientes desde una API | Cumple |
| Mostrar el detalle de cada uno | Cumple |
| Agendar una cita | No cumple |

## Cómo funciona

| Rol | Pantallas |
|---|---|
| Sin sesión | Portada e inicio de sesión |
| Administrador | [Citas](screens/admin/AdminCitasPendientesScreen.js) y [detalle](screens/admin/AdminDetallesCitaScreen.js), con datos de la API |
| Cliente | Servicios, perfil y mis citas, con datos fijos |

El detalle hace una segunda petición con el nombre del Pokémon.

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
| Administrador | `admin` | `admin123` |
| Cliente | `cliente` | `cliente123` |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las consultas funcionan, pero no se pueden agendar citas.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con la API real y con cada rol.

### Lo que está bien

- Muestra un indicador mientras carga cada consulta.
- Pide el detalle solo al abrirlo, sin descargar todo al inicio.
- La portada separa la presentación del inicio de sesión.

### Errores y cómo corregirlos

> **Las tarjetas se salen de la pantalla.** [AdminCitasPendientesScreen.js](screens/admin/AdminCitasPendientesScreen.js#L49), línea 49.
> **Por qué está mal:** miden 350 puntos y tienen 30 de margen a cada lado: 410 en total. En un teléfono de 390 el lado derecho se corta.
> **Cómo mejorarlo:** quitar el ancho fijo y dejar solo el margen, para que la tarjeta use el espacio disponible.

> **La dirección de la API está repetida.** [AdminCitasPendientesScreen.js](screens/admin/AdminCitasPendientesScreen.js#L17), línea 17.
> **Por qué está mal:** escribe la dirección completa, así que Axios ignora la del archivo `.env`. Cambiarla ahí no tendría efecto.
> **Cómo mejorarlo:** usar solo la ruta: `api.get('/pokemon?limit=20')`.

> **«Editar perfil» cierra la sesión.** [ClientePerfilScreen.js](screens/cliente/ClientePerfilScreen.js#L30), línea 30.
> **Por qué está mal:** el botón llama a `logout`.
> **Cómo mejorarlo:** quitar esa función hasta tener la pantalla de edición.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Dividir entre 10 la altura y el peso, y agregar metros y kilogramos.
- Cambiar el título «Paquetes» por «Citas». Quedó de otro trabajo.
- Mostrar un mensaje si la API no responde.
- Quitar las importaciones que no se usan.
- Los márgenes escritos como `"20px"` se ignoran en un teléfono. Se explica en [estilos en React Native](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native).
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- El archivo `.env` se cambió por [.env.example](.env.example).
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Consumir una API con Axios](../../Guia%20de%20estudio%20-%20Teoria.md#6-consumir-una-api-con-axios)
- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)

[Volver a los trabajos](../README.md)
