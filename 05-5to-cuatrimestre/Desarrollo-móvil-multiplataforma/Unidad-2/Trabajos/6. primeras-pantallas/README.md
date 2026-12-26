# Primeras pantallas con React Native

Tres pantallas sin funciones, para practicar los componentes básicos y los estilos.

![Inicio de sesión, lista de tareas y detalle de un producto](imagenes/pantallas.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Diseñar un inicio de sesión | Cumple parcialmente |
| Mostrar una lista de tareas | Cumple |
| Mostrar el detalle de un producto | Cumple |

## Cómo funciona

| Pantalla | Componentes que practica |
|---|---|
| [Inicio de sesión](inicio-de-sesion/App.js) | `TextInput` y `TouchableOpacity` |
| [Lista de tareas](lista-de-tareas/App.js) | `SectionList`, una lista con encabezados |
| [Detalle de producto](detalle-de-producto/App.js) | `Image` con una imagen incluida en la app |

Las tres centran una tarjeta con Flexbox: `justifyContent` la centra en vertical y `alignItems` en horizontal.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Cada pantalla se ejecuta por separado, por ejemplo:

```bash
cd inicio-de-sesion
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. En el navegador se ven bien, pero en un teléfono pierden parte de sus espacios y la contraseña queda a la vista.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web en Chrome con tamaño de teléfono. El efecto de los tamaños en el teléfono se revisó en el código de React Native, no en un dispositivo.

### Lo que está bien

- Elige un componente adecuado para cada contenido.
- El ancho en porcentaje se adapta a la pantalla.
- Separa los estilos con `StyleSheet.create`.

### Errores y cómo corregirlos

> **Los tamaños en `px` no funcionan en un teléfono.** [App.js](inicio-de-sesion/App.js#L47), línea 47, [App.js](lista-de-tareas/App.js#L47-L49), líneas 47 a 49 y [App.js](detalle-de-producto/App.js#L65-L67), líneas 65 a 67.
> **Por qué está mal:** en React Native los tamaños son números. Un texto como `'20px'` solo funciona en el navegador; en un teléfono se ignora y el elemento queda sin ese espacio.
> **Cómo mejorarlo:** usar números, sin unidades. React Native los convierte según la densidad de la pantalla.
>
> ```js
> login: {
>   width: '80%',
>   padding: 20,
>   borderRadius: 25,
> }
> ```

> **La contraseña se ve al escribirla.** [App.js](inicio-de-sesion/App.js#L19-L22), líneas 19 a 22.
> **Por qué está mal:** el campo es de texto normal. Cualquiera que vea la pantalla puede leerla.
> **Cómo mejorarlo:** ocultarla y ajustar el teclado de cada campo:
>
> ```jsx
> <TextInput placeholder="Contraseña" secureTextEntry />
> <TextInput placeholder="Correo" keyboardType="email-address" autoCapitalize="none" />
> ```

### Mejoras opcionales

- Reunir las importaciones de `react-native` en una sola línea y quitar las que no se usan.
- Dar a cada proyecto su propio `name` y `slug` en `app.json`. Los tres se llaman `MiApp`.
- Guardar lo que se escribe con `useState` y usarlo al presionar el botón.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- El correo de ejemplo se cambió por uno ficticio.

## Conceptos para repasar

- [Componentes básicos](../../Guia%20de%20estudio%20-%20Teoria.md#7-componentes-básicos)
- [Estilos en React Native](../../Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native)
- [Flexbox](../../Guia%20de%20estudio%20-%20Teoria.md#10-acomodar-con-flexbox)

[Volver a los trabajos](../README.md)
