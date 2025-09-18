Feature: Create account page validations
 @Alert
 Scenario: Validate error messages when invalid email and mismatched password are entered
  When URL is launched and user is on create account page
  When user enters invalid details for account creation
  Then user should see error messages for invalid email and mismatched password

