import java.util.*;
import java.util.function.*;

public class Chapter34Verify {
    static class Greeter {
        final String prefix;
        Greeter(String prefix) { this.prefix = prefix; }
        String greet(String name) { return prefix + ", " + name; }
    }

    public static void main(String[] args) {
        System.out.println("=== 4 Method Reference Kinds ===");
        // 1. Static method reference: ClassName::staticMethod
        Function<String, Integer> parse = Integer::parseInt;
        System.out.println("1. static: " + parse.apply("42"));

        // 2. Bound instance method reference: instance::method
        Greeter g = new Greeter("Hello");
        UnaryOperator<String> hello = g::greet;
        System.out.println("2. bound instance: " + hello.apply("Asha"));

        // 3. Unbound instance method reference: ClassName::instanceMethod
        Function<String, String> upper = String::toUpperCase;
        System.out.println("3. unbound instance: " + upper.apply("java"));

        // 4. Constructor reference: ClassName::new
        Supplier<List<String>> listMaker = ArrayList::new;
        List<String> created = listMaker.get();
        created.add("ok");
        System.out.println("4. constructor: " + created);

        System.out.println("=== Core java.util.function interfaces ===");
        Predicate<Integer> isEven = n -> n % 2 == 0;
        Function<String, Integer> len = String::length;
        Consumer<String> printer = s -> System.out.println("Consumer: " + s);
        Supplier<String> sup = () -> "Supplied";
        BiFunction<Integer, Integer, Integer> add = Integer::sum;
        UnaryOperator<Integer> sq = x -> x * x;

        System.out.println("Predicate(4)=" + isEven.test(4));
        System.out.println("Function('Java')=" + len.apply("Java"));
        printer.accept(sup.get());
        System.out.println("BiFunction(3,5)=" + add.apply(3, 5));
        System.out.println("UnaryOperator(6)=" + sq.apply(6));
    }
}
