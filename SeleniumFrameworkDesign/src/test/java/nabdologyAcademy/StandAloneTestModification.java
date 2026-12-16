package nabdologyAcademy;
import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import nabdologyAcademy.TestComponents.BaseTest;
import nabdologyAcademy.pageobjects.CartPage;
import nabdologyAcademy.pageobjects.CheckoutPage;
import nabdologyAcademy.pageobjects.ConfirmationPage;
import nabdologyAcademy.pageobjects.LandingPage;
import nabdologyAcademy.pageobjects.OrderPage;
import nabdologyAcademy.pageobjects.ProductCatalogue;
import nabdologyAcademy.pageobjects.RegistrationPage;

/*
 * Test Strategy 
 * When you are going to design framework you need to setup 
 * this meeting internally within you on deciding how to write 
 * tests in different files, How to segregate them and aggregate them
 * and what is our definition of done in bringing this test cases
 * 
 * 
 * 
 * Interview Question:
 * Explain step by step How you are driving the data from the external files and utilizing testng data provider 
 * as an integration to implement parameterization data driven testing in your framework
 * 
 * 
 * we use ngrok to map the local ip to public ip for ci/cd setup
 * 
 * */


// To Integrate with jenkins -> $ java -jar jenkins.war -httpPort=9090
/** Data-driven purchase tests and an order-history check using the shared fixture. */
public class StandAloneTestModification extends BaseTest {

	String productName = "ZARA COAT 3";

	/** Exercises registration navigation, login, cart, checkout, and confirmation. */
	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(HashMap<String,String> input) throws InterruptedException, IOException
	{
		RegistrationPage registrationPage = new RegistrationPage(driver);
		registrationPage.goTo();
		String email = "testuser" + System.currentTimeMillis() + "@example.com";
		registrationPage.registerApplication("Test", "User", email, "1234567890", "Engineer",
				"Male", "Test@123", "Test@123");

	//	WebDriverManager.chromedriver().setup();
	//	ChromeDriver driver = new ChromeDriver();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	driver.manage().window().maximize();
	//	driver.get("https://rahulshettyacademy.com/client");
	//	LandingPage landingPage = new LandingPage(driver);
	//	landingPage.goTo();
	//	LandingPage landingPage = launchApp();
		landingPage.goTo();
	    ProductCatalogue productCatalogue = landingPage.loginApplication(input.get("email"),input.get("password"));
	    List<WebElement> products= productCatalogue.getProductList();
	    productCatalogue.addProductToCart(input.get("prodName"));
	    // productCatalogue.goToCartPage();
	    // CartPage cartPage = new CartPage(driver);
	    CartPage cartPage = productCatalogue.goToCartPage();
	    Boolean match = cartPage.VerifyProductDisplay(input.get("prodName"));
	    Assert.assertTrue(match, "Product not found in cart: " + input.get("prodName"));
	    
	    CheckoutPage checkoutPage=  cartPage.goToCheckout();
	    checkoutPage.selectCountry("india");
	    ConfirmationPage  confirmationPage = checkoutPage.submitOrder();
	    String confirmMsg = confirmationPage.getConfirmationMessage();
	    Assert.assertTrue(confirmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();
	}
	
	// to verify ZARA COAT 3 is displaying in orders page
	/** Confirms the purchased product appears in the account's order history. */
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderHistoryTest() throws InterruptedException, IOException
	{
		// "ZARA COAT 3" 

	    ProductCatalogue productCatalogue = landingPage.loginApplication("aly.developer99@gmail.com","CT@Ham2027" );
	    OrderPage ordersPage = productCatalogue.goToOrdersPage();
	    Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
	}
	
	//Extent Reports -
	
	/** Loads purchase cases from PurchaseOrder.json for TestNG parameterization. */
	@DataProvider
	public Object[][] getData() throws IOException
	{
	    List<HashMap<String, String>> data = getJsonDataToMap(
	            System.getProperty("user.dir") + "//src//test//java//nabdologyAcademy//data//PurchaseOrder.json");
	    return new Object[][] { { data.get(1) }, { data.get(0) } };
	}

//	@DataProvider
//	public Object[][] getData() // to return any type of data int , string , ....
//	{
//		HashMap<String,String> map = new HashMap<String,String>();
//		map.put("email","anshika@gmail.com");
//		map.put("password","Iamking@000");
//		map.put("prodName","ZARA COAT 3");
//		
//		HashMap<String,String> map2 = new HashMap<String,String>();
//		map2.put("email","shetty@gmail.com");
//		map2.put("password","Iamking@000");
//		map2.put("prodName","ADIDAS ORIGINAL");
//		return new Object[][]  {{map},{map2}}; // 2D array of Objects
//	}
}