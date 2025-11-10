Feature: Profile Picture Upload Negative Test

  Scenario: Uploading invalid file format as profile picture
    Given User is on Etsy profile edit page for negative test
    When User attempts to upload a non-image file
    And User tries to click Save Changes despite invalid file
    Then An error message should appear or upload should fail
