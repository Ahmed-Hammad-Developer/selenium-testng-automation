  package SelenuimAlarts;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Alarts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Alarts:Window alarts , may be you type something and try to navigate to anther page and you might get a popup saying "you have unsaved changes"
		// but this popup is not HTML Based,So it's not tied up to the web , so you can right click and inspect , because it's a java script alerts.
		// and selenuim by default can not handle these, and for that reason they provided one mechanism where you can switch your existing driver 
		// to alarts and you can accept it.
		String url = "https://rahulshettyacademy.com/AutomationPractice/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.get(url);
		String text="Hammad";
		driver.findElement(By.id("name")).sendKeys(text);

		driver.findElement(By.cssSelector("[id='alertbtn']")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().accept(); // selenium wrapper all positive senarious , ok , accept , ... by using accept method
		driver.findElement(By.id("confirmbtn")).click();
		System.out.println(driver.switchTo().alert().getText());
		driver.switchTo().alert().dismiss(); // selenium wrapper all negitave  senarious , nok , refused , cancel , ... by using dismiss method
	}
	
	/*
	 * In a webpage, if there are three elements with same xpath value, 
	 * how do we explicitly identify the third element on the page with the help of index.
	 *  Let us consider, the matching xpath be //input[@name=’Selenium’]
	 *  Sol:->>>>>  (//input[@name=’Selenium’])[3]     
	 *  
	 *  How do we capture the message visible on the alerts?
	 *  
	 *  sol:->> driver.switchTo().alert().getText());
	 * */

}
