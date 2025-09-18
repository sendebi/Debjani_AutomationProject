Feature: Login Page Validation

  @Excel
  Scenario: Customer Account Login
    Given URL is launched
    When User logs in using credentials from excel data
    And read data from excel
    Then data should display from excel
