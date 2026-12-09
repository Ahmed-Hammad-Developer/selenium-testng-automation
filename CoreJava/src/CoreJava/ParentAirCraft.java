package CoreJava;

/*
 * ============================================================================
 * ABSTRACT CLASS vs. INTERFACE IN JAVA (ParentAirCraft Example)
 * ============================================================================
 *
 * 1. WHAT IS ABSTRACTION?
 *    - Hiding internal implementation details and showing only functionality
 *      (focusing on WHAT an object does rather than HOW it does it).
 *
 * 2. ABSTRACT CLASS (Partial Abstraction):
 *    - Declared with the 'abstract' keyword (e.g., public abstract class ParentAirCraft).
 *    - Can contain BOTH:
 *        a) Concrete (non-abstract) methods WITH a body { ... }:
 *           -> engine() and safetyGuidelines() already have code that all
 *              airlines/child classes must follow.
 *        b) Abstract methods WITHOUT a body:
 *           -> public abstract void bodyColor();
 *           -> Every airline has a different logo/color, so each child class
 *              MUST override and implement bodyColor() itself.
 *    - Note: You CANNOT create an object directly from an abstract class
 *      (e.g., new ParentAirCraft() gives a compile error). A child class must
 *      'extends ParentAirCraft' first.
 *
 * 3. NOTE ON 'private' IN YOUR CODE COMMENT:
 *    - A concrete method inside an abstract class CAN actually be 'private'
 *      (useful as a helper method inside that class), though child classes
 *      won't inherit it.
 *    - An ABSTRACT method (like 'abstract void bodyColor()') CANNOT be 'private'
 *      because child classes must be able to see and override it.
 *
 * 4. ABSTRACT CLASS vs. INTERFACE:
 *    - Abstract Class = Partial abstraction (mix of methods with & without body).
 *                       Child classes use 'extends'.
 *    - Interface      = 100% abstraction (methods without body by default).
 *                       Classes use 'implements'.
 * ============================================================================
 */

/*
 * ============================================================================
 * DIFFERENCES BETWEEN ABSTRACT CLASSES & INTERFACES
 * ============================================================================
 *
 * INTERFACE:
 *   1) Contains only abstract methods (methods without a body) by default.
 *      (Note: From Java 8+, interfaces can also have 'default' and 'static'
 *      methods with a body, and Java 9+ allows 'private' helper methods.)
 *   2) Access specifiers for methods in an interface must be 'public'
 *      (implicitly 'public abstract' even if you don't write them).
 *   3) Variables defined in an interface are always 'public', 'static',
 *      and 'final' (constants).
 *   4) To use/implement an interface, a class uses the 'implements' keyword.
 *
 * ABSTRACT CLASS:
 *   1) Can contain abstract methods (no body), concrete methods (with body),
 *      or both.
 *   2) Access specifiers for methods: any access specifier is allowed
 *      ('public', 'protected', default), EXCEPT 'private' for abstract
 *      methods (since child classes must inherit and override them).
 *   3) Variables can have any access specifier ('public', 'protected',
 *      default, or 'private') and do not have to be static or final.
 *   4) To inherit an abstract class, a child class uses the 'extends' keyword
 *      (note: point 5 in the slide has a typo saying 'implements').
 * ============================================================================
 */

public abstract class ParentAirCraft {

	public void engine()
	{
		System.out.println("Follow Engine Guidelines" ); 
	}
	
	public void safetyGuidelines()
	{
		System.out.println("Follow Safety Guidelines" ); 
	}
	
//    private void safetyGuidelines() // private not allowed for the method that defined in abstract class 
//	{
//		System.out.println("Follow Safety Guidelines" ); 
//	}
	public abstract void bodyColor();
}
