package JavaProgramming;

public class JavaMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JavaMethods d = new JavaMethods(); // create object from this class to be able to call the method  
		String name = d.getData(); // you can acess your class method without create class object under specific condition -> add static keyword to your method
		System.out.println(name);
	    System.out.println("########################################################################");
	    JavaMethods2 d2 = new JavaMethods2();  //try to change the access modifier from public to private and see
        String name2 = d2.getUserData();
		System.out.println(name2);
	    System.out.println("########################################################################");
		System.out.println(getData2());

        // you will get an error if you tried to create method inside the main
	}
	
	// why methods -> wrap block of codes and that run on 

	public String getData()  // change the return type from void to string  , try to add method and check if you can call the method without creating object from it , 
	{
		System.out.println("Hello World!");
		return "Ahmed Khaled Hammad";
	}  // Add static -> public static String getData()   -> mean this method belongs to the class level access not to the object
	
	public static String getData2()
	{
		return "Helllllllllllllllllllllo ";
	}

}
