package JavaProgramming;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

//Inheritance Class in the child class from the parent class
public class Inheritance extends ParentClass{

	@Test
	public void testRun() {
		doThis(); // note you don't not need to do this->>> ParrentClass pc = new ParrentClass() ; pc.doThis();
		singlrResponsbilityPrenciple sp = new singlrResponsbilityPrenciple(3); //Parameterized constructor
		System.out.println(sp.increment());
		System.out.println(sp.decrement());
		System.out.println(sp.mulitplyThree());

	}
	
	
	/*
	 * if you move this to the parent class it wwill give you the same  result because they share the same memory 
	 * 
	 * when we write our tests , lot of code will not write in the same class , we will smartly use this inheritance
	 * and move all this pre-request clean-up code into its parent class, so your test will focus only on the actual logic 
	 * */
	@BeforeMethod
	public void beforeMethod()
	{
		System.out.println("Run Me first");
	}

}
