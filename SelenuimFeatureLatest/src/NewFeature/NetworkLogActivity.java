package NewFeature;
import java.util.Optional;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
// on major version 158, update this import to match a CDP version supported by your
// Selenium 4 dependency (for example, v158 or v157 if present in your Selenium JARs).
import org.openqa.selenium.devtools.v157.network.Network;
import org.openqa.selenium.devtools.v157.network.model.Request;
import org.openqa.selenium.devtools.v157.network.model.Response;

/**
 * Demonstrates capturing and monitoring HTTP network requests and responses
 * (including flagging 4xx client/request errors) using Selenium 4 DevTools.
 */
public class NetworkLogActivity {

	public static void main(String[] args) {

		// Sets the path to your local ChromeDriver executable (matches Chrome 158 win64 driver).
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value

		// Launches Chrome using ChromeDriver (extends ChromiumDriver, required for DevTools access).
		ChromeDriver driver = new ChromeDriver();

		// Creates a DevTools handle and opens a Chrome DevTools Protocol (CDP) session.
		DevTools devTools = driver.getDevTools();
		devTools.createSession();

		// Enables the CDP Network domain with 5 Optional parameters (matching newer CDP/Selenium signatures).
		// The first three typically correspond to buffer/post-data limits (maxTotalBufferSize,
		// maxResourceBufferSize, maxPostDataSize), and the extra two represent newer optional CDP
		// parameters added in later protocol versions.
		devTools.send(Network.enable(
		        Optional.empty(),               // 1. First optional Network.enable parameter
		        Optional.empty(),               // 2. Second optional Network.enable parameter
		        Optional.empty(),               // 3. Third optional Network.enable parameter
		        Optional.empty(),               // 4. Fourth optional parameter (using Optional.empty() for consistency)
		        Optional.empty()                // 5. Fifth optional parameter (using Optional.empty() for consistency)
		));
		// Registers a listener fired whenever the browser is about to send a network request.
		devTools.addListener(Network.requestWillBeSent(), request -> {
			Request req = request.getRequest();
			// Prints the outgoing request URL (you can also inspect req.getHeaders() or req.getMethod()).
			System.out.println("Request URL: " + req.getUrl());
			// req.getHeaders();
		});

		// Registers a listener fired when an HTTP response is received from the server.
		devTools.addListener(Network.responseReceived(), response -> {
			Response res = response.getResponse();
			System.out.println("Response URL: " + res.getUrl());
			System.out.println("Status Code: " + res.getStatus());

			// Checks if the HTTP status code is in the 4xx range (e.g., 400 Bad Request, 401, 403, 404).
			if (res.getStatus().toString().startsWith("4")) {
				System.out.println(res.getUrl() + " is failing with status code " + res.getStatus());
			}
		});

		// Navigates to the target Angular demo application.
		driver.get("https://rahulshettyacademy.com/angularAppdemo");

		// Clicks the button whose "routerlink" attribute contains "library" to trigger app navigation
		// and any associated backend API/network calls.
		driver.findElement(By.cssSelector("button[routerlink*='library']")).click();

		// Tip: Add a wait (e.g., WebDriverWait) if you want to ensure delayed responses are logged
		// before closing, and call driver.quit() at the end to clean up the browser session.
	}
}