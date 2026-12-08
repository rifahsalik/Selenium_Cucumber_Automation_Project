Feature: SauceDemo Login Functionality

  Scenario: Successful login with valid credentials
    Given user is on the SauceDemo login page
    When user enters username "standard_user" and password "secret_sauce"
    And user clicks on the login button
    Then user should be redirected to the "Products" page

  Scenario: Unsuccessful login with locked out user
    Given user is on the SauceDemo login page
    When user enters username "locked_out_user" and password "secret_sauce"
    And user clicks on the login button
    Then an error message containing "Sorry, this user has been locked out" should be displayed