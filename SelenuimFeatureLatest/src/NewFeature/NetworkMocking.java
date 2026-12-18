package NewFeature;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
// Uses v157 CDP bindings bundled with Selenium 4.53.0 (falls back cleanly for Chrome 158).
import org.openqa.selenium.devtools.v157.fetch.Fetch;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Demonstrates request interception and URL rewriting using Selenium 4 DevTools
 * and the Chrome DevTools Protocol (CDP) Fetch domain.
 *
 * <p>Real-world QA use case: Test how the frontend/backend behaves when a query
 * parameter is altered (for example, querying an author or user ID that returns no
 * records or different test data) without changing backend data or running a mock server.
 */
public class NetworkMocking {

	public static void main(String[] args) {

		// Point Selenium to the local ChromeDriver win64 executable matching Chrome 158.
		// Using an explicit path avoids unexpected driver downloads during local test runs.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		// Instantiate ChromeDriver (a subclass of ChromiumDriver that exposes getDevTools()).
		ChromeDriver driver = new ChromeDriver();

		// Wrap the browser session in a try/finally block so resources and the browser
		// process are always cleaned up even if an assertion or locator lookup fails.
		try {
			// Obtain the DevTools handle and open a CDP session attached to this browser instance.
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Enable the CDP Fetch domain so outgoing requests can be paused before hitting
			// the network.
			// Arg 1: patterns (Optional<List<RequestPattern>>) -> empty means intercept all requests.
			// Arg 2: handleAuthRequests (Optional<Boolean>) -> empty uses default auth handling.
			devTools.send(Fetch.enable(Optional.empty(), Optional.empty()));

			// Register an event listener that fires whenever a request is paused in flight.
			// Inside this callback, you must call Fetch.continueRequest (or fulfill/fail) so
			// the browser does not leave the request hanging.
			devTools.addListener(Fetch.requestPaused(), request -> {
				// Read the full outgoing URL before the browser sends it over the wire.
				String originalUrl = request.getRequest().getUrl();

				// Target only requests whose URL contains "shetty" (such as GetBook.php?AuthorName=shetty).
				if (originalUrl.contains("shetty")) {
					// Rewrite the query parameter value from "shetty" to "BadGuy" to simulate
					// requesting records for a different/non-matching author.
					String mockedUrl = originalUrl.replace("=shetty", "=BadGuy");
					System.out.println("Mocked URL: " + mockedUrl);

					// Resume the paused request using the rewritten URL while keeping the original
					// HTTP method (GET/POST). Extra Optional.empty() arguments match the v157
					// Fetch.continueRequest signature (e.g., postData, headers, interceptResponse).
					devTools.send(Fetch.continueRequest(
							request.getRequestId(),
							Optional.of(mockedUrl),
							Optional.of(request.getRequest().getMethod()),
							Optional.empty(),
							Optional.empty(),
							Optional.empty()
					));
				} else {
					// Allow all unrelated requests (CSS, JS, fonts, icons, other APIs) to continue
					// unchanged so the page renders normally.
					devTools.send(Fetch.continueRequest(
							request.getRequestId(),
							Optional.of(originalUrl),
							Optional.of(request.getRequest().getMethod()),
							Optional.empty(),
							Optional.empty(),
							Optional.empty()
					));
				}
			});

			// Navigate to the Angular demo application; static assets and initial requests
			// will pass through the Fetch.requestPaused() listener above.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// Create an explicit wait (10s) to handle asynchronous UI rendering safely.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Locate the "Library" navigation button and click it once clickable; this triggers
			// the application's request to GetBook.php.
			wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("button[routerlink*='library']")
			)).click();

			// Brief pause to allow the intercepted GetBook.php request to complete and update the DOM.
			// In a full test suite, replace this with a WebDriverWait condition on the expected UI state.
			Thread.sleep(2000);

			// Safely check for <p> elements instead of calling findElement() directly, which
			// throws NoSuchElementException if the page structure uses a different tag for messages.
			List<WebElement> paragraphs = driver.findElements(By.cssSelector("p"));
			if (!paragraphs.isEmpty()) {
				System.out.println("Paragraph text: " + paragraphs.get(0).getText());
			} else {
				// Fallback: print the visible text of <body> to inspect what the UI actually rendered
				// after receiving the response for AuthorName=BadGuy.
				System.out.println("No <p> element found. Page body text:\n"
						+ driver.findElement(By.tagName("body")).getText());
			}

		} catch (InterruptedException e) {
			// Restore the thread's interrupted status if Thread.sleep() is interrupted.
			Thread.currentThread().interrupt();
		} finally {
			// Close all browser windows and terminate the ChromeDriver session cleanly.
			driver.quit();
		}
	}
}