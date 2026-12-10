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
// - plugin: Generates an HTML execution report inside the 'target' folder
@CucumberOptions(features="src/test/java/cucumber", glue="nabdologyAcademy.stepDefinitions",
monochrome=true, plugin= {"html:target/cucumber.html"})

// Extending AbstractTestNGCucumberTests provides the @Test methods needed to run this class as a TestNG Test
public class TestNGTestRunner extends AbstractTestNGCucumberTests {

}
