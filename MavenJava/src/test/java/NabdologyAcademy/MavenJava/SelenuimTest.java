package NabdologyAcademy.MavenJava;

import org.testng.annotations.Test;

/*
 * ============================================================================
 * MAVEN & TESTNG EXECUTION GUIDE FOR THIS TEST CLASS
 * ============================================================================
 *
 * 1. PROJECT STRUCTURE & TEST DISCOVERY (src/test/java):
 *    - Maven expects test code under "src/test/java" and main application code
 *      under "src/main/java".
 *    - Classes named *Test (such as SelenuimTest, AppuimTest, RESTAPITest)
 *      are automatically picked up by maven-surefire-plugin during the test
 *      lifecycle phase.
 *
 * 2. MAVEN LIFECYCLE COMMANDS:
 *    - mvn clean   : Deletes the "target" directory (compiled classes, test
 *                    reports, and build artifacts) to start from a clean slate.
 *    - mvn compile : Compiles main source files from "src/main/java" into
 *                    "target/classes" (and resolves/downloads dependencies).
 *    - mvn test    : Compiles main and test sources ("src/test/java" ->
 *                    "target/test-classes") and runs tests via Surefire,
 *                    writing results to "target/surefire-reports".
 *
 * 3. MAVEN-SUREFIRE-PLUGIN (v3.7.0) & TESTNG:
 *    - Starting with maven-surefire-plugin 3.6.0+ (including 3.7.0), TestNG
 *      tests execute on the JUnit Platform and "suiteXmlFiles" (testng.xml)
 *      is no longer supported.
 *    - Instead of relying on testng.xml, control test execution using:
 *        * All matching tests in test folder : mvn test
 *        * Single class                        : mvn test -Dtest=SelenuimTest
 *        * Single @Test method                 : mvn test -Dtest=SelenuimTest#elementsUi
 *        * Multiple classes                    : mvn test -Dtest=SelenuimTest,RESTAPITest
 *        * TestNG groups                       : mvn test -Dgroups=smoke
 *
 * 4. TESTNG @Test METHODS IN THIS CLASS:
 *    - Each method annotated with @Test is treated as an independent TestNG
 *      test case when running "mvn test" (or when filtered via -Dtest).
 * ============================================================================
 */
public class SelenuimTest {

	// TestNG XML suite file is not used with maven-surefire-plugin 3.7.0;
	// tests under src/test/java are executed directly via Maven commands.
	// How to execute test cases from the test folder:
	//   mvn clean   -> clears old build outputs in /target
	//   mvn compile -> compiles main sources and validates dependencies
	//   mvn test    -> compiles test sources and runs @Test methods via Surefire

	@Test
	public void BrowserAUtomation() {
		System.out.println("BrowserAUtomation");
	}

	@Test
	public void elementsUi() {
		System.out.println("elementsUi");
	}
}