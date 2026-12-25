# Bootstrap: tarjeta de Pokémon

Página con la ficha de un Pokémon. Practica tarjetas, listas, insignias, tablas y flexbox.

## Objetivo

Objetivo inferido de la página.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Usar una tarjeta con encabezado y pie | [index.html](pagina/index.html#L14) | Cumple |
| Colocar imagen y texto lado a lado | [index.html](pagina/index.html#L20), líneas 20 a 72 | Cumple |
| Adaptarse a distintos tamaños | [index.html](pagina/index.html#L36), líneas 36 y 44 | Cumple parcialmente |
| Mostrar datos correctos | [index.html](pagina/index.html#L68), línea 68 | Cumple parcialmente |

El dibujo es una ilustración de ejemplo.

## Cómo funciona

![Tarjeta en una computadora: imagen a la izquierda y datos a la derecha](imagenes/01-computadora.webp)

`flex-column` pone un elemento debajo del otro y `flex-md-row` los pone en fila desde 768 px. Así, en el teléfono la imagen queda arriba:

![La misma tarjeta en un teléfono, con la imagen arriba](imagenes/02-telefono.webp)

| Componente | Dónde se usa |
|---|---|
| `card` | Toda la ficha |
| `list-group` | Separa el nombre de los detalles |
| `badge` | Número, tipo y debilidades |
| `table table-sm` | Altura, peso, categoría y habilidad |

## Ejecución

Abre [index.html](pagina/index.html) en el navegador. Bootstrap 5.3.3 se carga desde internet.

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Se ve bien en teléfono y computadora. En pantallas medianas se desborda, y un dato no corresponde.
**Comprobado con:** la página en 390, 800 y 1300 px de ancho.

### Lo que está bien

- Combina varios componentes sin escribir CSS adicional, salvo los colores de las insignias.
- Usa la cuadrícula con puntos de corte distintos para cada sección.

### Errores y cómo corregirlos

> **La tabla se sale de la tarjeta en pantallas medianas.** [index.html](pagina/index.html#L45), línea 45.
> **Por qué está mal:** a unos 800 px, la columna es más angosta que la tabla.
>
> ![Tabla que sobresale por el borde derecho de la tarjeta](imagenes/03-tableta.webp)
>
> **Cómo mejorarlo:** envolverla en un contenedor que permita desplazarla.
>
> ```html
> <div class="table-responsive">
>   <table class="table table-sm">…</table>
> </div>
> ```

> **La descripción es de otro Pokémon.** [index.html](pagina/index.html#L68), línea 68.
> **Por qué está mal:** el aura de la luna y los anillos que brillan describen a Umbreon, no a Growlithe.
> **Cómo mejorarlo:** revisar que la ficha tomada como referencia sea la correcta.

> **Pide un archivo que no existe.** [index.html](pagina/index.html#L82), línea 82.
> **Por qué está mal:** la carpeta `src/js` no está en el proyecto y el navegador responde con un error 404. No se nota porque ningún componente de la página necesita JavaScript.
> **Cómo mejorarlo:** quitar la línea, o agregar el archivo si después se usa un menú o una ventana modal.

### Mejoras opcionales

- `lang="en"` debería ser `lang="es"`.
- La insignia "Fuego" es negra. Un tono rojo o naranja mantendría el criterio de color de las demás.

## Conceptos para repasar

- [Bootstrap](../../Guia%20de%20estudio%20-%20Teoria.md#11-bootstrap)

[Volver a los trabajos](../README.md)
