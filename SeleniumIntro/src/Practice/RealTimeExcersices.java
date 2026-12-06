package Practice;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

/*Interview Question: what is the special you have done in your automation.
 * or may be , what is the special you did compared to others.
 * or how did you bring any optimization which got appreciated by your team.
 * 
 * 
 * Ans: we have some 30 links and we have to validate all 30 links so you have a script where we have to click each and every link and come back and again
 * then click like that , we used to take 5 minutes but thereafter I brought some concepts like this and everything is opening in separate tabs
 * on one single shot and that gradually decreased time from 5 mins to one mins 
 * */
public class RealTimeExcersices {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		//Interview Question: 1. Give me the count of links on the page. //2. Count of footer section-
		String url = "https://rahulshettyacademy.com/AutomationPractice";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		System.out.println(driver.findElements(By.tagName("a")).size()); // in all page
		// sub set from the main driver
		WebElement footerdriver=driver.findElement(By.id("gf-BIG"));// Limiting webdriver scope where i need to get the all links in footer section.
		System.out.println(footerdriver.findElements(By.tagName("a")).size());
		//3- I need to get the links that exist in the first column section on webpage
		WebElement coloumndriver=footerdriver.findElement(By.xpath("//table/tbody/tr/td[1]/ul"));
		System.out.println(coloumndriver.findElements(By.tagName("a")).size());
		//4- click on each link in the coloumn and check if the pages are opening-
		for(int i=1;i<coloumndriver.findElements(By.tagName("a")).size();i++) // I will start from  the second link
		{
			// coloumndriver.findElements(By.tagName("a")).get(i).click(); will not work becoasue in the second iteration you need to back to the main context again for the second link 
			String clickonlinkTab=Keys.chord(Keys.CONTROL,Keys.ENTER); // to open the new tap and still exist in the same tap for selenuim 
			coloumndriver.findElements(By.tagName("a")).get(i).sendKeys(clickonlinkTab);
			Thread.sleep(5000L);
		}// opens all the tabs
		Set<String> abc=driver.getWindowHandles();//4
		Iterator<String> it=abc.iterator();
		while(it.hasNext())
		{
		   driver.switchTo().window(it.next()); //it.next give you the window id.
		   System.out.println(driver.getTitle());
		}
	}

}
