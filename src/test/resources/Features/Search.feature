Feature: Search feature validation

  @Search
Scenario: Search functionality
    Given URL is launched
    When user enters text to search and click on search button
    Then user should get the results

  Scenario: Invalid Search functionality
    Given URL is launched
    When user enters invalid text to search and click on search button
    Then user should see no results message