package SelenuimLocators;

import org.openqa.selenium.chrome.ChromeDriver;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class Locators {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/locatorspractice";
		WebDriver driver = new ChromeDriver();
		openBorowser(url);
		driver.get(url);
		driver.findElement(By.id("inputUsername")).sendKeys("Ahmed Khaled Hammad");
		driver.findElement(By.name("inputPassword")).sendKeys("hello123");
		driver.findElement(By.className("signInBtn")).click();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		System.out.println(driver.findElement(By.cssSelector("p.error")).getText()); // it will be fail due timeout issue , you need to wait, where selenuim is very fast try to get the text immediately 
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000); // not recommended and we will replace it with explicit wait
		driver.findElement(By.xpath("//input[@placeholder='Name']")).sendKeys("Ahemd"); // xpath
		driver.findElement(By.cssSelector("input[placeholder='Email']")).sendKeys("Ahmed@gmail.com"); // CssSelector
		driver.findElement(By.xpath("//input[@type='text'][2]")).clear(); // CssSelector
		driver.findElement(By.cssSelector("input[type='text']:nth-child(3)")).sendKeys("Hammad@gmail.com"); // xpath but has multiple type attribute , in css -> input[type='text']:nth-child(3) why 3 because the css may be find hidden attribute for type but the xpath ignore the hidden attribute
		driver.findElement(By.xpath("//form/input[3]")).sendKeys("01235479565"); // by parent child relation in xpath
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click(); // for the first tag name here . ,Error: element click intercepted: Element <button class="reset-pwd-btn">.
		/* to solve this issue note there is one sliding page , no url changed , so this mean single page application 
		 * so all angular , react , view.js all frameworks, now providing single page application
		 * and selenuim so fast so give 1 sec wait to give the app to fully slide to anther page use Thread.sleep(1000); above
		 * Note: Interview Qestion: when you see that element intercepted -> in sigle web application during the sliding and we need to add enough time to ensure the fully slide 
		 * when the application in changing state from one view to anther, you might run into that interception error
		 * and at that time you have to wait until that view gets stable.
		 * */
		System.out.println(driver.findElement(By.cssSelector("form p")).getText());  // by parent child relation in css
		driver.findElement(By.xpath("//div[@class='forgot-pwd-btn-conainer']/button[1]")).click();
		Thread.sleep(1000); // not recommended and we will replace it with explicit wait
		driver.findElement(By.cssSelector("#inputUsername")).sendKeys("Aly"); // CssSelector for id -> #ID
		driver.findElement(By.cssSelector("input[type*='pass']")).sendKeys("rahulshettyacademy"); // css reqular expression for dynamic allocator by using partial attribute
		driver.findElement(By.id("chkboxOne")).click();
		driver.findElement(By.xpath("//button[contains(@class,'submit')]")).click(); // by reqular expression  in xpath by using contains , note we can use this also //button[@class='submit signInBtn'] 
		



		closeBrowser();
		

	}
	
	// In Java, all methods must be declared inside a class body.
	public static void closeBrowser(){
			System.out.println("Close the Borwser");
	}
	
	public static void openBorowser(String url){   
		System.out.println("Open the Borwser for " + url  );
	}
}






