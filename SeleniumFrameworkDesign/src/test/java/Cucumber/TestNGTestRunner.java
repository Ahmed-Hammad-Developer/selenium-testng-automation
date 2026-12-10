// Declares the package where this runner class lives (src/test/java/cucumber)
package Cucumber;

// Imports the base class that allows TestNG to execute Cucumber feature files
import io.cucumber.testng.AbstractTestNGCucumberTests;
// Imports the annotation used to configure feature paths, glue packages, tags, and reports
import io.cucumber.testng.CucumberOptions;

// Configures how Cucumber finds and runs your tests:
// - features: Folder path containing your .feature files ("src/test/java/cucumber")
// - glue: Java package name containing your Step Definitions ("nabdologyAcademy.stepDefinitions")
// - monochrome = true: Formats console output into clean, readable plain text (removes messy color codes)
// - tags = "@Regression": Filters execution to ONLY run features/scenarios tagged with @Regression
// - plugin: Generates an HTML execution report inside the 'target' folder
@CucumberOptions(features="src/test/java/cucumber", glue="nabdologyAcademy.stepDefinitions",
monochrome=true, tags= "@Regression", plugin= {"html:target/cucumber.html"})

// Extending AbstractTestNGCucumberTests provides the @Test methods needed to run this class as a TestNG Test
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}

/*
 * ============================================================================
 * CUCUMBER TEST RUNNERS: TESTNG vs. JUNIT (Decision Guide)
 * ============================================================================
 *
 * Cucumber depends on -> TestNG or JUnit to run (Cucumber cannot execute tests
 * on its own; it needs a unit-testing framework runner to trigger scenarios).
 *
 * Q) How do you decide which runner you want to use (TestNG vs. JUnit)?
 *    - That depends upon what kind of assertions and existing framework setup
 *      you have in your code:
 *
 *      1. CHOOSE TESTNG RUNNER (extends AbstractTestNGCucumberTests):
 *         - When your framework/step definitions already use TestNG assertions
 *           (e.g., org.testng.Assert -> Assert.assertEquals / Assert.assertTrue).
 *         - When you want to integrate Cucumber into an existing TestNG
 *           framework (reusing testng.xml suites, TestNG listeners, or
 *           parallel execution configurations).
 *         - Maven dependency required: 'cucumber-testng'.
 *
 *      2. CHOOSE JUNIT RUNNER (@RunWith(Cucumber.class) or JUnit 5 @Suite):
 *         - When your step definitions use JUnit assertions
 *           (e.g., org.junit.Assert or org.junit.jupiter.api.Assertions).
 *         - When building a lightweight standalone Cucumber project without
 *           any existing TestNG dependencies or testng.xml files.
 *         - Maven dependency required: 'cucumber-junit' (JUnit 4) or
 *           'cucumber-junit-platform-engine' (JUnit 5).
 *
 * RULE OF THUMB:
 *   Match your Cucumber runner to your assertion library so you don't mix
 *   TestNG and JUnit dependencies unnecessarily in pom.xml!
 * ============================================================================
 */
