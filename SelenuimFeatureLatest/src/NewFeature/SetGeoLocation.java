package NewFeature;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.DevTools;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * Demonstrates browser geolocation emulation with Selenium 4 and CDP.
 *
 * <p>The example sets Madrid coordinates before opening the geolocation demo.
 * The page uses navigator.geolocation, while this is browser-side location
 * emulation rather than a change to the computer or server public IP address.
 */
public class SetGeoLocation {

	public static void main(String[] args) {
		// Point Selenium to a ChromeDriver executable that matches the installed Chrome.
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");

		ChromeDriver driver = new ChromeDriver();
		try {
			// Obtain the Chrome DevTools handle and open a CDP session.
			DevTools devTools = driver.getDevTools();
			devTools.createSession();

			// Build a raw CDP parameter map for the Madrid coordinates.
			// Latitude and longitude are decimal degrees; accuracy is a radius in meters.
			Map<String, Object> coordinates = new HashMap<>();
			coordinates.put("latitude", 40.4168);
			coordinates.put("longitude", -3.7038);
			coordinates.put("accuracy", 1);

			// Send the emulation override before navigation so pages see mocked GPS.
			driver.executeCdpCommand("Emulation.setGeolocationOverride", coordinates);

			// Open a demo page that calls navigator.geolocation.getCurrentPosition().
			driver.get("https://the-internet.herokuapp.com/geolocation");
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

			// Trigger the browser geolocation prompt/API by clicking the demo button.
			driver.findElement(By.cssSelector("button")).click();

			// Wait until the page writes the mocked coordinates into result elements.
			String latitude = wait.until(
					ExpectedConditions.visibilityOfElementLocated(By.id("lat-value"))
			).getText();
			String longitude = driver.findElement(By.id("long-value")).getText();

			System.out.println("Mocked Latitude: " + latitude);
			System.out.println("Mocked Longitude: " + longitude);
		} finally {
			// Always close the browser and terminate the ChromeDriver process.
			driver.quit();
		}
	}
}