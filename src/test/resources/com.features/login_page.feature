Feature: Login and Home Page Features

  Scenario: Login page title verification
    Given User is on login page
    When user gets the title of the page
    Then page title should be "Demo Web Shop. Login"

  Scenario: Home Page title verification
    Given User is on login page
    When user enters username "test321@g.co"
    When user enters password "1234567"
    And user clicks on login button
    Then user gets the title of the page
    And page title should be "Demo Web Shop"

  Scenario: Forgot Password link
    Given User is on login page
    Then forgot your password link should be displayed