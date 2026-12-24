# Unidad 2 — Tecnologías del front end y usabilidad

HTML da la estructura, CSS el aspecto y JavaScript el comportamiento. Esta guía explica los tres, los formatos que los acompañan y cómo saber si una página es fácil de usar.

## Tabla de Contenidos

1. [HTML](#1-html)
2. [CSS](#2-css)
3. [Diseño con flexbox y grid](#3-diseño-con-flexbox-y-grid)
4. [Diseño adaptable](#4-diseño-adaptable)
5. [JavaScript](#5-javascript)
6. [El DOM y los eventos](#6-el-dom-y-los-eventos)
7. [Validar un formulario](#7-validar-un-formulario)
8. [XML y JSON](#8-xml-y-json)
9. [JSX](#9-jsx)
10. [Bootstrap](#10-bootstrap)
11. [Heurísticas de usabilidad](#11-heurísticas-de-usabilidad)
12. [Preguntas de repaso](#12-preguntas-de-repaso)
13. [Para profundizar](#13-para-profundizar)

---

## 1. HTML

HTML (*HyperText Markup Language*) es un lenguaje de marcado: describe qué es cada parte del contenido. No es un lenguaje de programación, porque no tiene condiciones ni ciclos.

```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Recetas de temporada</title>
    <link rel="stylesheet" href="css/estilos.css">
</head>
<body>
    <header><h1>Recetas de temporada</h1></header>
    <main>
        <h2>Sopa de calabaza</h2>
        <p>Lista en 30 minutos.</p>
    </main>
    <script src="js/recetas.js"></script>
</body>
</html>
```

| Línea | Para qué sirve |
|---|---|
| `<!DOCTYPE html>` | Avisa que es HTML5. Sin ella, el navegador imita reglas antiguas |
| `lang="es"` | Idioma de la página. Lo usan los lectores de pantalla y los traductores |
| `<meta charset="UTF-8">` | Codificación del texto. Sin ella, los acentos pueden verse como `TÃ­tulo` |
| `<meta name="viewport">` | Ajusta el ancho en teléfonos. Sin ella, la página se ve en miniatura |

**Etiquetas principales**

| Grupo | Etiquetas |
|---|---|
| Texto | `<h1>` a `<h6>` para títulos, `<p>` párrafo, `<br>` salto de línea, `<hr>` separación de temas |
| Listas | `<ul>` sin orden, `<ol>` numerada, `<li>` cada elemento |
| Enlaces e imágenes | `<a href="...">`, `<img src="..." alt="...">` |
| Tablas | `<table>`, `<tr>` fila, `<th>` encabezado, `<td>` celda |
| Formularios | `<form>`, `<label>`, `<input>`, `<textarea>`, `<select>`, `<button>` |
| Estructura | `<header>`, `<nav>`, `<main>`, `<section>`, `<article>`, `<footer>` |

- Los títulos indican jerarquía, no tamaño. Se usa un `<h1>` por página y no se saltan niveles.
- `alt` describe la imagen para quien no puede verla o si no carga.
- `<label for="correo">` se une con el campo que tiene `id="correo"`. Al hacer clic en el texto se activa el campo.

**Rutas.** Una ruta relativa parte del archivo que la escribe.

| Escrita en | Ruta | A dónde apunta |
|---|---|---|
| `index.html` | `img/foto.png` | `img/foto.png` |
| `css/estilos.css` | `img/foto.png` | `css/img/foto.png` |
| `css/estilos.css` | `../img/foto.png` | `img/foto.png` |
| Cualquiera | `/usuarios` | La raíz del servidor, sin importar la carpeta |

## 2. CSS

CSS (*Cascading Style Sheets*) define el aspecto. Cada regla tiene un **selector** y una lista de **propiedades** con su valor:

```css
.tarjeta {
    padding: 16px;
    border-radius: 8px;
    background-color: #ffffff;
}
```

**Tres formas de agregarlo**

| Forma | Ejemplo | Cuándo usarla |
|---|---|---|
| Externa | `<link rel="stylesheet" href="css/estilos.css">` | Casi siempre. El mismo archivo sirve para todas las páginas |
| Interna | `<style>` dentro de `<head>` | Una página única o una prueba |
| En línea | `<p style="color: red">` | Evitarla. Es difícil de cambiar y de sobrescribir |

**Selectores**

| Selector | A qué se aplica |
|---|---|
| `p` | Todos los párrafos |
| `.aviso` | Elementos con `class="aviso"`. Se puede repetir |
| `#menu` | El elemento con `id="menu"`. Es único en la página |
| `nav a` | Enlaces que están dentro de `nav` |
| `a:hover` | Un enlace mientras el cursor está encima |
| `li:first-child` | El primer elemento de una lista |

**La cascada** decide qué regla gana cuando varias se contradicen. Primero gana la más específica: `id` sobre clase y clase sobre etiqueta. Si empatan, gana la última que aparece.

**El modelo de caja.** Todo elemento es un rectángulo con cuatro capas:

```text
┌──────────── margin ─────────────┐   espacio hacia los demás elementos
│ ┌────────── border ───────────┐ │
│ │ ┌──────── padding ────────┐ │ │   espacio entre el borde y el contenido
│ │ │        contenido        │ │ │
│ │ └─────────────────────────┘ │ │
│ └─────────────────────────────┘ │
└─────────────────────────────────┘
```

Por omisión, `width` mide solo el contenido. Con `width: 100px` y `padding: 20px`, la caja ocupa 140 px. Con `box-sizing: border-box` ocupa los 100 px que escribiste. Por eso muchos proyectos comienzan con:

```css
*, *::before, *::after {
    box-sizing: border-box;
}
```

**Propiedades más usadas, por tema**

| Tema | Propiedades |
|---|---|
| Texto | `color`, `font-family`, `font-size`, `font-weight`, `line-height`, `text-align` |
| Fondo | `background-color`, `background-image`, `background-size`, `background-position` |
| Caja | `width`, `height`, `padding`, `margin`, `border`, `border-radius`, `box-shadow` |
| Posición | `display`, `position`, `top`, `left`, `z-index`, `overflow` |
| Efectos | `opacity`, `filter`, `transform`, `transition`, `animation` |
| Límites | `min-width`, `max-width`, `min-height`, `max-height` |

Algunas son abreviaturas. `margin: 8px 16px` equivale a 8 px arriba y abajo, y 16 px a los lados.

| Unidad | Relativa a |
|---|---|
| `px` | Nada, es fija |
| `%` | El elemento que lo contiene |
| `rem` | El tamaño de letra de la página. Respeta la configuración del usuario |
| `vw`, `vh` | 1 % del ancho o del alto de la ventana |

## 3. Diseño con flexbox y grid

**Flexbox** acomoda elementos en una dirección, en fila o en columna. Se activa en el contenedor:

```css
.menu {
    display: flex;
    justify-content: space-between;
    align-items: center;
    gap: 12px;
}
```

| Propiedad | Qué controla | Valores comunes |
|---|---|---|
| `flex-direction` | El eje principal | `row`, `column` |
| `justify-content` | La posición a lo largo del eje principal | `center`, `space-between`, `space-around` |
| `align-items` | La posición en el eje contrario | `center`, `stretch`, `flex-start` |
| `flex-wrap` | Si pasan a otra línea cuando no caben | `nowrap`, `wrap` |
| `gap` | El espacio entre elementos | `12px` |

Con `flex-direction: column` los ejes se intercambian: `justify-content` acomoda en vertical y `align-items` en horizontal.

**Grid** acomoda en filas y columnas a la vez:

```css
.galeria {
    display: grid;
    grid-template-columns: repeat(auto-fit, minmax(180px, 1fr));
    gap: 16px;
}
```

Esa galería pone tantas columnas de al menos 180 px como quepan y reparte el espacio sobrante.

| Necesitas | Usa |
|---|---|
| Un menú, una barra de botones, centrar algo | Flexbox |
| Una galería, la estructura general de la página | Grid |

Ejemplo: [Cajas con flexbox](../Unidad-3/Trabajos/1.%20cajas-flexbox/README.md).

## 4. Diseño adaptable

Una página adaptable (*responsive*) se acomoda al tamaño de la pantalla. Las **media queries** aplican reglas solo cuando se cumple una condición:

```css
.columnas {
    display: flex;
    gap: 16px;
}

@media (max-width: 600px) {
    .columnas {
        flex-direction: column;
    }
}
```

- Prefiere `max-width` a un `width` fijo, y `min-height` a un `height` fijo. Así el contenido nunca se sale.
- `img { max-width: 100%; height: auto; }` evita que una imagen sea más ancha que la pantalla.
- Prueba la página con las herramientas de desarrollo del navegador (F12) y con texto largo.

## 5. JavaScript

JavaScript es el lenguaje de programación del navegador. Node.js permite usarlo también en el servidor. A pesar del nombre, no tiene relación con Java.

**ECMAScript** es el estándar que define el lenguaje. Existe desde 1997. La versión de 2015, conocida como ES6, fue la más grande: agregó `let`, `const`, funciones flecha, clases y módulos. Desde entonces hay una versión nueva cada año.

**Dónde escribirlo**

| Forma | Ejemplo | Comentario |
|---|---|---|
| Archivo externo | `<script src="js/app.js" defer></script>` | La mejor opción. `defer` espera a que cargue la página |
| Dentro del HTML | `<script> ... </script>` | Para pruebas |
| En un atributo | `<button onclick="saludar()">` | Evitarla: mezcla estructura y comportamiento |

**Variables, tipos y operadores**

```js
const nombre = "Ana";       // no se puede volver a asignar
let edad = 20;              // sí se puede
edad = edad + 1;

console.log(typeof nombre); // string
console.log(typeof edad);   // number
console.log(typeof true);   // boolean
console.log(5 == "5");      // true
console.log(5 === "5");     // false
console.log(`${nombre} tiene ${edad} años`); // Ana tiene 21 años
```

`==` convierte los tipos antes de comparar y `===` no. Usa siempre `===`.

| Tipo de operador | Ejemplos |
|---|---|
| Aritméticos | `+`, `-`, `*`, `/`, `%`, `**` |
| Comparación | `===`, `!==`, `<`, `>=` |
| Lógicos | `&&`, `\|\|`, `!` |
| Asignación | `=`, `+=`, `-=` |

**Condiciones, ciclos y funciones**

```js
const precios = [120, 80, 45];

function total(lista) {
    let suma = 0;
    for (const precio of lista) {
        suma += precio;
    }
    return suma;
}

const conDescuento = (monto) => (monto >= 200 ? monto * 0.9 : monto);

console.log(total(precios));                        // 245
console.log(conDescuento(total(precios)));          // 220.5
console.log(precios.filter((precio) => precio > 50)); // [ 120, 80 ]
```

## 6. El DOM y los eventos

Al abrir una página, el navegador la convierte en un árbol de objetos llamado **DOM** (*Document Object Model*). JavaScript no cambia el archivo HTML, cambia ese árbol.

```mermaid
flowchart TD
    A[document] --> B[html]
    B --> C[head]
    B --> D[body]
    D --> E["h1#titulo"]
    D --> F["button#boton"]
```

| Quiero… | Código |
|---|---|
| Buscar por `id` | `document.getElementById("titulo")` |
| Buscar con un selector de CSS | `document.querySelector(".texto")` |
| Buscar todos | `document.querySelectorAll("li")` |
| Cambiar el texto | `elemento.textContent = "Hola"` |
| Agregar o quitar una clase | `elemento.classList.toggle("activo")` |
| Crear un elemento | `document.createElement("li")` |

`innerHTML` interpreta el texto como HTML. Si ese texto lo escribió un usuario, puede incluir código que se ejecuta en la página. Para mostrar texto usa `textContent`.

Un **evento** es algo que ocurre en la página: un clic, una tecla, el envío de un formulario.

```html
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Contador</title>
</head>
<body>
    <p>Clics: <strong id="cuenta">0</strong></p>
    <button id="sumar">Sumar</button>
    <script>
        const cuenta = document.getElementById("cuenta");
        let clics = 0;

        document.getElementById("sumar").addEventListener("click", () => {
            clics++;
            cuenta.textContent = clics;
        });
    </script>
</body>
</html>
```

El `<script>` va al final del `<body>` porque necesita que el botón ya exista. Con un archivo externo, `defer` logra lo mismo.

Ejemplo: [JavaScript y el DOM](../Unidad-3/Trabajos/3.%20javascript-dom/README.md).

## 7. Validar un formulario

HTML valida lo más común sin escribir código:

| Atributo | Qué revisa |
|---|---|
| `required` | Que no esté vacío |
| `type="email"`, `type="number"` | El formato |
| `minlength`, `maxlength` | La cantidad de caracteres |
| `min`, `max` | El rango de un número |
| `pattern` | Una expresión regular |

Para reglas propias se usa el evento `submit`. `event.preventDefault()` detiene el envío:

```js
const REGLA = /^(?=.*[a-z])(?=.*[A-Z])(?=.*\d).{8,}$/;

console.log(REGLA.test("aaaaaaaa")); // false
console.log(REGLA.test("Abcdefg1")); // true
```

| Parte | Significado |
|---|---|
| `^` y `$` | Inicio y fin del texto |
| `(?=.*[a-z])` | En algún lugar hay una minúscula |
| `(?=.*[A-Z])` | En algún lugar hay una mayúscula |
| `(?=.*\d)` | En algún lugar hay un número |
| `.{8,}` | Ocho caracteres o más |

**La validación del navegador ayuda, pero no protege.** Cualquiera puede desactivarla o enviar la petición con otro programa. El servidor siempre tiene que validar otra vez.

Ejemplo: [Validación de un formulario](../Unidad-3/Apuntes/1.%20validacion-de-formulario/README.md).

## 8. XML y JSON

Son formatos de texto para guardar datos o enviarlos entre programas. El mismo libro en los dos:

```xml
<?xml version="1.0" encoding="UTF-8"?>
<libro id="7">
    <titulo>Pedro Páramo</titulo>
    <paginas>124</paginas>
    <disponible>true</disponible>
</libro>
```

```json
{
    "id": 7,
    "titulo": "Pedro Páramo",
    "paginas": 124,
    "disponible": true
}
```

| | XML | JSON |
|---|---|---|
| Estructura | Etiquetas que tú inventas | Pares de clave y valor |
| Tipos de datos | Todo es texto | Texto, número, booleano, lista, objeto y `null` |
| Comentarios | Sí | No |
| Dónde se usa | Archivos de configuración, como `pom.xml` y `web.xml` | Comunicación con API |

Reglas de XML: un solo elemento raíz, todas las etiquetas se cierran y se respetan mayúsculas y minúsculas. Reglas de JSON: las claves van entre comillas dobles y no se deja una coma al final.

```js
const libro = JSON.parse('{"titulo": "Pedro Páramo", "paginas": 124}');
console.log(libro.paginas);                    // 124
console.log(JSON.stringify({ activo: true })); // {"activo":true}
```

## 9. JSX

JSX es una extensión de JavaScript que permite escribir algo parecido a HTML dentro del código. Se usa con React para describir la interfaz.

```jsx
const BotonEnviar = ({ texto }) => (
    <button className="principal" onClick={() => alert("Enviado")}>
        {texto}
    </button>
);
```

- El navegador no entiende JSX. Una herramienta como Babel lo convierte antes en llamadas de JavaScript.
- Entre llaves `{}` se escribe cualquier expresión.
- Cambian algunos nombres: `class` se escribe `className`, porque `class` ya es una palabra de JavaScript.
- Un componente devuelve un solo elemento. Para devolver varios se envuelven en `<>...</>`.

JSX y JSP no tienen relación. JSX genera la interfaz con JavaScript, casi siempre en el navegador. JSP genera la página con Java, en el servidor.

## 10. Bootstrap

Bootstrap es una biblioteca de estilos y componentes listos para usar. En lugar de escribir CSS, se agregan clases al HTML:

```html
<div class="container">
    <div class="row">
        <div class="col-12 col-md-6">Ocupa todo el ancho en teléfono y la mitad en tableta</div>
        <div class="col-12 col-md-6"><button class="btn btn-primary">Guardar</button></div>
    </div>
</div>
```

| Concepto | Explicación |
|---|---|
| Cuadrícula | Cada fila se divide en 12 columnas. `col-md-6` ocupa 6 |
| Tamaños | `sm`, `md`, `lg` y `xl` indican desde qué ancho se aplica la clase |
| Utilidades | Clases cortas para ajustes: `mt-3` (margen superior), `text-center` |
| Componentes | Menús, ventanas, tarjetas, alertas |

Ventaja: se avanza rápido y ya es adaptable. Desventaja: las páginas se parecen entre sí y se descargan estilos que quizá no se usen.

## 11. Heurísticas de usabilidad

La **usabilidad** mide qué tan fácil es lograr un objetivo con una interfaz. Las diez heurísticas de Jakob Nielsen son principios generales para revisarla:

| # | Heurística | Bien aplicada | Mal aplicada |
|---|---|---|---|
| 1 | Visibilidad del estado del sistema | «Subiendo foto: 60 %» | La pantalla se congela sin aviso |
| 2 | Coincidencia con el mundo real | «Carrito de compras» | «Contenedor temporal de artículos» |
| 3 | Control y libertad | Botón «Deshacer» | No se puede cancelar un registro |
| 4 | Consistencia y estándares | El logotipo siempre lleva al inicio | «Guardar» es verde en una página y rojo en otra |
| 5 | Prevención de errores | El calendario bloquea los días sin servicio | Se avisa después de enviar todo |
| 6 | Reconocer en lugar de recordar | Se muestran las búsquedas recientes | Hay que recordar un código de otra pantalla |
| 7 | Flexibilidad y eficiencia | Atajos de teclado para quien ya sabe | Todos repiten los mismos seis pasos |
| 8 | Diseño estético y minimalista | Solo lo necesario para decidir | Cinco avisos compiten por la atención |
| 9 | Ayudar a reconocer y corregir errores | «La contraseña necesita un número» | «Error 0x80» |
| 10 | Ayuda y documentación | Una guía corta junto al campo difícil | Un manual que nadie encuentra |

La heurística 5 evita el error. La 9 ayuda cuando ya ocurrió.

**Evaluación heurística.** Entre tres y cinco personas revisan la interfaz por separado con esta lista, anotan los problemas con su gravedad y después juntan los resultados.

**Ejemplo de la materia.** El formulario de [validación](../Unidad-3/Apuntes/1.%20validacion-de-formulario/README.md) responde «Revisa los datos proporcionados». Incumple la número 9: no dice cuál dato falla ni cómo corregirlo.

## 12. Preguntas de repaso

<details>
<summary>1. ¿Por qué se dice que HTML no es un lenguaje de programación?</summary>

Porque describe el contenido con etiquetas. No tiene variables, condiciones ni ciclos.
</details>

<details>
<summary>2. Una caja tiene width: 200px, padding: 10px y border: 5px. ¿Cuánto mide?</summary>

230 px: 200 + 10 × 2 + 5 × 2. Con `box-sizing: border-box` mide 200 px en total.
</details>

<details>
<summary>3. En css/estilos.css escribes url(img/fondo.png) y la imagen no aparece. ¿Por qué?</summary>

La ruta parte del archivo CSS, así que busca `css/img/fondo.png`. Si la carpeta `img` está junto a `css`, la ruta correcta es `../img/fondo.png`.
</details>

<details>
<summary>4. ¿Qué diferencia hay entre justify-content y align-items?</summary>

`justify-content` acomoda a lo largo del eje principal y `align-items` en el eje contrario. En una fila, el primero es horizontal y el segundo vertical. En una columna es al revés.
</details>

<details>
<summary>5. ¿Qué relación hay entre JavaScript y ECMAScript?</summary>

ECMAScript es el estándar que define el lenguaje. JavaScript es la implementación que usan los navegadores y Node.js.
</details>

<details>
<summary>6. ¿Por qué document.getElementById("boton") puede devolver null si el botón existe en el HTML?</summary>

Porque el código se ejecutó antes de que el navegador llegara a ese botón. Se resuelve con `defer` o poniendo el `<script>` al final del `<body>`.
</details>

<details>
<summary>7. Ya validas el formulario con JavaScript. ¿Hace falta validarlo en el servidor?</summary>

Sí. El usuario puede desactivar JavaScript o enviar la petición con otro programa. La validación del navegador es comodidad y la del servidor es seguridad.
</details>

<details>
<summary>8. ¿Cuál es la diferencia entre JSX y JSP?</summary>

JSX es sintaxis para describir interfaces en JavaScript, sobre todo con React. JSP son páginas que genera Java en el servidor.
</details>

<details>
<summary>9. Un sistema permite reservar un domingo y al final avisa que no hay servicio. ¿Qué heurística incumple?</summary>

La 5, prevención de errores. El calendario debería bloquear los domingos desde el principio.
</details>

## 13. Para profundizar

- [Aprende desarrollo web, en MDN](https://developer.mozilla.org/es/docs/Learn_web_development)
- [Guía visual de flexbox](https://css-tricks.com/snippets/css/a-guide-to-flexbox/)
- [Las diez heurísticas, por el grupo de Nielsen](https://www.nngroup.com/articles/ten-usability-heuristics/)
- [Documentación de Bootstrap](https://getbootstrap.com/docs/)
- [JSX, en la documentación de React](https://es.react.dev/learn/writing-markup-with-jsx)

[Volver a la materia](../README.md)
