# Tema claro y oscuro

App que cambia todos sus colores con un botón. El tema se comparte con un contexto de React.

![La misma pantalla en tema claro y en tema oscuro](imagenes/temas.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Cambiar de tema con un botón | Cumple |
| Compartir el tema con cualquier pantalla | Cumple |
| Usar el tema del teléfono al abrir | No cumple |

## Cómo funciona

[ThemeContext.js](context/ThemeContext.js) define los dos temas y los comparte:

1. `ThemeProvider` guarda el tema actual y envuelve toda la app.
2. `useTheme()` permite leerlo desde cualquier pantalla.
3. `toggleTheme()` lo cambia.

[HomeScreen.js](screens/HomeScreen.js) no escribe colores fijos: usa `theme.background` y `theme.textColor`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El botón funciona, pero la app no detecta el modo oscuro del teléfono.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web con los colores medidos antes y después del cambio.

### Lo que está bien

- Los colores están en un solo lugar.
- Crea un hook propio, `useTheme`, más cómodo que repetir `useContext`.
- Quita el aviso del sistema al terminar, con `subscription.remove()`.

### Errores y cómo corregirlos

> **No detecta el modo oscuro del teléfono.** [app.json](app.json#L7), línea 7.
> **Por qué está mal:** `"light"` obliga a la app a usar siempre el modo claro. Entonces `Appearance.getColorScheme()` nunca responde `dark`.
> **Cómo mejorarlo:** usar `"userInterfaceStyle": "automatic"`. En una app compilada para Android hace falta además el paquete `expo-system-ui`.

### Mejoras opcionales

- Guardar la elección con AsyncStorage. Hoy se pierde al cerrar la app.
- Respetar la elección manual: si el sistema cambia de modo, `addChangeListener` la reemplaza.
- Agregar un nombre a cada tema para no comparar colores en el texto «Tema actual».

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Temas claro y oscuro](../../Guia%20de%20estudio%20-%20Teoria.md#14-temas-claro-y-oscuro)
- `createContext` y `useContext`

[Volver a los trabajos](../README.md)
