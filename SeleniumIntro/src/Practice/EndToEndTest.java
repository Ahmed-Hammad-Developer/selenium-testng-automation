package Practice;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class EndToEndTest {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		String url = "https://rahulshettyacademy.com/dropdownsPractise/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value
		WebDriver driver = new ChromeDriver(); // you can replace here Edge , fireFox
		driver.get(url);
		// NB:; Q) How you can confirm something is enabled or disabled with you actions
		// on webBrowser??.
		driver.findElement(By.id("ctl00_mainContent_rbtnl_Trip_0")).click();
		driver.findElement(By.id("ctl00_mainContent_ddl_originStation1_CTXT")).click();
		driver.findElement(By.xpath("//a[@value='DEL']")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//div[@id='glsctl00_mainContent_ddl_destinationStation1_CTNR'] //a[@value='MAA']"))
				.click();
		driver.findElement(By.cssSelector(
				".ui-datepicker.ui-widget.ui-widget-content.ui-helper-clearfix.ui-corner-all.ui-datepicker-multi.ui-datepicker-multi-2"))
				.click(); // select the calendar
		if (driver.findElement(By.id("Div1")).getAttribute("style").contains("0.5")) // it disabled
		{
			System.out.println("its disabled");
			Assert.assertTrue(true);
		} else {
			Assert.assertTrue(false);
		}

		driver.findElement(By.cssSelector("input[id*='SeniorCitizenDiscount']")).click();
		driver.findElement(By.id("divpaxinfo")).click();
		Thread.sleep(2000L);
		for (int i = 1; i < 5; i++)

		{
			driver.findElement(By.id("hrefIncAdt")).click();
		}

		driver.findElement(By.id("btnclosepaxoption")).click();
		Assert.assertEquals(driver.findElement(By.id("divpaxinfo")).getText(), "5 Adult");
		System.out.println(driver.findElement(By.id("divpaxinfo")).getText());
		// driver.findElement(By.cssSelector("#ctl00_mainContent_btn_FindFlights")).click();
		driver.findElement(By.cssSelector("input[value='Search']")).click();
		// driver.findElement(By.xpath("//input[@value='Search']")).click();
		// driver.findElement(By.name("ctl00$mainContent$btn_FindFlights")).click();
	}
	/*
	 * Identify the method used in Selenium WebDriver to verify the presence of a
	 * web element within the web page. sol: -> isDisplayed()
	 * 
	 * In order to identify static dropdowns, what class and methods are used in
	 * Selenium Web Driver? sol: -> class -Select && Method -selectByVisibleText()
	 * 
	 * How do count number of checkboxes on a webpage?
	 * 
	 * sol: ->
	 * driver.findElements(By.cssSelector("input[type='checkbox']")).size());
	 * 
	 * Identify the method used in Selenium WebDriver to get the status of the radio
	 * buttons or checkboxes (selected or not).
	 * 
	 * sol: ->>>>>>> isSelected()
	 * 
	 * Identify the method used in Selenium WebDriver to verify the presence of a
	 * web element within the web page.
	 * 
	 * sol -> isDispalyed()
	 * 
	 * 
	 * Ctrl + shift +f ->>>>>>>>>> to formate the code in eclipse
	 * 
	 * Naming Conventions indefining class , variable and methods name //camelCase
	 * 
	 * How to debug the code in Eclips? step into , step over , breakpoint , resume , check the variable , ... 
	 * 
	 * 
	 */

}
