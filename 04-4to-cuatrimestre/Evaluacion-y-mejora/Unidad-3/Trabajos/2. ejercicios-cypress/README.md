# Ejercicios con Cypress

Cinco pruebas que practican listas, casillas, aserciones, recarga de página y peticiones de red.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Elegir una opción de una lista | [SeleccionOpciones.cy.js](ejercicios/cypress/e2e/SeleccionOpciones.cy.js) | Cumple |
| Marcar y desmarcar una casilla | [VerificacionCheckbox.cy.js](ejercicios/cypress/e2e/VerificacionCheckbox.cy.js) | Cumple parcialmente: no desmarca |
| Usar varias aserciones | [Aserciones.cy.js](ejercicios/cypress/e2e/Aserciones.cy.js) | Cumple |
| Recargar y comprobar el estado inicial | [EsperaRecarga.cy.js](ejercicios/cypress/e2e/EsperaRecarga.cy.js) | No cumple: la prueba falla |
| Interceptar y modificar una petición | [IntercepcionRed.cy.js](ejercicios/cypress/e2e/IntercepcionRed.cy.js) | Cumple parcialmente: solo la observa |

## Cómo funciona

| Prueba | Comandos principales | Comprueba |
|---|---|---|
| Selección | `select` | El valor es `fr-apples` |
| Casilla | `check` | La casilla está marcada |
| Aserciones | `find`, `first` | La última fila tiene la clase `success` y un texto |
| Recarga | `as`, `reload` | El texto del botón cambia y regresa |
| Red | `intercept`, `wait` | La respuesta tiene código 200 o 304 |

En la prueba de recarga se guarda el botón con un nombre para no repetir la búsqueda:

```javascript
cy.get('.as-table').find('tbody>tr')
  .first().find('td').first()
  .find('button').as('firstBtn')
cy.get('@firstBtn').click()
```

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior e internet. Dentro de `ejercicios`:

```bash
npm install
npx cypress run
```

## Revisión del trabajo

**Resultado:** Cumple parcialmente
**Comprobado con:** Cypress 13.16 y Node.js 24. Pasan cuatro pruebas y falla una.

![Prueba de recarga con el error: se esperaba "Click to toggle" y el botón dice "Change"](imagenes/espera-recarga.webp)

### Lo que está bien

- Usa `as` para guardar una búsqueda larga.
- Espera la petición con `cy.wait('@getComment')` en lugar de una pausa fija.
- Acepta 200 y 304, porque el navegador puede tener la respuesta guardada.

### Errores y cómo corregirlos

> **La prueba de recarga espera un texto que no existe.** [EsperaRecarga.cy.js](ejercicios/cypress/e2e/EsperaRecarga.cy.js#L12), línea 12.
>
> **Por qué está mal:** espera "Click to toggle", pero el botón dice "Change" antes del clic y después de recargar. El error está en la prueba, no en la página.
>
> **Cómo mejorarlo:** con este cambio pasa:
>
> ```javascript
> cy.get('@firstBtn').should('have.text', 'Change')
> ```

> **Dice que desmarca la casilla, pero no lo hace.** [VerificacionCheckbox.cy.js](ejercicios/cypress/e2e/VerificacionCheckbox.cy.js#L2-L5), líneas 2 a 5.
>
> **Por qué está mal:** el nombre promete dos acciones y solo se comprueba una.
>
> **Cómo mejorarlo:** agregar la segunda:
>
> ```javascript
> cy.get('.action-checkboxes [type="checkbox"]').first().uncheck().should('not.be.checked')
> ```

> **Dice que modifica la petición, pero solo la observa.** [IntercepcionRed.cy.js](ejercicios/cypress/e2e/IntercepcionRed.cy.js#L4), línea 4.
>
> **Por qué está mal:** `cy.intercept` sin una respuesta deja pasar la petición real. La prueba depende de un servidor externo.
>
> **Cómo mejorarlo:** responder con datos propios:
>
> ```javascript
> cy.intercept('GET', '**/comments/*', { body: { body: 'Comentario de prueba' } }).as('getComment')
> cy.get('.network-btn').click()
> cy.wait('@getComment')
> cy.get('.network-comment').should('contain', 'Comentario de prueba')
> ```

### Mejoras opcionales

- Juntar las pruebas de una misma página en un solo `describe` con `beforeEach`.
- Guardar la dirección en `baseUrl`.

## Conceptos para repasar

- [Aserciones comunes](../../Guia%20de%20estudio%20-%20Teoria.md#aserciones-comunes)
- [Interceptar la red](../../Guia%20de%20estudio%20-%20Teoria.md#5-interceptar-la-red)

[Volver a los trabajos](../README.md)
