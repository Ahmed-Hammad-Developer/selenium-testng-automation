package CoreJava;


/*
 * ============================================================================
 * INTERFACE vs. CLASS IN JAVA (Traffic Light Example)
 * ============================================================================
 *
 * 1. INTERFACE (The Rulebook / Contract):
 *    - An interface lists method signatures (what to do) WITHOUT a body 
 *      (no curly braces { } or code inside).
 *    - Example from your notes:
 *         interface TrafficRules {
 *             void green();
 *             void red();
 *             void flashingYellow();
 *         }
 *    - It only defines the rules that every traffic system must follow.
 *
 * 2. CLASS (The Actual Implementation):
 *    - A class uses the 'implements' keyword to adopt an interface and MUST 
 *      provide the actual code body { ... } for every method in it.
 *    - Example from your notes:
 *         class Australia implements TrafficRules {
 *             public void green() {
 *                 // Actual code for Australia's green light goes here
 *             }
 *             public void red() {
 *                 // Actual code for Australia's red light goes here
 *             }
 *             public void flashingYellow() {
 *                 // Actual code for Australia's flashing yellow goes here
 *             }
 *         }
 *
 * 3. KEY DIFFERENCE:
 *    - Interface = Method declarations ONLY (no body).
 *    - Class     = Full method definitions WITH a body { ... }.
 * ============================================================================
 */

public interface InterfaceClass {
	int a = 4 ; // all variables defined in the interface are public in nature
	              public void green();
	              public void red();
	              public void flashingYellow();
}
