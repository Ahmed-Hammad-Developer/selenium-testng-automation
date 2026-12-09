package CoreJava;

public class whileDeom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// while loop
		int s = 0;  // s = 10
		while(s<10)
		{
			System.out.println(s);
			s++;  // s--  
		}
		
		int j = 20 ;  // j = 0 ; 
		do {
			System.out.println(j); 
			j--;   
		}while(j>0);
		
		
		/* for(initization;condition;increment)
		{

		}*/
		/* if(5>2)
		{
		System.out.println("success");
		System.out.println("second step");
		}

		else
		System.out.println("fail");
		*/


		for(int i=0;i<10;i=i+3)
		{
			if(i==9)
			System.out.println(" 9 is displayed");
			else
			System.out.println("I didnot find");
		}
		
		
		/* Nested loops works: 
		 * 
		 * */
		for(int i = 1 ; i<=4 ; i++) // this block will loop 4 times [outer for loop]
		{
			System.out.println("outerloop started for iteration " + i ); 
			for(int m=1;m<=4;m++) // inner loop
			{
				System.out.println("innerloop " + m ); 
			}
			System.out.println("outerloop finished for iteration " + i ); 

		}
		
		/*
		 * ============================================================================
		 * COMPARISON: 'static' KEYWORD IN C vs. JAVA
		 * ============================================================================
		 *
		 * 1. INSIDE A FUNCTION / METHOD (Local Variable):
		 *    - C:    Allowed. The variable is initialized once and keeps its value 
		 *            across multiple function calls (lifetime = entire program, 
		 *            scope = local to that function).
		 *    - Java: NOT allowed (Compile-time error). Use a 'private static' field 
		 *            at the class level instead.
		 *
		 * 2. OUTSIDE FUNCTIONS / CLASS LEVEL:
		 *    - C:    Restricts variable or function visibility to the current .c file 
		 *            only (internal linkage).
		 *    - Java: Shares the variable or method across all instances of the class 
		 *            (belongs to the class rather than an object).
		 * ============================================================================
		 */

/*
1 2 3 4  
5 6 7  
8 9  
10   
 * */		
		int i = 1 ;   // note C allows static on local variables inside functions, while Java forbids static on local variables (causing a compile-time error in Java).
		for(int row = 4 ; row>=1 ; row--) // this block will loop 4 times [outer for loop]
		{
			for(int col=1;col<=row;col++) // inner loop
			{
				System.out.print(i + " "); 
				i++;
			}
			System.out.println(" "); 
		}

/*
1  
2 3  
4 5 6  
7 8 9 10   
 * */		
		i = 1 ; 
		for(int row = 1 ; row<=4 ; row++) // this block will loop 4 times [outer for loop]
		{
			for(int col=1;col<=row;col++) // inner loop
			{
				System.out.print(i + " "); 
				i++;
			}
			System.out.println(" "); 
		}
	}
}
