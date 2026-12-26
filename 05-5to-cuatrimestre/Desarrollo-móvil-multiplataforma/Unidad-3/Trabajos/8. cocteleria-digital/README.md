# Coctelería digital

App que muestra cócteles al azar de [TheCocktailDB](https://www.thecocktaildb.com/), con vista de cliente y de coctelero.

![Promociones del día con sus cócteles](imagenes/promociones.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar cócteles desde una API | Cumple |
| Mostrar el detalle con sus instrucciones | Cumple |
| Tener menú lateral según el rol | Cumple |
| Cerrar sesión con confirmación | Cumple |

## Cómo funciona

| Archivo | Responsabilidad |
|---|---|
| [api.js](src/config/api.js) | Conexión con la API |
| [CustomAppBar.js](components/CustomAppBar.js) | Barra superior con menú o flecha |
| [CustomDrawerContent.js](navigation/CustomDrawerContent.js) | Menú lateral con el botón para cerrar sesión |
| [UsuarioPromocionesScreen.js](screens/usuario/UsuarioPromocionesScreen.js) | Lista de cócteles del cliente |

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
| Cliente | `user` | `user123` |
| Coctelero | `admin` | `admin123` |

Son cuentas de práctica, escritas en el código. En el navegador, el botón para cerrar sesión no responde. Se explica abajo.

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con la API real y con cada rol. La versión corregida se probó igual.

### Lo que está bien

- Reúne la barra superior y el menú en componentes reutilizables.
- Pide confirmación antes de cerrar la sesión.
- Muestra un indicador mientras carga.

### Errores y cómo corregirlos

> **Pide los cócteles uno por uno.** [UsuarioPromocionesScreen.js](screens/usuario/UsuarioPromocionesScreen.js#L27-L31), líneas 27 a 31.
> **Por qué está mal:** cada petición espera a la anterior. Además, son al azar y pueden repetirse, lo que duplica las claves de la lista.
> **Cómo mejorarlo:** pedirlos al mismo tiempo y quitar los repetidos:
>
> ```js
> const pedidos = Array.from({ length: 8 }, () => api.get('/v1/1/random.php'));
> const respuestas = await Promise.all(pedidos);
> const cocteles = respuestas.map((r) => r.data.drinks[0]);
> const sinRepetir = [...new Map(cocteles.map((c) => [c.idDrink, c])).values()];
> setOfertas(sinRepetir);
> ```
>
> En la prueba, la espera bajó de 1.6 a 0.5 segundos.

> **Marca un error al abrir la app.** [LoginScreen.js](screens/LoginScreen.js#L28), línea 28.
> **Por qué está mal:** usa `setLoading`, que no está definido en esta pantalla.
> **Cómo mejorarlo:** borrar el bloque `finally` o crear el estado `loading`.

> **No se puede cerrar sesión en el navegador.** [CustomDrawerContent.js](navigation/CustomDrawerContent.js#L11), línea 11.
> **Por qué está mal:** `Alert.alert` no hace nada en la versión web. En un teléfono sí muestra la confirmación.
> **Cómo mejorarlo:** en la web usar `window.confirm`. `Platform.OS === 'web'` indica dónde se ejecuta.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Unir las dos pantallas de lista en una. Casi son iguales y solo cambia el descuento.
- Quitar `logout` del botón «Editar perfil».
- Quitar los datos de publicaciones que no se usan y el paquete `install`.
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- El archivo `.env` se cambió por [.env.example](.env.example).
- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Consumir una API con Axios](../../Guia%20de%20estudio%20-%20Teoria.md#6-consumir-una-api-con-axios)
- [Navegador y teléfono](../../Guia%20de%20estudio%20-%20Teoria.md#13-diferencias-entre-el-navegador-y-el-teléfono)

[Volver a los trabajos](../README.md)
