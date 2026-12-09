// 1. Declare the 'payment' package
package payment;

// 2. Import 'BuyClass' from the 'coupon' package (Different Package Rule)
import coupon.BuyClass;

public class PaymentPage {

    public void checkout(double amount, String couponCode) {
        System.out.println("[Payment Package] Entered payment details. Initial Total: $" + amount);

        // 3. Create an object of 'BuyClass' (imported from 'coupon' package)
        //    to handle the coupon click/action on the payment page
        System.out.println("[Payment Package] Clicking BuyClass to process coupon...");
        BuyClass buy = new BuyClass();
        double finalAmount = buy.applyCoupon(couponCode, amount);

        System.out.println("[Payment Package] Final Amount Charged: $" + finalAmount);
    }

    public static void main(String[] args) {
        PaymentPage page = new PaymentPage();
        page.checkout(100.0, "SAVE20");
    }
}

/*
 * ============================================================================
 * EXPECTED OUTPUT & KEY TAKEAWAYS
 * ============================================================================
 *
 * OUTPUT:
 *   [Payment Package] Entered payment details. Initial Total: $100.0
 *   [Payment Package] Clicking BuyClass to process coupon...
 *   [Coupon Package] Checking coupon code: SAVE20
 *   [Coupon Package] Valid coupon! 20% discount applied.
 *   [Payment Package] Final Amount Charged: $80.0
 *
 * REVISION RULES APPLIED HERE:
 *   1. Different Packages ('payment' vs 'coupon') -> Requires 'import coupon.BuyClass;'
 *   2. Public Visibility -> Both 'BuyClass' and 'applyCoupon()' are 'public' so
 *      'PaymentPage' can access them across package boundaries.
 *   3. Modular Design -> Coupon logic stays isolated in 'coupon', while checkout
 *      flow stays clean inside 'payment'.
 * ============================================================================
 */
