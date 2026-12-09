@login
Feature: Login Validation


Scenario: Login with empty username
  Given user is able to access HRM portal
  When user attempts to log in with an empty username field
  And user clicks login button
  Then the system should display username error message stating "Required"

  Scenario: Login in with empty password
    Given user is able to access HRM portal
    When user attempts to log in with valid username and empty password
    And user clicks login button
    Then the system should display password error message stating "Required"

  Scenario: Login with invalid credential
    Given user is able to access HRM portal
    When user attempts to log in with invalid username or password
    And user clicks login button
    Then user should see error message stating "Invalid credentials"

