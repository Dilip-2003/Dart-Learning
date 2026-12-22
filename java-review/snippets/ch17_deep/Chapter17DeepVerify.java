public class Chapter17DeepVerify {

    // 1. All 3 ways to overload: count, type, order
    static class Calculator {
        int add(int a, int b) { return a + b; }                         // 2 ints
        int add(int a, int b, int c) { return a + b + c; }              // count
        double add(double a, double b) { return a + b; }                // type
        String tag(int id, String label) { return id + ":" + label; }   // order 1
        String tag(String label, int id) { return label + "#" + id; }   // order 2
    }

    // 2. 4-tier overload resolution: exact -> widening -> boxing -> varargs
    static class ResolutionDemo {
        static String pick(int x)       { return "exact int: " + x; }
        static String pick(long x)      { return "widened long: " + x; }
        static String pick(Integer x)   { return "boxed Integer: " + x; }
        static String pick(int... x)    { return "varargs int[]: len=" + x.length; }

        static String widenVsBox(long x)    { return "widened long: " + x; }
        static String widenVsBox(Integer x) { return "boxed Integer: " + x; }

        static String boxVsVarargs(Integer x) { return "boxed Integer: " + x; }
        static String boxVsVarargs(int... x)  { return "varargs int[]: len=" + x.length; }

        static String charTest(int x)  { return "char widened to int: " + x; }
        static String charTest(long x) { return "char widened to long: " + x; }
    }

    // 3. null specificity trap
    static class NullDemo {
        static String show(Object o) { return "Object"; }
        static String show(String s) { return "String"; }
    }

    // 4. static method hiding vs instance overriding
    static class Parent {
        String label = "Parent.label";
        static String classInfo() { return "Parent.classInfo() [static]"; }
        private String secret() { return "Parent.secret() [private]"; }
        String callSecret() { return secret(); }
        String speak() { return "Parent.speak() [instance]"; }
    }
    static class Child extends Parent {
        String label = "Child.label"; // hides Parent.label!
        static String classInfo() { return "Child.classInfo() [static]"; } // hides, NOT overrides!
        private String secret() { return "Child.secret() [private]"; }     // unrelated new method!
        @Override String speak() { return "Child.speak() [instance]"; }    // overrides!
    }

    // 5. Overloading main()
    public static void main(String arg) {
        System.out.println("Overloaded main(String): " + arg);
    }

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("Count: " + c.add(2, 3) + ", " + c.add(2, 3, 4));
        System.out.println("Type: " + c.add(2.5, 3.5));
        System.out.println("Order: " + c.tag(1, "A") + ", " + c.tag("B", 2));

        System.out.println("Exact: " + ResolutionDemo.pick(5));
        System.out.println("WidenVsBox: " + ResolutionDemo.widenVsBox(5));
        System.out.println("BoxVsVarargs: " + ResolutionDemo.boxVsVarargs(5));
        System.out.println("Char: " + ResolutionDemo.charTest('A'));
        System.out.println("NullTrap: " + NullDemo.show(null));

        Parent p = new Child();
        Child ch = new Child();
        System.out.println("p.classInfo(): " + p.classInfo());
        System.out.println("ch.classInfo(): " + ch.classInfo());
        System.out.println("p.speak(): " + p.speak());
        System.out.println("p.label: " + p.label + ", ch.label: " + ch.label);
        System.out.println("p.callSecret(): " + p.callSecret());
        main("hello");
    }
}
