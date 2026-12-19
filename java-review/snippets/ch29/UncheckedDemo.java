import java.util.*;
public class UncheckedDemo {
    static <T> T[] makeArray(int n) {
        return (T[]) new Object[n];
    }
    public static void main(String[] args) {
        String[] arr = makeArray(2);
    }
}
