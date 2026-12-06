package TestngTest;

import org.testng.annotations.Test;

public class SecondTutorial {
	
	@Test(groups= {"Smoke"})
	public void demo()
	{
		System.out.println("Hello2 !"); //Annotations, testng act as java compiler so no need to write main
	}
	
	@Test(groups= {"Regression"})
	public void SecondTest()
	{
		System.out.println("Bye2!"); //Annotations, testng act as java compiler so no need to write main
	}
}
