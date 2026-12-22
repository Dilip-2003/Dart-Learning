public class Chapter13FullVerify {

    // 1. Static variable + multiple static blocks (top-to-bottom order!)
    static class DatabaseConfig {
        static String url;
        static int maxPool;
        static {
            System.out.println("Static block 1: setting default URL");
            url = "jdbc:mysql://localhost:3306/app";
        }
        static {
            System.out.println("Static block 2: tuning pool size");
            maxPool = 10;
        }
    }

    // 2. Static method utility (no object needed)
    static class MathUtils {
        static int square(int x) { return x * x; }
    }

    // 3. Static nested class (no outer instance required!)
    static class Outer {
        private static final String SHARED = "Outer Static Secret";
        static class StaticNested {
            String read() { return "Read without Outer instance: " + SHARED; }
        }
    }

    // 4. Compile-time constant folding vs runtime static final
    static class Constants {
        static final int SECONDS_PER_MINUTE = 60;
        static final int SECONDS_PER_HOUR = SECONDS_PER_MINUTE * 60; // folded by javac to 3600!
        static final long LOAD_TIME_MS = System.currentTimeMillis(); // NOT folded (runtime call)
    }

    // 5. Instance blank final vs static blank final
    static class BlankFinalDemo {
        final int instanceId;
        static final double PI;
        static { PI = 3.14159; }
        BlankFinalDemo(int id) { this.instanceId = id; }
    }

    public static void main(String[] args) {
        System.out.println("=== 1. Multiple Static Blocks ===");
        System.out.println(DatabaseConfig.url + " | pool=" + DatabaseConfig.maxPool);

        System.out.println("=== 2. Static Method (no object) ===");
        System.out.println("MathUtils.square(7)=" + MathUtils.square(7));

        System.out.println("=== 3. Static Nested Class ===");
        Outer.StaticNested nested = new Outer.StaticNested();
        System.out.println(nested.read());

        System.out.println("=== 4. Constant Folding vs Runtime Final ===");
        System.out.println("SECONDS_PER_HOUR=" + Constants.SECONDS_PER_HOUR + ", loadTimeSet=" + (Constants.LOAD_TIME_MS > 0));

        System.out.println("=== 5. Blank Finals ===");
        BlankFinalDemo b = new BlankFinalDemo(42);
        System.out.println("instanceId=" + b.instanceId + ", PI=" + BlankFinalDemo.PI);

        System.out.println("=== 6. Command-Line String[] args ===");
        System.out.println("args.length=" + args.length);
        for (int i = 0; i < args.length; i++) {
            System.out.println("args[" + i + "]=" + args[i]);
        }
    }
}
