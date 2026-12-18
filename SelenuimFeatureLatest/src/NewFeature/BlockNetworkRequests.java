package NewFeature;

import java.time.Duration;
import java.util.List;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
// NOTE: code. With Chrome 158 and Selenium 4.53.0,
// align this import with your project's CDP package (for example, v157).
import org.openqa.selenium.devtools.v157.network.Network;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.google.common.collect.ImmutableList;

/**
 * Demonstrates speeding up automated UI tests by blocking heavy, non-essential
 * browser resources (such as stylesheets and images , CSS , Images) using the CDP Network domain.
 *
 * <p>Real-world QA use case: Reduce page-load latency and bandwidth usage on
 * functional/flow tests where visual styling or product photos are not under test
 * (keeping a baseline run without blocking for visual regression checks).
 */
public class BlockNetworkRequests {

	public static void main(String[] args) {

		// Sets the path to your local ChromeDriver win64 binary matching Chrome 158.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		// Launches Chrome using ChromeDriver (extends ChromiumDriver, exposing getDevTools()).
		ChromeDriver driver = new ChromeDriver();

		// Wrap in try/finally so the browser process always exits and frees ports/memory.
		try {
			// Initialize DevTools and open an active CDP session attached to the browser.
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Enable the CDP Network domain so URL-blocking rules can be enforced.
			// Note: In newer CDP signatures (matching your earlier Network.enable call),
			// Network.enable may take 5 Optional parameters instead of 3—verify against your IDE.
			devTools.send(Network.enable(
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty(),
					Optional.empty()
			));

			// Block heavy assets before navigation so the browser skips downloading them.
			// Expand patterns if the app uses other image formats (e.g., "*.png", "*.webp", "*.svg")
			// or third-party analytics/fonts.
			devTools.send(Network.setBlockedURLs(
			        Optional.empty(),
			        Optional.of(ImmutableList.of("*.jpg", "*.jpeg", "*.png", "*.webp", "*.css"))
			));

			// Measure wall-clock duration for the full user journey (navigation + interactions).
			long startTime = System.currentTimeMillis();

			// Load the target demo app with blocked assets.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// Prefer explicit waits over implicit/fixed sleeps so steps advance as soon as ready.
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Navigate through the product flow and add "Selenium" to the cart.
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Browse Products"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.linkText("Selenium"))).click();
			wait.until(ExpectedConditions.elementToBeClickable(By.cssSelector(".add-to-cart"))).click();

			// Read confirmation text safely; fallback to body text if <p> is absent in a DOM update.
			List<WebElement> paragraphs = driver.findElements(By.cssSelector("p"));
			if (!paragraphs.isEmpty()) {
				System.out.println("Confirmation: " + paragraphs.get(0).getText());
			} else {
				System.out.println("No <p> found. Body:\n" + driver.findElement(By.tagName("body")).getText());
			}

			long endTime = System.currentTimeMillis();
			System.out.println("Elapsed time (ms): " + (endTime - startTime));

		} finally {
			// Close the browser and terminate the WebDriver session cleanly.
			driver.quit();
		}
	}
}