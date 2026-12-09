/*
 * ============================================================================
 * JAVA INTERVIEW QUESTIONS & ANSWERS (All 13 Questions from Lecture 338)
 * ============================================================================
 *
 * Q1. What is Runtime Polymorphism?
 *     - Runtime polymorphism (or dynamic method dispatch) is a process in which
 *       a call to an overridden method is resolved at runtime rather than at
 *       compile-time.
 *     - In this process, an overridden method is called through the reference
 *       variable of a superclass (e.g., Parent p = new Child(); p.run();). The
 *       determination of the method to be called is based on the object being
 *       referred to by the reference variable at runtime.
 *
 * Q2. What is the difference between abstraction and encapsulation?
 *     - Abstraction hides the implementation details, whereas encapsulation
 *       wraps code and data into a single unit (with controlled access).
 *
 * Q3. What is an abstract class?
 *     - A class that is declared as 'abstract' is known as an abstract class.
 *     - It needs to be extended ('extends') and its abstract methods implemented.
 *     - It CANNOT be instantiated directly.
 *
 * Q4. Can there be any abstract method without an abstract class?
 *     - No. If there is any abstract method in a class, that class MUST be
 *       declared abstract.
 *
 * Q5. Can you use 'abstract' and 'final' both with a method?
 *     - No, because an abstract method needs to be overridden by a subclass,
 *       whereas you cannot override a 'final' method.
 *
 * Q6. Is it possible to instantiate an abstract class?
 *     - No, an abstract class can NEVER be instantiated directly with 'new'.
 *
 * Q7. What is an interface?
 *     - An interface is a blueprint of a class that has static constants
 *       (public static final) and abstract methods.
 *     - It is used to achieve full abstraction and multiple inheritance in Java.
 *
 * Q8. Can you declare an interface method static?
 *     - Traditional answer (Java 7 & earlier): No, because methods of an
 *       interface are abstract by default, and 'static' and 'abstract' keywords
 *       cannot be used together (static methods cannot be overridden).
 *     - Modern Java 8+ note: Java 8 introduced concrete 'static' and 'default'
 *       methods WITH a body inside interfaces, though abstract interface methods
 *       still cannot be marked 'static'.
 *
 * Q9. Can an Interface be final?
 *     - No, because its implementation must be provided by another class.
 *
 * Q10. What is a marker interface?
 *      - An interface that has NO data members and NO methods is known as a
 *        marker (or tagged) interface. It signals special metadata to the JVM.
 *      - Examples: Serializable, Cloneable, Remote.
 *
 * Q11. What is the difference between an abstract class and an interface?
 *      -----------------------------------------------------------------------
 *      Abstract Class                       | Interface
 *      -----------------------------------------------------------------------
 *      1) Can have method body              | Has only abstract methods
 *         (non-abstract methods).           | (plus default/static in Java 8+).
 *      2) Can have instance variables.      | Cannot have instance variables
 *                                           | (only public static final).
 *      3) Can have a constructor.           | Cannot have a constructor.
 *      4) Can have static methods.          | Cannot have static abstract
 *                                           | methods (Java 8+ allows static
 *                                           | methods with a body).
 *      5) You can 'extends' only ONE        | You can 'implements' MULTIPLE
 *         abstract class.                   | interfaces.
 *      -----------------------------------------------------------------------
 *
 * Q12. Can we define private and protected modifiers for variables in interfaces?
 *      - No, all variables in an interface are implicitly 'public static final'.
 *
 * Q13. When can an object reference be cast to an interface reference?
 *      - An object reference can be cast to an interface reference when the
 *        object's class implements the referenced interface.
 * ============================================================================
 */

package CoreJava;

import java.io.Serializable;

// ============================================================================
// Q10. MARKER INTERFACE (Empty interface with no methods or fields)
// ============================================================================
interface Auditable {
    // Empty marker interface
}

// ============================================================================
// Q7, Q8, Q9, Q12. INTERFACE EXAMPLE
// ============================================================================
// final interface Vehicle {} // COMPILE ERROR (Q9): Interface cannot be final
interface Vehicle {
    // Q12: Implicitly 'public static final' (private/protected cause compile error)
    int MAX_WHEELS = 4;

    // Q7: Implicitly 'public abstract'
    void start();

    // static abstract void stop(); // COMPILE ERROR (Q8): static + abstract illegal
}

// ============================================================================
// Q3, Q4, Q5, Q6. ABSTRACT CLASS EXAMPLE
// ============================================================================
abstract class EngineBase {
    // Q11: Abstract class CAN have instance variables & constructors
    protected String fuelType;

    public EngineBase(String fuelType) {
        this.fuelType = fuelType;
    }

    // Q4: Abstract method (forces class to be 'abstract')
    // abstract final void ignite(); // COMPILE ERROR (Q5): abstract + final illegal
    abstract void ignite();

    // Q11: Abstract class CAN have concrete methods with a body
    public void showFuel() {
        System.out.println("Fuel Type: " + fuelType);
    }
}

// ============================================================================
// Q1 & Q11. SUBCLASS EXTENDING ABSTRACT CLASS + IMPLEMENTING MULTIPLE INTERFACES
// ============================================================================
class Car extends EngineBase implements Vehicle, Auditable, Serializable {

    public Car(String fuelType) {
        super(fuelType); // Calls abstract class constructor
    }

    @Override
    void ignite() {
        System.out.println("Car engine ignited using " + fuelType);
    }

    @Override
    public void start() {
        System.out.println("Car started (Max wheels constant: " + MAX_WHEELS + ")");
    }
}

// ============================================================================
// MAIN RUNNER CLASS
// ============================================================================
public class JavaInterviewQuestionsDemo {

    public static void main(String[] args) {

        // Q6: Cannot instantiate abstract class directly
        // EngineBase base = new EngineBase("Petrol"); // COMPILE ERROR

        // Q1. RUNTIME POLYMORPHISM (Dynamic Method Dispatch)
        // Superclass reference pointing to Child object; method resolved at runtime
        EngineBase polyEngine = new Car("Hybrid");
        polyEngine.ignite();   // Calls Car's overridden ignite() at runtime
        polyEngine.showFuel(); // Calls inherited concrete method

        // Q13. CASTING OBJECT REFERENCE TO INTERFACE REFERENCE
        // Allowed because 'Car' implements 'Vehicle'
        if (polyEngine instanceof Vehicle) {
            Vehicle v = (Vehicle) polyEngine;
            v.start();
        }

        // Q10. Checking Marker Interface
        if (polyEngine instanceof Auditable) {
            System.out.println("Marker Interface check: Object is Auditable!");
        }
    }
}
