Feature: Account Creation

  @Account
  Scenario: Successful account
    Given URL is launched
    Then the user should see the Create Account button
    When the user clicks on the Create Account button
    Then the New Customers screen should be displayed
    When the user enters all required account details
    And clicks on the Create Account button
    Then the account should be created successfully