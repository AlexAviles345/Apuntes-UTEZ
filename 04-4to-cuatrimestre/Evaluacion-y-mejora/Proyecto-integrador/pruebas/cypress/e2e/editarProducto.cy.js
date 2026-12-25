describe('Test de edicion de producto', () => {
    it('Editar un producto siendo administrador', () => {
  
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
      
      // Modificar un articulo
      cy.get('#tbody > tr:nth-child(1) > td.text-center > button.btn.btn-outline-primary').click()
      cy.get('#u_fullName').clear().type('Samsung Galaxy A33')
      cy.wait(1000)
      cy.get('#u_eMail').clear().type('Un potente Samsung con mucha memoria RAM y Almacenamiento')
      cy.wait(1000)
      cy.get('#u_departments')
        .select('Electronicos')

      cy.get('#updateForm > div.col-12.text-end > button.btn.btn-outline-primary.ms-2').click()


      // Verificar que se haya añadido el producto
      cy.contains('Samsung Galaxy A33')

        // Captura de pantalla
      cy.screenshot('editarProducto')
      
    })
  })