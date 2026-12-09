/*
 * ============================================================================
 * IMPORTANCE OF ACCESS MODIFIERS IN JAVA
 * ============================================================================
 *
 * WHY WE USE THEM:
 *   1. Data Hiding (Encapsulation): Protect sensitive variables from direct
 *      modification using 'private'.
 *   2. Modular Boundaries: Control what other packages ('payment') can see
 *      and call inside the 'coupon' package.
 *   3. Safe Inheritance: Allow child classes in other packages to reuse
 *      specific logic via 'protected' without exposing it publicly.
 * ============================================================================
 */

package coupon;

public class CouponVault {

    // 1. PRIVATE: Accessible ONLY inside CouponVault (protects secret formula)
    private double secretDiscountRate = 0.20;

    // 2. DEFAULT (No keyword): Accessible ONLY by classes inside 'coupon' package
    void internalAudit() {
        System.out.println("[Default] Auditing coupon usage inside 'coupon' package.");
    }

    // 3. PROTECTED: Accessible inside 'coupon' package + SUBCLASSES in other packages
    protected double calculateDiscount(double price) {
        return price * (1 - secretDiscountRate); // Uses private variable safely
    }

    // 4. PUBLIC: Accessible from ANYWHERE (any class, any package)
    public double applyPromo(double price) {
        internalAudit(); // Allowed: same class
        return calculateDiscount(price);
    }
}
