package SelenuimSynchronization;

import java.time.Duration;
import java.util.Arrays;
import java.util.List;
import java.util.function.Function;

import org.openqa.selenium.By;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TimeSynchronization {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		/*
		 * ***************************************************** Synchronization in
		 * Selenuim *************************************************************** -
		 * Implicit Wait : you define global time wait , wait for some n numbers of
		 * seconds before you throw exception. so you till selenium whenever you click
		 * on something and didn't find it please wait for a few seconds it will be
		 * exist for entire test case till the object is killed. simply it will wait for
		 * specific n numbers of seconds before it fails. it will not wait for the whole
		 * seconds if the load page is displayed before the defined timeout. t means it
		 * will keep on listining to the dom [Document object model] the maximum timeout
		 * is the defined one whatever you write it applied globally used to make sure
		 * the loading time match with our web standared so we don't need to make it
		 * bigger value 15 sec because this will increase the execution time in case of
		 * the loading time in our req. mentioned the loading time should be less or
		 * equal 5 sec. Adv/pros: the code looks simple and stright forwoard and
		 * optimized -> readable code disAdv/cons : some performance issue not be
		 * noticed for example the login btn should load after 2 sec if take more than
		 * this this means performance issue.
		 * 
		 * - Explicit Wait - we use it if we target specific scenario - not applied
		 * globally it targets specific elements. 15 Sec due to the huge result return
		 * from the backend : - Example specific to all loaction hotel search at America
		 * Adv/pros: Wait is applied only at targetted elements.So no performance issues
		 * Cons: more code
		 * 
		 * Q) what is the implicit and explicit wait in selenuim ? the implicit and
		 * explicit combination of these both is an ideal solution to achieve
		 * synchronization successfully. Ex working in a project where there are
		 * thousands of test cases, then they will understand why the implicit wait is
		 * also the most Importent it was easy to write a blog with some 20 lines by
		 * publishing a simple 10 lines of code saying get rid of implicit wait, it's
		 * better to use the explicit wait but come and start a project and do thousands
		 * of test cases , develop huge framework and then you will understand the
		 * importance of implicit
		 * 
		 * - Fluent Wait: anther explicit wait mechanism - Explicit wait can be achived
		 * in 2 ways: 1) WebDriverWait , 2)FluentWait How different it's from WebDriver
		 * Wait? Fluent wait finds the web element repeatedly at regular intervals of
		 * time until the timeout or till the object gets found. 10se , polling every 2
		 * sec Unlike WebDriver wait , we need to build customized wait methods based on
		 * condition and monitore the DOM contionously both WebDriverWait and FluentWait 2 different
		 * classes Implemented wait interface.
		 * ################################################# Very Importent
		 * ########################################################## Example
		 * at:Ecommerce where after submitting , the loading icon give you after 5 sec
		 * "your card is acepted", the loading still running and after anther 5 sec
		 * "your order is being processes" the last 5 sec at t =15 sec give you
		 * "Processed-Confirmation" and catch this to go to the next if you that by
		 * WebDriverWait it will think that the first message Done and will execute the
		 * next ? - 
		 * 
		 * Thread.sleep : it's part of java not part of selenuim and it will
		 * hold the program for n sec., it will not listen to DOM.
		 * 
		 * Entered form and select movie/flight then you press enter , the web will take
		 * time to lad or search So whenever you click on search then page loads, and
		 * after the page loads , you want to click on the first result which it
		 * displayed So in 99.99 cases it will load for a few seconds so in the code you
		 * need to wait like the user until the load is finished so we need to tell to
		 * selenuim load until the page is loaded
		 */

		String url = "https://rahulshettyacademy.com/seleniumPractise/";
		String[] itemsNeeded = { "Cucumber", "Brocolli", "Apple" };
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value
		WebDriver driver = new ChromeDriver(); // you can replace here Edge , fireFox
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); // defined it globally so this will be applied
																			// for each and every line of this test
		driver.get(url);
		Thread.sleep(3000); // to give sometime until the products are loaded
		addItems(driver, itemsNeeded);
		driver.findElement(By.cssSelector("img[alt='Cart']")).click();
		driver.findElement(By.xpath("//button[text()='PROCEED TO CHECKOUT']")).click(); // as text attribute
		driver.findElement(By.cssSelector("input.promoCode")).sendKeys("rahulshettyacademy");
		driver.findElement(By.cssSelector("button.promoBtn")).click();

		// explicit wait
		WebDriverWait w = new WebDriverWait(driver, Duration.ofSeconds(5));
		w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("span.promoInfo")));
		System.out.println(driver.findElement(By.cssSelector("span.promoInfo")).getText());
		
		/*######################################### fluent wait Example ###############################################*/
		driver.get("https://the-internet.herokuapp.com/dynamic_loading/1");  
		driver.findElement(By.cssSelector("[id='start'] button")).click();
        Wait<WebDriver> wait = new FluentWait<WebDriver>(driver).withTimeout(Duration.ofSeconds(30)).pollingEvery(Duration.ofSeconds(3)).ignoring(NoSuchElementException.class);
        WebElement foo = wait.until(new Function<WebDriver, WebElement>() { //wait until specific element is displayed
        public WebElement apply(WebDriver driver) // here we need to customized the visibilityOfElementMethod
        {   
        	System.out.println(driver.findElement(By.cssSelector("[id='finish'] h4")).isDisplayed());
        	if (driver.findElement(By.cssSelector("[id='finish'] h4")).isDisplayed())   
        	{                    
        		return driver.findElement(By.cssSelector("[id='finish'] h4"));
        	} 
        	else
        	{
        		return null;
        	}   
        }
        });
        System.out.println(driver.findElement(By.cssSelector("[id='finish'] h4")).getText());

	}

	public static void addItems(WebDriver driver,String[] itemsNeeded) // we called it as utility
	{
		List<WebElement> products=driver.findElements(By.cssSelector("h4.product-name"));
		
//		for(int  i = 0 ; i < products.size() ; i++)
//		{
//			String name = products.get(i).getText();
//			if(name.contains("Cucumber"))
//			{
//				// click on Add to cart
//				driver.findElements(By.xpath("//button[text()]='ADD To CART']")).get(i).click(); // click on the current product 
//				break;
//			}
//		}
		
	
		for(int  i = 0 ,  j = 0; i < products.size() ; i++ )
		{
			// check whether name you extracted is present in arrayList or not 
			// convert array into arrayList for easy search 
			List<String> itemsNeededList = Arrays.asList(itemsNeeded) ;
			String name = products.get(i).getText();
			// format it to get actual vegetable name. Brocolli - 1 kg
			String[] splitedName= name.split("-");
			name = splitedName[0].trim(); //remove the weight space
			System.out.println(name);
			if(itemsNeededList.contains(name))
			{
				System.out.println("######################## Sleected Item is " + name );

				// click on Add to cart
				// driver.findElements(By.xpath("//button[text()='ADD TO CART']")).get(i).click(); // click on the current product  but notice that once you click the ADD TO CART changed to
				// Added that is the reason everyone says that don't depend upon text when you want to build locators, where text can change any time 
				// if was a dynamic text so make sure always that the text is static if you had to use it
				driver.findElements(By.xpath("//div[@class='product-action']/button")).get(i).click();  // this will not change
				j++;
				if(j>=itemsNeeded.length) // to make you script more generic
				{
					break; 
				}
				// break; you can not use the break concept here when you are going with multiple values in the array.
			}
		}
 
	}

}
