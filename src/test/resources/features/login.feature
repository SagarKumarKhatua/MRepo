Feature: User Login

  Scenario Outline: Login with valid credentials
    Given user is on login page
    When user enters "<username>" and "<password>"
    Then user should see the dashboard

    Examples:
      | username              | password |
      | testuser@example.com  | Test@123 |

    #Testing