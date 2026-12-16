# Selenium TestNG Automation Framework

A Java and Selenium WebDriver test framework for automating the Rahul Shetty Academy ecommerce client. It demonstrates the Page Object Model (POM), TestNG tests and suites, JSON-driven test data, optional Cucumber scenarios, browser setup, failure screenshots, and ExtentReports.

## Requirements

- JDK 17 or later. Maven compiles the project for Java 17 (`maven.compiler.release`).
- Maven 3.8 or later.
- Chrome for the default browser, or Firefox when selected in the configuration.
- Internet access to open the demo application and to let WebDriverManager retrieve browser drivers when needed.

The application under test is `https://rahulshettyacademy.com/client`. The tests use demo accounts and products; update the test data if the remote application changes or the accounts stop working.

## Project layout

```text
src/
  main/java/nabdologyAcademy/
    AbstractComponents/AbstractComponent.java  Shared waits and page navigation
    pageobjects/                               Selenium Page Object classes
    resources/
      GlobalData.properties                    Default browser setting
      ExtentReporterNG.java                    ExtentReports configuration
  test/java/
    nabdologyAcademy/
      TestComponents/                          Driver lifecycle, listeners, retry
      data/PurchaseOrder.json                  Purchase test datasets
      stepDefinitions/                         Cucumber step implementations
      StandAloneTest.java                      Original standalone WebDriver example
      StandAloneTestModification.java          TestNG purchase and order-history tests
      ErrorValidations.java                     Negative/error validation tests
    Cucumber/                                   Cucumber features and TestNG runner
testSuites/                                     TestNG XML suite definitions
```

## Framework flow

1. `BaseTest.launchApp()` runs before each TestNG test method. It creates a browser driver, creates the `LandingPage` object, and opens the client application.
2. The page objects inherit from `AbstractComponent`. Each page object owns its page locators and actions; shared navigation and explicit waits live in the parent component.
3. Tests call page-object methods and assert on returned values rather than locating elements directly.
4. `BaseTest.tearDown()` closes the browser after each test method.

The purchase flow is: login → find product → add to cart → verify cart → checkout → select country → submit order → verify confirmation. `StandAloneTestModification.submitOrder` is data-driven using the records in `PurchaseOrder.json`. It currently visits registration first with a generated email, then navigates back to the login page and performs the purchase using the JSON account credentials.

## Page objects

| Class | Purpose |
|---|---|
| `LandingPage` | Opens the application, logs in, and reads login errors. |
| `RegistrationPage` | Fills and submits the registration form. Occupation and gender are selected from the supplied form values. |
| `ProductCatalogue` | Waits for products, finds a product by its displayed name, adds it to the cart, and waits for the loading overlay to disappear. |
| `CartPage` | Checks that a product is present and navigates to checkout. |
| `CheckoutPage` | Selects a country and submits an order. |
| `ConfirmationPage` | Reads the order confirmation message. |
| `OrderPage` | Checks whether an expected product appears in order history. |

`PageFactory` initializes each page object's `@FindBy` fields. The base component also initializes its inherited navigation elements.

## Build and run

Run these commands from the directory containing `pom.xml`:

```powershell
# Compile production and test sources without running tests
mvn test-compile

# Run the default test lifecycle
mvn test

# Run the TestNG suites selected by each Maven profile
mvn test -PPurchase
mvn test -PErrorValidation
mvn test -PRegression
mvn test -PCucumberTest

# Remove generated build output
mvn clean

# Clean, then compile and run the selected profile
mvn clean test -PPurchase
```

To run one TestNG class or method directly (without selecting a Maven suite profile):

```powershell
# Run all TestNG tests in the class
mvn -Dtest=StandAloneTestModification test

# Run only the submitOrder method
mvn -Dtest=StandAloneTestModification#submitOrder test

# Run only ErrorValidations
mvn -Dtest=ErrorValidations test
```

Select a browser using the `browser` system property. This overrides the default in `src/main/java/nabdologyAcademy/resources/GlobalData.properties`.

```powershell
mvn test -PPurchase -Dbrowser=chrome
mvn test -PPurchase -Dbrowser=chromeheadless
mvn test -PPurchase -Dbrowser=firefox
```

You can combine browser selection with a direct class or method run:

```powershell
mvn -Dtest=StandAloneTestModification#submitOrder -Dbrowser=chromeheadless test
```

Eclipse users should import the project as an existing Maven project, use a JDK 17 installation (or later), and run TestNG classes/methods with **Run As → TestNG Test**. Maven and Eclipse use separate launch configurations, so confirm Eclipse's project JRE and Java compiler compliance are configured consistently.

## Test data and suites

`src/test/java/nabdologyAcademy/data/PurchaseOrder.json` is a JSON array. Each object supplies the keys `email`, `password`, and `prodName`; `getData()` in `StandAloneTestModification` turns each object into a TestNG data-provider row.

TestNG suite XML files in `testSuites/` select test classes and, where configured, groups or listeners. Maven profiles in `pom.xml` select the suite XML or Cucumber runner:

- `Purchase` → `testSuites/PurchaseTest.xml`
- `ErrorValidation` → `testSuites/ErrorValidationTest.xml`
- `Regression` → `testSuites/testng.xml`
- `CucumberTest` → `Cucumber.TestNGTestRunner`

The Cucumber runner is configured to run scenarios tagged `@Regression`. The purchase feature has a matching scenario; the error feature currently uses `@ErrorValidation`, so it is not selected by that runner's current tag filter.

## Reports and screenshots

The TestNG `Listeners` class records test results through ExtentReports and captures a screenshot on failure. `ExtentReporterNG` writes the HTML report to `reports/index.html`; failure screenshots are written under `reports/`. TestNG and Cucumber also produce their standard output under `target/` and `test-output/`.

## Notes

- The application and its selectors are external to this repository; a change to the site can require locator or test-data updates.
- `GlobalData.properties` defaults to Chrome. Browser driver setup is implemented for Chrome and Firefox; the Edge branch is currently a placeholder.
- Tests that exercise the live demo site require the site to be reachable and test accounts to remain valid.
- Generated directories such as `target/`, `reports/`, and `test-output/` contain run artifacts, not source code.
