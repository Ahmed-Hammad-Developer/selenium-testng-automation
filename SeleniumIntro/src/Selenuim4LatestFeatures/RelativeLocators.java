package Selenuim4LatestFeatures;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.openqa.selenium.support.locators.RelativeLocator.*;


/*
 * Selenium Relative Locators | Friendly Locators   above(): Element located above with respect to the specified element.   
 * Below(): Element located below with respect to the specified element.   toLeftOf(): Element located to the left of specified element.
 * toRightOf(): Element located to the right of the specified element.   Syntax:
 * driver.findElement(withTagName(“XX”).above(WebElement)) 
 * 
 * */
public class RelativeLocators {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/angularpractice/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		WebElement nameEditBox =driver.findElement(By.cssSelector("[name='name']"));

		System.out.println(driver.findElement(with(By.tagName("label")).above(nameEditBox)).getText());
		WebElement dateofBirth = driver.findElement(By.cssSelector("[for='dateofBirth']"));
		driver.findElement(with(By.tagName("input")).below(dateofBirth)).click();
		WebElement iceCreamLabel =driver.findElement(By.xpath("//label[text()='Check me out if you Love IceCreams!']"));
		driver.findElement(with(By.tagName("input")).toLeftOf(iceCreamLabel)).click(); // no Auto suggestion for this package because it it static one so import it manually, import static org.openqa.selenium.support.locators.RelativeLocator.*;
		WebElement rdb = driver.findElement(By.id("inlineRadio1"));
		System.out.println(driver.findElement(with(By.tagName("label")).toRightOf(rdb)).getText());
	}

}

