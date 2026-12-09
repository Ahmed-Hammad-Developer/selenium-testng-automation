package CoreJava;

/*
 * ============================================================================
 * VARIABLE HIDING vs. METHOD OVERRIDING EXAMPLE
 * ============================================================================
 * 1. Variable access (a.i)     -> Resolved by REFERENCE type (A) -> Output: 10
 * 2. Method call (a.getI())    -> Resolved by OBJECT type (B)    -> Output: 20
 * 3. Inside B: 'this.i' = 20 (B's variable), 'super.i' = 10 (A's variable)
 * ============================================================================
 */

/*
 * ============================================================================
 * VARIABLE HIDING vs. METHOD OVERRIDING IN JAVA (Output: 10)
 * ============================================================================
 *
 * CODE:
 *   A a = new B();
 *   System.out.println(a.i); // Prints 10
 *
 * WHY IT PRINTS 10 (NOT 20):
 *   1. Variables (fields) in Java DO NOT follow runtime polymorphism.
 *   2. Defining 'int i = 20;' in child class B only HIDES 'int i = 10;' from
 *      parent class A; it does not override it.
 *   3. Variable access is decided at compile time by the REFERENCE TYPE ('A'),
 *      not the actual object created at runtime ('new B()').
 *   4. To print 20, you would need a reference of type B:
 *         B b = new B();
 *         System.out.println(b.i); // Prints 20
 * ============================================================================
 */


class A {
    int i = 10;

    int getI() {
        return i;
    }
}

class B extends A {
    int i = 20; // Hides A's variable 'i'

    @Override
    int getI() { // Overrides A's method 'getI()'
        return i;
    }

    void printBoth() {
        System.out.println("Child B's i (this.i):  " + this.i);  // 20
        System.out.println("Parent A's i (super.i): " + super.i); // 10
    }
}

public class Inheritance {
    public static void main(String[] args) {
        // Parent reference pointing to Child object
        A a = new B();

        System.out.println("a.i:      " + a.i);      // 10 (uses reference type A)
        System.out.println("a.getI(): " + a.getI()); // 20 (uses object type B)

        System.out.println("---");

        // Child reference pointing to Child object
        B b = new B();
        System.out.println("b.i:      " + b.i);      // 20 (uses reference type B)
        b.printBoth();
    }
}


