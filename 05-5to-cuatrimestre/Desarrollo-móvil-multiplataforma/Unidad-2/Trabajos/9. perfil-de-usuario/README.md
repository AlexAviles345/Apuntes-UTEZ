# Perfil de usuario

App con menú lateral y una pantalla de perfil con foto, nombre y correo.

![Pantalla de perfil con foto y datos](imagenes/perfil.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar una foto redonda y los datos del usuario | Cumple parcialmente |
| Entrar desde un menú lateral | Cumple |
| Tener un botón para editar | No cumple |

## Cómo funciona

[DrawerNavigator.js](navigation/DrawerNavigator.js) define el menú con las opciones Inicio y Perfil. [ProfileScreen.js](screens/ProfileScreen.js) muestra los datos.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple parcialmente. La pantalla se ve bien en el navegador, pero el botón falla y en un teléfono la pantalla no abre.
**Comprobado con:** compilación para web y Android, y ejecución de la versión web. La pantalla corregida se ejecutó en Chrome. El fallo en el teléfono se revisó en el código de React Native, no en un dispositivo.

### Lo que está bien

- Usa `ScrollView` por si el contenido no cabe.
- La imagen tiene un tamaño fijo, necesario para que se vea.

### Errores y cómo corregirlos

> **El perfil no abre en un teléfono.** [ProfileScreen.js](screens/ProfileScreen.js#L17-L18), líneas 17 a 18.
> **Por qué está mal:** usa la etiqueta `<strong>`, que es de HTML. React Native no la conoce y muestra «View config not found for name strong».
> **Cómo mejorarlo:** poner un `Text` dentro de otro:
>
> ```jsx
> <Text style={styles.datos}>
>   <Text style={{ fontWeight: 'bold' }}>Nombre de usuario: </Text>
>   Alex Aviles
> </Text>
> ```

> **El botón «Editar Perfil» marca un error.** [ProfileScreen.js](screens/ProfileScreen.js#L19), línea 19.
> **Por qué está mal:** `onPress={{}}` pasa un objeto vacío en lugar de una función. Al tocarlo aparece «is not a function».
> **Cómo mejorarlo:** pasar una función: `onPress={() => navigation.navigate("EditarPerfil")}`. Hace falta crear esa pantalla.

> **Los márgenes en `px` se ignoran en un teléfono.** [ProfileScreen.js](screens/ProfileScreen.js#L15), línea 15 y [ProfileScreen.js](screens/ProfileScreen.js#L29-L30), líneas 29 a 30.
> **Por qué está mal:** en React Native los tamaños son números. Un texto como `'20px'` solo funciona en el navegador; en un teléfono se ignora y el elemento queda sin ese espacio.
> **Cómo mejorarlo:** escribir `marginBottom: 20`.

### Mejoras opcionales

- Cambiar el `slug` de `app.json`. Es igual al del menú lateral y al del restaurante.
- Usar `SafeAreaView` de `react-native-safe-area-context`. El de React Native solo funciona en iPhone.
- Quitar el paquete `install`, que no se usa.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.
- El correo es ficticio.

## Conceptos para repasar

- [Componentes básicos](../../Guia%20de%20estudio%20-%20Teoria.md#7-componentes-básicos)
- Pasar funciones a `onPress`
- [Navegador y teléfono](../../Guia%20de%20estudio%20-%20Teoria.md#15-diferencias-entre-el-navegador-y-el-teléfono)

[Volver a los trabajos](../README.md)
