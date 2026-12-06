package JavaProgramming;

import org.testng.annotations.AfterMethod;


public class ParentClass {

	public void doThis() {
		System.out.println("I am here , parent class");
	}
	
	@AfterMethod
	public void afterMethod()
	{
		System.out.println("Run Me last");
	}
}
