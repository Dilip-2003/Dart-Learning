public class Chapter29ExtrasVerify {
    // 1. Generic class with 2 type params (mirrors Lecture 27 Demo4)
    static class Pair<T, U> {
        final T first;
        final U second;
        Pair(T first, U second) { this.first = first; this.second = second; }
        @Override public String toString() { return "(" + first + ", " + second + ")"; }
    }

    // 2. Bounded generic method (mirrors plan: <T extends Comparable<T>>)
    static <T extends Comparable<T>> T maxOf(T a, T b) {
        return a.compareTo(b) >= 0 ? a : b;
    }

    // 3. Multiple bounds: class MUST appear before interfaces
    interface Swimmable { String swim(); }
    static class Animal { String kind() { return "Animal"; } }
    static class Fish extends Animal implements Swimmable {
        @Override public String swim() { return "Fish swimming"; }
    }
    static <T extends Animal & Swimmable> String describeSwimmer(T swimmer) {
        return swimmer.kind() + ": " + swimmer.swim();
    }

    public static void main(String[] args) {
        Pair<Integer, String> p = new Pair<>(23, "Asha");
        System.out.println("Pair=" + p);
        System.out.println("maxOf(10, 25)=" + maxOf(10, 25) + ", maxOf(\"cat\",\"dog\")=" + maxOf("cat", "dog"));
        System.out.println(describeSwimmer(new Fish()));
        try {
            String[] arr = Chapter29Verify.uncheckedArray(2); // ClassCastException at runtime!
            System.out.println(arr.length);
        } catch (ClassCastException ex) {
            System.out.println("Unchecked cast trap caught: " + ex.getClass().getSimpleName());
        }
    }
}
