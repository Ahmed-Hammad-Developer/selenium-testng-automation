package JavaProgramming;

import java.util.ArrayList; // from this package, package means contain huundredss of classes
import java.util.Arrays;
import java.util.List;

public class JavaConcepts {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int myNum = 5 ; //Permeative data type
		String website = "Nabdology Academy"; // derived data type
		
		System.out.println(website);
		System.out.println(myNum + " this is the value that stored in the myNum variable");
		
		// Arrays - to store multiple variables , note the size of the array is fixed at the begaining
		int[] arr = new int[5];
		arr[0] = 1 ; 
		arr[1] = 8 ; 
		arr[2] = 8 ; 
		arr[3] = 5 ; 
		arr[4] = 8 ; 
		
		int[] arr2 = {1,2,3,4,5};
		System.out.println(arr2[2]);
		
	    System.out.println("########################################################################");

		// for loop
		for(int i = 0 ; i < arr.length ; i++ )
		{
			System.out.println(arr[i]);
		}
		
		String[] students = {"Ahmed" , "Kahled" , "Hammad"};
		
		for (int i = 0 ; i < students.length ; i++)
		{
			System.out.println(students[i]);	
		}
		
		// or for in this form
		
		for(String name : students)
		{
			
			System.out.println(name);
		}
		
	    System.out.println("########################################################################");

		int[] arr3 = {1 , 2 , 4 , 5 , 6 , 7 , 8 , 9 , 10 , 122 };
		
		// multiple by 2 
		
		for(int i : arr3)
		{
			if(i % 2 == 0)
			{
				System.out.println(i); // 2 , 4 , 6 , 8 , 10 ,122
				break; // to exit the for loop
			}
			else
			{
				System.out.println("this num: " + i  + " not multiple by 2");
			}
		}
	    System.out.println("########################################################################");

	    int[] numbers = { 1 , 2 , 5 , 6 ,8};
	    
	    System.out.println(numbers[0]); // the first StackTraceElement
	    System.out.println(numbers[4]); // numbers.length-1
	    int sum = 0 ;
	    // Reverse order 
	    for (int i = numbers.length-1 ;  i >= 0 ; i--)
	    {
	        System.out.println(numbers[i]);
	        sum += numbers[i];
	    }
	    System.out.println("the sum of the numbers is: " + sum);
	    
	    System.out.println("########################################################################");

	    // ArrayList  is an class in Java, Q) what is the differences between ArrayList and arrays
	    // create object from the class to be able to use its methods 
	    
	    ArrayList<String> a = new ArrayList<String>();  // to be able dynamically increase the size and grow by adding multiple items into the list , the same List<String> 
	    
	    a.add("Ahmed");
	    a.add("Mohmed");
	    a.add("Ali");
	    a.add("Omr");
	    
		for(String name : a)
		{
			
			System.out.println(name);
		}
		System.out.println(a.size());
		a.remove(0);
		
	    System.out.println("########################################################################");
		for(int i = 0 ; i < a.size() ; i++)
		{
			
			System.out.println(a.get(i));
		}
		
		System.out.println(a.size());

		
		System.out.println(a.get(2)); // get the value at index 2 
		//System.out.println(a.get(4)); // get the value at index 4  ?? what happens here ? , Exceptions

	    System.out.println("########################################################################");
	    // item is present in ArrayList
	    System.out.println(a.contains("Ahmed"));
	    System.out.println(a.contains("Omr"));
        
	    System.out.println("########################################################################");
        //System.out.println(typeof(arr3));  //Java does not have a built-in typeof keyword or operator like Python's type() or C/C++'s typeof / decltype.
        System.out.println(arr3.getClass().getSimpleName()); // "int[]"
        List<int[]> arr3ArrayList = Arrays.asList(arr3);
        System.out.println(arr3.getClass().getSimpleName());
        System.out.println(arr3ArrayList.getClass().getSimpleName());
        System.out.println(arr3ArrayList.contains(numbers));
	    System.out.println("########################################################################");
        // String in Java is an object that represents sequence of characters.
	    
	    //-> first way to define string -> String litral
	    String st1 = "Ahmed"; // create string in the jave memory space
	    String st2 = "Ahmed"; // no more memory the 2 variable have the same value so it created once , it won't create new object , it will refer to the existing one
	    
	    //-> second way to define string -> new memory allocate operator
	    String st3 = new String("Welcome"); // here no matter if both have the same value 
	    String st4 = new String("Welcome"); // here the 2 objects will be created by creating a space for both objects in java memory
	    
	    String st5 = "Ahmed Khaled Hammad";
	    String[] arrStr = st5.split(" ");// split by spaces
	    System.out.println(st5.split(" ")); // return garbage
	    for (String name : arrStr)
	    {
	    	System.out.println(name);
	    }
	    System.out.println("########################################################################");
	    arrStr = st5.split("Khaled");// split by Khaled , note the overwrite okay 
	    for (String name : arrStr)
	    {
	    	System.out.println(name);
	    }
	    System.out.println("########################################################################");

	    for (String name : arrStr)
	    {
	    	System.out.println(name.trim()); // to remove the spaces
	    }
	    System.out.println("########################################################################");

	    for (int i = 0 ; i < st5.length() ; i++) // print the string in the reverse order -> (int i = st5.length() -1  ; i >= 0 ; i--)
	    {
	    	System.out.println(st5.charAt(i)); // st5[i] -> not work
	    }
	
	}

}
