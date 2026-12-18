//package NewFeature;
//
//import java.time.Duration;
//import java.util.HashMap;
//import java.util.Map;
//import java.util.Optional;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.devtools.DevTools;
//// NOTE: With Chrome 158 and Selenium 4.53.0,
//// align these imports with the CDP package supported by your project (e.g., v157).
//import org.openqa.selenium.devtools.v157.network.Network;
//import org.openqa.selenium.support.ui.ExpectedConditions;
//import org.openqa.selenium.support.ui.WebDriverWait;
//
///*
// * ============================================================================
// * Why and When to Use Network.emulateNetworkConditions + loadingFailed()
// * ============================================================================
// *
// * - Why use it:
// *   Simulates slow connections, high latency, capped throughput, or offline
// *   conditions inside Chrome so you can verify timeouts, spinners, retry logic,
// *   and error states without physically disconnecting your network.
// *
// * - When to use it:
// *   1. Timeout & loading-state checks: Verify a checkout or search page shows
// *      a loading indicator and does not double-submit on slow 3G/4G.
// *   2. Offline / dropped-connection tests: Set offline = true (or fail requests)
// *      to confirm graceful error banners and draft recovery.
// *   3. Wait-tuning experiments: Compare explicit WebDriverWait thresholds under
// *      throttled latency vs. normal speeds.
// *
// * - Practical note for this snippet:
// *   Avoid driving Google Search -> Netflix here (it triggers google.com/sorry
// *   CAPTCHAs and breaks selectors). Use a controllable app like angularAppdemo
// *   instead, and use driver.quit() so ChromeDriver exits cleanly.
// */
//public class NetworkSpeed {
//
//	public static void main(String[] args) {
//
//		// Sets the path to your local ChromeDriver win64 binary matching Chrome 158.
//		System.setProperty("webdriver.chrome.driver",
//				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");
//
//		// Launches Chrome using ChromeDriver (extends ChromiumDriver, exposing getDevTools()).
//		ChromeDriver driver = new ChromeDriver();
//
//		// Wrap in try/finally so the browser and driver process always terminate cleanly.
//		try {
//			// Initializes DevTools and starts an active CDP session attached to the browser.
//			DevTools devTools = driver.getDevTools();
//			devTools.createSession();
//
//			// Enables the CDP Network domain so throttling and failure listeners work.
//			// Note: In v157 / newer CDP signatures, Network.enable takes 5 Optional args
//			// (matching your earlier Network.enable call); verify exact overload in your IDE.
//			devTools.send(Network.enable(
//					Optional.empty(),
//					Optional.empty(),
//					Optional.empty(),
//					Optional.empty(),
//					Optional.empty()
//			));
//
//			// Raw CDP command avoids versioned Java method deprecations across Chrome updates.
//			// Note: CDP's Network.emulateNetworkConditions expects throughput in bytes/sec
//			// (or -1 to disable throttling), latency in ms, and a lowercase connectionType string.
//			Map<String, Object> networkConditions = new HashMap<>();
//			networkConditions.put("offline", false);
//			networkConditions.put("latency", 3000);
//			networkConditions.put("downloadThroughput", 20000);
//			networkConditions.put("uploadThroughput", 100000);
//			networkConditions.put("connectionType", "ethernet");
//			driver.executeCdpCommand("Network.emulateNetworkConditions", networkConditions);
//
//			// Listens for requests that fail to load (aborted, timed out, DNS/TLS error,
//			// or blocked by CDP) so you can assert error handling and inspect timestamps.
//			devTools.addListener(Network.loadingFailed(), loadingFailed -> {
//				System.out.println("Failed reason: " + loadingFailed.getErrorText());
//				System.out.println("Timestamp: " + loadingFailed.getTimestamp());
//			});
//
//			// Measures wall-clock duration for navigation + user interactions under throttling.
//			long startTime = System.currentTimeMillis();
//
//			// Target the demo app directly instead of Google Search to avoid reCAPTCHA blocks.
//			driver.get("https://rahulshettyacademy.com/angularAppdemo/");
//
//			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
//			wait.until(ExpectedConditions.elementToBeClickable(
//					By.cssSelector("button[routerlink*='library']")
//			)).click();
//
//			long endTime = System.currentTimeMillis();
//			System.out.println("Elapsed time (ms) under throttling: " + (endTime - startTime));
//
//		} finally {
//			// Closes all browser windows and ends the WebDriver session (preferred over close()).
//			driver.quit();
//		}
//	}
//}

package NewFeature;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
// NOTE: Align with the CDP version bundled in your Selenium 4 dependency (v157 for 4.53.0 with Chrome 158).
import org.openqa.selenium.devtools.v157.network.Network;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/*
 * ============================================================================
 * Why and When to Use Network.emulateNetworkConditions + loadingFailed()
 * ============================================================================
 *
 * - Why use it:
 *   Simulates slow connections, added latency, capped bandwidth, or offline
 *   states inside Chrome so you can verify timeouts, spinners, retries,
 *   and error states without changing your machine's network setup.
 *
 * - When to use it:
 *   1. Checkout / payment flows: Verify the "Place Order" button disables and
 *      shows a spinner while the API responds slowly so users cannot double-pay.
 *   2. Search / catalog filtering: Confirm debounce/loading indicators appear
 *      and stale responses do not overwrite newer results.
 *   3. Offline recovery: Set "offline" = true to check draft preservation and
 *      retry banners.
 */
public class NetworkSpeed {

	public static void main(String[] args) {

		// Local ChromeDriver win64 binary matching Chrome 158.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		ChromeDriver driver = new ChromeDriver();

		try {
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Enable Network domain with the 5-Optional signature used in newer CDP bindings.
			devTools.send(Network.enable(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
			));

			// Raw CDP call avoids versioned Java overload deprecations on emulateNetworkConditions.
			// Values: latency in ms, throughput in bytes/sec (-1 disables throttling).
			Map<String, Object> networkConditions = new HashMap<>();
			networkConditions.put("offline", false);
			networkConditions.put("latency", 3000);
			networkConditions.put("downloadThroughput", 20000);
			networkConditions.put("uploadThroughput", 100000);
			networkConditions.put("connectionType", "ethernet");
			driver.executeCdpCommand("Network.emulateNetworkConditions", networkConditions);

			// Log aborted, timed-out, or blocked requests (e.g., ERR_FAILED / ERR_TIMED_OUT).
			devTools.addListener(Network.loadingFailed(), loadingFailed -> {
				System.out.println("Failed reason: " + loadingFailed.getErrorText());
				System.out.println("Timestamp: " + loadingFailed.getTimestamp());
			});

			long startTime = System.currentTimeMillis();

			// Uses the Angular demo app instead of Google Search -> Netflix to avoid bot/CAPTCHA blocks.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// Use a slightly longer timeout under 3000 ms latency + 20 KB/s throttling.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
			wait.until(ExpectedConditions.elementToBeClickable(
					By.cssSelector("button[routerlink*='library']")
			)).click();

			// Confirm the route transitioned to /library first.
			wait.until(ExpectedConditions.urlContains("library"));

			// Wait for the library content container/table instead of assuming <app-library> exists.
			WebElement libraryContent = wait.until(
					ExpectedConditions.presenceOfElementLocated(
							By.cssSelector("table, .table, tbody, router-outlet + *")
					)
			);
			System.out.println("Library content loaded. Text length: " + libraryContent.getText().length());

			long endTime = System.currentTimeMillis();
			System.out.println("Elapsed time (ms) under throttling: " + (endTime - startTime));

		} finally {
			// Always quit to close the browser and terminate the ChromeDriver process.
			driver.quit();
		}
	}
}