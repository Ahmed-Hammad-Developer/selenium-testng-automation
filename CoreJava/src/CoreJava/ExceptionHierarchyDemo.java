/*
 * ============================================================================
 * JAVA EXCEPTION HIERARCHY & TYPES (Visual Diagram + Revision Notes)
 * ============================================================================
 *
 *                            java.lang.Throwable
 *                                     |
 *             +-----------------------+-----------------------+
 *             |                                               |
 *             v                                               v
 *      java.lang.Error                               java.lang.Exception
 *  (Serious JVM/System issues;                                |
 *   do NOT catch in code)                 +-------------------+-------------------+
 *   - OutOfMemoryError                    |                                       |
 *   - StackOverflowError                  v                                       v
 *   - VirtualMachineError        CHECKED EXCEPTIONS                   UNCHECKED EXCEPTIONS
 *                                  (Compile-Time)                      (RuntimeException)
 *                                - IOException                       - ArithmeticException
 *                                - FileNotFoundException             - NullPointerException
 *                                - SQLException                      - ArrayIndexOutOfBoundsException
 *                                - InterruptedException              - NumberFormatException
 *                                                                    - IllegalArgumentException
 *
 * ============================================================================
 * KEY DIFFERENCES AT A GLANCE
 * ============================================================================
 *
 * 1. CHECKED EXCEPTIONS (Compile-Time Exceptions):
 *    - Checked by the compiler BEFORE the program runs.
 *    - Code will NOT compile unless handled with 'try-catch' or 'throws'.
 *    - Caused by external factors (missing files, DB failures, network drops).
 *
 * 2. UNCHECKED EXCEPTIONS (Runtime Exceptions):
 *    - Inherit from 'RuntimeException'; NOT checked at compile time.
 *    - Program compiles fine, but crashes at runtime if unhandled.
 *    - Caused by programming/logic bugs (dividing by 0, null objects, bad index).
 *
 * 3. ERRORS (java.lang.Error):
 *    - Irrecoverable JVM or hardware failures (running out of RAM, infinite
 *      recursion). Should be fixed in architecture/code, not caught.
 *
 * 4. USER-DEFINED (CUSTOM) EXCEPTIONS:
 *    - Created by extending 'Exception' (checked) or 'RuntimeException' (unchecked)
 *      for business rules (e.g., InsufficientBalanceException).
 * ============================================================================
 */

package CoreJava;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

// Custom (User-Defined) Exception Example
class InvalidAgeException extends Exception {
    public InvalidAgeException(String message) {
        super(message);
    }
}

public class ExceptionHierarchyDemo {

    // Method using 'throws' to declare a Checked / Custom exception
    public static void validateAge(int age) throws InvalidAgeException {
        if (age < 18) {
            // 'throw' manually triggers an exception object
            throw new InvalidAgeException("Age must be 18 or older to register.");
        }
        System.out.println("Registration successful!");
    }

    public static void main(String[] args) {

        // --------------------------------------------------------------------
        // 1. YOUR NOTES EXAMPLE: 'try-catch' with Division & Purchase Retry
        //    - One 'try' block can be followed by multiple 'catch' blocks.
        //    - 'Exception e' is the general parent class that catches all
        //      exceptions if a specific catch block isn't matched first.
        // --------------------------------------------------------------------
        int b = 7;
        int c = 0;

        try {
            // Purchase failed / risky math operation (division by zero)
            int k = b / c;
            System.out.println(k);
        } catch (ArithmeticException et) {
            // Specific catch block (must come BEFORE general 'Exception e')
            System.out.println("I catched the Arithmetic/exception");
        } catch (Exception e) {
            // Retry again / fallback handling for any other general exception
            System.out.println("I catched the error/exception");
        }

        // --------------------------------------------------------------------
        // 2. UNCHECKED EXCEPTION: NullPointerException
        // --------------------------------------------------------------------
        try {
            String str = null;
            System.out.println(str.toUpperCase()); // Calling method on null
        } catch (NullPointerException e) {
            System.out.println("[Unchecked - NullPointerException] Object is null.");
        }

        // --------------------------------------------------------------------
        // 3. UNCHECKED EXCEPTION: ArrayIndexOutOfBoundsException
        // --------------------------------------------------------------------
        try {
            int[] arr = {1, 2, 3};
            System.out.println(arr[10]); // Index 10 is out of bounds (max is 2)
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("[Unchecked - ArrayIndexOutOfBoundsException] Invalid index.");
        }

        // --------------------------------------------------------------------
        // 4. CHECKED EXCEPTION: FileNotFoundException (Forced by compiler)
        // --------------------------------------------------------------------
        try {
            File file = new File("missing_file.txt");
            Scanner sc = new Scanner(file);
            sc.close();
        } catch (FileNotFoundException e) {
            System.out.println("[Checked - FileNotFoundException] File does not exist.");
        }

        // --------------------------------------------------------------------
        // 5. CUSTOM (USER-DEFINED) EXCEPTION: InvalidAgeException
        // --------------------------------------------------------------------
        try {
            validateAge(15);
        } catch (InvalidAgeException e) {
            System.out.println("[Custom Exception] " + e.getMessage());
        } finally {
            // Always executes whether an exception happened or not, for example delete the cookies and close the s
            System.out.println("[Finally Block] Execution finished; resources closed.");
        }
    }
}

/*
 * ============================================================================
 * EXCEPTION HANDLING KEYWORDS & RULES CHEAT SHEET
 * ============================================================================
 *   - try     -> Block of code monitored for exceptions (e.g., purchase step).
 *   - catch   -> Handles the exception so the script/program recovers (e.g., retry).
 *   - Multiple catch rule -> Always place specific child exceptions (like
 *                ArithmeticException) BEFORE the parent 'Exception e', or the
 *                compiler throws an "unreachable catch block" error.
 *   - finally -> Always runs (even if browser/script fails—used to close
 *                drivers, files, or DB connections; skipped only on System.exit(0)).
 *   - throw   -> Explicitly throws one exception instance inside a method.
 *   - throws  -> Declares in a method header that it can pass an exception
 *                to the calling method.
 * ============================================================================
 */
