
Feature: Login to application
  Scenario: [TS-1] To validate the login functionality for valid credentials
    Given  The user is on the login page
    When   The user enters valid username and password
    And    The user clicks on the login button
    Then   The application dashboard is visible

  Scenario: [TS-2] To validate the login functionality for invalid credentials
    Given  The user is on the login page
    When   The user enters invalid username and password
    And    The user clicks on the login button
    Then   The user gets error message

  Scenario: [TS-3] To validate the login functionality for blank credentials
    Given  The user is on the login page
    When   The user enters blank username and password
    And    The user clicks on the login button
    Then   The user gets two error message