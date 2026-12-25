describe('Abrir comandos del cypess.io', () => {
  beforeEach(() => {
    cy.visit("https://example.cypress.io")
  })
  
  it('Navegar a la seccion de acciones', () => {
    cy.contains('Commands').click()
    cy.contains('Actions').click()
    cy.url().should('include', '/commands/actions')
  })
})
