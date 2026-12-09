/*
 * ============================================================================
 * JAVA COLLECTIONS FRAMEWORK (Visual Hierarchy + Notes from Your Slides)
 * ============================================================================
 *
 * WHAT IS IT?
 *   - A built-in framework in 'java.util' containing interfaces and classes
 *     to store, retrieve, manipulate, and process groups of data efficiently.
 *
 * HIERARCHY DIAGRAM:
 *
 *            java.util.Collection (Interface)             java.util.Map (Interface)
 *                         |                               (Separate hierarchy:
 *         +---------------+---------------+                Key -> Value pairs)
 *         |                               |                        |
 *         v                               v                        v
 *       List                             Set                    - HashMap
 *  (Ordered sequence;              (No duplicates;              - LinkedHashMap
 *   allows duplicates)              no order guarantee)         - TreeMap
 *         |                               |
 *         +-> ArrayList                   +-> HashSet
 *         +-> LinkedList                  +-> LinkedHashSet
 *         +-> Vector                      +-> TreeSet
 *
 * ============================================================================
 * SUMMARY OF THE 3 CORE INTERFACES
 * ============================================================================
 *
 * 1. LIST (Ordered Sequence + Duplicates Allowed):
 *    - Maintains insertion order (indexed: 0, 1, 2...).
 *    - Allows duplicate elements.
 *    - Implementing Classes: ArrayList, LinkedList, Vector.
 *
 * 2. SET (Unique Elements Only + Unordered):
 *    - CANNOT contain duplicate elements (duplicates are ignored).
 *    - Makes no guarantee on iteration order (HashSet is unordered;
 *      LinkedHashSet keeps insertion order; TreeSet sorts automatically).
 *    - Implementing Classes: HashSet, LinkedHashSet, TreeSet.
 *
 * 3. MAP (Key-Value Pairs + Unique Keys):
 *    - Maps unique keys to values (Key -> Value).
 *    - CANNOT contain duplicate keys (updating an existing key overwrites its value).
 *    - Implementing Classes: HashMap, TreeMap, LinkedHashMap.
 * ============================================================================
 */

package CoreJava;

// Import interfaces and classes from the built-in 'java.util' package
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Set;

public class CollectionsFrameworkDemo {

