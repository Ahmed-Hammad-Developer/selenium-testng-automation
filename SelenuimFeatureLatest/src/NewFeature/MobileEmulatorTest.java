/*
 * ============================================================================
 * Chrome DevTools and Chrome DevTools Protocol (CDP) in Selenium 4
 * ============================================================================
 *
 * What Are Chrome DevTools?
 * - Chrome DevTools is a set of web developer tools built directly into the
 *   Google Chrome browser.
 * - With Chrome DevTools, developers have deeper access to the applications
 *   that render on the browser.
 *
 * What Is Chrome DevTools Protocol (CDP)?
 * - The Chrome DevTools Protocol provides tools to instrument, inspect, debug,
 *   and profile Chromium, Chrome, and other Blink-based browsers.
 * - Selenium 4 introduces powerful commands that wrap the CDP domains,
 *   granting access to Chrome DevTools directly from automated tests.
 * - With CDP support, Selenium opens up possibilities for out-of-the-box
 *   testing with complete access and control over browser features within a test.
 *
 * Examples, Situations, and Usages:
 * - Capture, monitor, and stub network requests and responses
 *   * Situation/Usage: Verifying API payloads, status codes, and headers during
 *     flows, or stubbing backend/third-party responses to test edge cases,
 *     errors, and unavailable services without waiting on external systems.
 * - Inject session cookies and perform basic authentication
 *   * Situation/Usage: Bypassing repetitive login screens or authentication
 *     prompts to jump directly into authenticated states or protected staging
 *     environments during test execution.
 * - Mock device coordinates for mobile or tablet view
 *   * Situation/Usage: Validating responsive layouts, viewport sizing, and
 *     mobile/tablet rendering behavior without maintaining separate physical
 *     device labs for every screen size.
 * - Check and monitor the site's performance
 *   * Situation/Usage: Tracking page/runtime performance metrics during test runs
 *     to catch slowdowns, heavy rendering work, or performance regressions
 *     early in development.
 * - Mock geolocations of the user
 *   * Situation/Usage: Testing location-aware features such as regional pricing,
 *     local store/service availability, language/currency selection, or
 *     geo-restricted content from any location.
 * - Block network requests
 *   * Situation/Usage: Simulating failed or blocked resources (such as ads,
 *     analytics trackers, third-party scripts, or heavy media) to test page
 *     resilience, fallbacks, and load behavior.
 * - Mock faster or slower network speeds
 *   * Situation/Usage: Testing how an application behaves under throttled,
 *     high-latency, or faster network conditions—such as loading indicators,
 *     timeouts, and user interactions on slow connections.
 * - Execute and debug JavaScript
 *   * Situation/Usage: Running custom JavaScript in the page context, inspecting
 *     or manipulating client-side state/DOM behavior, and debugging script
 *     execution during automated testing.
 * - View console logs
 *   * Situation/Usage: Capturing browser console messages (errors, warnings,
 *     and logs) during tests to detect hidden frontend exceptions or runtime
 *     issues that do not visibly fail a UI assertion.
 *
 * Initializing a Chrome DevTools Connection with Selenium:
 * - The ChromiumDriver class has predefined methods to access DevTools.
 * - ChromeDriver and EdgeDriver are inherited from ChromiumDriver, so DevTools
 *   can be accessed with both Chrome and Edge browsers.
 */

		
package NewFeature;
import java.util.Optional;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.devtools.v157.emulation.Emulation;

public class MobileEmulatorTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generate method stub

		// Explicitly sets the path to the ChromeDriver binary on the local machine.
        // In Selenium 4.6+, Selenium Manager can locate/manage drivers automatically
        // if you omit this line, though keeping it works when pointing to a valid binary.
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value

        // Instantiates ChromeDriver directly (rather than WebDriver) because DevTools
        // access comes from ChromiumDriver -> ChromeDriver.
		ChromeDriver driver = new ChromeDriver();
		
        // Retrieves the DevTools instance tied to this browser session.
        DevTools devTools = driver.getDevTools();

        // Opens/initializes the CDP session so commands and listeners can be sent to the browser.
        devTools.createSession();

        // Sends a CDP command to override the browser's viewport and device metrics:
        // - width: 600 px
        // - height: 1000 px
        // - deviceScaleFactor: 50 (zoom/scale factor in this snippet; typically 1.0–3.0 for real devices)
        // - mobile: true (emulates mobile viewport/behavior)
        // - remaining parameters: Optional.empty() to keep default/unspecified overrides
        // Override viewport dimensions and mark session as mobile
        devTools.send(Emulation.setDeviceMetricsOverride(
                600,                    // 1. width: viewport width in CSS pixels
                1000,                   // 2. height: viewport height in CSS pixels
                50,                     // 3. deviceScaleFactor: pixel ratio / zoom factor (typically 1.0–3.0 on real devices)
                true,                   // 4. mobile: enables mobile viewport/layout behavior
                Optional.empty(),       // 5. scale
                Optional.empty(),       // 6. screenWidth
                Optional.empty(),       // 7. screenHeight
                Optional.empty(),       // 8. positionX
                Optional.empty(),       // 9. positionY
                Optional.empty(),       // 10. dontSetVisibleSize (or visible-size flag depending on CDP version)
                Optional.empty(),       // 11. screenOrientation
                Optional.empty(),       // 12. viewport
                Optional.empty(),       // 13. displayFeature
                Optional.empty(),       // 14. devicePosture (added in newer CDP versions)
                Optional.empty(),       // 15. scrollbarType (added in newer CDP versions)
                Optional.empty(),       // 16. ... (additional newer optional CDP parameter)
                Optional.empty(),       // 17. ... (additional newer optional CDP parameter)
                Optional.empty()        // 18. ... (additional newer optional CDP parameter)
        ));
        driver.manage().window().maximize();
        // Navigates to the target web application after applying the device emulation override.
        driver.get("https://rahulshettyacademy.com/angularAppdemo/");

        // At mobile/narrow widths, navigation links collapse into a toggle menu (.navbar-toggler).
        // Clicking it expands the mobile menu so hidden links become visible/interactable.
        driver.findElement(By.cssSelector(".navbar-toggler")).click();

        // Pauses execution for 3 seconds to allow menu animation/rendering to settle.
        // In production test suites, prefer WebDriverWait over Thread.sleep for reliability.
        Thread.sleep(3000);

        // Clicks the "Library" link inside the opened navigation menu.
        driver.findElement(By.linkText("Library")).click();

        // Closes the current browser window/tab (driver.quit() is often used to end the full session).
        driver.close();

        // Reference comment left from course notes for inspecting POST request payloads via CDP.
        // Network.getRequestPostData
	}

}
