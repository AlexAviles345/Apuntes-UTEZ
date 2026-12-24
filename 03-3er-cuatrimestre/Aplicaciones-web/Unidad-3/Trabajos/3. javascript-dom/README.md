# JavaScript y el DOM

Un botón que cambia el título de la página sin volver a cargarla.

| Antes | Después del clic |
|---|---|
| ![Página con el título original](imagenes/01-antes.webp) | ![La misma página con el título modificado](imagenes/02-despues.webp) |

## Objetivo

El objetivo se deduce del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Detectar el clic | `addEventListener` en [main.js](Javascript/javascript/main.js) | Cumple |
| Cambiar el texto del título | `textContent` en el mismo archivo | Cumple |

## Cómo funciona

```js
document.getElementById('boton').addEventListener('click', function() {
    document.getElementById('titulo').textContent = 'Título Modificado';
});
```

1. Busca el botón por su `id`.
2. Le asigna una función que se ejecutará en cada clic. En ese momento todavía no se ejecuta.
3. Al hacer clic, la función busca el título y reemplaza su texto.

El cambio ocurre en la memoria del navegador. Al recargar, vuelve el título original.

El `<script>` está al final del `<body>`. Si estuviera en el `<head>`, el botón todavía no existiría, `getElementById` devolvería `null` y habría un error.

## Revisión del trabajo

**Resultado:** Cumple.
**Comprobado con:** Chrome, abriendo el archivo y también desde un servidor web.

### Lo que está bien

- El código está en un archivo aparte y no en un atributo `onclick`.
- Usa `textContent`, que no interpreta HTML y es seguro.

### Mejoras opcionales

> **Los acentos se rompen al publicar la página.** [index.html](Javascript/index.html), dentro de `<head>`.
> **Por qué pasa:** no declara la codificación. Al abrir el archivo, Chrome la adivina. Desde un servidor la interpreta como `windows-1252` y muestra «TÃ­tulo original».
> **Cómo mejorarlo:** agregar `<meta charset="UTF-8">` como primera línea del `<head>`.

- El párrafo con la clase `texto` no se usa. Sirve para practicar `document.querySelector('.texto')`.
- El título solo cambia una vez. Un buen siguiente paso es alternar entre los dos textos.

## Conceptos para repasar

- [El DOM y los eventos](../../../Unidad-2/Guia%20de%20estudio%20-%20Teoria.md#6-el-dom-y-los-eventos)

[Volver a los trabajos](../README.md)
