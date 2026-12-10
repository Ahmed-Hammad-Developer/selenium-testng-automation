/*
 * ============================================================================
 * SELENIUM GRID & RemoteWebDriver (Visual Architecture + Code Explanation)
 * ============================================================================
 *
 * 1. SELENIUM GRID ARCHITECTURE DIAGRAM (Hub & Node Model):
 *
 *                 [ Your Test Code (RemoteWebDriver) ]
 *                                  |
 *                 Sends DesiredCapabilities / Options
 *                   (e.g., browserName = "chrome")
 *                                  v
 *                 +---------------------------------+
 *                 |        SELENIUM GRID HUB        |
 *                 |    (http://172.20.176.1:4444)   |
 *                 +----------------+----------------+
 *                                  |
 *               Routes session to available matching Node
 *          +-----------------------+-----------------------+
 *          |                       |                       |
 *          v                       v                       v
 *  [ Node 1: Windows ]     [ Node 2: Linux ]       [ Node 3: Mac ]
 *  (Chrome, Edge)          (Chrome, Firefox)       (Safari, Chrome)
 *
 * 2. WHAT IS SELENIUM GRID?
 *    - Allows distributing and running tests across multiple remote machines,
 *      OS platforms, and browsers simultaneously (parallel execution).
 *    - Consists of:
 *        * HUB:  Central server (port 4444) that receives test requests and
 *                routes them based on requested capabilities.
 *        * NODE: Worker machines where the actual browsers launch and execute.
 *
 * 3. LOCAL WebDriver vs. RemoteWebDriver:
 *    - Local:  WebDriver driver = new ChromeDriver();      -> Opens browser on YOUR PC.
 *    - Remote: WebDriver driver = new RemoteWebDriver(...); -> Sends commands over HTTP
 *              to the Grid Hub URL, which forwards them to a matching Node.
 *
 * 4. URL vs. URI IN MODERN JAVA (Java 20+):
 *    - 'new URL("http://...")' was deprecated in Java 20.
 *    - Standard modern approach: 'new URI("http://172.20.176.1:4444").toURL()'.
 * ============================================================================
 */

import org.openqa.selenium.By;
import org.openqa.selenium.Platform;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

import java.net.MalformedURLException;
import java.net.URI;                 // Uniform Resource Identifier (modern replacement for new URL())
import java.net.URISyntaxException;
import java.net.URL;                 // Universal Resource Locator

public class GoogleTest {

    @Test
    public void HomePageCheck() throws MalformedURLException, URISyntaxException {

        // 1. Define the target browser & OS requirements for the Grid Hub
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setBrowserName("chrome");          // Request a Node that has Chrome installed
        // caps.setPlatform(Platform.WINDOWS);  // Optional: filter Nodes by OS (Windows, Linux, Mac)

        // 2. Connect to the Selenium Grid Hub (port 4444 is Grid's default port)
        //    The Hub matches 'caps' to an available Node and starts a remote browser session
        WebDriver driver = new RemoteWebDriver(new URI("http://172.20.176.1:4444").toURL(), caps);

        // 3. Execute standard WebDriver commands (sent remotely from your machine -> Hub -> Node)
        driver.get("http://google.com");
        System.out.println(driver.getTitle());
        driver.findElement(By.name("q")).sendKeys("rahul shetty");

        // 4. Close the remote browser session on the Node (driver.quit() is preferred in Grid to free the Node slot)
        driver.close();
    }
}

/*
 * ============================================================================
 * SELENIUM GRID QUICK COMMANDS & BEST PRACTICES
 * ============================================================================
 *   - Selenium 4 Commands to start Grid locally:
 *       * Standalone (Hub + Node in one): java -jar selenium-server-<ver>.jar standalone
 *       * Hub only:                       java -jar selenium-server-<ver>.jar hub
 *       * Node connecting to Hub:         java -jar selenium-server-<ver>.jar node --hub http://<hub-ip>:4444
 *   - Best Practice: Always call 'driver.quit()' at the end of a Grid test so
 *     the Node releases its session slot for the next queued test.
 * ============================================================================
 */
