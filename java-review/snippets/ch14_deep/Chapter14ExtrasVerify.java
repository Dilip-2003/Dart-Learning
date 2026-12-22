import java.util.Arrays;

public class Chapter14ExtrasVerify {
    // Shallow record with mutable int[] array (NOT protected unless cloned!)
    record UnsafeScore(String player, int[] scores) {}
    record SafeScore(String player, int[] scores) {
        SafeScore {
            scores = scores.clone(); // copy in compact constructor
        }
        @Override public int[] scores() {
            return scores.clone();   // copy in accessor too!
        }
    }

    // Naive encapsulation (public fields) vs POJO blind setter vs Guarded entity
    static class PublicStudent {
        public int age; // zero guard!
    }
    static class BlindSetterStudent {
        private int age;
        public int getAge() { return age; }
        public void setAge(int age) { this.age = age; } // still allows -50!
    }
    static class ValidatedStudent {
        private int age;
        public int getAge() { return age; }
        public void setAge(int age) {
            if (age < 5 || age > 100) throw new IllegalArgumentException("Invalid age: " + age);
            this.age = age;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {10, 20};
        UnsafeScore u = new UnsafeScore("Aarav", a1);
        a1[0] = 999;
        System.out.println("UnsafeScore leaked: " + Arrays.toString(u.scores()));

        int[] a2 = {10, 20};
        SafeScore s = new SafeScore("Aarav", a2);
        a2[0] = 999;
        s.scores()[1] = 888; // edits only the returned clone!
        System.out.println("SafeScore intact:   " + Arrays.toString(s.scores()));

        PublicStudent ps = new PublicStudent(); ps.age = -50;
        BlindSetterStudent bs = new BlindSetterStudent(); bs.setAge(-50);
        System.out.println("Public=" + ps.age + ", BlindSetter=" + bs.getAge());
        ValidatedStudent vs = new ValidatedStudent();
        vs.setAge(21);
        try { vs.setAge(-50); } catch (IllegalArgumentException e) {
            System.out.println("Validated blocked: " + e.getMessage());
        }
    }
}
