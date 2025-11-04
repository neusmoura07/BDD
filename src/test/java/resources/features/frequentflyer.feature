Feature: Frequent Flyer Points

  Scenario: Member earns points
    Given Alice is a Frequent Flyer member
    When Alice earns 100 points
    Then Alice should have a total of 100 points

  Scenario: Registering online for a new Frequent Flyer account
    Given Jane is not a Frequent Flyer member
    When Jane registers for a new account
    Then Jane should be sent a confirmation email...
