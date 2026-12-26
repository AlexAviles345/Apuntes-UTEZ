# Rutas dinámicas

Perfil que se carga según el número que aparece en la dirección.

## Objetivo

| Requisito | Estado |
|---|---|
| Leer el `id` de la dirección | Cumple |
| Pedir ese usuario a la API | Cumple parcialmente |
| Mostrar sus datos | Cumple |
| Avisar si no existe | Cumple |

## Cómo funciona

La ruta `/users/:id` acepta cualquier valor. `useParams` lo entrega y se usa en la petición:

```jsx
axios.get(`https://jsonplaceholder.typicode.com/users/${id}`)
```

![Datos del usuario número 3](imagenes/usuario.webp)

Hay usuarios del 1 al 10. Con otro número aparece un aviso.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173/users/1`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Funciona al abrir una dirección, pero no al pasar de un usuario a otro.
**Comprobado con:** ejecución en Chrome con usuarios válidos, uno inexistente y un cambio de `/users/3` a `/users/4`.

### Lo que está bien

- Arma la dirección con una plantilla de texto.
- Maneja el error de la petición.

### Errores y cómo corregirlos

> **No se actualiza al cambiar de usuario.** [Perfil.jsx](src/Perfil.jsx#L21), línea 21.
> **Por qué está mal:** el efecto usa `id` y no lo declara en sus dependencias. Al ir de `/users/3` a `/users/4` sin recargar, sigue mostrando al 3.
> **Cómo mejorarlo:** ```jsx
> }, [id])
> ```
>
> Probado: ahora muestra a la persona correcta.

> **La dirección principal está en blanco.** [App.jsx](src/App.jsx#L12), línea 12.
> **Por qué está mal:** solo existe `/users/:id`. En `/` no se muestra nada.
> **Cómo mejorarlo:** agregar una ruta de inicio que lleve al primer usuario, o una lista con enlaces.
>
> ```jsx
> <Route path='/' element={<Navigate to='/users/1' replace />} />
> ```

### Mejoras opcionales

- Con un usuario que no existe, mostrar un mensaje en la página en vez de los campos vacíos.
- Quitar `navigate`, que no se usa.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Parámetros en las rutas](../../Guia%20de%20estudio%20-%20Teoria.md)
- Dependencias de `useEffect`

[Volver a los trabajos](../README.md)
