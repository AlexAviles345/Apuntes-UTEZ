# Investigación de tecnologías web

Investigación individual sobre los lenguajes y formatos que se usan en una página web, y sobre los principios para que sea fácil de usar.

## Objetivo

El objetivo se deduce del contenido: definir cada tecnología, explicar para qué sirve y mostrar su sintaxis.

| Tema | Definición y uso | Ejemplo | Teoría |
|---|---|---|---|
| XML | Cumple | Cumple | [Sección 8](../../Guia%20de%20estudio%20-%20Teoria.md#8-xml-y-json) |
| HTML | Cumple parcialmente | Cumple parcialmente | [Sección 1](../../Guia%20de%20estudio%20-%20Teoria.md#1-html) |
| JavaScript | Cumple | Cumple | [Sección 5](../../Guia%20de%20estudio%20-%20Teoria.md#5-javascript) |
| JSX | Cumple | No cumple | [Sección 9](../../Guia%20de%20estudio%20-%20Teoria.md#9-jsx) |
| CSS | Cumple | Cumple | [Sección 2](../../Guia%20de%20estudio%20-%20Teoria.md#2-css) |
| JSP | Cumple | Cumple parcialmente | [Unidad 1](../../../Unidad-1/Guia%20de%20estudio%20-%20Teoria.md#4-servlets-y-jsp) |
| ECMAScript | Cumple parcialmente | — | [Sección 5](../../Guia%20de%20estudio%20-%20Teoria.md#5-javascript) |
| JSON | Cumple | Cumple | [Sección 8](../../Guia%20de%20estudio%20-%20Teoria.md#8-xml-y-json) |
| Heurísticas de Nielsen | Cumple | Cumple | [Sección 11](../../Guia%20de%20estudio%20-%20Teoria.md#11-heurísticas-de-usabilidad) |
| Bootstrap | Cumple | Falta | [Sección 10](../../Guia%20de%20estudio%20-%20Teoria.md#10-bootstrap) |

## Resumen

| Tecnología | En una línea | Dónde se ejecuta o se usa |
|---|---|---|
| **HTML** | Estructura y contenido de la página | Navegador |
| **CSS** | Aspecto de la página | Navegador |
| **JavaScript** | Comportamiento e interacción | Navegador y Node.js |
| **ECMAScript** | El estándar que define a JavaScript | — |
| **JSX** | Interfaz escrita dentro de JavaScript | Se convierte antes de llegar al navegador |
| **JSP** | Página HTML generada con Java | Servidor, como Tomcat |
| **XML** | Datos con etiquetas propias | Archivos de configuración |
| **JSON** | Datos en pares de clave y valor | API y configuración |
| **Bootstrap** | Estilos y componentes listos para usar | Navegador |

## Revisión del trabajo

**Resultado:** Cumple parcialmente. Cubre los diez temas y sus fuentes. Un ejemplo no compila, hay una fecha equivocada y dos ejemplos enseñan malas prácticas.
**Comprobado con:** comparación con MDN y la documentación de React, y lectura de cada ejemplo.

### Lo que está bien

- Usa siempre el mismo orden: qué es, para qué sirve y un ejemplo.
- Explica las diez heurísticas con casos concretos.
- Separa bien el papel de HTML y el de CSS.

### Errores y cómo corregirlos

> **El ejemplo de JSX no compila.**
> **Por qué está mal:** escribe `const Btn ()=> <button …>`. Falta el signo `=` que asigna la función. Además usa comillas tipográficas en `alert(“Hola”)`, que JavaScript no reconoce.
> **Cómo mejorarlo:**
>
> ```jsx
> const Btn = () => <button onClick={() => alert("Hola")}>Enviar</button>;
> ```

> **Dice que ECMAScript es el estándar desde 2015.**
> **Por qué está mal:** la primera edición es de 1997. En 2015 salió la sexta, la que trajo `let`, `const` y las clases.
> **Cómo mejorarlo:** «ECMAScript define el lenguaje desde 1997. En 2015 tuvo su cambio más grande y desde entonces se actualiza cada año».

> **El ejemplo de JSP compara textos con `!=`.**
> **Por qué está mal:** en Java, `nombre != ""` compara si son el mismo objeto, no si tienen el mismo contenido. Puede entrar a la condición con un texto vacío.
> **Cómo mejorarlo:** `!nombre.isEmpty()`.

> **El mismo ejemplo escribe en la página lo que envía el usuario.**
> **Por qué está mal:** si alguien escribe código HTML en lugar de su nombre, el navegador lo ejecuta. Es un ataque **XSS**.
> **Cómo mejorarlo:** escapar el texto con `<c:out>`, como se explica en la [Unidad 3](../../../Unidad-3/Guia%20de%20estudio%20-%20Teoria.md#6-seguridad-básica).

> **Dice que HTML «relata la apariencia» de la página.**
> **Por qué está mal:** la apariencia es tarea de CSS, como explica bien el propio trabajo unas páginas después.
> **Cómo mejorarlo:** «HTML describe la estructura y el significado del contenido».

### Mejoras opcionales

- El ejemplo de HTML usa `id="una capa"`. Un `id` no lleva espacios. También le faltan `lang` y `charset`.
- Agregar un ejemplo de Bootstrap, el único tema sin código.
- Preparar un solo ejemplo que use varias tecnologías juntas. Así se ve cómo se relacionan.

## Fuentes consultadas

Sintaxis de XML (ya no está en línea) · [HTML](https://www.vadavo.com/blog/html-que-es-y-para-que-sirve/) · [JavaScript](https://kodigo.org/para-que-se-utiliza-javascript/) · [JSX](https://codigofacilito.com/articulos/jsx-funcionamiento) · [CSS](https://www.hostinger.mx/tutoriales/que-es-css) · JSP (ya no está en línea) · ECMAScript (ya no está en línea) · [JSON](https://www.oracle.com/mx/database/what-is-json/) · [Heurísticas](https://bringconnections.com/tipos-heuristicas-usabilidad-nielsen/#ancla-2) · [Bootstrap](https://www.hostinger.mx/tutoriales/que-es-bootstrap)

[Volver a la materia](../../../README.md)
