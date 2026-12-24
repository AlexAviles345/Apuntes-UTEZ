# JavaScript en el navegador

Tres páginas que leen datos del usuario, hacen cálculos y muestran información de un servicio web.

## Objetivo

Los objetivos se deducen del contenido de cada página.

| Página | Objetivo | Estado |
|---|---|---|
| [js](js/index.html) | Mostrar valores con JavaScript y leer dos campos | Cumple |
| [js2](js2/index.html) | Calculadora de cuatro operaciones y búsqueda del mayor y menor de tres números | Cumple |
| [js3](js3/index.html) | Cargar una lista de países desde un servicio web | No funciona actualmente |

![Calculadora y formulario para encontrar el número mayor y menor](imagenes/01-calculadora.webp)

## Cómo funciona

### Calculadora

1. El usuario escribe los números y presiona un botón.
2. `onclick` llama a la función de esa operación.
3. `getData()` lee los campos y los convierte a número.
4. La función calcula y `MostrarResultado()` muestra un aviso.

Los campos de texto siempre devuelven un `String`. Sin la conversión, `3 + 5` daría `35`.

| Entrada | Sumar | Restar | Multiplicar | Dividir |
|---|---|---|---|---|
| 3 y 5 | 8 | -2 | 15 | 0.6 |

### Lista de países

Así se veía la página cuando el servicio entregaba los datos:

![Lista con los nombres oficiales de los países](imagenes/02-lista-de-paises.webp)

![Menú desplegable con los mismos países](imagenes/03-menu-de-paises.webp)

`fetch` pide los datos, `response.json()` los convierte en un arreglo y un ciclo crea un elemento por país, tanto en la lista como en el menú desplegable. Si algo falla, `.catch` escribe el error en la consola.

## Ejecución

Abre el archivo `index.html` de cada carpeta en el navegador. Con F12 se ven los mensajes de `console.log`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente.
**Comprobado con:** ejecución de las funciones con números enteros, decimales, campos vacíos, empates y división entre cero. La lista de países se probó con datos de ejemplo, porque el servicio original ya no los entrega.

### Lo que está bien

- La calculadora separa la lectura, el cálculo y la salida en funciones.
- El mayor y el menor se obtienen correctamente también cuando hay números iguales.
- La petición de países maneja los errores de red.

### Errores y cómo corregirlos

> **La lista de países aparece vacía.** [index.html](js3/index.html), línea 34.
> **Por qué ocurre:** la versión 3.1 del servicio [se retiró](https://restcountries.com/docs/countries/legacy-api-deprecation). Ahora responde con un aviso en lugar de la lista. Como ese aviso no es un arreglo, el ciclo no se ejecuta y la página no muestra ningún error.
> **Cómo mejorarlo:** usar la versión vigente y comprobar la forma de la respuesta. Revisar solo `respuesta.ok` no alcanza, porque el aviso llega con código 200.
>
> ```javascript
> const respuesta = await fetch(url);
> const datos = await respuesta.json();
> if (!respuesta.ok || !Array.isArray(datos)) {
>     throw new Error("El servicio no devolvió la lista de países");
> }
> ```

> **La calculadora ignora los decimales.** [index.html](js2/index.html), líneas 32 y 34.
> **Por qué está mal:** `parseInt("2.5", 10)` devuelve `2`, así que 2.5 + 1 da 3. Con un campo vacío muestra `NaN`.
> **Cómo mejorarlo:** convertir con `Number` y validar.
>
> ```javascript
> function leerNumero(id) {
>     const texto = document.getElementById(id).value.trim();
>     return texto === "" ? NaN : Number(texto);
> }
>
> if (Number.isNaN(num1) || Number.isNaN(num2)) {
>     alert("Escribe dos números");
>     return;
> }
> ```

> **Un campo vacío altera el mayor y el menor.** [index.html](js2/index.html), líneas 73 a 110.
> **Por qué está mal:** cualquier comparación con `NaN` es falsa. Con un campo vacío, 1 y 2, el programa responde como si solo existieran dos números.
> **Cómo mejorarlo:** validar los tres valores antes de comparar. Después, `Math.max(num1, num2, num3)` y `Math.min(num1, num2, num3)` sustituyen todos los `if`.

> **Dividir entre cero muestra `Infinity`.** [index.html](js2/index.html), línea 69.
> **Por qué está mal:** JavaScript no lanza un error al dividir entre cero.
> **Cómo mejorarlo:** revisar que `num2` no sea 0 y mostrar un mensaje.

### Mejoras opcionales

> **Los datos externos se insertan como HTML.** [index.html](js3/index.html), líneas 41 a 48.
> **Por qué conviene cambiarlo:** si el servicio devolviera etiquetas, el navegador las interpretaría. Es la base de los ataques XSS.
> **Cómo mejorarlo:** crear los elementos y asignar el texto con [`textContent`](https://developer.mozilla.org/es/docs/Web/API/Node/textContent).
>
> ```javascript
> const elemento = document.createElement("li");
> elemento.textContent = pais.name.official;
> lista.appendChild(elemento);
> ```

- Las tres páginas cargan `main.css` y `main.js`, que no existen. El navegador muestra dos errores en la consola.
- En `js3`, la lista `<ul>` se inserta dentro de un párrafo `<p>`, y HTML no lo permite. Conviene usar un `<ul id="paises">`.
- En `js`, si el segundo número es mayor o son iguales, no aparece ningún aviso.
- `const` y `let` son preferibles a `var`, porque limitan la variable al bloque donde se usa.
- Las funciones suelen empezar con minúscula: `sumar()` en lugar de `Sumar()`.

## Conceptos para repasar

- [JavaScript en una página web](../../Guia%20de%20estudio%20-%20Teoria.md#10-javascript-en-una-página-web)

[Volver a los trabajos](../README.md)
