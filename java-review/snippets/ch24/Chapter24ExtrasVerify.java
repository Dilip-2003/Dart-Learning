import java.util.*;

public class Chapter24ExtrasVerify {
    static int boxArg(Integer x) { return x; } // unboxes return value

    static void showWidenVsBox(long x)    { System.out.println("widen: long " + x); }
    static void showWidenVsBox(Integer x) { System.out.println("box: Integer " + x); }

    public static void main(String[] args) {
        System.out.println("=== 1. Three Contexts (Assign, Call, Arithmetic/Compare) ===");
        Integer a = 200; // 1. assignment autobox
        Integer b = 200;
        int ret = boxArg(50); // 2. method call autobox + return unbox
        int sum = a + b;      // 3. arithmetic unbox
        System.out.println("ret=" + ret + ", sum=" + sum);
        System.out.println("a == b   (wrapper vs wrapper):   " + (a == b));
        System.out.println("a == 200 (unboxes a to int!):    " + (a == 200));

        System.out.println("=== 2. Widening Beats Boxing ===");
        showWidenVsBox(5); // picks long, NOT Integer!

        System.out.println("=== 3. List<Integer> remove(int) vs remove(Object) Trap ===");
        List<Integer> list = new ArrayList<>(List.of(10, 20, 1));
        list.remove(1);                   // removes INDEX 1 (value 20)
        System.out.println("After remove(1):                 " + list);
        List<Integer> list2 = new ArrayList<>(List.of(10, 20, 1));
        list2.remove(Integer.valueOf(1)); // removes VALUE 1
        System.out.println("After remove(Integer.valueOf(1)):" + list2);

        System.out.println("=== 4. Helpful NPE on Unboxing ===");
        Integer missing = null;
        try {
            int boom = missing;
            System.out.println(boom);
        } catch (NullPointerException ex) {
            System.out.println("NPE message: " + ex.getMessage());
        }
    }
}
