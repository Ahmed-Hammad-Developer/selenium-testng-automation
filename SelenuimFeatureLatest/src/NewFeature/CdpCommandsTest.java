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

public class CdpCommandsTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		// Explicitly sets the path to the ChromeDriver binary on the machine.
		// Note: Update this path to match your OS/file location (e.g., chromedriver.exe on Windows).
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value


		// Launches Chrome using ChromeDriver (which extends ChromiumDriver and supports CDP).
		ChromeDriver driver = new ChromeDriver();

		// Initializes a Chrome DevTools instance and opens a DevTools session for the browser.
		DevTools devTools = driver.getDevTools();
		devTools.createSession();

		// Builds a parameter map for the raw CDP "Emulation.setDeviceMetricsOverride" command.
		Map<String, Object> deviceMetrics = new HashMap<String, Object>();
		deviceMetrics.put("width", 600);            // Viewport width in pixels
		deviceMetrics.put("height", 1000);          // Viewport height in pixels
		deviceMetrics.put("deviceScaleFactor", 50); // Device pixel ratio / scale factor
		deviceMetrics.put("mobile", true);          // Enables mobile viewport/emulation behavior

		// Sends the raw CDP command directly to Chrome DevTools Protocol (bypassing typed CDP wrappers).
		driver.executeCdpCommand("Emulation.setDeviceMetricsOverride", deviceMetrics);
        
        driver.manage().window().maximize();

		// Navigates to the demo app after applying the mobile viewport override.
		driver.get("https://rahulshettyacademy.com/angularAppdemo/");

		// Expands the collapsed mobile navigation menu (.navbar-toggler) on the narrow viewport.
		driver.findElement(By.cssSelector(".navbar-toggler")).click();

		// Waits 3 seconds for the mobile menu animation/rendering to complete.
		Thread.sleep(3000);

		// Clicks the "Library" link inside the opened navigation menu.
		driver.findElement(By.linkText("Library")).click();
		// Tip: Consider adding driver.quit() at the end to close the browser and end the session cleanly.
	}
}
