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