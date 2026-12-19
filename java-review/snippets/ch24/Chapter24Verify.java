public class Chapter24Verify {
    static void overload(int x)      { System.out.println("exact: int " + x); }
    static void overload(long x)     { System.out.println("widening: long " + x); }
    static void overload(Integer x)  { System.out.println("boxing: Integer " + x); }
    static void overload(int... x)   { System.out.println("varargs: int..."); }

    static void onlyWide(long x)     { System.out.println("onlyWide: long " + x); }
    static void onlyBox(Integer x)   { System.out.println("onlyBox: Integer " + x); }
    static void onlyVarargs(int... x){ System.out.println("onlyVarargs: len=" + x.length); }
    static void boxThenWiden(Number n) { System.out.println("boxThenWiden: " + n.getClass().getSimpleName()); }

    public static void main(String[] args) {
        System.out.println("=== Integer Cache 127 vs 128 ===");
        Integer a = 127, b = 127;
        Integer c = 128, d = 128;
        System.out.println("127 == 127: " + (a == b));
        System.out.println("127 equals 127: " + a.equals(b));
        System.out.println("128 == 128: " + (c == d));
        System.out.println("128 equals 128: " + c.equals(d));

        System.out.println("=== Unboxing null ===");
        Integer empty = null;
        try {
            int x = empty;
            System.out.println(x);
        } catch (NullPointerException ex) {
            System.out.println("Caught on unbox: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== Ternary Unboxing Trap ===");
        try {
            boolean flag = false;
            Integer val = flag ? Integer.valueOf(1) : null;
            int out = flag ? val : Integer.valueOf(2);
            System.out.println("safe ternary out = " + out);
            Integer nullTernary = flag ? Integer.valueOf(1) : (true ? null : Integer.valueOf(2));
            System.out.println("nullTernary = " + nullTernary);
            Integer boom = true ? (Integer) null : 0; // unboxes null to match int!
            System.out.println("boom = " + boom);
        } catch (NullPointerException ex) {
            System.out.println("Caught in ternary: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== parseInt vs valueOf ===");
        int p = Integer.parseInt("127");
        Integer v = Integer.valueOf("127");
        System.out.println("p=" + p + ", v==127: " + (v == Integer.valueOf(127)));
        try {
            Integer.parseInt("12a");
        } catch (NumberFormatException ex) {
            System.out.println("Caught bad parse: " + ex.getClass().getSimpleName());
        }

        System.out.println("=== Overload Resolution ===");
        overload(5);
        onlyWide(5);
        onlyBox(5);
        onlyVarargs(5);
        boxThenWiden(5);

        System.out.println("=== Other Wrapper Caches ===");
        Double d1 = 1.0, d2 = 1.0;
        Character ch1 = 127, ch2 = 127;
        Character ch3 = 128, ch4 = 128;
        Boolean b1 = true, b2 = Boolean.valueOf("true");
        System.out.println("Double 1.0 == 1.0: " + (d1 == d2));
        System.out.println("Char 127 == 127: " + (ch1 == ch2));
        System.out.println("Char 128 == 128: " + (ch3 == ch4));
        System.out.println("Boolean true == valueOf: " + (b1 == b2));
    }
}
