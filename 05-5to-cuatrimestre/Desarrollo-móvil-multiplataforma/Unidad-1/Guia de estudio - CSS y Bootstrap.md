# CSS y Bootstrap

Cómo dar estilo a una página, acomodar sus partes, animarla y adaptarla a cualquier pantalla. La segunda parte explica Bootstrap con ejemplos listos para copiar.

HTML y JavaScript están en el [repaso web](Guia%20de%20estudio%20-%20Repaso%20web.md).

## Tabla de Contenidos

**CSS**

1. [Selectores](#1-selectores)
2. [Qué regla gana](#2-qué-regla-gana)
3. [Modelo de caja](#3-modelo-de-caja)
4. [Display y position](#4-display-y-position)
5. [Flexbox](#5-flexbox)
6. [Grid](#6-grid)
7. [Unidades de medida](#7-unidades-de-medida)
8. [Variables](#8-variables)
9. [Transiciones y animaciones](#9-transiciones-y-animaciones)
10. [Diseño adaptable](#10-diseño-adaptable)
11. [Media queries](#11-media-queries)

**Bootstrap**

12. [Cuadrícula](#12-cuadrícula)
13. [Colores y clases de ayuda](#13-colores-y-clases-de-ayuda)
14. [Componentes](#14-componentes)
15. [Formularios](#15-formularios)
16. [Errores frecuentes](#16-errores-frecuentes)
17. [Preguntas de repaso](#17-preguntas-de-repaso)
18. [Para profundizar](#18-para-profundizar)

---

## 1. Selectores

Un selector indica a qué elementos se aplica una regla.

| Selector | A qué se aplica |
|---|---|
| `p` | Todos los párrafos |
| `.aviso` | Elementos con `class="aviso"` |
| `#menu` | El elemento con `id="menu"` |
| `[type="email"]` | Elementos con ese atributo |
| `nav a` | Enlaces dentro de `nav`, a cualquier nivel |
| `nav > a` | Enlaces que son hijos directos de `nav` |
| `h2 + p` | El párrafo que sigue justo después de un `h2` |
| `h1, h2` | Los dos |

Las **pseudoclases** describen un estado o una posición:

| Pseudoclase | Cuándo se aplica |
|---|---|
| `:hover` | El cursor está encima |
| `:focus-visible` | Se llegó al elemento con el teclado |
| `:disabled` | El campo o botón está desactivado |
| `:first-child`, `:last-child` | Es el primero o el último |
| `:nth-child(even)` | Está en una posición par. Útil para filas de tablas |

```css
a:hover {
  color: green;
}
```

---

## 2. Qué regla gana

Cuando dos reglas cambian lo mismo, CSS elige en este orden:

| Prioridad | Regla | Ejemplo |
|---|---|---|
| 1 | Con `!important` | `color: red !important` |
| 2 | Escrita en la etiqueta | `style="color: blue"` |
| 3 | Por `id` | `#titulo` |
| 4 | Por clase, atributo o pseudoclase. Valen lo mismo | `.titulo`, `[type]`, `:hover` |
| 5 | Por etiqueta | `h1` |

Si empatan, gana la que está escrita **al final**.

```html
<style>
  .titulo { color: teal; }
</style>
<h1 class="titulo" style="color: blue">Se ve azul</h1>
```

Con `color: teal !important` se vería verde azulado. Aun así, conviene evitar `!important`: la única forma de cambiarlo después es otro `!important`.

Dos clases pesan más que una: `.menu .activo` gana a `.activo`.

---

## 3. Modelo de caja

Cada elemento es un rectángulo con cuatro capas, de adentro hacia afuera:

| Capa | Qué es |
|---|---|
| Contenido | El texto o la imagen |
| `padding` | Espacio entre el contenido y el borde |
| `border` | El borde |
| `margin` | Espacio con los demás elementos |

```css
.caja {
  width: 300px;
  padding: 20px;
  border: 5px solid black;
  margin: 10px;
  box-sizing: border-box;
}
```

| `box-sizing` | Ancho total de la caja | Por qué |
|---|---|---|
| `content-box` (inicial) | 350 px | 300 + 20 + 20 + 5 + 5 |
| `border-box` | 300 px | El ancho ya incluye relleno y borde |

El margen nunca se cuenta dentro del ancho.

---

## 4. Display y position

**`display` decide cómo ocupa espacio un elemento:**

| Valor | Comportamiento |
|---|---|
| `block` | Ocupa toda la línea. Así son `div`, `p` y `h1` |
| `inline` | Ocupa solo su contenido y no acepta ancho ni alto. Así son `a` y `span` |
| `inline-block` | Va en la misma línea, pero acepta ancho y alto |
| `flex` | Acomoda a sus hijos en una dirección |
| `grid` | Acomoda a sus hijos en filas y columnas |
| `none` | No se muestra ni ocupa espacio |

**`position` decide desde dónde se mueve:**

| Valor | Referencia | Ejemplo |
|---|---|---|
| `static` (inicial) | Su lugar normal. Ignora `top` y `left` | Casi todo |
| `relative` | Su propio lugar, que sigue reservado | Mover un icono unos píxeles |
| `absolute` | El ancestro más cercano que tenga `position` | Un número sobre un icono |
| `fixed` | La ventana. No se mueve al bajar | Un botón de ayuda |
| `sticky` | Es normal hasta llegar a un borde y ahí se queda | El encabezado de una tabla |

```html
<style>
  .carrito { position: relative; display: inline-block; }
  .cantidad { position: absolute; top: -8px; right: -8px; }
  .encabezado { position: sticky; top: 0; }
</style>
<div class="carrito">Carrito <span class="cantidad">3</span></div>
```

Si `.carrito` no tuviera `position: relative`, el número se iría a la esquina de la página.

`z-index` decide cuál queda encima. Solo funciona si el elemento tiene `position` o está dentro de un contenedor flex o grid.

---

## 5. Flexbox

Acomoda elementos en **una** dirección. Se activa en el contenedor:

```css
.menu {
  display: flex;
  flex-direction: row;
  justify-content: space-between;
  align-items: center;
  gap: 12px;
}
```

El **eje principal** sigue la dirección de `flex-direction`. El **transversal** es el contrario.

| Propiedad | Qué controla | Valores |
|---|---|---|
| `flex-direction` | La dirección | `row`, `column`, `row-reverse`, `column-reverse` |
| `justify-content` | La posición en el eje principal | `flex-start`, `center`, `flex-end`, `space-between`, `space-around`, `space-evenly` |
| `align-items` | La posición en el eje transversal | `stretch`, `center`, `flex-start`, `flex-end` |
| `flex-wrap` | Si pasan a otra línea | `nowrap`, `wrap` |
| `gap` | La separación | `12px` |

En los hijos:

| Propiedad | Qué hace |
|---|---|
| `flex: 1` | Ocupa el espacio libre. Si varios lo tienen, se reparte |
| `align-self` | Cambia la alineación de uno solo |
| `margin-left: auto` | Lo empuja al extremo derecho |

Para practicar jugando: [Flexbox Froggy](https://flexboxfroggy.com/#es).

---

## 6. Grid

Acomoda en filas y columnas a la vez.

```css
.pagina {
  display: grid;
  grid-template-columns: 1fr 2fr;
  grid-template-rows: auto 1fr;
  gap: 10px;
}

.encabezado {
  grid-column: 1 / 3;
}
```

- `fr` es una parte del espacio disponible. Con `1fr 2fr`, la segunda columna mide el doble.
- `grid-column: 1 / 3` va de la línea 1 a la línea 3: ocupa dos columnas. `span 2` hace lo mismo.
- `grid-row` funciona igual, con las filas.

**Tantas columnas como quepan,** sin escribir reglas para cada pantalla:

```css
.galeria {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(250px, 1fr));
  gap: 20px;
}
```

| Necesitas | Usa |
|---|---|
| Un menú, una fila de botones o centrar algo | Flexbox |
| Una galería o la estructura de la página | Grid |

Para practicar jugando: [Grid Garden](https://cssgridgarden.com/#es).

---

## 7. Unidades de medida

**Absolutas:** siempre miden lo mismo.

| Unidad | Equivale a | Uso |
|---|---|---|
| `px` | Un punto de la pantalla | Bordes y detalles pequeños |
| `in` | 96 px | Impresión |
| `cm` | 37.8 px | Impresión |
| `mm` | 3.78 px | Impresión |

**Relativas:** dependen de otro valor.

| Unidad | Depende de | Ejemplo |
|---|---|---|
| `%` | El elemento que lo contiene | `width: 50%` ocupa la mitad |
| `em` | El tamaño de letra del propio elemento | Con letra de 16 px, `2em` son 32 px |
| `rem` | El tamaño de letra de la página | Igual en todas partes |
| `vw` | El ancho de la ventana | `100vw` es todo el ancho |
| `vh` | El alto de la ventana | `100vh` es todo el alto |

- Para la letra conviene `rem`: respeta el tamaño que cada persona eligió en su navegador.
- `em` se acumula. Una lista con `font-size: 0.8em` dentro de otra igual se ve cada vez más pequeña.
- En un teléfono, `100vh` puede quedar tapado por la barra del navegador. `100dvh` lo corrige.

---

## 8. Variables

Guardan un valor para usarlo en toda la página. Al cambiarlo una vez, cambia en todos lados.

```css
:root {
  --fondo: #282c34;
  --texto: #61dafb;
}

.tarjeta {
  background-color: var(--fondo);
  color: var(--texto);
}
```

El nombre empieza con dos guiones. `:root` las hace disponibles en toda la página.

También permiten un tema oscuro sin repetir reglas:

```css
@media (prefers-color-scheme: dark) {
  :root {
    --fondo: #000000;
    --texto: #ffffff;
  }
}
```

---

## 9. Transiciones y animaciones

**Una transición** suaviza el cambio entre dos estados:

```css
.boton {
  background-color: blue;
  transition: background-color 0.5s ease;
}

.boton:hover {
  background-color: green;
}
```

Orden: `transition: propiedad duración ritmo espera`.

**Una animación** tiene varios pasos y no necesita que alguien la active:

```html
<style>
  @keyframes rebotar {
    0%, 100% { transform: translateY(0); background-color: blue; }
    50% { transform: translateY(-30px); background-color: red; }
  }

  .cuadro {
    width: 40px;
    height: 40px;
    margin-top: 40px;
    animation: rebotar 2s ease-in-out infinite;
  }
</style>
<div class="cuadro"></div>
```

| Propiedad | Qué define | Valores |
|---|---|---|
| `animation-name` | Qué `@keyframes` usa | `rebotar` |
| `animation-duration` | Cuánto dura | `2s` |
| `animation-timing-function` | El ritmo | `linear`, `ease`, `ease-in`, `ease-out`, `ease-in-out` |
| `animation-delay` | La espera antes de empezar | `0.5s` |
| `animation-iteration-count` | Cuántas veces | `3`, `infinite` |
| `animation-direction` | El sentido | `normal`, `reverse`, `alternate`, `alternate-reverse` |
| `animation-fill-mode` | Qué queda al terminar | `forwards` conserva el último paso |

- Anima `transform` y `opacity`. Animar `width` o `top` obliga a recalcular la página y se ve lento.
- Algunas personas se marean con el movimiento. Se respeta con `prefers-reduced-motion`, en la [sección 11](#11-media-queries).

---

## 10. Diseño adaptable

La misma página se ve bien en un teléfono, una tableta y una computadora.

| Clave | Cómo |
|---|---|
| Permitir el tamaño real | `<meta name="viewport" content="width=device-width, initial-scale=1">` |
| Anchos flexibles | `%`, `fr` y `max-width` en lugar de `width` fijo |
| Letra flexible | `rem`, o `clamp(1rem, 4vw, 2rem)` para poner un mínimo y un máximo |
| Imágenes que no se salen | `max-width: 100%` y `height: auto` |
| Cambios según la pantalla | Media queries |

**Primero el teléfono** (*mobile first*). Se escribe el diseño pequeño y se agregan cambios para pantallas mayores:

```css
.menu {
  display: block;
}

@media (min-width: 768px) {
  .menu {
    display: flex;
  }
}
```

**Puntos de cambio más usados:**

| Desde | Dispositivo aproximado |
|---|---|
| 0 px | Teléfono |
| 576 px | Teléfono grande |
| 768 px | Tableta |
| 992 px | Computadora portátil |
| 1200 px | Escritorio |
| 1400 px | Pantalla grande |

Son una guía. El mejor punto es donde tu diseño empieza a verse mal.

**Imágenes según la pantalla.** El navegador descarga solo la que necesita:

```html
<img src="foto-800.webp"
     srcset="foto-400.webp 400w, foto-800.webp 800w, foto-1600.webp 1600w"
     sizes="(max-width: 600px) 100vw, 50vw"
     alt="Vista del campus">
```

`srcset` lista los archivos y su ancho. `sizes` indica cuánto espacio ocupará: todo el ancho en un teléfono y la mitad en lo demás.

**Cómo probar:** <kbd>F12</kbd> y el icono de teléfono muestran la página en distintos tamaños. Al final, hay que abrirla en un teléfono real.

---

## 11. Media queries

Aplican reglas solo cuando se cumple una condición.

| Condición | Se cumple cuando |
|---|---|
| `(max-width: 600px)` | El ancho es de 600 px o menos |
| `(min-width: 1200px)` | El ancho es de 1200 px o más |
| `(min-height: 800px)` | La ventana mide al menos 800 px de alto |
| `(orientation: landscape)` | Es más ancha que alta |
| `(orientation: portrait)` | Es más alta que ancha |
| `(aspect-ratio: 16/9)` | Tiene exactamente esa proporción |
| `(min-resolution: 2dppx)` | La pantalla tiene el doble de puntos por píxel |
| `(hover: hover)` | El dispositivo tiene cursor |
| `(pointer: coarse)` | Se usa con el dedo |
| `(pointer: fine)` | Se usa con ratón |
| `(prefers-reduced-motion: reduce)` | La persona pidió menos movimiento |
| `(prefers-color-scheme: dark)` | La persona usa el tema oscuro |

**Ejemplos útiles:**

```css
/* El efecto solo aparece si hay cursor: en un teléfono se quedaría pegado */
@media (hover: hover) {
  .boton:hover { background-color: seagreen; }
}

/* Botones más grandes para el dedo */
@media (pointer: coarse) {
  .boton { min-height: 44px; }
}

/* Sin animaciones para quien lo pidió */
@media (prefers-reduced-motion: reduce) {
  .cuadro { animation: none; }
}
```

**Combinar condiciones:**

| Palabra | Ejemplo | Significado |
|---|---|---|
| `and` | `@media (min-width: 600px) and (max-width: 1200px)` | Se cumplen las dos |
| `,` | `@media (max-width: 600px), (orientation: portrait)` | Se cumple alguna |
| `not` | `@media not all and (max-width: 600px)` | Lo contrario: más de 600 px |
| `screen`, `print` | `@media print` | Solo en pantalla o al imprimir |

`only screen` aparece en código antiguo. Era para navegadores que ya no se usan.

---

## 12. Cuadrícula

Bootstrap divide el ancho en **12 columnas**. Se usan tres clases, una dentro de otra:

| Clase | Qué es |
|---|---|
| `container` | Centra el contenido con un ancho máximo |
| `container-fluid` | Ocupa todo el ancho |
| `row` | Una fila |
| `col` | Una columna. Se reparte el espacio con las demás |
| `col-4` | Una columna que ocupa 4 de las 12 partes |

```html
<div class="container">
  <div class="row">
    <div class="col">Un tercio</div>
    <div class="col">Un tercio</div>
    <div class="col">Un tercio</div>
  </div>
  <div class="row">
    <div class="col-4">4 partes</div>
    <div class="col-8">8 partes</div>
  </div>
</div>
```

Si una fila suma más de 12, lo que sobra pasa a la siguiente línea.

**Según la pantalla.** Cada clase vale desde su tamaño hacia arriba:

| Clase | Desde | Ancho máximo de `container` |
|---|---|---|
| `col-` | 0 px | Todo |
| `col-sm-` | 576 px | 540 px |
| `col-md-` | 768 px | 720 px |
| `col-lg-` | 992 px | 960 px |
| `col-xl-` | 1200 px | 1140 px |
| `col-xxl-` | 1400 px | 1320 px |

```html
<div class="container">
  <div class="row g-3">
    <div class="col-12 col-md-6 col-lg-4">Uno</div>
    <div class="col-12 col-md-6 col-lg-4">Dos</div>
    <div class="col-12 col-lg-4">Tres</div>
  </div>
</div>
```

| Pantalla | Resultado |
|---|---|
| Teléfono | Una por fila |
| Tableta | Dos arriba y una abajo, a todo el ancho |
| Portátil | Las tres juntas |

`g-3` agrega separación entre columnas y filas.

**Mover y alinear:**

| Clase | Dónde va | Qué hace |
|---|---|---|
| `justify-content-center` | `row` | Centra las columnas |
| `justify-content-end` | `row` | Las lleva a la derecha |
| `justify-content-between` | `row` | Reparte el espacio entre ellas |
| `align-items-center` | `row` | Las centra en vertical |
| `align-self-end` | `col` | Baja solo esa columna |
| `offset-4` | `col` | Deja 4 partes vacías antes |

```html
<div class="container">
  <div class="row">
    <div class="col-4 offset-4">Centrada: 4 vacías, 4 ocupadas, 4 vacías</div>
  </div>
  <div class="row align-items-center" style="height: 200px">
    <div class="col-3">En medio</div>
    <div class="col-3 align-self-end">Abajo</div>
  </div>
</div>
```

**Anidar.** Dentro de una columna se puede abrir otra fila. Esa fila también tiene 12 partes:

```html
<div class="container">
  <div class="row">
    <div class="col-8">
      <div class="row">
        <div class="col-6">Mitad de las 8</div>
        <div class="col-6">Mitad de las 8</div>
      </div>
    </div>
    <div class="col-4">Lateral</div>
  </div>
</div>
```

---

## 13. Colores y clases de ayuda

Cada color tiene un significado y se combina con otras clases:

| Color | Significado |
|---|---|
| `primary` | Acción principal |
| `secondary` | Acción secundaria |
| `success` | Salió bien |
| `danger` | Error o borrar |
| `warning` | Advertencia |
| `info` | Información |

Se usan así: `btn-primary`, `alert-danger`, `text-success`, `bg-info`. `text-bg-warning` pone el fondo y elige un color de letra que se lea bien.

| Clase | Qué hace |
|---|---|
| `m-3`, `p-3` | Margen y relleno, del 0 al 5 |
| `mt-`, `mb-`, `ms-`, `me-` | Margen arriba, abajo, al inicio y al final |
| `mx-auto` | Centra un bloque con ancho |
| `d-flex`, `d-none`, `d-md-block` | Cambia `display`, también según la pantalla |
| `w-100`, `h-100` | Todo el ancho o el alto |
| `text-center`, `fw-bold`, `fs-4` | Texto centrado, en negrita y con tamaño |
| `rounded`, `shadow`, `border` | Esquinas, sombra y borde |

`d-none d-md-block` oculta algo en el teléfono y lo muestra desde una tableta.

---

## 14. Componentes

Los que se abren, se cierran o se mueven necesitan el archivo `bootstrap.bundle.min.js`. Se agrega al final de `<body>`:

```html
<link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
```

**Botones**

```html
<button type="button" class="btn btn-primary">Guardar</button>
<button type="button" class="btn btn-outline-secondary">Cancelar</button>
<button type="button" class="btn btn-danger btn-sm">Borrar</button>
```

**Tarjeta**

```html
<div class="card" style="width: 18rem">
  <img src="foto.webp" class="card-img-top" alt="Lámpara de escritorio">
  <div class="card-body">
    <h5 class="card-title">Lámpara</h5>
    <p class="card-text">Luz cálida, con tres niveles.</p>
    <a href="#" class="btn btn-primary">Ver más</a>
  </div>
</div>
```

**Alerta**

```html
<div class="alert alert-success" role="alert">Los cambios se guardaron.</div>
```

**Indicador de carga** (*spinner*). También va dentro de un botón, que se desactiva para evitar un segundo clic:

```html
<div class="spinner-border" role="status">
  <span class="visually-hidden">Cargando...</span>
</div>

<button class="btn btn-primary" type="button" disabled>
  <span class="spinner-border spinner-border-sm" aria-hidden="true"></span>
  Guardando...
</button>
```

`visually-hidden` oculta el texto a la vista, pero un lector de pantalla lo lee.

**Barra de navegación.** Se convierte en un botón cuando la pantalla mide menos de 992 px:

```html
<nav class="navbar navbar-expand-lg bg-body-tertiary">
  <div class="container-fluid">
    <a class="navbar-brand" href="#">Mi tienda</a>
    <button class="navbar-toggler" type="button" data-bs-toggle="collapse" data-bs-target="#menu"
            aria-controls="menu" aria-expanded="false" aria-label="Abrir menú">
      <span class="navbar-toggler-icon"></span>
    </button>
    <div id="menu" class="collapse navbar-collapse">
      <ul class="navbar-nav">
        <li class="nav-item"><a class="nav-link active" aria-current="page" href="#">Inicio</a></li>
        <li class="nav-item"><a class="nav-link" href="#">Productos</a></li>
      </ul>
    </div>
  </div>
</nav>
```

**Ventana** (*modal*). Se abre sobre la página:

```html
<button type="button" class="btn btn-danger" data-bs-toggle="modal" data-bs-target="#confirmar">Borrar</button>

<div id="confirmar" class="modal fade" tabindex="-1" aria-labelledby="titulo-confirmar" aria-hidden="true">
  <div class="modal-dialog">
    <div class="modal-content">
      <div class="modal-header">
        <h1 id="titulo-confirmar" class="modal-title fs-5">Borrar producto</h1>
        <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Cerrar"></button>
      </div>
      <div class="modal-body">Esta acción no se puede deshacer.</div>
      <div class="modal-footer">
        <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Cancelar</button>
        <button type="button" class="btn btn-danger">Borrar</button>
      </div>
    </div>
  </div>
</div>
```

Desde JavaScript se abre con `new bootstrap.Modal("#confirmar").show()`.

**Aviso breve** (*toast*). Aparece en una esquina y se cierra solo. **No se muestra sin JavaScript:**

```html
<button id="guardar" type="button" class="btn btn-primary">Guardar</button>

<div class="toast-container position-fixed bottom-0 end-0 p-3">
  <div id="aviso" class="toast" role="alert" aria-live="assertive" aria-atomic="true">
    <div class="toast-header">
      <strong class="me-auto">Mi tienda</strong>
      <button type="button" class="btn-close" data-bs-dismiss="toast" aria-label="Cerrar"></button>
    </div>
    <div class="toast-body">Producto guardado.</div>
  </div>
</div>

<script>
  const aviso = new bootstrap.Toast("#aviso", { delay: 3000 });
  document.querySelector("#guardar").addEventListener("click", () => aviso.show());
</script>
```

| Para | Usa |
|---|---|
| Informar que algo se guardó | Aviso breve |
| Un mensaje que debe quedarse a la vista | Alerta |
| Pedir una decisión | Ventana |

---

## 15. Formularios

```html
<form id="registro" novalidate>
  <div class="mb-3">
    <label for="correo" class="form-label">Correo</label>
    <input id="correo" type="email" class="form-control" aria-describedby="ayuda" required>
    <div id="ayuda" class="form-text">No lo compartimos con nadie.</div>
    <div class="invalid-feedback">Escribe un correo válido.</div>
  </div>
  <div class="mb-3">
    <label for="clave" class="form-label">Contraseña</label>
    <input id="clave" type="password" class="form-control" minlength="8" required>
    <div class="invalid-feedback">Usa al menos 8 caracteres.</div>
  </div>
  <button class="btn btn-primary">Entrar</button>
</form>

<script>
  document.querySelector("#registro").addEventListener("submit", (evento) => {
    evento.preventDefault();
    const formulario = evento.target;
    formulario.classList.add("was-validated");
    if (formulario.checkValidity()) console.log("Se puede enviar");
  });
</script>
```

| Parte | Qué hace |
|---|---|
| `novalidate` | Quita los mensajes del navegador para usar los de Bootstrap |
| `was-validated` | Pinta cada campo de verde o rojo |
| `invalid-feedback` | Mensaje que solo se ve si el campo está mal |
| `checkValidity()` | Devuelve `true` si todo cumple |
| `form-select`, `form-check` | Clases para listas y casillas |

---

## 16. Errores frecuentes

| Problema | Causa | Solución |
|---|---|---|
| Un estilo no se aplica | Otra regla pesa más | Revisarlo con <kbd>F12</kbd>: la que perdió aparece tachada |
| Un elemento `absolute` aparece en otro lugar | El contenedor no tiene `position` | Agregar `position: relative` al contenedor |
| `sticky` no funciona | Falta `top`, o un contenedor tiene `overflow: hidden` | Agregar `top: 0` y quitar el `overflow` |
| `z-index` no hace nada | El elemento no tiene `position` | Agregar `position: relative` |
| El menú o la ventana de Bootstrap no abre | Se usó `data-toggle`, de la versión 4 | En la 5 es `data-bs-toggle` |
| La ventana no abre y no hay error | `data-bs-target` no coincide con el `id` | Revisar el `#` y el nombre |
| Una clase no existe | Es de la versión 4: `form-group`, `ml-3`, `text-right` | `mb-3`, `ms-3`, `text-end` |
| El aviso no aparece | Un *toast* se muestra con JavaScript | Llamar a `show()` |
| Las columnas no se acomodan | Falta `row` | `container`, `row` y `col`, en ese orden |

---

## 17. Preguntas de repaso

<details>
<summary>¿Qué color gana: .titulo { color: red } o h1 { color: blue }?</summary>

Rojo. Una clase pesa más que una etiqueta, sin importar el orden.

</details>

<details>
<summary>Una caja tiene width: 200px, padding: 10px y border: 2px. ¿Cuánto mide con content-box y con border-box?</summary>

224 px con `content-box` (200 + 20 + 4) y 200 px con `border-box`.

</details>

<details>
<summary>¿Qué diferencia hay entre fixed y sticky?</summary>

`fixed` siempre está en el mismo lugar de la ventana. `sticky` se mueve con la página hasta llegar a un borde y ahí se queda.

</details>

<details>
<summary>¿Qué diferencia hay entre una transición y una animación?</summary>

La transición necesita un cambio, como pasar el cursor. La animación puede empezar sola y tener varios pasos.

</details>

<details>
<summary>¿Qué ventaja tiene rem sobre px para la letra?</summary>

Respeta el tamaño de letra que la persona eligió en su navegador.

</details>

<details>
<summary>¿Cómo centras una columna de 6 partes con offset?</summary>

`col-6 offset-3`: 3 vacías, 6 ocupadas y 3 vacías.

</details>

<details>
<summary>¿Cuántas tarjetas por fila hay en una tableta con col-12 col-md-4?</summary>

Tres. Desde 768 px cada una ocupa 4 de 12.

</details>

<details>
<summary>¿Por qué se pone el efecto :hover dentro de @media (hover: hover)?</summary>

Porque en una pantalla táctil el efecto se activa al tocar y se queda pegado.

</details>

---

## 18. Para profundizar

- [Especificidad en CSS](https://developer.mozilla.org/es/docs/Web/CSS/CSS_cascade/Specificity)
- [Guía de Flexbox](https://developer.mozilla.org/es/docs/Learn_web_development/Core/CSS_layout/Flexbox)
- [Media queries](https://developer.mozilla.org/es/docs/Web/CSS/CSS_media_queries/Using_media_queries)
- [Documentación de Bootstrap 5.3](https://getbootstrap.com/docs/5.3/getting-started/introduction/)

[Volver a la materia](../README.md)
