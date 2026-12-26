# Casilla condicional

Formulario que pide un teléfono solo si se marca una casilla.

## Objetivo

| Requisito | Estado |
|---|---|
| Mostrar un campo extra al marcar la casilla | Cumple |
| Ocultarlo al desmarcarla | Cumple parcialmente |
| Investigar la validación condicional de Yup | Sin resolver |

## Cómo funciona

`watch('extraInfo', false)` observa la casilla y vuelve a dibujar cuando cambia. Con ese valor se decide si aparece el teléfono:

```jsx
{showExtraInfo && <input type='text' placeholder='Telefono...' {...register("phone")} />}
```

![Formulario con la casilla marcada y el campo de teléfono](imagenes/casilla.webp)

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. El campo aparece y se oculta, pero no se valida y su valor se envía aunque esté oculto.
**Comprobado con:** ejecución en Chrome, revisando los datos que entrega el formulario.

### Lo que está bien

- Usa `watch` en lugar de crear otro estado.
- Define valores iniciales con `defaultValues`.

### Errores y cómo corregirlos

> **Envía el teléfono aunque la casilla esté desmarcada.** [App.jsx](src/App.jsx#L29), línea 29.
> **Por qué está mal:** React Hook Form conserva el valor de los campos que se quitan. Al escribir un teléfono y desmarcar, sigue en los datos.
> **Cómo mejorarlo:** aplicar una regla que dependa de la casilla, como en el siguiente punto.

> **Falta la validación condicional.** [App.jsx](src/App.jsx#L19), línea 19.
> **Por qué está mal:** quedó como pendiente en un comentario. Con la casilla marcada se puede enviar el teléfono vacío.
> **Cómo mejorarlo:** `when` cambia las reglas de un campo según el valor de otro.
>
> ```jsx
> const schema = yup.object({
>   extraInfo: yup.boolean(),
>   phone: yup.string().when('extraInfo', {
>     is: true,
>     then: (campo) => campo
>       .required('El telefono es requerido')
>       .matches(/^\d{10}$/, 'Deben ser 10 digitos'),
>     otherwise: (campo) => campo.strip()
>   })
> })
>
> const { register, watch, handleSubmit, formState: { errors } } = useForm({
>   resolver: yupResolver(schema)
> })
> ```
>
> `strip()` quita el campo de los datos. Requiere instalar `yup` y `@hookform/resolvers`. Probado en ambos casos.

### Mejoras opcionales

- Mostrar los datos enviados. Ahora solo escribe en la consola si la casilla estaba marcada.
- Unir la etiqueta con su casilla mediante `htmlFor`.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint. El nombre de ejemplo se cambió por uno ficticio.

## Conceptos para repasar

- [Validación condicional](../../Guia%20de%20estudio%20-%20Teoria.md)
- `watch`
- Dibujado condicional con `&&`

[Volver a los trabajos](../README.md)
