package TestngTest;

import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;

/*you can control and trigger the execution by the xml file and that is the heart of the testng framework
 *we need to write consistant name for any methods related to the sameModule for example start with Mobile if all test cases related to mobile
 * TestNG Tutorial:
 * Importance of TestNG
 * Installation and configuration in Eclipse
 * Testng XML file Importance
 * Controlling Testcase executions from Testng XML files
 * Include Exclude Mechanisim
 * Understanding TestNG Annotations
 * Groups   
 * Data Provider Annotation   
 * Annotation helper Attributes   
 * Parameterization in TestNG xml file   
 * Running Tests in parallel with TestNG 
 * TestNG Listeners : listens your test cases it listens to your execution results. when it hears that something is fail then it will invoke one particular method ->> this meathod could take screen shout or print the full log related to the status code and the data return
 * 
 * How to run tests with Testng?
 * You need to have @Test Annotation followed by method   
 * You can define multiple tests from single class   
 * You can modularize the testcases based up on functionality    
 * You can also get a control on running specific   
 * Test Suite-> Test Folder(Module)-> test cases   4 tests(methods in class) BeforeMethods==   BF , 1 BF 2 BF 3
 * 
 * Q)How you achieve parameterization in TestNG
 *   - we have 2 ways : you can drive the data from the testng xml file 
 *   	and you can drive the data and you can parameterize it using data provider annotation.
 * */
public class FirstTutorial {
	@Test(groups= {"Regression"})
	public void demo()
	{
		System.out.println("Hello !"); //Annotations, testng act as java compiler so no need to write main
		Assert.assertTrue(false);
		System.out.println("take screen shout and record the logs"); // not printed check the type of the assertion soft or hard ?
	}
	
	@Test(groups= {"Smoke"})
	public void SecondTest()
	{
		System.out.println("ByeEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEEE!"); //Annotations, testng act as java compiler so no need to write main
	}
	
@Parameters({"URL"})
	@Test
	public void thirdTest(String URLName)
	{   
		System.out.println("Welcome ................"); 
		System.out.println(URLName);		
	}

	@Test
	@Parameters({"adminUserid"})
	
	public void FlightBooking(String Userid)
	{
		System.out.println(Userid);
		System.out.println("Executing Test 1");
	}
	
	@Test(dataProvider="getData")
	public void Userid(String username,String password,String id)
	{
		System.out.println("This block executes before each Test");
		System.out.println(username);
		System.out.println(password);
		System.out.println(id);
	}

	@DataProvider
	public Object[][] getData()
	{
		// 1st combination - username passweord - good credit history
		// 2nd username - passwrod - no credit history 
		// 3rd fraudelent credit history
		Object[][] data = new Object[3][3]; //multi dimantional object array 

		//i stands for number of times testcase should run
		//j stands for no of parametrs it should send for one go
		data[0][0]="1abcd";
		data[0][1]="1xyz";
		data[0][2]="1dsaf";
		
		
		data[1][0]="2abcd";
		data[1][1]="2xyz";
		data[1][2]="2dsaf";
		
		data[2][0]="3abcd";
		data[2][1]="3xyz";
		data[2][2]="3dsaf";
		
		return data;
	}

	
}