    public static void main(String[] args) {

        // ====================================================================
        // 1. LIST INTERFACE -> ArrayList (Ordered & Allows Duplicates)
        // ====================================================================
    	//can accept duplicate values //ArraList,LinkedList,vector- Implementing List interface 
    	//array have fixed size where as arraylist can grow dynamicaly 
    	//you can access and insert any value in any index private
        System.out.println("--- 1. LIST (ArrayList) ---");
        List<String> students = new ArrayList<>();
        students.add("Rahul");
        students.add("Sara");
        students.add("Rahul"); // Duplicate allowed!
        students.add(1, "John"); // Insert at specific index 1

        System.out.println("List elements: " + students);
        System.out.println("Element at index 0: " + students.get(0));
        students.remove("Sara");
        System.out.println("After removing 'Sara': " + students);
        System.out.println("Total size: " + students.size());
        
        // ArrayList a = new ArrayList(); // you need to add type of argument
        // ArrayList<Type> ensures type safety (Generics)
        ArrayList<String> a = new ArrayList<String>();
        a.add("Ahmed");
        a.add("Khaled"); // Removed leading space & fixed spelling
        a.add("Hammad"); // Removed leading space
        System.out.println(a); // [Ahmed, Khaled, Hammad]

        // Insert at index 0 (shifts existing elements to the right)
        a.add(0, "Mohamed");
        System.out.println(a); // [Mohamed, Ahmed, Khaled, Hammad]

        // Adding a duplicate at index 0, then removing index 0
        a.add(0, "Mohamed");
        a.remove(0);
        System.out.println(a); // [Mohamed, Ahmed, Khaled, Hammad]

        // Remove by exact object value (now matches "Hammad")
        a.remove("Hammad");
        System.out.println(a); // [Mohamed, Ahmed, Khaled]

        // Search & Index Lookup
        if (a.contains("Khaled")) {
            System.out.println("Yes, contains Khaled"); // Now prints!
        }
        System.out.println("Index of Khaled: " + a.indexOf("Khaled")); // Prints 2
        System.out.println("Size: " + a.size()); // Prints 3

        // Empty the entire list (a.clear() is preferred over a.removeAll(a))
        a.clear();
        System.out.println(a); // []
        System.out.println(a.contains("Khaled")); // false
        System.out.println(a.isEmpty()); // true

        // ====================================================================
        // 2. SET INTERFACE -> HashSet (No Duplicates & No Order Guarantee)
        // ====================================================================
        System.out.println("\n--- 2. SET (HashSet) ---");
        Set<String> countries = new HashSet<>();
        countries.add("India");
        countries.add("Egypt");
        countries.add("USA");
        countries.add("India"); // Duplicate ignored automatically!

        System.out.println("Set elements (unique, arbitrary order): " + countries);
        System.out.println("Contains 'Egypt'? " + countries.contains("Egypt"));
        countries.remove("USA");
        System.out.println("After removing 'USA': " + countries);

        /*
         * ============================================================================
         * SET INTERFACE & HASHSET + ITERATOR (Study Notes & Code Breakdown)
         * ============================================================================
         *
         * 1. SET INTERFACE IMPLEMENTATIONS:
         *    - HashSet:       Stores elements using hashing; NO order guarantee (random).
         *    - LinkedHashSet: Maintains insertion order (doubly-linked list + hash table).
         *    - TreeSet:       Stores elements in ascending sorted order (A-Z / 0-9).
         *
         * 2. CORE RULES OF HASHSET:
         *    - Rejects duplicates: Adding an existing value (like "INDIA" twice) is
         *      silently ignored; 'add()' returns false for duplicates.
         *    - No index access: Unlike ArrayList, there is NO 'hs.get(0)' method because
         *      elements are not stored by sequential index.
         *
         * 3. HOW ITERATOR WORKS:
         *    - 'hs.iterator()' creates a pointer positioned BEFORE the first element.
         *    - 'i.hasNext()' checks if another element exists (returns true/false).
         *    - 'i.next()' moves the pointer forward and returns that element.
         *    - Commonly used in Selenium WebDriver to switch between multiple browser
         *      tabs/windows via 'driver.getWindowHandles()' (which returns a Set<String>).
         * ============================================================================
         */


        // 1. Create a HashSet of Strings
        HashSet<String> hs = new HashSet<String>();

        // 2. Add elements (duplicates are automatically ignored)
        hs.add("USA");
        hs.add("UK");
        hs.add("INDIA");
        hs.add("he");
        hs.add("she");
        hs.add("INDIA"); // Duplicate! Will NOT be added a second time

        // 3. Print the entire Set (Order is arbitrary/random, size is 5, not 6)
        System.out.println("HashSet elements: " + hs);

        // Optional removal: returns true if element existed and was removed
        // System.out.println(hs.remove("UK"));

        // 4. Check if empty and check total unique count
        System.out.println("Is Set empty? " + hs.isEmpty()); // false
        System.out.println("Unique element count: " + hs.size()); // 5

        // 5. Traverse elements one by one using Iterator
        System.out.println("\n--- Iterating through HashSet ---");
        Iterator<String> i = hs.iterator();

        while (i.hasNext()) {
            System.out.println(i.next());
                }
        // ====================================================================
        // 3. MAP INTERFACE -> HashMap (Key-Value Pairs & Unique Keys)
        // ====================================================================
        System.out.println("\n--- 3. MAP (HashMap) ---");
        Map<Integer, String> employees = new HashMap<>();
        employees.put(101, "Alice");
        employees.put(102, "Bob");
        employees.put(103, "Charlie");
        employees.put(101, "David"); // Duplicate key 101 overwrites "Alice" with "David"

        System.out.println("Map entries: " + employees);
        System.out.println("Get value for key 102: " + employees.get(102));
        employees.remove(103);
        System.out.println("After removing key 103: " + employees);

        // Iterating through a Map using entrySet()
        for (Map.Entry<Integer, String> entry : employees.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " -> Value: " + entry.getValue());
        }
        /*
         * ============================================================================
         * MAP INTERFACE & HASHMAP + ENTRYSET + ITERATOR (Notes from Your Slide)
         * ============================================================================
         *
         * 1. WHAT IS A HASHMAP?
         *    - Stores data in Key -> Value pairs (e.g., Integer Key -> String Value).
         *    - Keys must be UNIQUE; values can be duplicated.
         *    - Does NOT guarantee insertion order (elements are stored by key hash).
         *    - Allows one 'null' key and multiple 'null' values (unlike Hashtable).
         *
         * 2. WHY USE 'entrySet()' WITH 'Iterator'?
         *    - 'HashMap' does NOT have its own '.iterator()' method because it is not
         *      part of the 'Collection' interface.
         *    - Calling 'hm.entrySet()' converts all Key-Value pairs into a 'Set' of
         *      'Map.Entry' objects so you can iterate through them.
         *    - Inside the loop, 'Map.Entry' gives you two methods:
         *        * mp.getKey()   -> Extracts the key
         *        * mp.getValue() -> Extracts the value
         *
         * 3. NOTE ON YELLOW WARNING SQUIGGLES IN YOUR SCREENSHOT:
         *    - Writing raw types like 'Set sn = hm.entrySet();' causes yellow compiler
         *      warnings ("raw type"). Using Generics ('Set<Map.Entry<Integer, String>>')
         *      eliminates those warnings and removes the need for type-casting.
         * ============================================================================
         */

