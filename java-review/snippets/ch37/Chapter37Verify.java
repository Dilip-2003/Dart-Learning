import java.lang.ref.WeakReference;

public class Chapter37Verify {
    public static void main(String[] args) {
        Object strong = new Object();
        WeakReference<Object> weak = new WeakReference<>(new Object());

        System.out.println("Strong present before GC hint: " + (strong != null));
        System.out.println("Weak present before GC hint:   " + (weak.get() != null));

        // Hint only — does NOT guarantee collection
        System.gc();

        System.out.println("Strong present after GC hint:  " + (strong != null));
        System.out.println("Weak present after GC hint:    " + (weak.get() != null) + " (result not guaranteed!)");
    }
}
