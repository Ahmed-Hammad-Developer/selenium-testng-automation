package CoreJava;
/*
 * ============================================================================
 * INHERITANCE IN JAVA (Vehicle Example)
 * ============================================================================
 * - Inheritance allows a Child class to acquire all properties (variables)
 *   and behaviors (methods) of a Parent class using the 'extends' keyword.
 * - Purpose: Code reusability (no need to rewrite colour, gear, engine, brakes)
 *   and adding new features (like ccRpm / audioSystem) in the child class.
 * ============================================================================
 */


/*
 * ============================================================================
 * MULTIPLE INHERITANCE: JAVA vs. C++
 * ============================================================================
 *
 * 1. IN JAVA:
 *    - Classes:    NOT allowed ('class Z extends X, Y' -> Compile Error).
 *    - Why?        To avoid the "Diamond Problem" (ambiguity if both class X
 *                  and class Y define a method with the same name).
 *    - Workaround: Use INTERFACES instead ('class Z implements X, Y').
 *
 * 2. IN C++:
 *    - Classes:    ALLOWED ('class Z : public X, public Y { ... };').
 *    - Ambiguity:  If both X and Y have the same method, C++ resolves it using
 *                  the scope resolution operator (obj.X::show();) or 'virtual'
 *                  inheritance.
 * ============================================================================
 */


// 2. CHILD CLASS (New Generation Vehicle)
public class NewGenVehicle extends ParentVehicle {

    // New feature added specifically to the New Generation Vehicle
    public void ccRpm() {
        System.out.println("New Generation CC & RPM engine specs implemented");
    }

    public static void main(String[] args) {
        // Create an object of the Child class
        NewGenVehicle car = new NewGenVehicle();

        // Accessing Parent class variable and methods
        System.out.println("Vehicle Colour: " + car.colour);
        car.gear();
        car.engine();
        car.brakes();

        // Accessing Child class's own new method
        car.ccRpm();
    }
    
}
