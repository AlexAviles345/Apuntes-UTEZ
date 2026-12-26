# Pantallas por rol

App con inicio de sesión que muestra pantallas distintas a un administrador y a un usuario. Hay una versión con pestañas y otra con menú lateral.

![Inicio de sesión, versión con pestañas y versión con menú lateral](imagenes/roles.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar pantallas según el rol | Cumple |
| Hacerlo con pestañas y con menú lateral | Cumple |
| Cerrar la sesión | Cumple |

## Cómo funciona

```mermaid
flowchart TD
    L[Inicio de sesión] --> C{¿Hay usuario en el contexto?}
    C -->|No| L
    C -->|admin| A[Pantallas de administrador]
    C -->|user| U[Pantallas de usuario]
```

[AuthContext.js](con-pestanas/context/AuthContext.js) guarda el usuario y lo comparte. [AppNavigator.js](con-pestanas/navigation/AppNavigator.js) revisa su rol y solo registra las pantallas que le corresponden. Al cerrar sesión, el usuario vuelve a ser `null` y aparece el inicio.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Cada versión se ejecuta por separado, por ejemplo:

```bash
cd con-pestanas
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Administrador | `admin` | `admin123` |
| Usuario | `user` | `user123` |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con cada rol. La versión corregida se probó igual.

### Lo que está bien

- Las pantallas de otro rol no se registran, así que no se puede navegar a ellas.
- El estado de la sesión está en un contexto y cualquier pantalla puede usarlo.
- Oculta la contraseña con `secureTextEntry`.

### Errores y cómo corregirlos

> **No avisa si los datos son incorrectos.** [AuthContext.js](con-pestanas/context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** hacer que `login` devuelva `true` o `false` y mostrar un mensaje:
>
> ```jsx
> const [error, setError] = useState("");
>
> const entrar = () => {
>   if (!login(username, password)) setError("Usuario o contraseña incorrectos");
> };
> ```
>
> ```jsx
> {error ? <Text style={{ color: "red" }}>{error}</Text> : null}
> <TouchableOpacity style={styles.button} onPress={entrar}>
> ```
>
> Probado: aparece el mensaje y con los datos correctos entra.

> **La sesión se comparte dos veces.** [AppNavigator.js](con-pestanas/navigation/AppNavigator.js#L33-L35), líneas 33 a 35.
> **Por qué está mal:** `App.js` ya envuelve todo en `AuthProvider` y aquí se envuelve otra vez. Funciona porque todas las pantallas usan el más cercano, pero hay dos sesiones y una nunca se usa.
> **Cómo mejorarlo:** dejar el proveedor solo en `App.js`.

### Mejoras opcionales

- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.
- Guardar la sesión para no pedirla cada vez que se abre la app.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)
- [Compartir datos con un contexto](../../Guia%20de%20estudio%20-%20Teoria.md#3-compartir-datos-con-un-contexto)

[Volver a los trabajos](../README.md)
