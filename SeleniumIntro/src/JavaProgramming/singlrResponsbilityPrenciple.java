package JavaProgramming;

public class singlrResponsbilityPrenciple extends multiplicationUtil {
	
	 int a = 0 ; 
	// default constructor  invoked by default
	
	public singlrResponsbilityPrenciple(int a) //Parameterized Constructor
	{
		super(a); //parent class constructor is invoked
		this.a = a ; 
	}
	
	
	
	public int increment()
	{
		return a +=1;
	}
	
	public int decrement()
	{
		return a -=1;
	}
}
