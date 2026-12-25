# Primeras prácticas con Cypress

Cuatro pruebas cortas sobre la página de ejemplo de Cypress: revisar el título, navegar, escribir y hacer clic.

## Objetivo

Objetivo inferido del código.

| Requisito | Dónde se resuelve | Estado |
|---|---|---|
| Comprobar el título de una página | [Practica1.cy.js](practicas/cypress/e2e/Practica1.cy.js) | Cumple |
| Navegar por el menú y revisar la dirección | [Practica2.cy.js](practicas/cypress/e2e/Practica2.cy.js) | Cumple |
| Escribir en un campo | [Practica3.cy.js](practicas/cypress/e2e/Practica3.cy.js) | Cumple |
| Hacer clic en botones y en un lienzo | [Practica4.cy.js](practicas/cypress/e2e/Practica4.cy.js) | Cumple |

## Cómo funciona

| Práctica | Qué hace | Qué comprueba |
|---|---|---|
| 1 | Abre la página principal | El título contiene "Kitchen Sink" |
| 2 | Clic en "Commands" y en "Actions" | La dirección contiene `/commands/actions` |
| 3 | Escribe un correo | El campo tiene ese valor |
| 4 | Clic en un botón y en dos esquinas de un lienzo | Que los elementos se pueden usar |

```javascript
cy.contains('Commands').click()
cy.contains('Actions').click()
cy.url().should('include', '/commands/actions')
```

`cy.contains` busca por el texto visible. Así la prueba se parece a lo que haría una persona.

## Ejecución

Necesitas [Node.js](https://nodejs.org/) 18 o posterior e internet. Dentro de `practicas`:

```bash
npm install
npx cypress run
```

Para ver cada paso en una ventana: `npx cypress open`.

```text
✔  Practica1.cy.js    1 prueba
✔  Practica2.cy.js    1 prueba
✔  Practica3.cy.js    1 prueba
✔  Practica4.cy.js    1 prueba
✔  All specs passed!
```

## Revisión del trabajo

**Resultado:** Cumple
**Comprobado con:** Cypress 13.16 y Node.js 24. Pasan las cuatro pruebas.

### Lo que está bien

- Cada archivo practica una sola idea.
- Las tres primeras terminan con una aserción.
- `beforeEach` abre la página antes de cada prueba.

### Mejoras opcionales

- La [práctica 4](practicas/cypress/e2e/Practica4.cy.js#L3-L5) no tiene aserciones. Se puede comprobar el mensaje que aparece al hacer clic:

  ```javascript
  cy.get('.action-btn').click()
  cy.contains('This popover shows up on click').should('be.visible')
  ```

- Guardar la dirección en `baseUrl`, dentro de `cypress.config.js`, para no repetirla.
- Cambiar el comando `test` de [package.json](practicas/package.json) por `cypress run`, y así usar `npm test`.

## Conceptos para repasar

- [Cypress](../../Guia%20de%20estudio%20-%20Teoria.md#3-cypress)
- [Comandos de Cypress](../../Guia%20de%20estudio%20-%20Teoria.md#4-comandos-de-cypress)

[Volver a los trabajos](../README.md)
