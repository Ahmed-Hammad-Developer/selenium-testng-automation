/*
 * ============================================================================
 * How Selenium 4 Sends Commands to Chrome DevTools Protocol (CDP)
 * ============================================================================
 *
 * 1. WebDriver Code
 *    - Your Java test code using ChromiumDriver (e.g., ChromeDriver) and DevTools.
 *
 * 2. Path A: devTools.send(Command) -> Selenium Server Interprets Commands -> CDP
 *    - Your test calls devTools.send(...) using Selenium's typed CDP wrapper
 *      commands (such as Emulation.setDeviceMetricsOverride(...)).
 *    - Selenium translates/interprets that typed command into the underlying
 *      CDP JSON protocol message and sends it to Chrome DevTools Protocol (CDP).
 *
 * 3. Path B: driver.executeCdpCommand(cdpMethodName, paramsMap) -> CDP
 *    - Bypasses Selenium's typed wrapper layer and sends a raw CDP command name
 *      and parameter map directly to Chrome DevTools Protocol (CDP).
 *    - Useful when you want to call a CDP domain/command directly by name or
 *      work with newer CDP commands not yet wrapped in a convenience helper.
 *
 * 4. Chrome DevTools Protocol (CDP) -> Mimic the Behaviour of the Browser under Test
 *    - The browser executes the CDP instruction so you can mock/emulate
 *      conditions (such as viewport size, geolocation, network speed, or
 *      stubbed/blocked requests) during automated testing.
 */

/*
 * ============================================================================
 * How Selenium 4 Sends Commands to Chrome DevTools Protocol (CDP)
 * ============================================================================
 *
 *   +-----------------+       send(Command)       +-----------------+
 *   |  WebDriver      | --------------------------> | Selenium Server |
 *   |  Code           |                             |   Interprets    |
 *   +-----------------+                             |    Commands     |
 *            |                                      +-----------------+
 *            |                                               |
 *            | executeCdpCommand(CDP)                        |
 *            |                                               v
 *            |                                      +-----------------+
 *            |                                      | Chrome DevTools |
 *            +------------------------------------> |    Protocol     |
 *                                                   |     (CDP)       |
 *                                                   +-----------------+
 *                                                            |
 *                                                            v
 *                                                   +-----------------+
 *                                                   |    Mimic the    |
 *                                                   |  Behaviour of   |
 *                                                   |  the browser    |
 *                                                   |   under Test    |
 *                                                   +-----------------+
 *
 * Flow Breakdown:
 * - WebDriver Code: Your Java test using ChromiumDriver (e.g., ChromeDriver)
 *   and DevTools.
 * - send(Command) path: Sends a typed Selenium CDP command to the Selenium
 *   layer, which interprets/translates it into a CDP command for CDP.
 * - executeCdpCommand(CDP) path: Sends a raw CDP command directly to CDP,
 *   bypassing the typed command interpretation step.
 * - Chrome DevTools Protocol (CDP): Instructs the browser to mimic the
 *   desired behavior (such as viewport size, network conditions, geolocation,
 *   or mocked/blocked requests) during the test.
 */


package NewFeature;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;

/**
 * Demonstrates the raw Selenium CDP command API.
 *
 * <p>Unlike a typed CDP wrapper, {@code executeCdpCommand} accepts a protocol
 * command name and a parameter map. This is useful for CDP commands that are
 * not represented by a Selenium Java convenience method.
 *
 * <p>The example applies mobile viewport emulation, opens the Angular demo,
 * expands the collapsed navigation, and clicks the Library link.
 */
public class CdpCommandsTest {

	public static void main(String[] args) throws InterruptedException {
		// ChromeDriver must match the installed Chrome browser version.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		ChromeDriver driver = new ChromeDriver();
		try {
			// ChromeDriver exposes a DevTools connection through ChromiumDriver.
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Build the parameter map expected by the CDP Emulation domain.
			// Width and height are CSS-pixel viewport dimensions.
			Map<String, Object> deviceMetrics = new HashMap<String, Object>();
			deviceMetrics.put("width", 600);
			deviceMetrics.put("height", 1000);
			deviceMetrics.put("deviceScaleFactor", 50);
			deviceMetrics.put("mobile", true);

			// Send the raw protocol command. This bypasses typed Java CDP wrappers.
			driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetrics);

			// The override controls viewport emulation; maximize does not reverse it.
			driver.manage().window().maximize();

			// Navigate only after the mobile metrics have been applied.
			driver.get("https://rahulshettyacademy.com/angularAppdemo/");

			// The narrow/mobile layout replaces visible links with this toggle button.
			driver.findElement(By.cssSelector(".navbar-toggler")).click();

			// Allow the menu CSS/Angular animation to finish rendering.
			Thread.sleep(3000);

			// Select the Library route from the opened responsive navigation menu.
			driver.findElement(By.linkText("Library")).click();
		} finally {
			// Close every Chrome window and terminate the ChromeDriver session.
			driver.quit();
		}
	}
}
