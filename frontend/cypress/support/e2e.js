// Cypress E2E support.
// E2E depends on backend (:8080) and frontend (:3000). CI should wait for health/port before running.
// retries (runMode: 2) in cypress.config.js reduces flakiness; use cy.intercept + wait for API in specs for stability.
Cypress.Commands.add('login', (username = 'inventory', password = 'inventory') => {
  cy.visit('/login');
  cy.get('#login-username').type(username);
  cy.get('#login-password').type(password);
  cy.get('button[type="submit"]').click();
  cy.url().should('not.include', '/login');
});
