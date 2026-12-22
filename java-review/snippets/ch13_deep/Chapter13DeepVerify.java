import java.util.ArrayList;
import java.util.List;

public class Chapter13DeepVerify {

    static class InitParent {
        static int pStatic = log("1.Parent static field", 10);
        static { log("2.Parent static block", 0); }
        int pInst = log("5.Parent instance field", 20);
        { log("6.Parent instance block", 0); }
        InitParent() { log("7.Parent constructor", 0); }
    }

    static class InitChild extends InitParent {
        static int cStatic = log("3.Child static field", 30);
        static { log("4.Child static block", 0); }
        int cInst = log("8.Child instance field", 40);
        { log("9.Child instance block", 0); }
        InitChild() { log("10.Child constructor", 0); }
    }

    static int log(String msg, int val) {
        System.out.println(msg);
        return val;
    }

    // Shared static counter + blank static final
    static class Student {
        static String college = "IIT Guwahati";
        static final double PI;
        static int createdCount = 0;
        static {
            PI = 3.14159; // blank static final initialized once at class load
        }
        final int rollNo; // blank instance final: must be assigned in every ctor path
        final String name;
        Student(int rollNo, String name) {
            this.rollNo = rollNo;
            this.name = name;
            createdCount++;
        }
        // Static nested class (no hidden outer reference — preview Ch 25)
        static class IdFormatter {
            static String format(Student s) { return college + "-" + s.rollNo; }
        }
    }

    // final method & final class demo
    static class BasePolicy {
        final String coreRule() { return "IMMUTABLE_SECURITY_RULE"; }
    }
    static final class SealedConfig {
        static final int MAX_RETRIES = 3; // compile-time constant
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Full Init Order (Static + Instance + Inheritance) ===");
        new InitChild();
        System.out.println("--- Second new InitChild() (static blocks do NOT re-run) ---");
        new InitChild();

        System.out.println("=== 2. Shared Static Field, Blank final & Static Nested Class ===");
        Student s1 = new Student(101, "Aditya");
        Student s2 = new Student(102, "Rohit");
        System.out.println("Before: s1=" + Student.college + ", count=" + Student.createdCount + ", PI=" + Student.PI);
        Student.college = "IIT Bombay";
        System.out.println("After:  s2=" + Student.college + ", fmt=" + Student.IdFormatter.format(s1));

        System.out.println("=== 3. final Reference Trap (reference fixed, contents mutable!) ===");
        final List<String> tags = new ArrayList<>();
        tags.add("java");
        tags.add("oop");
        System.out.println("final List mutated contents: " + tags);
        // tags = new ArrayList<>(); // COMPILE ERROR: cannot assign a value to final variable tags

        System.out.println("=== 4. Blank local final & Command-Line args ===");
        final int x;
        x = 4; // assigned once
        System.out.println("blank final local x=" + x + ", args.length=" + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "]=" + args[i]);
        }
    }
}
