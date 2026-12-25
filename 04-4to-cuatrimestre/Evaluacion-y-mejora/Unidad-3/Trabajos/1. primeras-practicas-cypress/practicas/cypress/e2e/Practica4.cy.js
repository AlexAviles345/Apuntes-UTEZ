it('Hace clic en diferentes tipos de botones', () => {
  cy.visit('https://example.cypress.io/commands/actions')
  cy.get('.action-btn').click()
  cy.get('#action-canvas').click('topLeft')
  cy.get('#action-canvas').click('bottomRight')
})