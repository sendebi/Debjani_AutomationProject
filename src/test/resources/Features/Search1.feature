Feature: Search feature validation

  @Search1
  Scenario: Search functionality
    Given User is present on home page
    When user enters text to search box and press enter
    Then Verify all items are displayed related to search criteria