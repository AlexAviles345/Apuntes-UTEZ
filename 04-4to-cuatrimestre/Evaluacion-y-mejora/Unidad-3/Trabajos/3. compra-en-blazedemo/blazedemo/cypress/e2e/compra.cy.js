describe('Testeo de blazedemo.com con cypress', () => {
  it('Llenar datos en formulario de BlazeDemo', () => {
    
    // Retorna false para evitar que Cypress falle
    cy.on('uncaught:exception', (err, runnable) => {
      return false;
    });

    // Ingresar al sitio
    cy.visit('https://blazedemo.com')

    // Elegir origen y destino
    cy.get('body > div.container > form > select:nth-child(1)')
      .select('Mexico City')
    cy.get('body > div.container > form > select:nth-child(4)')
      .select('New York')
    cy.get('body > div.container > form > div > input').click()

    // Elegir: 234    United Airlines
    cy.get('body > div.container > table > tbody > tr:nth-child(2) > td:nth-child(2) > input').click()

    // Rellenar datos personales
    cy.get('#inputName').type('Persona de Prueba')
    cy.get('#address').type('Calle Ejemplo 123')
    cy.get('#city').type('Ciudad Ejemplo')
    cy.get('#state').type('Estado Ejemplo')
    cy.get('#zipCode').type('54321')
    cy.get('#cardType').select('American Express')
    cy.get('#creditCardNumber').type('123456789123456')
    cy.get('#creditCardMonth').clear().type('10')
    cy.get('#creditCardYear').clear().type('2020')
    cy.get('#nameOnCard').type('Persona de Prueba')
    cy.get('body > div.container > form > div:nth-child(12) > div > label').click()
    cy.screenshot('captura_pantalla_antes')
    cy.wait(3000)
    cy.get('body > div.container > form > div:nth-child(12) > div > input').click()

    // JSON con los datos
    cy.screenshot('captura_pantalla_despues')
    cy.wait(3000)

  })
})