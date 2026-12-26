# Rutas con React Router

Sitio de varias páginas que cambia de contenido sin recargar.

## Objetivo

| Requisito | Estado |
|---|---|
| Páginas de inicio, acerca de y perfil | Cumple |
| Menú de navegación | Cumple parcialmente |
| Recibir un dato en la dirección | Cumple |
| Página de error para rutas que no existen | Cumple |
| Cambiar de página desde el código | Cumple |

## Cómo funciona

| Dirección | Página |
|---|---|
| `/` | [Home](src/pages/Home.jsx) |
| `/about` | [About](src/pages/About.jsx) |
| `/profile/:username` | [Profile](src/pages/Profile.jsx), muestra el nombre recibido |
| Cualquier otra | [ErrorPage](src/pages/ErrorPage.jsx) |

![Perfil abierto con el nombre ana en la dirección](imagenes/perfil.webp)

`:username` es un parámetro. La página lo lee con `useParams`, y el botón cambia de ruta con `useNavigate`. Lo que está fuera de `<Routes>`, como el menú, se ve en todas.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`. Prueba también `/profile/ana`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Todas las rutas funcionan, pero el enlace del menú al perfil lleva a la página de error.
**Comprobado con:** navegación por cada ruta en Chrome.

### Lo que está bien

- Usa `<Link>` en lugar de `<a>`, así no recarga la página.
- Tiene una ruta `*` para direcciones que no existen.

### Errores y cómo corregirlos

> **El enlace Profile abre la página de error.** [App.jsx](src/App.jsx#L17), línea 17.
> **Por qué está mal:** lleva a `/profile`, pero la ruta exige un nombre: `/profile/:username`.
> **Cómo mejorarlo:** hacer opcional el parámetro con `?`.
>
> ```jsx
> <Route path='/profile/:username?' element={<Profile />} />
> ```
>
> También sirve cambiar el enlace a una dirección completa, como `/profile/ana`.

### Mejoras opcionales

- Usar `<NavLink>` para marcar la página actual en el menú.
- Separar los enlaces del menú, que aparecen pegados.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Rutas y parámetros](../../Guia%20de%20estudio%20-%20Teoria.md)
- `Link`, `useParams` y `useNavigate`

[Volver a los trabajos](../README.md)
