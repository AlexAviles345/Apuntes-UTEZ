# Seguimiento de envíos

App de paquetería. Un perfil busca paquetes por número de guía y otro consulta los que están en camino.

![Búsqueda de un paquete y detalle de un envío](imagenes/envios.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Buscar un paquete por su número | No cumple |
| Mostrar el historial | Cumple |
| Mostrar los paquetes en camino y su detalle | Cumple |

## Cómo funciona

| Rol | Pantallas |
|---|---|
| Administración | [Rastreo](screens/adminEvents/AdminRastrearPaqueteScreen.js) e [historial](screens/adminEvents/AdminHistorialScreen.js) |
| Cliente | [Paquetes en tránsito](screens/customer/CustomerPaquetesTransitoScreen.js) y [detalle](screens/customer/CustomerDetailsEnvioScreen.js) |

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

| Rol | Usuario | Contraseña |
|---|---|---|
| Administración | `a` | vacía |
| Cliente | `c` | vacía |

Son cuentas de práctica, escritas en el código.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El cliente puede consultar sus paquetes, pero la búsqueda falla al escribir.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con cada rol. La versión corregida se probó igual.

### Lo que está bien

- El detalle recibe el paquete elegido como parámetro.
- Usa los botones de opción de React Native Paper.

### Errores y cómo corregirlos

> **Escribir el número de guía detiene la app.** [AdminRastrearPaqueteScreen.js](screens/adminEvents/AdminRastrearPaqueteScreen.js#L29-L32), líneas 29 a 32.
> **Por qué está mal:** `setUsername` no existe en esta pantalla; quedó del inicio de sesión. Aparece «setUsername is not defined». Además, el botón «Rastrear» no tiene función.
> **Cómo mejorarlo:** guardar el número en el estado y buscarlo al presionar:
>
> ```jsx
> const [guia, setGuia] = useState("");
> const [mensaje, setMensaje] = useState("");
>
> const rastrear = () => {
>   const paquete = paquetes.find((p) => p.identificador === guia.trim());
>   setMensaje(paquete ? `${paquete.producto}: va hacia ${paquete.destino}` : "No existe ese número de guía");
> };
> ```
>
> `paquetes` es la lista de envíos. Probado con un número que existe y con otro que no.

> **No se entiende el estado del envío.** [CustomerDetailsEnvioScreen.js](screens/customer/CustomerDetailsEnvioScreen.js#L35-L46), líneas 35 a 46.
> **Por qué está mal:** hay dos círculos sin texto. No se sabe qué significa cada uno.
> **Cómo mejorarlo:** mostrar el estado como texto, por ejemplo «En camino» o «Entregado». El cliente no lo puede cambiar, así que no hacen falta botones.

> **No avisa si los datos son incorrectos.** [AuthContext.js](context/AuthContext.js#L8-L16), líneas 8 a 16.
> **Por qué está mal:** si el usuario no coincide, la función termina sin hacer nada. Parece que el botón no funciona.
> **Cómo mejorarlo:** devolver si se pudo entrar y mostrar un mensaje. El código está en [pantallas por rol](../1.%20pantallas-por-rol/README.md).

### Mejoras opcionales

- Cambiar el icono de `app.json` por uno propio. El actual es el logo de una empresa.
- Usar usuarios y contraseñas de práctica completos. Los actuales tienen una letra y contraseña vacía.
- Corregir `idetificador` por `identificador`.
- Los márgenes escritos como `"20px"` se ignoran en un teléfono. Se explica en [estilos en React Native](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native).
- Validar la cuenta en un servidor. Las contraseñas escritas en la app se pueden leer al descargarla.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Los nombres y correos de ejemplo son inventados.

## Conceptos para repasar

- [Formularios y teclado](../../Guia%20de%20estudio%20-%20Teoria.md#1-formularios-y-teclado)
- [Pantallas según el rol](../../Guia%20de%20estudio%20-%20Teoria.md#4-pantallas-según-el-rol)

[Volver a los trabajos](../README.md)
