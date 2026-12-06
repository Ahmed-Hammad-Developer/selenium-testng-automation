package SelenuimLocators;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


public class Locators2 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/locatorspractice";
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		String name = "Ahmed Khaled Hammad";
		String password = getPassword(driver);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		driver.get(url);
		driver.findElement(By.id("inputUsername")).sendKeys(name);
		driver.findElement(By.name("inputPassword")).sendKeys(password); //with correct password
		driver.findElement(By.className("signInBtn")).click();
		Thread.sleep(2000); //wait until the login occurred and finished the loading of the second page.
		String msg = driver.findElement(By.tagName("p")).getText();
		System.out.println(msg);
		Assert.assertEquals(msg, "You are successfully logged in.");
		Assert.assertEquals(driver.findElement(By.cssSelector("div[class='login-container'] h2")).getText(),"Hello "+ name + ",");
		driver.findElement(By.xpath("//*[text()='Log Out']")).click(); // or //button[text()='Log Out']"
		driver.quit();		
		
	}
	
	public static String getPassword(WebDriver driver) throws InterruptedException
	{
		driver.get("https://rahulshettyacademy.com/locatorspractice");
		driver.findElement(By.linkText("Forgot your password?")).click();
		Thread.sleep(1000); // not recommended and we will replace it with explicit wait
		driver.findElement(By.cssSelector(".reset-pwd-btn")).click(); // for the first tag name here . ,Error: element click intercepted: Element <button class="reset-pwd-btn">.
		/* to solve this issue note there is one sliding page , no url changed , so this mean single page application 
		 * so all angular , react , view.js all frameworks, now providing single page application
		 * and selenuim so fast so give 1 sec wait to give the app to fully slide to anther page use Thread.sleep(1000); above
		 * Note: Interview Qestion: when you see that element intercepted -> in sigle web application during the sliding and we need to add enough time to ensure the fully slide 
		 * when the application in changing state from one view to anther, you might run into that interception error
		 * and at that time you have to wait until that view gets stable.
		 * */
		String pwd = driver.findElement(By.cssSelector("form p")).getText();
		System.out.println(pwd);  // by parent child relation in css
		String[] arrStr= pwd.split("'"); // split it by ' 
		// 0th index -? please use temporary password
		// 1st index -? rahulshettyacademy' to login
		String[] arrStr1 = arrStr[1].split("'");
		return arrStr1[0];
		
	}

}
