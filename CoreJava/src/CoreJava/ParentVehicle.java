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

// 1. PARENT CLASS (Existing Generation Vehicle)
class ParentVehicle {
    String colour = "Red";

    public void gear() {
        System.out.println("Gear mechanism implemented");
    }

    public void engine() {
        System.out.println("Engine implemented");
    }

    public void brakes() {
        System.out.println("Brakes implemented");
    }
}
