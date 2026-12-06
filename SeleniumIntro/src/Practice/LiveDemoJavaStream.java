package Practice;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class LiveDemoJavaStream {

	public static void main(String[] args) {
			// TODO Auto-generated method stub
			String url = "https://rahulshettyacademy.com/greenkart/#/offers";
			// selenuim manager is off
			System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
			WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
			driver.manage().window().maximize();
			driver.get(url);
			// click on column
			driver.findElement(By.xpath("//tr/th[1]")).click();
			// capture all webelements into list
			List<WebElement> elementsList = driver.findElements(By.xpath("//tr/td[1]"));
			// capture text of all webelements into new(original) list
			List<String> originalList = elementsList.stream().map(s -> s.getText()).collect(Collectors.toList());
			// sort on the original list of step 3 -> sorted list
			List<String> sortedList = originalList.stream().sorted().collect(Collectors.toList());

			// compare original list vs sorted list
			Assert.assertTrue(originalList.equals(sortedList));
			List<String> price;
			// scan the name column with getText ->Beans->print the price of the Rice
			do
			{    // to handle the pagination in web tables where maay be the item that you search on it not exist in the first page and you need to go to the second page
				List<WebElement> rows = driver.findElements(By.xpath("//tr/td[1]"));
				price = rows.stream().filter(s -> s.getText().contains("Rice")) // start with Beans first
				.map(s -> getPriceVeggie(s)).collect(Collectors.toList());
				price.forEach(a -> System.out.println(a));
				if(price.size()<1) //not found in the first page
				{
					driver.findElement(By.cssSelector("[aria-label='Next']")).click();
				}
			}while(price.size()<1);
//			
	}
	private static String getPriceVeggie(WebElement s) {
	// TODO Auto-generated method stub
	String pricevalue = s.findElement(By.xpath("following-sibling::td[1]")).getText(); // //tr/td[1]/following-sibling::td[1]
	return pricevalue;
	}

}
