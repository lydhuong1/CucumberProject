@add
Feature: Add Employee

  Scenario: Add employee to HRMS system
    Given user is able to access PIM dashboard
    When user clicks on Add button
    And user enter all required fields
    And user clicks on Save button
    Then employee "AJanice" "Smith" is saved on record

  Scenario: Add employee with missing required info
    Given user is able to access PIM dashboard
    When user clicks on Add button
    And user does not enter all required fields
    And user clicks on Save button
    Then user gets error message