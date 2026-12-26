# Menú de restaurante

App de un restaurante con la oferta del día, el menú y una sección sobre el negocio.

![Oferta del día y menú de platillos](imagenes/restaurante.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar una oferta con imagen | Cumple |
| Mostrar el menú con precios | Cumple |
| Navegar con un menú lateral | Cumple |

## Cómo funciona

| Pantalla | Archivo | Contenido |
|---|---|---|
| Inicio | [HomeScreen.js](screens/HomeScreen.js) | Oferta del día |
| Menú | [MenuScreen.js](screens/MenuScreen.js) | Lista de platillos con `FlatList` |
| Nosotros | [NosotrosScreen.js](screens/NosotrosScreen.js) | Descripción del restaurante |

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npx expo start
```

Presiona `w` para abrirla en el navegador. En un teléfono hace falta Expo Go para el SDK 52; se explica en la [guía de la unidad](../../Guia%20de%20estudio%20-%20Teoria.md).

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** compilación para web y Android, y ejecución de la versión web en las tres pantallas. La lista corregida también se ejecutó.

### Lo que está bien

- Los platillos están en un arreglo y la pantalla se genera a partir de él.
- `Text` dentro de `Text` pone en negritas solo una parte.

### Errores y cómo corregirlos

> **Hay una lista dentro de otro contenedor que se desliza.** [MenuScreen.js](screens/MenuScreen.js#L16-L32), líneas 16 a 32.
> **Por qué está mal:** `FlatList` dibuja solo lo que se ve en pantalla. Dentro de un `ScrollView` pierde esa ventaja y React Native muestra una advertencia.
> **Cómo mejorarlo:** dejar solo la lista y darle el espacio con `contentContainerStyle`:
>
> ```jsx
> <FlatList
>   contentContainerStyle={{ padding: 20 }}
>   data={products}
>   keyExtractor={(item) => item.id.toString()}
>   renderItem={({ item }) => <Platillo item={item} />}
> />
> ```

> **Usa un estilo que no existe.** [HomeScreen.js](screens/HomeScreen.js#L17), línea 17.
> **Por qué está mal:** `styles.datos` no está definido en ese archivo. No marca error, pero el texto queda sin formato.
> **Cómo mejorarlo:** agregar `datos: { fontSize: 20, marginBottom: 30 }` a los estilos.

> **Los márgenes en `px` se ignoran en un teléfono.** [HomeScreen.js](screens/HomeScreen.js#L14), línea 14 y [MenuScreen.js](screens/MenuScreen.js#L40-L41), líneas 40 a 41.
> **Por qué está mal:** en React Native los tamaños son números. Un texto como `'20px'` solo funciona en el navegador; en un teléfono se ignora y el elemento queda sin ese espacio.
> **Cómo mejorarlo:** escribir `marginBottom: 20`.

### Mejoras opcionales

- Guardar el precio como número y agregar el signo al mostrarlo.
- Cambiar el `slug` de `app.json`, que se repite en tres trabajos.
- Quitar el paquete `install`, que no se usa.

### Configuración modificada

- Se quitaron los iconos de ejemplo de Expo y sus referencias en `app.json`.
- Las imágenes se convirtieron a WebP.

## Conceptos para repasar

- [Listas largas](../../Guia%20de%20estudio%20-%20Teoria.md#8-listas-largas)
- [Estilos en React Native](../../Guia%20de%20estudio%20-%20Teoria.md#9-estilos-en-react-native)

[Volver a los trabajos](../README.md)
