# Repaso web: HTML, JavaScript, APIs, Express y Git

Lo que conviene dominar antes de crear apps con React y React Native. Cada tema se explica desde el inicio y con ejemplos que se pueden copiar.

Los estilos y el diseño adaptable están en [CSS y Bootstrap](Guia%20de%20estudio%20-%20CSS%20y%20Bootstrap.md).

## Tabla de Contenidos

1. [Estructura de una página](#1-estructura-de-una-página)
2. [Texto y enlaces](#2-texto-y-enlaces)
3. [Imágenes, video y audio](#3-imágenes-video-y-audio)
4. [Tablas](#4-tablas)
5. [Formularios](#5-formularios)
6. [Atributos, accesibilidad y dibujo](#6-atributos-accesibilidad-y-dibujo)
7. [Agregar una librería](#7-agregar-una-librería)
8. [Emmet: escribir HTML más rápido](#8-emmet-escribir-html-más-rápido)
9. [Variables y funciones en JavaScript](#9-variables-y-funciones-en-javascript)
10. [Código que espera](#10-código-que-espera)
11. [Consumir una API](#11-consumir-una-api)
12. [Mostrar un archivo JSON](#12-mostrar-un-archivo-json)
13. [Un servicio con Express](#13-un-servicio-con-express)
14. [Git](#14-git)
15. [Preguntas de repaso](#15-preguntas-de-repaso)
16. [Para profundizar](#16-para-profundizar)

---

## 1. Estructura de una página

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Recetas fáciles</title>
  <meta name="description" content="Recetas con pocos ingredientes, listas en 30 minutos.">
  <link rel="stylesheet" href="estilos.css">
</head>
<body>
  <header>
    <h1>Recetas fáciles</h1>
    <nav>
      <ul>
        <li><a href="#sopas">Sopas</a></li>
        <li><a href="#postres">Postres</a></li>
      </ul>
    </nav>
  </header>

  <main>
    <section id="sopas">
      <h2>Sopas</h2>
      <article>
        <h3>Sopa de tortilla</h3>
        <p>Lista en 25 minutos.</p>
      </article>
    </section>
    <section id="postres">
      <h2>Postres</h2>
    </section>
    <aside>Consejo de la semana</aside>
  </main>

  <footer>Hecho por el grupo</footer>
  <script src="codigo.js"></script>
</body>
</html>
```

| Parte | Para qué sirve |
|---|---|
| `<!DOCTYPE html>` | Indica que es HTML5 |
| `lang="es"` | Idioma. Lo usan los lectores de pantalla y los traductores |
| `<head>` | Datos de la página. No se ven |
| `charset="UTF-8"` | Muestra bien los acentos y la `ñ` |
| `<title>` | Texto de la pestaña y del resultado en un buscador |
| `<meta name="description">` | Resumen que puede mostrar un buscador |
| `<body>` | Lo que se ve |

**Etiquetas semánticas.** Dicen qué contiene cada parte. Un `<div>` no dice nada.

| Etiqueta | Contiene |
|---|---|
| `<header>` | Encabezado de la página o de un artículo |
| `<nav>` | Menú |
| `<main>` | Contenido principal. Solo hay uno |
| `<section>` | Un tema, con su título |
| `<article>` | Algo que se entiende solo: una noticia o un producto |
| `<aside>` | Información complementaria |
| `<footer>` | Pie de la página o de un artículo |

**SEO** es preparar una página para que los buscadores la entiendan. Lo básico: un título claro, una descripción, etiquetas semánticas y un solo `<h1>`. La etiqueta `keywords` ya no ayuda: Google la ignora.

**Comentarios:** `<!-- texto -->`. No se ven en la página, pero sí en su código. No se escriben contraseñas ahí.

---

## 2. Texto y enlaces

| Etiqueta | Uso |
|---|---|
| `<h1>` a `<h6>` | Títulos, del más al menos importante. No se saltan niveles |
| `<p>` | Párrafo |
| `<strong>` | Texto importante. Se ve en negrita |
| `<em>` | Énfasis. Se ve en cursiva |
| `<ul>`, `<ol>`, `<li>` | Lista con puntos, lista numerada y sus elementos |
| `<br>` | Salto de línea |

El tamaño de un título se cambia con CSS, no con otra etiqueta.

```html
<a href="contacto.html">Contacto</a>
<a href="https://developer.mozilla.org/es/" target="_blank" rel="noopener">Documentación</a>
<a href="#postres" title="Ir a la sección de postres">Postres</a>
```

| Atributo | Qué hace |
|---|---|
| `href` | Destino. Con `#` va a un elemento de la misma página por su `id` |
| `target="_blank"` | Abre otra pestaña |
| `rel="noopener"` | Evita que la otra página controle a la tuya |
| `title` | Texto que aparece al pasar el cursor. No se ve en un teléfono |

---

## 3. Imágenes, video y audio

```html
<img src="sopa.webp" alt="Plato de sopa con tiras de tortilla" width="400" height="300">

<video controls width="400" poster="portada.webp">
  <source src="receta.mp4" type="video/mp4">
  <track kind="subtitles" src="receta.vtt" srclang="es" label="Español" default>
  Tu navegador no puede mostrar el video.
</video>

<audio controls src="entrevista.mp3"></audio>
```

| Atributo | Para qué |
|---|---|
| `alt` | Describe la imagen. Si es solo decoración, se deja vacío: `alt=""` |
| `width`, `height` | Reservan el espacio, para que la página no salte al cargar |
| `controls` | Muestra los botones de reproducir y volumen |
| `autoplay` | Inicia solo. Los navegadores lo bloquean si tiene sonido; se combina con `muted` |
| `loop` | Repite al terminar |
| `poster` | Imagen que se ve antes de reproducir |
| `<track>` | Subtítulos, en un archivo `.vtt` |

Un archivo de subtítulos se ve así:

```text
WEBVTT

00:00:01.000 --> 00:00:04.000
Primero cortamos las tortillas.
```

**Contenido de otra página.** `<iframe>` muestra un video o un mapa dentro de la tuya:

```html
<iframe src="https://www.openstreetmap.org/export/embed.html?bbox=-99.2,18.9,-99.1,19.0"
        title="Mapa de Cuernavaca" width="600" height="400" loading="lazy"></iframe>
```

Algunas páginas no permiten mostrarse así, por seguridad. Suelen ofrecer una dirección especial en su botón *Compartir*, *Insertar*.

---

## 4. Tablas

Sirven para datos con filas y columnas, no para acomodar el diseño.

```html
<table>
  <caption>Horario de clases</caption>
  <thead>
    <tr>
      <th scope="col">Hora</th>
      <th scope="col">Lunes</th>
      <th scope="col">Martes</th>
    </tr>
  </thead>
  <tbody>
    <tr>
      <th scope="row">8:00</th>
      <td rowspan="2">Móvil</td>
      <td>Redes</td>
    </tr>
    <tr>
      <th scope="row">9:00</th>
      <td>Inglés</td>
    </tr>
  </tbody>
  <tfoot>
    <tr>
      <td colspan="3">Vigente hasta abril</td>
    </tr>
  </tfoot>
</table>
```

| Etiqueta o atributo | Qué es |
|---|---|
| `<tr>` | Una fila |
| `<th>` | Celda de encabezado |
| `<td>` | Celda de datos |
| `<thead>`, `<tbody>`, `<tfoot>` | Encabezado, cuerpo y pie |
| `colspan="3"` | La celda ocupa 3 columnas |
| `rowspan="2"` | La celda ocupa 2 filas |

En la segunda fila falta una celda a propósito: su lugar lo ocupa «Móvil», que baja desde la fila anterior.

---

## 5. Formularios

```html
<form id="registro">
  <label for="nombre">Nombre</label>
  <input id="nombre" name="nombre" type="text" placeholder="Ana López" required>

  <label for="correo">Correo</label>
  <input id="correo" name="correo" type="email" autocomplete="email" required>

  <label for="nacimiento">Fecha de nacimiento</label>
  <input id="nacimiento" name="nacimiento" type="date">

  <label for="nivel">Nivel, del 1 al 10</label>
  <input id="nivel" name="nivel" type="range" min="1" max="10" value="5">

  <label for="carrera">Carrera</label>
  <select id="carrera" name="carrera">
    <option value="">Elige una</option>
    <option value="software">Software</option>
    <option value="redes">Redes</option>
  </select>

  <label for="mensaje">Mensaje</label>
  <textarea id="mensaje" name="mensaje" rows="4"></textarea>

  <label><input type="checkbox" name="avisos"> Quiero recibir avisos</label>

  <button type="submit">Enviar</button>
</form>
```

| `type` | Qué muestra |
|---|---|
| `text`, `password` | Texto, normal u oculto |
| `email`, `number`, `tel` | Texto con el teclado adecuado en el teléfono |
| `date`, `time` | Calendario y reloj |
| `range` | Una barra para elegir un número |
| `color` | Un selector de color |
| `checkbox` | Sí o no |
| `radio` | Una opción de varias. Todas llevan el mismo `name` |
| `file` | Un archivo |

- `for` se une al `id` del campo. Al tocar el texto se activa el campo.
- `name` es el nombre con el que se envía el dato. Sin él, no se envía.
- `placeholder` es un ejemplo, no sustituye a `<label>`: desaparece al escribir.
- `required` revisa en el navegador, pero se puede saltar. El servidor debe validar otra vez.

---

## 6. Atributos, accesibilidad y dibujo

**Atributos que acepta cualquier etiqueta:**

| Atributo | Uso |
|---|---|
| `id` | Identifica un solo elemento. No se repite |
| `class` | Agrupa elementos para darles estilo |
| `style` | Estilo directo. Es mejor una clase |
| `data-*` | Guarda un dato propio para usarlo con JavaScript |

```html
<button class="borrar" data-id="25">Borrar</button>
<script>
  const boton = document.querySelector(".borrar");
  console.log(boton.dataset.id); // "25"
</script>
```

**Accesibilidad:** que la página sirva a todas las personas, también a quien usa un lector de pantalla o solo el teclado.

| Regla | Ejemplo |
|---|---|
| Describir las imágenes | `alt="Plato de sopa"` |
| Nombrar los botones que solo tienen un icono | `<button aria-label="Cerrar">✕</button>` |
| Avisar de los cambios | `<p role="status">Guardado</p>` |
| Usar la etiqueta correcta | `<button>`, no un `<div>` con un clic |

Primero se elige la etiqueta correcta. `aria-*` solo se agrega cuando ninguna etiqueta basta.

**Dibujar:**

```html
<canvas id="lienzo" width="200" height="100"></canvas>
<script>
  const dibujo = document.querySelector("#lienzo").getContext("2d");
  dibujo.fillStyle = "seagreen";
  dibujo.fillRect(10, 10, 150, 80); // x, y, ancho, alto
</script>

<svg width="100" height="100" role="img" aria-label="Círculo verde">
  <circle cx="50" cy="50" r="40" fill="seagreen" />
</svg>
```

| | `<canvas>` | `<svg>` |
|---|---|---|
| **Cómo se hace** | Con JavaScript | Con etiquetas |
| **Al ampliar** | Se ve borroso | Se ve nítido |
| **Conviene para** | Juegos y muchos elementos | Iconos, logotipos y gráficas |

---

## 7. Agregar una librería

Un archivo `.min.js` es el código sin espacios ni comentarios, para que pese menos. Se puede usar desde internet o desde la propia carpeta.

```html
<!-- Desde una CDN: servidores que entregan archivos por internet -->
<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"
        integrity="sha384-YvpcrYf0tY3lHB60NNkmXc5s9fDVZLESaAA55NDzOxhy9GkcIdslK1eN7N6jIeHz"
        crossorigin="anonymous"></script>

<!-- Desde la carpeta del proyecto -->
<script src="js/bootstrap.bundle.min.js"></script>
```

| | CDN | Archivo local |
|---|---|---|
| **Ventaja** | No se descarga nada para empezar | Funciona sin internet y sin depender de otros |
| **Desventaja** | Si falla o la red la bloquea, la página se rompe | Hay que actualizarlo a mano |
| **Conviene para** | Prácticas y pruebas | Redes cerradas y proyectos en producción |

- **Se escribe la versión exacta** (`@5.3.3`). Con «la más reciente», un cambio de la librería puede romper la página sin aviso.
- `integrity` comprueba que el archivo no fue modificado. Si cambia, el navegador no lo ejecuta.

**Dos librerías para mejorar el diseño:** [Swiper](https://swiperjs.com/) crea carruseles que se deslizan con el dedo. [ScrollReveal](https://scrollrevealjs.org/) muestra elementos al bajar por la página; para uso comercial hay que revisar su licencia.

---

## 8. Emmet: escribir HTML más rápido

Visual Studio Code convierte una abreviación en HTML al presionar <kbd>Tab</kbd>. Los signos básicos están en la [tabla de Emmet](Guia%20de%20estudio%20-%20Teoria.md#3-html-y-css-en-poco-espacio).

**Con Bootstrap:**

| Qué crea | Abreviación |
|---|---|
| Dos columnas | `.container>.row>.col-md-6*2` |
| Botón | `button.btn.btn-primary{Guardar}` |
| Campo de formulario | `.mb-3>label.form-label+input.form-control` |
| Tarjeta | `.card>.card-body>h2.card-title.h5+p.card-text` |
| Menú con cinco enlaces | `header>nav>ul>li*5>a` |

<details>
<summary>Tres tarjetas en una fila</summary>

```text
.container>.row>.col-md-4*3>.card>img.card-img-top[src="foto$.jpg" alt="Producto $"]+.card-body>h2.card-title.h5{Producto $}+p.card-text{Descripción}+a.btn.btn-primary[href="#"]{Ver más}
```

`$` se convierte en 1, 2 y 3.

</details>

<details>
<summary>Preguntas que se abren y cierran</summary>

```text
#preguntas.accordion>.accordion-item*3>h2.accordion-header>button.accordion-button.collapsed[type="button" data-bs-toggle="collapse" data-bs-target="#respuesta$"]{Pregunta $}^#respuesta$.accordion-collapse.collapse[data-bs-parent="#preguntas"]>.accordion-body{Respuesta $}
```

</details>

**Dos errores comunes:**

- Olvidar el punto de una clase. `.container>row` crea la etiqueta `<row>`, que no existe.
- Subir demasiados niveles con `^`. Para poner varios bloques seguidos es más seguro usar paréntesis.

**Ejercicios.** Intenta escribir la abreviación antes de ver la respuesta.

<details>
<summary>1. Una tarjeta con imagen, título, texto y un botón «Leer más»</summary>

```text
.card>img.card-img-top[src="foto.jpg" alt="Foto"]+.card-body>h2.card-title.h5{Título}+p.card-text{Texto}+a.btn.btn-primary[href="#"]{Leer más}
```

</details>

<details>
<summary>2. Un formulario con nombre, correo, contraseña y el botón «Registrar»</summary>

```text
form>(.mb-3>label.form-label[for="nombre"]{Nombre}+input#nombre.form-control)+(.mb-3>label.form-label[for="correo"]{Correo}+input#correo.form-control[type="email"])+(.mb-3>label.form-label[for="clave"]{Contraseña}+input#clave.form-control[type="password"])+button.btn.btn-primary{Registrar}
```

</details>

<details>
<summary>3. Una barra con el nombre del sitio y tres opciones, que se pliega en el teléfono</summary>

```text
nav.navbar.navbar-expand-lg.bg-body-tertiary>.container-fluid>a.navbar-brand[href="#"]{Mi sitio}+button.navbar-toggler[type="button" data-bs-toggle="collapse" data-bs-target="#menu" aria-label="Abrir menú"]>span.navbar-toggler-icon^#menu.collapse.navbar-collapse>ul.navbar-nav>li.nav-item*3>a.nav-link[href="#"]{Opción $}
```

Un solo `^` sale del botón. Con dos, el menú quedaría fuera de `.container-fluid`.

</details>

---

## 9. Variables y funciones en JavaScript

| | Dónde existe | ¿Se puede cambiar? | Uso |
|---|---|---|---|
| `const` | En su bloque `{ }` | No se le asigna otro valor | La primera opción |
| `let` | En su bloque `{ }` | Sí | Contadores y valores que cambian |
| `var` | En toda la función | Sí | Código antiguo. Se evita |

```js
if (true) {
  var a = 1;
  let b = 2;
}
console.log(a);        // 1: var salió del bloque
console.log(typeof b); // "undefined": b no existe aquí
```

Un objeto declarado con `const` sí puede cambiar por dentro: `usuario.nombre = "Eva"` es válido.

**Convertir tipos.** JavaScript no pide declarar el tipo, y eso causa sorpresas:

```js
"5" + 1;          // "51": une textos
Number("5") + 1;  // 6
Number("abc");    // NaN: no es un número
String(5);        // "5"
5 === "5";        // false: === compara valor y tipo
```

**Tres formas de escribir una función:**

```js
function sumar(a, b) {
  return a + b;
}

const restar = (a, b) => a - b; // flecha: sin llaves, devuelve el resultado

(function () {
  const mensaje = "Solo existe aquí";
  console.log(mensaje);
})(); // se ejecuta al momento
```

| | Función normal | Función flecha |
|---|---|---|
| **`this`** | Depende de quién la llama | El del lugar donde se escribió |
| **Con `new`** | Sí | No |
| **Uso** | Métodos y funciones largas | Funciones cortas dentro de otras |

La tercera forma se llama **IIFE**. Sirve para que sus variables no choquen con otras. Hoy casi siempre se usan módulos (`import` y `export`), que ya separan las variables.

**Un *callback* es una función que se entrega a otra** para que la ejecute después:

```js
const precios = [10, 20, 30];
const conIva = precios.map((precio) => precio * 1.16);
boton.addEventListener("click", () => console.log("Clic"));
```

**Desestructurar** es sacar valores en una línea:

```js
const libro = { titulo: "El faro", paginas: 120 };
const { titulo, paginas } = libro;

const [primero, segundo] = ["rojo", "azul"];
```

**Plantillas de texto.** Se escriben entre acentos graves (`` ` ``) y aceptan variables con `${ }`:

```js
const nombre = "Ana";
console.log(`Hola, "${nombre}"`); // Hola, "Ana"
```

---

## 10. Código que espera

| | Qué pasa |
|---|---|
| **Sincrónico** | Cada línea espera a la anterior |
| **Asincrónico** | Una tarea lenta se deja pendiente y el programa continúa |

```js
console.log("Inicio");
setTimeout(() => console.log("Un segundo después"), 1000);
console.log("Fin");
```

```text
Inicio
Fin
Un segundo después
```

Una operación pendiente se representa con una **promesa**. Hay dos formas de usarla:

```js
// Con then y catch
fetch("/libros")
  .then((respuesta) => respuesta.json())
  .then((libros) => console.log(libros))
  .catch((error) => console.error(error));

// Con async y await: se lee de arriba hacia abajo
async function cargar() {
  try {
    const respuesta = await fetch("/libros");
    const libros = await respuesta.json();
    console.log(libros);
  } catch (error) {
    console.error(error);
  }
}
```

- `await` solo se usa dentro de una función `async` o en un módulo.
- `await` detiene esa función, no toda la página.
- Sin `await`, la variable guarda la promesa y no el dato. Es el error más común.

---

## 11. Consumir una API

Las mismas peticiones con las dos herramientas. `token` es el valor que entrega la API al [iniciar sesión](../../Aplicaciones-web-para-I4.0/Unidad-1/Guia%20de%20estudio%20-%20Spring%20Boot%20paso%20a%20paso.md#16-inicio-de-sesión-con-jwt).

**Con `fetch`,** que ya viene en el navegador:

```js
async function pedir(url, opciones) {
  const respuesta = await fetch(url, opciones);
  if (!respuesta.ok) throw new Error(`Error ${respuesta.status}`);
  return respuesta.json();
}

// GET
const libros = await pedir(`${API}/libros`);

// GET con token
const prestamos = await pedir(`${API}/prestamos`, {
  headers: { Authorization: `Bearer ${token}` },
});

// POST con token
const nuevo = await pedir(`${API}/libros`, {
  method: "POST",
  headers: {
    Authorization: `Bearer ${token}`,
    "Content-Type": "application/json",
  },
  body: JSON.stringify({ titulo: "El faro", ejemplares: 3 }),
});
```

**Con Axios,** que se instala con `npm install axios`:

```js
import axios from "axios";

const api = axios.create({ baseURL: API });

// GET
const { data: libros } = await api.get("/libros");

// GET con token
const { data: prestamos } = await api.get("/prestamos", {
  headers: { Authorization: `Bearer ${token}` },
});

// POST con token: primero los datos y después las opciones
const { data: nuevo } = await api.post(
  "/libros",
  { titulo: "El faro", ejemplares: 3 },
  { headers: { Authorization: `Bearer ${token}` } },
);
```

| | `fetch` | Axios |
|---|---|---|
| **Un 404 o un 500** | No es un error: se revisa `ok` | Va a `catch` |
| **Leer el JSON** | `await respuesta.json()` | `respuesta.data` |
| **Enviar un objeto** | `JSON.stringify` y `Content-Type` | Lo hace solo |
| **Mensaje del servidor** | `await respuesta.json()` | `error.response.data` |

Para no repetir el token en cada petición, Axios permite agregarlo en un solo lugar:

```js
api.interceptors.request.use((config) => {
  const token = sessionStorage.getItem("token");
  if (token) config.headers.Authorization = `Bearer ${token}`;
  return config;
});
```

---

## 12. Mostrar un archivo JSON

Sirve para practicar sin una API. Se necesitan dos archivos en la misma carpeta.

**`productos.json`**

```json
[
  { "nombre": "Audífonos", "precio": 250, "categoria": "Electrónica", "imagen": "audifonos.webp" },
  { "nombre": "Lámpara", "precio": 150, "categoria": "Hogar", "imagen": "lampara.webp" },
  { "nombre": "Balón", "precio": 320, "categoria": "Deportes", "imagen": "balon.webp" }
]
```

**`index.html`**

```html
<!DOCTYPE html>
<html lang="es">
<head>
  <meta charset="UTF-8">
  <meta name="viewport" content="width=device-width, initial-scale=1">
  <title>Productos</title>
  <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
</head>
<body>
  <main class="container py-5">
    <h1>Productos</h1>
    <div id="productos" class="row g-3"></div>
  </main>

  <template id="tarjeta">
    <div class="col-12 col-md-6 col-lg-4">
      <article class="card h-100">
        <img class="card-img-top" alt="">
        <div class="card-body">
          <h2 class="h5 card-title"></h2>
          <p class="precio fs-4"></p>
          <span class="badge text-bg-dark"></span>
        </div>
      </article>
    </div>
  </template>

  <script>
    const contenedor = document.querySelector("#productos");
    const plantilla = document.querySelector("#tarjeta");

    function crearTarjeta({ nombre, precio, categoria, imagen }) {
      const tarjeta = plantilla.content.cloneNode(true);
      tarjeta.querySelector("img").src = imagen;
      tarjeta.querySelector("h2").textContent = nombre;
      tarjeta.querySelector(".precio").textContent = `$${precio} MXN`;
      tarjeta.querySelector(".badge").textContent = categoria;
      return tarjeta;
    }

    async function mostrar() {
      try {
        const respuesta = await fetch("productos.json");
        if (!respuesta.ok) throw new Error(`Error ${respuesta.status}`);
        const productos = await respuesta.json();
        contenedor.append(...productos.map(crearTarjeta));
      } catch (error) {
        contenedor.textContent = "No se pudieron cargar los productos.";
        console.error(error);
      }
    }

    mostrar();
  </script>
</body>
</html>
```

Se abre con la extensión *Live Server*. Con doble clic, el navegador bloquea la lectura del archivo.

**También se puede con texto e `innerHTML`:**

```js
contenedor.innerHTML += `<h2>${producto.nombre}</h2>`;
```

| | `<template>` y `textContent` | `innerHTML +=` |
|---|---|---|
| **Un nombre con código HTML** | Se muestra como texto | Se ejecuta |
| **Al agregar varios** | Solo agrega el nuevo | Crea otra vez todo lo anterior |
| **Con `=` en lugar de `+=`** | No aplica | Queda solo el último |

`innerHTML` es aceptable si el contenido es tuyo. Con datos de una API o de otras personas, no.

---

## 13. Un servicio con Express

Una API con las cuatro operaciones sobre usuarios. La teoría está en [Node.js y Express](../../../04-4to-cuatrimestre/Aplicaciones-web-orientadas-a-servicios/Unidad-3/Guia%20de%20estudio%20-%20Teoria.md).

**1. Crear la base:**

```sql
CREATE DATABASE practica;
USE practica;

CREATE TABLE usuarios (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    correo VARCHAR(100) NOT NULL UNIQUE
);
```

**2. Crear el proyecto.** `node -v` indica si Node.js está instalado.

```bash
mkdir servicio-usuarios
cd servicio-usuarios
npm init -y
npm install express mysql2 dotenv
npm install --save-dev nodemon
```

| Paquete | Para qué |
|---|---|
| `express` | Crear la API |
| `mysql2` | Conectarse a MySQL |
| `dotenv` | Leer el archivo `.env` |
| `nodemon` | Reiniciar al guardar un cambio. Solo al desarrollar |

```text
servicio-usuarios/
├── index.js                  Inicia la API
├── db.js                     Conexión
├── modelos/usuario.js        Consultas SQL
├── controladores/usuarios.js Recibe y responde
├── rutas/usuarios.js         Une cada ruta con su función
└── .env                      Contraseñas. No se sube a Git
```

**3. `.env`**

```properties
DB_HOST=localhost
DB_PORT=3306
DB_USER=tu_usuario
DB_PASSWORD=tu_contrasena
DB_NAME=practica
PORT=3000
```

Se agregan `.env` y `node_modules/` al archivo `.gitignore`.

**4. `db.js`**

```js
const mysql = require("mysql2/promise");

module.exports = mysql.createPool({
  host: process.env.DB_HOST,
  port: process.env.DB_PORT,
  user: process.env.DB_USER,
  password: process.env.DB_PASSWORD,
  database: process.env.DB_NAME,
});
```

**5. `modelos/usuario.js`**

```js
const db = require("../db");

async function todos() {
  const [filas] = await db.query("SELECT * FROM usuarios");
  return filas;
}

async function uno(id) {
  const [filas] = await db.query("SELECT * FROM usuarios WHERE id = ?", [id]);
  return filas[0];
}

async function crear(nombre, correo) {
  const [resultado] = await db.query(
    "INSERT INTO usuarios (nombre, correo) VALUES (?, ?)",
    [nombre, correo],
  );
  return { id: resultado.insertId, nombre, correo };
}

async function actualizar(id, nombre, correo) {
  const [resultado] = await db.query(
    "UPDATE usuarios SET nombre = ?, correo = ? WHERE id = ?",
    [nombre, correo, id],
  );
  return resultado.affectedRows > 0;
}

async function eliminar(id) {
  const [resultado] = await db.query("DELETE FROM usuarios WHERE id = ?", [id]);
  return resultado.affectedRows > 0;
}

module.exports = { todos, uno, crear, actualizar, eliminar };
```

Los `?` se llenan con los valores de la lista. Así un texto malicioso no puede cambiar la consulta.

**6. `controladores/usuarios.js`**

```js
const usuarios = require("../modelos/usuario");

const noExiste = (respuesta) => respuesta.status(404).json({ mensaje: "No existe ese usuario" });

function leerDatos({ nombre, correo } = {}) {
  if (typeof nombre !== "string" || !nombre.trim()) return null;
  if (typeof correo !== "string" || !correo.includes("@")) return null;
  return [nombre.trim(), correo.trim()];
}

async function listar(peticion, respuesta) {
  respuesta.json(await usuarios.todos());
}

async function buscar(peticion, respuesta) {
  const usuario = await usuarios.uno(peticion.params.id);
  if (!usuario) return noExiste(respuesta);
  respuesta.json(usuario);
}

async function crear(peticion, respuesta) {
  const datos = leerDatos(peticion.body);
  if (!datos) return respuesta.status(400).json({ mensaje: "Revisa el nombre y el correo" });
  respuesta.status(201).json(await usuarios.crear(...datos));
}

async function actualizar(peticion, respuesta) {
  const datos = leerDatos(peticion.body);
  if (!datos) return respuesta.status(400).json({ mensaje: "Revisa el nombre y el correo" });
  const cambio = await usuarios.actualizar(peticion.params.id, ...datos);
  if (!cambio) return noExiste(respuesta);
  respuesta.json({ mensaje: "Usuario actualizado" });
}

async function eliminar(peticion, respuesta) {
  const borrado = await usuarios.eliminar(peticion.params.id);
  if (!borrado) return noExiste(respuesta);
  respuesta.json({ mensaje: "Usuario eliminado" });
}

module.exports = { listar, buscar, crear, actualizar, eliminar };
```

**7. `rutas/usuarios.js`**

```js
const { Router } = require("express");
const controlador = require("../controladores/usuarios");

const rutas = Router();

rutas.get("/", controlador.listar);
rutas.get("/:id", controlador.buscar);
rutas.post("/", controlador.crear);
rutas.put("/:id", controlador.actualizar);
rutas.delete("/:id", controlador.eliminar);

module.exports = rutas;
```

**8. `index.js`**

```js
require("dotenv").config();
const express = require("express");
const rutasUsuarios = require("./rutas/usuarios");

const app = express();
app.use(express.json());
app.use("/usuarios", rutasUsuarios);

app.use((error, peticion, respuesta, siguiente) => {
  if (error.code === "ER_DUP_ENTRY") {
    return respuesta.status(409).json({ mensaje: "Ese correo ya está registrado" });
  }
  if (error.status === 400) {
    return respuesta.status(400).json({ mensaje: "El JSON está mal escrito" });
  }
  console.error(error);
  respuesta.status(500).json({ mensaje: "No se pudo completar la operación" });
});

const puerto = process.env.PORT ?? 3000;
app.listen(puerto, () => console.log(`API en http://localhost:${puerto}`));
```

- `dotenv` va en la primera línea: `db.js` necesita las variables al cargarse.
- La función con cuatro parámetros recibe los errores de todas las rutas. En **Express 5** también los de funciones `async`; en Express 4 cada una necesita su `try`.
- El error completo se guarda en la terminal. Al usuario se le envía un mensaje sencillo.

**9. Iniciar y probar** con Postman o Thunder Client:

```bash
npx nodemon index.js
```

| Petición | Cuerpo | Código |
|---|---|---|
| `POST /usuarios` | `{"nombre": "Ana", "correo": "ana@ejemplo.com"}` | 201 |
| `POST /usuarios` | El mismo | 409 |
| `POST /usuarios` | `{"nombre": ""}` | 400 |
| `GET /usuarios` | | 200 |
| `GET /usuarios/99` | | 404 |
| `PUT /usuarios/1` | `{"nombre": "Ana L.", "correo": "ana@ejemplo.com"}` | 200 |
| `DELETE /usuarios/1` | | 200 |

---

## 14. Git

Git guarda el historial de un proyecto. GitHub es un sitio que guarda una copia en internet para compartirla.

| Palabra | Qué es |
|---|---|
| **Repositorio** | La carpeta del proyecto con su historial. Puede ser local o remoto |
| **Commit** | Un punto guardado, con mensaje, fecha e identificador |
| **Rama** (*branch*) | Una línea de trabajo separada |
| **`main`** | La rama principal. Antes se llamaba `master` |
| **Fusión** (*merge*) | Unir los cambios de una rama con otra |
| **Conflicto** | Dos ramas cambiaron la misma línea y hay que elegir |

**Una forma de imaginarlo.** El proyecto es la historia de un videojuego. Cada commit es un punto de guardado. Una rama es otra partida que empieza desde uno de esos puntos: ahí se prueba algo arriesgado sin afectar la partida principal. Si sale bien, se fusiona. Si no, se abandona.

```mermaid
gitGraph
    commit id: "Inicio"
    commit id: "Menú"
    branch buscador
    commit id: "Campo de búsqueda"
    commit id: "Filtro"
    checkout main
    commit id: "Corregir título"
    merge buscador
```

**Empezar**

| Comando | Qué hace |
|---|---|
| `git init` | Crea un repositorio en la carpeta actual |
| `git clone <dirección>` | Copia uno que ya existe |
| `git remote add origin <dirección>` | Une el repositorio local con el de GitHub |

**Guardar y compartir**

| Comando | Qué hace |
|---|---|
| `git status` | Muestra qué cambió |
| `git add index.html` | Elige qué se va a guardar |
| `git commit -m "Agregar menú"` | Guarda un punto en el historial |
| `git push -u origin main` | Sube los commits. `-u` solo se escribe la primera vez |
| `git fetch` | Descarga los cambios sin aplicarlos |
| `git pull` | Descarga los cambios y los aplica: `fetch` más `merge` |
| `git log --oneline` | Lista los commits, uno por línea |

**Ramas**

| Comando | Qué hace |
|---|---|
| `git branch` | Lista las ramas |
| `git checkout buscador` | Cambia a una rama |
| `git checkout -b buscador` | La crea y cambia a ella |
| `git merge buscador` | Trae sus cambios a la rama actual |

`git switch buscador` y `git switch -c buscador` hacen lo mismo que `checkout`. Son más recientes y claros.

**Deshacer**

| Comando | El commit | Tus archivos | Cuándo se usa |
|---|---|---|---|
| `git restore archivo` | No cambia | Pierde lo que no se guardó | Descartar una prueba |
| `git reset --soft HEAD~1` | Se quita | Quedan listos para otro commit | Corregir el último commit |
| `git reset --mixed HEAD~1` | Se quita | Conservan los cambios, sin `git add` | Volver a elegir qué guardar. Es la opción por defecto |
| `git reset --hard HEAD~1` | Se quita | **Vuelven al commit anterior** | Descartar todo |
| `git revert <commit>` | Agrega uno que lo cancela | Se actualizan | El commit ya se subió |

- `HEAD~1` significa «un commit antes del actual».
- `--hard` borra sin preguntar los cambios que no tenían commit, y no se recuperan. Un commit quitado sí se puede encontrar un tiempo con `git reflog`.
- No se usa `reset` con commits que ya se subieron: el historial de los demás dejaría de coincidir. Para eso está `revert`.

El trabajo en equipo y la solución de conflictos, paso a paso, están en la [guía de Git y GitHub](../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/Guia%20de%20Git%20y%20GitHub.md). Para practicar en el navegador: [Learn Git Branching](https://learngitbranching.js.org/?locale=es_MX).

---

## 15. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre colspan y rowspan?</summary>

`colspan` une columnas y `rowspan` une filas.

</details>

<details>
<summary>Un video con autoplay no inicia solo. ¿Qué le falta?</summary>

`muted`. Los navegadores bloquean el inicio automático con sonido.

</details>

<details>
<summary>¿Qué ventaja tiene &lt;button&gt; sobre un &lt;div&gt; con un clic?</summary>

Funciona con el teclado y los lectores de pantalla lo anuncian como botón.

</details>

<details>
<summary>¿Qué crea ul&gt;li.dato$*2?</summary>

Una lista con dos elementos, con las clases `dato1` y `dato2`.

</details>

<details>
<summary>¿Por qué se prefiere const a var?</summary>

`const` solo existe en su bloque y no se puede reasignar. `var` sale del bloque y puede chocar con otra variable.

</details>

<details>
<summary>¿En qué orden aparecen estos textos? console.log("A"); setTimeout(() =&gt; console.log("B"), 0); console.log("C");</summary>

A, C, B. `setTimeout` espera a que termine el código actual, aunque el tiempo sea 0.

</details>

<details>
<summary>En Axios, ¿dónde va el token en una petición POST?</summary>

En el tercer valor, dentro de `headers`. El segundo son los datos.

</details>

<details>
<summary>¿Qué diferencia hay entre git fetch y git pull?</summary>

`fetch` solo descarga. `pull` descarga y además une los cambios con tu rama.

</details>

<details>
<summary>Subiste un commit con un error. ¿reset o revert?</summary>

`revert`. Agrega un commit que lo cancela y no cambia el historial de los demás.

</details>

---

## 16. Para profundizar

- [Elementos de HTML](https://developer.mozilla.org/es/docs/Web/HTML/Reference/Elements)
- [Abreviaciones de Emmet](https://docs.emmet.io/cheat-sheet/)
- [Guía de JavaScript](https://developer.mozilla.org/es/docs/Web/JavaScript/Guide)
- [Documentación de Axios](https://axios-http.com/es/docs/intro)
- [Documentación de Express](https://expressjs.com/)
- [Libro de Git](https://git-scm.com/book/es/v2)

[Volver a la materia](../README.md)
