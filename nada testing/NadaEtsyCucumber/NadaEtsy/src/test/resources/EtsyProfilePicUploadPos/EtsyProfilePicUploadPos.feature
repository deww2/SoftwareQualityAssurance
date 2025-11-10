Feature: Etsy Profile Picture Upload

  Scenario: Successfully upload a valid profile picture
    Given User is logged into Etsy and on the profile page
    When User uploads a valid profile picture
    And User clicks the Save Changes button
    Then Profile picture should be updated successfully
