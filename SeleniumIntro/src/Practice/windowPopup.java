package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class windowPopup {

    public static void main(String[] args) {

        /*
         * Explanation: Handling Window / Browser Authentication Pop-Ups
         *
         * Standard browser authentication pop-ups (HTTP Basic Auth) are native OS/browser
         * dialogs rather than HTML DOM elements, so Selenium's alert/element commands
         * cannot interact with them directly.
         *
         * Syntax: http://Username:Password@SiteURL
         * By embedding the username and password directly into the URL before the domain
         * (separated by ':' and followed by '@'), the browser sends the credentials
         * automatically and bypasses the login prompt.
         *
         * Note: Passing credentials in URLs is convenient for quick test scripts, but
         * avoid hardcoding real secrets in shared codebases or production environments.
         */

        // Set the path to the ChromeDriver executable on Windows
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 

        // Launch a new Chrome browser session
        WebDriver driver = new ChromeDriver();

        // Original URL without embedded credentials (triggers a browser auth pop-up):
        // https://the-internet.herokuapp.com/

        // Navigate directly to the page with "admin" as both username and password
        driver.get("http://admin:admin@the-internet.herokuapp.com/");

        // Click the "Basic Auth" link on the page to verify access
        driver.findElement(By.linkText("Basic Auth")).click();
    }
}
