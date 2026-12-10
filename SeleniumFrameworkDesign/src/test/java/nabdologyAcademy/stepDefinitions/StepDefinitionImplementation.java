/*
 * you can use Tidy Gherkin Pluggin to generate this code from the .feature file
 * 
 * */
package nabdologyAcademy.stepDefinitions;


import java.io.IOException;
import java.util.List;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import nabdologyAcademy.TestComponents.BaseTest;
import nabdologyAcademy.pageobjects.CartPage;
import nabdologyAcademy.pageobjects.CheckoutPage;
import nabdologyAcademy.pageobjects.ConfirmationPage;
import nabdologyAcademy.pageobjects.LandingPage;
import nabdologyAcademy.pageobjects.ProductCatalogue;

public class StepDefinitionImplementation extends BaseTest {

    public LandingPage landingPage;
    public ProductCatalogue productCatalogue;
    public ConfirmationPage confirmationPage;

    // Matches Line 11: Given I landed on Ecommerce Page
    @Given("I landed on Ecommerce Page")
    public void I_landed_on_Ecommerce_Page() throws IOException {
        landingPage = launchApp();
    }

    // Matches Line 19: Given Logged in with username <name> and password <password>  // ^     +$ -> means the text contains regular Expression like (.+)
    @Given("^Logged in with username (.+) and password (.+)$")
    public void logged_in_with_username_and_password(String username, String password) {
        productCatalogue = landingPage.loginApplication(username, password);
    }

    // Matches Line 21: When I add product <productName> to Cart
    @When("^I add product (.+) to Cart$")
    public void i_add_product_to_cart(String productName) throws InterruptedException {
        List<WebElement> products = productCatalogue.getProductList();
        productCatalogue.addProductToCart(productName); // Fixed: pass productName
    }

    // Matches Line 23: And Checkout <productName> and submit the order
    @When("^Checkout (.+) and submit the order$")
    public void checkout_submit_order(String productName) {
        CartPage cartPage = productCatalogue.goToCartPage();
        Boolean match = cartPage.VerifyProductDisplay(productName);
        Assert.assertTrue(match);
        CheckoutPage checkoutPage = cartPage.goToCheckout();
        checkoutPage.selectCountry("india");
        confirmationPage = checkoutPage.submitOrder();
    }

    // Matches Line 25: Then "THANKYOU FOR THE ORDER." message is displayed on ConfirmationPage
    @Then("{string} message is displayed on ConfirmationPage")
    public void message_displayed_confirmationPage(String string) {
        String confirmMessage = confirmationPage.getConfirmationMessage();
        Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
        driver.close();
    }
    
	 // Regex mapping: '^\"([^\"]*)\" message is displayed$'
	 // - '^' and '$' anchor the start and end of the Gherkin line
	 // - '\"([^\"]*)\"' captures any text inside double quotes ("Incorrect email or password.") into 'strArg1'
	 // (Note: You can also write this cleanly as @Then("{string} message is displayed") using Cucumber Expressions)
	 @Then("^\"([^\"]*)\" message is displayed$")
	 // Receives the captured expected error text ("Incorrect email or password.") as 'strArg1'
	 public void something_message_is_displayed(String strArg1) throws Throwable {
	
	     // Compares expected text ('strArg1') against actual toast message fetched from LandingPage POM
	     Assert.assertEquals(strArg1, landingPage.getErrorMessage());
	
	     // Close the browser window once the negative test assertion passes
	     driver.close();
	 }
}
