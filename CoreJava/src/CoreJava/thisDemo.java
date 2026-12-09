package CoreJava;

/*
 * ============================================================================
 * IMPORTANCE OF THE 'this' KEYWORD IN JAVA
 * ============================================================================
 *
 * 1. WHAT IS 'this'?
 *    - A reference variable that refers to the CURRENT object in memory.
 *    - 'this' refers to the current class; 'super' refers to the parent class.
 *
 * 2. WHY IT IS IMPORTANT:
 *    a) Solves Name Conflicts (Shadowing):
 *       When a local variable/parameter has the same name as an instance
 *       variable, 'this.a' accesses the class variable while 'a' accesses
 *       the local variable.
 *    b) Constructor Chaining ('this()'):
 *       Calls another overloaded constructor in the SAME class (must be the
 *       very first line of the constructor).
 *    c) Passing/Returning Current Instance:
 *       Allows passing the active object to helper methods or returning 'this'
 *       for fluent method chaining (e.g., obj.setA().setB()).
 * ============================================================================
 */

public class thisDemo {

    int a = 2; // Class-level (instance) variable

    // 1. Default constructor calling parameterized constructor via this()
    public thisDemo() {
        this(10); // Calls thisDemo(int a) -> must be line 1
        System.out.println("Default constructor executed");
    }

    // 2. Parameterized constructor using 'this.a' to resolve name conflict
    public thisDemo(int a) {
        this.a = a; // Assigns local parameter 'a' (10) to instance variable 'this.a'
        System.out.println("Parameterized constructor set instance 'a' to: " + this.a);
    }

    public void getData() {
        int a = 3; // Local variable shadowing the class variable

        System.out.println("Local variable 'a':    " + a);       // Prints 3
        System.out.println("Instance variable 'a': " + this.a);  // Prints 10
        System.out.println("Sum (local + class):   " + (a + this.a));
    }

    public static void main(String[] args) {
        thisDemo td = new thisDemo();
        System.out.println("---");
        td.getData();
    }
}
