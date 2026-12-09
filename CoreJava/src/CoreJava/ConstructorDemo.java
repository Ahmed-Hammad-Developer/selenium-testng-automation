package CoreJava;

/*
 * ============================================================================
 * CONSTRUCTORS IN JAVA
 * ============================================================================
 *
 * 1. WHAT IS A CONSTRUCTOR?
 *    - A special block of code that executes automatically every time an
 *      object is created using the 'new' keyword.
 *    - Main purpose: Initialize instance variables or run setup code
 *      (e.g., launching a browser or opening a database connection).
 *    - Compiler will call implicitly default constructor if you didn't define it
 *
 * 2. STRICT RULES:
 *    - Name MUST be identical to the class name (ConstructorDemo).
 *    - MUST NOT have any return type (not even 'void').
 *
 * 3. TYPES OF CONSTRUCTORS:
 *    - Default (No-arg) Constructor: Takes no parameters -> ConstructorDemo()
 *    - Parameterized Constructor:    Takes arguments     -> ConstructorDemo(int a, int b)
 *    - Note: If you define a parameterized constructor, Java stops providing
 *      the automatic invisible default constructor unless you write it yourself.
 * ============================================================================
 */

public class ConstructorDemo {

    // 1. Default (No-argument) Constructor
    public ConstructorDemo() {
        System.out.println("I am in the default constructor!");
    }

    // 2. Parameterized Constructor (Constructor Overloading)
    public ConstructorDemo(int a, int b) {
        System.out.println("I am in the parameterized constructor: " + (a + b));
    }

    public ConstructorDemo(String str) {
        System.out.println("String constructor: " + str);
    }

    // Normal method (has a return type 'void' and is called manually)
    public void getData() {
        System.out.println("I am a normal method");
    }

    public static void main(String[] args) {
        // Creating objects automatically triggers the matching constructor
        ConstructorDemo cd1 = new ConstructorDemo();          // Calls default constructor
        ConstructorDemo cd2 = new ConstructorDemo(4, 5);      // Calls (int, int) constructor
        ConstructorDemo cd3 = new ConstructorDemo("Hello");   // Calls (String) constructor

        // Calling a normal method requires using the object reference
        cd1.getData();
    }
}
