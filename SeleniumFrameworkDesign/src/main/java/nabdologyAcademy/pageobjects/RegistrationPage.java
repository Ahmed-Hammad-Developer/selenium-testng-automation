package nabdologyAcademy.pageobjects;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import nabdologyAcademy.AbstractComponents.AbstractComponent;

/** Page object for creating an account through the client registration form. */
public class RegistrationPage extends AbstractComponent {

	WebDriver driver;

	@FindBy(id = "firstName")
	WebElement firstName;

	@FindBy(id = "lastName")
	WebElement lastName;

	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userMobile")
	WebElement userMobile;

	@FindBy(css = "select[formcontrolname='occupation']")
	WebElement occupation;

	@FindBy(css = "input[formcontrolname='gender']")
	List<WebElement> genders;

	@FindBy(id = "userPassword")
	WebElement password;

	@FindBy(id = "confirmPassword")
	WebElement confirmPassword;

	@FindBy(css = "input[formcontrolname='required']")
	WebElement ageConfirmation;

	@FindBy(id = "login")
	WebElement registerButton;

	@FindBy(css = "[class*='flyInOut']")
	WebElement errorMessage;

	public RegistrationPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	/**
	 * Completes and submits the registration form.
	 *
	 * @param occupationValue visible occupation option, such as {@code Engineer}
	 * @param genderValue radio option value, either {@code Male} or {@code Female}
	 */
	public void registerApplication(String firstNameValue, String lastNameValue, String email,
			String mobile, String occupationValue, String genderValue, String passwordValue,
			String confirmPasswordValue) {
		firstName.sendKeys(firstNameValue);
		lastName.sendKeys(lastNameValue);
		userEmail.sendKeys(email);
		userMobile.sendKeys(mobile);
		new Select(occupation).selectByVisibleText(occupationValue);
		genders.stream()
				.filter(gender -> gender.getAttribute("value").equalsIgnoreCase(genderValue))
				.findFirst()
				.orElseThrow(() -> new IllegalArgumentException("Unsupported gender: " + genderValue))
				.click();
		password.sendKeys(passwordValue);
		confirmPassword.sendKeys(confirmPasswordValue);
		ageConfirmation.click();
		registerButton.click();
	}

	/** Waits for and returns the registration error message. */
	public String getErrorMessage() {
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}

	/** Navigates directly to the registration form. */
	public void goTo() {
		driver.get("https://rahulshettyacademy.com/client/auth/register");
	}
}
