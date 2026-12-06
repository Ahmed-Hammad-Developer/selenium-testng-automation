package Selenuim4LatestFeatures;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

/*
 * Invoking Multiple Windows/Taps from Selenuim using one driver Instance
 * */
public class InvokingMultipleWindows {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/angularpractice/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		//Switching Window
		driver.switchTo().newWindow(WindowType.WINDOW);
		Set<String> handles=driver.getWindowHandles(); // to get all windows open
		Iterator<String> it=handles.iterator();
		String parentWindowId = it.next();
		String childWindow =it.next();
		driver.switchTo().window(childWindow);
		driver.get("https://rahulshettyacademy.com/");
		String courseName = driver.findElements(By.cssSelector("a[href*='https://courses.rahulshettyacademy.com/p']"))
		.get(1).getText();
		driver.switchTo().window(parentWindowId);
		WebElement name=driver.findElement(By.cssSelector("[name='name']"));
		name.sendKeys(courseName);
		//Screenshot
		File file=name.getScreenshotAs(OutputType.FILE); // take screen shout for the webElement
		FileUtils.copyFile(file, new File("logo.png"));
		//driver.quit();
		//GEt Height & Width
		System.out.println(name.getRect().getDimension().getHeight()); // to check the page resolution with the size of the screen
		System.out.println(name.getRect().getDimension().getWidth());
	}

}
