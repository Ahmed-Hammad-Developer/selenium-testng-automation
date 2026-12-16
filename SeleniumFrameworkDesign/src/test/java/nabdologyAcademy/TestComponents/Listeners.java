package nabdologyAcademy.TestComponents;



import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import nabdologyAcademy.resources.ExtentReporterNG;

//ITestListener interface which implements testng listeners
/** Connects TestNG lifecycle events to ExtentReports and failure screenshots. */
public class Listeners extends BaseTest implements ITestListener {
	
	  ExtentReports extent = ExtentReporterNG.getReportObject();
	  ExtentTest test ;
	  ThreadLocal<ExtentTest> extentTest = new ThreadLocal<ExtentTest>(); // Thread safe:no matter if you run concurrently each object creation have its own thread so it won't interrupt the other overriding variable
	  /**
	   * Invoked each time before a test will be invoked. The <code>ITestResult</code> is only partially
	   * filled with the references to class, method, start millis and status.
	   *
	   * @param result the partially filled <code>ITestResult</code>
	   * @see ITestResult#STARTED
	   */
	  
	  /* in parallel execution -> test , then overwrite with anther test -> concurrency issue here where multiple tests trying to access one
	   * single variable which is keeping overridden
	   * 
	   * Solution by ThreadLocal in java for thread safe
	   */
	  
	   @Override
	   public void onTestStart(ITestResult result) {
	    // not implemented
		   test = extent.createTest(result.getMethod().getMethodName()); // we want that test method which is being executed , I want tiltle of the method name but not class name to grape the name
		   extentTest.set(test); // assign unique thread id (ErrorValidationTest)->test , in the behind the sense as a map 
	   }

	  /**
	   * Invoked each time a test succeeds.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SUCCESS
	   */
	   @Override
	   public void onTestSuccess(ITestResult result) {
	    // not implemented
		 System.out.println("I successfuly executed Listeners pass code");
		 extentTest.get().log(Status.PASS,"Test Passed");
	  }

	  /**
	   * Invoked each time a test fails.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#FAILURE
	   */
	   @Override
	   public void onTestFailure(ITestResult result) {
	    // not implemented
		// screen shout code 
		// log the response if the API is failed   
		System.out.println("test case faild we will record the issue for " + result.getName());
		extentTest.get().fail(result.getThrowable());
		/*
		 * Note , I can not use the test method to get the driver because fields are associated in class level
		 * but not method level
		 * 
		 * */
		try {
			driver = (WebDriver) result.getTestClass().getRealClass().getField("driver").get(result.getInstance());
//		} catch (IllegalArgumentException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (IllegalAccessException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		} catch (NoSuchFieldException e) {
//			// TODO Auto-generated catch block
//			e.printStackTrace();
//		}
			
//		
		} catch (Exception e1) // Exception is the parent class for any exception so you can delete the rest and use it
		{
			e1.printStackTrace();
		}
		// Screenshot , Attach to report  
		String filePath = null;
		try {
			filePath =  getScreenshot(result.getMethod().getMethodName(),driver);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		extentTest.get().addScreenCaptureFromPath(filePath,result.getMethod().getMethodName());
	  }

	  /**
	   * Invoked each time a test is skipped.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SKIP
	   */
	   @Override
	   public void onTestSkipped(ITestResult result) {
	    // not implemented
	  }

	  /**
	   * Invoked each time a method fails but has been annotated with successPercentage and this failure
	   * still keeps it within the success percentage requested.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   * @see ITestResult#SUCCESS_PERCENTAGE_FAILURE
	   */
	   @Override
	   public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
	    // not implemented
	  }

	  /**
	   * Invoked each time a test fails due to a timeout.
	   *
	   * @param result <code>ITestResult</code> containing information about the run test
	   */
	   @Override
	   public void onTestFailedWithTimeout(ITestResult result) {
	    onTestFailure(result);
	  }

	  /**
	   * Invoked before running all the test methods belonging to the classes inside the &lt;test&gt;
	   * tag and calling all their Configuration methods.
	   *
	   * @param context The test context
	   */
	   @Override
	   public void onStart(ITestContext context) {
	    // not implemented
	  }

	  /**
	   * Invoked after all the test methods belonging to the classes inside the &lt;test&gt; tag have
	   * run and all their Configuration methods have been called.
	   *
	   * @param context The test context
	   */
	   @Override
	   public void onFinish(ITestContext context) {
	    // not implemented
		   extent.flush(); // to finally grape the report and generate it
	  }
}
