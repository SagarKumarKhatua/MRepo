Feature: User Registration

  Scenario: Successful registration with DataTable
    Given user is on the registration page
    When user enters registration details
      | firstname | lastname | email               | password | address | city | postcode | mobile      |
      | Demo      | User     | demo.user@test.com  | Test@123 | India   | City | 12345    | 9876543210 |
    And clicks on register button
    Then registration should be successful
