Feature: User Login

  Scenario: Valid Login
    Given the user navigates to the login page
    When the user enters a valid email "abdelrahmanmahdy655@gmail.com" and password "Admin@12345"
    And the user clicks the login button
    Then the current URL should be "https://demo.nopcommerce.com/"
    And the "MY ACCOUNT" tab should be displayed

  Scenario: Invalid Login
    Given the user goes to the Login page
    When the user enters invalid email "wrong@example.com" and password "P@ssw0rd"
    And the user click the Login buttom
    Then the user should see an error message containing "Login was unsuccessful."
    And the error message color should be "#e4434b"

