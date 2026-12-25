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
      cy.get('body > main > section.d-flex.align-items-center > button').click()
      cy.get('#fullName').type('Huawei P50 Pro')
      cy.wait(1000)
      cy.get('#eMail').type('Smartphone con diseño elegante y cámara de alta resolución')
      cy.wait(1000)
      cy.get('#categories')
        .select('Electronicos')
        cy.get('#saveForm > div.col-12.text-end > button.btn.btn-outline-success.ms-2').click()


      // Verificar que se haya añadido el producto
      cy.contains('Huawei P50 Pro')

        // Captura de pantalla
      cy.screenshot('registroProducto')
      
    })
  })