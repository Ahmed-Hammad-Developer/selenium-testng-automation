package AJaxCalls;

import java.time.Duration;
import java.util.concurrent.ConcurrentHashMap.KeySetView;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class ActionsAndFrams {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/* Actions:
		 * How to MouseOver on object with Selenium?   
		 * Performing Mouse and keyboard interactions with Selenium   
		 * Context click on element   
		 * Double click on element   
		 * Drag and dropping the element   
		 * 
		 * Frames:
		 * What are Frames?   
		 * How to Identify Frames in application?   
		 * How to handle frames?   
		 * Best Practises when working with Frames application   
		 * 
		 * Q) Which class is responsible for the performing mouse and keyboard interactions with Selenium?
		 *  Actions
		 *  
		 * Q) How to perform right click with the help of actions class in Selenium?
		 * a.moveToElement(move).contextClick().build().perform(); // right click then build the action and execute it [composition action]
		 * 
		 * Q) How to enter text ‘Hello’ in capital letters help of actions class in Selenium?
		 * 
		 * Q)Which method is used to store multiple child windows in Selenium?
		 * 
		 * 
		 * Q) How to navigate to the parent window when there are multiple windows?
		 * 
		 * Q) How can we identify frames in Selenium? 
		 * by its index , by its id , by its webelement
		 * 
		 * Q)Name the Java collection framework used to store window ids.
		 * 
		 * Set
		 * */
		String url = "https://www.amazon.com/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(3)); // defined it globally so this will be applied
		Actions a = new Actions(driver);
		WebElement move = driver.findElement(By.cssSelector("a[data-csa-c-slot-id='nav-link-accountList']"));
		// hold the shift key to write the in upper case
		a.moveToElement(driver.findElement(By.id("twotabsearchtextbox"))).click().keyDown(Keys.SHIFT).sendKeys("hello").doubleClick().build().perform(); 
		//Move to specific Element 
		a.moveToElement(move).contextClick().build().perform(); // right click then build the action and execute it [composition action]
	
		a.moveToElement(move).clickAndHold();
		driver.get("https://jqueryui.com/droppable/");
		// driver.switchTo().frame(1); //  not recommended may be the developer tomorrow add new frame
		int framNum= driver.findElements(By.tagName("iframe")).size();
		System.out.println(framNum);
		//driver.findElement(By.id("draggable")).click(); // give you error because it's frame , you need to switch to frame first
//		if(framNum == 1)
//		{
//			// switch to frame by index 
//			driver.switchTo().frame(framNum-1); // Note: frames start from index 0
//		}
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
		driver.findElement(By.id("draggable")).click();
		Actions action = new Actions(driver);
		WebElement source = driver.findElement(By.id("draggable"));
		WebElement target = driver.findElement(By.id("droppable"));

		action.dragAndDrop(source, target).build().perform();
		// driver back to the default context or window again outside the frame
		driver.switchTo().defaultContent();		
		
		
	}

}
