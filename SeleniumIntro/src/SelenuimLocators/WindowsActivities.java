package SelenuimLocators;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WindowsActivities {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize(); // see the difference with fullscreen()
		// sibling to sibling and child to parent traverse
		driver.get("https://google.com");
		driver.navigate().to("https://yallakora.com"); // here you will need to handle the synchronization 
		driver.navigate().back();
		driver.navigate().forward();
		driver.quit();
	}

}
