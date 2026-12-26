# Unidad 1 — Tipos de aplicaciones y bases de la web

Qué opciones hay para crear una app y qué se necesita saber de HTML, CSS y JavaScript antes de usar React.

## Tabla de Contenidos

1. [Tipos de aplicaciones](#1-tipos-de-aplicaciones)
2. [Cómo funciona una app multiplataforma](#2-cómo-funciona-una-app-multiplataforma)
3. [HTML y CSS en poco espacio](#3-html-y-css-en-poco-espacio)
4. [Diseño adaptable](#4-diseño-adaptable)
5. [Bootstrap](#5-bootstrap)
6. [Pedir datos con fetch](#6-pedir-datos-con-fetch)
7. [JavaScript que se usa en React](#7-javascript-que-se-usa-en-react)
8. [Errores frecuentes](#8-errores-frecuentes)
9. [Preguntas de repaso](#9-preguntas-de-repaso)
10. [Para profundizar](#10-para-profundizar)

---

## 1. Tipos de aplicaciones

Una app se puede construir de varias formas. La elección depende del presupuesto, del equipo y de lo que la app necesita del teléfono.

| Tipo | Cómo se hace | Dónde se obtiene |
|---|---|---|
| **Nativa** | Con las herramientas de cada sistema: Kotlin en Android y Swift en iPhone | En la tienda de apps |
| **Multiplataforma** | Con un solo código para los dos sistemas: React Native o Flutter | En la tienda de apps |
| **Web** | Con HTML, CSS y JavaScript | En una dirección de internet |
| **Web progresiva (PWA)** | Es una web con funciones extra | En una dirección; también se puede instalar |

| Pregunta | Nativa | Multiplataforma | Web | PWA |
|---|---|---|---|---|
| ¿Cuántos códigos se mantienen? | Uno por sistema | Uno | Uno | Uno |
| ¿Funciona sin internet? | Sí | Sí | No | Sí, si se programa |
| ¿Usa cámara, GPS y sensores? | Todos | Casi todos | Algunos | Algunos |
| ¿Cómo se actualiza? | Desde la tienda | Desde la tienda | Al recargar | Al abrirla con internet |
| ¿Cuánto cuesta? | Más | Medio | Menos | Menos |

**Cuál elegir:**

- Un juego con muchos gráficos: nativa.
- Una tienda para Android y iPhone con un equipo pequeño: multiplataforma.
- Un sistema interno que se usa en computadoras: web.
- Un menú de restaurante que se consulta sin instalar nada: web o PWA.

---

## 2. Cómo funciona una app multiplataforma

En **React Native** se escribe JavaScript, pero en pantalla aparecen los controles propios de cada sistema. Un `Text` se convierte en un texto nativo de Android o de iPhone; no es una página web dentro de la app.

```mermaid
flowchart LR
    J[Código JavaScript] --> R[React Native]
    R --> A[Controles de Android]
    R --> I[Controles de iPhone]
```

Las apps **híbridas** son distintas: muestran una página web dentro de una ventana de la app. Son fáciles de hacer, pero no usan los controles del sistema.

Las versiones anteriores de React Native enviaban mensajes entre JavaScript y el sistema por un «puente» (*bridge*). Desde la versión 0.76, los proyectos nuevos usan otra arquitectura que los comunica directamente.

Una **PWA** es una página con dos piezas más:

| Pieza | Función |
|---|---|
| Manifiesto | Archivo con el nombre, el icono y los colores para poder instalarla |
| *Service worker* | Programa que guarda archivos y permite abrirla sin conexión |

---

## 3. HTML y CSS en poco espacio

HTML organiza el contenido y CSS le da estilo. Se explican con detalle en [Aplicaciones Web](../../../03-3er-cuatrimestre/Aplicaciones-web/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md).

| Etiqueta | Uso |
|---|---|
| `<header>`, `<main>`, `<footer>` | Partes de la página |
| `<section>`, `<article>` | Grupos de contenido |
| `<nav>` | Menú |
| `<form>`, `<input>`, `<label>` | Formularios |
| `<img alt="...">` | Imagen con su descripción |

**Modelo de caja.** El tamaño de un elemento suma contenido, relleno (`padding`), borde y margen. Con `box-sizing: border-box` el ancho ya incluye el relleno y el borde. Evita que un elemento de `width: 100%` se salga de la pantalla.

**Para colocar elementos:**

| Herramienta | Cuándo conviene |
|---|---|
| Flexbox | Una sola dirección: un menú o una fila de botones |
| Grid | Filas y columnas a la vez: una galería |

```css
.tarjetas {
  display: grid;
  grid-template-columns: repeat(auto-fit, minmax(220px, 1fr));
  gap: 16px;
}
```

Con esa regla caben tantas columnas como permita el ancho, sin escribir una para cada tamaño.

**Escribir HTML más rápido.** Visual Studio Code incluye Emmet: se escribe una abreviación y se presiona <kbd>Tab</kbd>.

| Abreviación | Resultado |
|---|---|
| `!` | La estructura completa de una página |
| `ul>li*3` | Una lista con tres elementos. `>` es «dentro de» y `*` repite |
| `h1+p` | Un título y, a su lado, un párrafo |
| `.tarjeta` | `<div class="tarjeta"></div>` |
| `#menu` | `<div id="menu"></div>` |
| `p{Hola}` | `<p>Hola</p>` |
| `a[href="#"]` | `<a href="#"></a>` |
| `li.item$*3` | Tres elementos con las clases `item1`, `item2` e `item3` |
| `(header>h1)+main>p*2` | Los paréntesis agrupan: encabezado y, después, contenido |
| `div>p^footer` | `^` sube un nivel: el pie queda fuera del `div` |

---

## 4. Diseño adaptable

Una página adaptable se ve bien en un teléfono y en una computadora. Necesita tres cosas.

**1. Esta línea en el HTML.** Sin ella, el teléfono muestra la página encogida:

```html
<meta name="viewport" content="width=device-width, initial-scale=1.0">
```

**2. Tamaños flexibles:** porcentajes, `max-width` y `rem` en lugar de anchos fijos.

**3. Reglas `@media`,** que solo se aplican si se cumple una condición:

```css
.caja { background: blue; }

@media (min-width: 601px) {
  .caja { background: green; }
}

@media (min-width: 1024px) {
  .caja { background: red; }
}
```

| Condición | Se aplica cuando el ancho es |
|---|---|
| `max-width: 600px` | 600 px o menos |
| `min-width: 601px` | 601 px o más |

Conviene empezar por el estilo del teléfono y agregar cambios para pantallas mayores. Se llama **primero el móvil** (*mobile first*) y necesita menos reglas.

---

## 5. Bootstrap

Bootstrap es una colección de estilos y componentes ya hechos. Su sistema de columnas divide el ancho en 12 partes.

```html
<div class="container">
  <div class="row">
    <div class="col-12 col-md-6 col-lg-4">Producto</div>
    <div class="col-12 col-md-6 col-lg-4">Producto</div>
    <div class="col-12 col-md-6 col-lg-4">Producto</div>
  </div>
</div>
```

| Clase | Desde | Columnas en el ejemplo |
|---|---|---|
| `col-12` | Cualquier ancho | Ocupa 12 de 12: una por fila |
| `col-md-6` | 768 px | Ocupa 6 de 12: dos por fila |
| `col-lg-4` | 992 px | Ocupa 4 de 12: tres por fila |

Los componentes que se mueven, como las ventanas y los menús desplegables, necesitan también su archivo de JavaScript. Un botón abre una ventana si `data-bs-target` coincide con el `id` de esa ventana. Si el `id` no existe, no pasa nada.

---

## 6. Pedir datos con fetch

`fetch` hace una petición a una dirección. Como la respuesta tarda, se espera con `await`.

```js
async function cargarProductos() {
  try {
    const respuesta = await fetch("https://fakestoreapi.com/products");
    if (!respuesta.ok) throw new Error(`Error ${respuesta.status}`);
    return await respuesta.json();
  } catch (error) {
    console.error(error);
    return [];
  }
}
```

**Lo más importante:** `fetch` solo falla cuando no hay conexión. Si el servidor responde 404 o 500, `catch` no se ejecuta. Por eso hay que revisar `respuesta.ok`.

| Forma | Ventaja | Desventaja |
|---|---|---|
| `fetch` | Ya viene en el navegador | Hay que revisar `ok` y convertir el JSON |
| Axios | Convierte el JSON y trata 404 y 500 como errores | Es una librería que se instala |
| `XMLHttpRequest` | Funciona en navegadores muy antiguos | Es largo de escribir |

Para enviar datos:

```js
await fetch(url, {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ nombre: "Leche", precio: 23.5 }),
});
```

**Archivos locales.** También se puede leer un archivo propio con `fetch("productos.json")`. La página debe abrirse con un servidor, como la extensión Live Server. Si se abre con doble clic, el navegador bloquea la lectura.

**Cuidado con `innerHTML`.** Si el texto viene de un usuario o de una API, puede traer código. Para mostrar texto usa `textContent`.

**Formularios.** Un botón dentro de un `<form>` envía el formulario y recarga la página. Se evita con `evento.preventDefault()`.

---

## 7. JavaScript que se usa en React

| Herramienta | Ejemplo | Para qué |
|---|---|---|
| Función flecha | `(x) => x * 2` | Funciones cortas |
| Desestructuración | `const { nombre } = usuario` | Sacar datos de un objeto |
| Propagación | `[...lista, nuevo]` | Copiar y agregar |
| `map` | `lista.map((x) => x.nombre)` | Transformar cada elemento |
| `filter` | `lista.filter((x) => x.id !== 3)` | Quitar elementos |
| `find` | `lista.find((x) => x.id === 3)` | Buscar uno |
| Condicional corto | `activo ? "Sí" : "No"` | Elegir entre dos valores |
| Acceso opcional | `usuario?.correo` | No fallar si falta el dato |
| Módulos | `import` y `export` | Repartir el código en archivos |

`map` y `filter` devuelven una lista nueva y no cambian la original. React depende de eso para saber que algo cambió.

---

## 8. Errores frecuentes

| Lo que pasa | Causa | Solución |
|---|---|---|
| La página se recarga al buscar | El botón envía el formulario | `evento.preventDefault()` |
| `Cannot read properties of undefined` | Se usó un dato que no llegó | Revisar `respuesta.ok` antes |
| `Unexpected token '<'` al leer JSON | El servidor respondió una página HTML | Revisar la dirección |
| La página se ve encogida en el teléfono | Falta la etiqueta `viewport` | Agregarla en `<head>` |
| Aparece desplazamiento horizontal | Un elemento mide más que la pantalla | `box-sizing: border-box` y `max-width: 100%` |
| Error de CORS | La API no permite peticiones desde tu página | Se configura en el servidor |

---

## 9. Preguntas de repaso

<details>
<summary>¿Qué diferencia hay entre una app nativa y una multiplataforma?</summary>

La nativa se escribe para un solo sistema. La multiplataforma usa un código que sirve para varios.

</details>

<details>
<summary>¿Qué agrega una PWA a una página web?</summary>

Se puede instalar y abrir sin conexión, gracias al manifiesto y al *service worker*.

</details>

<details>
<summary>Si una API responde 404, ¿se ejecuta `catch` con `fetch`?</summary>

No. `fetch` solo falla si no hay conexión. Hay que revisar `respuesta.ok`.

</details>

<details>
<summary>¿Cuántas tarjetas caben por fila con `col-lg-3` en una pantalla de 1200 px?</summary>

Cuatro. Cada una ocupa 3 de las 12 partes.

</details>

<details>
<summary>¿Qué hace `box-sizing: border-box`?</summary>

Cuenta el relleno y el borde dentro del ancho del elemento.

</details>

<details>
<summary>¿Por qué no conviene usar `innerHTML` con texto de un usuario?</summary>

Porque ese texto puede contener código que se ejecutaría en la página.

</details>

---

## 10. Para profundizar

- [Aprender desarrollo web](https://developer.mozilla.org/es/docs/Learn_web_development)
- [Uso de fetch](https://developer.mozilla.org/es/docs/Web/API/Fetch_API/Using_Fetch)
- [Columnas de Bootstrap](https://getbootstrap.com/docs/5.3/layout/grid/)
- [Aplicaciones web progresivas](https://web.dev/explore/progressive-web-apps)
- [CSS y Bootstrap](Guia%20de%20estudio%20-%20CSS%20y%20Bootstrap.md): selectores, animaciones, cuadrícula y componentes
- [Repaso web](Guia%20de%20estudio%20-%20Repaso%20web.md): HTML, JavaScript, APIs, Express y Git desde el inicio
- [JavaScript en Aplicaciones Web](../../../03-3er-cuatrimestre/Aplicaciones-web/Unidad-2/Guia%20de%20estudio%20-%20Teoria.md)
- [Guía de Git y GitHub](../../../03-3er-cuatrimestre/Integradora-I/Proyecto-integrador/Guia%20de%20Git%20y%20GitHub.md)

[Volver a la materia](../README.md)
