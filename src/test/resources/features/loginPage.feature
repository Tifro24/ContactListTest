@ui
Feature: Login Page

  @UI001 @smoke
  Scenario: Login form is displayed
    Given I navigate to the Contact List login page
    Then I should see the email field
    And I should see the password field
    And I should see the submit button