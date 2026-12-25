describe('Registro de un usuario (Personal docente)', () => {

  it('Registrar un personal docente siendo administrador', () => {
    cy.visit('http://localhost:8080/Gestion_Citas_war/')
    cy.get('#username').type('admin@example.com')
    cy.get('#password').type('Ejemplo123')
    cy.get('body > div > main > form > button').click()

    cy.get('#abrir > img').click()
    cy.contains('Gestión del personal').click()
    
    cy.get('body > main > div > div > form.agregar > input').click()
    
    cy.get('#nombre').type('Alexandro Jesus')
    cy.get('#apellidoPaterno').type('Ceron')
    cy.get('#apellidoMaterno').type('Aviles')
    cy.get('#ventanilla').select('3')
    cy.get('#horaDescansoSelect').select('9:00 am')
    cy.get('#correoElectronico').type('personal06@example.com')
    cy.get('#contraseña').type('Ejemplo123')
    
    cy.screenshot('CapturaRegistroUsuario1')
    cy.wait(2000)
    cy.get('body > main > form > div:nth-child(7) > div.input.botones > button').click()

    cy.screenshot('CapturaRegistroUsuario2')
    cy.wait(2000)
    cy.contains('Alexandro').should('have.text', 'Nombre: Alexandro Jesus Ceron Aviles')
    
  })

})