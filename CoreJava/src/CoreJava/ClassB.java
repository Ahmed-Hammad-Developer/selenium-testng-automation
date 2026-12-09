/*
 * ============================================================================
 * PACKAGES & 'import' IN JAVA (Built-in & User-Defined)
 * ============================================================================
 *
 * 1. WHAT IS A PACKAGE?
 *    - A namespace/folder that groups related classes and interfaces together.
 *    - Syntax: package coreJava; (MUST be the very first line of the file).
 *
 * 2. BUILT-IN PACKAGES (JDK API):
 *    - java.lang: Default package (String, System, Math). Automatically
 *                 imported into every Java program—no 'import' needed.
 *    - java.util: Utility & Collection framework interfaces/classes
 *                 (List, Set, Map, ArrayList, HashSet, Scanner).
 *
 * 3. USER-DEFINED PACKAGES & ACCESS RULES:
 *    - Rule 1 (Same Package): Class A can use Class B directly by creating an
 *      object (ClassB b = new ClassB();) WITHOUT an 'import' statement if both
 *      belong to the SAME package.
 *    - Rule 2 (Different Package): To use Class B from another package, Class B
 *      must be 'public' and you must use: import package.classname;
 * ============================================================================
 */

package CoreJava;

// Marked 'public' so classes in OTHER packages can also import and use it
public class ClassB {

    public void showMessage() {
        // Uses String and System from 'java.lang' (imported automatically)
        System.out.println("Hello from ClassB inside 'coreJava' package!");
    }

    // Default (package-private) method: accessible ONLY inside 'coreJava'
    void samePackageOnly() {
        System.out.println("Accessed directly because both classes share the same package.");
    }
}
