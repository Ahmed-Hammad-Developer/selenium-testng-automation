package CoreJava;

// Importing collection interface & class from built-in 'java.util' package
import java.util.ArrayList;
import java.util.List;

// Notice: NO 'import coreJava.ClassB;' is needed here because ClassA and ClassB
// belong to the SAME package ('coreJava').

public class ClassA {

    public static void main(String[] args) {
        // 1. SAME PACKAGE USAGE: Create ClassB object directly without 'import'
        ClassB b = new ClassB();
        b.showMessage();
        b.samePackageOnly(); // Allowed because both are in 'coreJava'

        // 2. BUILT-IN 'java.util' PACKAGE USAGE (Collection Interfaces):
        List<String> topics = new ArrayList<>();
        topics.add("java.lang (Default)");
        topics.add("java.util (Collections)");
        topics.add("User-Defined Packages");

        System.out.println("Topics Covered: " + topics);
    }
}
