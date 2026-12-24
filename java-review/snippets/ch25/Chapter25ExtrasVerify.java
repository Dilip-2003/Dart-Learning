public class Chapter25ExtrasVerify {
    static class ShadowOuter {
        private int x = 10;
        class Inner {
            private int x = 20;
            void show(int x) {
                System.out.println("param x=" + x
                        + ", Inner this.x=" + this.x
                        + ", Outer.this.x=" + ShadowOuter.this.x);
            }
        }
    }

    static class Person {
        void introduce() { System.out.println("Hi, I am a person"); }
    }

    // Mutating an instance field inside a lambda/local class IS legal (Heap, not Stack!)
    private int heapCounter = 0;
    void mutateHeapField() {
        Runnable r = () -> heapCounter++;
        r.run();
        System.out.println("heapCounter after lambda = " + heapCounter);
    }

    // Static nested helper pattern (mirrors Lecture 19 BankAccount.InterestCalculator)
    static class InterestCalculator {
        static java.math.BigDecimal yearly(java.math.BigDecimal principal, java.math.BigDecimal rate) {
            return principal.multiply(rate).setScale(2, java.math.RoundingMode.HALF_UP);
        }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Three-Level Variable Shadowing ===");
        new ShadowOuter().new Inner().show(30);

        System.out.println("=== 2. Anonymous Subclass of Concrete Class (with state & helper) ===");
        Person guest = new Person() {
            final String name = "Meera";
            void greet() { System.out.println("Hello from anonymous helper"); }
            @Override void introduce() {
                greet();
                System.out.println("Hi, I am " + name);
            }
        };
        guest.introduce();

        System.out.println("=== 3. Heap Field Capture vs Stack Local Capture ===");
        new Chapter25ExtrasVerify().mutateHeapField();

        System.out.println("=== 4. Static Nested Helper (BigDecimal) ===");
        System.out.println("Interest = INR " + InterestCalculator.yearly(
                new java.math.BigDecimal("10000.00"), new java.math.BigDecimal("0.09")));
    }
}
