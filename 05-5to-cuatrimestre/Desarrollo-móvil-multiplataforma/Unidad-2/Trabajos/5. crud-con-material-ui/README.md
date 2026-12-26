# CRUD con Material UI

Tres pantallas para agregar, editar y borrar registros. Usan los componentes de [Material UI](https://mui.com/material-ui/).

![CRUD de productos con sus botones de editar y borrar](imagenes/productos.webp)

## Objetivo

| Requisito | Estado |
|---|---|
| Ver, agregar, editar y borrar usuarios | Cumple parcialmente |
| Hacer lo mismo con productos | Cumple parcialmente |
| Hacer lo mismo con tareas | Cumple parcialmente |
| Usar Material UI | Cumple |

## Cómo funciona

Las tres versiones tienen la misma estructura. En `usuarios` es así:

| Archivo | Responsabilidad |
|---|---|
| [Home.jsx](usuarios/src/pages/Home.jsx) | Guarda la lista y las funciones que la cambian |
| [UserTable.jsx](usuarios/src/components/UserTable.jsx) | Dibuja la tabla y avisa qué botón se presionó |
| [UserModal.jsx](usuarios/src/components/UserModal.jsx) | Formulario para agregar o editar |
| [users.js](usuarios/src/data/users.js) | Datos iniciales |

La tabla y el formulario no cambian la lista. Llaman a funciones que reciben de `Home`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. Cada versión se ejecuta por separado, por ejemplo:

```bash
cd usuarios
npm install
npm run dev
```

Después abre `http://localhost:5173`. Las otras versiones están en `productos` y `tareas`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las cuatro operaciones funcionan, pero al combinarlas se pueden borrar registros de más.
**Comprobado con:** compilación y ejecución en Chrome de las tres versiones. Las correcciones se probaron en la de usuarios.

### Lo que está bien

- Separa los datos, la tabla y el formulario.
- El mismo formulario sirve para agregar y para editar.
- Crea listas nuevas con `map` y `filter`, sin modificar el estado directamente.

### Errores y cómo corregirlos

> **Borrar un registro puede borrar dos.** [Home.jsx](usuarios/src/pages/Home.jsx#L37), línea 37.
> **Por qué está mal:** el identificador nuevo es el tamaño de la lista más uno. Si hay tres registros y se borra el primero, el siguiente que se agrega recibe el 3, que ya existe. Al borrarlo desaparecen los dos. Pasa en las tres versiones.
> **Cómo mejorarlo:** usar un identificador que no se repita:
>
> ```js
> setUsers([...users, { ...user, id: crypto.randomUUID() }]);
> ```
>
> `crypto.randomUUID()` necesita `localhost` o HTTPS. Probado: solo se borra el registro elegido.

> **«Agregar» abre los datos de otro usuario.** [Home.jsx](usuarios/src/pages/Home.jsx#L56), línea 56.
> **Por qué está mal:** al cancelar una edición se cierra la ventana, pero el usuario sigue seleccionado. El siguiente «Agregar» abre «Editar Usuario» con sus datos. En productos y tareas ya está resuelto.
> **Cómo mejorarlo:** quitar la selección al cerrar y preparar el formulario cada vez que se abre.
>
> ```jsx
> const cerrarModal = () => {
>   setModalOpen(false);
>   setSelectedUser(null);
> };
> ```
>
> En `UserModal.jsx`:
>
> ```jsx
> useEffect(() => {
>   setFormData(user ?? { name: '', email: '' });
> }, [user, open]);
> ```

> **Se pueden guardar registros vacíos.** [UserModal.jsx](usuarios/src/components/UserModal.jsx#L15-L18), líneas 15 a 18.
> **Por qué está mal:** no se revisa lo escrito. Con todos los campos vacíos se agrega una fila en blanco.
> **Cómo mejorarlo:** revisar antes de guardar y mostrar un mensaje. Por ejemplo: `if (!formData.name.trim()) { setError("Escribe un nombre"); return; }`.

> **El formulario se reinicia con campos de otro.** [ProductModal.jsx](productos/src/components/ProductModal.jsx#L12), línea 12 y [TaskModal.jsx](tareas/src/components/TaskModal.jsx#L5), línea 5.
> **Por qué está mal:** productos se limpia con `name` y `email`, y tareas empieza con cantidad y precio. Los campos que faltan pasan a `undefined` y React avisa en la consola.
> **Cómo mejorarlo:** declarar los campos una vez, por ejemplo `const vacio = { name: "", quantity: "", price: "" }`, y usar esa constante en los tres lugares.

> **Compilar tarda más de lo necesario.** [UserTable.jsx](usuarios/src/components/UserTable.jsx#L3), línea 3.
> **Por qué está mal:** la línea importa desde el paquete completo de iconos, que tiene miles de archivos. En la prueba, la compilación tardó 2 min 9 s.
> **Cómo mejorarlo:** importar cada icono por su ruta. La compilación de la versión corregida tardó 9 s.
>
> ```js
> import Edit from '@mui/icons-material/Edit';
> import Delete from '@mui/icons-material/Delete';
> ```

### Mejoras opcionales

- Pedir confirmación antes de borrar.
- Guardar la lista en `localStorage` o en una API. Al recargar se pierden los cambios.
- Validar cantidad y precio como números.
- Agregar `aria-label` a los botones de icono.

### Configuración modificada

- Se quitaron ESLint y los archivos de ejemplo de la plantilla de Vite que el trabajo no usa.
- En los datos de ejemplo de tareas se cambiaron los nombres de los maestros.

## Conceptos para repasar

- [El patrón de un CRUD](../../Guia%20de%20estudio%20-%20Teoria.md#3-el-patrón-de-un-crud)
- [Material UI](../../Guia%20de%20estudio%20-%20Teoria.md#4-material-ui)
- Pasar funciones como propiedades

[Volver a los trabajos](../README.md)
