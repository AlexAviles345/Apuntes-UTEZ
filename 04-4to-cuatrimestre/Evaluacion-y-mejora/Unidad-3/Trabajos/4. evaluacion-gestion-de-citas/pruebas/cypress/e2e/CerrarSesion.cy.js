describe('Test de cerrar de sesion', () => {
  it('Cerrar una sesion abierta', () => {
    cy.visit('http://localhost:8080/Gestion_Citas_war/')
    cy.get('#username').type('personal01@example.com')
    cy.get('#password').type('Ejemplo123')
    cy.get('body > div > main > form > button').click()

    cy.get('#abrir > img').click()
    cy.wait(5000)
    cy.screenshot('CapturaCerrarSesion')
    cy.contains('Cerrar sesión').click()
    cy.get('body > div > h2').first().should('have.text', 'Inicio de sesión')
  })
})