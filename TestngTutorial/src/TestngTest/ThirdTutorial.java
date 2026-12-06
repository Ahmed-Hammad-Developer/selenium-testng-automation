package TestngTest;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
/*you can control and trigger the execution by the xml file and that is the heart of the testng framework
 * all test executions in testng based up on alphabetic order
 * 
 * 
 * */
public class ThirdTutorial {
	
	@BeforeSuite
	public void firstExecutionForSuite()
	{
		System.out.println("I will execute before for Suite!");
	}
	
	@AfterSuite
	public void lastExecutionForSuite()
	{
		System.out.println("I will execute After the Suite!");
	}
	
	@AfterTest
	public void lastexecution()
	{
		System.out.println("I will execute last!");
	}
	@Test(timeOut=4000) // don't fail till 4 sec , may be the server is very slow and take sometime to response to you 
	public void WebloginCarLoan()
	{
		System.out.println("CarLoan Hello 3!"); //Annotations, testng act as java compiler so no need to write main
	}
	
	@Test(enabled=false) // to skip this test case may be it a bug you already now it and not solved yet and this by using testng helper attribute like enabled = false
	public void MobileLoginCarLoan()
	{
		System.out.println("CarLoan Bye!3"); //Annotations, testng act as java compiler so no need to write main
	}
	
	@Test(dependsOnMethods={"WebloginCarLoan"}) // you can depend on multiple methods 
	public void LoginAPICarLoan()
	{
		System.out.println("CarLoan Bye!3333"); //Annotations, testng act as java compiler so no need to write main
	}
	
	@BeforeTest
	public void prerequiste()  // will execute first
	{
		System.out.println("Delete all data first!");
	}
	
	@BeforeClass
	public void beforeClassMethod()
	{
		System.out.println("Before Executing the class level !");
	}
	
	
	@AfterClass
	public void afterClassMethod()
	{
		System.out.println("After Executing the class level !");
	}
}
