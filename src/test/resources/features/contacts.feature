@contacts @api
Feature: Contact Interactions

  @TC004 @smoke
  Scenario: Successfully create a new contact
    Given a registered user exists and is logged in
    Then I store the session token
    When I create a new contact
    Then the response status code should be 201
    Then I store the contact id
    And the returned contact details should match the submitted details
    When I retrieve contact details
    Then the response status code should be 200
    Then the returned contact details should match the submitted details

  @TC005 @smoke
  Scenario Outline: Attempt to create a user without required field
    Given a registered user exists and is logged in
    Then I store the session token
    When I create a new contact with missing "<Field>"
    Then the response status code should be 400
    When I retrieve all contact details
    Then the response status code should be 200
    Then the invalid contact has not been created
    Examples:
      | Field     |
      | lastName  |
      | firstName |


  @TC006 @smoke
  Scenario: Successfully delete an existing contact
    Given a registered user exists and is logged in
    Then I store the session token
    And an existing contact belongs to the user
    When I delete the existing contact
    Then the response status code should be 200
    When I retrieve contact details
    Then the response status code should be 404
