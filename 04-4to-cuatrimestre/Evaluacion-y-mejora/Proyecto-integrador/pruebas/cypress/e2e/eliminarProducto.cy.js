describe('Test de eliminacion de producto', () => {
    it('Eliminar un producto siendo administrador', () => {
  
      // Retorna false para evitar que Cypress falle
      cy.on('uncaught:exception', (err, runnable) => {
        return false;
      });
    
      // Iniciar sesion
      cy.visit('http://127.0.0.1:5500/')
      cy.get('#username').type('usuario_prueba')
      cy.wait(2000)
      cy.get('#password').type('cambia_esta_contrasena')
      cy.get('#loginForm > button').click()
      cy.wait(3000)
      
      // Eliminar producto
      cy.get('#tbody > tr:nth-child(1) > td.text-center > button.btn.btn-outline-danger').click()
      cy.get('#deleteModal > div > div > div > div > div.col-12.text-end > button.btn.btn-outline-danger').click()

        // Captura de pantalla
      cy.screenshot('registroProducto')
      
    })
  })