        // 1. Create a HashMap with Integer keys and String values
        HashMap<Integer, String> hm = new HashMap<Integer, String>();

        // 2. Insert Key-Value pairs using put(key, value)
        hm.put(0, "hello");
        hm.put(1, "Gudbye");
        hm.put(42, "morning");
        hm.put(3, "evening");

        // 3. Retrieve a value by its key using get(key)
        System.out.println(hm.get(42)); // Prints: morning

        // 4. Remove a Key-Value pair using remove(key)
        hm.remove(42);
        System.out.println(hm.get(42)); // Prints: null (key 42 no longer exists)

        // --------------------------------------------------------------------
        // 5. TRAVERSING THE HASHMAP (Exact Slide Code vs. Modern Generics)
        // --------------------------------------------------------------------
        System.out.println("\n--- Iterating through HashMap using entrySet() ---");

        // Approach A: Exact code from your screenshot (Raw types - works, shows yellow warning)
        Set sn = hm.entrySet();
        Iterator it = sn.iterator();

        while (it.hasNext()) {
            // Cast each entry to Map.Entry so we can separate Key and Value
            Map.Entry mp = (Map.Entry) it.next();
            System.out.println("Key: " + mp.getKey());
            System.out.println("Value: " + mp.getValue());
        }

        // Approach B: Clean Generic version (No yellow warnings, no casting needed)
        /*
        Set<Map.Entry<Integer, String>> sn = hm.entrySet();
        Iterator<Map.Entry<Integer, String>> it = sn.iterator();
        while (it.hasNext()) {
            Map.Entry<Integer, String> mp = it.next();
            System.out.println(mp.getKey() + " -> " + mp.getValue());
        }
        */
    }
}

/*
 * ============================================================================
 * COLLECTIONS QUICK COMPARISON CHEAT SHEET
 * ============================================================================
 *   Interface | Duplicates?      | Order Maintained?         | Key Methods
 *   ----------|------------------|---------------------------|-----------------
 *   List      | Yes              | Yes (by index 0, 1, 2...) | add, get, remove
 *   Set       | No (Unique only) | No (in HashSet)           | add, contains
 *   Map       | Keys: No         | No (in HashMap)           | put, get, remove
 *             | Values: Yes      |                           | entrySet, keySet
 * ============================================================================
 */
