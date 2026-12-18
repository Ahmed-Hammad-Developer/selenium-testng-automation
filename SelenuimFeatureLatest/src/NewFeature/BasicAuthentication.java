package NewFeature;

import java.net.URI;
import java.time.Duration;
import java.util.function.Predicate;

import org.openqa.selenium.By;
import org.openqa.selenium.HasAuthentication;
import org.openqa.selenium.UsernameAndPassword;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * ============================================================================
 * Why and When to Use HasAuthentication (HTTP Basic / Digest Auth)
 * ============================================================================
 *
 * - Why use it:
 *   Browser-level HTTP authentication dialogs (401 WWW-Authenticate popups) are
 *   NOT DOM elements, so driver.switchTo().alert() cannot fill them. Embedding
 *   credentials in URLs (http://user:pass@host) is fragile, can fail on modern
 *   browsers/redirects, and leaks secrets in logs.
 *
 * - When to use it:
 *   1. Staging / QA environments protected by Basic Auth before the app loads.
 *   2. Protected API/webhook preview pages or internal tools during E2E tests.
 *   3. Multi-host test suites where you want credentials applied ONLY to matching
 *      domains (via Predicate<URI>) rather than every outbound request.
 */
public class BasicAuthentication {

	public static void main(String[] args) {

		// Sets the path to your local ChromeDriver win64 binary matching Chrome 158.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		// Launches Chrome using ChromeDriver (implements HasAuthentication in Selenium 4).
		ChromeDriver driver = new ChromeDriver();

		// Wrap in try/finally so the browser and driver process always exit cleanly.
		try {
			// Predicate<URI> acts as a domain/host filter: only requests whose host
			// matches "httpbin.org" will receive the registered credentials.
			Predicate<URI> uriPredicate = uri -> uri.getHost() != null
					&& uri.getHost().contains("httpbin.org");

			// Registers credentials for matching URIs before navigating so Selenium/CDP
			// can answer the 401 authentication challenge automatically.
			// Note: In real suites, read username/password from env vars or a secrets manager.
			((HasAuthentication) driver).register(
					uriPredicate,
					UsernameAndPassword.of("foo", "bar")
			);

			// Navigates to the Basic Auth test endpoint; on success, it returns JSON
			// showing "authenticated": true and "user": "foo".
			driver.get("https://httpbin.org/basic-auth/foo/bar");

			// Wait for the response body to render before printing/asserting.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
			String bodyText = wait.until(
					ExpectedConditions.presenceOfElementLocated(By.tagName("body"))
			).getText();

			System.out.println("Response body:\n" + bodyText);

		} finally {
			// Always quit to close all browser windows and terminate the ChromeDriver session.
			driver.quit();
		}
	}
}