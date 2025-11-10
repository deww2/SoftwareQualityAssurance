Feature: Change Name Negative Test

  Scenario: Invalid name change with numeric characters
    Given User is on Etsy account settings page
    When User clicks on Edit public profile
    And User clicks on Change or remove name link
    And User enters an invalid name with numbers
    And User clicks the Save button to submit invalid name
    Then An error message should appear for the invalid name
