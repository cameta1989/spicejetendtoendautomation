
#Sample Feature Definition Template
@tag
Feature: Login into facebook acccount
  I want to use this template for my feature file

  @tag1
  Scenario: To verify that user is able to login with correct username and password
    Given  User have landed on facebook login page.
    When   User inputs username in email field.
    And    User clicks in login button.
    Then   User lands on profile page.


  @tag2
  Scenario Outline: Title of your scenario outline
    Given I want to write a step with <name>
    When I check for the <value> in step
    Then I verify the <status> in step

    Examples: 
      | name  | value | status  |
      | name1 |     5 | success |
      | name2 |     7 | Fail    |
