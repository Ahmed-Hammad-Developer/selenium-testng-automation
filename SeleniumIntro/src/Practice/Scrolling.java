package Practice;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

/*
 * headless browser: that means that browser invocation will not be there, so your test case will be run based upon chrome service 
 * Chrome will provide some inbuilt service where it executes your automation test without opening the browser
 * but don't worry it does all operations what you want to do. and the execution will be faster.
 * but there will be some inconsistencies in test results.
 * sometimes you would see failure like scorlling when invoking the browser selenuim will try to identify it even if if not visible to the user 
 * but in case of heaadless you will see failure 
 * so you have to write one script to scroll where this table will come in visible mode and then perform operation so that your test
 * will be always stable without any flakiness no matter you run in head or headless mode 
 * 
 * Q) Why Javascript Executor is important in Selenium?
 *    to identifies objects which has hidden elements.
 * */
public class Scrolling {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/AutomationPractice";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		// How to scroll in Selenuim ?? by default selenuim will not provide any scrolling techniques, so you should execute JavaScript
		// note all the browsers is made on JavaScript 
		//  and this script you can execute it through selenuim code
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,500)"); // for the window 
		js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000"); // based on DOM and for table only scroll inside  it 
		List<WebElement>  values = driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)")); // td : table data cell , th : table header
		
		int sum = 0;
		for(WebElement value : values)
		{
			sum += Integer.parseInt(value.getText());
		}
		System.out.println(sum);
		// use debugging here
		// driver.findElement(By.cssSelector(".totalAmount")).getText(); // add it as Expression
		int total = Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim()); // from debugging 
		
		Assert.assertEquals(sum,total);
	}

}
