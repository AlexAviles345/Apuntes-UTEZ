# Compra en BlazeDemo

Prueba de un flujo completo en [BlazeDemo](https://blazedemo.com), una agencia de viajes ficticia: buscar un vuelo, elegirlo y pagarlo.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Elegir origen y destino | [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L12-L17) | Cumple |
| Elegir el vuelo 234 de United Airlines | [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L19-L20) | Cumple |
| Llenar los datos de compra | [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L22-L33) | Cumple |
| Guardar capturas antes y después de pagar | [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L34-L40) | Cumple |
| Comprobar que la compra terminó | — | No cumple: no hay ninguna aserción |

## Cómo funciona

```mermaid
flowchart LR
    A[Inicio<br>origen y destino] --> B[Lista de vuelos<br>segundo vuelo] --> C[Datos y pago] --> D[Confirmación]
```

![Formulario lleno y página de confirmación](imagenes/compra.webp)

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior e internet. Dentro de `blazedemo`:

```bash
npm install
npx cypress run
```

Las capturas quedan en `cypress/screenshots`.

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Cypress 13.16 y Node.js 24. La prueba termina sin errores.

### Lo que está bien

- Recorre tres páginas, como lo haría una persona.
- Usa los `id` del formulario, que son selectores estables.
- Limpia el mes y el año antes de escribir, porque ya traen un valor.

### Errores y cómo corregirlos

> **La prueba pasa aunque la compra falle.** [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L36-L40), líneas 36 a 40.
>
> **Por qué está mal:** hace clic en "Purchase Flight", guarda una captura y termina. Si apareciera una página de error, también pasaría.
>
> **Cómo mejorarlo:** comprobar la página final:
>
> ```javascript
> cy.url().should('include', '/confirmation.php')
> cy.contains('h1', 'Thank you for your purchase today!').should('be.visible')
> ```

> **Nadie notó que el sitio ignora los datos.**
>
> **Por qué está mal:** se elige de México a Nueva York y la página muestra "from TLV to SFO". Se escribe una tarjeta que termina en 3456 y la confirmación dice 1111. En BlazeDemo es normal porque es una demostración, pero en un sistema real serían defectos graves.
>
> **Cómo mejorarlo:** comparar lo que se eligió con lo que se muestra. Para eso sirven las aserciones.

> **Se ignoran todos los errores de la página.** [compra.cy.js](blazedemo/cypress/e2e/compra.cy.js#L4-L7), líneas 4 a 7.
>
> **Por qué está mal:** BlazeDemo lanza dos errores propios en cada página, `a is not a function` y `jQuery is not defined`, y sin esta instrucción la prueba se detiene. Pero devolver `false` siempre también oculta cualquier otro error.
>
> **Cómo mejorarlo:** ignorar solo los mensajes conocidos:
>
> ```javascript
> const conocidos = ['a is not a function', 'jQuery is not defined']
> cy.on('uncaught:exception', (err) => !conocidos.some((texto) => err.message.includes(texto)))
> ```

### Mejoras opcionales

- Cambiar los selectores como `div:nth-child(12) > div > input` por el texto o el tipo: `cy.get('input[type="submit"]')`.
- Quitar los dos `cy.wait(3000)`.
- Usar el número de prueba de American Express, `378282246310005`, que tiene un formato válido y no pertenece a nadie.

### Configuración modificada

El nombre, la dirección, la ciudad y el estado se cambiaron por datos de ejemplo.

## Conceptos para repasar

- [Pruebas que duran](../../Guia%20de%20estudio%20-%20Teoria.md#6-pruebas-que-duran)
- [Aserciones comunes](../../Guia%20de%20estudio%20-%20Teoria.md#aserciones-comunes)

[Volver a los trabajos](../README.md)
