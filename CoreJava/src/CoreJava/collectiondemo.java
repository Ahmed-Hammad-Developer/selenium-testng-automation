
/*
 * ============================================================================
 * AMAZON INTERVIEW QUESTION: FIND UNIQUE NUMBER & FREQUENCY IN AN ARRAY
 * ============================================================================
 *
 * PROBLEM STATEMENT:
 *   Given array: int a[] = {4, 5, 5, 5, 4, 6, 6, 9, 4};
 *   1. Count how many times each distinct number appears.
 *   2. Identify and print the unique number (appears only once -> 9).
 *
 * HOW THE ALGORITHM WORKS (Using ArrayList as a "Seen" Tracker):
 *   1. Outer loop ('i') picks each element in the array one by one.
 *   2. Check '!ab.contains(a[i])':
 *      - If NOT in ArrayList 'ab', add it to 'ab' and start counter 'k = 1'.
 *      - Inner loop ('j = i + 1') scans the rest of the array for matches,
 *        incrementing 'k' every time a duplicate is found.
 *   3. IMPORTANT RULE: The 'if (k == 1)' check MUST be placed AFTER the inner
 *      'j' loop finishes—otherwise it checks too early before all duplicates
 *      have been counted!
 * ============================================================================
 */

package CoreJava;

import java.util.ArrayList;

public class collectiondemo {

    public static void main(String[] args) {

        int a[] = {4, 5, 5, 5, 4, 6, 6, 9, 4};  // Print unique number from the list- Amazon,  //print the string in reverse 

        // ArrayList tracks numbers we have already counted so we don't repeat them
        ArrayList<Integer> ab = new ArrayList<Integer>();

        for (int i = 0; i < a.length; i++) {
            int k = 0;

            // Process this number only if we haven't counted it yet
            if (!ab.contains(a[i])) {
                ab.add(a[i]); // Mark number as seen
                k++;          // Count this first occurrence

                // Scan remaining elements to count duplicates
                for (int j = i + 1; j < a.length; j++) {
                    if (a[i] == a[j]) {
                        k++;
                    }
                } // <--- Inner 'j' loop MUST close here!

                // Print frequency of each distinct number
                System.out.println(a[i] + " appears " + k + " time(s)");

                // Now that the inner loop is done, safely check if count is 1
                if (k == 1) {
                    System.out.println("--> " + a[i] + " is the unique number!");
                }
            }
        }
    }
}

/*
 * ============================================================================
 * EXPECTED OUTPUT
 * ============================================================================
 *   4 appears 3 time(s)
 *   5 appears 3 time(s)
 *   6 appears 2 time(s)
 *   9 appears 1 time(s)
 *   --> 9 is the unique number!
 * ============================================================================
 */

