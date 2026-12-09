package CoreJava;
/*
 * ============================================================================
 * FUNCTION (METHOD) OVERLOADING IN JAVA
 * ============================================================================
 * - Definition: Multiple methods in the same class sharing the same name
 *               but having different parameter lists (compile-time polymorphism).
 * - Rules to overload a method:
 *     1. Different number of arguments:   getData(int a) vs. getData(int a, int b)
 *     2. Different data types:            getData(int a) vs. getData(String a)
 *     3. Different sequence of types:     getData(int a, String b) vs. getData(String a, int b)
 * - Invalid: Changing ONLY the return type does NOT overload a method.
 * ============================================================================
 */

public class Overloading {

    // 1. Takes one integer argument
    public void getData(int a) {
        System.out.println("Integer data: " + a);
    }

    // 2. Takes one String argument (different data type)
    public void getData(String a) {
        System.out.println("String data: " + a);
    }

    // 3. Takes two integer arguments (different argument count)
    public void getData(int a, int b) {
        System.out.println("Two integers: " + a + " and " + b);
    }

    public static void main(String[] args) {
    	Overloading cl = new Overloading();

        cl.getData(10);        // Calls getData(int a)
        cl.getData("Hello");   // Calls getData(String a)
        cl.getData(10, 20);    // Calls getData(int a, int b)
    }
}
