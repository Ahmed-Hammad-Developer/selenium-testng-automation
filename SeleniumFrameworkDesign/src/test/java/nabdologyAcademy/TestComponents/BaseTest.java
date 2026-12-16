package nabdologyAcademy.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.apache.commons.io.FileUtils;
import nabdologyAcademy.pageobjects.LandingPage;

/**
 * Shared TestNG fixture for browser setup, application navigation, data loading,
 * screenshots, and browser cleanup.
 */
public class BaseTest {

	public WebDriver driver;
	public LandingPage landingPage;
	/**
	 * Loads the default browser from GlobalData.properties, applies any
	 * {@code -Dbrowser=} override, and creates the matching WebDriver.
	 */
	public WebDriver intializeDriver() throws IOException
	{
		// properties class
		
		Properties prop = new Properties();
		//FileInputStream fis = new FileInputStream("C:\\Users\\ahmed\\Documents\\00-EmbeddedSystem\\15-Testing\\AutomationTestingByRahul\\01_EclipseWorkSpace\\SeleniumFrameworkDesign\\src\\main\\java\\nabdologyAcademy\\resources\\GlobalData.properties");
		FileInputStream fis = new FileInputStream(System.getProperty("user.dir") + "\\src\\main\\java\\nabdologyAcademy\\resources\\GlobalData.properties");
		// System.getProperty("user.dir") -> get the project dir dynamically so you don't provide the static path 
		prop.load(fis);
		
		// read the variable from maven first if not empty -> run from maven cli $ mvn test -PRegression -Dbrowser=firefox
		String browserName = System.getProperty("browser") != null ? System.getProperty("browser") : prop.getProperty("browser");
		if(browserName.contains("chrome")) // maven cli $ mvn test -PRegression -Dbrowser=chromeheadless
		{
			//Chrome setup
			WebDriverManager.chromedriver().setup();
			//ChromeDriver driver = new ChromeDriver();
			/*The "Change your password" popup is blocking Selenium's click on Add To Cart or Cart until it is dismissed , open the browser in guest or icognito*/
			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito"); // or --guest 
			if(browserName.contains("headless"))
			{
				options.addArguments("--headless=new"); // headless mode
				driver = new ChromeDriver(options);
				driver.manage().window().setSize(new Dimension(1440,900)); // help to run in full screen 
			}
			else
			{
				driver = new ChromeDriver(options);
				driver.manage().window().maximize();
			}

		}
		else if(browserName.equalsIgnoreCase("firefox")) //exact match
		{
//			System.setProperty("webdriver.gecko.driver", "C:/Users/ahmed/Documents/My_Tools/geckodriver-v0.37.1-win64/geckodriver.exe");
//			FirefoxOptions options = new FirefoxOptions();
//			options.addArguments("-private");
//			driver = new FirefoxDriver(options);
			WebDriverManager.firefoxdriver().setup();
			//fireFox setup
			FirefoxOptions options = new FirefoxOptions();
			options.addArguments("-private");
			driver = new FirefoxDriver(options);
			driver.manage().window().maximize();

		}
		else if(browserName.equalsIgnoreCase("edge"))
		{
			//edge setup
		}
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		return driver ; 
	}
	
	/** Reads a JSON array of objects into maps for use by TestNG data providers. */
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//read json to string
		String jsonContent = FileUtils.readFileToString(new File(filePath),
				StandardCharsets.UTF_8);

		//String to HashMap- Jackson Databind
		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(jsonContent, new TypeReference<List<HashMap<String, String>>>() {
		});
		return data;
	}
	
	/** Saves a browser screenshot in the project's reports directory. */
	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "//reports//" + testCaseName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
	}
	
	@BeforeMethod(alwaysRun=true)  //to run it with any group to be generic for any group
	/** TestNG setup hook: creates the driver and opens the client login page. */
	public LandingPage launchApp() throws IOException
	{
		 driver = intializeDriver();
		 landingPage = new LandingPage(driver);
		 landingPage.goTo();
		 return landingPage;
	}
	
	@AfterMethod(alwaysRun=true)
	/** TestNG cleanup hook that closes the browser after each test method. */
	public void tearDown()
	{
		driver.close();
	}
	
}
