# Examen: registro con validación

Formulario que valida nombre, correo y contraseña, y muestra los datos en otro componente.

## Objetivo

| Requisito | Estado |
|---|---|
| Validar que el nombre no esté vacío | Cumple parcialmente |
| Validar el correo | Cumple parcialmente |
| Validar que la contraseña tenga más de 6 caracteres | Cumple parcialmente |
| Mostrar un mensaje en cada error | Cumple |
| Enviar los datos a otro componente por props | Cumple |

## Cómo funciona

Cada campo tiene dos estados: su valor y si es válido. La validación ocurre al escribir. El botón revisa los tres resultados y muestra [OtroComponente.jsx](src/OtroComponente.jsx).

![Mensajes de error en los tres campos](imagenes/errores.webp)

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Valida mientras se escribe, pero permite registrar el formulario vacío.
**Comprobado con:** ejecución en Chrome con el formulario vacío, con datos inválidos y con datos correctos.

### Lo que está bien

- Muestra cada mensaje junto a su campo.
- Pasa los datos por props a un componente separado.
- Deja escrito en un comentario que la validación del correo no quedó como se quería.

### Errores y cómo corregirlos

> **Se puede registrar sin escribir nada.** [App.jsx](src/App.jsx#L6), líneas 6 a 8.
> **Por qué está mal:** los tres campos empiezan como válidos y solo se revisan al escribir. Con el formulario vacío, el botón lo acepta.
> **Cómo mejorarlo:** calcular los errores a partir de los valores y revisarlos al enviar. El código está más abajo.

> **Acepta correos incompletos.** [App.jsx](src/App.jsx#L42), línea 42.
> **Por qué está mal:** el patrón usa `*`, que significa «cero o más», y no marca inicio ni fin. Acepta `a@` y hasta `@`. Es lo que menciona el comentario «No funciona como yo queria».
> **Cómo mejorarlo:** exigir texto antes y después de la arroba, y un punto.
>
> ```javascript
> /^[^\s@]+@[^\s@]+\.[^\s@]+$/
> ```

> **Conserva el valor anterior cuando el nuevo es inválido.** [App.jsx](src/App.jsx#L18), líneas 18 a 51.
> **Por qué está mal:** si se borra el nombre «Ana», el estado sigue siendo «Ana». Lo que se ve en el campo y lo guardado ya no coinciden.
> **Cómo mejorarlo:** guardar siempre lo escrito y calcular los errores.
>
> ```jsx
> const [nombre, setNombre] = useState("")
> const [intentado, setIntentado] = useState(false)
> const [registrado, setRegistrado] = useState(null)
>
> const errores = {
>   nombre: nombre.trim() === "" && "El nombre no debe estar vacio",
>   correo: !/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(correo) && "El correo debe ser valido",
>   contraseña: contraseña.length <= 6 && "La contraseña debe ser mayor de 6 caracteres"
> }
>
> const registrarFinal = (e) => {
>   e.preventDefault()
>   setIntentado(true)
>   if (!errores.nombre && !errores.correo && !errores.contraseña) {
>     setRegistrado({ nombre, correo })
>   }
> }
>
> <input value={nombre} onChange={(e) => setNombre(e.target.value)} />
> {intentado && errores.nombre && <p>{errores.nombre}</p>}
> ```
>
> Probado: bloquea el formulario vacío y `a@`.

> **Muestra la contraseña.** [App.jsx](src/App.jsx#L80), línea 80, y [OtroComponente.jsx](src/OtroComponente.jsx#L13), línea 13.
> **Por qué está mal:** el campo es de tipo `text` y la contraseña se imprime en la página.
> **Cómo mejorarlo:** usar `type="password"` y no mostrarla después.

### Mejoras opcionales

- Los datos mostrados cambian al seguir escribiendo. Conviene guardar una copia al registrar, como en el ejemplo.
- Quitar el `console.log` y el código comentado.
- Usar un `<form>` y unir cada etiqueta con su campo.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Formularios y validación](../../Guia%20de%20estudio%20-%20Teoria.md)
- Expresiones regulares: `*`, `+`, `^` y `$`
- Props

[Volver a los trabajos de la unidad](../../Trabajos/README.md)
