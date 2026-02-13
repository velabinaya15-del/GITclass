Feature: Verify Login functionality


Scenario: Valid user login
    Given User is on the login page
    When User enters valid username and password
    And User clicks on login button
    Then User should be logged in successfully