package CoreJava;

/*
 * ============================================================================
 * THE 'super' KEYWORD IN JAVA
 * ============================================================================
 *
 * 1. WHAT IS 'super'?
 *    - A reference variable that points to the immediate PARENT class object.
 *    - Used inside a Child class whenever Parent and Child share the same
 *      variable name or method name, or to invoke a Parent constructor.
 *
 * 2. THREE USES OF 'super':
 *    a) super.variableName -> Accesses Parent's instance variable.
 *    b) super.methodName() -> Calls Parent's overridden method.
 *    c) super()            -> Calls Parent's constructor.
 *
 * 3. IMPORTANT RULE FOR super():
 *    - super() or super(args) MUST be the VERY FIRST statement inside the
 *      Child class constructor (otherwise Java throws a compile-time error).
 *    - If you don't write super(), Java automatically inserts a hidden
 *      no-argument super() call on line 1 of every child constructor.
 * ============================================================================
 */

class ParentDemo {
    String name = "Parent Class Variable";

    // Parent Constructor
    public ParentDemo() {
        System.out.println("1. Parent class constructor executed");
    }

    public void getData() {
        System.out.println("I am in Parent class method");
    }
}

public class superKeyword extends ParentDemo {
    String name = "Child Class Variable"; // Same variable name as Parent

    // Child Constructor
    public superKeyword() {
        super(); // Calls ParentDemo() constructor (must be on line 1)
        System.out.println("2. Child class constructor executed");
    }

    public void getStringData() {
        System.out.println(name);       // Prints Child's variable
        System.out.println(super.name); // Prints Parent's variable
    }

    @Override
    public void getData() {
        super.getData(); // Calls Parent's getData() first
        System.out.println("I am in Child class method");
    }

    public static void main(String[] args) {
        superKeyword cd = new superKeyword();
        System.out.println("---");
        cd.getStringData();
        System.out.println("---");
        cd.getData();
    }
}
