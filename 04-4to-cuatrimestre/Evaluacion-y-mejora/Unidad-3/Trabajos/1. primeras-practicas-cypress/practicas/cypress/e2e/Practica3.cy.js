describe('Escribe en un campo de texto', () => {
  it('Escribe en un campo de texto', () => {
    cy.visit('https://example.cypress.io/commands/actions')
    cy.get('.action-email')
      .type('fake@email.com')
      .should('have.value', 'fake@email.com')
  })
})