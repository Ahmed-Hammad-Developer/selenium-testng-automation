/*
 * ============================================================================
 * REAL-WORLD PACKAGE EXAMPLE: 'payment' & 'coupon' PACKAGES
 * ============================================================================
 *
 * SCENARIO (From Your Notes):
 *   1. 'coupon' package  -> Contains 'BuyClass' to handle promo/coupon codes.
 *   2. 'payment' package -> Contains 'PaymentPage' where the user enters
 *                           details and clicks/triggers 'BuyClass' to apply
 *                           discounts before completing checkout.
 *
 * HOW THEY CONNECT:
 *   - Because 'PaymentPage' and 'BuyClass' are in DIFFERENT packages,
 *     'BuyClass' must be declared 'public', and 'PaymentPage' must use:
 *     import coupon.BuyClass;
 * ============================================================================
 */

// 1. Declare the 'coupon' package
package coupon;

// Must be 'public' so classes in the 'payment' package can import and use it
public class BuyClass {

    // Method to validate and apply a coupon discount
    public double applyCoupon(String couponCode, double originalPrice) {
        System.out.println("[Coupon Package] Checking coupon code: " + couponCode);

        if ("SAVE20".equalsIgnoreCase(couponCode)) {
            double discountedPrice = originalPrice * 0.80; // 20% off
            System.out.println("[Coupon Package] Valid coupon! 20% discount applied.");
            return discountedPrice;
        } else {
            System.out.println("[Coupon Package] Invalid or no coupon applied.");
            return originalPrice;
        }
    }
}
