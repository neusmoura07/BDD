# Tags para organizar os relatórios
@iteration-1
@epic-Authentication
@issue-FH-3
@tag-non-functional:security
Feature: Logging on to the 'My Flying High' website
         Frequent Flyer members can register on the 'My Flying High' website
         using their Frequent Flyer number and a password that they provide

  @ui
  Scenario: Successful authentication
    Given Jane is a registered Frequent Flyer
    When Jane authenticates with a valid email address and password
    Then Jane should be given access to her account