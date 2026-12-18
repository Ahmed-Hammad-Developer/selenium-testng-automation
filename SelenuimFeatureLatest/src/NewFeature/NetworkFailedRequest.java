package NewFeature;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
// NOTE: With Chrome 158 and Selenium 4.53.0,
// update these CDP imports to match your project's supported CDP version (such as v157).
import org.openqa.selenium.devtools.v157.fetch.Fetch;
import org.openqa.selenium.devtools.v157.fetch.model.RequestPattern;
import org.openqa.selenium.devtools.v157.network.model.ErrorReason;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Demonstrates simulating a failed network request using Selenium 4 DevTools
 * and the Chrome DevTools Protocol (CDP) Fetch domain.
 *
 * <p>Real-world QA use case: Verify how the frontend handles network outages,
 * dropped connections, or unreachable endpoints (such as showing a fallback/error
 * message or preventing a crash) when a specific API call like GetBook fails.
 */
public class NetworkFailedRequest {

	public static void main(String[] args) {

		// Sets the path to your local ChromeDriver win64 executable for Chrome 158.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		// Launches Chrome using ChromeDriver (extends ChromiumDriver, which provides DevTools).
		ChromeDriver driver = new ChromeDriver();

		// Wrap in try/finally so the browser session always closes cleanly even if a step fails.
		try {
			// Initializes DevTools and starts an active CDP session for this browser instance.
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Define a RequestPattern so CDP only pauses requests matching "*GetBook*"
			// (wildcard pattern on URL).
			// RequestPattern constructor args: (urlPattern, resourceType, requestStage).
			// Keeping resourceType and requestStage empty applies the pattern across matching URLs.
			RequestPattern getBookPattern = new RequestPattern(
					Optional.of("*GetBook*"),
					Optional.empty(),
					Optional.empty()
			);
			Optional<List<RequestPattern>> patterns = Optional.of(Arrays.asList(getBookPattern));

			// Enable the CDP Fetch domain with the URL pattern filter so matching requests
			// are paused before going over the network.
			// Second arg is handleAuthRequests (Optional.empty() uses default behavior).
			devTools.send(Fetch.enable(patterns, Optional.empty()));

			// Listen for paused requests matching the enabled Fetch pattern and fail them
			// immediately with ErrorReason.FAILED (simulating a failed/aborted network call).
			devTools.addListener(Fetch.requestPaused(), request -> {
				System.out.println("Failing intercepted request: " + request.getRequest().getUrl());
				devTools.send(Fetch.failRequest(request.getRequestId(), ErrorReason.FAILED));
			});

			// Navigate to the Angular demo application.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// Use an explicit wait rather than assuming elements are ready immediately.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Click the "library" button to trigger the GetBook request, which CDP will fail.
			wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("button[routerlink*='library']")
			)).click();

			// Optional: inspect visible text/UI state after the failed request is handled by the app.
			System.out.println("Body text after failed request:\n"
					+ driver.findElement(By.tagName("body")).getText());

		} finally {
			// Cleanly closes the browser and terminates the WebDriver session.
			driver.quit();
		}
	}
}