describe('Modificacion de un usuario (Personal docente)', () => {

  it('Modificar la informacion un personal docente siendo administrador', () => {
    cy.visit('http://localhost:8080/Gestion_Citas_war/')
    cy.get('#username').type('admin@example.com')
    cy.get('#password').type('Ejemplo123')
    cy.get('body > div > main > form > button').click()

    cy.get('#abrir > img').click()
    cy.contains('Gestión del personal').click()

    cy.contains('Modificar Datos').first().click()
    cy.wait(1000)
    cy.screenshot('CapturaModificarrUsuario1')
    cy.wait(2000)

    cy.get('#nombre').type(' Fabian')
    cy.get('#contraseña').type('Ejemplo123')
    cy.get('body > main > form > div:nth-child(8) > div:nth-child(2) > button').click()
    cy.contains('Antonio').first().should('have.text', 'Nombre: Antonio Fabian Mendoza Ruiz')
    cy.wait(1000)
    cy.screenshot('CapturaModificarUsuario2')
    cy.wait(2000)
    
  })

})