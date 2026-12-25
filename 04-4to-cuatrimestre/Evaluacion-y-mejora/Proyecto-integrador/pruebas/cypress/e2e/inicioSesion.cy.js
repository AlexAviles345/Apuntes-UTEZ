describe('Test de inicio de sesion', () => {
  it('Iniciar sesion como administrador', () => {

    // Retorna false para evitar que Cypress falle
    cy.on('uncaught:exception', (err, runnable) => {
      return false;
    });
    
    cy.visit('http://127.0.0.1:5500/')
    cy.get('#username').type('usuario_prueba')
    cy.wait(2000)
    cy.get('#password').type('cambia_esta_contrasena')
    cy.get('#loginForm > button').click()
    cy.wait(5000)
    cy.screenshot('CapturaInicioSesion')

    cy.get('body > main > section.d-flex.align-items-center > h3').first().should('have.text', 'Gestión de articulos')
  })
})