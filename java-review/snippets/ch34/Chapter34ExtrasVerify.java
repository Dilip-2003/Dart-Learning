import java.util.function.*;

public class Chapter34ExtrasVerify {
    private final String label = "Enclosing";

    void showThis() {
        Runnable lambda = () -> System.out.println("lambda this: " + this.label);
        Runnable anon = new Runnable() {
            final String label = "Anonymous";
            @Override public void run() {
                System.out.println("anon this:   " + this.label);
            }
        };
        lambda.run();
        anon.run();
    }

    public static void main(String[] args) {
        new Chapter34ExtrasVerify().showThis();
        Predicate<Integer> positive = x -> x > 0;
        Predicate<Integer> even = x -> x % 2 == 0;
        Predicate<Integer> posEven = positive.and(even);
        System.out.println("posEven(4)=" + posEven.test(4) + ", posEven(-2)=" + posEven.test(-2));

        Function<Integer, Integer> dbl = x -> x * 2;
        Function<Integer, Integer> inc = x -> x + 1;
        System.out.println("andThen(3)=" + dbl.andThen(inc).apply(3)); // (3*2)+1 = 7
        System.out.println("compose(3)=" + dbl.compose(inc).apply(3)); // (3+1)*2 = 8
    }
}
