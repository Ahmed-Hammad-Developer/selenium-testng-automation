package nabdologyAcademy.resources;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

/** Builds the ExtentReports instance and configures its HTML output location. */
public class ExtentReporterNG {

	/** Creates and configures the shared ExtentReports object used by listeners. */
	public static ExtentReports getReportObject() // to access the method without even declaring object of this class
	{
	    String path = System.getProperty("user.dir") + "//reports//index.html";
	    ExtentSparkReporter reporter = new ExtentSparkReporter(path);
	    reporter.config().setReportName("Web Automation Results");
	    reporter.config().setDocumentTitle("Test Results");

	    ExtentReports extent = new ExtentReports();
	    extent.attachReporter(reporter);
	    extent.setSystemInfo("Tester", "Rahul Shetty");
	    return extent;
	}
}
