# Feature: Verify Home Page Load with Core Navigation Elements
#
# This feature verifies that the nopCommerce demo site loads successfully, returns an HTTP 200 status code,
# and displays core UI elements (logo/header, navigation menu, footer) without JavaScript errors.

Feature: Verify Home Page Load with Core Navigation Elements

  Scenario: TC-HP-01 Verify home page loads successfully and core UI elements are visible
    Given User navigates to demo.nopcommerce.com home page
    When Page loads successfully within 5 seconds
    Then Header is visible
    And Navigation menu items are visible and clickable
    And Footer is visible