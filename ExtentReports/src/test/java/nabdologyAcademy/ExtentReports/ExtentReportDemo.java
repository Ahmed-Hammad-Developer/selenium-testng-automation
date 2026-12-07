package nabdologyAcademy.ExtentReports;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/*
 * What are Extent Reports: HTML reporting library for Selenium/TestNG that generates interactive dashboards with logs, charts, and screenshots.
 * 
 * Single standalone test: Configure ExtentSparkReporter + ExtentReports, call createTest(...) for a test, and call extent.flush() 
 * at the end to write the report.
 * 
 * Parallel execution: Wrap ExtentTest in ThreadLocal<ExtentTest> so each parallel thread gets its own isolated 
 * report entry without overwriting logs.
 * 
 * Screenshots on failure via TestNG Listener: Implement ITestListener—in onTestFailure, 
 * log the throwable, grab driver via reflection, capture/attach the screenshot (addScreenCaptureFromPath),
 * and call extent.flush() in onFinish.
 * 
 * */





public class ExtentReportDemo {

	ExtentReports extent;
	@BeforeTest
	public void config()
	{
	    // ExtentReports , ExtentSparkReporter
	    String path = System.getProperty("user.dir") + "\\reports\\index.html";
	    ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	    reporter.config().setReportName("Web Automation Results");
	    reporter.config().setDocumentTitle("Test Results");

	    extent = new ExtentReports();
	    extent.attachReporter(reporter);
	    extent.setSystemInfo("Tester", "Rahul Shetty");
	}
	
	@Test
	public void initialDemo()
	{
		ExtentTest test = extent.createTest("initial Demo");
		String url = "https://rahulshettyacademy.com/";
		// selenuim manager is off
		System.setProperty("webdriver.chrome.driver",
				"C:/Users/ahmed/Documents/My_Tools/chromedriver-win64/chromedriver.exe"); // key and value
		WebDriver driver = new ChromeDriver(); // you can replace here Edge , fireFox
		driver.get(url);
		System.out.println(driver.getTitle());
		driver.close();
		test.fail("Result do not Match");
		extent.flush();
	}
}
