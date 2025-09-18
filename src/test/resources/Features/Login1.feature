Feature: Login functionality
  @Login1
 Scenario Outline: Successful login
    Given URL is launched
    When user is on the login page
    Then user enters "<username>" and "<password>"
    And clicks on Login button
    Then user should be directed to order history page

    Examples:
      | username            | password|
      |riya.test@gmail.com  | 11111  |
      |dp.test@gmail.com   |  dp123  |
      |rip@gmail.com       |  test |


