
Feature: Insurance Application Login

  @smoke
  Scenario: Login with valid credentials
    Given user is on the insurance login page
    When user enters username "standard_user"
    And user enters password "secret_sauce"
    And user clicks the Login button
    Then user should see the Dashboard

  @regression
  Scenario: Login with invalid credentials
    Given user is on the insurance login page
    When user enters username "wronguser"
    And user enters password "wrong123"
    And user clicks the Login button
    Then error message should be displayed

  Scenario Outline: Login with different credentials
    Given user is on the insurance login page
    When user enters username "<username>"
    And user enters password "<password>"
    And user clicks the Login button
    Then login result should be displayed

    Examples:
      | username         | password     |
      | standard_user    | secret_sauce |
      | locked_out_user  | secret_sauce |
      | problem_user     | secret_sauce |

  Scenario: Enter user details using DataTable
    Given user is on the insurance login page
    When user enters the following details
      | Username | standard_user |
      | Password | secret_sauce  |
    And user clicks the Login button
    Then user should see the Dashboard
