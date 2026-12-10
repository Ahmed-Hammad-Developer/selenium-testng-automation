# Feature-level tag: Applies to ALL scenarios inside this feature file so you can filter/run the whole suite via @tag
@tag
# 'Feature' defines the high-level business requirement / test suite title (followed immediately by its description)
Feature: Purchase the order from Ecommerce Website
  I want to use this template for my feature file

  # 'Background' runs automatically BEFORE every Scenario/Scenario Outline in this file (acts like TestNG @BeforeMethod)
  Background:
    # Common precondition shared across all scenarios in this feature
    Given I landed on Ecommerce Page

  # Scenario-level tag: Targets only this specific Scenario Outline when filtering in TestNGRunner
  @Regression
  # 'Scenario Outline' enables Data-Driven Testing by running this scenario once for every row in 'Examples'
  Scenario Outline: Positive Test of Submitting the order

    # Precondition using placeholders (<name>, <password>) that pull values dynamically from the Examples table
    Given Logged in with username <name> and password <password>
    # User action passing the dynamic <productName> placeholder to add an item to the cart
    When I add product <productName> to Cart
    # 'And' continues the 'When' action, reusing <productName> to verify cart item and submit checkout
    And Checkout <productName> and submit the order
    # Expected outcome: Static text in double quotes ("THANKYOU FOR THE ORDER.") passed as a string argument
    Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage

    # Data table providing test datasets; Cucumber runs the Scenario Outline once per data row
    Examples:
      # Header row defining column names that MUST exactly match the <placeholders> above

      | name                    | password    | productName |
      # Data Row 1: Supplies values for <name>, <password>, and <productName> during execution

      | aly.developer99@gmail.com   | CT@Ham2027 | ZARA COAT 3 |
