# Menú lateral con pila

Une un menú lateral con pantallas de detalle y usa una barra superior hecha a mano.

![Pantalla de detalles con la barra superior propia](imagenes/detalles.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Combinar un menú lateral con pilas de pantallas | Cumple |
| Crear una barra superior propia | Cumple |
| Mostrar menú o flecha según la pantalla | Cumple |

## Cómo funciona

```mermaid
flowchart TD
    M[Menú lateral] --> A[Inicio]
    M --> B[Perfil]
    A --> A1[Home] --> A2[Details]
    B --> B1[Profile]
```

[CustomAppBar.js](components/CustomAppBar.js) recibe `isRoot`. En la primera pantalla de cada pila muestra el icono de menú; en las demás, una flecha para regresar.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web: abrir el menú, entrar a detalles y regresar.

### Lo que está bien

- La barra es un solo componente que usan todas las pantallas.
- Oculta el encabezado del menú para no mostrar dos.
- Cada opción del menú tiene su propia pila.

### Mejoras opcionales

- Usar `SafeAreaView` de `react-native-safe-area-context`. El de React Native solo funciona en iPhone, así que en Android la barra puede quedar debajo de la hora.
- Quitar de `App.js` lo que no se usa.
- Unir `HomeStack` y `ProfileStack` en una función, porque casi son iguales.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.

## Conceptos para repasar

- [Navegación](../../Guia%20de%20estudio%20-%20Teoria.md#11-navegación)
- Navegadores anidados
- `DrawerActions.openDrawer()`

[Volver a los trabajos](../README.md)
