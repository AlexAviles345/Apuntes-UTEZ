describe('Test de inicio de sesion', () => {
  it('Iniciar sesion como personal docente', () => {
    cy.visit('http://localhost:8080/Gestion_Citas_war/')
    cy.get('#username').type('personal01@example.com')
    cy.get('#password').type('Ejemplo123')
    cy.get('body > div > main > form > button').click()
    cy.wait(5000)
    cy.screenshot('CapturaInicioSesion')

    cy.get('body > header > nav > div > h1').first().should('have.text', 'Perfil')
  })
})