@ui @contactCreation
Feature: UI Contact Management

  @UI004
  Scenario: Successfully create a contact
    Given a test user has been registered through the API
    And I navigate to the Contact List login page
    When I log in through the UI with a "valid" password
    And I open the Add Contacts page
    And I enter valid contact details
    When I submit the new contact
    Then the new contact should appear on the Contacts List