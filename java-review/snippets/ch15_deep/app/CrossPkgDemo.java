package app;

import static java.lang.Math.sqrt;

public class CrossPkgDemo extends college.Student {
    public static void main(String[] args) {
        // Name collision resolved cleanly with Fully Qualified Names (mirrors Lecture 16 Demo2.java)
        college.Student cs = new college.Student();
        school.Student ss = new school.Student();
        cs.print();
        ss.print();

        // Cross-package protected rule:
        // Allowed via subclass reference (this / CrossPkgDemo):
        CrossPkgDemo sub = new CrossPkgDemo();
        System.out.println("Subclass ref -> protected: " + sub.protNote);
        System.out.println("Parent ref   -> public:    " + cs.pubName);
        System.out.println("import static sqrt(16) =   " + sqrt(16));
        // NOTE: cs.protNote fails to compile! Tested separately in ProtTrapErr.java
    }
}
