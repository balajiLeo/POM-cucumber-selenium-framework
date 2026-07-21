Feature: Login Page UI Elements Presence
  As a user
  I want to verify that the login page UI elements are present
  So that I can be sure the login form is ready for input

  Scenario: TC-LOGIN-P01: Verify Login Page UI Elements Presence
    Given User is on the SauceDemo login page
    Then Username input field should be visible and enabled
    And Password input field should be visible and enabled
    And Login button should be visible and enabled
