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
import nabdologyAcademy.TestComponents.Retry;
import nabdologyAcademy.pageobjects.CartPage;
import nabdologyAcademy.pageobjects.CheckoutPage;
import nabdologyAcademy.pageobjects.ConfirmationPage;
import nabdologyAcademy.pageobjects.LandingPage;
import nabdologyAcademy.pageobjects.ProductCatalogue;

/** Negative tests for invalid login credentials and product/cart validation. */
public class ErrorValidations extends BaseTest {


	/** Verifies the application displays its expected message for invalid login. */
	@Test(groups= {"ErrorHandling"},retryAnalyzer=Retry.class)
	public void loginErrorValidation() throws InterruptedException, IOException
	{
		landingPage.loginApplication("anshika@gmail.com","Iamking@00" );
	    Assert.assertEquals("Incorrect email or password.",landingPage.getErrorMessage() ); // enforce the fail to see the screenshot
	}
	
	/** Confirms a different product is not reported as present in the cart. */
	@Test
	public void productErrorValidation() throws InterruptedException, IOException
	{
		String productName = "ZARA COAT 3";
	    ProductCatalogue productCatalogue = landingPage.loginApplication("rahulshetty@gmail.com","Iamking@000" );
	    List<WebElement> products= productCatalogue.getProductList();
	    productCatalogue.addProductToCart(productName);
	    CartPage cartPage = productCatalogue.goToCartPage();
	    Boolean match = cartPage.VerifyProductDisplay("ZARA COAT 333");
	    Assert.assertFalse(match);
	}

}