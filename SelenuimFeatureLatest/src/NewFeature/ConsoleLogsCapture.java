package NewFeature;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * ============================================================================
 * Why and When to Use LogType.BROWSER (Console Logs Capture)
 * ============================================================================
 *
 * - Why use it:
 *   Reads browser-level console entries (JavaScript errors, warnings, failed
 *   resource messages) through Selenium's logging API without needing a
 *   versioned CDP import.
 *
 * - When to use it:
 *   1. TestNG / JUnit failure hooks (e.g., onTestFailure): Dump browser console
 *      errors into your test report or Log4j/SLF4J logs when a UI test fails.
 *   2. Checkout & cart flows: Catch silent frontend JS exceptions that do not
 *      immediately break locators.
 *   3. Regression smoke checks: Assert zero SEVERE console errors on critical
 *      pages (note: Chrome/driver log availability can vary by flags/version).
 */
public class ConsoleLogsCapture {

	public static void main(String[] args) {

		// Sets the path to your local ChromeDriver win64 binary matching Chrome 158.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		// Launches Chrome using ChromeDriver.
		ChromeDriver driver = new ChromeDriver();

		// Wrap in try/finally so the browser and driver process always exit cleanly.
		try {
			// Explicit wait avoids flaky NoSuchElementException during async Angular updates.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Navigate to the Angular demo app.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// Walk through the product -> cart flow to trigger any client-side logs/warnings.
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Browse Products"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.partialLinkText("Selenium"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".add-to-cart"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Cart"))).click();

			// Update the quantity input safely.
			WebElement quantityInput = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.id("exampleInputEmail1"))
			);
			quantityInput.clear();
			quantityInput.sendKeys("2");

			// Retrieve all browser console log entries collected so far in this session.
			// Note: Calling get(LogType.BROWSER) drains/returns buffered entries depending on
			// driver implementation, so capture once at the checkpoint or inside a failure hook.
			LogEntries entry = driver.manage().logs().get(LogType.BROWSER);
			List<LogEntry> logs = entry.getAll();

			// Print each entry's level, timestamp, and message (in a real suite, forward to Log4j).
			for (LogEntry e : logs) {
				System.out.println("[" + e.getLevel() + "] " + e.getTimestamp() + " -> " + e.getMessage());
			}

		} finally {
			// Always quit to close all browser windows and terminate the ChromeDriver session.
			driver.quit();
		}
	}
}