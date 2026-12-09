/*
 * ============================================================================
 * OOPS INTERVIEW QUESTIONS & ANSWERS (All 12 Questions from Your Notes)
 * ============================================================================
 *
 * Q1. What are the core concepts of OOPS?
 *     - OOPS core concepts are:
 *         1. Abstraction
 *         2. Encapsulation
 *         3. Polymorphism
 *         4. Inheritance
 *         5. Composition
 *         6. Association
 *         7. Aggregation
 *
 * Q2. What is Abstraction?
 *     - Abstraction is an OOPS concept to construct the structure of real-world
 *       objects. During this construction, only the general states and behaviors
 *       are taken and more specific states and behaviors are left aside for
 *       the implementers.
 *
 * Q3. What is Encapsulation?
 *     - Encapsulation is an OOPS concept to create and define the permissions
 *       and restrictions of an object and its member variables and methods.
 *     - A very simple example is making the member variables of a class
 *       'private' and providing 'public' getter and setter methods.
 *     - Java provides four types of access level modifiers:
 *       public, protected, no modifier (default), and private.
 *
 * Q4. What is the difference between Abstraction and Encapsulation?
 *     - Principle: "Program to interfaces, not implementations" is the
 *       principle for Abstraction, and "Encapsulate what varies" is the OO
 *       principle for Encapsulation.
 *     - Purpose: Abstraction provides a general structure of a class and
 *       leaves the details for the implementers. Encapsulation creates and
 *       defines the permissions and restrictions of an object and its member
 *       variables and methods.
 *     - Implementation: Abstraction is implemented in Java using 'interface'
 *       and 'abstract class', while Encapsulation is implemented using four
 *       types of access level modifiers (public, protected, no modifier, private).
 *
 * Q5. What is Polymorphism?
 *     - Polymorphism is the occurrence of something in various forms.
 *     - Java supports various forms of polymorphism like:
 *         * Polymorphic reference variables
 *         * Polymorphic methods
 *         * Polymorphic return types
 *         * Polymorphic argument types
 *
 * Q6. What is Inheritance?
 *     - When a subclass inherits the states and behaviors of its superclass,
 *       it is known as inheritance (achieved using 'extends').
 *
 * Q7. What is multiple inheritance?
 *     - A child class inheriting states and behaviors from multiple parent
 *       classes is known as multiple inheritance.
 *
 * Q8. What is the diamond problem in inheritance?
 *     - Suppose class A has two subclasses B and C, and a class D has two
 *       superclasses B and C:
 *
 *                    [ Class A ]  <-- defines method()
 *                     /       \
 *                    v         v
 *              [ Class B ] [ Class C ]  <-- BOTH override method()
 *                    \         /
 *                     v       v
 *                    [ Class D ]  <-- Which method() does D inherit: B or C?
 *
 *     - If a method present in A is overridden by both B and C, but not by D,
 *       then from which class will D inherit that method—B or C? This ambiguity
 *       problem is known as the diamond problem.
 *
 * Q9. Why does Java not support multiple inheritance?
 *     - Java was designed to be a simple language, and multiple inheritance
 *       introduces complexities like the diamond problem.
 *     - Inheriting states or behaviors from two different types of classes is
 *       very rare in reality and can be achieved easily through object
 *       association (composition).
 *
 * Q10. What is Static Binding and Dynamic Binding?
 *      - Static (or Early) Binding: Resolved at COMPILE TIME.
 *        Example: Method Overloading.
 *      - Dynamic (or Late / Virtual) Binding: Resolved at RUN TIME.
 *        Example: Method Overriding.
 *
 * Q11. What is a Class?
 *      - A class is the specification or template (blueprint) of an object.
 *
 * Q12. What is an Object?
 *      - An object is an instance of a class.
 * ============================================================================
 */

package CoreJava;

// ============================================================================
// ABSTRACTION ("Program to interfaces, not implementations")
// ============================================================================
interface PaymentGateway {
    void pay(double amount); // General structure; details left to implementers
}

// ============================================================================
// ENCAPSULATION ("Encapsulate what varies" using private + getters/setters)
// ============================================================================
class Account {
    private double balance; // Restricted access

    public Account(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
        }
    }
}

// ============================================================================
// INHERITANCE & POLYMORPHISM (Static Binding vs. Dynamic Binding)
// ============================================================================
class BaseCard implements PaymentGateway {

    // DYNAMIC BINDING (Method Overriding -> Resolved at Runtime)
    @Override
    public void pay(double amount) {
        System.out.println("[BaseCard - Runtime] Paying $" + amount);
    }

    // STATIC BINDING (Method Overloading -> Resolved at Compile Time)
    public void generateReceipt(int transactionId) {
        System.out.println("[Static Binding] Receipt ID: #" + transactionId);
    }

    public void generateReceipt(int transactionId, String email) {
        System.out.println("[Static Binding] Receipt ID: #" + transactionId + " sent to " + email);
    }
}

class CreditCard extends BaseCard {

    // Overridden method -> Resolved dynamically at runtime
    @Override
    public void pay(double amount) {
        System.out.println("[CreditCard - Runtime] Paying $" + amount + " with 2% cashback!");
    }
}

// ============================================================================
// OBJECT ASSOCIATION / COMPOSITION (Java's alternative to Multiple Inheritance)
// ============================================================================
class CheckoutService {
    private Account userAccount;          // Association / Composition ("HAS-A")
    private PaymentGateway paymentMethod; // Polymorphic reference variable

    public CheckoutService(Account userAccount, PaymentGateway paymentMethod) {
        this.userAccount = userAccount;
        this.paymentMethod = paymentMethod;
    }

    // Polymorphic argument type (accepts any PaymentGateway implementation)
    public void updatePaymentMethod(PaymentGateway newMethod) {
        this.paymentMethod = newMethod;
    }

    public void processOrder(double price) {
        System.out.println("Account Balance: $" + userAccount.getBalance());
        paymentMethod.pay(price);
    }
}

// ============================================================================
// MAIN RUNNER CLASS
// ============================================================================
public class OopsAllQuestionsDemo {

    public static void main(String[] args) {

        // Class & Object + Encapsulation
        Account myAccount = new Account(500.00);
        myAccount.deposit(150.00);

        // Polymorphic Reference Variable (Parent type -> Child object)
        BaseCard card = new CreditCard();

        // Dynamic Binding (Runtime -> calls CreditCard.pay)
        card.pay(120.00);

        // Static Binding (Compile Time -> Method Overloading)
        card.generateReceipt(1001);
        card.generateReceipt(1001, "user@example.com");

        // Object Association in action
        System.out.println("\n--- Checkout Service (Object Association) ---");
        CheckoutService service = new CheckoutService(myAccount, card);
        service.processOrder(120.00);
    }
}
