interface Flyable {
    int MAX_ALTITUDE = 40000;
    void fly();
}

class Drone implements Flyable {
    @Override
    public void fly() {
        System.out.println("Drone flying up to " + MAX_ALTITUDE);
    }
}

interface LoggerA {
    void write(String msg);

    default void log(String msg) {
        formatAndPrint("A", msg);
    }

    private void formatAndPrint(String tag, String msg) {
        System.out.println("[" + tag + "] " + msg);
    }

    static void info() {
        System.out.println("LoggerA static info");
    }
}

interface LoggerB {
    default void log(String msg) {
        System.out.println("[B] " + msg);
    }
}

class ConsoleLogger implements LoggerA, LoggerB {
    @Override
    public void write(String msg) {
        System.out.println("Write: " + msg);
    }

    @Override
    public void log(String msg) {
        LoggerA.super.log(msg);
    }
}

@FunctionalInterface
interface MathOp {
    int apply(int a, int b);
}

sealed interface Shape permits Circle, Rect {}
final class Circle implements Shape {
    final double r;
    Circle(double r) { this.r = r; }
}
final class Rect implements Shape {
    final double w, h;
    Rect(double w, double h) { this.w = w; this.h = h; }
}

public class Chapter20Verify {
    static double area(Shape s) {
        return switch (s) {
            case Circle c -> Math.PI * c.r * c.r;
            case Rect r   -> r.w * r.h;
        };
    }

    public static void main(String[] args) {
        System.out.println("=== BasicInterface ===");
        new Drone().fly();

        System.out.println("=== ModernInterface & Diamond ===");
        LoggerA.info();
        ConsoleLogger logger = new ConsoleLogger();
        logger.write("started");
        logger.log("ready");

        System.out.println("=== FunctionalInterface ===");
        MathOp add = (a, b) -> a + b;
        System.out.println("add(3, 4) = " + add.apply(3, 4));

        System.out.println("=== Sealed Interface ===");
        System.out.printf("Circle area = %.2f%n", area(new Circle(2)));
        System.out.printf("Rect area = %.2f%n", area(new Rect(3, 5)));
    }
}
