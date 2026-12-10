# Feature-level tag: Groups all error validation scenarios under @tag (or rename to @ErrorValidation)
@tag
# 'Feature' defines the test suite for negative/invalid login validation
Feature: Error validation
  I want to use this template for my feature file

  # Scenario-level tag: Allows running just this negative test via Cucumber tags
  @ErrorValidation
  # 'Scenario Outline' runs this negative test for each invalid credential row in Examples
  Scenario Outline: Title of your scenario outline
    # Reuses the existing @Given("I landed on Ecommerce Page") step definition—no duplicate Java code needed!
    Given I landed on Ecommerce Page
    # Reuses @Given("^Logged in with username (.+) and password (.+)$")—Cucumber matches steps by text, ignoring Given/When differences
    When Logged in with username <name> and password <password>
    # Verifies the exact error toast message ("Incorrect email or password.") appears on the login screen
    Then "Incorrect email or password." message is displayed

    # Provides invalid login data (wrong password 'Iamking@0') to trigger the error message
    Examples:

      | name                        | password   |
      | aly.developer99@gmail.com   | Iamking@0 |
