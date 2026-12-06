package Ecommrece;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.util.Arrays;
import java.util.List;

public class AddingItemIntoCart {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/seleniumPractise/";
		String[] itemsNeeded = {"Cucumber","Brocolli","Apple"};
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.get(url);
		Thread.sleep(3000); // to give sometime until the products are loaded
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
		
		/*Q) everyday new products will be added to amazon marketplace , so whenever they have added new items they want to make sure
		 * if they were able to add to cart or not. so this array that you have you will get from external file. so you will need to separate data from actual test cases
		 * and drive it from anther resource. like TestNG Data provider or Excel 
		 * 
		 * */
	}

}
