package nabdologyAcademy;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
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

/*
 * Test Strategy 
 * When you are going to design framework you need to setup 
 * this meeting internally within you on deciding how to write 
 * tests in different files, How to segregate them and aggregate them
 * and what is our definition of done in bringing this test cases
 * */
public class StandAloneTestModification extends BaseTest {

	String productName = "ZARA COAT 3";

	@Test(dataProvider="getData",groups= {"Purchase"})
	public void submitOrder(String email , String password , String prodName) throws InterruptedException, IOException
	{
	//	WebDriverManager.chromedriver().setup();
	//	ChromeDriver driver = new ChromeDriver();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	driver.manage().window().maximize();
	//	driver.get("https://rahulshettyacademy.com/client");
	//	LandingPage landingPage = new LandingPage(driver);
	//	landingPage.goTo();
	//	LandingPage landingPage = launchApp();
		
	    ProductCatalogue productCatalogue = landingPage.loginApplication(email,password);
	    List<WebElement> products= productCatalogue.getProductList();
	    productCatalogue.addProductToCart(prodName);
	    // productCatalogue.goToCartPage();
	    // CartPage cartPage = new CartPage(driver);
	    CartPage cartPage = productCatalogue.goToCartPage();
	    Boolean match = cartPage.VerifyProductDisplay(prodName);
	    Assert.assertTrue(match);
	    
	    CheckoutPage checkoutPage=  cartPage.goToCheckout();
	    checkoutPage.selectCountry("india");
	    ConfirmationPage  confirmationPage = checkoutPage.submitOrder();
	    String confirmMsg = confirmationPage.getConfirmationMessage();
	    Assert.assertTrue(confirmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		//driver.close();
	}
	
	// to verify ZARA COAT 3 is displaying in orders page
	@Test(dependsOnMethods= {"submitOrder"})
	public void orderHistoryTest() throws InterruptedException, IOException
	{
		// "ZARA COAT 3" 

	    ProductCatalogue productCatalogue = landingPage.loginApplication("anshika@gmail.com","Iamking@000" );
	    OrderPage ordersPage = productCatalogue.goToOrdersPage();
	    Assert.assertTrue(ordersPage.VerifyOrderDisplay(productName));
	}
	
	@DataProvider
	public Object[][] getData() // to return any type of data int , string , ....
	{
		return new Object[][]  {{"anshika@gmail.com","Iamking@000","ZARA COAT 3"},{"shetty@gmail.com","Iamking@000","ADIDAS ORIGINAL"}}; // 2D array of Objects
	}
}