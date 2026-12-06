package nabdologyAcademy.TestComponents;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import io.github.bonigarcia.wdm.WebDriverManager;
import nabdologyAcademy.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;
	public WebDriver intializeDriver() throws IOException
	{
		// properties class
		
		Properties prop = new Properties();
		//FileInputStream fis = new FileInputStream("C:\\Users\\ahmed\\Documents\\00-EmbeddedSystem\\15-Testing\\AutomationTestingByRahul\\01_EclipseWorkSpace\\SeleniumFrameworkDesign\\src\\main\\java\\nabdologyAcademy\\resources\\GlobalData.properties");
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\nabdologyAcademy\\resources\\GlobalData.properties");
		// System.getProperty("user.dir") -> get the project dir dynamically so you don't provide the static path 
		prop.load(fis);
		String browserName = prop.getProperty("browser");
		
		if(browserName.equalsIgnoreCase("chrome"))
		{
			//Chrome setup
			WebDriverManager.chromedriver().setup();
			//ChromeDriver driver = new ChromeDriver();
			driver = new ChromeDriver();
		}
		else if(browserName.equalsIgnoreCase("firfox"))
		{
			//fireFox setup
		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			//edge setup
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		return driver ; 
	}
	
	
	@BeforeMethod(alwaysRun=true)  //to run it with any group to be generic for any group
	public LandingPage launchApp() throws IOException
	{
		 driver = intializeDriver();
		 landingPage = new LandingPage(driver);
		 landingPage.goTo();
		 return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	public void teaarDown()
	{
		driver.close();
	}
}

