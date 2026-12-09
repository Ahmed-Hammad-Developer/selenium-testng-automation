package payment;

import coupon.CouponVault;

// Extends CouponVault to demonstrate 'protected' access across packages
public class CheckoutProcessor extends CouponVault {

    public void processOrder(double amount) {
        // 1. PUBLIC -> WORKS everywhere
        double finalTotal = applyPromo(amount);
        System.out.println("[Public] Final price: $" + finalTotal);

        // 2. PROTECTED -> WORKS because CheckoutProcessor is a SUBCLASS of CouponVault
        double subTotal = calculateDiscount(amount);
        System.out.println("[Protected] Subclass discount check: $" + subTotal);

        // 3. DEFAULT -> COMPILE ERROR: Not visible outside 'coupon' package
        // internalAudit();

        // 4. PRIVATE -> COMPILE ERROR: Not visible outside 'CouponVault' class
        // System.out.println(secretDiscountRate);
    }

    public static void main(String[] args) {
        CheckoutProcessor processor = new CheckoutProcessor();
        processor.processOrder(100.0);
    }
}
