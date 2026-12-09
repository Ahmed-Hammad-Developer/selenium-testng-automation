package CoreJava;


/*
 * ============================================================================
 * METHOD OVERLOADING vs. METHOD OVERRIDING IN JAVA
 * ============================================================================
 *
 * 1. METHOD OVERLOADING (Compile-Time Polymorphism):
 *    - Same method name, DIFFERENT parameter list (count, type, or order).
 *    - Happens within the same class.
 *    - Decided by the compiler based on the arguments passed.
 *
 * 2. METHOD OVERRIDING (Runtime Polymorphism):
 *    - Same method name, EXACT SAME parameter list.
 *    - Happens across Parent and Child classes using inheritance ('extends').
 *    - Child class replaces/upgrades the Parent class's implementation.
 *    - Decided at runtime based on the actual object ('new Child()').
 * ============================================================================
 */

class ParentVehicle1 {
    // Method to be overridden
    public void engine() {
        System.out.println("Parent: Standard 1500cc Engine");
    }
}

public class ChildVehicle extends ParentVehicle1 {

    // 1. OVERRIDING: Same name and same parameters as ParentVehicle.engine()
    @Override
    public void engine() {
        System.out.println("Child: Upgraded Turbo 2000cc Engine");
    }

    // 2. OVERLOADING: Same name 'getData', but DIFFERENT parameters
    public void getData(int speed) {
        System.out.println("Speed: " + speed + " km/h");
    }

    public void getData(String mode) {
        System.out.println("Drive Mode: " + mode);
    }

    public static void main(String[] args) {
        // Runtime polymorphism (Overriding)
        ChildVehicle v = new ChildVehicle();
        v.engine(); // Calls ChildVehicle's overridden method

        // Compile-time polymorphism (Overloading)
        ChildVehicle cv = new ChildVehicle();
        cv.getData(120);      // Calls getData(int)
        cv.getData("Sport");  // Calls getData(String)
    }
}
