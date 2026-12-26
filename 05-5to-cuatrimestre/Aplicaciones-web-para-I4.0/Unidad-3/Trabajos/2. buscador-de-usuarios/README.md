# Buscador de usuarios

Lista de usuarios que se filtra mientras se escribe.

## Objetivo

| Requisito | Estado |
|---|---|
| Cargar los usuarios de una API | Cumple |
| Filtrarlos por nombre al escribir | Cumple parcialmente |
| Mostrar todos si la búsqueda está vacía | Cumple |

## Cómo funciona

Al abrir la página, `useEffect` pide 10 usuarios de prueba a [JSONPlaceholder](https://jsonplaceholder.typicode.com/). Se guardan dos listas: `users`, con todos, y `usuariosFiltrados`, con lo que se muestra.

![Lista filtrada con la letra C mayúscula](imagenes/buscador.webp)

Con `C` aparecen tres usuarios. El campo se lee con `useRef`.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Filtra, pero solo si se escriben las mayúsculas exactas del inicio del nombre.
**Comprobado con:** ejecución en Chrome con varias búsquedas.

### Lo que está bien

- Conserva la lista completa. Por eso puede volver a mostrarla sin pedirla otra vez.
- Usa el `id` de cada usuario como `key`.

### Errores y cómo corregirlos

> **Distingue mayúsculas y solo busca al inicio.** [App.jsx](src/App.jsx#L26), línea 26.
> **Por qué está mal:** `c` no encuentra a nadie y `Howell`, un apellido, tampoco.
> **Cómo mejorarlo:** convertir ambos textos a minúsculas y usar `includes`. El código está en el siguiente punto.

> **La búsqueda se pierde si los datos llegan después.** [App.jsx](src/App.jsx#L18), línea 18.
> **Por qué está mal:** al llegar la respuesta se muestran todos, aunque el campo ya tenga texto. Con internet lento, la lista no corresponde a lo escrito.
> **Cómo mejorarlo:** guardar solo lo que se escribe y calcular la lista en cada dibujado. Así no hay dos listas que se contradigan.
>
> ```jsx
> const [buscado, setBuscado] = useState('')
> const texto = buscado.trim().toLowerCase()
> const filtrados = users.filter((user) => user.name.toLowerCase().includes(texto))
>
> <input value={buscado} onChange={(e) => setBuscado(e.target.value)} />
> ```
>
> Probado: encuentra con `cl` y con `howell`, también si se escribe antes de que carguen los datos.

> **Usa párrafos dentro de una lista.** [App.jsx](src/App.jsx#L39), línea 39.
> **Por qué está mal:** un `<ul>` solo debe contener `<li>`. Los lectores de pantalla no anuncian cuántos elementos hay.
> **Cómo mejorarlo:** cambiar `<p>` por `<li>`.

### Mejoras opcionales

- Agregar `.catch` para avisar si la API no responde.
- Mostrar «Sin resultados» cuando el filtro no encuentra a nadie.
- Unir la etiqueta con el campo mediante `htmlFor` e `id`.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Pedir datos con axios](../../Guia%20de%20estudio%20-%20Teoria.md)
- `filter`, `startsWith` e `includes`
- Estado derivado: calcular en lugar de guardar

[Volver a los trabajos](../README.md)
