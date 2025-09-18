Feature: ContactUs Validation
@ContactUs
Scenario: Verify navigation to Order status contactus page
    Given URL is launched
    When click on ContactUs Page
    Then the page details should be correct
