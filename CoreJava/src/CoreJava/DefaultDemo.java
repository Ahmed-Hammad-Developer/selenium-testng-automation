/*
 * ============================================================================
 /*
 * ============================================================================
 * HOW TO DEFINE THE 'default' (PACKAGE-PRIVATE) ACCESS SPECIFIER IN JAVA
 * ============================================================================
 *
 * 1. DEFINITION (NO KEYWORD):
 *    - You define 'default' access by NOT writing any access modifier keyword
 *      (omit 'public', 'private', and 'protected').
 *    - IMPORTANT: Do NOT write the word 'default' before a variable, method,
 *      or class—doing so causes a compile-time error!
 *
 * 2. VISIBILITY SCOPE (PACKAGE-PRIVATE):
 *    - SAME CLASS:         YES (Accessible)
 *    - SAME PACKAGE:       YES (Accessible by all classes in the same package)
 *    - DIFFERENT PACKAGE:  NO  (Hidden—even from subclasses via 'extends')
 *
 * 3. SYNTAX EXAMPLES:
 *    - Default Class:       class Helper { ... }
 *    - Default Variable:    int score = 100;
 *    - Default Constructor: Helper() { ... }
 *    - Default Method:      void showScore() { ... }
 * ============================================================================
 */

package CoreJava;

// 1. DEFAULT CLASS: No 'public' keyword written.
//    Only classes inside the 'coreJava' package can see or instantiate Helper.
class Helper {

    // 2. DEFAULT VARIABLE: No access keyword written.
    String status = "Active inside coreJava package";

    // 3. DEFAULT CONSTRUCTOR: No access keyword written.
    Helper() {
        System.out.println("[Default Constructor] Helper object created.");
    }

    // 4. DEFAULT METHOD: No access keyword written.
    void printStatus() {
        System.out.println("[Default Method] Status: " + status);
    }

    // Note: Writing 'default void test() {}' here would cause a COMPILE ERROR.
}

public class DefaultDemo {

    public static void main(String[] args) {
        // WORKS: DefaultDemo and Helper are in the SAME package ('coreJava')
        Helper h = new Helper();

        // WORKS: Accessing default variable directly within the same package
        System.out.println("[Default Variable] " + h.status);

        // WORKS: Calling default method directly within the same package
        h.printStatus();
    }
}




/*
 * 
 *  
 package otherPackage;
// import coreJava.Helper; // COMPILE ERROR: 'Helper' is not public in 'coreJava';
                           // cannot be accessed from outside package.

public class OutsideTest {

    public static void main(String[] args) {
        // Helper h = new Helper(); // COMPILE ERROR: Invisible outside 'coreJava'
        System.out.println("Classes with 'default' access are completely hidden from other packages.");
    }
}

/*
 * ============================================================================
 * QUICK REVISION SUMMARY: 'default' ACCESS SPECIFIER
 * ============================================================================
 *   - How to write it?  Leave the modifier space blank (no keyword).
 *   - Where is it used? When you want helper classes/methods shared across
 *                       files in ONE package, but hidden from the rest of
 *                       the project.
 *   - Subclass access?  NO—unlike 'protected', a child class in a different
 *                       package CANNOT access 'default' members.
 * ============================================================================
 */
