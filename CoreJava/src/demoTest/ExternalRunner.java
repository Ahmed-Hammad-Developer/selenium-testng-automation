package demoTest;

// DIFFERENT PACKAGE USAGE: Must import 'package.classname' to access ClassB
import CoreJava.ClassB;

public class ExternalRunner {

    public static void main(String[] args) {
        // Now we can create an object of ClassB from a completely different package
        ClassB externalObj = new ClassB();
        externalObj.showMessage();

        // externalObj.samePackageOnly(); // COMPILE ERROR: Not visible outside 'coreJava'
    }
}

/*
 * ============================================================================
 * JAVA PACKAGES REVISION CHEAT SHEET (All Points from Notes)
 * ============================================================================
 *
 * 1. PACKAGE DEFINITION:
 *    - A set of related classes, interfaces, and sub-packages.
 *    - Prevents naming conflicts and organizes large automation/dev projects.
 *
 * 2. KEY BUILT-IN PACKAGES:
 *    - java.lang -> Default package (String, Integer, System, Math).
 *    - java.util -> Collection interfaces & classes (List, Set, Map, ArrayList).
 *    - java.io   -> File reading/writing streams (FileInputStream, BufferedReader).
 *
 * 3. IMPORT SYNTAX OPTIONS:
 *    - import package.classname; -> Imports ONE specific class (Recommended).
 *    - import package.*;         -> Imports ALL classes in that package (does
 *                                   NOT import sub-packages).
 *
 * 4. SAME PACKAGE vs. DIFFERENT PACKAGE:
 *    - Same Package:      ClassA creates ClassB object directly (no import).
 *    - Different Package: Requires 'import package.ClassB;' + 'public' class.
 * ============================================================================
 */
