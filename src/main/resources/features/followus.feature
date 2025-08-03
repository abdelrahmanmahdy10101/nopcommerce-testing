Feature: Follow Us Social Media Links

  Scenario: Verify Facebook link
    When The user clicks on the Facebook icon
    Then A new tab should open with URL "https://www.facebook.com/nopCommerce"

  Scenario: Verify Twitter link
    When The user clicks on the Twitter icon
    Then user should see "https://twitter.com/nopCommerce"

  Scenario: Verify RSS link
    When The user clicks on the RSS icon
    Then the user should see "https://demo.nopcommerce.com/new-online-store-is-open"

  Scenario: Verify YouTube link
    When The user clicks on the YouTube icon
    Then he will be redirected to "https://www.youtube.com/user/nopCommerce"
