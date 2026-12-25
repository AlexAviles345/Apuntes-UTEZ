describe('Eliminacion de un usuario (Personal docente)', () => {

  it('Eliminar un personal docente siendo administrador', () => {
    cy.visit('http://localhost:8080/Gestion_Citas_war/')
    cy.get('#username').type('admin@example.com')
    cy.get('#password').type('Ejemplo123')
    cy.get('body > div > main > form > button').click()

    cy.get('#abrir > img').click()
    cy.contains('Gestión del personal').click()

    cy.contains('Eliminar').first().click()
    cy.wait(1000)
    cy.screenshot('CapturaEliminarUsuario1')
    cy.wait(2000)
    cy.on('window:confirm', () => true);
    cy.wait(1000)
    cy.screenshot('CapturaEliminarUsuario2')
    cy.wait(2000)
    
  })

})