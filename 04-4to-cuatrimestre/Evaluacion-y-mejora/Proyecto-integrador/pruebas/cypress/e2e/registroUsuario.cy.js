describe('Test de registro de producto', () => {
    it('Registrar un producto siendo administrador', () => {
  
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
      
      // Registro de articulo
      cy.get('#navbarNav > ul > li:nth-child(1) > a').click()
      cy.get('body > main > section.d-flex.align-items-center > button').click()
      cy.get('#fullName').type('Alexandro')
      cy.wait(1000)
      cy.get('#eMail').type('persona@example.com')
      cy.wait(1000)
      cy.get('#user').type('alex123')
      cy.wait(1000)
      cy.get('#storages')
        .select('A_M01')
      cy.get('#rol')
        .select('ROLE_RESPONSABLE')
      cy.get('#saveForm > div.col-12.text-end > button.btn.btn-outline-success.ms-2').click()
    

      // Verificar que se haya añadido el producto
      cy.contains('Alexandro')

        // Captura de pantalla
      cy.screenshot('registroUsuario')
      
    })
  })