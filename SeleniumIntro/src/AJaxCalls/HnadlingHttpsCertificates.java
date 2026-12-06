package AJaxCalls;

import java.time.Duration;
import java.util.HashMap;
import java.util.Map;
import org.openqa.selenium.Proxy;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

/*
 * look at this: https://sites.google.com/chromium.org/driver/capabilities
 * 
 * 
 * Interview Question: is there way that you can tweak your exisiting automation behaviour by setting up proxy or by setting up processor?
 * Yes, there is a way by using a class called Chrome Options which can modify the behavior
 * */

public class HnadlingHttpsCertificates {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "https://expired.badssl.com/";
		ChromeOptions options = new ChromeOptions();
		// FirefoxOptions options1 = new FirefoxOptions();
		// options1.setAcceptInsecureCerts(true);
		// EdgeOptions options2 = new EdgeOptions();
		
		//options.addExtensions("/x/c/xslectorHubPlugin"); to add some extension
		// Optional: only enable if you actually have a working proxy server
		// Proxy proxy = new Proxy(); // some website need proxy to acess it
		// proxy.setHttpProxy("127.0.0.1:4444");
		// options.setCapability("proxy", proxy);

		Map<String, Object> prefs = new HashMap<String, Object>(); //to define the download path
		prefs.put("download.default_directory", "/directory/path");


		options.setExperimentalOption("prefs", prefs);
		options.setAcceptInsecureCerts(true); // internally setting the chrome behavior to accept the certificates and proceed to actual website
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		
		WebDriver driver = new ChromeDriver(options);  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); // defined it globally so this will be applied
		System.out.println(driver.getTitle());
	}

}
