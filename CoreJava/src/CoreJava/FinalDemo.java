package CoreJava;

/*
 * ============================================================================
 * THE 'final' KEYWORD IN JAVA (Variables, Methods & Classes)
 * ============================================================================
 *
 * 1. FINAL VARIABLE (Constant):
 *    - Syntax: final int i = 4;
 *    - Its value CANNOT be modified once initialized (causes a compile error).
 *    - Naming convention: Usually written in ALL_CAPS (e.g., MAX_SPEED).
 *
 * 2. FINAL METHOD (No Overriding):
 *    - Syntax: public final void getData() { ... }
 *    - Subclasses inherit the method, but CANNOT override/redefine it.
 *
 * 3. FINAL CLASS (No Inheritance):
 *    - Syntax: public final class FinalClass { ... }
 *    - No other class can extend this class ('class Child extends FinalClass'
 *      causes a compile-time error).
 * ============================================================================
 */


// 1. FINAL CLASS: Cannot be extended by any subclass
final class SecurityRules {
    public void verify() {
        System.out.println("Security verification passed.");
    }
}

// class Hacker extends SecurityRules { } // COMPILE ERROR: Cannot inherit from final class

class ParentBank {
    // 2. FINAL METHOD: Child classes can use it, but cannot override it
    public final void interestPolicy() {
        System.out.println("Fixed Bank Policy: Standard interest rules apply.");
    }
}

public class FinalDemo extends ParentBank {

    // @Override
    // public void interestPolicy() { } // COMPILE ERROR: Cannot override final method

    public static void main(String[] args) {
        // 3. FINAL VARIABLE: Value is locked and cannot be reassigned
        final int MAX_ATTEMPTS = 3;
        // MAX_ATTEMPTS = 5; // COMPILE ERROR: Cannot assign a value to final variable

        System.out.println("Max Login Attempts: " + MAX_ATTEMPTS);

        FinalDemo bank = new FinalDemo();
        bank.interestPolicy(); // Inherited and usable, just not overridable

        SecurityRules rules = new SecurityRules();
        rules.verify();
    }
}

/*
 * ============================================================================
 * CORE JAVA REVISION CHEAT SHEET (All Topics from Notes)
 * ============================================================================
 *
 * 1. 'this' & 'super' KEYWORDS:
 *    - this:   Refers to the CURRENT class object (this.var, this.method(), this()).
 *    - super:  Refers to the immediate PARENT class (super.var, super.method(), super()).
 *
 * 2. EXCEPTION HANDLING ('try', 'catch', 'finally'):
 *    - try:     Block of code that might throw a runtime exception (e.g., division by 0).
 *    - catch:   Catches and handles the exception so the program doesn't crash.
 *    - finally: Block that ALWAYS executes whether an exception occurs or not
 *               (used to close browsers, files, or database connections).
 *
 * 3. 'final' KEYWORD:
 *    - final variable: Constant value; cannot be changed once assigned.
 *    - final method:   Cannot be overridden by a child class.
 *    - final class:    Cannot be inherited (extended) by any other class.
 *
 * 4. ACCESS MODIFIERS ('public', 'private', 'protected', 'default'):
 *    - public:    Accessible from ANYWHERE (any class, any package).
 *    - protected: Accessible within the SAME package + SUBCLASSES in other packages.
 *    - default:   (No keyword written) Accessible ONLY within the SAME package.
 *    - private:   Accessible ONLY within the SAME class.
 *
 * 5. 'packages' & 'import':
 *    - package: A folder/namespace used to group related classes (e.g., package coreJava;).
 *    - import:  Brings a class from another package into your current file so you
 *               can use it (e.g., import java.util.ArrayList; or import coreJava.*;).
 *
 * 6. INHERITANCE, INTERFACES & RUNTIME POLYMORPHISM:
 *    - Inheritance:          Child class acquires Parent properties via 'extends'.
 *    - Interface:            100% abstract contract (methods without body); adopted
 *                            by classes using 'implements'.
 *    - Runtime Polymorphism: Method Overriding -> Parent reference pointing to a
 *                            Child object (Parent p = new Child(); p.method();)
 *                            resolves the overridden method at runtime.
 *
 * 7. STRINGS:
 *    - Sequence of characters; String objects in Java are IMMUTABLE (cannot be
 *      changed in place).
 *    - Two ways to create:
 *        a) String literal: String s = "Hello";           (Stored in String Pool)
 *        b) 'new' keyword:  String s = new String("Hello"); (New object in Heap)
 *    - Use StringBuffer / StringBuilder when you need mutable (changeable) strings.
 * ============================================================================
 */
