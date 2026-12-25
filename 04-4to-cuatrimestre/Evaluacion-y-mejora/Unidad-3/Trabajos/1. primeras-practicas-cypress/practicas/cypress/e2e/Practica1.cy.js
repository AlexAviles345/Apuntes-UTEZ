describe('Ejemplo cypress.io spec', () => {
  beforeEach(() => {
    cy.visit("https://example.cypress.io")
  })
  
  it('Verificar el titulo de la pagina', () => {
    cy.title().should('include', 'Kitchen Sink')
  })
})