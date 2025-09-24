Feature: User Sign-in and Sign-out

  Scenario: Successful sign-in
    Given I am on the login page
    When I enter valid login credentials
    And I click the login button
    Then I should be redirected to my account dashboard

  Scenario: Invalid sign-in attempt
    Given I am on the login page
    When I enter invalid login credentials
    And I click the login button
    Then I should see an authentication failed message

  Scenario: Successful sign-out
    Given I am signed in
    When I click the sign-out button
    Then I should be redirected to the login page