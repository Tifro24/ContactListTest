@security @api

Feature: Security

  @security @TC007
  Scenario: Reject contact retrieval without authentication
    Given a registered user exists and is logged in
    When I retrieve all contacts without an authentication token
    Then the returned response status code should be 401

  @security @TC008
  Scenario: Reject contact retrieval with an invalid token
    Given a registered user exists and is logged in
    When I retrieve all contacts with an invalid token
    Then the returned response status code should be 401

  @security @TC009
  Scenario: Prevent access to another user's contact
    Given two independently registered users exist
    And User A has created a contact
    When User B attempts to retrieve User A's contact
    Then access to the contact should be denied
    And User A should still be able to retrieve their contact