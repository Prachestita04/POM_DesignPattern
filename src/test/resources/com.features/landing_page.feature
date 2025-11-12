Feature: Landing Page Feature

  Background:
    Given User has already logged into the application
      | username     | password |
      | test321@g.co | 1234567  |

  Scenario: Landing page title
    Given user is on landing page
    When user gets the title of the page
    Then page title should be "Demo Web Shop"

  Scenario: Landing page tabs
    Given user is on landing page
    Then user gets different tabs
      | BOOKS             |
      | COMPUTERS         |
      | ELECTRONICS       |
      | APPAREL & SHOES   |
      | DIGITAL DOWNLOADS |
      | JEWELRY           |
      | GIFT CARDS        |
    And landing tabs count is 7