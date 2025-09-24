Feature: User Registration

  Scenario: Register with valid details
    Given I navigate to the registration page
    When I enter valid registration details
    And I submit the registration form
    Then I should see a confirmation message

  Scenario: Register with an existing email
    Given I navigate to the registration page
    When I enter registration details with an existing email
    And I submit the registration form
    Then I should see an error message

  Scenario: Register with missing mandatory fields
    Given I navigate to the registration page
    When I enter incomplete registration details
    And I submit the registration form
    Then I should see validation error messages