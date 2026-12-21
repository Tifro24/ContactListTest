@ui
Feature: Login Page

  @UI001 @smoke
  Scenario: Verify login form is displayed
    Given I navigate to the Contact List login page
    Then I should see the email field
    And I should see the password field
    And I should see the submit button

  @UI002 @registration
  Scenario: Successfully log in with valid credentials
    Given a test user has been registered through the API
    And I navigate to the Contact List login page
    When I log in through the UI with a "valid" password
    Then I should see the Contact List page

  @UI003 @registration
  Scenario: Reject login with an incorrect password
    Given a test user has been registered through the API
    And I navigate to the Contact List login page
    When I log in through the UI with a "invalid" password
    Then I should see a login error message
