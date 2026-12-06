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
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;
import nabdologyAcademy.TestComponents.BaseTest;
import nabdologyAcademy.pageobjects.CartPage;
import nabdologyAcademy.pageobjects.CheckoutPage;
import nabdologyAcademy.pageobjects.ConfirmationPage;
import nabdologyAcademy.pageobjects.LandingPage;
import nabdologyAcademy.pageobjects.ProductCatalogue;

public class StandAloneTestModification extends BaseTest {


	@Test
	public void submitOrder() throws InterruptedException, IOException
	{
		String productName = "ZARA COAT 3";
	//	WebDriverManager.chromedriver().setup();
	//	ChromeDriver driver = new ChromeDriver();
	//	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	//	driver.manage().window().maximize();
	//	driver.get("https://rahulshettyacademy.com/client");
	//	LandingPage landingPage = new LandingPage(driver);
	//	landingPage.goTo();
		LandingPage landingPage = launchApp();
		landingPage.loginApplication("anshika@gmail.com","Iamking@000" );
	    ProductCatalogue productCatalogue = new ProductCatalogue(driver);
	    List<WebElement> products= productCatalogue.getProductList();
	    productCatalogue.addProductToCart(productName);
	    // productCatalogue.goToCartPage();
	    // CartPage cartPage = new CartPage(driver);
	    CartPage cartPage = productCatalogue.goToCartPage();
	    Boolean match = cartPage.VerifyProductDisplay(productName);
	    Assert.assertTrue(match);
	    
	    CheckoutPage checkoutPage=  cartPage.goToCheckout();
	    checkoutPage.selectCountry("india");
	    ConfirmationPage  confirmationPage = checkoutPage.submitOrder();
	    String confirmMsg = confirmationPage.getConfirmationMessage();
	    Assert.assertTrue(confirmMsg.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
		driver.close();
	}

}