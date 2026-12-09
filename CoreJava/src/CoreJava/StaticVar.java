package CoreJava;

/*
 * ============================================================================
 * INSTANCE, LOCAL & CLASS (STATIC) VARIABLES + STATIC METHODS & BLOCKS
 * ============================================================================
 *
 * 1. INSTANCE VARIABLES:
 *    - Declared inside a class (outside methods) WITHOUT 'static'.
 *    - Every object gets its own independent copy (e.g., name, address).
 *
 * 2. LOCAL VARIABLES:
 *    - Declared inside a method, constructor, or block.
 *    - Exists only while that method/block is executing; no default value.
 *
 * 3. CLASS VARIABLES (Static Variables):
 *    - Declared inside a class WITH the 'static' keyword.
 *    - Shared across ALL objects of the class (saves memory).
 *    - Accessed via ClassName.variableName (e.g., StaticVar.city).
 *
 * 4. STATIC METHODS:
 *    - Belong to the class, not an object -> called as StaticVar.getCity().
 *    - Can ONLY access static variables directly (cannot use 'this' or 'super').
 *
 * 5. STATIC BLOCKS:
 *    - Syntax: static { ... }
 *    - Executes ONCE automatically when the class is loaded into memory
 *      (before main() runs) to initialize static variables.
 * ============================================================================
 */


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


public class StaticVar {

    // 1. INSTANCE VARIABLES (Each object has its own copy)
    String name;
    String address;

    // 2. CLASS (STATIC) VARIABLES (Shared single copy across all objects)
    static String city;
    static int counter = 0;

    // 3. STATIC BLOCK (Runs once when class loads, before main)
    static {
        city = "Bangalore";
        System.out.println("Static block executed: city initialized to " + city);
    }

    // Constructor ('name' and 'address' parameters here are LOCAL variables)
    public StaticVar(String name, String address) {
        this.name = name;
        this.address = address;
        counter++; // Increments the shared static counter for every new object
        System.out.println("Object #" + counter + " created for " + this.name);
    }

    // Instance method (can access both instance and static variables)
    public void getDetails() {
        String label = "Citizen: "; // LOCAL variable
        System.out.println(label + name + ", " + address + ", " + city);
    }

    // 4. STATIC METHOD (Can only access static variables directly)
    public static void getCity() {
        System.out.println("Shared City (from static method): " + city);
        // System.out.println(name); // COMPILE ERROR: cannot access instance variable 'name'
    }

    public static void main(String[] args) {
        StaticVar obj1 = new StaticVar("Bob", "Marathahalli");
        StaticVar obj2 = new StaticVar("Ram", "Jayanagar");

        System.out.println("---");
        obj1.getDetails();
        obj2.getDetails();

        System.out.println("---");
        // Calling static method and static variable directly via Class Name
        StaticVar.getCity();
        System.out.println("Total objects created: " + StaticVar.counter);
    }
}
