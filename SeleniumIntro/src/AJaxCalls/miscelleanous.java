package AJaxCalls;

import java.io.File;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.net.URLConnection;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.asserts.SoftAssert;
import org.apache.commons.io.FileUtils;
/*
 * Eclipse (Manual JARs):
 * Download the commons-io .jar from Apache Commons IO (if you haven't already).
 * Right-click your project → Properties → Java Build Path → Libraries tab → select Classpath → click Add External JARs... and select the commons-io-*.jar file.
 * Click Apply and Close, then run the class again.
 * */

public class miscelleanous {

	public static void main(String[] args) throws IOException, URISyntaxException {
		// TODO Auto-generated method stub
		String url = "https://expired.badssl.com/";
		ChromeOptions options = new ChromeOptions();

		options.setAcceptInsecureCerts(true); // internally setting the chrome behavior to accept the certificates and proceed to actual website
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		
		WebDriver driver = new ChromeDriver(options);  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		//driver.manage().deleteAllCookies();// delete all cookies in your browser, to make sure all the cache had been deleted when are executing
		//driver.manage().deleteCookieNamed("SessionKey");// to validate some scenarios like how they are behaving. ex, after remove specific cookie your script should logout and direct you to login page after clicking on any link
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); // defined it globally so this will be applied
		System.out.println(driver.getTitle());
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE); // casting 
		FileUtils.copyFile(src, new File("C:/Users/ahmed/Documents/screenshout.png"));
		/* ****************************************** How to know the broken links ***************************************/
		/* we need to relay on the java methods will call URL's and gets you the status code		 *
		 * Step 1 : to get all urls tied up to the links using selenuim 
		 *          java methods will call URL's and gets you the status code		
		 * if the status code > 400 then that url is not working > the link which tied to url is broken
		 *  */
		driver.get("https://rahulshettyacademy.com/AutomationPractice");
		url = driver.findElement(By.cssSelector("a[href*='soapui']")).getAttribute("href"); //URI : uniform resource identifer , URL : uniform resource Locator , it's deprecated now in jave use URI
		HttpURLConnection conn = (HttpURLConnection)new URI(url).toURL().openConnection();	
		conn.setRequestMethod("HEAD");
		conn.connect();
		int respCode = conn.getResponseCode();
		System.out.println(respCode);
		
		// Iterate over all links in the page to validate broken links mechanism
		List<WebElement> links = driver.findElements(By.cssSelector("li[class='gf-li'] a"));
		SoftAssert a = new SoftAssert();
		for(WebElement link : links)
		{
			url = link.getAttribute("href"); //URI : uniform resource identifer , URL : uniform resource Locator , it's deprecated now in jave use URI
			HttpURLConnection conn1 = (HttpURLConnection)new URI(url).toURL().openConnection();	
			conn1.setRequestMethod("HEAD");
			conn1.connect();
			int statusCode = conn1.getResponseCode();
			System.out.println(respCode);
	        //a.assertTrue(statusCode<400, "The link with Text"+link.getText()+" is broken with code" +statusCode);
			if(statusCode >=  400)
			{
				System.out.println("This link is broken: url is  " +  url + "with status code"  + statusCode + " the link text is " + link.getText());
				//Assert.assertTrue(false); // will stop your script if it reaches failure, you need to use soft Assertion
				a.assertTrue(false);
			}
		}
		a.assertAll(); // to report all asserts 
	}

}
