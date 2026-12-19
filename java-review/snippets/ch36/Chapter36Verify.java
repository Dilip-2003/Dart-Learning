import java.io.IOException;

class CustomOrderException extends Exception {
    CustomOrderException(String message) { super(message); }
}

class DemoResource implements AutoCloseable {
    final String name;
    final boolean failOnClose;

    DemoResource(String name, boolean failOnClose) {
        this.name = name;
        this.failOnClose = failOnClose;
        System.out.println("Opened " + name);
    }

    @Override
    public void close() throws IOException {
        System.out.println("Closing " + name);
        if (failOnClose) throw new IOException("close-error-" + name);
    }
}

public class Chapter36Verify {
    static int finallyRunsAfterReturn() {
        int x = 10;
        try {
            return x; // return value 10 is computed before finally runs
        } finally {
            x = 99;   // mutating local does NOT change computed return value
            System.out.println("finally ran, x is now " + x);
        }
    }

    static int finallyOverridesReturn() {
        try {
            return 1;
        } finally {
            return 2; // overrides return value (bad practice!)
        }
    }

    public static void main(String[] args) {
        System.out.println("=== finally return semantics ===");
        System.out.println("finallyRunsAfterReturn() = " + finallyRunsAfterReturn());
        System.out.println("finallyOverridesReturn() = " + finallyOverridesReturn());

        System.out.println("=== try-with-resources reverse close & suppressed exceptions ===");
        try (DemoResource r1 = new DemoResource("R1", true);
             DemoResource r2 = new DemoResource("R2", true)) {
            throw new IOException("primary-body-error");
        } catch (IOException ex) {
            System.out.println("Primary: " + ex.getMessage());
            for (Throwable sup : ex.getSuppressed()) {
                System.out.println("Suppressed: " + sup.getMessage());
            }
        }

        System.out.println("=== Custom checked exception ===");
        try {
            throw new CustomOrderException("Out of stock");
        } catch (CustomOrderException | IllegalArgumentException ex) {
            System.out.println("Multi-catch: " + ex.getClass().getSimpleName() + " - " + ex.getMessage());
        }
    }
}
