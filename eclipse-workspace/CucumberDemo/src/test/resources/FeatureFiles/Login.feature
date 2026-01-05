Feature: Login functionality

  Scenario: Valid login
    Given user launches application
    When user enters username admin and password admin123
    Then user should login successfully