# Unidad 3 — Aplicaciones completas con React

Cómo pedir datos a un servidor, crear varias páginas, validar formularios, dar estilo con Tailwind y generar documentos.

## Tabla de Contenidos

1. [Pedir datos a una API](#1-pedir-datos-a-una-api)
2. [Cargando, éxito y error](#2-cargando-éxito-y-error)
3. [Rutas](#3-rutas)
4. [Parámetros en la dirección](#4-parámetros-en-la-dirección)
5. [Rutas protegidas](#5-rutas-protegidas)
6. [Formularios con React Hook Form](#6-formularios-con-react-hook-form)
7. [Validar con Yup](#7-validar-con-yup)
8. [Validación condicional](#8-validación-condicional)
9. [Tailwind CSS](#9-tailwind-css)
10. [Tablas de datos](#10-tablas-de-datos)
11. [Generar documentos PDF](#11-generar-documentos-pdf)
12. [Errores frecuentes](#12-errores-frecuentes)
13. [Preguntas de repaso](#13-preguntas-de-repaso)
14. [Para profundizar](#14-para-profundizar)

---

## 1. Pedir datos a una API

Una página se comunica con el servidor por medio de peticiones HTTP. El navegador incluye `fetch`. **axios** es una biblioteca que simplifica el trabajo:

| | `fetch` | axios |
|---|---|---|
| Convertir la respuesta | `await respuesta.json()` | `respuesta.data` |
| Error 404 o 500 | No falla: hay que revisar `respuesta.ok` | Lanza un error |
| Enviar un objeto | `JSON.stringify(datos)` y la cabecera | Se envía directamente |
| Instalación | Ninguna | `npm install axios` |

Una petición tarda, así que devuelve una **promesa**. Hay dos formas de esperarla:

```javascript
// Con then y catch
axios.get(url)
  .then((respuesta) => mostrar(respuesta.data))
  .catch(() => avisar('No se pudo cargar'))

// Con async y await
async function cargar() {
  try {
    const respuesta = await axios.get(url)
    mostrar(respuesta.data)
  } catch {
    avisar('No se pudo cargar')
  }
}
```

El código que está después de `.then(...)`, pero fuera de él, se ejecuta **antes** de que lleguen los datos.

Para practicar sin crear un servidor existe [JSONPlaceholder](https://jsonplaceholder.typicode.com/), con usuarios y publicaciones de ejemplo.

---

## 2. Cargando, éxito y error

Toda petición pasa por alguno de estos estados, y la página debe mostrar los tres:

```mermaid
stateDiagram-v2
    direction LR
    [*] --> Cargando
    Cargando --> Exito: llegan los datos
    Cargando --> Error: falla
    Error --> Cargando: reintentar
    Exito: Éxito
```

```jsx
function Usuario({ id }) {
  const [usuario, setUsuario] = useState(null)
  const [cargando, setCargando] = useState(true)
  const [error, setError] = useState(null)

  useEffect(() => {
    const control = new AbortController()
    setCargando(true)
    setError(null)

    axios.get(`https://jsonplaceholder.typicode.com/users/${id}`, { signal: control.signal })
      .then((r) => setUsuario(r.data))
      .catch((e) => { if (!axios.isCancel(e)) setError('No se pudo cargar') })
      .finally(() => { if (!control.signal.aborted) setCargando(false) })

    return () => control.abort()
  }, [id])

  if (cargando) return <p>Cargando…</p>
  if (error) return <p>{error}</p>
  return <h2>{usuario.name}</h2>
}
```

- `finally` se ejecuta en ambos casos. Si `setCargando(false)` solo está en el éxito, un error deja la página en «Cargando…».
- La limpieza cancela la petición si `id` cambia antes de recibir respuesta. Así no llega tarde un dato viejo.

### Códigos de respuesta

| Código | Significado |
|---|---|
| 200, 201 y 204 | Correcto, creado y correcto sin contenido |
| 400 | Los datos enviados no son válidos |
| 401 | Falta iniciar sesión |
| 403 | No tienes permiso |
| 404 | No existe |
| 500 | Falló el servidor |

---

## 3. Rutas

Una aplicación de React tiene un solo archivo HTML. **React Router** cambia lo que se ve según la dirección, sin recargar.

```bash
npm install react-router-dom
```

```jsx
<BrowserRouter>
  <nav>
    <Link to="/">Inicio</Link>
    <Link to="/acerca">Acerca de</Link>
  </nav>
  <Routes>
    <Route path="/" element={<Inicio />} />
    <Route path="/acerca" element={<Acerca />} />
    <Route path="*" element={<NoEncontrada />} />
  </Routes>
</BrowserRouter>
```

| Elemento | Para qué sirve |
|---|---|
| `BrowserRouter` | Conecta la aplicación con la dirección del navegador |
| `Routes` y `Route` | Relacionan una dirección con un componente |
| `Link` | Enlace que no recarga la página |
| `NavLink` | Igual, pero marca la página actual |
| `useNavigate` | Cambia de página desde el código |
| `path="*"` | Se usa si ninguna otra ruta coincide |

Con un `<a href>` normal la página se recarga y se pierde el estado.

> **Al publicar:** el servidor debe devolver `index.html` para cualquier dirección. Si no, abrir `/acerca` directamente da un error 404.

---

## 4. Parámetros en la dirección

Los dos puntos marcan una parte variable:

```jsx
<Route path="/usuarios/:id" element={<Usuario />} />
```

```jsx
const { id } = useParams()              // /usuarios/3   →  "3"
const [busqueda] = useSearchParams()    // ?pagina=2
const pagina = busqueda.get('pagina')   //               →  "2"
```

- Siempre llegan como **texto**.
- `:id?` hace opcional el parámetro.
- Al pasar de `/usuarios/3` a `/usuarios/4`, React conserva el mismo componente. Si un efecto usa `id`, debe tenerlo en sus dependencias.

---

## 5. Rutas protegidas

Una ruta protegida solo se muestra si hay sesión. Si no, envía al inicio:

```jsx
function Protegida({ sesion, children }) {
  return sesion ? children : <Navigate to="/" replace />
}

<Route path="/panel" element={
  <Protegida sesion={sesion}><Panel /></Protegida>
} />
```

`replace` evita que el botón «Atrás» regrese a la ruta prohibida.

Esto solo **oculta la pantalla**. El código está en el navegador y se puede leer o modificar. Los datos se protegen en el servidor, que debe comprobar la sesión en cada petición. Por eso nunca se escriben contraseñas ni claves en React.

---

## 6. Formularios con React Hook Form

Reduce el código de los formularios. No necesita un estado por campo.

```bash
npm install react-hook-form
```

```jsx
const { register, handleSubmit, watch, formState: { errors } } = useForm({
  defaultValues: { nombre: '' }
})

const guardar = (datos) => console.log(datos)

<form onSubmit={handleSubmit(guardar)}>
  <input {...register('nombre', { required: 'Escribe tu nombre' })} />
  <p>{errors.nombre?.message}</p>
  <button>Guardar</button>
</form>
```

| Función | Para qué sirve |
|---|---|
| `register` | Conecta un campo por su nombre |
| `handleSubmit` | Valida y, si todo es correcto, llama a tu función |
| `errors` | Guarda el error de cada campo |
| `watch` | Observa un campo y vuelve a dibujar si cambia |

---

## 7. Validar con Yup

**Yup** describe las reglas en un solo lugar, el **esquema**:

```bash
npm install yup @hookform/resolvers
```

```jsx
const esquema = yup.object({
  nombre: yup.string().trim().required('El nombre es requerido'),
  correo: yup.string().trim().required('El correo es requerido').email('Correo no válido'),
  edad: yup.number()
    .typeError('La edad es requerida')
    .integer('Debe ser un número entero')
    .min(18, 'La edad mínima es 18'),
  clave: yup.string().required('La contraseña es requerida').min(8, 'Mínimo 8 caracteres'),
  confirmar: yup.string().oneOf([yup.ref('clave')], 'Las contraseñas no coinciden')
})

const { register, handleSubmit, formState: { errors } } = useForm({
  resolver: yupResolver(esquema)
})
```

- `typeError` se usa cuando el dato no se puede convertir. Un campo de número vacío cae aquí.
- `trim` quita los espacios. Sin él, `required` acepta un texto de puros espacios.
- `ref` compara con otro campo.
- El esquema se define fuera del componente, para no crearlo en cada dibujado.

---

## 8. Validación condicional

`when` cambia las reglas de un campo según otro:

```jsx
const esquema = yup.object({
  masDatos: yup.boolean(),
  telefono: yup.string().when('masDatos', {
    is: true,
    then: (campo) => campo.required('Escribe tu teléfono').matches(/^\d{10}$/, 'Son 10 dígitos'),
    otherwise: (campo) => campo.strip()
  })
})
```

`strip` elimina el campo del resultado. Es necesario porque React Hook Form conserva el valor de un campo aunque desaparezca de la página.

---

## 9. Tailwind CSS

Da estilo con clases pequeñas, en lugar de escribir reglas en otro archivo. Para usarlo con Vite:

```bash
npm install tailwindcss @tailwindcss/vite
```

```javascript
// vite.config.js
export default defineConfig({ plugins: [react(), tailwindcss()] })
```

```css
/* src/index.css */
@import "tailwindcss";
```

| Clases | Efecto |
|---|---|
| `p-4`, `m-2`, `mt-1` | Espacio interior, exterior y superior |
| `flex justify-between items-center` | Elementos en fila, separados y centrados en vertical |
| `text-xl font-bold` | Tamaño y grosor del texto |
| `bg-blue-700 text-white` | Colores |
| `rounded-full` | Bordes redondos |
| `relative` y `absolute top-0 right-0` | Colocar un elemento sobre otro |
| `md:flex-row` | Solo en pantallas medianas o más grandes |
| `hover:bg-blue-800` | Solo al pasar el cursor |

> **Prioridad:** Tailwind 4 pone sus clases en capas de CSS, y las reglas que no están en una capa ganan. Si `index.css` conserva los estilos de la plantilla de Vite, su `h1` y su `button` le ganan a las clases. Borra esos estilos.

Al juntar texto y fondo, revisa que el contraste sea suficiente para leer.

---

## 10. Tablas de datos

Una tabla útil permite ordenar y dividir en páginas. **react-data-table-component** lo incluye:

```jsx
const columnas = [
  { name: 'ID', selector: (fila) => fila.id, sortable: true, width: '80px' },
  { name: 'Título', selector: (fila) => fila.title, sortable: true, wrap: true }
]

<DataTable columns={columnas} data={publicaciones} pagination />
```

- `selector` indica qué dato se usa para mostrar y ordenar.
- `wrap` permite que un texto largo use varias líneas.
- `pagination` muestra 10 filas a la vez.

Con miles de registros conviene que el servidor envíe solo una página.

---

## 11. Generar documentos PDF

**jsPDF** crea un PDF en el navegador, y **jspdf-autotable** le agrega tablas:

```jsx
function descargar(publicaciones) {
  const doc = new jsPDF()
  doc.setFontSize(18)
  doc.text('Publicaciones', 14, 18)
  autoTable(doc, {
    head: [['ID', 'Título']],
    body: publicaciones.map((p) => [p.id, p.title]),
    startY: 25
  })
  doc.save('publicaciones.pdf')
}
```

- Las medidas están en milímetros: primero la distancia desde la izquierda y después desde arriba.
- `head` y `body` son arreglos de filas.
- `startY` debe dejar espacio para el título.
- La tabla se divide en páginas y repite el encabezado.

Usa los datos que ya están en el estado. No hace falta pedirlos otra vez.

---

## 12. Errores frecuentes

| Error | Qué ocurre | Solución |
|---|---|---|
| Cambiar de pantalla fuera de `.then` | Se ven campos vacíos | Hacerlo dentro, con los datos listos |
| Quitar «Cargando…» solo en el éxito | Se queda para siempre si falla | Usar `finally` |
| `<Link to="/perfil">` con la ruta `/perfil/:id` | Página de error | Enlace completo o `:id?` |
| `useEffect(..., [])` que usa `id` | No cambia al pasar a otro usuario | `[id]` |
| Proteger solo el botón o el formulario de entrada | La dirección se abre directamente | Proteger la ruta y también el servidor |
| `typeError("")` | El campo falla sin explicar por qué | Escribir un mensaje |
| Mezclar Tailwind con los estilos de la plantilla | Algunas clases no se notan | Borrar los estilos de la plantilla |
| Buscar con `startsWith` | No encuentra apellidos ni minúsculas | `toLowerCase()` e `includes` |

---

## 13. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre axios y fetch con un error 404?</summary>

axios lanza un error y se llega a `catch`. `fetch` termina con normalidad y hay que revisar `respuesta.ok`.

</details>

<details>
<summary>¿Por qué usar Link en vez de un enlace normal?</summary>

`Link` cambia la dirección sin recargar, así que la aplicación conserva su estado.

</details>

<details>
<summary>¿Una ruta protegida en React es suficiente para cuidar los datos?</summary>

No. Solo oculta la pantalla. El servidor debe comprobar la sesión en cada petición.

</details>

<details>
<summary>¿Qué hace resolver en useForm?</summary>

Conecta el formulario con un esquema externo. Antes de enviar, valida los datos y llena `errors`.

</details>

<details>
<summary>¿Por qué un campo oculto puede seguir en los datos del formulario?</summary>

React Hook Form conserva su valor al quitarlo de la página. Se evita con `strip` en el esquema o con `shouldUnregister: true`.

</details>

<details>
<summary>¿Qué pasa si startY es menor que la posición del título?</summary>

La tabla se dibuja encima del título. No se acomoda sola.

</details>

---

## 14. Para profundizar

- [Documentación de axios](https://axios-http.com/es/docs/intro).
- [React Router](https://reactrouter.com/).
- [React Hook Form](https://react-hook-form.com/get-started).
- [Yup](https://github.com/jquense/yup).
- [Tailwind CSS con Vite](https://tailwindcss.com/docs/installation/using-vite).
- [jsPDF](https://github.com/parallax/jsPDF) y [jsPDF-AutoTable](https://github.com/simonbengtsson/jsPDF-AutoTable).
- [Trabajos de la unidad](Trabajos/README.md).

[Volver a la materia](../README.md)
