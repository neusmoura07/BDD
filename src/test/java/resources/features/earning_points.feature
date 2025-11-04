Feature: Earning Frequent Flyer points from flights
  In order to encourage travellers to book with Flying High Airlines more frequently
  As the Flying High sales manager
  I want travellers to earn Frequent Flyer points when they fly with us

  Scenario: Earning standard points from an Economy flight
    Given the flying distance between Sydney and Melbourne is 878 km
    And I am a standard Frequent Flyer member
    When I fly from Sydney to Melbourne
    Then I should earn 439 points

  Scenario: Earning extra points in Business class
    Given the flying distance between Sydney and Melbourne is 878 km
    And I am a standard Frequent Flyer member
    When I fly from Sydney to Melbourne in Business class
    Then I should earn 878 points

    Scenario: Transfer points between existing members
      Given the following accounts:
        | owner   | points | status-points |
        | Danielle | 100000 | 800 |
        | Martin   | 50000  | 50  |
      When Martin transfers 40000 points to Danielle
      Then the accounts should be the following:
        | owner   | points | status-points |
        | Danielle | 140000 | 800 |
        | Martin   | 10000  | 50  |

Scenario Outline: Earning extra points on flights by Frequent Flyer status
  Given I am a <status> Frequent Flyer member
  When I fly on a flight that is worth <base> base points
  Then I should earn a status bonus of <bonus>
  And I should have guaranteed minimum earned points per trip of <minimum>
  And I should earn <total> points in all

Examples:
  | status   | base | bonus | minimum | total |
  | Standard | 439  | 0     | 0       | 439   |
  | Silver   | 439  | 220   | 0       | 659   |
  | Gold     | 439  | 329   | 1000    | 1000  |
  | Gold     | 2040 | 1530  | 1000    | 3570  |

Scenario: Viewing account summary
  Given that Bill is registered for online banking
  And that Bill has opened the following accounts:
    | account | type    | balance |
    | 123456  | savings | 1000    |
    | 123457  | current | 100     |
  When Bill views his account summary
  Then Bill should see all of his accounts


Scenario: Register for online banking
  Given that Bill wants to register for online banking
  When he submits his application online
  Then his application should be created in a pending state
  And he should be sent a PDF contract to sign by email




