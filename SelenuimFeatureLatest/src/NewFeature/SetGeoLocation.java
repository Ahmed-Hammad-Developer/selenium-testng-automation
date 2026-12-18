package NewFeature;


import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SetGeoLocation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		// Sets the path to the ChromeDriver executable on the local machine.
		// Update this path to match your OS/folder (for example, chromedriver.exe on Windows).
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value

		// Launches a Chrome browser instance using ChromeDriver (extends ChromiumDriver).
		ChromeDriver driver = new ChromeDriver();
		// Reference note from snippet: coordinates (40, 3) correspond to Madrid, Spain.

		// Initializes DevTools and starts a Chrome DevTools Protocol (CDP) session.
		DevTools devTools = driver.getDevTools();
		devTools.createSession();

//		// Creates a parameter map to override the browser's geolocation via CDP.
//		Map<String, Object> coordinates = new HashMap<String, Object>();
//		// Coordinates (40, 3) approximate Madrid, Spain.  --> from google Earth
//		coordinates.put("latitude", 40);    // Latitude value
//		coordinates.put("longitude", 3);    // Longitude value
//		coordinates.put("accuracy", 1);     // Accuracy radius in meters
//
//		// Sends the raw CDP command to mock the user's geolocation in the browser.
//		driver.executeCdpCommand("Emulation.setGeolocationOverride", coordinates);

		// Navigates to Google (note: in real tests, https://www.google.com is often preferred over http://).
		// driver.get("http://google.com");

//		// Types "netflix" into the search box ("q") and presses Enter.
//		driver.findElement(By.name("q")).sendKeys("netflix", Keys.ENTER);
//
//		// Finds search result title elements (.LC20lb) and clicks the first matching result.
//		// Note: In production tests, use an explicit wait (WebDriverWait) instead of assuming results are already loaded.
//		driver.findElements(By.cssSelector(".LC20lb")).get(0).click();

		// Reads text from an element with class ".our-story-card-title" and prints it to the console.
		// Note: Netflix's DOM/class names can change over time, so verify the selector if it fails.
//		String title = driver.findElement(By.cssSelector(".our-story-card-title")).getText();
//		System.out.println(title);
		
		// Fix 1: Go directly to the target site instead of searching on google.com.
		// Searching on Google with WebDriver triggers the "google.com/sorry" reCAPTCHA challenge.
//		driver.get("https://www.netflix.com/");
//		
//		// Fix 2: Use an explicit wait instead of assuming elements are immediately present.
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//
//		// Wait for the main hero heading (or fallback to any visible <h1> if Netflix changes class names).
//		String title = wait.until(
//				ExpectedConditions.visibilityOfElementLocated(By.cssSelector("h1"))
//		).getText();
//
//		System.out.println("Page heading with mocked location: " + title);
//
//		// Fix 3: Cleanly close the browser and end the WebDriver session.
//		driver.quit();
		
		// Mock coordinates for Madrid, Spain
        Map<String, Object> coordinates = new HashMap<>();
        coordinates.put("latitude", 40.4168);
        coordinates.put("longitude", -3.7038);
        coordinates.put("accuracy", 1);

        // Apply geolocation override before opening the page
        driver.executeCdpCommand("Emulation.setGeolocationOverride", coordinates);

        // Example test page that queries browser geolocation and displays latitude/longitude
        driver.get("https://the-internet.herokuapp.com/geolocation");

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Click "Where am I?" button to trigger navigator.geolocation.getCurrentPosition()
        driver.findElement(By.cssSelector("button")).click();

        // Read back the mocked latitude and longitude rendered by the page
        String lat = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.id("lat-value"))
        ).getText();
        String lon = driver.findElement(By.id("long-value")).getText();

        System.out.println("Mocked Latitude: " + lat);
        System.out.println("Mocked Longitude: " + lon);

        driver.quit();
	}

}
/*
 * ============================================================================
 * Why "Emulation.setGeolocationOverride" Still Shows EGP on Netflix
 * ============================================================================
 *
 * - What Emulation.setGeolocationOverride does:
 *   It overrides the browser's HTML5 Geolocation API (navigator.geolocation)
 *   so websites that ask for browser GPS coordinates receive your mocked
 *   latitude and longitude (for example, Madrid: lat 40, lon -3).
 *
 * - Why Netflix still displays EGP:
 *   Netflix determines the visitor's country, catalog, and pricing currency
 *   (such as EGP when connecting from Egypt) primarily from the request's
 *   public IP address on the server side—not from browser GPS coordinates.
 *
 * - How to test each behavior properly in automation:
 *   1. Browser Geolocation (navigator.geolocation):
 *      Use Emulation.setGeolocationOverride on pages or apps that read
 *      navigator.geolocation (such as store locators or geolocation demos).
 *   2. IP-Based Region / Currency (such as Netflix):
 *      Use a proxy server or VPN routed through the target country/region
 *      (for example via ChromeOptions "--proxy-server=..."), or mock/stub
 *      region/currency responses in your own application's API/test environment.
 */