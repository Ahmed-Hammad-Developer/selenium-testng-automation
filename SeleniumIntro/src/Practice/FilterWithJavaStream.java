package Practice;

import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class FilterWithJavaStream {

//	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/greenkart/#/offers";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver", "C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe");  // key and value 
		WebDriver driver = new ChromeDriver();  // you can replace here Edge , fireFox
		driver.manage().window().maximize();
		driver.get(url);
		driver.findElement(By.id("search-field")).sendKeys("Rice");
        List<WebElement> veggies=driver.findElements(By.xpath("//tr/td[1]")); // get the filtered data
        //1 results
       List<WebElement> filteredList= veggies.stream().filter(veggie->veggie.getText().contains("Rice")).
       collect(Collectors.toList());
       //1 result
       Assert.assertEquals(veggies.size(), filteredList.size());    
	}

}
