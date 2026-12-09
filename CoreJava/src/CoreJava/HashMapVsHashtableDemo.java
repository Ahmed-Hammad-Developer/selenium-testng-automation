/*
 * ============================================================================
 * DIFFERENCE BETWEEN HashMap AND Hashtable (Notes from Your Slide)
 * ============================================================================
 *
 * 1. SYNCHRONIZATION / THREAD SAFETY:
 *    - HashMap:   Non-synchronized & NOT thread-safe -> Faster; best for
 *                 single-threaded / standard applications.
 *    - Hashtable: Synchronized & thread-safe -> Slower; used in multi-threaded
 *                 applications where multiple threads modify data concurrently.
 *
 * 2. NULL KEYS & NULL VALUES:
 *    - HashMap:   Allows ONE 'null' key and ANY number of 'null' values.
 *    - Hashtable: Does NOT allow any 'null' key or 'null' value (throws
 *                 NullPointerException immediately at runtime).
 *
 * 3. ITERATING THE VALUES:
 *    - HashMap:   Uses 'Iterator' (via entrySet() / keySet()).
 *    - Hashtable: Uses 'Enumeration' (via elements() / keys()) — just like
 *                 Vector — in addition to Iterator.
 * ============================================================================
 */

package CoreJava;

import java.util.Enumeration;
import java.util.HashMap;
import java.util.Hashtable;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public class HashMapVsHashtableDemo {

    public static void main(String[] args) {

        // ====================================================================
        // 1. HashMap (Non-synchronized, allows null, uses Iterator)
        // ====================================================================
        System.out.println("--- 1. HashMap Demo ---");
        HashMap<Integer, String> hm = new HashMap<Integer, String>();
        hm.put(1, "Java");
        hm.put(2, "Selenium");
        hm.put(null, "NullKeyAllowed");   // WORKS: 1 null key allowed
        hm.put(3, null);                  // WORKS: multiple null values allowed
        hm.put(4, null);

        // Iterating HashMap using Iterator
        Set<Map.Entry<Integer, String>> sn = hm.entrySet();
        Iterator<Map.Entry<Integer, String>> it = sn.iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> mp = it.next();
            System.out.println("Key: " + mp.getKey() + " -> Value: " + mp.getValue());
        }

        // ====================================================================
        // 2. Hashtable (Synchronized, NO nulls allowed, uses Enumeration)
        // ====================================================================
        System.out.println("\n--- 2. Hashtable Demo ---");
        Hashtable<Integer, String> ht = new Hashtable<Integer, String>();
        ht.put(101, "TestNG");
        ht.put(102, "Maven");
        ht.put(103, "Jenkins");

        // ht.put(null, "Test"); // RUNTIME ERROR: NullPointerException!
        // ht.put(104, null);    // RUNTIME ERROR: NullPointerException!

        // Iterating Hashtable values using Enumeration (legacy cursor like Vector)
        Enumeration<String> e = ht.elements();
        while (e.hasMoreElements()) {
            System.out.println("Hashtable Value (via Enumeration): " + e.nextElement());
        }
    }
}

/*
 * ============================================================================
 * INTERVIEW CHEAT SHEET: HashMap vs. Hashtable
 * ============================================================================
 *   1. Thread Safe?   HashMap = No  | Hashtable = Yes (Synchronized)
 *   2. Null Allowed?  HashMap = Yes (1 null key, many null values) | Hashtable = No
 *   3. Cursor Used?   HashMap = Iterator | Hashtable = Enumeration & Iterator
 *   4. Modern Tip:    For modern multi-threaded apps, ConcurrentHashMap is
 *                     preferred over legacy Hashtable.
 * ============================================================================
 */
