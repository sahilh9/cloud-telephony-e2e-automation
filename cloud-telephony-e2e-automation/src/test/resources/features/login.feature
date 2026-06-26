Feature: Telephony admin authentication
  As a telephony platform admin
  I want to authenticate securely
  So that I can access messaging and campaign modules

  Scenario: Successful login to admin portal
    Given the telephony admin portal is open
    When the user logs in with username "standard_user" and password "secret_sauce"
    Then the messaging dashboard should be visible

  Scenario: Reject invalid credentials
    Given the telephony admin portal is open
    When the user logs in with username "standard_user" and password "wrong_password"
    Then an authentication error should be displayed

  Scenario Outline: Data-driven campaign operator login
    Given the telephony admin portal is open
    When campaign credentials are loaded from Excel
      | username       | password     |
      | standard_user  | secret_sauce |
    Then the messaging dashboard should be visible

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
