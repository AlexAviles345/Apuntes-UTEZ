# Formulario con Yup

Registro que valida cada campo con reglas y muestra sus errores.

## Objetivo

| Requisito | Estado |
|---|---|
| Pedir nombre, correo, edad y contraseña dos veces | Cumple |
| Validar cada campo | Cumple parcialmente |
| Mostrar el mensaje de cada error | Cumple parcialmente |
| Comprobar que las contraseñas coincidan | Cumple |

## Cómo funciona

Se reparte el trabajo entre dos bibliotecas:

- **React Hook Form** registra los campos y controla el envío.
- **Yup** describe las reglas en un esquema.

`yupResolver` las une. Si algo no cumple, `handleSubmit` no llama a `onSubmit` y los mensajes quedan en `errors`.

![Mensajes al enviar el formulario vacío](imagenes/errores.webp)

En la imagen, el campo de edad está vacío y no muestra ningún mensaje.

## Ejecución

Necesita [Node.js](https://nodejs.org/) 20 o posterior. En esta carpeta:

```bash
npm install
npm run dev
```

Después abre `http://localhost:5173`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Las reglas funcionan, con un mensaje faltante y algunos datos que no debería aceptar.
**Comprobado con:** ejecución en Chrome con el formulario vacío, con datos inválidos y con datos correctos.

### Lo que está bien

- Compara las contraseñas con `yup.ref`.
- Pide un número entero y una edad mínima.
- Muestra cada mensaje junto a su campo.

### Errores y cómo corregirlos

> **La edad vacía no muestra mensaje.** [Form.jsx](src/components/Form.jsx#L14), línea 14.
> **Por qué está mal:** un campo vacío no se puede convertir en número y se usa el mensaje de `typeError`, que está vacío. No deja enviar y no explica por qué.
> **Cómo mejorarlo:** poner el texto: `.typeError("La edad es requerida")`.

> **Acepta un nombre con solo espacios.** [Form.jsx](src/components/Form.jsx#L9), línea 9.
> **Por qué está mal:** `required` revisa que haya algún carácter, y un espacio lo es.
> **Cómo mejorarlo:** agregar `.trim()` antes: `yup.string().trim().required(...)`.

> **Limita la contraseña a 10 caracteres.** [Form.jsx](src/components/Form.jsx#L16), líneas 16 y 17.
> **Por qué está mal:** permite contraseñas de 4 y rechaza las largas, que son más seguras.
> **Cómo mejorarlo:** pedir al menos 8 y quitar `max`, o usar un límite amplio como 64.

### Mejoras opcionales

- Definir el esquema fuera del componente. Ahora se crea otra vez en cada dibujado.
- `email()` acepta `a@b`. Para exigir un punto, agregar `.matches(/\.[a-z]{2,}$/i)`.
- Agregar etiquetas `<label>`: el texto de ejemplo desaparece al escribir.

### Configuración modificada

Se quitaron los iconos y archivos de ejemplo de la plantilla de Vite que el trabajo no usa, junto con ESLint.

## Conceptos para repasar

- [Validar formularios](../../Guia%20de%20estudio%20-%20Teoria.md)
- `register`, `handleSubmit` y `errors`
- Esquemas de validación

[Volver a los trabajos](../README.md)
