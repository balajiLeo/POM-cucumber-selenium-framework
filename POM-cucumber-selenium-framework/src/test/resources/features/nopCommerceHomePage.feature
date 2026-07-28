# Feature: Verify Home Page Load and Header Elements Presence
#
# This feature validates that the nopCommerce demo home page loads successfully with a 200 OK status code, displays a search box in the header, shows Register and Log in links, and lists the Computers menu item.

Feature: Verify Home Page Load and Header Elements Presence

  Scenario: Validate home page loads successfully with required elements
    Given User navigates to NopCommerce home page
    When Page loads and status code is 200 OK
    Then Search box should be visible
    And Register link should be present
    And Log in link should be present
    And Computers menu item should be present